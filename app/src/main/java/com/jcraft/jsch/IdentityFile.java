package com.jcraft.jsch;

import o.AbstractC0043w;

/* JADX INFO: loaded from: classes.dex */
class IdentityFile implements Identity {
    private String identity;
    private KeyPair kpair;

    private IdentityFile(String str, KeyPair keyPair) {
        this.identity = str;
        this.kpair = keyPair;
    }

    public static IdentityFile newInstance(String str, String str2, JSch.InstanceLogger instanceLogger) {
        return new IdentityFile(str, KeyPair.load(instanceLogger, str, str2));
    }

    @Override // com.jcraft.jsch.Identity
    public void clear() {
        this.kpair.dispose();
        this.kpair = null;
    }

    @Override // com.jcraft.jsch.Identity
    public final /* synthetic */ boolean decrypt() {
        return AbstractC0043w.a(this);
    }

    @Override // com.jcraft.jsch.Identity
    public String getAlgName() {
        return this.kpair.getKeyTypeString();
    }

    public KeyPair getKeyPair() {
        return this.kpair;
    }

    @Override // com.jcraft.jsch.Identity
    public String getName() {
        return this.identity;
    }

    @Override // com.jcraft.jsch.Identity
    public byte[] getPublicKeyBlob() {
        return this.kpair.getPublicKeyBlob();
    }

    @Override // com.jcraft.jsch.Identity
    public byte[] getSignature(byte[] bArr) {
        return this.kpair.getSignature(bArr);
    }

    @Override // com.jcraft.jsch.Identity
    public boolean isEncrypted() {
        return this.kpair.isEncrypted();
    }

    @Override // com.jcraft.jsch.Identity
    public boolean setPassphrase(byte[] bArr) {
        return this.kpair.decrypt(bArr);
    }

    public static IdentityFile newInstance(String str, byte[] bArr, byte[] bArr2, JSch.InstanceLogger instanceLogger) {
        return new IdentityFile(str, KeyPair.load(instanceLogger, bArr, bArr2));
    }

    @Override // com.jcraft.jsch.Identity
    public byte[] getSignature(byte[] bArr, String str) {
        return this.kpair.getSignature(bArr, str);
    }
}
