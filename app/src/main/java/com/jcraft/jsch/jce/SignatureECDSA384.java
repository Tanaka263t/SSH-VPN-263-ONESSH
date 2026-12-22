package com.jcraft.jsch.jce;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.spec.InvalidParameterSpecException;

/* JADX INFO: loaded from: classes.dex */
public class SignatureECDSA384 extends SignatureECDSAN {
    @Override // com.jcraft.jsch.jce.SignatureECDSAN
    public String getName() {
        return "ecdsa-sha2-nistp384";
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void init() {
        super.init();
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.SignatureECDSA
    public /* bridge */ /* synthetic */ void setPrvKey(byte[] bArr) throws NoSuchAlgorithmException, InvalidParameterSpecException, InvalidKeyException {
        super.setPrvKey(bArr);
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.SignatureECDSA
    public /* bridge */ /* synthetic */ void setPubKey(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidParameterSpecException, InvalidKeyException {
        super.setPubKey(bArr, bArr2);
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ byte[] sign() {
        return super.sign();
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void update(byte[] bArr) throws SignatureException {
        super.update(bArr);
    }

    @Override // com.jcraft.jsch.jce.SignatureECDSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ boolean verify(byte[] bArr) {
        return super.verify(bArr);
    }
}
