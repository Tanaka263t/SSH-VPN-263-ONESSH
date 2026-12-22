package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Properties;
import java.util.Vector;
import javax.crypto.AEADBadTagException;
import o.RunnableC0008e;

/* JADX INFO: loaded from: classes.dex */
public class Session {
    private static final int PACKET_MAX_SIZE = 262144;
    static final int SSH_MSG_CHANNEL_CLOSE = 97;
    static final int SSH_MSG_CHANNEL_DATA = 94;
    static final int SSH_MSG_CHANNEL_EOF = 96;
    static final int SSH_MSG_CHANNEL_EXTENDED_DATA = 95;
    static final int SSH_MSG_CHANNEL_FAILURE = 100;
    static final int SSH_MSG_CHANNEL_OPEN = 90;
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_REQUEST = 98;
    static final int SSH_MSG_CHANNEL_SUCCESS = 99;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_MSG_DEBUG = 4;
    static final int SSH_MSG_DISCONNECT = 1;
    static final int SSH_MSG_EXT_INFO = 7;
    static final int SSH_MSG_GLOBAL_REQUEST = 80;
    static final int SSH_MSG_IGNORE = 2;
    static final int SSH_MSG_KEXDH_INIT = 30;
    static final int SSH_MSG_KEXDH_REPLY = 31;
    static final int SSH_MSG_KEXINIT = 20;
    static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static final int SSH_MSG_NEWKEYS = 21;
    static final int SSH_MSG_REQUEST_FAILURE = 82;
    static final int SSH_MSG_REQUEST_SUCCESS = 81;
    static final int SSH_MSG_SERVICE_ACCEPT = 6;
    static final int SSH_MSG_SERVICE_REQUEST = 5;
    static final int SSH_MSG_UNIMPLEMENTED = 3;
    private static final byte[] keepalivemsg = Util.str2byte("keepalive@jcraft.com");
    private static final byte[] nomoresessions = Util.str2byte("no-more-sessions@openssh.com");
    static Random random;
    private byte[] Ec2s;
    private byte[] Es2c;
    private byte[] IVc2s;
    private byte[] IVs2c;
    private byte[] I_C;
    private byte[] I_S;
    private byte[] K_S;
    private byte[] MACc2s;
    private byte[] MACs2c;
    private byte[] V_S;
    Buffer buf;
    private Cipher c2scipher;
    private MAC c2smac;
    private Compression deflater;
    String host;
    private Compression inflater;
    private IO io;
    JSch jsch;
    Logger logger;
    String org_host;
    Packet packet;
    int port;
    private Cipher s2ccipher;
    private MAC s2cmac;
    private byte[] s2cmac_result1;
    private byte[] s2cmac_result2;
    private byte[] session_id;
    private Socket socket;
    Runnable thread;
    private UserInfo userinfo;
    String username;
    private byte[] V_C = Util.str2byte("SSH-2.0-JSCH_" + JSch.VERSION);
    private int seqi = 0;
    private int seqo = 0;
    String[] guess = null;
    private int timeout = 0;
    private volatile boolean isConnected = false;
    private volatile boolean doExtInfo = false;
    private boolean enable_server_sig_algs = true;
    private boolean enable_ext_info_in_auth = true;
    private volatile boolean initialKex = true;
    private volatile boolean doStrictKex = false;
    private boolean enable_strict_kex = true;
    private boolean require_strict_kex = false;
    private volatile boolean isAuthed = false;
    private Thread connectThread = null;
    private Object lock = new Object();
    boolean x11_forwarding = false;
    boolean agent_forwarding = false;
    InputStream in = null;
    OutputStream out = null;
    SocketFactory socket_factory = null;
    private Hashtable<String, String> config = null;
    private Proxy proxy = null;
    private String hostKeyAlias = null;
    private int serverAliveInterval = 0;
    private int serverAliveCountMax = 1;
    private IdentityRepository identityRepository = null;
    private HostKeyRepository hostkeyRepository = null;
    private volatile String[] serverSigAlgs = null;
    private volatile boolean sshBugSigType74 = false;
    protected boolean daemon_thread = false;
    private volatile long kex_start_time = 0L;
    int max_auth_tries = 6;
    int auth_failures = 0;
    byte[] password = null;
    private volatile boolean in_kex = false;
    private volatile boolean in_prompt = false;
    private volatile String[] not_available_shks = null;
    int[] uncompress_len = new int[1];
    int[] compress_len = new int[1];
    private int s2ccipher_size = 8;
    private int c2scipher_size = 8;
    private GlobalRequestReply grr = new GlobalRequestReply();
    private HostKey hostkey = null;

    public static class Forwarding {
        String bind_address = null;
        int port = -1;
        String host = null;
        int hostport = -1;
        String socketPath = null;
    }

    public static class GlobalRequestReply {
        private int port;
        private int reply;
        private Thread thread;

        private GlobalRequestReply() {
            this.thread = null;
            this.reply = -1;
            this.port = 0;
        }

        public int getPort() {
            return this.port;
        }

        public int getReply() {
            return this.reply;
        }

        public Thread getThread() {
            return this.thread;
        }

        public void setPort(int i) {
            this.port = i;
        }

        public void setReply(int i) {
            this.reply = i;
        }

        public void setThread(Thread thread) {
            this.thread = thread;
            this.reply = -1;
        }
    }

    public Session(JSch jSch, String str, String str2, int i) throws Throwable {
        this.host = "127.0.0.1";
        this.org_host = "127.0.0.1";
        this.port = 22;
        this.username = null;
        this.jsch = jSch;
        Buffer buffer = new Buffer();
        this.buf = buffer;
        this.packet = new Packet(buffer);
        this.username = str;
        this.host = str2;
        this.org_host = str2;
        this.port = i;
        applyConfig();
        if (this.username == null) {
            this.username = Util.getSystemProperty("user.name");
        }
        if (this.username == null) {
            throw new JSchException("username is not given.");
        }
    }

