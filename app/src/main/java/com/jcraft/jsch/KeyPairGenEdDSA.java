package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface KeyPairGenEdDSA {
    byte[] getPrv();

    byte[] getPub();

    void init(String str, int i);

    void init(String str, byte[] bArr);
}
