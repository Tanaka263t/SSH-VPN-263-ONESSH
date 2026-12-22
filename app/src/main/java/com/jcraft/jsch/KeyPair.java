package com.jcraft.jsch;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyPair {
    public static final int DEFERRED = -1;
    public static final int DSA = 1;
    public static final int ECDSA = 3;
    public static final int ED25519 = 5;
    public static final int ED448 = 6;
    public static final int ERROR = 0;
    public static final int RSA = 2;
    public static final int UNKNOWN = 4;
    static final int VENDOR_FSECURE = 1;
    static final int VENDOR_OPENSSH = 0;
    static final int VENDOR_OPENSSH_V1 = 4;
    static final int VENDOR_PKCS8 = 3;
    static final int VENDOR_PUTTY = 2;
    static final int VENDOR_PUTTY_V3 = 5;
    protected Cipher cipher;
    private HASH hash;
    JSch.InstanceLogger instLogger;
    private KDF kdf;
    private byte[] passphrase;
    private Random random;
    private HASH sha1;
    private static final byte[] AUTH_MAGIC = Util.str2byte("openssh-key-v1\u0000");
    private static final byte[] cr = Util.str2byte("\n");
    static byte[][] header = {Util.str2byte("Proc-Type: 4,ENCRYPTED"), Util.str2byte("DEK-Info: DES-EDE3-CBC,")};
    private static byte[] space = Util.str2byte(" ");
    int vendor = 0;
    protected String publicKeyComment = "no comment";
    protected boolean encrypted = false;
    protected byte[] data = null;
    private byte[] iv = null;
    private byte[] publickeyblob = null;

    public static class ASN1 {
        byte[] buf;
        int length;
        int start;

        public ASN1(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        private int getLength(int[] iArr) {
            int i = iArr[0];
            int i2 = i + 1;
            byte b = this.buf[i];
            int i3 = b & 255;
            if ((b & 128) != 0) {
                int i4 = b & 127;
                i3 = 0;
                while (true) {
                    int i5 = i4 - 1;
                    if (i4 <= 0) {
                        break;
                    }
                    i3 = (this.buf[i2] & 255) + (i3 << 8);
                    i4 = i5;
                    i2++;
                }
            }
            iArr[0] = i2;
            return i3;
        }

        public byte[] getContent() {
            int[] iArr = {this.start + 1};
            int length = getLength(iArr);
            byte[] bArr = new byte[length];
            System.arraycopy(this.buf, iArr[0], bArr, 0, length);
            return bArr;
        }

        public ASN1[] getContents() {
            byte[] bArr = this.buf;
            int i = this.start;
            byte b = bArr[i];
            int[] iArr = {i + 1};
            int length = getLength(iArr);
            if (b == 5) {
                return new ASN1[0];
            }
            int i2 = iArr[0];
            ArrayList arrayList = new ArrayList();
            while (length > 0) {
                int i3 = i2 + 1;
                iArr[0] = i3;
                int length2 = getLength(iArr);
                int i4 = iArr[0];
                int i5 = i4 - i3;
                arrayList.add(new ASN1(this.buf, i2, i5 + 1 + length2));
                i2 = i4 + length2;
                length = ((length - 1) - i5) - length2;
            }
            ASN1[] asn1Arr = new ASN1[arrayList.size()];
            arrayList.toArray(asn1Arr);
            return asn1Arr;
        }

        public int getType() {
            return this.buf[this.start] & 255;
        }

        public boolean isBITSTRING() {
            return getType() == 3;
        }

        public boolean isCONTEXTCONSTRUCTED(int i) {
            if ((i & (-256)) == 0 && (i & 64) == 0) {
                return getType() == ((i | 160) & 255);
            }
            throw new IllegalArgumentException();
        }

        public boolean isCONTEXTPRIMITIVE(int i) {
            if ((i & (-256)) == 0 && (i & 96) == 0) {
                return getType() == ((i | 128) & 255);
            }
            throw new IllegalArgumentException();
        }

        public boolean isINTEGER() {
            return getType() == 2;
        }

        public boolean isNULL() {
            return getType() == 5;
        }

        public boolean isOBJECT() {
            return getType() == 6;
        }

        public boolean isOCTETSTRING() {
            return getType() == 4;
        }

        public boolean isSEQUENCE() {
            return getType() == 48;
        }

        public ASN1(byte[] bArr, int i, int i2) throws ASN1Exception {
            this.buf = bArr;
            this.start = i;
            this.length = i2;
            if (i + i2 > bArr.length) {
                throw new ASN1Exception();
            }
        }
    }

    public static class ASN1Exception extends Exception {
        private static final long serialVersionUID = -1;
    }

    public KeyPair(JSch.InstanceLogger instanceLogger) {
        this.instLogger = instanceLogger;
    }

    private static byte a2b(byte b) {
        return (byte) ((48 > b || b > 57) ? b - 87 : b - 48);
    }

    private static byte b2a(byte b) {
        return (byte) ((b < 0 || b > 9) ? b + 55 : b + 48);
    }

    private byte[] encrypt(byte[] bArr, byte[][] bArr2, byte[] bArr3) {
        if (bArr3 == null) {
            return bArr;
        }
        if (this.cipher == null) {
            this.cipher = genCipher();
        }
        int iVSize = this.cipher.getIVSize();
        byte[] bArr4 = new byte[iVSize];
        bArr2[0] = bArr4;
        if (this.random == null) {
            this.random = genRandom();
        }
        this.random.fill(bArr4, 0, iVSize);
        byte[] bArrGenKey = genKey(bArr3, bArr4);
        int iVSize2 = this.cipher.getIVSize();
        int length = ((bArr.length / iVSize2) + 1) * iVSize2;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length2 = iVSize2 - (bArr.length % iVSize2);
        for (int i = length - 1; length - length2 <= i; i--) {
            bArr5[i] = (byte) length2;
        }
        try {
            this.cipher.init(0, bArrGenKey, bArr4);
            this.cipher.update(bArr5, 0, length, bArr5, 0);
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to encrypt key", e);
            }
        }
        Util.bzero(bArrGenKey);
        return bArr5;
    }

    private Cipher genCipher() {
        try {
            this.cipher = (Cipher) Class.forName(JSch.getConfig("3des-cbc")).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to create cipher", e);
            }
        }
        return this.cipher;
    }

    private HASH genHash() {
        try {
            HASH hash = (HASH) Class.forName(JSch.getConfig("md5")).asSubclass(HASH.class).getDeclaredConstructor(null).newInstance(null);
            this.hash = hash;
            hash.init();
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to create hash", e);
            }
        }
        return this.hash;
    }

    public static KeyPair genKeyPair(JSch jSch, int i) {
        return genKeyPair(jSch, i, 1024);
    }

    private Random genRandom() {
        if (this.random == null) {
            try {
                this.random = (Random) Class.forName(JSch.getConfig("random")).asSubclass(Random.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e) {
                if (this.instLogger.getLogger().isEnabled(3)) {
                    this.instLogger.getLogger().log(3, "failed to create random", e);
                }
            }
        }
        return this.random;
    }

    private static boolean isOpenSSHPrivateKey(byte[] bArr, int i, int i2) {
        int i3 = i + 24;
        return i3 < i2 && "OPENSSH PRIVATE KEY-----".equals(Util.byte2str(Arrays.copyOfRange(bArr, i, i3)));
    }

    public static KeyPair load(JSch.InstanceLogger instanceLogger, String str, String str2) throws JSchException {
        String str3;
        byte[] bArrFromFile;
        try {
            byte[] bArrFromFile2 = Util.fromFile(str);
            if (str2 == null) {
                str3 = str + ".pub";
            } else {
                str3 = str2;
            }
            try {
                bArrFromFile = Util.fromFile(str3);
            } catch (IOException e) {
                if (str2 != null) {
                    throw new JSchException(e.toString(), e);
                }
                bArrFromFile = null;
            }
            try {
                return load(instanceLogger, bArrFromFile2, bArrFromFile);
            } finally {
                Util.bzero(bArrFromFile2);
            }
        } catch (IOException e2) {
            throw new JSchException(e2.toString(), e2);
        }
    }

    public static KeyPair loadOpenSSHKeyv1(JSch.InstanceLogger instanceLogger, byte[] bArr) throws Exception {
        Throwable e;
        if (bArr == null) {
            throw new JSchException("invalid privatekey");
        }
        Buffer buffer = new Buffer(bArr);
        byte[] bArr2 = AUTH_MAGIC;
        byte[] bArr3 = new byte[bArr2.length];
        buffer.getByte(bArr3);
        if (!Util.arraysequals(bArr2, bArr3)) {
            throw new JSchException("Invalid openssh v1 format.");
        }
        String strByte2str = Util.byte2str(buffer.getString());
        String strByte2str2 = Util.byte2str(buffer.getString());
        byte[] string = buffer.getString();
        if (buffer.getInt() != 1) {
            throw new JSchException("We don't support having more than 1 key in the file (yet).");
        }
        byte[] string2 = buffer.getString();
        KeyPair pubkeyBlob = parsePubkeyBlob(instanceLogger, string2, null);
        pubkeyBlob.encrypted = true ^ "none".equals(strByte2str);
        pubkeyBlob.publickeyblob = string2;
        pubkeyBlob.vendor = 4;
        pubkeyBlob.publicKeyComment = "";
        byte[] string3 = buffer.getString();
        pubkeyBlob.data = string3;
        try {
            if (pubkeyBlob.encrypted) {
                if (!Session.checkCipher(JSch.getConfig(strByte2str))) {
                    throw new JSchException("cipher " + strByte2str + " is not available");
                }
                try {
                    Cipher cipher = (Cipher) Class.forName(JSch.getConfig(strByte2str)).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
                    pubkeyBlob.cipher = cipher;
                    pubkeyBlob.iv = new byte[cipher.getIVSize()];
                    try {
                        Buffer buffer2 = new Buffer(string);
                        byte[] string4 = buffer2.getString();
                        int i = buffer2.getInt();
                        BCrypt bCrypt = (BCrypt) Class.forName(JSch.getConfig(strByte2str2)).asSubclass(BCrypt.class).getDeclaredConstructor(null).newInstance(null);
                        bCrypt.init(string4, i);
                        pubkeyBlob.kdf = bCrypt;
                    } catch (Exception | NoClassDefFoundError e2) {
                        throw new JSchException("kdf " + strByte2str2 + " is not available", e2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    throw new JSchException("cipher " + strByte2str + " is not available", e);
                } catch (NoClassDefFoundError e4) {
                    e = e4;
                    throw new JSchException("cipher " + strByte2str + " is not available", e);
                }
            } else {
                if (!pubkeyBlob.parse(string3)) {
                    throw new JSchException("invalid privatekey");
                }
                Util.bzero(pubkeyBlob.data);
            }
            return pubkeyBlob;
        } catch (Exception e5) {
            Util.bzero(pubkeyBlob.data);
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0142 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00e1: MOVE (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:29:0x00e1 */
    public static KeyPair loadPPK(JSch.InstanceLogger instanceLogger, byte[] bArr) throws Throwable {
        int i;
        Throwable th;
        Exception e;
        byte[] bArr2;
        Throwable e2;
        byte b;
        int i2;
        Throwable e3;
        Buffer buffer = new Buffer(bArr);
        HashMap map = new HashMap();
        while (parseHeader(buffer, map)) {
        }
        String str = (String) map.get("PuTTY-User-Key-File-2");
        byte[] bArr3 = null;
        if (str == null) {
            str = (String) map.get("PuTTY-User-Key-File-3");
            if (str == null) {
                return null;
            }
            i = 5;
        } else {
            i = 2;
        }
        try {
            try {
                byte[] lines = parseLines(buffer, Integer.parseInt((String) map.get("Public-Lines")));
                while (parseHeader(buffer, map)) {
                }
                byte[] lines2 = parseLines(buffer, Integer.parseInt((String) map.get("Private-Lines")));
                do {
                    try {
                    } catch (Exception e4) {
                        e = e4;
                    }
                } while (parseHeader(buffer, map));
                byte[] bArrFromBase64 = Util.fromBase64(lines2, 0, lines2.length);
                try {
                    byte[] bArrFromBase65 = Util.fromBase64(lines, 0, lines.length);
                    KeyPair pubkeyBlob = parsePubkeyBlob(instanceLogger, bArrFromBase65, str);
                    pubkeyBlob.encrypted = !((String) map.get("Encryption")).equals("none");
                    pubkeyBlob.publickeyblob = bArrFromBase65;
                    pubkeyBlob.vendor = i;
                    pubkeyBlob.publicKeyComment = (String) map.get("Comment");
                    if (!pubkeyBlob.encrypted) {
                        pubkeyBlob.data = bArrFromBase64;
                        if (!pubkeyBlob.parse(bArrFromBase64)) {
                            throw new JSchException("invalid privatekey");
                        }
                        Util.bzero(bArrFromBase64);
                    } else {
                        if (!Session.checkCipher(JSch.getConfig("aes256-cbc"))) {
                            throw new JSchException("The cipher 'aes256-cbc' is required, but it is not available.");
                        }
                        try {
                            Cipher cipher = (Cipher) Class.forName(JSch.getConfig("aes256-cbc")).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
                            pubkeyBlob.cipher = cipher;
                            pubkeyBlob.iv = new byte[cipher.getIVSize()];
                            if (i == 2) {
                                try {
                                    HASH hash = (HASH) Class.forName(JSch.getConfig("sha-1")).asSubclass(HASH.class).getDeclaredConstructor(null).newInstance(null);
                                    hash.init();
                                    pubkeyBlob.sha1 = hash;
                                } catch (Exception | NoClassDefFoundError e5) {
                                    throw new JSchException("'sha-1' is required, but it is not available.", e5);
                                }
                            } else {
                                String str2 = (String) map.get("Key-Derivation");
                                String str3 = (String) map.get("Argon2-Salt");
                                if (str2 == null || str3 == null || str3.length() % 2 != 0) {
                                    throw new JSchException("Invalid argon2 params.");
                                }
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1530598888) {
                                    if (iHashCode != 920457159) {
                                        if (iHashCode == 920457164 && str2.equals("Argon2i")) {
                                            b = 1;
                                        } else {
                                            b = -1;
                                        }
                                    } else if (str2.equals("Argon2d")) {
                                        b = 0;
                                    } else {
                                        b = -1;
                                    }
                                } else if (str2.equals("Argon2id")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                if (b == 0) {
                                    i2 = 0;
                                } else if (b == 1) {
                                    i2 = 1;
                                } else {
                                    if (b != 2) {
                                        throw new JSchException("Invalid argon2 params.");
                                    }
                                    i2 = 2;
                                }
                                try {
                                    int i3 = Integer.parseInt((String) map.get("Argon2-Memory"));
                                    int i4 = Integer.parseInt((String) map.get("Argon2-Passes"));
                                    int i5 = Integer.parseInt((String) map.get("Argon2-Parallelism"));
                                    int length = str3.length() / 2;
                                    byte[] bArr4 = new byte[length];
                                    for (int i6 = 0; i6 < length; i6++) {
                                        int i7 = i6 * 2;
                                        bArr4[i6] = (byte) Integer.parseInt(str3.substring(i7, i7 + 2), 16);
                                    }
                                    Argon2 argon2 = (Argon2) Class.forName(JSch.getConfig("argon2")).asSubclass(Argon2.class).getDeclaredConstructor(null).newInstance(null);
                                    argon2.init(bArr4, i4, i2, new byte[0], new byte[0], i3, i5, 19);
                                    pubkeyBlob.kdf = argon2;
                                } catch (NumberFormatException e6) {
                                    throw new JSchException("Invalid argon2 params.", e6);
                                } catch (Exception e7) {
                                    e3 = e7;
                                    throw new JSchException("'argon2' is required, but it is not available.", e3);
                                } catch (NoClassDefFoundError e8) {
                                    e3 = e8;
                                    throw new JSchException("'argon2' is required, but it is not available.", e3);
                                }
                            }
                            pubkeyBlob.data = bArrFromBase64;
                        } catch (Exception e9) {
                            e2 = e9;
                            throw new JSchException("The cipher 'aes256-cbc' is required, but it is not available.", e2);
                        } catch (NoClassDefFoundError e10) {
                            e2 = e10;
                            throw new JSchException("The cipher 'aes256-cbc' is required, but it is not available.", e2);
                        }
                    }
                    Util.bzero(lines2);
                    return pubkeyBlob;
                } catch (Exception e11) {
                    e = e11;
                    bArr3 = bArrFromBase64;
                    Util.bzero(bArr3);
                    throw e;
                }
            } catch (Throwable th2) {
                th = th2;
                bArr3 = bArr2;
                Util.bzero(bArr3);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
        } catch (Throwable th3) {
            th = th3;
            Util.bzero(bArr3);
            throw th;
        }
    }

    private static boolean parseHeader(Buffer buffer, Map<String, String> map) {
        String strByte2str;
        int i;
        String strByte2str2;
        byte[] bArr = buffer.buffer;
        int i2 = buffer.index;
        int i3 = i2;
        while (true) {
            strByte2str = null;
            if (i3 < bArr.length) {
                byte b = bArr[i3];
                if (b == 13 || b == 10) {
                    int i4 = i3 + 1;
                    if (i4 < bArr.length) {
                        byte b2 = bArr[i4];
                    }
                } else {
                    if (b == 58) {
                        strByte2str2 = Util.byte2str(bArr, i2, i3 - i2);
                        int i5 = i3 + 1;
                        if (i5 < bArr.length && bArr[i5] == 32) {
                            i = i3 + 2;
                            break;
                        }
                        i = i5;
                        break;
                    }
                    i3++;
                }
            }
            i = i2;
            strByte2str2 = null;
            break;
        }
        if (strByte2str2 == null) {
            return false;
        }
        for (int i6 = i; i6 < bArr.length; i6++) {
            byte b3 = bArr[i6];
            if (b3 == 13 || b3 == 10) {
                strByte2str = Util.byte2str(bArr, i, i6 - i);
                i = i6 + 1;
                if (i >= bArr.length || bArr[i] != 10) {
                    break;
                    break;
                }
                i = i6 + 2;
                break;
            }
        }
        if (strByte2str != null) {
            map.put(strByte2str2, strByte2str);
            buffer.index = i;
        }
        return strByte2str != null;
    }

    private static byte[] parseLines(Buffer buffer, int i) {
        byte[] bArr = buffer.buffer;
        int i2 = buffer.index;
        byte[] bArr2 = null;
        while (true) {
            int i3 = i - 1;
            if (i <= 0) {
                break;
            }
            int i4 = i2;
            while (bArr.length > i4) {
                int i5 = i4 + 1;
                byte b = bArr[i4];
                if (b == 13 || b == 10) {
                    int i6 = (i5 - i2) - 1;
                    if (bArr2 != null) {
                        if (i6 > 0) {
                            byte[] bArr3 = new byte[bArr2.length + i6];
                            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                            System.arraycopy(bArr, i2, bArr3, bArr2.length, i6);
                            Util.bzero(bArr2);
                            i4 = i5;
                            bArr2 = bArr3;
                            break;
                        }
                    } else {
                        bArr2 = new byte[i6];
                        System.arraycopy(bArr, i2, bArr2, 0, i6);
                    }
                    i4 = i5;
                    break;
                }
                i4 = i5;
            }
            if (i4 < bArr.length && bArr[i4] == 10) {
                i4++;
            }
            i2 = i4;
            i = i3;
        }
        if (bArr2 != null) {
            buffer.index = i2;
        }
        return bArr2;
    }

    private static KeyPair parsePubkeyBlob(JSch.InstanceLogger instanceLogger, byte[] bArr, String str) throws JSchException {
        Buffer buffer = new Buffer(bArr);
        buffer.skip(bArr.length);
        String strByte2str = Util.byte2str(buffer.getString());
        if (str == null || str.equals("")) {
            str = strByte2str;
        } else if (!str.equals(strByte2str)) {
            throw new JSchException("pubkeyblob type [" + strByte2str + "] does not match expected type [" + str + "]");
        }
        if (str.equals("ssh-rsa")) {
            byte[] bArr2 = new byte[buffer.getInt()];
            buffer.getByte(bArr2);
            byte[] bArr3 = new byte[buffer.getInt()];
            buffer.getByte(bArr3);
            return new KeyPairRSA(instanceLogger, bArr3, bArr2, null);
        }
        if (str.equals("ssh-dss")) {
            byte[] bArr4 = new byte[buffer.getInt()];
            buffer.getByte(bArr4);
            byte[] bArr5 = new byte[buffer.getInt()];
            buffer.getByte(bArr5);
            byte[] bArr6 = new byte[buffer.getInt()];
            buffer.getByte(bArr6);
            byte[] bArr7 = new byte[buffer.getInt()];
            buffer.getByte(bArr7);
            return new KeyPairDSA(instanceLogger, bArr4, bArr5, bArr6, bArr7, null);
        }
        if (str.equals("ecdsa-sha2-nistp256") || str.equals("ecdsa-sha2-nistp384") || str.equals("ecdsa-sha2-nistp521")) {
            byte[] string = buffer.getString();
            int i = buffer.getInt();
            buffer.getByte();
            int i2 = (i - 1) / 2;
            byte[] bArr8 = new byte[i2];
            byte[] bArr9 = new byte[i2];
            buffer.getByte(bArr8);
            buffer.getByte(bArr9);
            return new KeyPairECDSA(instanceLogger, string, bArr8, bArr9, null);
        }
        if (str.equals("ssh-ed25519") || str.equals("ssh-ed448")) {
            byte[] bArr10 = new byte[buffer.getInt()];
            buffer.getByte(bArr10);
            return str.equals("ssh-ed25519") ? new KeyPairEd25519(instanceLogger, bArr10, null) : new KeyPairEd448(instanceLogger, bArr10, null);
        }
        throw new JSchException("key type " + str + " is not supported");
    }

    public void copy(KeyPair keyPair) {
        this.publickeyblob = keyPair.publickeyblob;
        this.vendor = keyPair.vendor;
        this.publicKeyComment = keyPair.publicKeyComment;
        this.cipher = keyPair.cipher;
    }

    public int countLength(int i) {
        int i2 = 1;
        if (i <= 127) {
            return 1;
        }
        while (i > 0) {
            i >>>= 8;
            i2++;
        }
        return i2;
    }

    public boolean decrypt(String str) {
        return (str == null || str.length() == 0) ? !this.encrypted : decrypt(Util.str2byte(str));
    }

    public void dispose() {
        Util.bzero(this.passphrase);
    }

    public void finalize() {
        dispose();
    }

    public abstract byte[] forSSHAgent();

    public synchronized byte[] genKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        try {
            if (this.cipher == null) {
                this.cipher = genCipher();
            }
            if (this.hash == null) {
                this.hash = genHash();
            }
            int blockSize = this.cipher.getBlockSize();
            bArr3 = new byte[blockSize];
            int blockSize2 = this.hash.getBlockSize();
            int i = ((blockSize / blockSize2) * blockSize2) + (blockSize % blockSize2 == 0 ? 0 : blockSize2);
            byte[] bArr4 = new byte[i];
            try {
                int i2 = this.vendor;
                byte[] bArrDigest = null;
                if (i2 == 0) {
                    int length = 0;
                    while (length + blockSize2 <= i) {
                        if (bArrDigest != null) {
                            this.hash.update(bArrDigest, 0, bArrDigest.length);
                        }
                        this.hash.update(bArr, 0, bArr.length);
                        HASH hash = this.hash;
                        int length2 = 8;
                        if (bArr2.length <= 8) {
                            length2 = bArr2.length;
                        }
                        hash.update(bArr2, 0, length2);
                        bArrDigest = this.hash.digest();
                        System.arraycopy(bArrDigest, 0, bArr4, length, bArrDigest.length);
                        length += bArrDigest.length;
                    }
                } else if (i2 == 4) {
                    byte[] key = this.kdf.getKey(bArr, this.cipher.getBlockSize() + this.cipher.getIVSize());
                    System.arraycopy(key, 0, bArr3, 0, blockSize);
                    System.arraycopy(key, blockSize, bArr2, 0, bArr2.length);
                    Util.bzero(key);
                } else if (i2 == 1) {
                    int length3 = 0;
                    while (length3 + blockSize2 <= i) {
                        if (bArrDigest != null) {
                            this.hash.update(bArrDigest, 0, bArrDigest.length);
                        }
                        this.hash.update(bArr, 0, bArr.length);
                        bArrDigest = this.hash.digest();
                        System.arraycopy(bArrDigest, 0, bArr4, length3, bArrDigest.length);
                        length3 += bArrDigest.length;
                    }
                } else if (i2 == 2) {
                    byte[] bArr5 = new byte[4];
                    this.sha1.update(bArr5, 0, 4);
                    this.sha1.update(bArr, 0, bArr.length);
                    byte[] bArrDigest2 = this.sha1.digest();
                    System.arraycopy(bArrDigest2, 0, bArr3, 0, bArrDigest2.length);
                    Util.bzero(bArrDigest2);
                    bArr5[3] = 1;
                    this.sha1.update(bArr5, 0, 4);
                    this.sha1.update(bArr, 0, bArr.length);
                    byte[] bArrDigest3 = this.sha1.digest();
                    System.arraycopy(bArrDigest3, 0, bArr3, bArrDigest3.length, blockSize - bArrDigest3.length);
                    Util.bzero(bArrDigest3);
                } else if (i2 == 5) {
                    byte[] key2 = this.kdf.getKey(bArr, this.cipher.getBlockSize() + this.cipher.getIVSize() + 32);
                    System.arraycopy(key2, 0, bArr3, 0, blockSize);
                    System.arraycopy(key2, blockSize, bArr2, 0, bArr2.length);
                    Util.bzero(key2);
                }
                System.arraycopy(bArr4, 0, bArr3, 0, blockSize);
            } catch (Exception e) {
                if (this.instLogger.getLogger().isEnabled(3)) {
                    this.instLogger.getLogger().log(3, "failed to generate key from passphrase", e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArr3;
    }

    public abstract void generate(int i);

    public abstract byte[] getBegin();

    public abstract byte[] getEnd();

    public String getFingerPrint() {
        if (this.hash == null) {
            this.hash = genHash();
        }
        byte[] publicKeyBlob = getPublicKeyBlob();
        if (publicKeyBlob == null) {
            return null;
        }
        return Util.getFingerPrint(this.hash, publicKeyBlob, false, true);
    }

    public abstract int getKeySize();

    public abstract int getKeyType();

    public abstract byte[] getKeyTypeName();

    public String getKeyTypeString() {
        return Util.byte2str(getKeyTypeName());
    }

    public abstract byte[] getPrivateKey();

    public byte[] getPublicKeyBlob() {
        return this.publickeyblob;
    }

    public String getPublicKeyComment() {
        return this.publicKeyComment;
    }

    public abstract byte[] getSignature(byte[] bArr);

    public abstract byte[] getSignature(byte[] bArr, String str);

    public abstract Signature getVerifier();

    public abstract Signature getVerifier(String str);

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public abstract boolean parse(byte[] bArr);

    @Deprecated
    public void setPassphrase(String str) {
        if (str == null || str.length() == 0) {
            setPassphrase((byte[]) null);
        } else {
            setPassphrase(Util.str2byte(str));
        }
    }

    public void setPublicKeyComment(String str) {
        this.publicKeyComment = str;
    }

    public int writeDATA(byte[] bArr, byte b, int i, byte[] bArr2) {
        bArr[i] = b;
        int iWriteLength = writeLength(bArr, i + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    public int writeINTEGER(byte[] bArr, int i, byte[] bArr2) {
        bArr[i] = 2;
        int iWriteLength = writeLength(bArr, i + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    public int writeLength(byte[] bArr, int i, int i2) {
        int iCountLength = countLength(i2) - 1;
        if (iCountLength == 0) {
            int i3 = i + 1;
            bArr[i] = (byte) i2;
            return i3;
        }
        int i4 = i + 1;
        bArr[i] = (byte) (iCountLength | 128);
        int i5 = i4 + iCountLength;
        while (iCountLength > 0) {
            bArr[(i4 + iCountLength) - 1] = (byte) (i2 & 255);
            i2 >>>= 8;
            iCountLength--;
        }
        return i5;
    }

    public int writeOCTETSTRING(byte[] bArr, int i, byte[] bArr2) {
        bArr[i] = 4;
        int iWriteLength = writeLength(bArr, i + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, iWriteLength, bArr2.length);
        return iWriteLength + bArr2.length;
    }

    public void writePrivateKey(OutputStream outputStream) {
        writePrivateKey(outputStream, (byte[]) null);
    }

    public void writePublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length, true);
        try {
            outputStream.write(getKeyTypeName());
            outputStream.write(space);
            outputStream.write(base64, 0, base64.length);
            outputStream.write(space);
            outputStream.write(Util.str2byte(str));
            outputStream.write(cr);
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to write public key", e);
            }
        }
    }

    public void writeSECSHPublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        int i = 0;
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length, true);
        try {
            outputStream.write(Util.str2byte("---- BEGIN SSH2 PUBLIC KEY ----"));
            byte[] bArr = cr;
            outputStream.write(bArr);
            outputStream.write(Util.str2byte("Comment: \"" + str + "\""));
            outputStream.write(bArr);
            while (i < base64.length) {
                int length = 70;
                if (base64.length - i < 70) {
                    length = base64.length - i;
                }
                outputStream.write(base64, i, length);
                outputStream.write(cr);
                i += length;
            }
            outputStream.write(Util.str2byte("---- END SSH2 PUBLIC KEY ----"));
            outputStream.write(cr);
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to write public key", e);
            }
        }
    }

    public int writeSEQUENCE(byte[] bArr, int i, int i2) {
        bArr[i] = 48;
        return writeLength(bArr, i + 1, i2);
    }

    public static KeyPair genKeyPair(JSch jSch, int i, int i2) {
        KeyPair keyPairEd448;
        if (i == 1) {
            keyPairEd448 = new KeyPairDSA(jSch.instLogger);
        } else if (i == 2) {
            keyPairEd448 = new KeyPairRSA(jSch.instLogger);
        } else if (i == 3) {
            keyPairEd448 = new KeyPairECDSA(jSch.instLogger);
        } else if (i == 5) {
            keyPairEd448 = new KeyPairEd25519(jSch.instLogger);
        } else {
            keyPairEd448 = i == 6 ? new KeyPairEd448(jSch.instLogger) : null;
        }
        if (keyPairEd448 != null) {
            keyPairEd448.generate(i2);
        }
        return keyPairEd448;
    }

    /*  JADX ERROR: Type inference failed
        kcn96a.kjvsq2: Type inference error: updates count limit reached with updateSeq = 18971. Try increasing type updates limit count.
	at dw5mv4.ngr4dr.w888ba(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:52)
	at dw5mv4.ngr4dr.mye8t4(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:9)
	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.aq9rv5(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:26)
        */
    public static com.jcraft.jsch.KeyPair load(com.jcraft.jsch.JSch.InstanceLogger r23, byte[] r24, byte[] r25) {
        /*
            Method dump skipped, instruction units count: 1897
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.load(com.jcraft.jsch.JSch$InstanceLogger, byte[], byte[]):com.jcraft.jsch.KeyPair");
    }

    public boolean decrypt(byte[] bArr) {
        boolean z = this.encrypted;
        if (!z) {
            return true;
        }
        if (bArr == null) {
            return !z;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        byte[] bArrDecrypt = null;
        try {
            bArrDecrypt = decrypt(this.data, bArr2, this.iv);
            if (parse(bArrDecrypt)) {
                this.encrypted = false;
                Util.bzero(this.data);
            }
            return !this.encrypted;
        } finally {
            Util.bzero(bArr2);
            Util.bzero(bArrDecrypt);
        }
    }

    @Deprecated
    public void setPassphrase(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.passphrase = bArr;
    }

    public void writePrivateKey(OutputStream outputStream, byte[] bArr) {
        if (bArr == null) {
            bArr = this.passphrase;
        }
        byte[] privateKey = getPrivateKey();
        byte[][] bArr2 = new byte[1][];
        byte[] bArrEncrypt = encrypt(privateKey, bArr2, bArr);
        if (bArrEncrypt != privateKey) {
            Util.bzero(privateKey);
        }
        int i = 0;
        byte[] bArr3 = bArr2[0];
        byte[] base64 = Util.toBase64(bArrEncrypt, 0, bArrEncrypt.length, true);
        try {
            outputStream.write(getBegin());
            byte[] bArr4 = cr;
            outputStream.write(bArr4);
            if (bArr != null) {
                outputStream.write(header[0]);
                outputStream.write(bArr4);
                outputStream.write(header[1]);
                for (int i2 = 0; i2 < bArr3.length; i2++) {
                    outputStream.write(b2a((byte) ((bArr3[i2] >>> 4) & 15)));
                    outputStream.write(b2a((byte) (bArr3[i2] & 15)));
                }
                byte[] bArr5 = cr;
                outputStream.write(bArr5);
                outputStream.write(bArr5);
            }
            while (i < base64.length) {
                int i3 = i + 64;
                if (i3 >= base64.length) {
                    outputStream.write(base64, i, base64.length - i);
                    outputStream.write(cr);
                    break;
                } else {
                    outputStream.write(base64, i, 64);
                    outputStream.write(cr);
                    i = i3;
                }
            }
            outputStream.write(getEnd());
            outputStream.write(cr);
        } catch (Exception e) {
            if (this.instLogger.getLogger().isEnabled(3)) {
                this.instLogger.getLogger().log(3, "failed to write private key", e);
            }
        }
    }

    public void writePublicKey(String str, String str2) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            writePublicKey(fileOutputStream, str2);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void writeSECSHPublicKey(String str, String str2) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            writeSECSHPublicKey(fileOutputStream, str2);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            byte[] bArrGenKey = genKey(bArr2, bArr3);
            this.cipher.init(1, bArrGenKey, bArr3);
            Util.bzero(bArrGenKey);
            byte[] bArr4 = new byte[bArr.length];
            this.cipher.update(bArr, 0, bArr.length, bArr4, 0);
            return bArr4;
        } catch (Exception e) {
            if (!this.instLogger.getLogger().isEnabled(3)) {
                return null;
            }
            this.instLogger.getLogger().log(3, "failed to decrypt key", e);
            return null;
        }
    }

    public static KeyPair load(JSch jSch, String str) {
        String str2 = str + ".pub";
        if (!new File(str2).exists()) {
            str2 = null;
        }
        return load(jSch.instLogger, str, str2);
    }

    public void writePrivateKey(String str) throws IOException {
        writePrivateKey(str, (byte[]) null);
    }

    public static KeyPair load(JSch jSch, String str, String str2) {
        return load(jSch.instLogger, str, str2);
    }

    public void writePrivateKey(String str, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            writePrivateKey(fileOutputStream, bArr);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static KeyPair load(JSch jSch, byte[] bArr, byte[] bArr2) {
        return load(jSch.instLogger, bArr, bArr2);
    }
}