    private int _setPortForwardingR(String str, int i) {
        int port;
        synchronized (this.grr) {
            Buffer buffer = new Buffer(200);
            Packet packet = new Packet(buffer);
            String strNormalize = ChannelForwardedTCPIP.normalize(str);
            this.grr.setThread(Thread.currentThread());
            this.grr.setPort(i);
            try {
                packet.reset();
                buffer.putByte((byte) 80);
                buffer.putString(Util.str2byte("tcpip-forward"));
                buffer.putByte((byte) 1);
                buffer.putString(Util.str2byte(strNormalize));
                buffer.putInt(i);
                write(packet);
                int reply = this.grr.getReply();
                int i2 = 0;
                while (i2 < 10 && reply == -1) {
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception unused) {
                    }
                    i2++;
                    reply = this.grr.getReply();
                }
                this.grr.setThread(null);
                if (reply != 1) {
                    throw new JSchException("remote port forwarding failed for listen port " + i);
                }
                port = this.grr.getPort();
            } catch (Exception e) {
                this.grr.setThread(null);
                throw new JSchException(e.toString(), e);
            }
        }
        return port;
    }

    private void _write(Packet packet) {
        boolean z = this.initialKex;
        boolean z2 = this.doStrictKex;
        boolean z3 = this.enable_strict_kex;
        boolean z4 = this.require_strict_kex;
        boolean z5 = packet.buffer.getCommand() == SSH_MSG_NEWKEYS && z2;
        synchronized (this.lock) {
            try {
                encode(packet);
                IO io = this.io;
                if (io != null) {
                    io.put(packet);
                    int i = this.seqo + 1;
                    this.seqo = i;
                    if (i == 0 && ((z3 || z4) && z)) {
                        throw new JSchStrictKexException("outgoing sequence number wrapped during initial KEX");
                    }
                    if (z5) {
                        this.seqo = 0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5 && this.io != null && getLogger().isEnabled(1)) {
            getLogger().log(1, "Reset outgoing sequence number after sending SSH_MSG_NEWKEYS for strict KEX");
        }
    }

    private void applyConfig() throws Throwable {
        String user;
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        if (this.username == null && (user = config.getUser()) != null) {
            this.username = user;
        }
        String hostname = config.getHostname();
        if (hostname != null) {
            this.host = hostname;
        }
        int port = config.getPort();
        if (port != -1) {
            this.port = port;
        }
        checkConfig(config, "kex");
        checkConfig(config, "server_host_key");
        checkConfig(config, "prefer_known_host_key_types");
        checkConfig(config, "enable_server_sig_algs");
        checkConfig(config, "enable_ext_info_in_auth");
        checkConfig(config, "enable_strict_kex");
        checkConfig(config, "require_strict_kex");
        checkConfig(config, "enable_pubkey_auth_query");
        checkConfig(config, "try_additional_pubkey_algorithms");
        checkConfig(config, "enable_auth_none");
        checkConfig(config, "use_sftp_write_flush_workaround");
        checkConfig(config, "cipher.c2s");
        checkConfig(config, "cipher.s2c");
        checkConfig(config, "mac.c2s");
        checkConfig(config, "mac.s2c");
        checkConfig(config, "compression.c2s");
        checkConfig(config, "compression.s2c");
        checkConfig(config, "compression_level");
        checkConfig(config, "StrictHostKeyChecking");
        checkConfig(config, "HashKnownHosts");
        checkConfig(config, "PreferredAuthentications");
        checkConfig(config, "PubkeyAcceptedAlgorithms");
        checkConfig(config, "FingerprintHash");
        checkConfig(config, "MaxAuthTries");
        checkConfig(config, "ClearAllForwardings");
        String value = config.getValue("HostKeyAlias");
        if (value != null) {
            setHostKeyAlias(value);
        }
        String value2 = config.getValue("UserKnownHostsFile");
        if (value2 != null) {
            KnownHosts knownHosts = new KnownHosts(this.jsch);
            knownHosts.setKnownHosts(value2);
            setHostKeyRepository(knownHosts);
        }
        String[] values = config.getValues("IdentityFile");
        if (values != null) {
            String[] values2 = configRepository.getConfig("").getValues("IdentityFile");
            if (values2 != null) {
                for (String str : values2) {
                    this.jsch.addIdentity(str);
                }
            } else {
                values2 = new String[0];
            }
            if (values.length - values2.length > 0) {
                IdentityRepositoryWrapper identityRepositoryWrapper = new IdentityRepositoryWrapper(this.jsch.getIdentityRepository(), true);
                for (String str2 : values) {
                    for (String str3 : values2) {
                        if (str2.equals(str3)) {
                            str2 = null;
                            break;
                        }
                    }
                    if (str2 != null) {
                        identityRepositoryWrapper.add(IdentityFile.newInstance(str2, null, this.jsch.instLogger));
                    }
                }
                setIdentityRepository(identityRepositoryWrapper);
            }
        }
        String value3 = config.getValue("ServerAliveInterval");
        if (value3 != null) {
            try {
                setServerAliveInterval(Integer.parseInt(value3));
            } catch (NumberFormatException unused) {
            }
        }
        String value4 = config.getValue("ConnectTimeout");
        if (value4 != null) {
            try {
                setTimeout(Integer.parseInt(value4));
            } catch (NumberFormatException unused2) {
            }
        }
        String value5 = config.getValue("MaxAuthTries");
        if (value5 != null) {
            setConfig("MaxAuthTries", value5);
        }
        String value6 = config.getValue("ClearAllForwardings");
        if (value6 != null) {
            setConfig("ClearAllForwardings", value6);
        }
    }

    private void applyConfigChannel(ChannelSession channelSession) {
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        String value = config.getValue("ForwardAgent");
        if (value != null) {
            channelSession.setAgentForwarding(value.equals("yes"));
        }
        String value2 = config.getValue("RequestTTY");
        if (value2 != null) {
            channelSession.setPty(value2.equals("yes"));
        }
    }

    public static boolean checkCipher(String str) {
        try {
            Cipher cipher = (Cipher) Class.forName(str).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
            cipher.init(0, new byte[cipher.getBlockSize()], new byte[cipher.getIVSize()]);
            return true;
        } catch (Exception | NoClassDefFoundError unused) {
            return false;
        }
    }

    private String[] checkCiphers(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (getLogger().isEnabled(1)) {
                getLogger().log(1, "CheckCiphers: ".concat(str));
            }
            String config = getConfig("cipher.c2s");
            String config2 = getConfig("cipher.s2c");
            Vector vector = new Vector();
            for (String str2 : Util.split(str, ",")) {
                if ((config2.indexOf(str2) != -1 || config.indexOf(str2) != -1) && !checkCipher(getConfig(str2))) {
                    vector.addElement(str2);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (getLogger().isEnabled(1)) {
                for (int i = 0; i < size; i++) {
                    getLogger().log(1, strArr[i] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private void checkConfig(ConfigRepository.Config config, String str) {
        String value = config.getValue(str);
        if (value == null && str.equals("PubkeyAcceptedAlgorithms")) {
            value = config.getValue("PubkeyAcceptedKeyTypes");
        }
        if (value != null) {
            setConfig(str, value);
        }
    }

    private void checkHost(String str, int i, KeyExchange keyExchange) throws JSchException {
        int iCheck;
        String knownHostsRepositoryID;
        boolean zPromptYesNo;
        boolean z;
        String config = getConfig("StrictHostKeyChecking");
        String str2 = this.hostKeyAlias;
        if (str2 != null) {
            str = str2;
        }
        byte[] hostKey = keyExchange.getHostKey();
        String keyType = keyExchange.getKeyType();
        String fingerPrint = keyExchange.getFingerPrint();
        if (this.hostKeyAlias == null && i != 22) {
            str = "[" + str + "]:" + i;
        }
        HostKeyRepository hostKeyRepository = getHostKeyRepository();
        this.hostkey = (getConfig("HashKnownHosts").equals("yes") && (hostKeyRepository instanceof KnownHosts)) ? ((KnownHosts) hostKeyRepository).createHashedHostKey(str, hostKey) : new HostKey(str, hostKey);
        synchronized (hostKeyRepository) {
            iCheck = hostKeyRepository.check(str, hostKey);
        }
        if ((config.equals("ask") || config.equals("yes")) && iCheck == 2) {
            synchronized (hostKeyRepository) {
                knownHostsRepositoryID = hostKeyRepository.getKnownHostsRepositoryID();
            }
            if (knownHostsRepositoryID == null) {
                knownHostsRepositoryID = "known_hosts";
            }
            if (this.userinfo != null) {
                String str3 = "WARNING: REMOTE HOST IDENTIFICATION HAS CHANGED!\nIT IS POSSIBLE THAT SOMEONE IS DOING SOMETHING NASTY!\nSomeone could be eavesdropping on you right now (man-in-the-middle attack)!\nIt is also possible that the " + keyType + " host key has just been changed.\nThe fingerprint for the " + keyType + " key sent by the remote host " + str + " is\n" + fingerPrint + ".\nPlease contact your system administrator.\nAdd correct host key in " + knownHostsRepositoryID + " to get rid of this message.";
                if (config.equals("ask")) {
                    zPromptYesNo = this.userinfo.promptYesNo(str3 + "\nDo you want to delete the old key and insert the new key?");
                } else {
                    this.userinfo.showMessage(str3);
                    zPromptYesNo = false;
                }
            } else {
                zPromptYesNo = false;
            }
            if (!zPromptYesNo) {
                throw new JSchException("HostKey has been changed: " + str);
            }
            synchronized (hostKeyRepository) {
                hostKeyRepository.remove(str, keyExchange.getKeyAlgorithName(), null);
            }
            z = true;
        } else {
            z = false;
        }
        if ((config.equals("ask") || config.equals("yes")) && iCheck != 0 && !z) {
            if (config.equals("yes")) {
                throw new JSchException("reject HostKey: " + str);
            }
            UserInfo userInfo = this.userinfo;
            if (userInfo == null) {
                if (iCheck != 1) {
                    throw new JSchChangedHostKeyException("HostKey has been changed: " + str);
                }
                throw new JSchUnknownHostKeyException("UnknownHostKey: " + str + ". " + keyType + " key fingerprint is " + fingerPrint);
            }
            if (!userInfo.promptYesNo("The authenticity of host '" + str + "' can't be established.\n" + keyType + " key fingerprint is " + fingerPrint + ".\nAre you sure you want to continue connecting?")) {
                throw new JSchException("reject HostKey: " + str);
            }
            z = true;
        }
        if (config.equals("no") && 1 == iCheck) {
            z = true;
        }
        if (iCheck == 0) {
            HostKey[] hostKey2 = hostKeyRepository.getHostKey(str, keyExchange.getKeyAlgorithName());
            String strByte2str = Util.byte2str(Util.toBase64(hostKey, 0, hostKey.length, true));
            for (int i2 = 0; i2 < hostKey2.length; i2++) {
                if (hostKey2[i2].getKey().equals(strByte2str) && hostKey2[i2].getMarker().equals("@revoked")) {
                    UserInfo userInfo2 = this.userinfo;
                    if (userInfo2 != null) {
                        userInfo2.showMessage("The " + keyType + " host key for " + str + " is marked as revoked.\nThis could mean that a stolen key is being used to impersonate this host.");
                    }
                    if (getLogger().isEnabled(1)) {
                        getLogger().log(1, "Host '" + str + "' has provided revoked key.");
                    }
                    throw new JSchRevokedHostKeyException("revoked HostKey: " + str);
                }
            }
        }
        if (iCheck == 0 && getLogger().isEnabled(1)) {
            getLogger().log(1, "Host '" + str + "' is known and matches the " + keyType + " host key");
        }
        if (z && getLogger().isEnabled(2)) {
            getLogger().log(2, "Permanently added '" + str + "' (" + keyType + ") to the list of known hosts.");
        }
        if (z) {
            synchronized (hostKeyRepository) {
                hostKeyRepository.add(this.hostkey, this.userinfo);
            }
        }
    }

    public static boolean checkKex(Session session, String str) {
        try {
            ((KeyExchange) Class.forName(str).asSubclass(KeyExchange.class).getDeclaredConstructor(null).newInstance(null)).doInit(session, null, null, null, null);
            return true;
        } catch (Exception | NoClassDefFoundError unused) {
            return false;
        }
    }

    private String[] checkKexes(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (getLogger().isEnabled(1)) {
                getLogger().log(1, "CheckKexes: ".concat(str));
            }
            Vector vector = new Vector();
            String[] strArrSplit = Util.split(str, ",");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (!checkKex(this, getConfig(strArrSplit[i]))) {
                    vector.addElement(strArrSplit[i]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (getLogger().isEnabled(1)) {
                for (int i2 = 0; i2 < size; i2++) {
                    getLogger().log(1, strArr[i2] + " is not available.");
                }
            }
        }
        return strArr;
    }

    public static boolean checkMac(String str) {
        try {
            MAC mac = (MAC) Class.forName(str).asSubclass(MAC.class).getDeclaredConstructor(null).newInstance(null);
            mac.init(new byte[mac.getBlockSize()]);
            return true;
        } catch (Exception | NoClassDefFoundError unused) {
            return false;
        }
    }

    private String[] checkMacs(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (getLogger().isEnabled(1)) {
                getLogger().log(1, "CheckMacs: ".concat(str));
            }
            String config = getConfig("mac.c2s");
            String config2 = getConfig("mac.s2c");
            Vector vector = new Vector();
            for (String str2 : Util.split(str, ",")) {
                if ((config2.indexOf(str2) != -1 || config.indexOf(str2) != -1) && !checkMac(getConfig(str2))) {
                    vector.addElement(str2);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (getLogger().isEnabled(1)) {
                for (int i = 0; i < size; i++) {
                    getLogger().log(1, strArr[i] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private boolean checkServerExtInfo() {
        Buffer buffer = new Buffer(this.I_S);
        buffer.setOffSet(17);
        byte[] string = buffer.getString();
        int i = 0;
        int i2 = 0;
        while (i < string.length) {
            while (i < string.length && string[i] != 44) {
                i++;
            }
            if (i2 != i) {
                if ("ext-info-s".equals(Util.byte2str(string, i2, i - i2))) {
                    return true;
                }
                i2 = i + 1;
                i = i2;
            }
        }
        return false;
    }

    private boolean checkServerStrictKex() {
        Buffer buffer = new Buffer(this.I_S);
        buffer.setOffSet(17);
        byte[] string = buffer.getString();
        int i = 0;
        int i2 = 0;
        while (i < string.length) {
            while (i < string.length && string[i] != 44) {
                i++;
            }
            if (i2 != i) {
                if ("kex-strict-s-v00@openssh.com".equals(Util.byte2str(string, i2, i - i2))) {
                    return true;
                }
                i2 = i + 1;
                i = i2;
            }
        }
        return false;
    }

    private String[] checkSignatures(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (getLogger().isEnabled(1)) {
                getLogger().log(1, "CheckSignatures: ".concat(str));
            }
            Vector vector = new Vector();
            String[] strArrSplit = Util.split(str, ",");
            for (int i = 0; i < strArrSplit.length; i++) {
                try {
                    ((Signature) Class.forName(JSch.getConfig(strArrSplit[i])).asSubclass(Signature.class).getDeclaredConstructor(null).newInstance(null)).init();
                } catch (Exception | NoClassDefFoundError unused) {
                    vector.addElement(strArrSplit[i]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (getLogger().isEnabled(1)) {
                for (int i2 = 0; i2 < size; i2++) {
                    getLogger().log(1, strArr[i2] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private byte[] expandKey(Buffer buffer, byte[] bArr, byte[] bArr2, byte[] bArr3, HASH hash, int i) {
        int blockSize = hash.getBlockSize();
        while (bArr3.length < i) {
            buffer.reset();
            buffer.putByte(bArr);
            buffer.putByte(bArr2);
            buffer.putByte(bArr3);
            hash.update(buffer.buffer, 0, buffer.index);
            byte[] bArr4 = new byte[bArr3.length + blockSize];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            System.arraycopy(hash.digest(), 0, bArr4, bArr3.length, blockSize);
            Util.bzero(bArr3);
            bArr3 = bArr4;
        }
        return bArr3;
    }

    private void initDeflater(String str) {
        int i;
        Compression compression = this.deflater;
        if (str.equals("none")) {
            this.deflater = null;
            if (compression != null) {
                compression.end();
                return;
            }
            return;
        }
        String config = getConfig(str);
        if (config != null) {
            if (str.equals("zlib") || (this.isAuthed && str.equals("zlib@openssh.com"))) {
                try {
                    try {
                        this.deflater = (Compression) Class.forName(config).asSubclass(Compression.class).getDeclaredConstructor(null).newInstance(null);
                        try {
                            i = Integer.parseInt(getConfig("compression_level"));
                        } catch (Exception unused) {
                            i = 6;
                        }
                        this.deflater.init(1, i, this);
                        if (compression != null) {
                            compression.end();
                        }
                    } catch (Exception e) {
                        throw new JSchException(e.toString(), e);
                    }
                } catch (Throwable th) {
                    if (compression != null) {
                        compression.end();
                    }
                    throw th;
                }
            }
        }
    }

    private void initInflater(String str) {
        Compression compression = this.inflater;
        if (str.equals("none")) {
            this.inflater = null;
            if (compression != null) {
                compression.end();
                return;
            }
            return;
        }
        String config = getConfig(str);
        if (config != null) {
            if (str.equals("zlib") || (this.isAuthed && str.equals("zlib@openssh.com"))) {
                try {
                    try {
                        Compression compression2 = (Compression) Class.forName(config).asSubclass(Compression.class).getDeclaredConstructor(null).newInstance(null);
                        this.inflater = compression2;
                        compression2.init(0, 0, this);
                        if (compression != null) {
                            compression.end();
                        }
                    } catch (Exception e) {
                        throw new JSchException(e.toString(), e);
                    }
                } catch (Throwable th) {
                    if (compression != null) {
                        compression.end();
                    }
                    throw th;
                }
            }
        }
    }

    private KeyExchange receive_kexinit(Buffer buffer) throws JSchException {
        int i = buffer.getInt();
        if (i != buffer.getLength()) {
            buffer.getByte();
            this.I_S = new byte[buffer.index - 5];
        } else {
            this.I_S = new byte[(i - 1) - buffer.getByte()];
        }
        byte[] bArr = buffer.buffer;
        int i2 = buffer.s;
        byte[] bArr2 = this.I_S;
        System.arraycopy(bArr, i2, bArr2, 0, bArr2.length);
        if (this.initialKex) {
            if (this.enable_strict_kex || this.require_strict_kex) {
                this.doStrictKex = checkServerStrictKex();
                if (this.doStrictKex) {
                    if (getLogger().isEnabled(1)) {
                        getLogger().log(1, "Doing strict KEX");
                    }
                    if (this.seqi != 1) {
                        throw new JSchStrictKexException("KEXINIT not first packet from server");
                    }
                } else if (this.require_strict_kex) {
                    throw new JSchStrictKexException("Strict KEX not supported by server");
                }
            }
            if (this.enable_server_sig_algs) {
                this.doExtInfo = checkServerExtInfo();
                if (this.doExtInfo && getLogger().isEnabled(1)) {
                    getLogger().log(1, "ext-info messaging supported by server");
                }
            }
        }
        if (!this.in_kex) {
            send_kexinit();
        }
        String[] strArrGuess = KeyExchange.guess(this, this.I_S, this.I_C);
        this.guess = strArrGuess;
        if (strArrGuess[0].equals("ext-info-c") || this.guess[0].equals("ext-info-s") || this.guess[0].equals("kex-strict-c-v00@openssh.com") || this.guess[0].equals("kex-strict-s-v00@openssh.com")) {
            throw new JSchException("Invalid Kex negotiated: " + this.guess[0]);
        }
        if (!this.isAuthed && (this.guess[2].equals("none") || this.guess[3].equals("none"))) {
            throw new JSchException("NONE Cipher should not be chosen before authentification is successed.");
        }
        try {
            KeyExchange keyExchange = (KeyExchange) Class.forName(getConfig(this.guess[0])).asSubclass(KeyExchange.class).getDeclaredConstructor(null).newInstance(null);
            keyExchange.doInit(this, this.V_S, this.V_C, this.I_S, this.I_C);
            return keyExchange;
        } catch (Exception | NoClassDefFoundError e) {
            throw new JSchException(e.toString(), e);
        }
    }

    private void receive_newkeys(Buffer buffer, KeyExchange keyExchange) {
        try {
            updateKeys(keyExchange);
            keyExchange.clearK();
            this.in_kex = false;
            if (this.doStrictKex) {
                this.seqi = 0;
                if (getLogger().isEnabled(1)) {
                    getLogger().log(1, "Reset incoming sequence number after receiving SSH_MSG_NEWKEYS for strict KEX");
                }
            }
        } catch (Throwable th) {
            keyExchange.clearK();
            throw th;
        }
    }

    private void requestPortForwarding() throws JSchException {
        ConfigRepository configRepository;
        if (getConfig("ClearAllForwardings").equals("yes") || (configRepository = this.jsch.getConfigRepository()) == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        String[] values = config.getValues("LocalForward");
        if (values != null) {
            for (String str : values) {
                setPortForwardingL(str);
            }
        }
        String[] values2 = config.getValues("RemoteForward");
        if (values2 != null) {
            for (String str2 : values2) {
                setPortForwardingR(str2);
            }
        }
    }

    private void send_extinfo() {
        this.packet.reset();
        this.buf.putByte((byte) 7);
        this.buf.putInt(1);
        this.buf.putString(Util.str2byte("ext-info-in-auth@openssh.com"));
        this.buf.putString(Util.str2byte("0"));
        write(this.packet);
        if (getLogger().isEnabled(1)) {
            getLogger().log(1, "SSH_MSG_EXT_INFO sent");
        }
    }

    private void send_kexinit() throws JSchException {
        if (this.in_kex) {
            return;
        }
        String config = getConfig("cipher.c2s");
        String config2 = getConfig("cipher.s2c");
        String[] strArrCheckCiphers = checkCiphers(getConfig("CheckCiphers"));
        if (strArrCheckCiphers != null && strArrCheckCiphers.length > 0) {
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "cipher.c2s proposal before removing unavailable algos is: " + config);
                getLogger().log(0, "cipher.s2c proposal before removing unavailable algos is: " + config2);
            }
            config = Util.diffString(config, strArrCheckCiphers);
            config2 = Util.diffString(config2, strArrCheckCiphers);
            if (config == null || config2 == null) {
                throw new JSchException("There are not any available ciphers.");
            }
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "cipher.c2s proposal after removing unavailable algos is: ".concat(config));
                getLogger().log(0, "cipher.s2c proposal after removing unavailable algos is: ".concat(config2));
            }
        }
        String config3 = getConfig("mac.c2s");
        String config4 = getConfig("mac.s2c");
        String[] strArrCheckMacs = checkMacs(getConfig("CheckMacs"));
        if (strArrCheckMacs != null && strArrCheckMacs.length > 0) {
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "mac.c2s proposal before removing unavailable algos is: " + config3);
                getLogger().log(0, "mac.s2c proposal before removing unavailable algos is: " + config4);
            }
            String strDiffString = Util.diffString(config3, strArrCheckMacs);
            String strDiffString2 = Util.diffString(config4, strArrCheckMacs);
            if (strDiffString == null || strDiffString2 == null) {
                throw new JSchException("There are not any available macs.");
            }
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "mac.c2s proposal after removing unavailable algos is: ".concat(strDiffString));
                getLogger().log(0, "mac.s2c proposal after removing unavailable algos is: ".concat(strDiffString2));
            }
        }
        String config5 = getConfig("kex");
        String[] strArrCheckKexes = checkKexes(getConfig("CheckKexes"));
        if (strArrCheckKexes != null && strArrCheckKexes.length > 0) {
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "kex proposal before removing unavailable algos is: " + config5);
            }
            config5 = Util.diffString(config5, strArrCheckKexes);
            if (config5 == null) {
                throw new JSchException("There are not any available kexes.");
            }
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "kex proposal after removing unavailable algos is: ".concat(config5));
            }
        }
        if (this.enable_server_sig_algs && !this.isAuthed) {
            config5 = config5 + ",ext-info-c";
        }
        if ((this.enable_strict_kex || this.require_strict_kex) && this.initialKex) {
            config5 = config5 + ",kex-strict-c-v00@openssh.com";
        }
        String config6 = getConfig("server_host_key");
        String[] strArrCheckSignatures = checkSignatures(getConfig("CheckSignatures"));
        this.not_available_shks = strArrCheckSignatures;
        if (strArrCheckSignatures != null && strArrCheckSignatures.length > 0) {
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "server_host_key proposal before removing unavailable algos is: " + config6);
            }
            config6 = Util.diffString(config6, strArrCheckSignatures);
            if (config6 == null) {
                throw new JSchException("There are not any available sig algorithm.");
            }
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "server_host_key proposal after removing unavailable algos is: ".concat(config6));
            }
        }
        if (getConfig("prefer_known_host_key_types").equals("yes")) {
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "server_host_key proposal before known_host reordering is: " + config6);
            }
            HostKeyRepository hostKeyRepository = getHostKeyRepository();
            String str = this.host;
            String str2 = this.hostKeyAlias;
            if (str2 != null) {
                str = str2;
            }
            if (str2 == null && this.port != 22) {
                str = "[" + str + "]:" + this.port;
            }
            HostKey[] hostKey = hostKeyRepository.getHostKey(str, null);
            if (hostKey != null && hostKey.length > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(Arrays.asList(Util.split(config6, ",")));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    String str4 = (str3.equals("rsa-sha2-256") || str3.equals("rsa-sha2-512") || str3.equals("ssh-rsa-sha224@ssh.com") || str3.equals("ssh-rsa-sha256@ssh.com") || str3.equals("ssh-rsa-sha384@ssh.com") || str3.equals("ssh-rsa-sha512@ssh.com")) ? "ssh-rsa" : str3;
                    for (HostKey hostKey2 : hostKey) {
                        if (hostKey2.getType().equals(str4)) {
                            arrayList.add(str3);
                            it.remove();
                            break;
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    arrayList.addAll(arrayList2);
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it2.next());
                            if (!it2.hasNext()) {
                                break;
                            } else {
                                sb.append((CharSequence) ",");
                            }
                        }
                    }
                    config6 = sb.toString();
                }
            }
            if (getLogger().isEnabled(0)) {
                getLogger().log(0, "server_host_key proposal after known_host reordering is: " + config6);
            }
        }
        this.kex_start_time = System.currentTimeMillis();
        this.in_kex = true;
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 20);
        synchronized (random) {
            random.fill(buffer.buffer, buffer.index, 16);
            buffer.skip(16);
        }
        buffer.putString(Util.str2byte(config5));
        buffer.putString(Util.str2byte(config6));
        buffer.putString(Util.str2byte(config));
        buffer.putString(Util.str2byte(config2));
        buffer.putString(Util.str2byte(getConfig("mac.c2s")));
        buffer.putString(Util.str2byte(getConfig("mac.s2c")));
        buffer.putString(Util.str2byte(getConfig("compression.c2s")));
        buffer.putString(Util.str2byte(getConfig("compression.s2c")));
        buffer.putString(Util.str2byte(getConfig("lang.c2s")));
        buffer.putString(Util.str2byte(getConfig("lang.s2c")));
        buffer.putByte((byte) 0);
        buffer.putInt(0);
        buffer.setOffSet(5);
        byte[] bArr = new byte[buffer.getLength()];
        this.I_C = bArr;
        buffer.getByte(bArr);
        write(packet);
        if (getLogger().isEnabled(1)) {
            getLogger().log(1, "SSH_MSG_KEXINIT sent");
        }
    }

    private void send_newkeys() {
        this.packet.reset();
        this.buf.putByte((byte) 21);
        write(this.packet);
        if (getLogger().isEnabled(1)) {
            getLogger().log(1, "SSH_MSG_NEWKEYS sent");
        }
    }

    private void start_discard(Buffer buffer, Cipher cipher, MAC mac, int i, int i2) throws JSchException {
        IOException e;
        if (!cipher.isCBC() || (mac != null && mac.isEtM())) {
            throw new JSchException("Packet corrupt");
        }
        if (mac != null) {
            mac.update(this.seqi);
            mac.update(buffer.buffer, 0, i);
        }
        while (i2 > 0) {
            try {
                buffer.reset();
                byte[] bArr = buffer.buffer;
                int length = i2 > bArr.length ? bArr.length : i2;
                this.io.getByte(bArr, 0, length);
                if (mac != null) {
                    mac.update(buffer.buffer, 0, length);
                }
                i2 -= length;
            } catch (IOException e2) {
                e = e2;
                if (getLogger().isEnabled(3)) {
                    getLogger().log(3, "start_discard finished early due to " + e.getMessage(), e);
                }
            }
        }
        e = null;
        if (mac != null) {
            mac.doFinal(buffer.buffer, 0);
        }
        JSchException jSchException = new JSchException("Packet corrupt");
        if (e == null) {
            throw jSchException;
        }
        jSchException.addSuppressed(e);
        throw jSchException;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0240 */
    /* JADX WARN: Code duplicated, block: B:30:0x0241 */
    private void updateKeys(KeyExchange keyExchange) throws Throwable {
        Throwable e;
        byte[] bArr;
        byte[] bArr2;
        byte[] k = keyExchange.getK();
        byte[] h = keyExchange.getH();
        HASH hash = keyExchange.getHash();
        if (this.session_id == null) {
            byte[] bArr3 = new byte[h.length];
            this.session_id = bArr3;
            System.arraycopy(h, 0, bArr3, 0, h.length);
        }
        this.buf.reset();
        this.buf.putByte(k);
        this.buf.putByte(h);
        this.buf.putByte((byte) 65);
        this.buf.putByte(this.session_id);
        Buffer buffer = this.buf;
        hash.update(buffer.buffer, 0, buffer.index);
        this.IVc2s = hash.digest();
        Buffer buffer2 = this.buf;
        int i = buffer2.index;
        int length = (i - this.session_id.length) - 1;
        byte[] bArr4 = buffer2.buffer;
        bArr4[length] = (byte) (bArr4[length] + 1);
        hash.update(bArr4, 0, i);
        this.IVs2c = hash.digest();
        Buffer buffer3 = this.buf;
        byte[] bArr5 = buffer3.buffer;
        bArr5[length] = (byte) (bArr5[length] + 1);
        hash.update(bArr5, 0, buffer3.index);
        this.Ec2s = hash.digest();
        Buffer buffer4 = this.buf;
        byte[] bArr6 = buffer4.buffer;
        bArr6[length] = (byte) (bArr6[length] + 1);
        hash.update(bArr6, 0, buffer4.index);
        this.Es2c = hash.digest();
        Buffer buffer5 = this.buf;
        byte[] bArr7 = buffer5.buffer;
        bArr7[length] = (byte) (bArr7[length] + 1);
        hash.update(bArr7, 0, buffer5.index);
        this.MACc2s = hash.digest();
        Buffer buffer6 = this.buf;
        byte[] bArr8 = buffer6.buffer;
        bArr8[length] = (byte) (bArr8[length] + 1);
        hash.update(bArr8, 0, buffer6.index);
        this.MACs2c = hash.digest();
        try {
            this.s2ccipher = (Cipher) Class.forName(getConfig(this.guess[3])).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
            while (true) {
                int blockSize = this.s2ccipher.getBlockSize();
                bArr = this.Es2c;
                if (blockSize <= bArr.length) {
                    break;
                }
                this.buf.reset();
                this.buf.putByte(k);
                this.buf.putByte(h);
                this.buf.putByte(this.Es2c);
                Buffer buffer7 = this.buf;
                hash.update(buffer7.buffer, 0, buffer7.index);
                byte[] bArrDigest = hash.digest();
                byte[] bArr9 = this.Es2c;
                byte[] bArr10 = new byte[bArr9.length + bArrDigest.length];
                System.arraycopy(bArr9, 0, bArr10, 0, bArr9.length);
                System.arraycopy(bArrDigest, 0, bArr10, this.Es2c.length, bArrDigest.length);
                this.Es2c = bArr10;
            }
            this.s2ccipher.init(1, bArr, this.IVs2c);
            this.s2ccipher_size = this.s2ccipher.getIVSize();
            if (!this.s2ccipher.isAEAD()) {
                MAC mac = (MAC) Class.forName(getConfig(this.guess[5])).asSubclass(MAC.class).getDeclaredConstructor(null).newInstance(null);
                this.s2cmac = mac;
                byte[] bArrExpandKey = expandKey(this.buf, k, h, this.MACs2c, hash, mac.getBlockSize());
                this.MACs2c = bArrExpandKey;
                this.s2cmac.init(bArrExpandKey);
                this.s2cmac_result1 = new byte[this.s2cmac.getBlockSize()];
                this.s2cmac_result2 = new byte[this.s2cmac.getBlockSize()];
            }
            this.c2scipher = (Cipher) Class.forName(getConfig(this.guess[2])).asSubclass(Cipher.class).getDeclaredConstructor(null).newInstance(null);
            while (true) {
                int blockSize2 = this.c2scipher.getBlockSize();
                bArr2 = this.Ec2s;
                if (blockSize2 <= bArr2.length) {
                    break;
                }
                this.buf.reset();
                this.buf.putByte(k);
                this.buf.putByte(h);
                this.buf.putByte(this.Ec2s);
                Buffer buffer8 = this.buf;
                hash.update(buffer8.buffer, 0, buffer8.index);
                byte[] bArrDigest2 = hash.digest();
                byte[] bArr11 = this.Ec2s;
                byte[] bArr12 = new byte[bArr11.length + bArrDigest2.length];
                System.arraycopy(bArr11, 0, bArr12, 0, bArr11.length);
                System.arraycopy(bArrDigest2, 0, bArr12, this.Ec2s.length, bArrDigest2.length);
                this.Ec2s = bArr12;
            }
            this.c2scipher.init(0, bArr2, this.IVc2s);
            this.c2scipher_size = this.c2scipher.getIVSize();
            if (!this.c2scipher.isAEAD()) {
                MAC mac2 = (MAC) Class.forName(getConfig(this.guess[4])).asSubclass(MAC.class).getDeclaredConstructor(null).newInstance(null);
                this.c2smac = mac2;
                byte[] bArrExpandKey2 = expandKey(this.buf, k, h, this.MACc2s, hash, mac2.getBlockSize());
                this.MACc2s = bArrExpandKey2;
                this.c2smac.init(bArrExpandKey2);
            }
            initDeflater(this.guess[6]);
            initInflater(this.guess[7]);
        } catch (Exception e2) {
            e = e2;
            if (e instanceof JSchException) {
                throw new JSchException(e.toString(), e);
            }
            throw e;
        } catch (NoClassDefFoundError e3) {
            e = e3;
            if (e instanceof JSchException) {
                throw new JSchException(e.toString(), e);
            }
            throw e;
        }
    }

    public void addChannel(Channel channel) {
        channel.setSession(this);
    }

    public void connect() throws JSchException {
        connect(this.timeout);
    }

    public void delPortForwardingL(int i) {
        delPortForwardingL("127.0.0.1", i);
    }

    public void delPortForwardingR(int i) {
        delPortForwardingR(null, i);
    }

    public void disconnect() {
        if (this.isConnected) {
            if (getLogger().isEnabled(1)) {
                getLogger().log(1, "Disconnecting from " + this.host + " port " + this.port);
            }
            Channel.disconnect(this);
            this.isConnected = false;
            PortWatcher.delPort(this);
            ChannelForwardedTCPIP.delPort(this);
            ChannelX11.removeFakedCookie(this);
            synchronized (this.lock) {
                try {
                    if (this.connectThread != null) {
                        Thread.yield();
                        this.connectThread.interrupt();
                        this.connectThread = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.thread = null;
            try {
                IO io = this.io;
                if (io != null) {
                    InputStream inputStream = io.in;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    OutputStream outputStream = this.io.out;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    OutputStream outputStream2 = this.io.out_ext;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                }
                Proxy proxy = this.proxy;
                if (proxy == null) {
                    Socket socket = this.socket;
                    if (socket != null) {
                        socket.close();
                    }
                } else {
                    synchronized (proxy) {
                        this.proxy.close();
                    }
                    this.proxy = null;
                }
            } catch (Exception unused) {
            }
            this.io = null;
            this.socket = null;
            this.seqi = 0;
            this.seqo = 0;
            this.initialKex = true;
            this.doStrictKex = false;
            this.doExtInfo = false;
            this.serverSigAlgs = null;
            this.jsch.removeSession(this);
        }
    }

    public void encode(Packet packet) {
        MAC mac;
        Buffer buffer;
        int blockSize;
        MAC mac2;
        Compression compression = this.deflater;
        if (compression != null) {
            int[] iArr = this.compress_len;
            Buffer buffer2 = packet.buffer;
            iArr[0] = buffer2.index;
            buffer2.buffer = compression.compress(buffer2.buffer, 5, iArr);
            packet.buffer.index = this.compress_len[0];
        }
        Cipher cipher = this.c2scipher;
        int i = cipher != null ? this.c2scipher_size : 8;
        boolean z = cipher != null && cipher.isChaCha20();
        Cipher cipher2 = this.c2scipher;
        boolean z2 = cipher2 != null && cipher2.isAEAD();
        boolean z3 = (z || z2 || this.c2scipher == null || (mac2 = this.c2smac) == null || !mac2.isEtM()) ? false : true;
        packet.padding(i, (z || z2 || z3) ? false : true);
        Buffer buffer3 = packet.buffer;
        byte[] bArr = buffer3.buffer;
        if (!z) {
            if (z2) {
                this.c2scipher.updateAAD(bArr, 0, 4);
                this.c2scipher.doFinal(bArr, 4, packet.buffer.index - 4, bArr, 4);
            } else {
                if (z3) {
                    this.c2scipher.update(bArr, 4, buffer3.index - 4, bArr, 4);
                    this.c2smac.update(this.seqo);
                    MAC mac3 = this.c2smac;
                    Buffer buffer4 = packet.buffer;
                    mac3.update(buffer4.buffer, 0, buffer4.index);
                    MAC mac4 = this.c2smac;
                    Buffer buffer5 = packet.buffer;
                    mac4.doFinal(buffer5.buffer, buffer5.index);
                    buffer = packet.buffer;
                    mac = this.c2smac;
                } else {
                    MAC mac5 = this.c2smac;
                    if (mac5 != null) {
                        mac5.update(this.seqo);
                        MAC mac6 = this.c2smac;
                        Buffer buffer6 = packet.buffer;
                        mac6.update(buffer6.buffer, 0, buffer6.index);
                        MAC mac7 = this.c2smac;
                        Buffer buffer7 = packet.buffer;
                        mac7.doFinal(buffer7.buffer, buffer7.index);
                    }
                    Cipher cipher3 = this.c2scipher;
                    if (cipher3 != null) {
                        cipher3.update(bArr, 0, packet.buffer.index, bArr, 0);
                    }
                    mac = this.c2smac;
                    if (mac == null) {
                        return;
                    } else {
                        buffer = packet.buffer;
                    }
                }
                blockSize = mac.getBlockSize();
            }
            buffer.skip(blockSize);
        }
        this.c2scipher.update(this.seqo);
        this.c2scipher.update(bArr, 0, 4, bArr, 0);
        this.c2scipher.doFinal(bArr, 0, packet.buffer.index, bArr, 0);
        buffer = packet.buffer;
        blockSize = this.c2scipher.getTagSize();
        buffer.skip(blockSize);
    }

    public int getBufferMargin() {
        Cipher cipher = this.c2scipher;
        MAC mac = this.c2smac;
        int blockSize = SSH_MSG_KEXINIT;
        if (cipher == null || !(cipher.isChaCha20() || cipher.isAEAD())) {
            if (mac != null && mac.getBlockSize() > SSH_MSG_KEXINIT) {
                blockSize = mac.getBlockSize();
            }
        } else if (cipher.getTagSize() > SSH_MSG_KEXINIT) {
            blockSize = cipher.getTagSize();
        }
        return 64 + blockSize;
    }

    public String getClientVersion() {
        return Util.byte2str(this.V_C);
    }

    public String getConfig(String str) {
        if (str.equals("PubkeyAcceptedKeyTypes")) {
            str = "PubkeyAcceptedAlgorithms";
        }
        Hashtable<String, String> hashtable = this.config;
        if (hashtable != null) {
            String str2 = hashtable.get(str);
            if (str2 instanceof String) {
                return str2;
            }
        }
        String config = JSch.getConfig(str);
        if (config instanceof String) {
            return config;
        }
        return null;
    }

    public String getHost() {
        return this.host;
    }

    public HostKey getHostKey() {
        return this.hostkey;
    }

    public String getHostKeyAlias() {
        return this.hostKeyAlias;
    }

    public HostKeyRepository getHostKeyRepository() {
        HostKeyRepository hostKeyRepository = this.hostkeyRepository;
        return hostKeyRepository == null ? this.jsch.getHostKeyRepository() : hostKeyRepository;
    }

    public IdentityRepository getIdentityRepository() {
        IdentityRepository identityRepository = this.identityRepository;
        return identityRepository == null ? this.jsch.getIdentityRepository() : identityRepository;
    }

    public Logger getLogger() {
        Logger logger = this.logger;
        return logger != null ? logger : this.jsch.getInstanceLogger();
    }

    public int getPort() {
        return this.port;
    }

    public String[] getPortForwardingL() {
        return PortWatcher.getPortForwarding(this);
    }

    public String[] getPortForwardingR() {
        return ChannelForwardedTCPIP.getPortForwarding(this);
    }

    public int getServerAliveCountMax() {
        return this.serverAliveCountMax;
    }

    public int getServerAliveInterval() {
        return this.serverAliveInterval;
    }

    public String[] getServerSigAlgs() {
        return this.serverSigAlgs;
    }

    public String getServerVersion() {
        return Util.byte2str(this.V_S);
    }

    public byte[] getSessionId() {
        return this.session_id;
    }

    public Channel getStreamForwarder(String str, int i) {
        ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
        channelDirectTCPIP.init();
        addChannel(channelDirectTCPIP);
        channelDirectTCPIP.setHost(str);
        channelDirectTCPIP.setPort(i);
        return channelDirectTCPIP;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public String[] getUnavailableSignatures() {
        return this.not_available_shks;
    }

    public UserInfo getUserInfo() {
        return this.userinfo;
    }

    public String getUserName() {
        return this.username;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void noMoreSessionChannels() {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 80);
        buffer.putString(nomoresessions);
        buffer.putByte((byte) 0);
        write(packet);
    }

    public Channel openChannel(String str) throws JSchException {
        if (!this.isConnected) {
            throw new JSchException("session is down");
        }
        try {
            Channel channel = Channel.getChannel(str, this);
            addChannel(channel);
            channel.init();
            if (channel instanceof ChannelSession) {
                applyConfigChannel((ChannelSession) channel);
            }
            return channel;
        } catch (Exception unused) {
            return null;
        }
    }

    public Forwarding parseForwarding(String str) throws JSchException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length > 1) {
            Vector vector = new Vector();
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].length() != 0) {
                    vector.addElement(strArrSplit[i].trim());
                }
            }
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (i2 < vector.size()) {
                sb.append((String) vector.elementAt(i2));
                i2++;
                if (i2 < vector.size()) {
                    sb.append(":");
                }
            }
            str = sb.toString();
        }
        Forwarding forwarding = new Forwarding();
        try {
            if (str.lastIndexOf(":") == -1) {
                throw new JSchException("parseForwarding: " + str);
            }
            try {
                forwarding.hostport = Integer.parseInt(str.substring(str.lastIndexOf(":") + 1));
                String strSubstring = str.substring(0, str.lastIndexOf(":"));
                try {
                    if (strSubstring.lastIndexOf(":") == -1) {
                        throw new JSchException("parseForwarding: " + str);
                    }
                    forwarding.host = strSubstring.substring(strSubstring.lastIndexOf(":") + 1);
                    String strSubstring2 = strSubstring.substring(0, strSubstring.lastIndexOf(":"));
                    String str2 = "127.0.0.1";
                    if (strSubstring2.lastIndexOf(":") != -1) {
                        forwarding.port = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf(":") + 1));
                        String strSubstring3 = strSubstring2.substring(0, strSubstring2.lastIndexOf(":"));
                        if (strSubstring3.length() == 0 || strSubstring3.equals("*")) {
                            strSubstring3 = "0.0.0.0";
                        }
                        if (!strSubstring3.equals("localhost")) {
                            str2 = strSubstring3;
                        }
                    } else {
                        forwarding.port = Integer.parseInt(strSubstring2);
                    }
                    forwarding.bind_address = str2;
                    return forwarding;
                } catch (NumberFormatException unused) {
                    str = strSubstring;
                    forwarding.socketPath = str.substring(str.lastIndexOf(":") + 1);
                    strSubstring = str;
                }
            } catch (NumberFormatException unused2) {
            }
        } catch (NumberFormatException e) {
            throw new JSchException("parseForwarding: " + e.toString(), e);
        }
    }

    public Buffer read(Buffer buffer) throws IOException, JSchException {
        int i;
        int i2;
        int i3;
        Logger logger;
        String str;
        MAC mac;
        Cipher cipher = this.s2ccipher;
        char c = 1;
        boolean z = cipher != null && cipher.isChaCha20();
        Cipher cipher2 = this.s2ccipher;
        boolean z2 = cipher2 != null && cipher2.isAEAD();
        boolean z3 = (z || z2 || this.s2ccipher == null || (mac = this.s2cmac) == null || !mac.isEtM()) ? false : true;
        while (true) {
            buffer.reset();
            if (z) {
                this.io.getByte(buffer.buffer, buffer.index, 4);
                buffer.index += 4;
                this.s2ccipher.update(this.seqi);
                byte[] bArr = new byte[4];
                this.s2ccipher.update(buffer.buffer, 0, 4, bArr, 0);
                int i4 = ((bArr[0] << 24) & (-16777216)) | (16711680 & (bArr[c] << 16)) | ((bArr[2] << 8) & 65280) | (bArr[3] & 255);
                if (i4 < 5 || i4 > PACKET_MAX_SIZE) {
                    i = 4;
                    start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE);
                } else {
                    i = 4;
                }
                int tagSize = this.s2ccipher.getTagSize() + i4;
                int i5 = buffer.index;
                int i6 = i5 + tagSize;
                byte[] bArr2 = buffer.buffer;
                if (i6 > bArr2.length) {
                    byte[] bArr3 = new byte[i5 + tagSize];
                    System.arraycopy(bArr2, 0, bArr3, 0, i5);
                    buffer.buffer = bArr3;
                }
                if (tagSize % this.s2ccipher_size != 0) {
                    String str2 = "Bad packet length " + tagSize;
                    if (getLogger().isEnabled(i)) {
                        getLogger().log(i, str2);
                    }
                    start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE - this.s2ccipher_size);
                }
                this.io.getByte(buffer.buffer, buffer.index, tagSize);
                int tagSize2 = tagSize - this.s2ccipher.getTagSize();
                buffer.index += tagSize2;
                try {
                    Cipher cipher3 = this.s2ccipher;
                    byte[] bArr4 = buffer.buffer;
                    cipher3.doFinal(bArr4, 0, tagSize2 + 4, bArr4, 0);
                    System.arraycopy(bArr, 0, buffer.buffer, 0, i);
                } catch (AEADBadTagException e) {
                    throw new JSchException("Packet corrupt", e);
                }
            } else {
                i = 4;
                if (z2 || z3) {
                    this.io.getByte(buffer.buffer, buffer.index, 4);
                    buffer.index += 4;
                    byte[] bArr5 = buffer.buffer;
                    int i7 = (16711680 & (bArr5[1] << 16)) | ((-16777216) & (bArr5[0] << 24)) | ((bArr5[2] << 8) & 65280) | (bArr5[3] & 255);
                    if (i7 < 5 || i7 > PACKET_MAX_SIZE) {
                        start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE);
                    }
                    int tagSize3 = z2 ? this.s2ccipher.getTagSize() + i7 : i7;
                    int i8 = buffer.index;
                    int i9 = i8 + tagSize3;
                    byte[] bArr6 = buffer.buffer;
                    if (i9 > bArr6.length) {
                        byte[] bArr7 = new byte[i8 + tagSize3];
                        System.arraycopy(bArr6, 0, bArr7, 0, i8);
                        buffer.buffer = bArr7;
                    }
                    if (tagSize3 % this.s2ccipher_size != 0) {
                        String str3 = "Bad packet length " + tagSize3;
                        if (getLogger().isEnabled(4)) {
                            getLogger().log(4, str3);
                        }
                        start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE - this.s2ccipher_size);
                    }
                    this.io.getByte(buffer.buffer, buffer.index, tagSize3);
                    buffer.index += tagSize3;
                    if (z2) {
                        try {
                            this.s2ccipher.updateAAD(buffer.buffer, 0, 4);
                            Cipher cipher4 = this.s2ccipher;
                            byte[] bArr8 = buffer.buffer;
                            cipher4.doFinal(bArr8, 4, tagSize3, bArr8, 4);
                            buffer.index -= this.s2ccipher.getTagSize();
                        } catch (AEADBadTagException e2) {
                            throw new JSchException("Packet corrupt", e2);
                        }
                    } else {
                        this.s2cmac.update(this.seqi);
                        this.s2cmac.update(buffer.buffer, 0, buffer.index);
                        this.s2cmac.doFinal(this.s2cmac_result1, 0);
                        IO io = this.io;
                        byte[] bArr9 = this.s2cmac_result2;
                        io.getByte(bArr9, 0, bArr9.length);
                        if (!Util.arraysequals(this.s2cmac_result1, this.s2cmac_result2)) {
                            throw new JSchException("Packet corrupt");
                        }
                        Cipher cipher5 = this.s2ccipher;
                        byte[] bArr10 = buffer.buffer;
                        cipher5.update(bArr10, 4, tagSize3, bArr10, 4);
                    }
                } else {
                    this.io.getByte(buffer.buffer, buffer.index, this.s2ccipher_size);
                    int i10 = buffer.index;
                    int i11 = this.s2ccipher_size;
                    buffer.index = i10 + i11;
                    Cipher cipher6 = this.s2ccipher;
                    if (cipher6 != null) {
                        byte[] bArr11 = buffer.buffer;
                        cipher6.update(bArr11, 0, i11, bArr11, 0);
                    }
                    byte[] bArr12 = buffer.buffer;
                    int i12 = (16711680 & (bArr12[1] << 16)) | ((-16777216) & (bArr12[0] << 24)) | ((bArr12[2] << 8) & 65280) | (bArr12[3] & 255);
                    if (i12 < 5 || i12 > PACKET_MAX_SIZE) {
                        start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE);
                    }
                    int i13 = (i12 + 4) - this.s2ccipher_size;
                    int i14 = buffer.index;
                    int i15 = i14 + i13;
                    byte[] bArr13 = buffer.buffer;
                    if (i15 > bArr13.length) {
                        byte[] bArr14 = new byte[i14 + i13];
                        System.arraycopy(bArr13, 0, bArr14, 0, i14);
                        buffer.buffer = bArr14;
                    }
                    if (i13 % this.s2ccipher_size != 0) {
                        String str4 = "Bad packet length " + i13;
                        if (getLogger().isEnabled(4)) {
                            getLogger().log(4, str4);
                        }
                        start_discard(buffer, this.s2ccipher, this.s2cmac, 0, PACKET_MAX_SIZE - this.s2ccipher_size);
                    }
                    if (i13 > 0) {
                        this.io.getByte(buffer.buffer, buffer.index, i13);
                        buffer.index += i13;
                        Cipher cipher7 = this.s2ccipher;
                        if (cipher7 != null) {
                            byte[] bArr15 = buffer.buffer;
                            int i16 = this.s2ccipher_size;
                            cipher7.update(bArr15, i16, i13, bArr15, i16);
                        }
                    }
                    MAC mac2 = this.s2cmac;
                    if (mac2 != null) {
                        mac2.update(this.seqi);
                        this.s2cmac.update(buffer.buffer, 0, buffer.index);
                        this.s2cmac.doFinal(this.s2cmac_result1, 0);
                        IO io2 = this.io;
                        byte[] bArr16 = this.s2cmac_result2;
                        io2.getByte(bArr16, 0, bArr16.length);
                        if (!Util.arraysequals(this.s2cmac_result1, this.s2cmac_result2)) {
                            int i17 = this.s2ccipher_size;
                            if (i13 + i17 > PACKET_MAX_SIZE) {
                                throw new IOException("MAC Error");
                            }
                            start_discard(buffer, this.s2ccipher, this.s2cmac, buffer.index, (PACKET_MAX_SIZE - i13) - i17);
                        }
                    }
                    c = 1;
                }
            }
            int i18 = this.seqi + 1;
            this.seqi = i18;
            if (i18 == 0 && ((this.enable_strict_kex || this.require_strict_kex) && this.initialKex)) {
                throw new JSchStrictKexException("incoming sequence number wrapped during initial KEX");
            }
            Compression compression = this.inflater;
            if (compression != null) {
                byte[] bArr17 = buffer.buffer;
                byte b = bArr17[i];
                int[] iArr = this.uncompress_len;
                iArr[0] = (buffer.index - 5) - b;
                byte[] bArrUncompress = compression.uncompress(bArr17, 5, iArr);
                if (bArrUncompress != null) {
                    buffer.buffer = bArrUncompress;
                    buffer.index = this.uncompress_len[0] + 5;
                } else if (getLogger().isEnabled(3)) {
                    getLogger().log(3, "fail in inflater");
                }
                buffer.rewind();
                return buffer;
            }
            int command = buffer.getCommand() & 255;
            if (command == 1) {
                buffer.rewind();
                buffer.getInt();
                buffer.getShort();
                int i19 = buffer.getInt();
                byte[] string = buffer.getString();
                byte[] string2 = buffer.getString();
                String strByte2str = Util.byte2str(string);
                String strByte2str2 = Util.byte2str(string2);
                throw new JSchSessionDisconnectException("SSH_MSG_DISCONNECT: " + i19 + " " + strByte2str + " " + strByte2str2, i19, strByte2str, strByte2str2);
            }
            if (!this.initialKex || !this.doStrictKex) {
                if (command == 2) {
                    continue;
                } else if (command == 3) {
                    buffer.rewind();
                    buffer.getInt();
                    buffer.getShort();
                    int i20 = buffer.getInt();
                    if (getLogger().isEnabled(1)) {
                        getLogger().log(1, "Received SSH_MSG_UNIMPLEMENTED for " + i20);
                    }
                } else if (command == i) {
                    buffer.rewind();
                    buffer.getInt();
                    buffer.getShort();
                } else if (command == SSH_MSG_CHANNEL_WINDOW_ADJUST) {
                    buffer.rewind();
                    buffer.getInt();
                    buffer.getShort();
                    Channel channel = Channel.getChannel(buffer.getInt(), this);
                    if (channel != null) {
                        channel.addRemoteWindowSize(buffer.getUInt());
                    }
                } else if (command == 7) {
                    buffer.rewind();
                    buffer.getInt();
                    buffer.getShort();
                    if (this.enable_server_sig_algs) {
                        i2 = 1;
                        if (this.isAuthed) {
                            if (getLogger().isEnabled(1)) {
                                logger = getLogger();
                                str = "Ignoring SSH_MSG_EXT_INFO received after SSH_MSG_USERAUTH_SUCCESS";
                                logger.log(i2, str);
                            }
                            i3 = i2;
                        } else if (this.in_kex) {
                            if (getLogger().isEnabled(1)) {
                                logger = getLogger();
                                str = "Ignoring SSH_MSG_EXT_INFO received before SSH_MSG_NEWKEYS";
                                logger.log(i2, str);
                            }
                            i3 = i2;
                        } else {
                            if (getLogger().isEnabled(1)) {
                                getLogger().log(1, "SSH_MSG_EXT_INFO received");
                            }
                            i3 = 0;
                        }
                    } else {
                        i2 = 1;
                        if (getLogger().isEnabled(1)) {
                            logger = getLogger();
                            str = "Ignoring SSH_MSG_EXT_INFO while enable_server_sig_algs != yes";
                            logger.log(i2, str);
                        }
                        i3 = i2;
                    }
                    long uInt = buffer.getUInt();
                    for (long j = 0; j < uInt; j++) {
                        byte[] string3 = buffer.getString();
                        byte[] string4 = buffer.getString();
                        if (i3 == 0 && Util.byte2str(string3).equals("server-sig-algs")) {
                            String strByte2str3 = Util.byte2str(string4);
                            if (getLogger().isEnabled(1)) {
                                getLogger().log(1, "server-sig-algs=<" + strByte2str3 + ">");
                            }
                            if (this.sshBugSigType74) {
                                strByte2str3 = !strByte2str3.isEmpty() ? strByte2str3.concat(",rsa-sha2-256,rsa-sha2-512") : "rsa-sha2-256,rsa-sha2-512";
                                if (getLogger().isEnabled(1)) {
                                    getLogger().log(1, "OpenSSH 7.4 detected: adding rsa-sha2-256 & rsa-sha2-512 to server-sig-algs");
                                }
                            }
                            this.serverSigAlgs = Util.split(strByte2str3, ",");
                        }
                    }
                } else if (command == 52) {
                    this.isAuthed = true;
                    if (this.inflater == null && this.deflater == null) {
                        initDeflater(this.guess[6]);
                        initInflater(this.guess[7]);
                    }
                }
                c = 1;
            }
            buffer.rewind();
            return buffer;
        }
    }

    public void rekey() throws JSchException {
        send_kexinit();
    }

    public void run() {
        Channel channel;
        int i;
        int i2;
        int i3;
        byte b;
        this.thread = new RunnableC0008e(this, 3);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        while (true) {
            KeyExchange keyExchangeReceive_kexinit = null;
            while (true) {
                int i4 = 0;
                while (true) {
                    try {
                        if (this.isConnected && this.thread != null) {
                            try {
                                buffer = read(buffer);
                                int command = buffer.getCommand() & 255;
                                if (keyExchangeReceive_kexinit != null && keyExchangeReceive_kexinit.getState() == command) {
                                    this.kex_start_time = System.currentTimeMillis();
                                    boolean next = keyExchangeReceive_kexinit.next(buffer);
                                    if (!next) {
                                        throw new JSchException("verify: " + next);
                                    }
                                } else if (command == SSH_MSG_KEXINIT) {
                                    keyExchangeReceive_kexinit = receive_kexinit(buffer);
                                } else if (command != SSH_MSG_NEWKEYS) {
                                    switch (command) {
                                        case SSH_MSG_GLOBAL_REQUEST /* 80 */:
                                            buffer.getInt();
                                            buffer.getShort();
                                            buffer.getString();
                                            if (buffer.getByte() != 0) {
                                                packet.reset();
                                                buffer.putByte((byte) 82);
                                                write(packet);
                                            }
                                            break;
                                        case SSH_MSG_REQUEST_SUCCESS /* 81 */:
                                        case SSH_MSG_REQUEST_FAILURE /* 82 */:
                                            Thread thread = this.grr.getThread();
                                            if (thread != null) {
                                                this.grr.setReply(command == SSH_MSG_REQUEST_SUCCESS ? 1 : 0);
                                                if (command == SSH_MSG_REQUEST_SUCCESS && this.grr.getPort() == 0) {
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    this.grr.setPort(buffer.getInt());
                                                }
                                                thread.interrupt();
                                            }
                                            break;
                                        default:
                                            switch (command) {
                                                case SSH_MSG_CHANNEL_OPEN /* 90 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    String strByte2str = Util.byte2str(buffer.getString());
                                                    if ("forwarded-tcpip".equals(strByte2str) || (("x11".equals(strByte2str) && this.x11_forwarding) || ("auth-agent@openssh.com".equals(strByte2str) && this.agent_forwarding))) {
                                                        Channel channel2 = Channel.getChannel(strByte2str, this);
                                                        addChannel(channel2);
                                                        channel2.getData(buffer);
                                                        channel2.init();
                                                        Thread thread2 = new Thread(new RunnableC0008e(channel2, 4));
                                                        thread2.setName("Channel " + strByte2str + " " + this.host);
                                                        boolean z = this.daemon_thread;
                                                        if (z) {
                                                            thread2.setDaemon(z);
                                                        }
                                                        thread2.start();
                                                    } else {
                                                        packet.reset();
                                                        buffer.putByte((byte) 92);
                                                        buffer.putInt(buffer.getInt());
                                                        buffer.putInt(1);
                                                        byte[] bArr = Util.empty;
                                                        buffer.putString(bArr);
                                                        buffer.putString(bArr);
                                                        write(packet);
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_OPEN_CONFIRMATION /* 91 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel3 = Channel.getChannel(buffer.getInt(), this);
                                                    int i5 = buffer.getInt();
                                                    long uInt = buffer.getUInt();
                                                    int i6 = buffer.getInt();
                                                    if (channel3 != null) {
                                                        channel3.setRemoteWindowSize(uInt);
                                                        channel3.setRemotePacketSize(i6);
                                                        channel3.open_confirmation = true;
                                                        channel3.setRecipient(i5);
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_OPEN_FAILURE /* 92 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel4 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel4 != null) {
                                                        channel4.setExitStatus(buffer.getInt());
                                                        channel4.close = true;
                                                        channel4.eof_remote = true;
                                                        channel4.setRecipient(0);
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_WINDOW_ADJUST /* 93 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel5 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel5 != null) {
                                                        channel5.addRemoteWindowSize(buffer.getUInt());
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_DATA /* 94 */:
                                                    buffer.getInt();
                                                    buffer.getByte();
                                                    buffer.getByte();
                                                    channel = Channel.getChannel(buffer.getInt(), this);
                                                    byte[] string = buffer.getString(iArr, iArr2);
                                                    if (channel != null && (i = iArr2[0]) != 0) {
                                                        try {
                                                            channel.write(string, iArr[0], i);
                                                            channel.setLocalWindowSize(channel.lwsize - iArr2[0]);
                                                            if (channel.lwsize >= channel.lwsize_max / 2) {
                                                                continue;
                                                            } else {
                                                                packet.reset();
                                                                buffer.putByte((byte) 93);
                                                                buffer.putInt(channel.getRecipient());
                                                                buffer.putInt(channel.lwsize_max - channel.lwsize);
                                                                synchronized (channel) {
                                                                    try {
                                                                        if (!channel.close) {
                                                                            write(packet);
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        throw th;
                                                                    }
                                                                }
                                                                i2 = channel.lwsize_max;
                                                                channel.setLocalWindowSize(i2);
                                                            }
                                                        } catch (Exception unused) {
                                                            try {
                                                                channel.disconnect();
                                                            } catch (Exception unused2) {
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_EXTENDED_DATA /* 95 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    channel = Channel.getChannel(buffer.getInt(), this);
                                                    buffer.getInt();
                                                    byte[] string2 = buffer.getString(iArr, iArr2);
                                                    if (channel != null && (i3 = iArr2[0]) != 0) {
                                                        channel.write_ext(string2, iArr[0], i3);
                                                        channel.setLocalWindowSize(channel.lwsize - iArr2[0]);
                                                        if (channel.lwsize >= channel.lwsize_max / 2) {
                                                            continue;
                                                        } else {
                                                            packet.reset();
                                                            buffer.putByte((byte) 93);
                                                            buffer.putInt(channel.getRecipient());
                                                            buffer.putInt(channel.lwsize_max - channel.lwsize);
                                                            synchronized (channel) {
                                                                try {
                                                                    if (!channel.close) {
                                                                        write(packet);
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    throw th2;
                                                                }
                                                            }
                                                            i2 = channel.lwsize_max;
                                                            channel.setLocalWindowSize(i2);
                                                        }
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_EOF /* 96 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel6 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel6 != null) {
                                                        channel6.eof_remote();
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_CLOSE /* 97 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel7 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel7 != null) {
                                                        channel7.disconnect();
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_REQUEST /* 98 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    int i7 = buffer.getInt();
                                                    byte[] string3 = buffer.getString();
                                                    boolean z2 = buffer.getByte() != 0;
                                                    Channel channel8 = Channel.getChannel(i7, this);
                                                    if (channel8 != null) {
                                                        if (Util.byte2str(string3).equals("exit-status")) {
                                                            channel8.setExitStatus(buffer.getInt());
                                                            b = 99;
                                                        } else {
                                                            b = 100;
                                                        }
                                                        if (z2) {
                                                            packet.reset();
                                                            buffer.putByte(b);
                                                            buffer.putInt(channel8.getRecipient());
                                                            write(packet);
                                                        }
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_SUCCESS /* 99 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel9 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel9 != null) {
                                                        channel9.reply = 1;
                                                    }
                                                    break;
                                                case SSH_MSG_CHANNEL_FAILURE /* 100 */:
                                                    buffer.getInt();
                                                    buffer.getShort();
                                                    Channel channel10 = Channel.getChannel(buffer.getInt(), this);
                                                    if (channel10 != null) {
                                                        channel10.reply = 0;
                                                    }
                                                    break;
                                                default:
                                                    throw new IOException("Unknown SSH message type " + command);
                                            }
                                            break;
                                    }
                                } else {
                                    send_newkeys();
                                    receive_newkeys(buffer, keyExchangeReceive_kexinit);
                                }
                            } catch (InterruptedIOException e) {
                                if (!this.in_kex && i4 < this.serverAliveCountMax) {
                                    sendKeepAliveMsg();
                                } else if (!this.in_kex || i4 >= this.serverAliveCountMax) {
                                    throw e;
                                }
                                i4++;
                            }
                        }
                    } catch (Exception e2) {
                        this.in_kex = false;
                        if (getLogger().isEnabled(1)) {
                            getLogger().log(1, "Caught an exception, leaving main loop due to " + e2.getMessage());
                        }
                    }
                }
            }
        }
        try {
            disconnect();
        } catch (NullPointerException | Exception unused3) {
        }
        this.isConnected = false;
    }

    public void sendIgnore() {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 2);
        write(packet);
    }

    public void sendKeepAliveMsg() {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 80);
        buffer.putString(keepalivemsg);
        buffer.putByte((byte) 1);
        write(packet);
    }

    public void setClientVersion(String str) {
        this.V_C = Util.str2byte(str);
    }

    public void setConfig(String str, String str2) {
        synchronized (this.lock) {
            try {
                if (this.config == null) {
                    this.config = new Hashtable<>();
                }
                if (str.equals("PubkeyAcceptedKeyTypes")) {
                    this.config.put("PubkeyAcceptedAlgorithms", str2);
                } else {
                    this.config.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setDaemonThread(boolean z) {
        this.daemon_thread = z;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setHostKeyAlias(String str) {
        this.hostKeyAlias = str;
    }

    public void setHostKeyRepository(HostKeyRepository hostKeyRepository) {
        this.hostkeyRepository = hostKeyRepository;
    }

    public void setIdentityRepository(IdentityRepository identityRepository) {
        this.identityRepository = identityRepository;
    }

    public void setInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    public void setLogger(Logger logger) {
        this.logger = logger;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    public void setPassword(String str) {
        if (str != null) {
            this.password = Util.str2byte(str);
        }
    }

    public void setPort(int i) {
        this.port = i;
    }

    public int setPortForwardingL(int i, String str, int i2) {
        return setPortForwardingL("127.0.0.1", i, str, i2);
    }

    public int setPortForwardingR(String str) throws JSchException {
        Forwarding forwarding = parseForwarding(str);
        int i_setPortForwardingR = _setPortForwardingR(forwarding.bind_address, forwarding.port);
        ChannelForwardedTCPIP.addPort(this, forwarding.bind_address, forwarding.port, i_setPortForwardingR, forwarding.host, forwarding.hostport, null);
        return i_setPortForwardingR;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public void setServerAliveCountMax(int i) {
        this.serverAliveCountMax = i;
    }

    public void setServerAliveInterval(int i) throws JSchException {
        setTimeout(i);
        this.serverAliveInterval = i;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socket_factory = socketFactory;
    }

    public int setSocketForwardingL(String str, int i, String str2, ServerSocketFactory serverSocketFactory, int i2) {
        PortWatcher portWatcherAddSocket = PortWatcher.addSocket(this, str, i, str2, serverSocketFactory);
        portWatcherAddSocket.setConnectTimeout(i2);
        Thread thread = new Thread(new a(portWatcherAddSocket, 3));
        thread.setName("PortWatcher Thread for " + this.host);
        boolean z = this.daemon_thread;
        if (z) {
            thread.setDaemon(z);
        }
        thread.start();
        return portWatcherAddSocket.lport;
    }

    public void setTimeout(int i) throws JSchException {
        Socket socket = this.socket;
        if (socket == null) {
            if (i < 0) {
                throw new JSchException("invalid timeout value");
            }
            this.timeout = i;
        } else {
            try {
                socket.setSoTimeout(i);
                this.timeout = i;
            } catch (Exception e) {
                throw new JSchException(e.toString(), e);
            }
        }
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userinfo = userInfo;
    }

    public void setUserName(String str) {
        this.username = str;
    }

    public void setX11Cookie(String str) {
        ChannelX11.setCookie(str);
    }

    public void setX11Host(String str) {
        ChannelX11.setHost(str);
    }

    public void setX11Port(int i) {
        ChannelX11.setPort(i);
    }

    public void write(Packet packet) {
        long timeout = getTimeout();
        while (this.in_kex) {
            if (timeout > 0 && System.currentTimeMillis() - this.kex_start_time > timeout && !this.in_prompt) {
                throw new JSchException("timeout in waiting for rekeying process.");
            }
            byte command = packet.buffer.getCommand();
            if (command == SSH_MSG_KEXINIT || command == SSH_MSG_NEWKEYS || command == SSH_MSG_KEXDH_INIT || command == 31 || command == 31 || command == SSH_MSG_KEX_DH_GEX_INIT || command == SSH_MSG_KEX_DH_GEX_REPLY || command == SSH_MSG_KEX_DH_GEX_REQUEST || command == 1) {
                break;
            } else {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                }
            }
        }
        _write(packet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x057b, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x057c, code lost:

        r16.in_kex = false;
        r16.in_prompt = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0582, code lost:

        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void connect(int r17) throws com.jcraft.jsch.JSchException {
        /*
            Method dump skipped, instruction units count: 1647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.connect(int):void");
    }

    public void delPortForwardingL(String str, int i) {
        PortWatcher.delPort(this, str, i);
    }

    public void delPortForwardingR(String str, int i) {
        ChannelForwardedTCPIP.delPort(this, str, i);
    }

    public void setConfig(Hashtable<String, String> hashtable) {
        synchronized (this.lock) {
            try {
                if (this.config == null) {
                    this.config = new Hashtable<>();
                }
                Enumeration<String> enumerationKeys = hashtable.keys();
                while (enumerationKeys.hasMoreElements()) {
                    String strNextElement = enumerationKeys.nextElement();
                    this.config.put(strNextElement.equals("PubkeyAcceptedKeyTypes") ? "PubkeyAcceptedAlgorithms" : strNextElement, hashtable.get(strNextElement));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setPassword(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.password = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public int setPortForwardingL(String str) throws JSchException {
        Forwarding forwarding = parseForwarding(str);
        return setPortForwardingL(forwarding.bind_address, forwarding.port, forwarding.host, forwarding.hostport);
    }

    public void setPortForwardingR(int i, String str) {
        setPortForwardingR((String) null, i, str, (Object[]) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0066, code lost:

        if (r14.close != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:

        if (r14.isConnected() == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:

        monitor-enter(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006f, code lost:

        r3 = 0;
        r3 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0074, code lost:

        if (r14.rwsize <= 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0076, code lost:

        r9 = r14.rwsize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007a, code lost:

        if (r9 <= r7) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x007c, code lost:

        r9 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007f, code lost:

        if (r9 == r7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0081, code lost:

        r2 = (int) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0084, code lost:

        if (r12.c2scipher == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0086, code lost:

        r4 = r12.c2scipher_size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:

        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008b, code lost:

        r4 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008d, code lost:

        r6 = r12.c2smac;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008f, code lost:

        if (r6 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0091, code lost:

        r3 = r6.getBlockSize();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0095, code lost:

        r3 = r13.shift(r2, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0099, code lost:

        r2 = r13.buffer.getCommand();
        r4 = r14.getRecipient();
        r15 = r15 - ((int) r9);
        r14.rwsize -= r9;
        r11 = r3;
        r3 = r2;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:

        r4 = -1;
        r2 = 0;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b1, code lost:

        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b2, code lost:

        if (r5 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b4, code lost:

        _write(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b7, code lost:

        if (r15 != 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b9, code lost:

        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ba, code lost:

        r13.unshift(r3, r4, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00bd, code lost:

        monitor-enter(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c0, code lost:

        if (r12.in_kex == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c2, code lost:

        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c5, code lost:

        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c7, code lost:

        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00cc, code lost:

        if (r14.rwsize < r4) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ce, code lost:

        r14.rwsize -= r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d3, code lost:

        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00d9, code lost:

        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00db, code lost:

        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e3, code lost:

        throw new java.io.IOException("channel is broken");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(com.jcraft.jsch.Packet r13, com.jcraft.jsch.Channel r14, int r15) throws java.io.IOException, com.jcraft.jsch.JSchException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.write(com.jcraft.jsch.Packet, com.jcraft.jsch.Channel, int):void");
    }

    public void setConfig(Properties properties) {
        Hashtable<String, String> hashtable = new Hashtable<>();
        for (String str : properties.stringPropertyNames()) {
            hashtable.put(str, properties.getProperty(str));
        }
        setConfig(hashtable);
    }

    public int setPortForwardingL(String str, int i, String str2, int i2) {
        return setPortForwardingL(str, i, str2, i2, null);
    }

    public void setPortForwardingR(int i, String str, int i2) {
        setPortForwardingR(null, i, str, i2, null);
    }

    public int setPortForwardingL(String str, int i, String str2, int i2, ServerSocketFactory serverSocketFactory) {
        return setPortForwardingL(str, i, str2, i2, serverSocketFactory, 0);
    }

    public void setPortForwardingR(int i, String str, int i2, SocketFactory socketFactory) {
        setPortForwardingR(null, i, str, i2, socketFactory);
    }

    public int setPortForwardingL(String str, int i, String str2, int i2, ServerSocketFactory serverSocketFactory, int i3) {
        PortWatcher portWatcherAddPort = PortWatcher.addPort(this, str, i, str2, i2, serverSocketFactory);
        portWatcherAddPort.setConnectTimeout(i3);
        Thread thread = new Thread(new a(portWatcherAddPort, 3));
        thread.setName("PortWatcher Thread for " + str2);
        boolean z = this.daemon_thread;
        if (z) {
            thread.setDaemon(z);
        }
        thread.start();
        return portWatcherAddPort.lport;
    }

    public void setPortForwardingR(int i, String str, Object[] objArr) {
        setPortForwardingR((String) null, i, str, objArr);
    }

    public void setPortForwardingR(String str, int i, String str2, int i2) {
        setPortForwardingR(str, i, str2, i2, null);
    }

    public void setPortForwardingR(String str, int i, String str2, int i2, SocketFactory socketFactory) {
        ChannelForwardedTCPIP.addPort(this, str, i, _setPortForwardingR(str, i), str2, i2, socketFactory);
    }

    public void setPortForwardingR(String str, int i, String str2, Object[] objArr) {
        ChannelForwardedTCPIP.addPort(this, str, i, _setPortForwardingR(str, i), str2, objArr);
    }
}
