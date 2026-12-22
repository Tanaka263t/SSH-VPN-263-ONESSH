package com.jcraft.jsch;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;
import java.nio.file.Paths;

/* JADX INFO: loaded from: classes.dex */
public class SSHAgentConnector implements AgentConnector {
    private static final int MAX_AGENT_REPLY_LEN = 262144;
    private USocketFactory factory;
    private Path usocketPath;

    public SSHAgentConnector() {
        this(getUSocketFactory(), getSshAuthSocket());
    }

    private static Path getSshAuthSocket() throws AgentProxyException {
        String systemEnv = Util.getSystemEnv("SSH_AUTH_SOCK");
        if (systemEnv != null) {
            return Paths.get(systemEnv, new String[0]);
        }
        throw new AgentProxyException("SSH_AUTH_SOCK is not defined.");
    }

    private static USocketFactory getUSocketFactory() throws AgentProxyException {
        try {
            return new UnixDomainSocketFactory();
        } catch (AgentProxyException e) {
            try {
                return new JUnixSocketFactory();
            } catch (AgentProxyException e2) {
                e2.addSuppressed(e);
                throw e;
            } catch (NoClassDefFoundError e3) {
                AgentProxyException agentProxyException = new AgentProxyException("junixsocket library unavailable");
                agentProxyException.addSuppressed(e);
                agentProxyException.addSuppressed(e3);
                throw agentProxyException;
            }
        }
    }

    private SocketChannel open() {
        return this.factory.connect(this.usocketPath);
    }

    private static int readFull(SocketChannel socketChannel, Buffer buffer, int i, int i2) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(buffer.buffer, i, i2);
        int i3 = i2;
        while (i3 > 0) {
            int i4 = socketChannel.read(byteBufferWrap);
            if (i4 < 0) {
                return -1;
            }
            if (i4 > 0) {
                i3 -= i4;
            }
        }
        return i2;
    }

    private static int writeFull(SocketChannel socketChannel, Buffer buffer, int i, int i2) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(buffer.buffer, i, i2);
        int i3 = i2;
        while (i3 > 0) {
            int iWrite = socketChannel.write(byteBufferWrap);
            if (iWrite < 0) {
                return -1;
            }
            if (iWrite > 0) {
                i3 -= iWrite;
            }
        }
        return i2;
    }

    @Override // com.jcraft.jsch.AgentConnector
    public String getName() {
        return "ssh-agent";
    }

    @Override // com.jcraft.jsch.AgentConnector
    public boolean isAvailable() {
        try {
            SocketChannel socketChannelOpen = open();
            if (socketChannelOpen == null) {
                return true;
            }
            socketChannelOpen.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.jcraft.jsch.AgentConnector
    public void query(Buffer buffer) throws AgentProxyException {
        try {
            SocketChannel socketChannelOpen = open();
            try {
                writeFull(socketChannelOpen, buffer, 0, buffer.getLength());
                buffer.rewind();
                readFull(socketChannelOpen, buffer, 0, 4);
                int i = buffer.getInt();
                if (i <= 0 || i > MAX_AGENT_REPLY_LEN) {
                    throw new AgentProxyException("Illegal length: " + i);
                }
                buffer.rewind();
                buffer.checkFreeSize(i);
                readFull(socketChannelOpen, buffer, 0, i);
                if (socketChannelOpen != null) {
                    socketChannelOpen.close();
                }
            } catch (Throwable th) {
                if (socketChannelOpen != null) {
                    try {
                        socketChannelOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw new AgentProxyException(e.toString(), e);
        }
    }

    public SSHAgentConnector(USocketFactory uSocketFactory) {
        this(uSocketFactory, getSshAuthSocket());
    }

    public SSHAgentConnector(USocketFactory uSocketFactory, Path path) {
        this.factory = uSocketFactory;
        this.usocketPath = path;
    }

    public SSHAgentConnector(Path path) {
        this(getUSocketFactory(), path);
    }
}
