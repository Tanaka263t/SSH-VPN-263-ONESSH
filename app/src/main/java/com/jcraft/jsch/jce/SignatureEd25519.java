package com.jcraft.jsch.jce;

import com.jcraft.jsch.SignatureEdDSA;

/* JADX INFO: loaded from: classes.dex */
public class SignatureEd25519 implements SignatureEdDSA {
    public SignatureEd25519() {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.Signature
    public void init() {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.SignatureEdDSA
    public void setPrvKey(byte[] bArr) {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.SignatureEdDSA
    public void setPubKey(byte[] bArr) {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.Signature
    public void update(byte[] bArr) {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }

    @Override // com.jcraft.jsch.Signature
    public boolean verify(byte[] bArr) {
        throw new UnsupportedOperationException("SignatureEd25519 requires Java15+.");
    }
}
