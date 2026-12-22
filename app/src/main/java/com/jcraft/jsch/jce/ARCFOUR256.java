package com.jcraft.jsch.jce;

import com.jcraft.jsch.Cipher;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import o.AbstractC0010f;

/* JADX INFO: loaded from: classes.dex */
public class ARCFOUR256 implements Cipher {
    private static final int bsize = 32;
    private static final int ivsize = 8;
    private static final int skip = 1536;
    private javax.crypto.Cipher cipher;

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ void doFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        AbstractC0010f.a(this, bArr, i, i2, bArr2, i3);
    }

    @Override // com.jcraft.jsch.Cipher
    public int getBlockSize() {
        return bsize;
    }

    @Override // com.jcraft.jsch.Cipher
    public int getIVSize() {
        return 8;
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ int getTagSize() {
        return AbstractC0010f.b(this);
    }

    @Override // com.jcraft.jsch.Cipher
    public void init(int i, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr.length > bsize) {
            byte[] bArr3 = new byte[bsize];
            System.arraycopy(bArr, 0, bArr3, 0, bsize);
            bArr = bArr3;
        }
        try {
            this.cipher = javax.crypto.Cipher.getInstance("RC4");
            this.cipher.init(i == 0 ? 1 : 2, new SecretKeySpec(bArr, "RC4"));
            byte[] bArr4 = new byte[1];
            for (int i2 = 0; i2 < skip; i2++) {
                this.cipher.update(bArr4, 0, 1, bArr4, 0);
            }
        } catch (Exception e) {
            this.cipher = null;
            throw e;
        }
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ boolean isAEAD() {
        return AbstractC0010f.c(this);
    }

    @Override // com.jcraft.jsch.Cipher
    public boolean isCBC() {
        return false;
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ boolean isChaCha20() {
        return AbstractC0010f.d(this);
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ void update(int i) {
        AbstractC0010f.e(this, i);
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ void updateAAD(byte[] bArr, int i, int i2) {
        AbstractC0010f.f(this, bArr, i, i2);
    }

    @Override // com.jcraft.jsch.Cipher
    public void update(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        this.cipher.update(bArr, i, i2, bArr2, i3);
    }
}
