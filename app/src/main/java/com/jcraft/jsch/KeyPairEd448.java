package com.jcraft.jsch;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class KeyPairEd448 extends KeyPairEdDSA {
    private static int keySize = 57;

    public KeyPairEd448(JSch.InstanceLogger instanceLogger) {
        this(instanceLogger, null, null);
    }

    public static KeyPair fromSSHAgent(JSch.InstanceLogger instanceLogger, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(4, "invalid key format");
        KeyPairEd448 keyPairEd448 = new KeyPairEd448(instanceLogger, bytes[1], Arrays.copyOf(bytes[2], keySize));
        keyPairEd448.publicKeyComment = Util.byte2str(bytes[3]);
        keyPairEd448.vendor = 0;
        return keyPairEd448;
    }

    @Override // com.jcraft.jsch.KeyPairEdDSA
    public String getJceName() {
        return "Ed448";
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeySize() {
        return keySize;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        return 6;
    }

    @Override // com.jcraft.jsch.KeyPairEdDSA
    public String getSshName() {
        return "ssh-ed448";
    }

    public KeyPairEd448(JSch.InstanceLogger instanceLogger, byte[] bArr, byte[] bArr2) {
        super(instanceLogger, bArr, bArr2);
    }
}
