package com.jcraft.jsch.bc;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import org.bouncycastle.crypto.params.X448PublicKeyParameters;

/* JADX INFO: loaded from: classes.dex */
public class XDH implements com.jcraft.jsch.XDH {
    byte[] Q_array;
    int keylen;
    String name;
    Object privateKey;

    @Override // com.jcraft.jsch.XDH
    public byte[] getQ() {
        return this.Q_array;
    }

    @Override // com.jcraft.jsch.XDH
    public byte[] getSecret(byte[] bArr) throws InvalidKeyException {
        byte[] bArr2 = new byte[this.keylen];
        if (this.name.equals("X25519")) {
            try {
                try {
                    ((X25519PrivateKeyParameters) this.privateKey).generateSecret(new X25519PublicKeyParameters(bArr, 0), bArr2, 0);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            } catch (Exception e2) {
                throw new InvalidKeyException(e2);
            }
        } else {
            try {
                try {
                    ((X448PrivateKeyParameters) this.privateKey).generateSecret(new X448PublicKeyParameters(bArr, 0), bArr2, 0);
                } catch (Exception e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (Exception e4) {
                throw new InvalidKeyException(e4);
            }
        }
        return bArr2;
    }

    @Override // com.jcraft.jsch.XDH
    public void init(String str, int i) throws NoSuchAlgorithmException {
        X25519PrivateKeyParameters x448PrivateKeyParameters;
        if (!str.equals("X25519") && !str.equals("X448")) {
            throw new NoSuchAlgorithmException("invalid curve ".concat(str));
        }
        this.keylen = i;
        this.name = str;
        if (str.equals("X25519")) {
            x448PrivateKeyParameters = new X25519PrivateKeyParameters(new SecureRandom());
            this.Q_array = x448PrivateKeyParameters.generatePublicKey().getEncoded();
        } else {
            x448PrivateKeyParameters = new X448PrivateKeyParameters(new SecureRandom());
            this.Q_array = x448PrivateKeyParameters.generatePublicKey().getEncoded();
        }
        this.privateKey = x448PrivateKeyParameters;
    }

    @Override // com.jcraft.jsch.XDH
    public boolean validate(byte[] bArr) {
        return bArr.length == this.keylen;
    }
}
