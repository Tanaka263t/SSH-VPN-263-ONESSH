package com.jcraft.jsch;

import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class KeyPairPKCS8 extends KeyPair {
    private KeyPair kpair;
    private static final byte[] rsaEncryption = {42, -122, 72, -122, -9, 13, 1, 1, 1};
    private static final byte[] dsaEncryption = {42, -122, 72, -50, 56, 4, 1};
    private static final byte[] ecPublicKey = {42, -122, 72, -50, 61, 2, 1};
    private static final byte[] ed25519 = {43, 101, 112};
    private static final byte[] ed448 = {43, 101, 113};
    private static final byte[] secp256r1 = {42, -122, 72, -50, 61, 3, 1, 7};
    private static final byte[] secp384r1 = {43, -127, 4, 0, 34};
    private static final byte[] secp521r1 = {43, -127, 4, 0, 35};
    private static final byte[] pbes2 = {42, -122, 72, -122, -9, 13, 1, 5, 13};
    private static final byte[] pbkdf2 = {42, -122, 72, -122, -9, 13, 1, 5, 12};
    private static final byte[] scrypt = {43, 6, 1, 4, 1, -38, 71, 4, 11};
    private static final byte[] hmacWithSha1 = {42, -122, 72, -122, -9, 13, 2, 7};
    private static final byte[] hmacWithSha224 = {42, -122, 72, -122, -9, 13, 2, 8};
    private static final byte[] hmacWithSha256 = {42, -122, 72, -122, -9, 13, 2, 9};
    private static final byte[] hmacWithSha384 = {42, -122, 72, -122, -9, 13, 2, 10};
    private static final byte[] hmacWithSha512 = {42, -122, 72, -122, -9, 13, 2, 11};
    private static final byte[] hmacWithSha512224 = {42, -122, 72, -122, -9, 13, 2, 12};
    private static final byte[] hmacWithSha512256 = {42, -122, 72, -122, -9, 13, 2, 13};
    private static final byte[] aes128cbc = {96, -122, 72, 1, 101, 3, 4, 1, 2};
    private static final byte[] aes192cbc = {96, -122, 72, 1, 101, 3, 4, 1, 22};
    private static final byte[] aes256cbc = {96, -122, 72, 1, 101, 3, 4, 1, 42};
    private static final byte[] descbc = {43, 14, 3, 2, 7};
    private static final byte[] des3cbc = {42, -122, 72, -122, -9, 13, 3, 7};
    private static final byte[] rc2cbc = {42, -122, 72, -122, -9, 13, 3, 2};
    private static final byte[] rc5cbc = {42, -122, 72, -122, -9, 13, 3, 9};
    private static final byte[] pbeWithMD2AndDESCBC = {42, -122, 72, -122, -9, 13, 1, 5, 1};
    private static final byte[] pbeWithMD2AndRC2CBC = {42, -122, 72, -122, -9, 13, 1, 5, 4};
    private static final byte[] pbeWithMD5AndDESCBC = {42, -122, 72, -122, -9, 13, 1, 5, 3};
    private static final byte[] pbeWithMD5AndRC2CBC = {42, -122, 72, -122, -9, 13, 1, 5, 6};
    private static final byte[] pbeWithSHA1AndDESCBC = {42, -122, 72, -122, -9, 13, 1, 5, 10};
    private static final byte[] pbeWithSHA1AndRC2CBC = {42, -122, 72, -122, -9, 13, 1, 5, 11};
    private static final byte[] begin = Util.str2byte("-----BEGIN DSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END DSA PRIVATE KEY-----");

    public KeyPairPKCS8(JSch.InstanceLogger instanceLogger) {
        super(instanceLogger);
        this.kpair = null;
    }

    public static Cipher getCipher(byte[] bArr, KeyPair.ASN1 asn1, byte[][] bArr2) throws JSchException, KeyPair.ASN1Exception {
        String str;
        if (Util.array_equals(bArr, aes128cbc)) {
            str = "aes128-cbc";
        } else if (Util.array_equals(bArr, aes192cbc)) {
            str = "aes192-cbc";
        } else if (Util.array_equals(bArr, aes256cbc)) {
            str = "aes256-cbc";
        } else {
            if (Util.array_equals(bArr, descbc)) {
                throw new JSchException("unsupported cipher function: des-cbc");
            }
            if (Util.array_equals(bArr, des3cbc)) {
                throw new JSchException("unsupported cipher function: 3des-cbc");
            }
            if (Util.array_equals(bArr, rc2cbc)) {
                throw new JSchException("unsupported cipher function: rc2-cbc");
            }
            if (Util.array_equals(bArr, rc5cbc)) {
                throw new JSchException("unsupported cipher function: rc5-cbc");
            }
            str = null;
        }
        if (str == null) {
            throw new JSchException("unsupported cipher function oid: " + Util.toHex(bArr));
        }
        if (!asn1.isOCTETSTRING()) {
            throw new KeyPair.ASN1Exception();
        }
        bArr2[0] = asn1.getContent();
        try {
            return (Cipher) Class.forName(JSch.getConfig(str)).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new JSchException(str.concat(" is not supported"), e);
        }
    }

    public static PBKDF2 getPBKDF2(String str) throws JSchException {
        try {
            return (PBKDF2) Class.forName(JSch.getConfig(str)).asSubclass(PBKDF2.class).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new JSchException(str + " is not supported", e);
        }
    }

    public static String getPBKDF2Name(byte[] bArr) throws JSchException {
        String str;
        if (bArr == null || Util.array_equals(bArr, hmacWithSha1)) {
            str = "pbkdf2-hmac-sha1";
        } else if (Util.array_equals(bArr, hmacWithSha224)) {
            str = "pbkdf2-hmac-sha224";
        } else if (Util.array_equals(bArr, hmacWithSha256)) {
            str = "pbkdf2-hmac-sha256";
        } else if (Util.array_equals(bArr, hmacWithSha384)) {
            str = "pbkdf2-hmac-sha384";
        } else if (Util.array_equals(bArr, hmacWithSha512)) {
            str = "pbkdf2-hmac-sha512";
        } else if (Util.array_equals(bArr, hmacWithSha512224)) {
            str = "pbkdf2-hmac-sha512-224";
        } else {
            str = Util.array_equals(bArr, hmacWithSha512256) ? "pbkdf2-hmac-sha512-256" : null;
        }
        if (str != null) {
            return str;
        }
        throw new JSchException("unsupported pbkdf2 function oid: " + Util.toHex(bArr));
    }

    public static SCrypt getSCrypt() throws JSchException {
        try {
            return (SCrypt) Class.forName(JSch.getConfig("scrypt")).asSubclass(SCrypt.class).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new JSchException("scrypt is not supported", e);
        }
    }

    public static int parseASN1IntegerAsInt(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(bArr);
        if (bigInteger.bitLength() <= 31) {
            return bigInteger.intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    /* JADX WARN: Code duplicated, block: B:227:0x03ac */
    /* JADX WARN: Code duplicated, block: B:235:0x03e1 */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x03ac, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jcraft.jsch.KeyPair
    public boolean decrypt(byte[] bArr) throws Throwable {
        Throwable th;
        byte[] bArr2;
        Exception exc;
        byte[] bArr3;
        byte[] bArr4;
        KeyPair.ASN1Exception aSN1Exception;
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9;
        byte[] bArr10;
        String str;
        String pBKDF2Name;
        KDF kdf;
        KeyPair.ASN1 asn1;
        byte[] content;
        byte[] bArr11 = bArr;
        boolean zIsEncrypted = isEncrypted();
        if (!zIsEncrypted) {
            return true;
        }
        if (bArr11 == null) {
            return !isEncrypted();
        }
        try {
            try {
                KeyPair.ASN1 asn2 = new KeyPair.ASN1(this.data);
                if (!asn2.isSEQUENCE()) {
                    throw new KeyPair.ASN1Exception();
                }
                KeyPair.ASN1[] contents = asn2.getContents();
                if (contents.length != 2) {
                    throw new KeyPair.ASN1Exception();
                }
                if (!contents[0].isSEQUENCE()) {
                    throw new KeyPair.ASN1Exception();
                }
                if (!contents[1].isOCTETSTRING()) {
                    throw new KeyPair.ASN1Exception();
                }
                byte[] content2 = contents[1].getContent();
                try {
                    KeyPair.ASN1[] contents2 = contents[0].getContents();
                    if (contents2.length != 2) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents2[0].isOBJECT()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents2[1].isSEQUENCE()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    byte[] content3 = contents2[0].getContent();
                    KeyPair.ASN1 asn3 = contents2[1];
                    if (!Util.array_equals(content3, pbes2)) {
                        if (Util.array_equals(content3, pbeWithMD2AndDESCBC)) {
                            str = "pbeWithMD2AndDES-CBC unsupported";
                        } else if (Util.array_equals(content3, pbeWithMD2AndRC2CBC)) {
                            str = "pbeWithMD2AndRC2-CBC unsupported";
                        } else if (Util.array_equals(content3, pbeWithMD5AndDESCBC)) {
                            str = "pbeWithMD5AndDES-CBC unsupported";
                        } else if (Util.array_equals(content3, pbeWithMD5AndRC2CBC)) {
                            str = "pbeWithMD5AndRC2-CBC unsupported";
                        } else if (Util.array_equals(content3, pbeWithSHA1AndDESCBC)) {
                            str = "pbeWithSHA1AndDES-CBC unsupported";
                        } else if (Util.array_equals(content3, pbeWithSHA1AndRC2CBC)) {
                            str = "pbeWithSHA1AndRC2-CBC unsupported";
                        } else {
                            str = "unsupported encryption oid: " + Util.toHex(content3);
                        }
                        throw new JSchException(str);
                    }
                    KeyPair.ASN1[] contents3 = asn3.getContents();
                    if (contents3.length != 2) {
                        throw new KeyPair.ASN1Exception();
                    }
                    KeyPair.ASN1 asn4 = contents3[0];
                    KeyPair.ASN1 asn5 = contents3[1];
                    if (!asn4.isSEQUENCE()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!asn5.isSEQUENCE()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    KeyPair.ASN1[] contents4 = asn5.getContents();
                    if (contents4.length != 2) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents4[0].isOBJECT()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    byte[] content4 = contents4[0].getContent();
                    KeyPair.ASN1 asn6 = contents4[1];
                    KeyPair.ASN1[] contents5 = asn4.getContents();
                    if (contents5.length != 2) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents5[0].isOBJECT()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents5[1].isSEQUENCE()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    byte[] content5 = contents5[0].getContent();
                    if (Util.array_equals(content5, pbkdf2)) {
                        KeyPair.ASN1 asn7 = contents5[1];
                        if (!asn7.isSEQUENCE()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        KeyPair.ASN1[] contents6 = asn7.getContents();
                        if (contents6.length < 2 || contents6.length > 4) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents6[0].isOCTETSTRING()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents6[1].isINTEGER()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (contents6.length == 4) {
                            if (!contents6[2].isINTEGER()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            if (!contents6[3].isSEQUENCE()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            asn1 = contents6[3];
                        } else if (contents6.length != 3) {
                            asn1 = null;
                        } else if (contents6[2].isSEQUENCE()) {
                            asn1 = contents6[2];
                        } else {
                            if (!contents6[2].isINTEGER()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            asn1 = null;
                        }
                        byte[] content6 = contents6[0].getContent();
                        int aSN1IntegerAsInt = parseASN1IntegerAsInt(contents6[1].getContent());
                        if (asn1 != null) {
                            KeyPair.ASN1[] contents7 = asn1.getContents();
                            if (contents7.length != 2) {
                                throw new KeyPair.ASN1Exception();
                            }
                            if (!contents7[0].isOBJECT()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            if (!contents7[1].isNULL()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            content = contents7[0].getContent();
                        } else {
                            content = null;
                        }
                        pBKDF2Name = getPBKDF2Name(content);
                        PBKDF2 pbkdf3 = getPBKDF2(pBKDF2Name);
                        pbkdf3.init(content6, aSN1IntegerAsInt);
                        kdf = pbkdf3;
                    } else {
                        if (!Util.array_equals(content5, scrypt)) {
                            throw new JSchException("unsupported kdf oid: " + Util.toHex(content5));
                        }
                        KeyPair.ASN1[] contents8 = contents5[1].getContents();
                        if (contents8.length < 4 || contents8.length > 5) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents8[0].isOCTETSTRING()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents8[1].isINTEGER()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents8[2].isINTEGER()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (!contents8[3].isINTEGER()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        if (contents8.length > 4 && !contents8[4].isINTEGER()) {
                            throw new KeyPair.ASN1Exception();
                        }
                        byte[] content7 = contents8[0].getContent();
                        int aSN1IntegerAsInt2 = parseASN1IntegerAsInt(contents8[1].getContent());
                        int aSN1IntegerAsInt3 = parseASN1IntegerAsInt(contents8[2].getContent());
                        int aSN1IntegerAsInt4 = parseASN1IntegerAsInt(contents8[3].getContent());
                        SCrypt sCrypt = getSCrypt();
                        sCrypt.init(content7, aSN1IntegerAsInt2, aSN1IntegerAsInt3, aSN1IntegerAsInt4);
                        pBKDF2Name = "scrypt";
                        kdf = sCrypt;
                    }
                    byte[][] bArr12 = new byte[1][];
                    Cipher cipher = getCipher(content4, asn6, bArr12);
                    byte[] bArr13 = bArr12[0];
                    byte[] key = kdf.getKey(bArr11, cipher.getBlockSize());
                    try {
                        if (key == null) {
                            throw new JSchException("failed to generate key from KDF " + pBKDF2Name);
                        }
                        cipher.init(1, key, bArr13);
                        byte[] bArr14 = new byte[content2.length];
                        try {
                            cipher.update(content2, 0, content2.length, bArr14, 0);
                            if (!parse(bArr14)) {
                                throw new JSchException("failed to parse decrypted key");
                            }
                            this.encrypted = false;
                            Util.bzero(this.data);
                            Util.bzero(content2);
                            Util.bzero(key);
                            Util.bzero(bArr14);
                            return true;
                        } catch (KeyPair.ASN1Exception e) {
                            aSN1Exception = e;
                            bArr9 = key;
                            bArr5 = bArr14;
                            bArr6 = content2;
                            if (this.instLogger.getLogger().isEnabled(3)) {
                                this.instLogger.getLogger().log(3, "PKCS8: failed to decrypt key: ASN1 parsing error", aSN1Exception);
                            }
                            Util.bzero(bArr6);
                            Util.bzero(bArr9);
                            Util.bzero(bArr5);
                            return false;
                        } catch (Exception e2) {
                            exc = e2;
                            bArr8 = key;
                            bArr3 = bArr14;
                            bArr4 = content2;
                            if (this.instLogger.getLogger().isEnabled(3)) {
                                this.instLogger.getLogger().log(3, "PKCS8: failed to decrypt key: " + exc.getMessage(), exc);
                            }
                            Util.bzero(bArr4);
                            Util.bzero(bArr8);
                            Util.bzero(bArr3);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            bArr7 = key;
                            bArr11 = bArr14;
                            bArr10 = content2;
                            Util.bzero(bArr10);
                            Util.bzero(bArr7);
                            Util.bzero(bArr11);
                            throw th;
                        }
                    } catch (KeyPair.ASN1Exception e3) {
                        aSN1Exception = e3;
                        bArr9 = key;
                        bArr6 = content2;
                        bArr5 = null;
                    } catch (Exception e4) {
                        exc = e4;
                        bArr8 = key;
                        bArr4 = content2;
                        bArr3 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bArr7 = key;
                        bArr10 = content2;
                        bArr11 = null;
                    }
                } catch (KeyPair.ASN1Exception e5) {
                    aSN1Exception = e5;
                    bArr6 = content2;
                    bArr5 = null;
                    bArr9 = null;
                    if (this.instLogger.getLogger().isEnabled(3)) {
                        this.instLogger.getLogger().log(3, "PKCS8: failed to decrypt key: ASN1 parsing error", aSN1Exception);
                    }
                    Util.bzero(bArr6);
                    Util.bzero(bArr9);
                    Util.bzero(bArr5);
                    return false;
                } catch (Exception e6) {
                    exc = e6;
                    bArr4 = content2;
                    bArr3 = null;
                    bArr8 = null;
                    if (this.instLogger.getLogger().isEnabled(3)) {
                        this.instLogger.getLogger().log(3, "PKCS8: failed to decrypt key: " + exc.getMessage(), exc);
                    }
                    Util.bzero(bArr4);
                    Util.bzero(bArr8);
                    Util.bzero(bArr3);
                    return false;
                } catch (Throwable th4) {
                    th = th4;
                    bArr2 = content2;
                    bArr11 = null;
                    bArr7 = null;
                    bArr10 = bArr2;
                    Util.bzero(bArr10);
                    Util.bzero(bArr7);
                    Util.bzero(bArr11);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bArr10 = zIsEncrypted;
            }
        } catch (KeyPair.ASN1Exception e7) {
            aSN1Exception = e7;
            bArr5 = null;
            bArr6 = null;
        } catch (Exception e8) {
            exc = e8;
            bArr3 = null;
            bArr4 = null;
        } catch (Throwable th6) {
            th = th6;
            bArr11 = null;
            bArr2 = null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] forSSHAgent() {
        return this.kpair.forSSHAgent();
    }

    @Override // com.jcraft.jsch.KeyPair
    public void generate(int i) {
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
        return this.kpair.getKeySize();
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        KeyPair keyPair = this.kpair;
        if (keyPair != null) {
            return keyPair.getKeyType();
        }
        return 4;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getKeyTypeName() {
        KeyPair keyPair = this.kpair;
        return keyPair != null ? keyPair.getKeyTypeName() : new byte[0];
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPrivateKey() {
        return null;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        KeyPair keyPair = this.kpair;
        return keyPair != null ? keyPair.getPublicKeyBlob() : super.getPublicKeyBlob();
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        return this.kpair.getSignature(bArr);
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        return this.kpair.getVerifier();
    }

    /* JADX WARN: Code duplicated, block: B:290:0x04b8 */
    /* JADX WARN: Code duplicated, block: B:296:0x04e0 */
    /* JADX WARN: Code duplicated, block: B:300:0x04f0 */
    /* JADX WARN: Code duplicated, block: B:306:0x050b */
    /* JADX WARN: Code duplicated, block: B:310:0x051a */
    /* JADX WARN: Code duplicated, block: B:322:? */
    /* JADX WARN: Instruction removed from duplicated block: B:290:0x04b8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v3, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v66 */
    /* JADX WARN: Type inference failed for: r10v67 */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v70 */
    /* JADX WARN: Type inference failed for: r10v71 */
    /* JADX WARN: Type inference failed for: r10v72 */
    /* JADX WARN: Type inference failed for: r10v75 */
    /* JADX WARN: Type inference failed for: r10v76 */
    /* JADX WARN: Type inference failed for: r10v77 */
    /* JADX WARN: Type inference failed for: r10v78 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // com.jcraft.jsch.KeyPair
    public boolean parse(byte[] bArr) throws Throwable {
        Throwable th;
        byte[] bArr2;
        KeyPair keyPairDSA;
        ?? r10;
        Exception exc;
        ?? r11;
        KeyPair.ASN1Exception aSN1Exception;
        byte[] bArr3;
        KeyPair keyPairECDSA;
        Throwable th2;
        ?? r12;
        Exception e;
        ?? r13;
        ?? r14;
        String str;
        byte[] content;
        KeyPair.ASN1 asn1;
        byte[] bArr4;
        byte[] bArr5 = null;
        try {
            KeyPair.ASN1 asn2 = new KeyPair.ASN1(bArr);
            if (!asn2.isSEQUENCE()) {
                throw new KeyPair.ASN1Exception();
            }
            KeyPair.ASN1[] contents = asn2.getContents();
            if (contents.length >= 3) {
                ?? r15 = 4;
                ?? r16 = 4;
                ?? r17 = 4;
                if (contents.length <= 4) {
                    if (!contents[0].isINTEGER()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents[1].isSEQUENCE()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents[2].isOCTETSTRING()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (contents.length > 3 && !contents[3].isCONTEXTCONSTRUCTED(0)) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (parseASN1IntegerAsInt(contents[0].getContent()) != 0) {
                        throw new KeyPair.ASN1Exception();
                    }
                    KeyPair.ASN1 asn3 = contents[1];
                    KeyPair.ASN1 asn4 = contents[2];
                    KeyPair.ASN1[] contents2 = asn3.getContents();
                    if (contents2.length == 0) {
                        throw new KeyPair.ASN1Exception();
                    }
                    if (!contents2[0].isOBJECT()) {
                        throw new KeyPair.ASN1Exception();
                    }
                    byte[] content2 = contents2[0].getContent();
                    byte[] content3 = asn4.getContent();
                    try {
                        if (Util.array_equals(content2, rsaEncryption)) {
                            if (contents2.length != 2) {
                                throw new KeyPair.ASN1Exception();
                            }
                            if (!contents2[1].isNULL()) {
                                throw new KeyPair.ASN1Exception();
                            }
                            KeyPairRSA keyPairRSA = new KeyPairRSA(this.instLogger);
                            keyPairRSA.copy(this);
                            if (!keyPairRSA.parse(content3)) {
                                throw new JSchException("failed to parse RSA");
                            }
                            this.kpair = keyPairRSA;
                            Util.bzero(content3);
                            Util.bzero(null);
                            Util.bzero(null);
                            return true;
                        }
                        try {
                            if (Util.array_equals(content2, dsaEncryption)) {
                                ArrayList arrayList = new ArrayList(3);
                                if (contents2.length > 1 && contents2[1].isSEQUENCE()) {
                                    KeyPair.ASN1[] contents3 = contents2[1].getContents();
                                    if (contents3.length != 3) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents3[0].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents3[1].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents3[2].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    arrayList.add(contents3[0].getContent());
                                    arrayList.add(contents3[1].getContent());
                                    arrayList.add(contents3[2].getContent());
                                }
                                KeyPair.ASN1 asn5 = new KeyPair.ASN1(content3);
                                if (arrayList.size() == 0) {
                                    if (!asn5.isSEQUENCE()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    KeyPair.ASN1[] contents4 = asn5.getContents();
                                    if (contents4.length != 2) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents4[0].isSEQUENCE()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents4[1].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    byte[] content4 = contents4[1].getContent();
                                    KeyPair.ASN1[] contents5 = contents4[0].getContents();
                                    if (contents5.length != 3) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents5[0].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents5[1].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents5[2].isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    arrayList.add(contents5[0].getContent());
                                    arrayList.add(contents5[1].getContent());
                                    arrayList.add(contents5[2].getContent());
                                    content = content4;
                                } else {
                                    if (!asn5.isINTEGER()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    content = asn5.getContent();
                                }
                                byte[] bArr6 = (byte[]) arrayList.get(0);
                                byte[] bArr7 = (byte[]) arrayList.get(1);
                                byte[] bArr8 = (byte[]) arrayList.get(2);
                                keyPairDSA = new KeyPairDSA(this.instLogger, bArr6, bArr7, bArr8, new BigInteger(bArr8).modPow(new BigInteger(content), new BigInteger(bArr6)).toByteArray(), content);
                                try {
                                    byte[] privateKey = keyPairDSA.getPrivateKey();
                                    KeyPairDSA keyPairDSA2 = new KeyPairDSA(this.instLogger);
                                    keyPairDSA2.copy(this);
                                    if (!keyPairDSA2.parse(privateKey)) {
                                        throw new JSchException("failed to parse DSA");
                                    }
                                    this.kpair = keyPairDSA2;
                                    Util.bzero(content3);
                                    Util.bzero(content);
                                    Util.bzero(privateKey);
                                    keyPairDSA.dispose();
                                    return true;
                                } catch (KeyPair.ASN1Exception e2) {
                                    keyPairECDSA = keyPairDSA;
                                    bArr3 = null;
                                    bArr5 = content3;
                                    aSN1Exception = e2;
                                    r11 = content;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: ASN1 parsing error", aSN1Exception);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr3);
                                        if (keyPairECDSA != null) {
                                            keyPairECDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        keyPairDSA = keyPairECDSA;
                                        bArr2 = bArr3;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    bArr2 = null;
                                    r13 = content;
                                    bArr5 = content3;
                                    exc = e;
                                    r11 = r13;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: " + exc.getMessage(), exc);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr2);
                                        if (keyPairDSA != null) {
                                            keyPairDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    bArr4 = content;
                                    bArr2 = null;
                                    r12 = bArr4;
                                    bArr5 = content3;
                                    r10 = r12;
                                    Util.bzero(bArr5);
                                    Util.bzero(r10);
                                    Util.bzero(bArr2);
                                    if (keyPairDSA != null) {
                                        throw th;
                                    }
                                    keyPairDSA.dispose();
                                    throw th;
                                }
                            } else if (!Util.array_equals(content2, ecPublicKey)) {
                                byte[] bArr9 = ed25519;
                                if (!Util.array_equals(content2, bArr9) && !Util.array_equals(content2, ed448)) {
                                    throw new JSchException("unsupported privateKeyAlgorithm oid: " + Util.toHex(content2));
                                }
                                if (contents2.length != 1) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                KeyPair.ASN1 asn6 = new KeyPair.ASN1(content3);
                                if (!asn6.isOCTETSTRING()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                byte[] content5 = asn6.getContent();
                                try {
                                    KeyPair keyPairEd25519 = Util.array_equals(content2, bArr9) ? new KeyPairEd25519(this.instLogger) : new KeyPairEd448(this.instLogger);
                                    keyPairEd25519.copy(this);
                                    if (!keyPairEd25519.parse(content5)) {
                                        throw new JSchException("failed to parse EdDSA");
                                    }
                                    this.kpair = keyPairEd25519;
                                    Util.bzero(content3);
                                    Util.bzero(content5);
                                    Util.bzero(null);
                                    return true;
                                } catch (KeyPair.ASN1Exception e4) {
                                    aSN1Exception = e4;
                                    r16 = content5;
                                    bArr3 = null;
                                    keyPairECDSA = null;
                                    r14 = r16;
                                    bArr5 = content3;
                                    r11 = r14;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: ASN1 parsing error", aSN1Exception);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr3);
                                        if (keyPairECDSA != null) {
                                            keyPairECDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        keyPairDSA = keyPairECDSA;
                                        bArr2 = bArr3;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    r17 = content5;
                                    bArr2 = null;
                                    keyPairDSA = null;
                                    r13 = r17;
                                    bArr5 = content3;
                                    exc = e;
                                    r11 = r13;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: " + exc.getMessage(), exc);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr2);
                                        if (keyPairDSA != null) {
                                            keyPairDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    r15 = content5;
                                    bArr2 = null;
                                    keyPairDSA = null;
                                    r12 = r15;
                                    bArr5 = content3;
                                    r10 = r12;
                                    Util.bzero(bArr5);
                                    Util.bzero(r10);
                                    Util.bzero(bArr2);
                                    if (keyPairDSA != null) {
                                        throw th;
                                    }
                                    keyPairDSA.dispose();
                                    throw th;
                                }
                            } else {
                                if (contents2.length != 2) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                if (!contents2[1].isOBJECT()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                byte[] content6 = contents2[1].getContent();
                                if (!Util.array_equals(content6, secp256r1)) {
                                    str = "nistp256";
                                } else if (!Util.array_equals(content6, secp384r1)) {
                                    str = "nistp384";
                                } else {
                                    if (Util.array_equals(content6, secp521r1)) {
                                        throw new JSchException("unsupported named curve oid: " + Util.toHex(content6));
                                    }
                                    str = "nistp521";
                                }
                                byte[] bArrStr2byte = Util.str2byte(str);
                                KeyPair.ASN1 asn7 = new KeyPair.ASN1(content3);
                                if (!asn7.isSEQUENCE()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                KeyPair.ASN1[] contents6 = asn7.getContents();
                                if (contents6.length < 3 || contents6.length > 4) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                if (!contents6[0].isINTEGER()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                if (!contents6[1].isOCTETSTRING()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                if (parseASN1IntegerAsInt(contents6[0].getContent()) != 1) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                content = contents6[1].getContent();
                                if (contents6.length == 3) {
                                    asn1 = contents6[2];
                                } else {
                                    KeyPair.ASN1 asn8 = contents6[3];
                                    if (!contents6[2].isCONTEXTCONSTRUCTED(0)) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    KeyPair.ASN1[] contents7 = contents6[2].getContents();
                                    if (contents7.length != 1) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!contents7[0].isOBJECT()) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    if (!Util.array_equals(contents7[0].getContent(), content6)) {
                                        throw new KeyPair.ASN1Exception();
                                    }
                                    asn1 = asn8;
                                }
                                if (!asn1.isCONTEXTCONSTRUCTED(1)) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                KeyPair.ASN1[] contents8 = asn1.getContents();
                                if (contents8.length != 1) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                if (!contents8[0].isBITSTRING()) {
                                    throw new KeyPair.ASN1Exception();
                                }
                                byte[][] bArrFromPoint = KeyPairECDSA.fromPoint(contents8[0].getContent());
                                keyPairECDSA = new KeyPairECDSA(this.instLogger, bArrStr2byte, bArrFromPoint[0], bArrFromPoint[1], content);
                                try {
                                    byte[] privateKey2 = keyPairECDSA.getPrivateKey();
                                    KeyPairECDSA keyPairECDSA2 = new KeyPairECDSA(this.instLogger);
                                    keyPairECDSA2.copy(this);
                                    if (!keyPairECDSA2.parse(privateKey2)) {
                                        throw new JSchException("failed to parse ECDSA");
                                    }
                                    this.kpair = keyPairECDSA2;
                                    Util.bzero(content3);
                                    Util.bzero(content);
                                    Util.bzero(privateKey2);
                                    keyPairECDSA.dispose();
                                    return true;
                                } catch (KeyPair.ASN1Exception e6) {
                                    aSN1Exception = e6;
                                    bArr3 = null;
                                    r14 = content;
                                    bArr5 = content3;
                                    r11 = r14;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: ASN1 parsing error", aSN1Exception);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr3);
                                        if (keyPairECDSA != null) {
                                            keyPairECDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th9) {
                                        th2 = th9;
                                        keyPairDSA = keyPairECDSA;
                                        bArr2 = bArr3;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    keyPairDSA = keyPairECDSA;
                                    bArr2 = null;
                                    r13 = content;
                                    bArr5 = content3;
                                    exc = e;
                                    r11 = r13;
                                    try {
                                        if (this.instLogger.getLogger().isEnabled(3)) {
                                            this.instLogger.getLogger().log(3, "PKCS8: failed to parse key: " + exc.getMessage(), exc);
                                        }
                                        Util.bzero(bArr5);
                                        Util.bzero(r11);
                                        Util.bzero(bArr2);
                                        if (keyPairDSA != null) {
                                            keyPairDSA.dispose();
                                        }
                                        return false;
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    keyPairDSA = keyPairECDSA;
                                    bArr4 = content;
                                    bArr2 = null;
                                    r12 = bArr4;
                                    bArr5 = content3;
                                    r10 = r12;
                                    Util.bzero(bArr5);
                                    Util.bzero(r10);
                                    Util.bzero(bArr2);
                                    if (keyPairDSA != null) {
                                        throw th;
                                    }
                                    keyPairDSA.dispose();
                                    throw th;
                                }
                            }
                        } catch (KeyPair.ASN1Exception e8) {
                            aSN1Exception = e8;
                        } catch (Exception e9) {
                            e = e9;
                        } catch (Throwable th12) {
                            th = th12;
                        }
                        th = th2;
                        r10 = r11;
                        Util.bzero(bArr5);
                        Util.bzero(r10);
                        Util.bzero(bArr2);
                        if (keyPairDSA != null) {
                            throw th;
                        }
                        keyPairDSA.dispose();
                        throw th;
                    } catch (KeyPair.ASN1Exception e10) {
                        aSN1Exception = e10;
                        bArr3 = null;
                        keyPairECDSA = null;
                        r14 = 0;
                    } catch (Exception e11) {
                        e = e11;
                        bArr2 = null;
                        keyPairDSA = null;
                        r13 = 0;
                    } catch (Throwable th13) {
                        th = th13;
                        bArr2 = null;
                        keyPairDSA = null;
                        r12 = 0;
                    }
                }
            }
            throw new KeyPair.ASN1Exception();
        } catch (KeyPair.ASN1Exception e12) {
            aSN1Exception = e12;
            bArr3 = null;
            keyPairECDSA = null;
            r11 = 0;
        } catch (Exception e13) {
            exc = e13;
            bArr2 = null;
            keyPairDSA = null;
            r11 = 0;
        } catch (Throwable th14) {
            th = th14;
            bArr2 = null;
            keyPairDSA = null;
            r10 = 0;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr, String str) {
        return this.kpair.getSignature(bArr, str);
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier(String str) {
        return this.kpair.getVerifier(str);
    }
}
