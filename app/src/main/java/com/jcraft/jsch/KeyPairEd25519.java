package com.jcraft.jsch;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class KeyPairEd25519 extends KeyPairEdDSA {
    private static int keySize = 32;

    public KeyPairEd25519(JSch.InstanceLogger instanceLogger) {
        this(instanceLogger, null, null);
    }

    public static KeyPair fromSSHAgent(JSch.InstanceLogger instanceLogger, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(4, "invalid key format");
        KeyPairEd25519 keyPairEd25519 = new KeyPairEd25519(instanceLogger, bytes[1], Arrays.copyOf(bytes[2], keySize));
        keyPairEd25519.publicKeyComment = Util.byte2str(bytes[3]);
        keyPairEd25519.vendor = 0;
        return keyPairEd25519;
    }

    @Override // com.jcraft.jsch.KeyPairEdDSA
    public String getJceName() {
        return "Ed25519";
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeySize() {
        return keySize;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        return 5;
    }

    @Override // com.jcraft.jsch.KeyPairEdDSA
    public String getSshName() {
        return "ssh-ed25519";
    }

    public KeyPairEd25519(JSch.InstanceLogger instanceLogger, byte[] bArr, byte[] bArr2) {
        super(instanceLogger, bArr, bArr2);
    }
}
