package com.jcraft.jsch.jce;

/* JADX INFO: loaded from: classes.dex */
public class PBKDF2HMACSHA512224 extends PBKDF2 {
    @Override // com.jcraft.jsch.jce.PBKDF2, com.jcraft.jsch.KDF
    public /* bridge */ /* synthetic */ byte[] getKey(byte[] bArr, int i) {
        return super.getKey(bArr, i);
    }

    @Override // com.jcraft.jsch.jce.PBKDF2
    public String getName() {
        return "PBKDF2WithHmacSHA512/224";
    }

    @Override // com.jcraft.jsch.jce.PBKDF2, com.jcraft.jsch.PBKDF2
    public /* bridge */ /* synthetic */ void init(byte[] bArr, int i) {
        super.init(bArr, i);
    }
}
