package o;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final char[] a = "0123456789ABCDEFGHJKMNPQRSTVWXYZ".toCharArray();

    public static String a(Context context, A0 a0, int i) {
        JSONObject jSONObjectE;
        String str = a0.q;
        if (str != null && !str.isEmpty()) {
            try {
                URL url = new URL(a0.q + "/c?d=" + URLEncoder.encode(b(context), "UTF-8"));
                Proxy proxy = i > 0 ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", i)) : null;
                try {
                    jSONObjectE = e(url, proxy);
                } catch (IOException unused) {
                    jSONObjectE = e(new URL("http", url.getHost(), url.getFile()), proxy);
                }
                if (!jSONObjectE.optBoolean("ok") && jSONObjectE.optBoolean("kill")) {
                    return jSONObjectE.optString("msg", "Config disabled");
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public static String b(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(("onessh-hwid:" + string + ":" + context.getPackageName()).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            int i = 0;
            long j = 0L;
            int i2 = 0;
            while (sb.length() < 19) {
                if (i < 5) {
                    i += 8;
                    j = (j << 8) | ((long) (bArrDigest[i2] & 255));
                    i2++;
                }
                i -= 5;
                if (sb.length() % 5 == 4) {
                    sb.append('-');
                }
                sb.append(a[(int) ((j >> i) & 31)]);
            }
            return sb.toString();
        } catch (Exception unused) {
            return "0000-0000-0000-0000";
        }
    }

    public static H c(A0 a0, G g, String str) throws Exception {
        JSONObject jSONObjectI;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mode", g.a ? "locked" : "unlocked");
        jSONObject.put("fmt", 2);
        JSONObject jSONObjectY = AbstractC0022l.y(a0);
        String[] strArr = {"locked", "lockhide", "lockexp", "locknote", "cloudurl", "lockhidelogin", "lockmobile", "locknoroot", "vpn", "bypass", "socks", "http"};
        for (int i = 0; i < 12; i++) {
            jSONObjectY.remove(strArr[i]);
        }
        jSONObject.put("cfg", jSONObjectY);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("note", g.j);
        jSONObject2.put("name", g.k);
        if (g.a) {
            jSONObject2.put("hide", g.b);
            jSONObject2.put("hidelogin", g.c);
            jSONObject2.put("mobile", g.e);
            jSONObject2.put("noroot", g.f);
            jSONObject2.put("exp", g.h);
            JSONArray jSONArray = new JSONArray();
            for (String str2 : g.i.split("[,\\s]+")) {
                if (!str2.trim().isEmpty()) {
                    jSONArray.put(str2.trim().toUpperCase());
                }
            }
            jSONObject2.put("hwid", jSONArray);
            String str3 = g.l;
            if (str3 != null && !str3.isEmpty()) {
                jSONObject2.put("password", g.l);
            }
        }
        jSONObject.put("lock", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("enabled", g.m);
        jSONObject4.put("minutes", 0);
        jSONObject4.put("once", g.n);
        jSONObject4.put("until", g.g);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("enabled", false);
        jSONObject5.put("minutes", 0);
        jSONObject5.put("once", false);
        jSONObject3.put("cloud", jSONObject4);
        jSONObject3.put("other", jSONObject5);
        jSONObject.put("links", jSONObject3);
        byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
        try {
            jSONObjectI = i(new URL("https://cloud.onessh.net/api/export"), bytes, str);
        } catch (IOException unused) {
            jSONObjectI = i(new URL("http://cloud.onessh.net/api/export"), bytes, str);
        }
        if (!jSONObjectI.optBoolean("ok")) {
            throw new Exception(jSONObjectI.optString("msg", "Export failed"));
        }
        H h = new H();
        h.b = new ArrayList();
        h.a = jSONObjectI.getString("file");
        JSONArray jSONArrayOptJSONArray = jSONObjectI.optJSONArray("links");
        for (int i2 = 0; jSONArrayOptJSONArray != null && i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i2);
            K k = new K();
            k.a = "";
            jSONObject6.optString("kind");
            k.b = jSONObject6.optString("url");
            k.a = jSONObject6.optString("code", "");
            k.c = jSONObject6.optLong("expires", 0L);
            jSONObject6.optInt("minutes", 0);
            k.d = jSONObject6.optBoolean("once");
            jSONObject6.optString("status", "active");
            h.b.add(k);
        }
        return h;
    }

    public static I d(Context context, String str) throws Exception {
        String[] strArrH = h(str);
        String str2 = "https://" + strArrH[0] + "/cfg/" + strArrH[1] + "?d=" + URLEncoder.encode(b(context), "UTF-8");
        JSONObject jSONObjectF = AbstractC0024m.f(context, str2, null);
        if (!jSONObjectF.optBoolean("ok") && jSONObjectF.optBoolean("register")) {
            String strD = AbstractC0024m.d(context);
            if (strD != null) {
                throw new Exception(strD);
            }
            jSONObjectF = AbstractC0024m.f(context, str2, null);
        }
        if (!jSONObjectF.optBoolean("ok")) {
            throw new Exception(jSONObjectF.optString("msg", "Cloud config not available"));
        }
        I i = new I();
        i.a = jSONObjectF.getString("lock");
        i.b = strArrH[0];
        String strOptString = jSONObjectF.optString("wrap", "");
        if (!strOptString.isEmpty()) {
            i.c = Base64.decode(strOptString, 0);
        }
        return i;
    }

    public static JSONObject e(URL url, Proxy proxy) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        if (errorStream == null) {
            throw new Exception("Server error " + responseCode);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = errorStream.read(bArr);
            if (i <= 0) {
                errorStream.close();
                try {
                    return new JSONObject(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8));
                } catch (Exception unused) {
                    throw new Exception("Cloud server not reachable (HTTP " + responseCode + ")");
                }
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static String f(Context context, A0 a0) {
        String strA;
        if (a0.j && (strA = i1.a(context)) != null) {
            return "Security check failed (" + strA + "): locked profiles can't run here";
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("onessh_guard", 0);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j = sharedPreferences.getLong("seen", 0L);
        if (jCurrentTimeMillis > j) {
            sharedPreferences.edit().putLong("seen", jCurrentTimeMillis).apply();
        }
        if (!a0.j) {
            return null;
        }
        if (j - jCurrentTimeMillis > 21600) {
            return "Your phone's date and time look wrong. Set them to automatic.";
        }
        long j2 = a0.l;
        if (j2 > 0 && jCurrentTimeMillis > j2) {
            return "This config has expired";
        }
        if (a0.f1o) {
            String[] strArr = {"/system/bin/su", "/system/xbin/su", "/sbin/su", "/su/bin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/app/Superuser.apk", "/data/adb/magisk", "/system/bin/.ext/su", "/vendor/bin/su"};
            for (int i = 0; i < 11; i++) {
                if (new File(strArr[i]).exists()) {
                    return "This config can't be used on a rooted phone";
                }
            }
            String str = Build.TAGS;
            if (str != null && str.contains("test-keys")) {
                return "This config can't be used on a rooted phone";
            }
        }
        if (a0.n) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null || !networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1)) {
                    return "This config works on mobile data only. Turn off Wi-Fi.";
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    public static J g(Context context, String str, String str2, A0 a0, byte[] bArr, String str3) throws Exception {
        boolean z;
        String strF;
        ?? url;
        ?? OptString;
        ?? E;
        byte[] bArrG;
        try {
            byte[] bArrA = F.a(str);
            if (bArrA.length <= 4 || !Arrays.equals(Arrays.copyOf(bArrA, 4), F.b)) {
                try {
                    D dE = F.e(str, str2);
                    String str4 = (String) dE.b;
                    z = dE.a;
                    strF = str4;
                } catch (SecurityException e) {
                    throw new Exception(e.getMessage());
                }
            } else {
                String strA = i1.a(context);
                if (strA != null) {
                    throw new Exception("Security check failed (" + strA + "). Locked configs can't be opened here.");
                }
                try {
                    E eG = F.g(str);
                    byte[] bArr2 = bArr != null ? bArr : (byte[]) eG.c.get(b(context));
                    if (bArr2 != null) {
                        try {
                            bArrG = AbstractC0024m.g(context, bArr2);
                        } catch (Exception unused) {
                            bArrG = null;
                        }
                    } else {
                        bArrG = null;
                    }
                    if (bArrG == null) {
                        String str5 = "https://" + str3 + "/api/wrap/" + eG.a + "?d=" + b(context);
                        JSONObject jSONObjectF = AbstractC0024m.f(context, str5, null);
                        if (!jSONObjectF.optBoolean("ok") && jSONObjectF.optBoolean("register")) {
                            String strD = AbstractC0024m.d(context);
                            if (strD != null) {
                                throw new Exception(strD);
                            }
                            jSONObjectF = AbstractC0024m.f(context, str5, null);
                        }
                        if (!jSONObjectF.optBoolean("ok")) {
                            throw new Exception(jSONObjectF.optString("msg", "This config can't be opened on this phone"));
                        }
                        bArrG = AbstractC0024m.g(context, Base64.decode(jSONObjectF.getString("wrap"), 0));
                    }
                    try {
                        strF = F.f(eG, bArrG, str2);
                        Arrays.fill(bArrG, (byte) 0);
                        z = true;
                    } catch (Throwable th) {
                        Arrays.fill(bArrG, (byte) 0);
                        throw th;
                    }
                } catch (SecurityException e2) {
                    throw new Exception("This config was not made by OneSSH's server (" + e2.getMessage() + ")");
                }
            }
        } catch (Exception unused2) {
        }
        JSONObject jSONObject = new JSONObject(strF);
        JSONObject jSONObject2 = jSONObject.getJSONObject("cfg");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("lock");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        boolean zEquals = "unlocked".equals(jSONObject.optString("mode", "locked"));
        J j = new J();
        j.b = "";
        j.b = jSONObjectOptJSONObject.optString("note", "");
        if (zEquals) {
            A0 a0K = AbstractC0022l.k(jSONObject2, a0);
            a0K.j = false;
            a0K.b = jSONObjectOptJSONObject.optString("name", a0K.b);
            j.a = a0K;
            return j;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("hwid");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            String strB = b(context);
            boolean z2 = false;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (strB.equalsIgnoreCase(jSONArrayOptJSONArray.optString(i).trim())) {
                    z2 = true;
                }
            }
            if (!z2) {
                throw new Exception("This config is locked to another device (your HWID: " + strB + ")");
            }
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("exp", 0L);
        if (jOptLong > 0 && System.currentTimeMillis() / 1000 > jOptLong) {
            throw new Exception("This config has expired");
        }
        String strOptString = jSONObjectOptJSONObject.optString("cloud", "");
        if (!strOptString.isEmpty() && !z) {
            throw new Exception("Cloud config is not signed");
        }
        if (!strOptString.isEmpty()) {
            try {
                url = new URL(strOptString + "?d=" + URLEncoder.encode(b(context), "UTF-8"));
                try {
                    try {
                        url = e(url, null);
                        E = url;
                        url = 0;
                    } catch (Exception unused3) {
                    }
                } catch (IOException unused4) {
                    URL url2 = new URL("http", url.getHost(), url.getFile());
                    url = 0;
                    E = e(url2, null);
                } catch (Exception unused5) {
                    url = 0;
                }
                if (E.optBoolean("ok")) {
                    OptString = url;
                } else {
                    OptString = E.optString("msg", "Config not allowed");
                }
            } catch (Exception unused6) {
                url = 0;
            }
            if (OptString != 0) {
                throw new Exception((String) OptString);
            }
        }
        A0 a0K2 = AbstractC0022l.k(jSONObject2, a0);
        a0K2.j = true;
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("hide", true);
        a0K2.k = zOptBoolean;
        a0K2.l = jOptLong;
        a0K2.m = jSONObjectOptJSONObject.optBoolean("hidelogin", zOptBoolean);
        a0K2.n = jSONObjectOptJSONObject.optBoolean("mobile", false);
        a0K2.f1o = jSONObjectOptJSONObject.optBoolean("noroot", false);
        a0K2.p = j.b;
        a0K2.b = jSONObjectOptJSONObject.optString("name", a0K2.b);
        a0K2.q = strOptString;
        j.a = a0K2;
        j.c = true;
        return j;
    }

    public static String[] h(String str) {
        String strReplaceFirst;
        String strTrim = str.trim();
        if (strTrim.matches("[0-9A-Za-z]{6,32}")) {
            return new String[]{"cloud.onessh.net", strTrim};
        }
        if (strTrim.startsWith("onessh-cloud://")) {
            strReplaceFirst = strTrim.substring(15);
        } else {
            if (!strTrim.matches("(?i)^https?://[^/]+/(c|i)/[0-9A-Za-z]{6,32}/?$")) {
                throw new Exception("Not a cloud link");
            }
            strReplaceFirst = strTrim.replaceFirst("(?i)^https?://", "").replaceFirst("/(c|i)/", "/");
        }
        while (strReplaceFirst.endsWith("/")) {
            strReplaceFirst = strReplaceFirst.substring(0, strReplaceFirst.length() - 1);
        }
        int iLastIndexOf = strReplaceFirst.lastIndexOf(47);
        if (iLastIndexOf <= 0) {
            throw new Exception("Invalid cloud link");
        }
        String strSubstring = strReplaceFirst.substring(iLastIndexOf + 1);
        if (strSubstring.matches("[0-9A-Za-z]{6,32}")) {
            return new String[]{strReplaceFirst.substring(0, iLastIndexOf), strSubstring};
        }
        throw new Exception("Invalid cloud link");
    }

    public static JSONObject i(URL url, byte[] bArr, String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("X-OneSSH-Device", str);
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            outputStream.write(bArr);
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            if (errorStream == null) {
                throw new Exception("Server error " + responseCode);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i = errorStream.read(bArr2);
                if (i <= 0) {
                    errorStream.close();
                    try {
                        return new JSONObject(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8));
                    } catch (Exception unused) {
                        throw new Exception("Cloud server not reachable (HTTP " + responseCode + ")");
                    }
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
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
    }

    public static String j(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpenInputStream.read(bArr);
                if (i <= 0 || byteArrayOutputStream.size() >= 1000000) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            String strTrim = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8).trim();
            inputStreamOpenInputStream.close();
            return strTrim;
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void k(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                throw new Exception("Allow storage access, then tap Save again");
            }
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "OneSSH");
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new Exception("Could not create Download/OneSSH");
            }
            File file2 = new File(file, str.replaceAll("[^A-Za-z0-9 ._-]", "_") + ".onessh");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
                Uri.fromFile(file2);
                return;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str.replaceAll("[^A-Za-z0-9 ._-]", "_") + ".onessh");
        contentValues.put("mime_type", "application/octet-stream");
        contentValues.put("relative_path", "Download/OneSSH");
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            throw new Exception("Could not create file");
        }
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
        try {
            outputStreamOpenOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
            outputStreamOpenOutputStream.close();
        } catch (Throwable th3) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }
}
