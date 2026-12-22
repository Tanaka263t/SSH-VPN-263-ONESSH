package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface Cipher {
    public static final int DECRYPT_MODE = 1;
    public static final int ENCRYPT_MODE = 0;

    void doFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    int getBlockSize();

    int getIVSize();

    int getTagSize();

    void init(int i, byte[] bArr, byte[] bArr2);

    boolean isAEAD();

    boolean isCBC();

    boolean isChaCha20();

    void update(int i);

    void update(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    void updateAAD(byte[] bArr, int i, int i2);
}
