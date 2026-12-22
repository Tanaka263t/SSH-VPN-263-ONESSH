package com.jcraft.jsch;

import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes.dex */
public interface USocketFactory {
    ServerSocketChannel bind(Path path);

    SocketChannel connect(Path path);
}
