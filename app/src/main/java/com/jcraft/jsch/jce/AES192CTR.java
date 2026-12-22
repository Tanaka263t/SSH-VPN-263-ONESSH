package com.jcraft.jsch.jce;

import com.jcraft.jsch.Cipher;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import o.AbstractC0010f;

/* JADX INFO: loaded from: classes.dex */
public class AES192CTR implements Cipher {
    private static final int bsize = 24;
    private static final int ivsize = 16;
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
        return 16;
    }

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ int getTagSize() {
        return AbstractC0010f.b(this);
    }

    @Override // com.jcraft.jsch.Cipher
    public void init(int i, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr2.length > 16) {
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArr2, 0, bArr3, 0, 16);
            bArr2 = bArr3;
        }
        if (bArr.length > bsize) {
            byte[] bArr4 = new byte[bsize];
            System.arraycopy(bArr, 0, bArr4, 0, bsize);
            bArr = bArr4;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CTR/NoPadding");
            this.cipher = cipher;
            cipher.init(i == 0 ? 1 : 2, secretKeySpec, new IvParameterSpec(bArr2));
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
