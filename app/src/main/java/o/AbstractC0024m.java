package o;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.spec.MGF1ParameterSpec;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: o.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0024m {
    public static final byte[] a = {20, 50, -76, 30, 99, 127, -7, 117, -25, -26, -96, -41, 97, 21, -43, 29, -99, -98, -120, 108, -126, -121, -62, -53, 20, -119, -97, 102, 92, -65, 7, -80};

    public static synchronized void a(Context context) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("onessh_device_v2")) {
            return;
        }
        String strB = L.b(context);
        try {
            b(strB, true);
        } catch (Exception unused) {
            b(strB, false);
        }
        context.getSharedPreferences("onessh_devkey", 0).edit().remove("registered").apply();
    }

    public static void b(String str, boolean z) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder("onessh_device_v2", 2).setKeySize(2048).setDigests("SHA-256", "SHA-1").setEncryptionPaddings("OAEPPadding");
        if (z && Build.VERSION.SDK_INT >= 24) {
            encryptionPaddings.setAttestationChallenge(MessageDigest.getInstance("SHA-256").digest(("onessh-reg-v1:" + str).getBytes(StandardCharsets.US_ASCII)));
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(encryptionPaddings.build());
        keyPairGenerator.generateKeyPair();
    }

    public static String c(String str) {
        if ("ssh".equals(str)) {
            return "SSH";
        }
        return "v2ray".equals(str) ? "V2Ray" : "Edge SSH";
    }

    public static synchronized String d(Context context) {
        try {
            try {
                a(context);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                Certificate[] certificateChain = keyStore.getCertificateChain("onessh_device_v2");
                String strEncodeToString = Base64.encodeToString(certificateChain[0].getPublicKey().getEncoded(), 2);
                JSONArray jSONArray = new JSONArray();
                if (Build.VERSION.SDK_INT >= 24 && certificateChain.length > 1) {
                    for (Certificate certificate : certificateChain) {
                        jSONArray.put(Base64.encodeToString(certificate.getEncoded(), 2));
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hwid", L.b(context));
                jSONObject.put("pub", strEncodeToString);
                jSONObject.put("chain", jSONArray);
                jSONObject.put("sdk", Build.VERSION.SDK_INT);
                JSONObject jSONObjectF = f(context, "https://cloud.onessh.net/api/device", jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                if (jSONObjectF.optBoolean("ok")) {
                    context.getSharedPreferences("onessh_devkey", 0).edit().putBoolean("registered", true).putBoolean("attested", jSONObjectF.optBoolean("attested")).apply();
                    return null;
                }
                return jSONObjectF.optString("msg", "Registration refused");
            } catch (Exception e) {
                return "Can't reach the server: " + e.getMessage();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void e(Context context) {
        if (context.getSharedPreferences("onessh_devkey", 0).getBoolean("registered", false)) {
            return;
        }
        new Thread(new RunnableC0008e(context.getApplicationContext(), 1), "onessh-register").start();
    }

    public static JSONObject f(Context context, String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        Iterator it = h1.k(context).iterator();
        Exception e = null;
        while (true) {
            if (!it.hasNext()) {
                if (e != null) {
                    throw e;
                }
                throw new Exception("no route");
            }
            Proxy proxy = (Proxy) it.next();
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection(proxy);
                httpURLConnection.setConnectTimeout(proxy == Proxy.NO_PROXY ? 8000 : 15000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setRequestProperty("X-OneSSH-Device", L.b(context));
                if (bArr == null) {
                    break;
                }
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    continue;
                    outputStream.write(bArr);
                    outputStream.close();
                    break;
                } catch (Throwable th) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        if (errorStream == null) {
            throw new Exception("HTTP " + responseCode);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[4096];
        while (true) {
            int i = errorStream.read(bArr2);
            if (i <= 0 || byteArrayOutputStream.size() >= 262144) {
                break;
            }
            byteArrayOutputStream.write(bArr2, 0, i);
        }
        errorStream.close();
        return new JSONObject(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8));
    }

    public static byte[] g(Context context, byte[] bArr) {
        a(context);
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        PrivateKey privateKey = (PrivateKey) keyStore.getKey("onessh_device_v2", null);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
        return cipher.doFinal(bArr);
    }
}
