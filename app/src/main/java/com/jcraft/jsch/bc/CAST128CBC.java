package com.jcraft.jsch.bc;

import com.jcraft.jsch.Cipher;
import o.AbstractC0010f;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DefaultBufferedBlockCipher;
import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes.dex */
public class CAST128CBC implements Cipher {
    private static final int bsize = 16;
    private static final int ivsize = 8;
    private BufferedBlockCipher cipher;

    @Override // com.jcraft.jsch.Cipher
    public final /* synthetic */ void doFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        AbstractC0010f.a(this, bArr, i, i2, bArr2, i3);
    }

    @Override // com.jcraft.jsch.Cipher
    public int getBlockSize() {
        return 16;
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
        if (bArr2.length > 8) {
            byte[] bArr3 = new byte[8];
            System.arraycopy(bArr2, 0, bArr3, 0, 8);
            bArr2 = bArr3;
        }
        if (bArr.length > 16) {
            byte[] bArr4 = new byte[16];
            System.arraycopy(bArr, 0, bArr4, 0, 16);
            bArr = bArr4;
        }
        try {
            ParametersWithIV parametersWithIV = new ParametersWithIV(new KeyParameter(bArr, 0, bArr.length), bArr2, 0, bArr2.length);
            DefaultBufferedBlockCipher defaultBufferedBlockCipher = new DefaultBufferedBlockCipher(CBCBlockCipher.newInstance(new CAST5Engine()));
            this.cipher = defaultBufferedBlockCipher;
            defaultBufferedBlockCipher.init(i == 0, parametersWithIV);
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
        return true;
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
    public void update(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        this.cipher.processBytes(bArr, i, i2, bArr2, i3);
    }
}
