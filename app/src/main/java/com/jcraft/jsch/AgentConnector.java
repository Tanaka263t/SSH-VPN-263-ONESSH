package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface AgentConnector {
    String getName();

    boolean isAvailable();

    void query(Buffer buffer);
}
