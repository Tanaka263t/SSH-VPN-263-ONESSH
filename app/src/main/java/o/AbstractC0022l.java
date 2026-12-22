package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: o.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0022l {
    public static final byte[] a = {31, 73, 88, -64, 61, 51, -60, 125, -65, 91, 34, -98, -26, 16, -30, 56, 45, -32, 32, -66, 53, -26, -62, 80, -10, 35, 88, 85, 87, -54, -96, 106};

    public static void A(Context context, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("onex", 0).edit();
        String string = jSONObject.toString();
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, i1.c());
            byte[] iv = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(string.getBytes(StandardCharsets.UTF_8));
            byte[] bArr = new byte[iv.length + 1 + bArrDoFinal.length];
            bArr[0] = (byte) iv.length;
            System.arraycopy(iv, 0, bArr, 1, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv.length + 1, bArrDoFinal.length);
            string = "ks1:" + Base64.encodeToString(bArr, 2);
        } catch (Exception unused) {
        }
        editorEdit.putString("profiles", string).remove("config").apply();
    }

    public static synchronized String a(Context context) {
        return f(context).optString("active", "");
    }

    public static synchronized void b(Context context, A0 a0) {
        try {
            JSONObject jSONObjectF = f(context);
            JSONObject jSONObject = new JSONObject();
            String strR = r();
            jSONObject.put("id", strR);
            jSONObject.put("cfg", y(a0));
            jSONObjectF.getJSONArray("list").put(jSONObject);
            jSONObjectF.put("active", strR);
            A(context, jSONObjectF);
        } catch (Exception unused) {
        }
    }

    public static void c(StringBuilder sb, String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        if (sb.length() > 0) {
            sb.append('&');
        }
        sb.append(str);
        sb.append('=');
        sb.append(i(str2));
    }

    public static void d(Context context, A0 a0) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("onessh_settings", 0);
        if (!sharedPreferences.contains("vpn")) {
            w(context, a0);
            return;
        }
        a0.I = sharedPreferences.getBoolean("vpn", true);
        a0.J = sharedPreferences.getString("bypass", "");
        a0.K = sharedPreferences.getInt("socks", 1080);
        a0.O = sharedPreferences.getInt("http", 8080);
        a0.L = sharedPreferences.getBoolean("share", false);
        a0.M = sharedPreferences.getBoolean("udp", true) ? sharedPreferences.getInt("udpgw", 7300) : 0;
        a0.N = sharedPreferences.getBoolean("ping", false) ? sharedPreferences.getInt("pingsec", 10) : 0;
    }

    public static LinkedHashMap e(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("proto", str);
        linkedHashMap.put("port", "443");
        String str2 = "none";
        linkedHashMap.put("enc", "none");
        linkedHashMap.put("scy", "auto");
        linkedHashMap.put("aid", "0");
        linkedHashMap.put("net", "tcp");
        linkedHashMap.put("header", "none");
        if (!"vless".equals(str) && !"vmess".equals(str)) {
            str2 = "tls";
        }
        linkedHashMap.put("security", str2);
        linkedHashMap.put("method", "aes-128-gcm");
        linkedHashMap.put("fp", "chrome");
        return linkedHashMap;
    }

    public static JSONObject f(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("onex", 0);
        String strB = i1.b(sharedPreferences.getString("profiles", null));
        if (strB != null) {
            try {
                return new JSONObject(strB);
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("active", "");
            jSONObject.put("list", new JSONArray());
            String strB2 = i1.b(sharedPreferences.getString("config", null));
            if (strB2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", r());
                jSONObject2.put("cfg", new JSONObject(strB2));
                jSONObject.getJSONArray("list").put(jSONObject2);
                jSONObject.put("active", jSONObject2.getString("id"));
                A(context, jSONObject);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public static String g(String str) {
        try {
            return URLDecoder.decode(str.replace("+", "%2B"), "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    public static synchronized void h(Context context, String str) {
        try {
            JSONObject jSONObjectF = f(context);
            JSONArray jSONArray = jSONObjectF.getJSONArray("list");
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                if (!str.equals(jSONArray.getJSONObject(i).getString("id"))) {
                    jSONArray2.put(jSONArray.get(i));
                }
            }
            jSONObjectF.put("list", jSONArray2);
            if (str.equals(jSONObjectF.optString("active"))) {
                jSONObjectF.put("active", jSONArray2.length() > 0 ? jSONArray2.getJSONObject(0).getString("id") : "");
            }
            A(context, jSONObjectF);
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String i(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20");
        } catch (Exception unused) {
            return str;
        }
    }

    public static A0 j(JSONObject jSONObject) {
        A0 a0 = new A0();
        a0.a = jSONObject.optString("protocol", "edge");
        a0.b = jSONObject.optString("name", a0.b);
        a0.s = jSONObject.optString("server", a0.s);
        a0.t = jSONObject.optInt("port", a0.t);
        a0.u = jSONObject.optBoolean("tls", a0.u);
        a0.v = jSONObject.optString("sni", a0.v);
        a0.w = jSONObject.optString("host", a0.w);
        a0.y = jSONObject.optString("path", a0.y);
        a0.z = jSONObject.optString("key", a0.z);
        a0.C = jSONObject.optBoolean("h3", a0.C);
        a0.A = jSONObject.optString("fakesni", a0.A);
        a0.B = jSONObject.optInt("fakettl", a0.B);
        a0.c = jSONObject.optString("sshhost", a0.c);
        a0.d = jSONObject.optInt("sshport", a0.d);
        a0.e = jSONObject.optString("proxyhost", a0.e);
        a0.f = jSONObject.optInt("proxyport", a0.f);
        a0.g = jSONObject.optString("payload", a0.g);
        a0.h = jSONObject.optBoolean("sshtls", a0.h);
        a0.i = jSONObject.optString("sshsni", a0.i);
        a0.r = jSONObject.optString("v2ray", a0.r);
        a0.G = jSONObject.optString("user", a0.G);
        a0.H = jSONObject.optString("pass", a0.H);
        a0.K = jSONObject.optInt("socks", a0.K);
        a0.O = jSONObject.optInt("http", a0.O);
        a0.I = jSONObject.optBoolean("vpn", a0.I);
        a0.J = jSONObject.optString("bypass", a0.J);
        a0.j = jSONObject.optBoolean("locked", false);
        a0.k = jSONObject.optBoolean("lockhide", false);
        a0.l = jSONObject.optLong("lockexp", 0L);
        a0.m = jSONObject.optBoolean("lockhidelogin", a0.k);
        a0.n = jSONObject.optBoolean("lockmobile", false);
        a0.f1o = jSONObject.optBoolean("locknoroot", false);
        a0.p = jSONObject.optString("locknote", "");
        a0.q = jSONObject.optString("cloudurl", "");
        a0.x = true;
        return a0;
    }

    public static A0 k(JSONObject jSONObject, A0 a0) throws JSONException {
        if (!jSONObject.has("user") || jSONObject.optString("user").isEmpty()) {
            jSONObject.put("user", a0.G);
        }
        if (!jSONObject.has("pass") || jSONObject.optString("pass").isEmpty()) {
            jSONObject.put("pass", a0.H);
        }
        JSONObject jSONObjectY = y(a0);
        String[] strArr = {"vpn", "bypass", "socks", "http"};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            jSONObject.put(str, jSONObjectY.get(str));
        }
        return j(jSONObject);
    }

    public static A0 l(String str, A0 a0) {
        String strTrim = str.trim();
        String lowerCase = strTrim.toLowerCase();
        if (lowerCase.startsWith("vless://") || lowerCase.startsWith("vmess://") || lowerCase.startsWith("trojan://") || lowerCase.startsWith("ss://")) {
            j1.g(strTrim);
            A0 a0J = j(y(a0));
            a0J.a = "v2ray";
            a0J.r = strTrim;
            return a0J;
        }
        int iIndexOf = strTrim.indexOf("://");
        String strSubstring = iIndexOf > 0 ? lowerCase.substring(0, iIndexOf) : "";
        if (!strSubstring.equals("onessh") && !strSubstring.equals("onex")) {
            throw new IllegalArgumentException("unknown link");
        }
        String strSubstring2 = strTrim.substring(iIndexOf + 3);
        while (strSubstring2.endsWith("/")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        JSONObject jSONObject = new JSONObject(new String(Base64.decode(strSubstring2, 8), StandardCharsets.UTF_8));
        if (!jSONObject.has("user")) {
            jSONObject.put("user", a0.G);
        }
        if (!jSONObject.has("pass")) {
            jSONObject.put("pass", a0.H);
        }
        if (!jSONObject.has("protocol")) {
            jSONObject.put("protocol", "edge");
        }
        return j(jSONObject);
    }

    public static String m(LinkedHashMap linkedHashMap, String str) {
        String str2 = (String) linkedHashMap.get(str);
        return str2 == null ? "" : str2.trim();
    }

    public static void n(LinkedHashMap linkedHashMap, String str) {
        if (!str.startsWith("[")) {
            int iLastIndexOf = str.lastIndexOf(58);
            linkedHashMap.put("address", iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf) : str);
            if (iLastIndexOf >= 0) {
                linkedHashMap.put("port", str.substring(iLastIndexOf + 1));
                return;
            }
            return;
        }
        int iIndexOf = str.indexOf(93);
        linkedHashMap.put("address", str.substring(1, iIndexOf));
        int i = iIndexOf + 2;
        if (str.length() > i) {
            linkedHashMap.put("port", str.substring(i));
        }
    }

    public static ArrayList o() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                String lowerCase = networkInterface.getName().toLowerCase(Locale.ROOT);
                if (networkInterface.isUp() && !networkInterface.isLoopback() && !lowerCase.startsWith("tun") && !lowerCase.startsWith("rmnet") && !lowerCase.startsWith("ccmni") && !lowerCase.startsWith("dummy") && !lowerCase.startsWith("v4-")) {
                    for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                        if ((inetAddress instanceof Inet4Address) && !inetAddress.isLoopbackAddress()) {
                            ((lowerCase.startsWith("ap") || lowerCase.startsWith("swlan") || lowerCase.startsWith("softap") || lowerCase.startsWith("rndis") || lowerCase.startsWith("wlan1") || lowerCase.contains("ap")) ? arrayList : arrayList2).add(inetAddress.getHostAddress());
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static synchronized A0 p(Context context) {
        A0 a0;
        a0 = new A0();
        try {
            JSONObject jSONObjectF = f(context);
            String strOptString = jSONObjectF.optString("active");
            JSONArray jSONArray = jSONObjectF.getJSONArray("list");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.getString("id").equals(strOptString)) {
                    a0 = j(jSONObject.getJSONObject("cfg"));
                }
            }
        } catch (Exception unused) {
        }
        d(context, a0);
        return a0;
    }

    public static String q(LinkedHashMap linkedHashMap, String str) {
        int iIndexOf = str.indexOf(35);
        if (iIndexOf < 0) {
            return str;
        }
        linkedHashMap.put("name", g(str.substring(iIndexOf + 1)));
        return str.substring(0, iIndexOf);
    }

    public static String r() {
        byte[] bArr = new byte[6];
        new SecureRandom().nextBytes(bArr);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(String.format("%02x", Integer.valueOf(bArr[i] & 255)));
        }
        return sb.toString();
    }

    public static String s(String str, String str2) {
        return (str == null || str.isEmpty()) ? str2 : str;
    }

    public static void t(LinkedHashMap linkedHashMap, String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, str2);
    }

    public static String u(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.doubleValue() == Math.floor(d.doubleValue())) {
                return String.valueOf(d.longValue());
            }
        }
        return String.valueOf(obj);
    }

    public static synchronized void v(Context context, A0 a0) {
        try {
            JSONObject jSONObjectF = f(context);
            String strOptString = jSONObjectF.optString("active");
            JSONArray jSONArray = jSONObjectF.getJSONArray("list");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.getString("id").equals(strOptString)) {
                    jSONObject.put("cfg", y(a0));
                    A(context, jSONObjectF);
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void w(Context context, A0 a0) {
        SharedPreferences.Editor editorPutBoolean = context.getSharedPreferences("onessh_settings", 0).edit().putBoolean("vpn", a0.I);
        String str = a0.J;
        if (str == null) {
            str = "";
        }
        SharedPreferences.Editor editorPutBoolean2 = editorPutBoolean.putString("bypass", str).putInt("socks", a0.K).putInt("http", a0.O).putBoolean("share", a0.L).putBoolean("udp", a0.M > 0);
        int i = a0.M;
        if (i > 0) {
            editorPutBoolean2.putInt("udpgw", i);
        }
        editorPutBoolean2.putBoolean("ping", a0.N > 0);
        int i2 = a0.N;
        if (i2 > 0) {
            editorPutBoolean2.putInt("pingsec", i2);
        }
        editorPutBoolean2.apply();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0083 */
    public static LinkedHashMap x(String str) {
        String str2;
        String strSubstring;
        String strG;
        String strTrim = str == null ? "" : str.trim();
        if (strTrim.startsWith("{")) {
            LinkedHashMap linkedHashMapE = e("json");
            linkedHashMapE.put("json", strTrim);
            return linkedHashMapE;
        }
        String lowerCase = strTrim.contains("://") ? strTrim.substring(0, strTrim.indexOf("://")).toLowerCase() : "";
        lowerCase.getClass();
        String str3 = "host";
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -897048346:
                str2 = "http";
                if (lowerCase.equals("socks5")) {
                    b = 0;
                }
                break;
            case -865292602:
                if (!lowerCase.equals("trojan")) {
                    str2 = "http";
                } else {
                    str2 = "http";
                    b = 1;
                }
                break;
            case 3680:
                if (lowerCase.equals("ss")) {
                    b = 2;
                }
                str2 = "http";
                break;
            case 3213448:
                if (!lowerCase.equals("http")) {
                    str2 = "http";
                } else {
                    str2 = "http";
                    b = 3;
                }
                break;
            case 109610287:
                if (lowerCase.equals("socks")) {
                    b = 4;
                }
                str2 = "http";
                break;
            case 112293647:
                if (lowerCase.equals("vless")) {
                    b = 5;
                }
                str2 = "http";
                break;
            case 112323438:
                if (lowerCase.equals("vmess")) {
                    b = 6;
                }
                str2 = "http";
                break;
            default:
                str2 = "http";
                break;
        }
        switch (b) {
            case 0:
            case 3:
            case 4:
                String str4 = lowerCase.startsWith("socks") ? "socks" : str2;
                LinkedHashMap linkedHashMapE2 = e(str4);
                linkedHashMapE2.put("port", "socks".equals(str4) ? "1080" : "8080");
                String strQ = q(linkedHashMapE2, strTrim.substring(strTrim.indexOf("://") + 3));
                while (strQ.endsWith("/")) {
                    strQ = strQ.substring(0, strQ.length() - 1);
                }
                int iLastIndexOf = strQ.lastIndexOf(64);
                if (iLastIndexOf >= 0) {
                    String strSubstring2 = strQ.substring(0, iLastIndexOf);
                    if (!strSubstring2.contains(":")) {
                        try {
                            strSubstring2 = new String(j1.a(strSubstring2), StandardCharsets.UTF_8);
                        } catch (Exception unused) {
                        }
                    }
                    int iIndexOf = strSubstring2.indexOf(58);
                    linkedHashMapE2.put("user", g(iIndexOf >= 0 ? strSubstring2.substring(0, iIndexOf) : strSubstring2));
                    linkedHashMapE2.put("pass", iIndexOf >= 0 ? g(strSubstring2.substring(iIndexOf + 1)) : "");
                    strQ = strQ.substring(iLastIndexOf + 1);
                }
                n(linkedHashMapE2, strQ);
                return linkedHashMapE2;
            case 1:
            case 5:
                LinkedHashMap linkedHashMapE3 = e(lowerCase);
                String strQ2 = q(linkedHashMapE3, strTrim.substring(strTrim.indexOf("://") + 3));
                int iIndexOf2 = strQ2.indexOf(63);
                String strSubstring3 = iIndexOf2 >= 0 ? strQ2.substring(iIndexOf2 + 1) : "";
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String[] strArrSplit = strSubstring3.split("&");
                int length = strArrSplit.length;
                int i = 0;
                while (i < length) {
                    int i2 = length;
                    String str5 = strArrSplit[i];
                    String[] strArr = strArrSplit;
                    if (!str5.isEmpty()) {
                        int iIndexOf3 = str5.indexOf(61);
                        linkedHashMap.put(iIndexOf3 < 0 ? str5 : str5.substring(0, iIndexOf3), iIndexOf3 < 0 ? "" : g(str5.substring(iIndexOf3 + 1)));
                    }
                    i++;
                    strArrSplit = strArr;
                    length = i2;
                    str3 = str3;
                }
                String str6 = str3;
                if (iIndexOf2 >= 0) {
                    strQ2 = strQ2.substring(0, iIndexOf2);
                }
                while (strQ2.endsWith("/")) {
                    strQ2 = strQ2.substring(0, strQ2.length() - 1);
                }
                int iLastIndexOf2 = strQ2.lastIndexOf(64);
                linkedHashMapE3.put("id", iLastIndexOf2 >= 0 ? g(strQ2.substring(0, iLastIndexOf2)) : "");
                if (iLastIndexOf2 >= 0) {
                    strQ2 = strQ2.substring(iLastIndexOf2 + 1);
                }
                n(linkedHashMapE3, strQ2);
                linkedHashMapE3.put("net", s((String) linkedHashMap.get("type"), "tcp"));
                linkedHashMapE3.put("security", s((String) linkedHashMap.get("security"), "trojan".equals(lowerCase) ? "tls" : "none"));
                linkedHashMapE3.put("enc", s((String) linkedHashMap.get("encryption"), "none"));
                t(linkedHashMapE3, "flow", (String) linkedHashMap.get("flow"));
                linkedHashMapE3.put("header", s((String) linkedHashMap.get("headerType"), "none"));
                t(linkedHashMapE3, str6, (String) linkedHashMap.get(str6));
                t(linkedHashMapE3, "path", (String) linkedHashMap.get("path"));
                t(linkedHashMapE3, "service", (String) linkedHashMap.get("serviceName"));
                t(linkedHashMapE3, "mode", (String) linkedHashMap.get("mode"));
                t(linkedHashMapE3, "sni", (String) linkedHashMap.get("sni"));
                t(linkedHashMapE3, "fp", (String) linkedHashMap.get("fp"));
                t(linkedHashMapE3, "alpn", (String) linkedHashMap.get("alpn"));
                t(linkedHashMapE3, "pbk", (String) linkedHashMap.get("pbk"));
                t(linkedHashMapE3, "sid", (String) linkedHashMap.get("sid"));
                t(linkedHashMapE3, "spx", (String) linkedHashMap.get("spx"));
                if ("1".equals(linkedHashMap.get("allowInsecure")) || "true".equals(linkedHashMap.get("allowInsecure"))) {
                    linkedHashMapE3.put("insecure", "1");
                }
                return linkedHashMapE3;
            case 2:
                LinkedHashMap linkedHashMapE4 = e("ss");
                String strQ3 = q(linkedHashMapE4, strTrim.substring(strTrim.indexOf("://") + 3));
                int iIndexOf4 = strQ3.indexOf(63);
                if (iIndexOf4 >= 0) {
                    strQ3 = strQ3.substring(0, iIndexOf4);
                }
                while (strQ3.endsWith("/")) {
                    strQ3 = strQ3.substring(0, strQ3.length() - 1);
                }
                int iLastIndexOf3 = strQ3.lastIndexOf(64);
                try {
                    if (iLastIndexOf3 >= 0) {
                        String strSubstring4 = strQ3.substring(0, iLastIndexOf3);
                        strSubstring = strQ3.substring(iLastIndexOf3 + 1);
                        strG = strSubstring4.contains(":") ? g(strSubstring4) : new String(j1.a(strSubstring4), StandardCharsets.UTF_8);
                    } else {
                        String str7 = new String(j1.a(strQ3), StandardCharsets.UTF_8);
                        int iLastIndexOf4 = str7.lastIndexOf(64);
                        String strSubstring5 = str7.substring(0, iLastIndexOf4);
                        strSubstring = str7.substring(iLastIndexOf4 + 1);
                        strG = strSubstring5;
                    }
                    n(linkedHashMapE4, strSubstring);
                    int iIndexOf5 = strG.indexOf(58);
                    linkedHashMapE4.put("method", strG.substring(0, iIndexOf5));
                    linkedHashMapE4.put("pass", strG.substring(iIndexOf5 + 1));
                    break;
                } catch (Exception unused2) {
                }
                return linkedHashMapE4;
            case 6:
                LinkedHashMap linkedHashMapE5 = e("vmess");
                try {
                    Map map = (Map) C0047y.c(new String(j1.a(strTrim.substring(strTrim.indexOf("://") + 3).trim()), StandardCharsets.UTF_8));
                    t(linkedHashMapE5, "name", u(map.get("ps")));
                    t(linkedHashMapE5, "address", u(map.get("add")));
                    String strU = u(map.get("port"));
                    try {
                        strU = String.valueOf((long) Double.parseDouble(strU));
                        break;
                    } catch (Exception unused3) {
                    }
                    t(linkedHashMapE5, "port", strU);
                    t(linkedHashMapE5, "id", u(map.get("id")));
                    String strU2 = u(map.get("aid"));
                    try {
                        strU2 = String.valueOf((long) Double.parseDouble(strU2));
                        break;
                    } catch (Exception unused4) {
                    }
                    t(linkedHashMapE5, "aid", strU2);
                    t(linkedHashMapE5, "scy", u(map.get("scy")));
                    t(linkedHashMapE5, "net", u(map.get("net")));
                    t(linkedHashMapE5, "header", u(map.get("type")));
                    t(linkedHashMapE5, "host", u(map.get("host")));
                    String strU3 = u(map.get("path"));
                    if ("grpc".equals(linkedHashMapE5.get("net"))) {
                        t(linkedHashMapE5, "service", strU3);
                    } else {
                        t(linkedHashMapE5, "path", strU3);
                    }
                    String strU4 = u(map.get("tls"));
                    linkedHashMapE5.put("security", strU4.isEmpty() ? "none" : strU4);
                    t(linkedHashMapE5, "sni", u(map.get("sni")));
                    t(linkedHashMapE5, "alpn", u(map.get("alpn")));
                    t(linkedHashMapE5, "fp", u(map.get("fp")));
                    break;
                } catch (Exception unused5) {
                }
                return linkedHashMapE5;
            default:
                return e("vless");
        }
    }

    public static JSONObject y(A0 a0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol", a0.a);
        jSONObject.put("name", a0.b);
        jSONObject.put("server", a0.s);
        jSONObject.put("port", a0.t);
        jSONObject.put("tls", a0.u);
        jSONObject.put("sni", a0.v);
        jSONObject.put("host", a0.w);
        jSONObject.put("path", a0.y);
        jSONObject.put("key", a0.z);
        jSONObject.put("h3", a0.C);
        jSONObject.put("fakesni", a0.A);
        jSONObject.put("fakettl", a0.B);
        jSONObject.put("sshhost", a0.c);
        jSONObject.put("sshport", a0.d);
        jSONObject.put("proxyhost", a0.e);
        jSONObject.put("proxyport", a0.f);
        jSONObject.put("payload", a0.g);
        jSONObject.put("sshtls", a0.h);
        jSONObject.put("sshsni", a0.i);
        jSONObject.put("v2ray", a0.r);
        jSONObject.put("user", a0.G);
        jSONObject.put("pass", a0.H);
        jSONObject.put("socks", a0.K);
        jSONObject.put("http", a0.O);
        jSONObject.put("vpn", a0.I);
        jSONObject.put("bypass", a0.J);
        jSONObject.put("locked", a0.j);
        jSONObject.put("lockhide", a0.k);
        jSONObject.put("lockexp", a0.l);
        jSONObject.put("lockhidelogin", a0.m);
        jSONObject.put("lockmobile", a0.n);
        jSONObject.put("locknoroot", a0.f1o);
        jSONObject.put("locknote", a0.p);
        jSONObject.put("cloudurl", a0.q);
        return jSONObject;
    }

    public static String z(A0 a0, boolean z) {
        if (a0.j) {
            throw new SecurityException("locked profiles can't be shared");
        }
        if ("v2ray".equals(a0.a) && !a0.r.trim().isEmpty()) {
            return a0.r.trim();
        }
        JSONObject jSONObjectY = y(a0);
        if (!z) {
            jSONObjectY.remove("user");
            jSONObjectY.remove("pass");
        }
        return "onessh://" + Base64.encodeToString(jSONObjectY.toString().getBytes(StandardCharsets.UTF_8), 11);
    }
}
