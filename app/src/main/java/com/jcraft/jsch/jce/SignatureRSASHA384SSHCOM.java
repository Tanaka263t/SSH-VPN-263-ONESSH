package com.jcraft.jsch.jce;

import java.security.InvalidKeyException;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: classes.dex */
public class SignatureRSASHA384SSHCOM extends SignatureRSAN {
    @Override // com.jcraft.jsch.jce.SignatureRSAN
    public String getName() {
        return "ssh-rsa-sha384@ssh.com";
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void init() {
        super.init();
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.SignatureRSA
    public /* bridge */ /* synthetic */ void setPrvKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, InvalidKeyException {
        super.setPrvKey(bArr, bArr2);
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.SignatureRSA
    public /* bridge */ /* synthetic */ void setPubKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, InvalidKeyException {
        super.setPubKey(bArr, bArr2);
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ byte[] sign() {
        return super.sign();
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void update(byte[] bArr) throws SignatureException {
        super.update(bArr);
    }

    @Override // com.jcraft.jsch.jce.SignatureRSAN, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ boolean verify(byte[] bArr) {
        return super.verify(bArr);
    }
}
