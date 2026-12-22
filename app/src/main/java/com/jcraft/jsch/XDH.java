package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface XDH {
    byte[] getQ();

    byte[] getSecret(byte[] bArr);

    void init(String str, int i);

    boolean validate(byte[] bArr);
}
