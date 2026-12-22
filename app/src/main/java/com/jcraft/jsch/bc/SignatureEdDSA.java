package com.jcraft.jsch.bc;

import com.jcraft.jsch.Buffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;
import org.bouncycastle.crypto.signers.Ed448Signer;

/* JADX INFO: loaded from: classes.dex */
abstract class SignatureEdDSA implements com.jcraft.jsch.SignatureEdDSA {
    Signer signature;

    public abstract String getAlgo();

    public abstract int getKeylen();

    public abstract String getName();

    @Override // com.jcraft.jsch.Signature
    public void init() throws NoSuchAlgorithmException {
        if (getAlgo().equals("Ed25519") || getAlgo().equals("Ed448")) {
            this.signature = getAlgo().equals("Ed25519") ? new Ed25519Signer() : new Ed448Signer(new byte[0]);
        } else {
            throw new NoSuchAlgorithmException("invalid curve " + getAlgo());
        }
    }

    @Override // com.jcraft.jsch.SignatureEdDSA
    public void setPrvKey(byte[] bArr) throws InvalidKeyException {
        Ed25519PrivateKeyParameters ed448PrivateKeyParameters;
        Signer signer;
        try {
            if (getAlgo().equals("Ed25519")) {
                ed448PrivateKeyParameters = new Ed25519PrivateKeyParameters(bArr, 0);
                signer = this.signature;
            } else {
                ed448PrivateKeyParameters = new Ed448PrivateKeyParameters(bArr, 0);
                signer = this.signature;
            }
            signer.init(true, ed448PrivateKeyParameters);
        } catch (Exception e) {
            throw new InvalidKeyException(e);
        }
    }

    @Override // com.jcraft.jsch.SignatureEdDSA
    public void setPubKey(byte[] bArr) throws InvalidKeyException {
        Ed25519PublicKeyParameters ed448PublicKeyParameters;
        Signer signer;
        try {
            if (getAlgo().equals("Ed25519")) {
                ed448PublicKeyParameters = new Ed25519PublicKeyParameters(bArr, 0);
                signer = this.signature;
            } else {
                ed448PublicKeyParameters = new Ed448PublicKeyParameters(bArr, 0);
                signer = this.signature;
            }
            signer.init(false, ed448PublicKeyParameters);
        } catch (Exception e) {
            throw new InvalidKeyException(e);
        }
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() throws SignatureException {
        try {
            return this.signature.generateSignature();
        } catch (Exception e) {
            throw new SignatureException(e);
        }
    }

    @Override // com.jcraft.jsch.Signature
    public void update(byte[] bArr) throws SignatureException {
        try {
            this.signature.update(bArr, 0, bArr.length);
        } catch (Exception e) {
            throw new SignatureException(e);
        }
    }

    @Override // com.jcraft.jsch.Signature
    public boolean verify(byte[] bArr) throws SignatureException {
        Buffer buffer = new Buffer(bArr);
        if (new String(buffer.getString(), StandardCharsets.UTF_8).equals(getName())) {
            int i = buffer.getInt();
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, buffer.getOffSet(), bArr2, 0, i);
            bArr = bArr2;
        }
        try {
            return this.signature.verifySignature(bArr);
        } catch (Exception e) {
            throw new SignatureException(e);
        }
    }
}
