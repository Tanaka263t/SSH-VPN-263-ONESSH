package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface Compression {
    public static final int DEFLATER = 1;
    public static final int INFLATER = 0;

    byte[] compress(byte[] bArr, int i, int[] iArr);

    void end();

    void init(int i, int i2);

    void init(int i, int i2, Session session);

    byte[] uncompress(byte[] bArr, int i, int[] iArr);
}
