package com.jcraft.jsch;

import java.io.IOException;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;
import org.newsclub.net.unix.AFUNIXServerSocketChannel;
import org.newsclub.net.unix.AFUNIXSocketAddress;
import org.newsclub.net.unix.AFUNIXSocketChannel;

/* JADX INFO: loaded from: classes.dex */
public class JUnixSocketFactory implements USocketFactory {
    public JUnixSocketFactory() throws AgentProxyException {
        try {
            AFUNIXSocketChannel aFUNIXSocketChannelOpen = AFUNIXSocketChannel.open();
            if (aFUNIXSocketChannelOpen != null) {
                aFUNIXSocketChannelOpen.close();
            }
        } catch (IOException | NoClassDefFoundError e) {
            throw new AgentProxyException("junixsocket library unavailable", e);
        }
    }

    @Override // com.jcraft.jsch.USocketFactory
    public ServerSocketChannel bind(Path path) {
        AFUNIXSocketAddress aFUNIXSocketAddressOf = AFUNIXSocketAddress.of(path);
        AFUNIXServerSocketChannel aFUNIXServerSocketChannelOpen = AFUNIXServerSocketChannel.open();
        aFUNIXServerSocketChannelOpen.configureBlocking(true);
        aFUNIXServerSocketChannelOpen.bind(aFUNIXSocketAddressOf);
        return aFUNIXServerSocketChannelOpen;
    }

    @Override // com.jcraft.jsch.USocketFactory
    public SocketChannel connect(Path path) {
        AFUNIXSocketAddress aFUNIXSocketAddressOf = AFUNIXSocketAddress.of(path);
        AFUNIXSocketChannel aFUNIXSocketChannelOpen = AFUNIXSocketChannel.open();
        aFUNIXSocketChannelOpen.configureBlocking(true);
        aFUNIXSocketChannelOpen.connect(aFUNIXSocketAddressOf);
        return aFUNIXSocketChannelOpen;
    }
}
