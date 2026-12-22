package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface Identity {
    void clear();

    @Deprecated
    boolean decrypt();

    String getAlgName();

    String getName();

    byte[] getPublicKeyBlob();

    byte[] getSignature(byte[] bArr);

    byte[] getSignature(byte[] bArr, String str);

    boolean isEncrypted();

    boolean setPassphrase(byte[] bArr);
}
