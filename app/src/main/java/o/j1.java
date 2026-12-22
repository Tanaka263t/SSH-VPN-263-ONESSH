package o;

import java.io.ByteArrayOutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public String a;
    public String b;
    public String c = "";
    public int d;
    public Map e;

    public static byte[] a(String str) {
        char cCharAt;
        String strReplaceAll = str.trim().replace('-', '+').replace('_', '/').replaceAll("\\s", "");
        while (strReplaceAll.length() % 4 != 0) {
            strReplaceAll = strReplaceAll.concat("=");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < strReplaceAll.length() && (cCharAt = strReplaceAll.charAt(i3)) != '='; i3++) {
            int iIndexOf = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".indexOf(cCharAt);
            if (iIndexOf < 0) {
                throw new IllegalArgumentException("bad base64");
            }
            i = (i << 6) | iIndexOf;
            int i4 = i2 + 6;
            if (i4 >= 8) {
                i2 -= 2;
                byteArrayOutputStream.write((i >> i2) & 255);
            } else {
                i2 = i4;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 3) {
            int i2 = i + 1;
            int i3 = i + 2;
            int i4 = ((bArr[i] & 255) << 16) | (i2 < bArr.length ? (bArr[i2] & 255) << 8 : 0) | (i3 < bArr.length ? bArr[i3] & 255 : 0);
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i4 >> 18) & 63));
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i4 >> 12) & 63));
            char cCharAt = '=';
            sb.append(i2 < bArr.length ? "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i4 >> 6) & 63) : '=');
            if (i3 < bArr.length) {
                cCharAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i4 & 63);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        try {
            return URLDecoder.decode(str.replace("+", "%2B"), "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    public static String d(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static void e(j1 j1Var, String str) {
        int i;
        if (str.startsWith("[")) {
            int iIndexOf = str.indexOf(93);
            j1Var.b = str.substring(1, iIndexOf);
            i = iIndexOf + 2;
        } else {
            int iLastIndexOf = str.lastIndexOf(58);
            if (iLastIndexOf < 0) {
                throw new IllegalArgumentException("link has no port");
            }
            j1Var.b = str.substring(0, iLastIndexOf);
            i = iLastIndexOf + 1;
        }
        j1Var.d = Integer.parseInt(str.substring(i));
    }

    public static String f(String str, String str2) {
        return (str == null || str.isEmpty()) ? str2 : str;
    }

    public static j1 g(String str) {
        int i;
        int i2;
        int i3;
        String strSubstring;
        String str2;
        String strTrim = str.trim();
        if (strTrim.startsWith("{")) {
            Map map = (Map) C0047y.c(strTrim);
            Object obj = map.get("outbounds");
            if (obj instanceof List) {
                List list = (List) obj;
                if (!list.isEmpty()) {
                    map = (Map) list.get(0);
                }
            }
            if (!map.containsKey("protocol")) {
                throw new IllegalArgumentException("JSON needs an outbound with \"protocol\"");
            }
            map.put("tag", "proxy");
            j1 j1Var = new j1();
            j1Var.a = String.valueOf(map.get("protocol"));
            j1Var.c = "custom";
            j1Var.b = "";
            j1Var.e = map;
            return j1Var;
        }
        String lowerCase = strTrim.contains("://") ? strTrim.substring(0, strTrim.indexOf("://")).toLowerCase() : "";
        lowerCase.getClass();
        switch (lowerCase) {
            case "socks5":
            case "socks":
                return h(strTrim, "socks");
            case "trojan":
                return k(strTrim, "trojan");
            case "ss":
                String strSubstring2 = strTrim.substring(strTrim.indexOf("://") + 3);
                j1 j1Var2 = new j1();
                j1Var2.a = "shadowsocks";
                int iIndexOf = strSubstring2.indexOf(35);
                if (iIndexOf >= 0) {
                    j1Var2.c = c(strSubstring2.substring(iIndexOf + 1));
                    i = 0;
                    strSubstring2 = strSubstring2.substring(0, iIndexOf);
                } else {
                    i = 0;
                }
                int iIndexOf2 = strSubstring2.indexOf(63);
                if (iIndexOf2 >= 0) {
                    strSubstring2 = strSubstring2.substring(i, iIndexOf2);
                }
                while (strSubstring2.endsWith("/")) {
                    strSubstring2 = strSubstring2.substring(i, strSubstring2.length() - 1);
                }
                int iLastIndexOf = strSubstring2.lastIndexOf(64);
                if (iLastIndexOf >= 0) {
                    String strSubstring3 = strSubstring2.substring(i, iLastIndexOf);
                    strSubstring = strSubstring2.substring(iLastIndexOf + 1);
                    str2 = !strSubstring3.contains(":") ? new String(a(strSubstring3), StandardCharsets.UTF_8) : c(strSubstring3);
                    i2 = 0;
                    i3 = 1;
                } else {
                    String str3 = new String(a(strSubstring2), StandardCharsets.UTF_8);
                    int iLastIndexOf2 = str3.lastIndexOf(64);
                    i2 = 0;
                    String strSubstring4 = str3.substring(0, iLastIndexOf2);
                    i3 = 1;
                    strSubstring = str3.substring(iLastIndexOf2 + 1);
                    str2 = strSubstring4;
                }
                e(j1Var2, strSubstring);
                int iIndexOf3 = str2.indexOf(58);
                String str4 = j1Var2.b;
                Integer numValueOf = Integer.valueOf(j1Var2.d);
                String strSubstring5 = str2.substring(i2, iIndexOf3);
                String strSubstring6 = str2.substring(iIndexOf3 + i3);
                Object[] objArr = new Object[8];
                objArr[i2] = "address";
                objArr[i3] = str4;
                objArr[2] = "port";
                objArr[3] = numValueOf;
                objArr[4] = "method";
                objArr[5] = strSubstring5;
                objArr[6] = "password";
                objArr[7] = strSubstring6;
                Object[] objArr2 = new Object[i3];
                objArr2[0] = C0047y.b(objArr);
                ArrayList arrayListA = C0047y.a(objArr2);
                Object[] objArr3 = new Object[2];
                objArr3[0] = "servers";
                objArr3[i3] = arrayListA;
                LinkedHashMap linkedHashMapB = C0047y.b(objArr3);
                Object[] objArr4 = new Object[6];
                objArr4[0] = "tag";
                objArr4[i3] = "proxy";
                objArr4[2] = "protocol";
                objArr4[3] = "shadowsocks";
                objArr4[4] = "settings";
                objArr4[5] = linkedHashMapB;
                j1Var2.e = C0047y.b(objArr4);
                return j1Var2;
            case "http":
                return h(strTrim, "http");
            case "vless":
                return k(strTrim, "vless");
            case "vmess":
                Map map2 = (Map) C0047y.c(new String(a(strTrim.substring(strTrim.indexOf("://") + 3).trim()), StandardCharsets.UTF_8));
                j1 j1Var3 = new j1();
                j1Var3.a = "vmess";
                j1Var3.c = i(map2.get("ps"));
                j1Var3.b = i(map2.get("add"));
                j1Var3.d = (int) Double.parseDouble(f(i(map2.get("port")), "443"));
                LinkedHashMap linkedHashMapB2 = C0047y.b("vnext", C0047y.a(C0047y.b("address", j1Var3.b, "port", Integer.valueOf(j1Var3.d), "users", C0047y.a(C0047y.b("id", i(map2.get("id")), "alterId", Integer.valueOf((int) Double.parseDouble(f(i(map2.get("aid")), "0"))), "security", f(i(map2.get("scy")), "auto"))))));
                String strI = i(map2.get("tls"));
                String strF = f(i(map2.get("net")), "tcp");
                if (strI.isEmpty()) {
                    strI = "none";
                }
                j1Var3.e = C0047y.b("tag", "proxy", "protocol", "vmess", "settings", linkedHashMapB2, "streamSettings", j(j1Var3, strF, strI, i(map2.get("sni")), i(map2.get("host")), i(map2.get("path")), i(map2.get("path")), null, i(map2.get("alpn")), i(map2.get("fp")), null, null, null, i(map2.get("type")), false));
                return j1Var3;
            default:
                throw new IllegalArgumentException("unsupported link (use vless, vmess, trojan, ss, socks or http)");
        }
    }

    public static j1 h(String str, String str2) {
        LinkedHashMap linkedHashMapX = AbstractC0022l.x(str);
        j1 j1Var = new j1();
        j1Var.a = str2;
        j1Var.c = f((String) linkedHashMapX.get("name"), "");
        j1Var.b = f((String) linkedHashMapX.get("address"), "");
        int i = Integer.parseInt(f((String) linkedHashMapX.get("port"), "socks".equals(str2) ? "1080" : "8080"));
        j1Var.d = i;
        LinkedHashMap linkedHashMapB = C0047y.b("address", j1Var.b, "port", Integer.valueOf(i));
        String str3 = (String) linkedHashMapX.get("user");
        if (str3 != null && !str3.isEmpty()) {
            linkedHashMapB.put("users", C0047y.a(C0047y.b("user", str3, "pass", f((String) linkedHashMapX.get("pass"), ""))));
        }
        j1Var.e = C0047y.b("tag", "proxy", "protocol", str2, "settings", C0047y.b("servers", C0047y.a(linkedHashMapB)));
        return j1Var;
    }

    public static String i(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.doubleValue() == Math.rint(d.doubleValue())) {
                return String.valueOf(d.longValue());
            }
        }
        return obj.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static LinkedHashMap j(j1 j1Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z) {
        String str14;
        ArrayList arrayList;
        LinkedHashMap linkedHashMapB;
        String str15;
        String str16 = str;
        if (str16.equals("splithttp")) {
            str16 = "xhttp";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("network", str16);
        linkedHashMap.put("security", str2);
        if (str3 == null || str3.isEmpty()) {
            str14 = (str4 == null || str4.isEmpty()) ? j1Var.b : str4;
        } else {
            str14 = str3;
        }
        ArrayList arrayListA = null;
        if (str8 == null || str8.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            String[] strArrSplit = str8.split(",");
            int length = strArrSplit.length;
            int i = 0;
            while (i < length) {
                String str17 = strArrSplit[i];
                String[] strArr = strArrSplit;
                if (!str17.trim().isEmpty()) {
                    arrayList.add(str17.trim());
                }
                i++;
                strArrSplit = strArr;
            }
        }
        if (str2.equals("tls")) {
            linkedHashMap.put("tlsSettings", C0047y.b("serverName", str14, "allowInsecure", Boolean.valueOf(z), "fingerprint", d(str9), "alpn", arrayList));
        } else if (str2.equals("reality")) {
            linkedHashMap.put("realitySettings", C0047y.b("serverName", str14, "publicKey", d(str10), "shortId", f(str11, ""), "spiderX", d(str12), "fingerprint", f(str9, "chrome")));
        }
        String strF = f(str5, "/");
        switch (str16) {
            case "httpupgrade":
                linkedHashMapB = C0047y.b("path", strF, "host", d(str4));
                str15 = "httpupgradeSettings";
                linkedHashMap.put(str15, linkedHashMapB);
                return linkedHashMap;
            case "h2":
            case "http":
                linkedHashMap.put("network", "http");
                if (str4 != null && !str4.isEmpty()) {
                    arrayListA = C0047y.a(str4.split(","));
                }
                linkedHashMapB = C0047y.b("path", strF, "host", arrayListA);
                str15 = "httpSettings";
                linkedHashMap.put(str15, linkedHashMapB);
                return linkedHashMap;
            case "ws":
                linkedHashMapB = C0047y.b("path", strF, "host", d(str4));
                str15 = "wsSettings";
                linkedHashMap.put(str15, linkedHashMapB);
                return linkedHashMap;
            case "tcp":
                if ("http".equals(str13)) {
                    linkedHashMapB = C0047y.b("header", C0047y.b("type", "http", "request", C0047y.b("path", C0047y.a(strF), "headers", C0047y.b("Host", C0047y.a(f(str4, j1Var.b))))));
                    str15 = "tcpSettings";
                    linkedHashMap.put(str15, linkedHashMapB);
                }
                return linkedHashMap;
            case "grpc":
                linkedHashMapB = C0047y.b("serviceName", f(str6, ""), "multiMode", Boolean.valueOf("multi".equals(str7)));
                str15 = "grpcSettings";
                linkedHashMap.put(str15, linkedHashMapB);
                return linkedHashMap;
            case "xhttp":
                linkedHashMapB = C0047y.b("path", strF, "host", d(str4), "mode", f(str7, "auto"));
                str15 = "xhttpSettings";
                linkedHashMap.put(str15, linkedHashMapB);
                return linkedHashMap;
            default:
                return linkedHashMap;
        }
    }

    public static j1 k(String str, String str2) {
        boolean z;
        LinkedHashMap linkedHashMapB;
        boolean z2;
        boolean z3 = true;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        j1 j1Var = new j1();
        j1Var.a = str2;
        int iIndexOf = strSubstring.indexOf(35);
        int i = 0;
        if (iIndexOf >= 0) {
            j1Var.c = c(strSubstring.substring(iIndexOf + 1));
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        int iIndexOf2 = strSubstring.indexOf(63);
        String strSubstring2 = iIndexOf2 >= 0 ? strSubstring.substring(iIndexOf2 + 1) : "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArrSplit = strSubstring2.split("&");
        int length = strArrSplit.length;
        int i2 = 0;
        while (i2 < length) {
            String str3 = strArrSplit[i2];
            if (str3.isEmpty()) {
                z2 = z3;
            } else {
                int iIndexOf3 = str3.indexOf(61);
                if (iIndexOf3 < 0) {
                    linkedHashMap.put(c(str3), "");
                    z2 = true;
                } else {
                    z2 = true;
                    linkedHashMap.put(c(str3.substring(i, iIndexOf3)), c(str3.substring(iIndexOf3 + 1)));
                }
            }
            i2++;
            z3 = z2;
            i = 0;
        }
        if (iIndexOf2 >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf2);
        }
        while (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        int iLastIndexOf = strSubstring.lastIndexOf(64);
        if (iLastIndexOf < 0) {
            throw new IllegalArgumentException("link has no user@host");
        }
        String strC = c(strSubstring.substring(0, iLastIndexOf));
        e(j1Var, strSubstring.substring(iLastIndexOf + 1));
        if (str2.equals("vless")) {
            z = false;
            linkedHashMapB = C0047y.b("vnext", C0047y.a(C0047y.b("address", j1Var.b, "port", Integer.valueOf(j1Var.d), "users", C0047y.a(C0047y.b("id", strC, "encryption", f((String) linkedHashMap.get("encryption"), "none"), "flow", d((String) linkedHashMap.get("flow")))))));
        } else {
            z = false;
            linkedHashMapB = C0047y.b("servers", C0047y.a(C0047y.b("address", j1Var.b, "port", Integer.valueOf(j1Var.d), "password", strC)));
        }
        LinkedHashMap linkedHashMapJ = j(j1Var, f((String) linkedHashMap.get("type"), "tcp"), f((String) linkedHashMap.get("security"), str2.equals("trojan") ? "tls" : "none"), (String) linkedHashMap.get("sni"), (String) linkedHashMap.get("host"), (String) linkedHashMap.get("path"), (String) linkedHashMap.get("serviceName"), (String) linkedHashMap.get("mode"), (String) linkedHashMap.get("alpn"), (String) linkedHashMap.get("fp"), (String) linkedHashMap.get("pbk"), (String) linkedHashMap.get("sid"), (String) linkedHashMap.get("spx"), (String) linkedHashMap.get("headerType"), ("1".equals(linkedHashMap.get("allowInsecure")) || "true".equals(linkedHashMap.get("allowInsecure"))) ? true : z);
        Object[] objArr = new Object[8];
        objArr[z ? 1 : 0] = "tag";
        objArr[1] = "proxy";
        objArr[2] = "protocol";
        objArr[3] = str2;
        objArr[4] = "settings";
        objArr[5] = linkedHashMapB;
        objArr[6] = "streamSettings";
        objArr[7] = linkedHashMapJ;
        j1Var.e = C0047y.b(objArr);
        return j1Var;
    }

    public final String l(int i, int i2, boolean z) {
        String str = z ? "0.0.0.0" : "127.0.0.1";
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = Integer.valueOf(i);
        Boolean bool = Boolean.TRUE;
        arrayList.add(C0047y.b("tag", "socks", "listen", str, "port", numValueOf, "protocol", "socks", "settings", C0047y.b("auth", "noauth", "udp", bool), "sniffing", C0047y.b("enabled", bool, "destOverride", C0047y.a("http", "tls", "quic"))));
        if (i2 > 0) {
            arrayList.add(C0047y.b("tag", "http", "listen", str, "port", Integer.valueOf(i2), "protocol", "http"));
        }
        LinkedHashMap linkedHashMapB = C0047y.b("log", C0047y.b("loglevel", "warning"), "inbounds", arrayList, "outbounds", C0047y.a(this.e, C0047y.b("tag", "direct", "protocol", "freedom")));
        StringBuilder sb = new StringBuilder();
        C0047y.g(sb, linkedHashMapB);
        return sb.toString();
    }
}
