package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Debug;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {
    public static long a = -1;
    public static long b = -1;
    public static long c;
    public static long d;
    public static long e = -1L;

    public static String a(Context context) {
        boolean z;
        String str;
        boolean z2;
        if (!AbstractC0045x.a(context)) {
            return "modified app";
        }
        String str2 = "debugger";
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            boolean z3 = false;
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/status"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            z = false;
                            break;
                        }
                        if (line.startsWith("TracerPid:")) {
                            z = !"0".equals(line.substring(10).trim());
                            bufferedReader.close();
                            break;
                        }
                        z = false;
                        break;
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
            if (z) {
                return "debugger";
            }
            str2 = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/self/maps"));
                while (true) {
                    try {
                        String line2 = bufferedReader2.readLine();
                        if (line2 != null) {
                            String lowerCase = line2.toLowerCase(Locale.ROOT);
                            if (lowerCase.contains("frida") || lowerCase.contains("gum-js") || lowerCase.contains("gadget") || lowerCase.contains("linjector")) {
                                bufferedReader2.close();
                                str = "frida";
                            } else if (lowerCase.contains("xposed") || lowerCase.contains("lspd") || lowerCase.contains("lsposed") || lowerCase.contains("edxp") || lowerCase.contains("substrate") || lowerCase.contains("riru")) {
                                bufferedReader2.close();
                                str = "xposed";
                            }
                        } else {
                            bufferedReader2.close();
                            str = null;
                        }
                        if (str != null) {
                            return str;
                        }
                        int[] iArr = {27042, 27043};
                        int i = 0;
                        while (true) {
                            if (i >= 2) {
                                z2 = false;
                                break;
                            }
                            int i2 = iArr[i];
                            try {
                                Socket socket = new Socket();
                                try {
                                    continue;
                                    socket.connect(new InetSocketAddress("127.0.0.1", i2), 80);
                                    socket.close();
                                    z2 = true;
                                    break;
                                } catch (Throwable th3) {
                                    try {
                                        continue;
                                        socket.close();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                    throw th3;
                                }
                            } catch (Exception unused2) {
                                i++;
                            }
                        }
                        if (z2) {
                            return "frida";
                        }
                        try {
                            ClassLoader.getSystemClassLoader().loadClass("de.robv.android.xposed.XposedBridge");
                            z3 = true;
                        } catch (Throwable unused3) {
                        }
                        if (z3) {
                            return "xposed";
                        }
                    } catch (Throwable th5) {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
            } catch (Exception unused4) {
            }
        }
        return str2;
    }

    public static String b(String str) {
        if (str == null || !str.startsWith("ks1:")) {
            return str;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(4), 2);
            byte b2 = bArrDecode[0];
            int i = b2 + 1;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 1, i);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, c(), new GCMParameterSpec(128, bArrCopyOfRange));
            return new String(cipher.doFinal(bArrDecode, i, (bArrDecode.length - 1) - b2), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return null;
        }
    }

    public static SecretKey c() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("onessh_profile_v1")) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry("onessh_profile_v1", null)).getSecretKey();
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("onessh_profile_v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        return keyGenerator.generateKey();
    }

    public static synchronized void d() {
        a = -1L;
        b = -1L;
        c = 0L;
        d = 0L;
        e = -1L;
    }

    public static synchronized void e(Context context) {
        context.getSharedPreferences("onessh_usage", 0).edit()
                .putLong("rx", 0L).putLong("tx", 0L)
                .putLong("peak_rx_bps", 0L).putLong("peak_tx_bps", 0L)
                .putString("rx_history", "").putString("tx_history", "").apply();
        c = 0L;
        d = 0L;
        e = -1L;
    }

    public static synchronized void f(Context context, boolean z) {
        long j;
        long j2;
        try {
            long[] jArrB = z ? D.b() : null;
            if (jArrB != null) {
                j2 = jArrB[0];
                j = jArrB[1];
            } else {
                j = K0.G.get();
                j2 = K0.H.get();
            }
            long now = SystemClock.elapsedRealtime();
            long previousRx = a;
            long previousTx = b;
            if (previousRx < 0 || previousTx < 0 || j < previousRx || j2 < previousTx || e < 0) {
                a = j;
                b = j2;
                e = now;
                return;
            }

            long rxDelta = j - previousRx;
            long txDelta = j2 - previousTx;
            long elapsed = Math.max(1L, now - e);
            a = j;
            b = j2;
            e = now;

            long rxRate = Math.round((rxDelta * 1000.0d) / elapsed);
            long txRate = Math.round((txDelta * 1000.0d) / elapsed);
            c += rxDelta;
            d += txDelta;

            SharedPreferences sharedPreferences = context.getSharedPreferences("onessh_usage", 0);
            SharedPreferences.Editor editor = sharedPreferences.edit()
                    .putLong("rx", sharedPreferences.getLong("rx", 0L) + rxDelta)
                    .putLong("tx", sharedPreferences.getLong("tx", 0L) + txDelta)
                    .putLong("peak_rx_bps", Math.max(sharedPreferences.getLong("peak_rx_bps", 0L), Math.round(rxRate * 8.0d)))
                    .putLong("peak_tx_bps", Math.max(sharedPreferences.getLong("peak_tx_bps", 0L), Math.round(txRate * 8.0d)))
                    .putString("rx_history", appendHistory(sharedPreferences.getString("rx_history", ""), rxRate))
                    .putString("tx_history", appendHistory(sharedPreferences.getString("tx_history", ""), txRate));
            editor.apply();
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String appendHistory(String history, long sample) {
        StringBuilder result = new StringBuilder();
        if (history != null && !history.isEmpty()) {
            String[] samples = history.split(",");
            int first = Math.max(0, samples.length - 89);
            for (int i = first; i < samples.length; i++) {
                if (result.length() > 0) {
                    result.append(',');
                }
                result.append(samples[i]);
            }
        }
        if (result.length() > 0) {
            result.append(',');
        }
        return result.append(sample).toString();
    }
}
