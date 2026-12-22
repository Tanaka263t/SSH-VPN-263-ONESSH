package com.jcraft.jsch;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
class ChannelSession extends Channel {
    private static byte[] _session = Util.str2byte("session");
    protected boolean agent_forwarding = false;
    protected boolean xforwading = false;
    protected Hashtable<byte[], byte[]> env = null;
    protected boolean pty = false;
    protected String ttype = "vt100";
    protected int tcol = 80;
    protected int trow = 24;
    protected int twp = 640;
    protected int thp = 480;
    protected byte[] terminal_mode = null;

    public ChannelSession() {
        this.type = _session;
        this.io = new IO();
    }

    private Hashtable<byte[], byte[]> getEnv() {
        if (this.env == null) {
            this.env = new Hashtable<>();
        }
        return this.env;
    }

    private byte[] toByteArray(Object obj) {
        return obj instanceof String ? Util.str2byte((String) obj) : (byte[]) obj;
    }

    @Override // com.jcraft.jsch.Channel
    public void run() {
        IO io;
        InputStream inputStream;
        Buffer buffer = new Buffer(this.rmpsize);
        Packet packet = new Packet(buffer);
        try {
            Session session = getSession();
            while (isConnected() && this.thread != null && (io = this.io) != null && (inputStream = io.in) != null) {
                byte[] bArr = buffer.buffer;
                int i = inputStream.read(bArr, 14, (bArr.length - 14) - session.getBufferMargin());
                if (i != 0) {
                    if (i == -1) {
                        eof();
                        break;
                    }
                    if (this.close) {
                        break;
                    }
                    packet.reset();
                    buffer.putByte((byte) 94);
                    buffer.putInt(this.recipient);
                    buffer.putInt(i);
                    buffer.skip(i);
                    session.write(packet, this, i);
                }
            }
        } catch (Exception unused) {
        }
        Thread thread = this.thread;
        if (thread != null) {
            synchronized (thread) {
                thread.notifyAll();
            }
        }
        this.thread = null;
    }

    public void sendRequests() throws JSchException {
        Session session = getSession();
        if (this.agent_forwarding) {
            new RequestAgentForwarding().request(session, this);
        }
        if (this.xforwading) {
            new RequestX11().request(session, this);
        }
        if (this.pty) {
            RequestPtyReq requestPtyReq = new RequestPtyReq();
            requestPtyReq.setTType(this.ttype);
            requestPtyReq.setTSize(this.tcol, this.trow, this.twp, this.thp);
            byte[] bArr = this.terminal_mode;
            if (bArr != null) {
                requestPtyReq.setTerminalMode(bArr);
            }
            requestPtyReq.request(session, this);
        }
        Hashtable<byte[], byte[]> hashtable = this.env;
        if (hashtable != null) {
            Enumeration<byte[]> enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                byte[] bArrNextElement = enumerationKeys.nextElement();
                byte[] bArr2 = this.env.get(bArrNextElement);
                RequestEnv requestEnv = new RequestEnv();
                requestEnv.setEnv(toByteArray(bArrNextElement), toByteArray(bArr2));
                requestEnv.request(session, this);
            }
        }
    }

    public void setAgentForwarding(boolean z) {
        this.agent_forwarding = z;
    }

    public void setEnv(String str, String str2) {
        setEnv(Util.str2byte(str), Util.str2byte(str2));
    }

    public void setPty(boolean z) {
        this.pty = z;
    }

    public void setPtySize(int i, int i2, int i3, int i4) {
        setPtyType(this.ttype, i, i2, i3, i4);
        if (this.pty && isConnected()) {
            try {
                RequestWindowChange requestWindowChange = new RequestWindowChange();
                requestWindowChange.setSize(i, i2, i3, i4);
                requestWindowChange.request(getSession(), this);
            } catch (Exception unused) {
            }
        }
    }

    public void setPtyType(String str) {
        setPtyType(str, 80, 24, 640, 480);
    }

    public void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }

    @Override // com.jcraft.jsch.Channel
    public void setXForwarding(boolean z) {
        this.xforwading = z;
    }

    @Deprecated
    public void setEnv(Hashtable<byte[], byte[]> hashtable) {
        synchronized (this) {
            this.env = hashtable;
        }
    }

    public void setPtyType(String str, int i, int i2, int i3, int i4) {
        this.ttype = str;
        this.tcol = i;
        this.trow = i2;
        this.twp = i3;
        this.thp = i4;
    }

    public void setEnv(byte[] bArr, byte[] bArr2) {
        synchronized (this) {
            getEnv().put(bArr, bArr2);
        }
    }
}
