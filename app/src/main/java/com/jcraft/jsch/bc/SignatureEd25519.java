package com.jcraft.jsch.bc;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;

/* JADX INFO: loaded from: classes.dex */
public class SignatureEd25519 extends SignatureEdDSA {
    @Override // com.jcraft.jsch.bc.SignatureEdDSA
    public String getAlgo() {
        return "Ed25519";
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA
    public int getKeylen() {
        return 32;
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA
    public String getName() {
        return "ssh-ed25519";
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void init() throws NoSuchAlgorithmException {
        super.init();
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.SignatureEdDSA
    public /* bridge */ /* synthetic */ void setPrvKey(byte[] bArr) throws InvalidKeyException {
        super.setPrvKey(bArr);
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.SignatureEdDSA
    public /* bridge */ /* synthetic */ void setPubKey(byte[] bArr) throws InvalidKeyException {
        super.setPubKey(bArr);
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ byte[] sign() {
        return super.sign();
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ void update(byte[] bArr) throws SignatureException {
        super.update(bArr);
    }

    @Override // com.jcraft.jsch.bc.SignatureEdDSA, com.jcraft.jsch.Signature
    public /* bridge */ /* synthetic */ boolean verify(byte[] bArr) {
        return super.verify(bArr);
    }
}
