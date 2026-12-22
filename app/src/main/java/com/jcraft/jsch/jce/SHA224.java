package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class SHA224 implements HASH {
    MessageDigest md;

    @Override // com.jcraft.jsch.HASH
    public byte[] digest() {
        return this.md.digest();
    }

    @Override // com.jcraft.jsch.HASH
    public int getBlockSize() {
        return 28;
    }

    @Override // com.jcraft.jsch.HASH
    public void init() {
        this.md = MessageDigest.getInstance("SHA-224");
    }

    @Override // com.jcraft.jsch.HASH
    public String name() {
        return "SHA224";
    }

    @Override // com.jcraft.jsch.HASH
    public void update(byte[] bArr, int i, int i2) {
        this.md.update(bArr, i, i2);
    }
}
