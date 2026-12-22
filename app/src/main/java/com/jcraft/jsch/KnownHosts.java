package com.jcraft.jsch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class KnownHosts implements HostKeyRepository {
    MAC hmacsha1;
    private JSch jsch;
    private String known_hosts = null;
    private Vector<HostKey> pool;
    private static final byte[] space = {32};
    private static final byte[] lf = Util.str2byte("\n");

    public class HashedHostKey extends HostKey {
        private static final String HASH_DELIM = "|";
        private static final String HASH_MAGIC = "|1|";
        byte[] hash;
        private boolean hashed;
        byte[] salt;

        public HashedHostKey(KnownHosts knownHosts, String str, int i, byte[] bArr) {
            this("", str, i, bArr, null);
        }

        public void hash() {
            if (this.hashed) {
                return;
            }
            if (this.salt == null) {
                Random random = Session.random;
                synchronized (random) {
                    byte[] bArr = new byte[KnownHosts.this.hmacsha1.getBlockSize()];
                    this.salt = bArr;
                    random.fill(bArr, 0, bArr.length);
                }
            }
            try {
                synchronized (KnownHosts.this.hmacsha1) {
                    KnownHosts.this.hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(this.host);
                    KnownHosts.this.hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr2 = new byte[KnownHosts.this.hmacsha1.getBlockSize()];
                    this.hash = bArr2;
                    KnownHosts.this.hmacsha1.doFinal(bArr2, 0);
                }
                StringBuilder sb = new StringBuilder(HASH_MAGIC);
                byte[] bArr3 = this.salt;
                sb.append(Util.byte2str(Util.toBase64(bArr3, 0, bArr3.length, true)));
                sb.append(HASH_DELIM);
                byte[] bArr4 = this.hash;
                sb.append(Util.byte2str(Util.toBase64(bArr4, 0, bArr4.length, true)));
                this.host = sb.toString();
                this.hashed = true;
            } catch (Exception e) {
                KnownHosts.this.jsch.getInstanceLogger().log(3, "an error occurred while trying to calculate the hash for host " + this.host, e);
                this.salt = null;
                this.hash = null;
            }
        }

        public boolean isHashed() {
            return this.hashed;
        }

        @Override // com.jcraft.jsch.HostKey
        public boolean isMatched(String str) {
            boolean zArray_equals;
            if (!this.hashed) {
                return super.isMatched(str);
            }
            try {
                synchronized (KnownHosts.this.hmacsha1) {
                    KnownHosts.this.hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(str);
                    KnownHosts.this.hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr = new byte[KnownHosts.this.hmacsha1.getBlockSize()];
                    KnownHosts.this.hmacsha1.doFinal(bArr, 0);
                    zArray_equals = Util.array_equals(this.hash, bArr);
                }
                return zArray_equals;
            } catch (Exception e) {
                KnownHosts.this.jsch.getInstanceLogger().log(3, "an error occurred while trying to check hash for host " + str, e);
                return false;
            }
        }

        public HashedHostKey(String str, String str2, int i, byte[] bArr, String str3) {
            super(str, str2, i, bArr, str3);
            this.hashed = false;
            this.salt = null;
            this.hash = null;
            if (!this.host.startsWith(HASH_MAGIC) || this.host.substring(3).indexOf(HASH_DELIM) <= 0) {
                return;
            }
            String strSubstring = this.host.substring(3);
            String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf(HASH_DELIM));
            String strSubstring3 = strSubstring.substring(strSubstring.indexOf(HASH_DELIM) + 1);
            this.salt = Util.fromBase64(Util.str2byte(strSubstring2), 0, strSubstring2.length());
            this.hash = Util.fromBase64(Util.str2byte(strSubstring3), 0, strSubstring3.length());
            int blockSize = KnownHosts.this.hmacsha1.getBlockSize();
            if (this.salt.length == blockSize && this.hash.length == blockSize) {
                this.hashed = true;
            } else {
                this.salt = null;
                this.hash = null;
            }
        }

        public HashedHostKey(KnownHosts knownHosts, String str, byte[] bArr) {
            this(knownHosts, str, 0, bArr);
        }
    }

    public KnownHosts(JSch jSch) {
        this.pool = null;
        this.jsch = jSch;
        getHMACSHA1();
        this.pool = new Vector<>();
    }

    private void addInvalidLine(String str) {
        this.pool.addElement(new HostKey(str, -1, null));
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void add(HostKey hostKey, UserInfo userInfo) {
        int i = hostKey.type;
        String host = hostKey.getHost();
        synchronized (this.pool) {
            for (int i2 = 0; i2 < this.pool.size(); i2++) {
                try {
                    this.pool.elementAt(i2).isMatched(host);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.pool.addElement(hostKey);
        syncKnownHostsFile(userInfo);
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public int check(String str, byte[] bArr) {
        if (str == null) {
            return 1;
        }
        try {
            HostKey hostKey = new HostKey(str, 0, bArr);
            synchronized (this.pool) {
                int i = 1;
                for (int i2 = 0; i2 < this.pool.size(); i2++) {
                    try {
                        HostKey hostKeyElementAt = this.pool.elementAt(i2);
                        if (hostKeyElementAt.isMatched(str) && hostKeyElementAt.type == hostKey.type) {
                            if (Util.array_equals(hostKeyElementAt.key, bArr)) {
                                return 0;
                            }
                            i = 2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return (i == 1 && str.startsWith("[") && str.indexOf("]:") > 1) ? check(str.substring(1, str.indexOf("]:")), bArr) : i;
            }
        } catch (Exception e) {
            this.jsch.getInstanceLogger().log(0, "exception while trying to read key while checking host '" + str + "'", e);
            return 1;
        }
    }

    public MAC createHMAC(String str) {
        try {
            return (MAC) Class.forName(str).asSubclass(MAC.class).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            this.jsch.getInstanceLogger().log(3, "unable to instantiate HMAC-class " + str, e);
            throw new IllegalArgumentException("instantiation of " + str + " lead to an error", e);
        }
    }

    public HostKey createHashedHostKey(String str, byte[] bArr) {
        HashedHostKey hashedHostKey = new HashedHostKey(this, str, bArr);
        hashedHostKey.hash();
        return hashedHostKey;
    }

    public String deleteSubString(String str, String str2) {
        int length = str2.length();
        int length2 = str.length();
        int i = 0;
        while (i < length2) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                break;
            }
            if (str2.equals(str.substring(i, iIndexOf))) {
                return str.substring(0, i) + str.substring(iIndexOf + 1);
            }
            i = iIndexOf + 1;
        }
        if (str.endsWith(str2) && length2 - i == length) {
            return str.substring(0, length == length2 ? 0 : (length2 - length) - 1);
        }
        return str;
    }

    public void dump(OutputStream outputStream) {
        try {
            synchronized (this.pool) {
                for (int i = 0; i < this.pool.size(); i++) {
                    try {
                        dumpHostKey(outputStream, this.pool.elementAt(i));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception e) {
            this.jsch.getInstanceLogger().log(3, "unable to dump known hosts", e);
        }
    }

    public void dumpHostKey(OutputStream outputStream, HostKey hostKey) throws IOException {
        String marker = hostKey.getMarker();
        String host = hostKey.getHost();
        String type = hostKey.getType();
        String comment = hostKey.getComment();
        if (type.equals("UNKNOWN")) {
            outputStream.write(Util.str2byte(host));
            outputStream.write(lf);
            return;
        }
        if (marker.length() != 0) {
            outputStream.write(Util.str2byte(marker));
            outputStream.write(space);
        }
        outputStream.write(Util.str2byte(host));
        byte[] bArr = space;
        outputStream.write(bArr);
        outputStream.write(Util.str2byte(type));
        outputStream.write(bArr);
        outputStream.write(Util.str2byte(hostKey.getKey()));
        if (comment != null) {
            outputStream.write(bArr);
            outputStream.write(Util.str2byte(comment));
        }
        outputStream.write(lf);
    }

    public MAC getHMACSHA1() {
        if (this.hmacsha1 == null) {
            this.hmacsha1 = createHMAC(JSch.getConfig("hmac-sha1"));
        }
        return this.hmacsha1;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey() {
        return getHostKey(null, null);
    }

    public String getKnownHostsFile() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public String getKnownHostsRepositoryID() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2) {
        remove(str, str2, null);
    }

    public void setKnownHosts(InputStream inputStream) throws JSchException {
        int iName2type;
        String strByte2str;
        String string;
        String string2;
        this.pool.removeAllElements();
        StringBuilder sb = new StringBuilder();
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    byte[] bArr2 = bArr;
                    int i = 0;
                    while (true) {
                        int i2 = inputStream.read();
                        iName2type = -1;
                        if (i2 == -1) {
                            if (i != 0) {
                                break;
                            }
                            inputStream.close();
                            return;
                        } else if (i2 != 13) {
                            if (i2 == 10) {
                                break;
                            }
                            if (bArr2.length <= i) {
                                if (i > 10240) {
                                    break;
                                }
                                byte[] bArr3 = new byte[bArr2.length * 2];
                                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                bArr2 = bArr3;
                            }
                            int i3 = i + 1;
                            bArr2[i] = (byte) i2;
                            i = i3;
                        }
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 < i) {
                            byte b = bArr2[i4];
                            if (b != 32 && b != 9) {
                                if (b == 35) {
                                    strByte2str = Util.byte2str(bArr2, 0, i);
                                }
                                addInvalidLine(strByte2str);
                                bArr = bArr2;
                            }
                            i4++;
                        }
                        if (i4 >= i) {
                            strByte2str = Util.byte2str(bArr2, 0, i);
                        } else {
                            sb.setLength(0);
                            while (i4 < i) {
                                int i5 = i4 + 1;
                                byte b2 = bArr2[i4];
                                if (b2 != 32 && b2 != 9) {
                                    sb.append((char) b2);
                                    i4 = i5;
                                }
                                i4 = i5;
                                break;
                            }
                            String string3 = sb.toString();
                            if (i4 >= i || string3.length() == 0) {
                                strByte2str = Util.byte2str(bArr2, 0, i);
                            } else {
                                while (i4 < i) {
                                    byte b3 = bArr2[i4];
                                    if (b3 != 32 && b3 != 9) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                                if (string3.charAt(0) == '@') {
                                    sb.setLength(0);
                                    while (i4 < i) {
                                        int i6 = i4 + 1;
                                        byte b4 = bArr2[i4];
                                        if (b4 != 32 && b4 != 9) {
                                            sb.append((char) b4);
                                            i4 = i6;
                                        }
                                        i4 = i6;
                                        break;
                                    }
                                    string = sb.toString();
                                    if (i4 < i && string.length() != 0) {
                                        while (i4 < i) {
                                            byte b5 = bArr2[i4];
                                            if (b5 != 32 && b5 != 9) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        }
                                    } else {
                                        strByte2str = Util.byte2str(bArr2, 0, i);
                                    }
                                } else {
                                    string = string3;
                                    string3 = "";
                                }
                                sb.setLength(0);
                                while (i4 < i) {
                                    int i7 = i4 + 1;
                                    byte b6 = bArr2[i4];
                                    if (b6 != 32 && b6 != 9) {
                                        sb.append((char) b6);
                                        i4 = i7;
                                    }
                                    i4 = i7;
                                    break;
                                }
                                String string4 = sb.toString();
                                if (HostKey.name2type(string4) != -1) {
                                    iName2type = HostKey.name2type(string4);
                                } else {
                                    i4 = i;
                                }
                                if (i4 >= i) {
                                    strByte2str = Util.byte2str(bArr2, 0, i);
                                } else {
                                    while (i4 < i) {
                                        byte b7 = bArr2[i4];
                                        if (b7 != 32 && b7 != 9) {
                                            break;
                                        } else {
                                            i4++;
                                        }
                                    }
                                    sb.setLength(0);
                                    while (i4 < i) {
                                        int i8 = i4 + 1;
                                        byte b8 = bArr2[i4];
                                        if (b8 != 13) {
                                            if (b8 != 10 && b8 != 32 && b8 != 9) {
                                                sb.append((char) b8);
                                            }
                                            i4 = i8;
                                            break;
                                        }
                                        i4 = i8;
                                    }
                                    String string5 = sb.toString();
                                    if (string5.length() == 0) {
                                        strByte2str = Util.byte2str(bArr2, 0, i);
                                    } else {
                                        while (i4 < i) {
                                            byte b9 = bArr2[i4];
                                            if (b9 != 32 && b9 != 9) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        }
                                        if (i4 < i) {
                                            sb.setLength(0);
                                            while (i4 < i) {
                                                int i9 = i4 + 1;
                                                byte b10 = bArr2[i4];
                                                if (b10 != 13) {
                                                    if (b10 == 10) {
                                                        break;
                                                    } else {
                                                        sb.append((char) b10);
                                                    }
                                                }
                                                i4 = i9;
                                            }
                                            string2 = sb.toString();
                                        } else {
                                            string2 = null;
                                        }
                                        this.pool.addElement(new HashedHostKey(string3, string, iName2type, Util.fromBase64(Util.str2byte(string5), 0, string5.length()), string2));
                                    }
                                    bArr = bArr2;
                                }
                            }
                        }
                        addInvalidLine(strByte2str);
                        bArr = bArr2;
                    }
                }
            } catch (Throwable th) {
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            if (!(e instanceof JSchException)) {
                throw new JSchException(e.toString(), e);
            }
            throw ((JSchException) e);
        }
    }

    public void sync() {
        String str = this.known_hosts;
        if (str != null) {
            sync(str);
        }
    }

    public void syncKnownHostsFile(UserInfo userInfo) {
        boolean z;
        String knownHostsRepositoryID = getKnownHostsRepositoryID();
        if (knownHostsRepositoryID == null) {
            return;
        }
        File file = new File(Util.checkTilde(knownHostsRepositoryID));
        if (file.exists()) {
            z = true;
        } else {
            z = false;
            if (userInfo != null) {
                boolean zPromptYesNo = userInfo.promptYesNo(knownHostsRepositoryID.concat(" does not exist.\nAre you sure you want to create it?"));
                file = file.getParentFile();
                if (zPromptYesNo && file != null && !file.exists()) {
                    zPromptYesNo = userInfo.promptYesNo("The parent directory " + file + " does not exist.\nAre you sure you want to create it?");
                    if (zPromptYesNo) {
                        if (file.mkdirs()) {
                            userInfo.showMessage(file + " has been succesfully created.\nPlease check its access permission.");
                        } else {
                            userInfo.showMessage(file + " has not been created.");
                            zPromptYesNo = false;
                        }
                    }
                }
                if (file != null) {
                    z = zPromptYesNo;
                }
            }
        }
        if (z) {
            try {
                sync(knownHostsRepositoryID);
            } catch (Exception e) {
                this.jsch.getInstanceLogger().log(3, "unable to sync known host file " + file.getPath(), e);
            }
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey(String str, String str2) {
        HostKey[] hostKeyArr;
        synchronized (this.pool) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.pool.size(); i++) {
                    HostKey hostKeyElementAt = this.pool.elementAt(i);
                    if (hostKeyElementAt.type != -1 && (str == null || (hostKeyElementAt.isMatched(str) && (str2 == null || hostKeyElementAt.getType().equals(str2))))) {
                        arrayList.add(hostKeyElementAt);
                    }
                }
                int size = arrayList.size();
                hostKeyArr = new HostKey[size];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hostKeyArr[i2] = (HostKey) arrayList.get(i2);
                }
                if (str != null && str.startsWith("[") && str.indexOf("]:") > 1) {
                    HostKey[] hostKey = getHostKey(str.substring(1, str.indexOf("]:")), str2);
                    if (hostKey.length > 0) {
                        HostKey[] hostKeyArr2 = new HostKey[hostKey.length + size];
                        System.arraycopy(hostKeyArr, 0, hostKeyArr2, 0, size);
                        System.arraycopy(hostKey, 0, hostKeyArr2, size, hostKey.length);
                        hostKeyArr = hostKeyArr2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hostKeyArr;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2, byte[] bArr) {
        boolean z;
        synchronized (this.pool) {
            int i = 0;
            z = false;
            while (i < this.pool.size()) {
                try {
                    HostKey hostKeyElementAt = this.pool.elementAt(i);
                    if (str == null || (hostKeyElementAt.isMatched(str) && (str2 == null || (hostKeyElementAt.getType().equals(str2) && (bArr == null || Util.array_equals(bArr, hostKeyElementAt.key)))))) {
                        String host = hostKeyElementAt.getHost();
                        if (str == null || host.equals(str) || ((hostKeyElementAt instanceof HashedHostKey) && ((HashedHostKey) hostKeyElementAt).isHashed())) {
                            this.pool.removeElement(hostKeyElementAt);
                            i--;
                        } else {
                            hostKeyElementAt.host = deleteSubString(host, str);
                        }
                        z = true;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            try {
                sync();
            } catch (Exception unused) {
            }
        }
    }

    public void setKnownHosts(String str) {
        try {
            this.known_hosts = str;
            setKnownHosts(new FileInputStream(Util.checkTilde(str)));
        } catch (FileNotFoundException unused) {
        }
    }

    public synchronized void sync(String str) {
        if (str == null) {
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(Util.checkTilde(str));
        try {
            dump(fileOutputStream);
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
}
