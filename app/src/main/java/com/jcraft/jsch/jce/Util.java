package com.jcraft.jsch.jce;

/* JADX INFO: loaded from: classes.dex */
class Util {
    public static void bzero(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = 0;
        }
    }
}
