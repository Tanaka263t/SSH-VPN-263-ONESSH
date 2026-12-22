package com.jcraft.jsch;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Vector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import o.L0;

/* JADX INFO: loaded from: classes.dex */
public class OpenSSHConfig implements ConfigRepository {
    private static final Hashtable<String, String> keymap;
    private static final Set<String> keysWithListAdoption = (Set) Stream.of((Object[]) new String[]{"KexAlgorithms", "Ciphers", "HostKeyAlgorithms", "MACs", "PubkeyAcceptedAlgorithms", "PubkeyAcceptedKeyTypes"}).map(new L0()).collect(Collectors.toSet());
    private final Hashtable<String, Vector<String[]>> config = new Hashtable<>();
    private final Vector<String> hosts = new Vector<>();

    public class MyConfig implements ConfigRepository.Config {
        private Vector<Vector<String[]>> _configs;
        private String host;

        public MyConfig(String str) {
            boolean z;
            Vector<Vector<String[]>> vector = new Vector<>();
            this._configs = vector;
            this.host = str;
            vector.addElement((Vector) OpenSSHConfig.this.config.get(""));
            byte[] bArrStr2byte = Util.str2byte(str);
            if (OpenSSHConfig.this.hosts.size() > 1) {
                for (int i = 1; i < OpenSSHConfig.this.hosts.size(); i++) {
                    boolean z2 = false;
                    boolean z3 = false;
                    for (String str2 : ((String) OpenSSHConfig.this.hosts.elementAt(i)).split("[ \t]")) {
                        String strTrim = str2.trim();
                        if (strTrim.startsWith("!")) {
                            strTrim = strTrim.substring(1).trim();
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Util.glob(Util.str2byte(strTrim), bArrStr2byte)) {
                            if (z) {
                                z3 = true;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    if (z2 && !z3) {
                        this._configs.addElement((Vector) OpenSSHConfig.this.config.get(OpenSSHConfig.this.hosts.elementAt(i)));
                    }
                }
            }
        }

        private String find(String str) {
            String upperCase = (OpenSSHConfig.keymap.get(str) != null ? (String) OpenSSHConfig.keymap.get(str) : str).toUpperCase(Locale.ROOT);
            String str2 = null;
            for (int i = 0; i < this._configs.size(); i++) {
                Vector<String[]> vectorElementAt = this._configs.elementAt(i);
                for (int i2 = 0; i2 < vectorElementAt.size(); i2++) {
                    String[] strArrElementAt = vectorElementAt.elementAt(i2);
                    if (strArrElementAt[0].toUpperCase(Locale.ROOT).equals(upperCase)) {
                        str2 = strArrElementAt[1];
                        break;
                    }
                }
                if (str2 != null) {
                    break;
                }
            }
            if (!OpenSSHConfig.keysWithListAdoption.contains(upperCase) || str2 == null) {
                return str2;
            }
            if (!str2.startsWith("+") && !str2.startsWith("-") && !str2.startsWith("^")) {
                return str2;
            }
            String strTrim = JSch.getConfig(str).trim();
            if (str2.startsWith("+")) {
                return strTrim + "," + str2.substring(1).trim();
            }
            if (!str2.startsWith("-")) {
                if (!str2.startsWith("^")) {
                    return str2;
                }
                return str2.substring(1).trim() + "," + strTrim;
            }
            List list = (List) Arrays.stream(Util.split(strTrim, ",")).collect(Collectors.toList());
            for (String str3 : Util.split(str2.substring(1).trim(), ",")) {
                list.remove(str3.trim());
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) ",");
                }
            }
            return sb.toString();
        }

        private String[] multiFind(String str) {
            String str2;
            String upperCase = str.toUpperCase(Locale.ROOT);
            Vector vector = new Vector();
            for (int i = 0; i < this._configs.size(); i++) {
                Vector<String[]> vectorElementAt = this._configs.elementAt(i);
                for (int i2 = 0; i2 < vectorElementAt.size(); i2++) {
                    String[] strArrElementAt = vectorElementAt.elementAt(i2);
                    if (strArrElementAt[0].toUpperCase(Locale.ROOT).equals(upperCase) && (str2 = strArrElementAt[1]) != null) {
                        vector.remove(str2);
                        vector.addElement(str2);
                    }
                }
            }
            String[] strArr = new String[vector.size()];
            vector.toArray(strArr);
            return strArr;
        }

