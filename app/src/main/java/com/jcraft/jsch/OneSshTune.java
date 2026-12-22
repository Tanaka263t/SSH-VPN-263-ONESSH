package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public final class OneSshTune {
    private OneSshTune() {
    }

    public static void bigWindow(Channel channel, int i) {
        channel.setLocalWindowSizeMax(i);
        channel.setLocalWindowSize(i);
    }
}
