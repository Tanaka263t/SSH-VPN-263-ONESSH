package o;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: o.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047y {
    public final String a;
    public int b;

    public C0047y(String str) {
        this.a = str;
    }

    public static ArrayList a(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static LinkedHashMap b(Object... objArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= objArr.length) {
                return linkedHashMap;
            }
            Object obj = objArr[i2];
            if (obj != null) {
                linkedHashMap.put((String) objArr[i], obj);
            }
            i += 2;
        }
    }

    public static Serializable c(String str) {
        C0047y c0047y = new C0047y(str);
        c0047y.h();
        Serializable serializableF = c0047y.f();
        c0047y.h();
        if (c0047y.b == str.length()) {
            return serializableF;
        }
        throw new IllegalArgumentException("trailing data in JSON");
    }

    public static void d(StringBuilder sb, String str) {
        String str2;
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                str2 = "\\t";
            } else if (cCharAt == '\n') {
                str2 = "\\n";
            } else if (cCharAt == '\r') {
                str2 = "\\r";
            } else if (cCharAt == '\"') {
                str2 = "\\\"";
            } else if (cCharAt != '\\') {
                if (cCharAt < ' ') {
                    str2 = String.format("\\u%04x", Integer.valueOf(cCharAt));
                } else {
                    sb.append(cCharAt);
                }
            } else {
                str2 = "\\\\";
            }
            sb.append(str2);
        }
        sb.append('\"');
    }

    public static void g(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        if (obj instanceof String) {
            d(sb, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            sb.append(obj);
            return;
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            if (dDoubleValue != Math.rint(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                sb.append(dDoubleValue);
                return;
            } else {
                sb.append((long) dDoubleValue);
                return;
            }
        }
        if (obj instanceof Map) {
            sb.append('{');
            Iterator it = ((Map) obj).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                d(sb, (String) entry.getKey());
                sb.append(':');
                g(sb, entry.getValue());
                if (it.hasNext()) {
                    sb.append(',');
                }
            }
            sb.append('}');
            return;
        }
        if (!(obj instanceof List)) {
            d(sb, obj.toString());
            return;
        }
        sb.append('[');
        List list = (List) obj;
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            g(sb, list.get(i));
        }
        sb.append(']');
    }

    public final String e() {
        int i = this.b;
        String str = this.a;
        if (str.charAt(i) != '\"') {
            throw new IllegalArgumentException("expected string");
        }
        this.b++;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = this.b;
            this.b = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"') {
                return sb.toString();
            }
            if (cCharAt == '\\') {
                int i3 = this.b;
                this.b = i3 + 1;
                cCharAt = str.charAt(i3);
                if (cCharAt == 'b') {
                    cCharAt = '\b';
                } else if (cCharAt == 'f') {
                    cCharAt = '\f';
                } else if (cCharAt == 'n') {
                    cCharAt = '\n';
                } else if (cCharAt == 'r') {
                    cCharAt = '\r';
                } else if (cCharAt == 't') {
                    cCharAt = '\t';
                } else if (cCharAt == 'u') {
                    int i4 = this.b;
                    sb.append((char) Integer.parseInt(str.substring(i4, i4 + 4), 16));
                    this.b += 4;
                }
            }
            sb.append(cCharAt);
        }
    }

    public final Serializable f() {
        char cCharAt;
        char cCharAt2;
        int i = this.b;
        String str = this.a;
        if (i >= str.length()) {
            throw new IllegalArgumentException("unexpected end of JSON");
        }
        char cCharAt3 = str.charAt(this.b);
        if (cCharAt3 == '{') {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.b++;
            h();
            if (str.charAt(this.b) != '}') {
                do {
                    h();
                    String strE = e();
                    h();
                    int i2 = this.b;
                    this.b = i2 + 1;
                    if (str.charAt(i2) != ':') {
                        throw new IllegalArgumentException("expected :");
                    }
                    h();
                    linkedHashMap.put(strE, f());
                    h();
                    int i3 = this.b;
                    this.b = i3 + 1;
                    cCharAt2 = str.charAt(i3);
                    if (cCharAt2 == '}') {
                    }
                } while (cCharAt2 == ',');
                throw new IllegalArgumentException("expected , or }");
            }
            this.b++;
            return linkedHashMap;
        }
        if (cCharAt3 == '[') {
            ArrayList arrayList = new ArrayList();
            this.b++;
            h();
            if (str.charAt(this.b) != ']') {
                do {
                    h();
                    arrayList.add(f());
                    h();
                    int i4 = this.b;
                    this.b = i4 + 1;
                    cCharAt = str.charAt(i4);
                    if (cCharAt == ']') {
                    }
                } while (cCharAt == ',');
                throw new IllegalArgumentException("expected , or ]");
            }
            this.b++;
            return arrayList;
        }
        if (cCharAt3 == '\"') {
            return e();
        }
        if (str.startsWith("true", this.b)) {
            this.b += 4;
            return Boolean.TRUE;
        }
        if (str.startsWith("false", this.b)) {
            this.b += 5;
            return Boolean.FALSE;
        }
        if (str.startsWith("null", this.b)) {
            this.b += 4;
            return null;
        }
        int i5 = this.b;
        while (this.b < str.length() && "+-0123456789.eE".indexOf(str.charAt(this.b)) >= 0) {
            this.b++;
        }
        int i6 = this.b;
        if (i5 != i6) {
            return Double.valueOf(Double.parseDouble(str.substring(i5, i6)));
        }
        throw new IllegalArgumentException("bad JSON at " + this.b);
    }

    public final void h() {
        while (true) {
            int i = this.b;
            String str = this.a;
            if (i >= str.length() || !Character.isWhitespace(str.charAt(this.b))) {
                return;
            } else {
                this.b++;
            }
        }
    }
}