        @Override // com.jcraft.jsch.ConfigRepository.Config
        public String getHostname() {
            return find("Hostname");
        }

        @Override // com.jcraft.jsch.ConfigRepository.Config
        public int getPort() {
            try {
                return Integer.parseInt(find("Port"));
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        @Override // com.jcraft.jsch.ConfigRepository.Config
        public String getUser() {
            return find("User");
        }

        @Override // com.jcraft.jsch.ConfigRepository.Config
        public String getValue(String str) {
            if (!str.equals("compression.s2c") && !str.equals("compression.c2s")) {
                return find(str);
            }
            String strFind = find(str);
            return (strFind == null || strFind.equals("no")) ? "none,zlib@openssh.com,zlib" : "zlib@openssh.com,zlib,none";
        }

        @Override // com.jcraft.jsch.ConfigRepository.Config
        public String[] getValues(String str) {
            return multiFind(str);
        }
    }

    static {
        Hashtable<String, String> hashtable = new Hashtable<>();
        keymap = hashtable;
        hashtable.put("kex", "KexAlgorithms");
        hashtable.put("server_host_key", "HostKeyAlgorithms");
        hashtable.put("cipher.c2s", "Ciphers");
        hashtable.put("cipher.s2c", "Ciphers");
        hashtable.put("mac.c2s", "Macs");
        hashtable.put("mac.s2c", "Macs");
        hashtable.put("compression.s2c", "Compression");
        hashtable.put("compression.c2s", "Compression");
        hashtable.put("compression_level", "CompressionLevel");
        hashtable.put("MaxAuthTries", "NumberOfPasswordPrompts");
    }

    public OpenSSHConfig(BufferedReader bufferedReader) throws IOException {
        _parse(bufferedReader);
    }

    private void _parse(BufferedReader bufferedReader) throws IOException {
        Vector<String[]> vector = new Vector<>();
        String str = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                this.config.put(str, vector);
                this.hosts.addElement(str);
                return;
            }
            String strTrim = line.trim();
            if (strTrim.length() != 0 && !strTrim.startsWith("#")) {
                String[] strArrSplit = strTrim.split("[= \t]", 2);
                for (int i = 0; i < strArrSplit.length; i++) {
                    strArrSplit[i] = strArrSplit[i].trim();
                }
                if (strArrSplit.length > 1) {
                    if (strArrSplit[0].equalsIgnoreCase("Host")) {
                        this.config.put(str, vector);
                        this.hosts.addElement(str);
                        str = strArrSplit[1];
                        vector = new Vector<>();
                    } else {
                        vector.addElement(strArrSplit);
                    }
                }
            }
        }
    }

    public static Hashtable<String, String> getKeymap() {
        return keymap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$0(String str) {
        return str.toUpperCase(Locale.ROOT);
    }

    public static OpenSSHConfig parse(String str) throws IOException {
        StringReader stringReader = new StringReader(str);
        try {
            BufferedReader bufferedReader = new BufferedReader(stringReader);
            try {
                OpenSSHConfig openSSHConfig = new OpenSSHConfig(bufferedReader);
                bufferedReader.close();
                stringReader.close();
                return openSSHConfig;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                stringReader.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static OpenSSHConfig parseFile(String str) throws IOException {
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(Paths.get(Util.checkTilde(str), new String[0]), StandardCharsets.UTF_8);
        try {
            OpenSSHConfig openSSHConfig = new OpenSSHConfig(bufferedReaderNewBufferedReader);
            if (bufferedReaderNewBufferedReader != null) {
                bufferedReaderNewBufferedReader.close();
            }
            return openSSHConfig;
        } catch (Throwable th) {
            if (bufferedReaderNewBufferedReader != null) {
                try {
                    bufferedReaderNewBufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.jcraft.jsch.ConfigRepository
    public ConfigRepository.Config getConfig(String str) {
        return new MyConfig(str);
    }
}
