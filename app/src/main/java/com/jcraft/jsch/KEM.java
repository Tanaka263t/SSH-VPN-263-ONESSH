package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface KEM {
    byte[] decapsulate(byte[] bArr);

    byte[] getPublicKey();

    void init();
}
