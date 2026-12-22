package com.jcraft.jsch;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class KeyPairECDSA extends KeyPair {
    private int key_size;
    private byte[] name;
    private byte[] prv_array;
    private byte[] r_array;
    private byte[] s_array;
    private static byte[][] oids = {new byte[]{6, 8, 42, -122, 72, -50, 61, 3, 1, 7}, new byte[]{6, 5, 43, -127, 4, 0, 34}, new byte[]{6, 5, 43, -127, 4, 0, 35}};
    private static String[] names = {"nistp256", "nistp384", "nistp521"};
    private static final byte[] begin = Util.str2byte("-----BEGIN EC PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END EC PRIVATE KEY-----");

    public KeyPairECDSA(JSch.InstanceLogger instanceLogger) {
        this(instanceLogger, null, null, null, null);
    }

    public static byte[][] fromPoint(byte[] bArr) {
        byte b;
        int i = 0;
        do {
            b = bArr[i];
            i++;
        } while (b != 4);
        int length = (bArr.length - i) / 2;
        byte[] bArr2 = new byte[length];
        int length2 = (bArr.length - i) / 2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, i, bArr2, 0, length);
        System.arraycopy(bArr, i + length, bArr3, 0, length2);
        return new byte[][]{bArr2, bArr3};
    }

    public static KeyPair fromSSHAgent(JSch.InstanceLogger instanceLogger, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(5, "invalid key format");
        byte[] bArr = bytes[1];
        byte[][] bArrFromPoint = fromPoint(bytes[2]);
        KeyPairECDSA keyPairECDSA = new KeyPairECDSA(instanceLogger, bArr, bArrFromPoint[0], bArrFromPoint[1], bytes[3]);
        keyPairECDSA.publicKeyComment = Util.byte2str(bytes[4]);
        keyPairECDSA.vendor = 0;
        return keyPairECDSA;
    }

    public static byte[] toPoint(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + 1 + bArr2.length];
        bArr3[0] = 4;
        System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length + 1, bArr2.length);
        return bArr3;
    }

    @Override // com.jcraft.jsch.KeyPair
    public void dispose() {
        super.dispose();
        Util.bzero(this.prv_array);
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] forSSHAgent() throws JSchException {
        if (isEncrypted()) {
            throw new JSchException("key is encrypted.");
        }
        Buffer buffer = new Buffer();
        buffer.putString(Util.str2byte("ecdsa-sha2-" + Util.byte2str(this.name)));
        buffer.putString(this.name);
        buffer.putString(toPoint(this.r_array, this.s_array));
        buffer.putString(this.prv_array);
        buffer.putString(Util.str2byte(this.publicKeyComment));
        int length = buffer.getLength();
        byte[] bArr = new byte[length];
        buffer.getByte(bArr, 0, length);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    public void generate(int i) throws JSchException {
        char c;
        this.key_size = i;
        try {
            KeyPairGenECDSA keyPairGenECDSA = (KeyPairGenECDSA) Class.forName(JSch.getConfig("keypairgen.ecdsa")).asSubclass(KeyPairGenECDSA.class).getDeclaredConstructor(null).newInstance(null);
            keyPairGenECDSA.init(i);
            this.prv_array = keyPairGenECDSA.getD();
            this.r_array = keyPairGenECDSA.getR();
            this.s_array = keyPairGenECDSA.getS();
            String[] strArr = names;
            byte[] bArr = this.prv_array;
            if (bArr.length >= 64) {
                c = 2;
            } else {
                c = bArr.length >= 48 ? (char) 1 : (char) 0;
            }
            this.name = Util.str2byte(strArr[c]);
        } catch (Exception e) {
            throw new JSchException(e.toString(), e);
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getBegin() {
        return begin;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getEnd() {
        return end;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeySize() {
        return this.key_size;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        return 3;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getKeyTypeName() {
        return Util.str2byte("ecdsa-sha2-" + Util.byte2str(this.name));
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPrivateKey() {
        char c;
        byte[] bArr = {1};
        byte[][] bArr2 = oids;
        byte[] bArr3 = this.r_array;
        if (bArr3.length >= 64) {
            c = 2;
        } else {
            c = bArr3.length >= 48 ? (char) 1 : (char) 0;
        }
        byte[] bArr4 = bArr2[c];
        byte[] point = toPoint(bArr3, this.s_array);
        int i = ((point.length + 1) & 128) == 0 ? 3 : 4;
        int length = point.length + i;
        byte[] bArr5 = new byte[length];
        System.arraycopy(point, 0, bArr5, i, point.length);
        bArr5[0] = 3;
        if (i == 3) {
            bArr5[1] = (byte) (point.length + 1);
        } else {
            bArr5[1] = -127;
            bArr5[2] = (byte) (point.length + 1);
        }
        int iCountLength = countLength(length) + countLength(bArr4.length) + countLength(this.prv_array.length) + countLength(1) + 3 + this.prv_array.length + 1 + bArr4.length + 1 + length;
        byte[] bArr6 = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeDATA(bArr6, (byte) -95, writeDATA(bArr6, (byte) -96, writeOCTETSTRING(bArr6, writeINTEGER(bArr6, writeSEQUENCE(bArr6, 0, iCountLength), bArr), this.prv_array), bArr4), bArr5);
        return bArr6;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        if (this.r_array == null) {
            return null;
        }
        byte[] bArrStr2byte = Util.str2byte("ecdsa-sha2-" + Util.byte2str(this.name));
        byte[] bArr = this.name;
        byte[] bArr2 = this.r_array;
        byte[][] bArr3 = {bArrStr2byte, bArr, new byte[bArr2.length + 1 + this.s_array.length]};
        byte[] bArr4 = bArr3[2];
        bArr4[0] = 4;
        System.arraycopy(bArr2, 0, bArr4, 1, bArr2.length);
        byte[] bArr5 = this.s_array;
        System.arraycopy(bArr5, 0, bArr3[2], this.r_array.length + 1, bArr5.length);
        return Buffer.fromBytes(bArr3).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + Util.byte2str(this.name))).asSubclass(SignatureECDSA.class).getDeclaredConstructor(null).newInstance(null);
            signatureECDSA.init();
            signatureECDSA.setPrvKey(this.prv_array);
            signatureECDSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{Util.str2byte("ecdsa-sha2-" + Util.byte2str(this.name)), signatureECDSA.sign()}).buffer;
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to generate signature", e);
            }
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + Util.byte2str(this.name))).asSubclass(SignatureECDSA.class).getDeclaredConstructor(null).newInstance(null);
            signatureECDSA.init();
            if (this.r_array == null && this.s_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                buffer.getString();
                byte[][] bArrFromPoint = fromPoint(buffer.getString());
                this.r_array = bArrFromPoint[0];
                this.s_array = bArrFromPoint[1];
            }
            signatureECDSA.setPubKey(this.r_array, this.s_array);
            return signatureECDSA;
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to create verifier", e);
            }
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public boolean parse(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            int i5 = this.vendor;
            if (i5 == 1) {
                return false;
            }
            if (i5 != 2 && i5 != 5) {
                if (i5 == 4) {
                    Buffer buffer = new Buffer(bArr);
                    if (buffer.getInt() != buffer.getInt()) {
                        throw new JSchException("check failed");
                    }
                    Util.byte2str(buffer.getString());
                    this.name = buffer.getString();
                    if (!Arrays.asList(names).contains(Util.byte2str(this.name))) {
                        throw new IllegalArgumentException("unknown curve name " + Util.byte2str(this.name));
                    }
                    int i6 = buffer.getInt();
                    buffer.getByte();
                    int i7 = i6 - 1;
                    int i8 = i7 / 2;
                    byte[] bArr2 = new byte[i8];
                    byte[] bArr3 = new byte[i7 / 2];
                    buffer.getByte(bArr2);
                    buffer.getByte(bArr3);
                    this.prv_array = buffer.getString();
                    this.publicKeyComment = Util.byte2str(buffer.getString());
                    this.r_array = bArr2;
                    this.s_array = bArr3;
                    if (i8 >= 64) {
                        i4 = 521;
                    } else {
                        i4 = i8 >= 48 ? 384 : 256;
                    }
                    this.key_size = i4;
                    return true;
                }
                if (bArr[0] != 48) {
                    return false;
                }
                byte b = bArr[1];
                if ((b & 128) != 0) {
                    int i9 = b & 127;
                    i2 = 2;
                    while (true) {
                        int i10 = i9 - 1;
                        if (i9 <= 0) {
                            break;
                        }
                        int i11 = i2 + 1;
                        byte b2 = bArr[i2];
                        i2 = i11;
                        i9 = i10;
                    }
                } else {
                    i2 = 2;
                }
                if (bArr[i2] != 2) {
                    return false;
                }
                int i12 = i2 + 1;
                int i13 = i2 + 2;
                int i14 = bArr[i12];
                int i15 = i14 & 255;
                if ((i14 & 128) != 0) {
                    int i16 = i14 & 127;
                    i15 = 0;
                    while (true) {
                        int i17 = i16 - 1;
                        if (i16 <= 0) {
                            break;
                        }
                        int i18 = (i15 << 8) + (bArr[i13] & 255);
                        i13++;
                        i15 = i18;
                        i16 = i17;
                    }
                }
                int i19 = i13 + i15;
                int i20 = i19 + 1;
                int i21 = i19 + 2;
                int i22 = bArr[i20];
                int i23 = i22 & 255;
                if ((i22 & 128) != 0) {
                    int i24 = i22 & 127;
                    i23 = 0;
                    while (true) {
                        int i25 = i24 - 1;
                        if (i24 <= 0) {
                            break;
                        }
                        int i26 = (i23 << 8) + (bArr[i21] & 255);
                        i21++;
                        i23 = i26;
                        i24 = i25;
                    }
                }
                byte[] bArr4 = new byte[i23];
                this.prv_array = bArr4;
                System.arraycopy(bArr, i21, bArr4, 0, i23);
                int i27 = i21 + i23;
                int i28 = i27 + 1;
                int i29 = i27 + 2;
                int i30 = bArr[i28];
                int i31 = i30 & 255;
                if ((i30 & 128) != 0) {
                    int i32 = i30 & 127;
                    i31 = 0;
                    while (true) {
                        int i33 = i32 - 1;
                        if (i32 <= 0) {
                            break;
                        }
                        int i34 = (i31 << 8) + (bArr[i29] & 255);
                        i29++;
                        i31 = i34;
                        i32 = i33;
                    }
                }
                byte[] bArr5 = new byte[i31];
                System.arraycopy(bArr, i29, bArr5, 0, i31);
                int i35 = i29 + i31;
                int i36 = 0;
                while (true) {
                    byte[][] bArr6 = oids;
                    if (i36 >= bArr6.length) {
                        break;
                    }
                    if (Util.array_equals(bArr6[i36], bArr5)) {
                        this.name = Util.str2byte(names[i36]);
                        break;
                    }
                    i36++;
                }
                int i37 = i35 + 1;
                int i38 = i35 + 2;
                int i39 = bArr[i37];
                int i40 = i39 & 255;
                if ((i39 & 128) != 0) {
                    int i41 = i39 & 127;
                    i40 = 0;
                    while (true) {
                        int i42 = i41 - 1;
                        if (i41 <= 0) {
                            break;
                        }
                        int i43 = (i40 << 8) + (bArr[i38] & 255);
                        i38++;
                        i40 = i43;
                        i41 = i42;
                    }
                }
                byte[] bArr7 = new byte[i40];
                System.arraycopy(bArr, i38, bArr7, 0, i40);
                byte[][] bArrFromPoint = fromPoint(bArr7);
                this.r_array = bArrFromPoint[0];
                this.s_array = bArrFromPoint[1];
                byte[] bArr8 = this.prv_array;
                if (bArr8 != null) {
                    if (bArr8.length >= 64) {
                        i3 = 521;
                    } else {
                        i3 = bArr8.length >= 48 ? 384 : 256;
                    }
                    this.key_size = i3;
                }
                return true;
            }
            Buffer buffer2 = new Buffer(bArr);
            buffer2.skip(bArr.length);
            try {
                byte[] bArr9 = buffer2.getBytes(1, "")[0];
                this.prv_array = bArr9;
                if (bArr9.length >= 64) {
                    i = 521;
                } else {
                    i = bArr9.length >= 48 ? 384 : 256;
                }
                this.key_size = i;
                return true;
            } catch (JSchException e) {
                if (this.instLogger.getLogger().isEnabled(3)) {
                    this.instLogger.getLogger().log(3, "failed to parse key", e);
                }
                return false;
            }
        } catch (Exception e2) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to parse key", e2);
            }
            return false;
        }
    }

    public KeyPairECDSA(JSch.InstanceLogger instanceLogger, byte[] bArr) {
        this(instanceLogger, null, null, null, null);
        if (bArr != null) {
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 11, bArr2, 0, 8);
            if (Util.array_equals(bArr2, Util.str2byte("nistp384"))) {
                this.key_size = 384;
                this.name = bArr2;
            }
            if (Util.array_equals(bArr2, Util.str2byte("nistp521"))) {
                this.key_size = 521;
                this.name = bArr2;
            }
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr, String str) {
        return getSignature(bArr);
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier(String str) {
        return getVerifier();
    }

    public KeyPairECDSA(JSch.InstanceLogger instanceLogger, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(instanceLogger);
        this.name = Util.str2byte(names[0]);
        int i = 256;
        this.key_size = 256;
        if (bArr != null) {
            this.name = bArr;
        }
        this.r_array = bArr2;
        this.s_array = bArr3;
        this.prv_array = bArr4;
        if (bArr4 != null) {
            if (bArr4.length >= 64) {
                i = 521;
            } else if (bArr4.length >= 48) {
                i = 384;
            }
            this.key_size = i;
        }
    }
}
