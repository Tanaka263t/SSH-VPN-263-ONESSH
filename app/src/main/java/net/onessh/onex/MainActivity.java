package net.onessh.onex;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import net.onessh.app.R;
import net.onessh.onex.MainActivity;
import o.A0;
import o.AbstractC0022l;
import o.AbstractC0024m;
import o.AbstractC0042v0;
import o.AbstractC0045x;
import o.C0020k;
import o.C0046x0;
import o.C0047y;
import o.D;
import o.DialogInterfaceOnClickListenerC0015h0;
import o.F;
import o.G;
import o.InterfaceC0048y0;
import o.K0;
import o.L;
import o.O0;
import o.Q;
import o.RunnableC0005c0;
import o.RunnableC0011f0;
import o.RunnableC0044w0;
import o.S;
import o.U;
import o.V;
import o.ViewOnClickListenerC0023l0;
import o.X;
import o.Y;
import o.Y0;
import o.Z0;
import o.h1;
import o.i1;
import o.j1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends Activity implements Y0 {
    public static final String[] e1 = {"SSH-Direct", "SSH-Proxy", "SSH-Payload", "SSH-Proxy-Payload", "SSH-TLS", "SSH-TLS-Proxy", "SSH-TLS-Payload", "SSH-TLS-Proxy-Payload"};
    public static final int[] f1 = {0, 1, 2, 3, 4, 5, 6, 7};
    public static final String[][] g1 = {new String[]{"edge", "Edge SSH", "CDN tunnel  ·  Bypass", "E"}, new String[]{"ssh", "SSH", "Direct  ·  Proxy  ·  Payload  ·  TLS", "S"}, new String[]{"v2ray", "V2Ray", "VLESS  ·  VMess  ·  Trojan  ·  Shadowsocks", "V"}};
    public static final int[] h1 = {-15084638, -11622145, -4748289};
    public static final String[][] i1 = {new String[]{"vmess", "VMess"}, new String[]{"vless", "VLESS"}, new String[]{"trojan", "Trojan"}, new String[]{"ss", "Shadowsocks"}, new String[]{"socks", "SOCKS"}, new String[]{"http", "HTTP"}, new String[]{"json", "Custom (JSON)"}};
    public static final String[] j1 = {"tcp", "ws", "grpc", "httpupgrade", "xhttp", "h2"};
    public static final String[] k1 = {"none", "tls", "reality"};
    public static final String[] l1 = {"none", "xtls-rprx-vision"};
    public static final String[] m1 = {"auto", "aes-128-gcm", "chacha20-poly1305", "none", "zero"};
    public static final String[] n1 = {"aes-128-gcm", "aes-256-gcm", "chacha20-ietf-poly1305", "xchacha20-ietf-poly1305", "2022-blake3-aes-128-gcm", "2022-blake3-aes-256-gcm", "2022-blake3-chacha20-poly1305", "none"};
    public static final String[] o1 = {"none", "http"};
    public static final String[] p1 = {"chrome", "firefox", "safari", "ios", "android", "edge", "random", "randomized", "none"};
    public static final String[] q1 = {"GET", "POST", "PUT", "HEAD", "CONNECT", "OPTIONS", "PATCH", "DELETE", "TRACE", "PROPFIND"};
    public static final String[] r1 = {"Normal", "Front inject", "Back inject"};
    public static final String[] s1 = {"Normal", "Split", "Double request"};
    public TextView A;
    public TextView A0;
    public TextView B;
    public TextView B0;
    public TextView C;
    public ScrollView C0;
    public TextView D;
    public long D0;
    public LinearLayout E;
    public long E0;
    public LinearLayout F;
    public TextView G;
    public TextView G0;
    public EditText H;
    public TextView H0;
    public TextView I;
    public TextView I0;
    public LinearLayout J;
    public TextView J0;
    public LinearLayout K;
    public TextView K0;
    public LinearLayout L;
    public TextView L0;
    public LinearLayout M;
    public LinearLayout M0;
    public LinearLayout N;
    public boolean N0;
    public EditText O;
    public boolean O0;
    public EditText P;
    public O0 P0;
    public EditText Q;
    public O0 Q0;
    public EditText R;
    public TextView R0;
    public EditText S;
    public TextView S0;
    public EditText T;
    public TextView T0;
    public Switch U;
    public TextView U0;
    public Switch V;
    public TextView V0;
    public EditText W;
    public EditText X;
    public EditText Y;
    public EditText Z;
    public EditText a0;
    public CheckBox a1;
    private LinearLayout cloudRow;
    private LightningFlashView connectionFlash;
    private ObjectAnimator connectingPulse;
    public LinearLayout b;
    public EditText b0;
    public TextView c;
    public Switch c0;
    public FrameLayout c1;
    public TextView d;
    public TextView d0;
    public LinearLayout d1;
    public TextView e0;
    public TextView f0;
    public EditText h0;
    public ScrollView i;
    public TextView i0;
    public ScrollView j;
    public EditText j0;
    public LinearLayout k;
    public EditText k0;
    public ScrollView l;
    public EditText l0;
    public ScrollView m;
    public EditText m0;
    public TextView n;
    public EditText n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f0o;
    public EditText o0;
    public TextView p;
    public Switch p0;
    public TextView q;
    public Switch q0;
    public TextView r;
    public EditText r0;
    public TextView s;
    public TextView s0;
    public TextView t;
    public TextView t0;
    public TextView u;
    public LinearLayout u0;
    public TextView v;
    public TextView v0;
    public TextView w;
    public TextView w0;
    public TextView x;
    public LinearLayout x0;
    public TextView y;
    public Switch y0;
    public TextView z;
    public Switch z0;
    public A0 a = new A0();
    public final Handler e = new Handler(Looper.getMainLooper());
    public String f = "";
    public final ArrayList g = new ArrayList();
    public String h = "edge";
    public int g0 = 0;
    public final RunnableC0044w0 F0 = new RunnableC0044w0(this);
    public final HashMap W0 = new HashMap();
    public final HashMap X0 = new HashMap();
    public final HashMap Y0 = new HashMap();
    public final HashMap Z0 = new HashMap();
    public int b1 = 0;

    public static void F(TextView textView, int i) {
        textView.setTextColor(i);
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(i));
    }

    public static int G(EditText editText, int i) {
        try {
            return Integer.parseInt(editText.getText().toString().trim());
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String b(A0 a0) {
        if (a0.c()) {
            return "🔒 locked profile";
        }
        if ("v2ray".equals(a0.a)) {
            try {
                j1 j1VarG = j1.g(a0.r);
                if (j1VarG.b.isEmpty()) {
                    return "custom JSON";
                }
                return j1VarG.b + ":" + j1VarG.d;
            } catch (Exception unused) {
                return "no link yet";
            }
        }
        if ("ssh".equals(a0.a)) {
            if (a0.c.isEmpty()) {
                return "not set";
            }
            return a0.c + ":" + a0.d;
        }
        if (a0.s.isEmpty()) {
            return "not set";
        }
        return a0.s + ":" + a0.t;
    }

    public static String e0(long j) {
        if (j >= 1024) {
            if (j < 1048576) {
                return String.format(Locale.US, "%.1f KB", Double.valueOf(j / 1024.0d));
            }
            return j < 1073741824 ? String.format(Locale.US, "%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format(Locale.US, "%.2f GB", Double.valueOf(j / 1.073741824E9d));
        }
        return j + " B";
    }

    private static String formatMbps(long bitsPerSecond) {
        return String.format(Locale.US, "%.2f Mbps", Double.valueOf(bitsPerSecond / 1000000.0d));
    }

    public static Object g(Callable callable) {
        try {
            return callable.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final void A() {
        Z0.c("connecting");
        int i = TunnelService.m;
        Intent action = new Intent(this, (Class<?>) TunnelService.class).setAction("net.onessh.onex.START");
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(action);
        } else {
            startService(action);
        }
    }

    public final void B() {
        this.N0 = true;
        A0 a0 = new A0();
        AbstractC0022l.d(this, a0);
        this.z0.setChecked(a0.L);
        this.y0.setChecked(a0.I);
        this.l0.setText(a0.J);
        this.m0.setText(String.valueOf(a0.K));
        this.n0.setText(String.valueOf(a0.O));
        this.p0.setChecked(a0.M > 0);
        EditText editText = this.o0;
        int i = a0.M;
        if (i <= 0) {
            i = getSharedPreferences("onessh_settings", 0).getInt("udpgw", 7300);
        }
        editText.setText(String.valueOf(i));
        this.q0.setChecked(a0.N > 0);
        EditText editText2 = this.r0;
        int i2 = a0.N;
        if (i2 <= 0) {
            i2 = getSharedPreferences("onessh_settings", 0).getInt("pingsec", 10);
        }
        editText2.setText(String.valueOf(i2));
        this.N0 = false;
        N();
    }

    public final void C(LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : this.W0.entrySet()) {
            String str = (String) linkedHashMap.get(entry.getKey());
            EditText editText = (EditText) entry.getValue();
            if (str == null) {
                str = "";
            }
            editText.setText(str);
        }
        String[] strArr = {"proto", "net", "security", "flow", "scy", "method", "header", "fp"};
        for (int i = 0; i < 8; i++) {
            String str2 = strArr[i];
            String str3 = (String) linkedHashMap.get(str2);
            String str4 = "none";
            if ("flow".equals(str2) && (str3 == null || str3.isEmpty())) {
                str3 = "none";
            }
            if (!"fp".equals(str2) || (str3 != null && !str3.isEmpty())) {
                str4 = str3;
            }
            if (str4 != null && !str4.isEmpty()) {
                Z(str2, str4);
            }
        }
        this.a1.setChecked("1".equals(linkedHashMap.get("insecure")));
        o0();
    }

    public final LinearLayout.LayoutParams D(int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(r(i), r(i2), r(0), r(i3));
        return layoutParams;
    }

    public final TextView E(int i, String str, final int i2) {
        TextView textViewH0 = h0(str, 12, -7629666, true);
        textViewH0.setGravity(17);
        textViewH0.setPadding(0, r(6), 0, r(4));
        textViewH0.setCompoundDrawablesWithIntrinsicBounds(0, i, 0, 0);
        textViewH0.setCompoundDrawablePadding(r(3));
        F(textViewH0, -7629666);
        textViewH0.setOnClickListener(new View.OnClickListener() { // from class: o.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String[] strArr = MainActivity.e1;
                this.a.d0(i2);
            }
        });
        return textViewH0;
    }

    public final boolean H(String str, boolean z) {
        boolean z2 = !"stopped".equals(Z0.c);
        if (!str.equals(AbstractC0022l.a(this))) {
            if (z2) {
                i0("Disconnect first");
                return false;
            }
            Q();
            this.O0 = false;
            synchronized (AbstractC0022l.class) {
                try {
                    JSONObject jSONObjectF = AbstractC0022l.f(this);
                    jSONObjectF.put("active", str);
                    AbstractC0022l.A(this, jSONObjectF);
                } catch (Exception unused) {
                }
            }
            u(AbstractC0022l.p(this));
            M();
        }
        if (z) {
            d0(1);
        }
        return true;
    }

    public final CheckBox I(LinearLayout linearLayout, String str, boolean z) {
        CheckBox checkBox = new CheckBox(this);
        checkBox.setText(str);
        checkBox.setTextColor(-1643021);
        checkBox.setTextSize(14.0f);
        checkBox.setChecked(z);
        checkBox.setPadding(r(4), r(6), 0, r(6));
        linearLayout.addView(checkBox);
        return checkBox;
    }

    public final void J(final long[] jArr, final TextView textView, final CompoundButton compoundButton) {
        final Calendar calendar = Calendar.getInstance();
        long j = jArr[0];
        if (j > 0) {
            calendar.setTimeInMillis(j * 1000);
        } else {
            calendar.add(5, 30);
        }
        new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() { // from class: o.q0
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                final Calendar calendar2 = calendar;
                calendar2.set(i, i2, i3);
                final long[] jArr2 = jArr;
                final TextView textView2 = textView;
                final CompoundButton compoundButton2 = compoundButton;
                new TimePickerDialog(mainActivity, new TimePickerDialog.OnTimeSetListener() { // from class: o.u0
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                        String[] strArr2 = MainActivity.e1;
                        Calendar calendar3 = calendar2;
                        calendar3.set(11, i4);
                        calendar3.set(12, i5);
                        calendar3.set(13, 0);
                        jArr2[0] = calendar3.getTimeInMillis() / 1000;
                        textView2.setText(new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.US).format(calendar3.getTime()));
                        compoundButton2.setChecked(true);
                    }
                }, calendar2.get(11), calendar2.get(12), true).show();
            }
        }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
    }

    public final TextView K(String str) {
        TextView textViewH0 = h0(str, 13, -1643021, true);
        textViewH0.setPadding(r(14), r(8), r(14), r(8));
        textViewH0.setBackground(O(-15328478, r(18), -14275272));
        return textViewH0;
    }

    public final A0 L() {
        A0 a0J;
        MainActivity mainActivity;
        String str;
        String strA;
        String str2;
        String str3;
        StringBuilder sb;
        String strB;
        A0 a0 = this.a;
        if (a0.j) {
            try {
                a0J = AbstractC0022l.j(AbstractC0022l.y(a0));
            } catch (Exception unused) {
                a0J = this.a;
            }
            if (this.L.getVisibility() == 0) {
                a0J.G = AbstractC0042v0.a(this.j0);
                a0J.H = this.k0.getText().toString();
            }
            a0J.I = this.y0.isChecked();
            a0J.J = AbstractC0042v0.a(this.l0);
            a0J.K = G(this.m0, 1080);
            a0J.O = G(this.n0, 8080);
            a0J.L = this.z0.isChecked();
            a0J.M = l0();
            Switch r2 = this.q0;
            a0J.N = (r2 == null || !r2.isChecked()) ? 0 : Math.max(3, Math.min(300, G(this.r0, 10)));
            return a0J;
        }
        A0 a1 = new A0();
        a1.a = this.h;
        a1.b = AbstractC0042v0.a(this.H);
        a1.s = AbstractC0042v0.a(this.O);
        a1.u = this.V.isChecked();
        boolean zIsChecked = this.U.isChecked();
        a1.C = zIsChecked;
        if (zIsChecked) {
            a1.u = true;
        }
        a1.t = G(this.P, a1.u ? 443 : 80);
        a1.v = AbstractC0042v0.a(this.Q);
        a1.w = AbstractC0042v0.a(this.R);
        a1.A = AbstractC0042v0.a(this.S);
        a1.B = G(this.T, 8);
        a1.c = AbstractC0042v0.a(this.W);
        a1.d = G(this.X, 22);
        int i = f1[this.g0];
        a1.e = (i & 1) != 0 ? AbstractC0042v0.a(this.Y) : "";
        a1.f = G(this.Z, 80);
        int i2 = i & 4;
        a1.h = i2 != 0;
        a1.i = i2 != 0 ? AbstractC0042v0.a(this.a0) : "";
        a1.g = (i & 2) != 0 ? this.b0.getText().toString() : "";
        if ("v2ray".equals(this.h)) {
            String str4 = a1.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : this.W0.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), ((EditText) entry.getValue()).getText().toString());
            }
            linkedHashMap.putAll(this.X0);
            if ("none".equals(linkedHashMap.get("flow"))) {
                linkedHashMap.put("flow", "");
            }
            if ("none".equals(linkedHashMap.get("fp"))) {
                linkedHashMap.put("fp", "");
            }
            if (this.a1.isChecked()) {
                linkedHashMap.put("insecure", "1");
            }
            linkedHashMap.put("name", str4);
            String strS = AbstractC0022l.s((String) linkedHashMap.get("proto"), "vless");
            String strI = AbstractC0022l.i(AbstractC0022l.m(linkedHashMap, "name"));
            StringBuilder sb2 = new StringBuilder();
            str = "";
            String strM = AbstractC0022l.m(linkedHashMap, "address");
            if (strM.contains(":")) {
                str2 = "address";
                if (!strM.startsWith("[")) {
                    strM = "[" + strM + "]";
                }
            } else {
                str2 = "address";
            }
            sb2.append(strM);
            sb2.append(":");
            sb2.append(AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "port"), "443"));
            String string = sb2.toString();
            byte b = -1;
            switch (strS.hashCode()) {
                case 3680:
                    str3 = "service";
                    if (strS.equals("ss")) {
                        b = 0;
                    }
                    break;
                case 3213448:
                    str3 = "service";
                    if (strS.equals("http")) {
                        b = 1;
                    }
                    break;
                case 3271912:
                    str3 = "service";
                    if (strS.equals("json")) {
                        b = 2;
                    }
                    break;
                case 109610287:
                    str3 = "service";
                    if (strS.equals("socks")) {
                        b = 3;
                    }
                    break;
                case 112323438:
                    str3 = "service";
                    if (strS.equals("vmess")) {
                        b = 4;
                    }
                    break;
                default:
                    str3 = "service";
                    break;
            }
            switch (b) {
                case 0:
                    StringBuilder sb3 = new StringBuilder("ss://");
                    sb3.append(j1.b((AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "method"), "aes-128-gcm") + ":" + AbstractC0022l.m(linkedHashMap, "pass")).getBytes(StandardCharsets.UTF_8)));
                    sb3.append("@");
                    sb3.append(string);
                    sb3.append(strI.isEmpty() ? str : "#".concat(strI));
                    strA = sb3.toString();
                    break;
                case 1:
                case 3:
                    String strM2 = AbstractC0022l.m(linkedHashMap, "user");
                    String str5 = strM2.isEmpty() ? str : AbstractC0022l.i(strM2) + ":" + AbstractC0022l.i(AbstractC0022l.m(linkedHashMap, "pass")) + "@";
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(strS);
                    sb4.append("://");
                    sb4.append(str5);
                    sb4.append(string);
                    sb4.append(strI.isEmpty() ? str : "#".concat(strI));
                    strA = sb4.toString();
                    break;
                case 2:
                    strA = AbstractC0022l.m(linkedHashMap, "json").trim();
                    break;
                case 4:
                    String str6 = str3;
                    String strS2 = AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "net"), "tcp");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("v", "2");
                    linkedHashMap2.put("ps", AbstractC0022l.m(linkedHashMap, "name"));
                    linkedHashMap2.put("add", AbstractC0022l.m(linkedHashMap, str2));
                    linkedHashMap2.put("port", AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "port"), "443"));
                    linkedHashMap2.put("id", AbstractC0022l.m(linkedHashMap, "id"));
                    linkedHashMap2.put("aid", AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "aid"), "0"));
                    linkedHashMap2.put("scy", AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "scy"), "auto"));
                    linkedHashMap2.put("net", strS2);
                    linkedHashMap2.put("type", AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "header"), "none"));
                    linkedHashMap2.put("host", AbstractC0022l.m(linkedHashMap, "host"));
                    linkedHashMap2.put("path", "grpc".equals(strS2) ? AbstractC0022l.m(linkedHashMap, str6) : AbstractC0022l.m(linkedHashMap, "path"));
                    String strS3 = AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "security"), "none");
                    if ("none".equals(strS3)) {
                        strS3 = str;
                    }
                    linkedHashMap2.put("tls", strS3);
                    linkedHashMap2.put("sni", AbstractC0022l.m(linkedHashMap, "sni"));
                    linkedHashMap2.put("alpn", AbstractC0022l.m(linkedHashMap, "alpn"));
                    linkedHashMap2.put("fp", AbstractC0022l.m(linkedHashMap, "fp"));
                    sb = new StringBuilder("vmess://");
                    StringBuilder sb5 = new StringBuilder();
                    C0047y.g(sb5, linkedHashMap2);
                    strB = j1.b(sb5.toString().getBytes(StandardCharsets.UTF_8));
                    sb.append(strB);
                    strA = sb.toString();
                    break;
                default:
                    String strS4 = AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "net"), "tcp");
                    String strS5 = AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "security"), "vless".equals(strS) ? "none" : "tls");
                    StringBuilder sb6 = new StringBuilder();
                    AbstractC0022l.c(sb6, "type", strS4);
                    AbstractC0022l.c(sb6, "security", strS5);
                    if ("vless".equals(strS)) {
                        AbstractC0022l.c(sb6, "encryption", AbstractC0022l.s(AbstractC0022l.m(linkedHashMap, "enc"), "none"));
                        AbstractC0022l.c(sb6, "flow", AbstractC0022l.m(linkedHashMap, "flow"));
                    }
                    if ("tcp".equals(strS4) && "http".equals(AbstractC0022l.m(linkedHashMap, "header"))) {
                        AbstractC0022l.c(sb6, "headerType", "http");
                    }
                    if ("grpc".equals(strS4)) {
                        AbstractC0022l.c(sb6, "serviceName", AbstractC0022l.m(linkedHashMap, str3));
                    } else {
                        AbstractC0022l.c(sb6, "host", AbstractC0022l.m(linkedHashMap, "host"));
                        AbstractC0022l.c(sb6, "path", AbstractC0022l.m(linkedHashMap, "path"));
                    }
                    if ("grpc".equals(strS4) || "xhttp".equals(strS4)) {
                        AbstractC0022l.c(sb6, "mode", AbstractC0022l.m(linkedHashMap, "mode"));
                    }
                    if (!"none".equals(strS5)) {
                        AbstractC0022l.c(sb6, "sni", AbstractC0022l.m(linkedHashMap, "sni"));
                        AbstractC0022l.c(sb6, "fp", AbstractC0022l.m(linkedHashMap, "fp"));
                        AbstractC0022l.c(sb6, "alpn", AbstractC0022l.m(linkedHashMap, "alpn"));
                    }
                    if ("reality".equals(strS5)) {
                        AbstractC0022l.c(sb6, "pbk", AbstractC0022l.m(linkedHashMap, "pbk"));
                        AbstractC0022l.c(sb6, "sid", AbstractC0022l.m(linkedHashMap, "sid"));
                        AbstractC0022l.c(sb6, "spx", AbstractC0022l.m(linkedHashMap, "spx"));
                    }
                    if ("tls".equals(strS5) && "1".equals(AbstractC0022l.m(linkedHashMap, "insecure"))) {
                        AbstractC0022l.c(sb6, "allowInsecure", "1");
                    }
                    sb = new StringBuilder();
                    sb.append(strS);
                    sb.append("://");
                    sb.append(AbstractC0022l.i(AbstractC0022l.m(linkedHashMap, "id")));
                    sb.append("@");
                    sb.append(string);
                    sb.append("?");
                    sb.append((Object) sb6);
                    strB = strI.isEmpty() ? str : "#".concat(strI);
                    sb.append(strB);
                    strA = sb.toString();
                    break;
            }
            mainActivity = this;
            mainActivity.h0.setText(strA);
        } else {
            mainActivity = this;
            str = "";
            strA = AbstractC0042v0.a(mainActivity.h0);
        }
        a1.r = strA;
        a1.G = AbstractC0042v0.a(mainActivity.j0);
        a1.H = mainActivity.k0.getText().toString();
        a1.I = mainActivity.y0.isChecked();
        a1.J = AbstractC0042v0.a(mainActivity.l0);
        a1.K = G(mainActivity.m0, 1080);
        a1.O = G(mainActivity.n0, 8080);
        a1.L = mainActivity.z0.isChecked();
        a1.M = l0();
        Switch r0 = mainActivity.q0;
        a1.N = (r0 == null || !r0.isChecked()) ? 0 : Math.max(3, Math.min(300, G(mainActivity.r0, 10)));
        if (a1.I && a1.K <= 0) {
            a1.K = 1080;
        }
        a1.x = true;
        String str7 = str;
        a1.y = str7;
        a1.z = str7;
        return a1;
    }

    public final void M() {
        ArrayList<C0020k> arrayList;
        LinearLayout linearLayout = this.F;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        synchronized (AbstractC0022l.class) {
            arrayList = new ArrayList();
            try {
                JSONArray jSONArray = AbstractC0022l.f(this).getJSONArray("list");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    A0 a0J = AbstractC0022l.j(jSONObject.getJSONObject("cfg"));
                    AbstractC0022l.d(this, a0J);
                    arrayList.add(new C0020k(jSONObject.getString("id"), a0J));
                }
            } catch (Exception unused) {
            }
        }
        String strA = AbstractC0022l.a(this);
        this.G.setText("PROFILES  (" + arrayList.size() + ")");
        int i2 = 13;
        int i3 = -7629666;
        if (arrayList.isEmpty()) {
            TextView textViewH0 = h0("No profiles yet. Tap ＋ New, or Import a config.", 13, -7629666, false);
            textViewH0.setGravity(17);
            textViewH0.setPadding(0, r(24), 0, r(24));
            this.F.addView(textViewH0);
            return;
        }
        for (final C0020k c0020k : arrayList) {
            A0 a0 = c0020k.b;
            final boolean zEquals = c0020k.a.equals(strA);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(r(16), r(12), r(8), r(10));
            linearLayout2.setBackground(O(zEquals ? -15783390 : -15328478, r(12), zEquals ? -15084638 : -14275272));
            LinearLayout linearLayoutL = l();
            String strB = b(a0);
            final TextView textViewH1 = h0(a0.b.isEmpty() ? a0.c() ? "Locked profile" : strB : a0.b, 16, -1643021, true);
            textViewH1.setSingleLine(true);
            TextView textViewH2 = h0(strB, i2, i3, false);
            textViewH2.setTypeface(Typeface.MONOSPACE);
            textViewH2.setSingleLine(true);
            linearLayoutL.addView(textViewH1);
            linearLayoutL.addView(textViewH2, D(0, 4, 0));
            linearLayout2.addView(linearLayoutL, new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout linearLayoutL2 = l();
            LinearLayout linearLayout3 = new LinearLayout(this);
            ImageView imageViewX = x(R.drawable.ic_share);
            ImageView imageViewX2 = x(R.drawable.ic_edit);
            ImageView imageViewX3 = x(R.drawable.ic_delete);
            linearLayout3.addView(imageViewX);
            linearLayout3.addView(imageViewX2);
            linearLayout3.addView(imageViewX3);
            linearLayoutL2.addView(linearLayout3);
            String lowerCase = "v2ray";
            if ("v2ray".equals(a0.a)) {
                try {
                    lowerCase = j1.g(a0.r).a.toLowerCase(Locale.ROOT);
                } catch (Exception unused2) {
                }
            } else if (!"ssh".equals(a0.a)) {
                lowerCase = "edge";
            } else if (a0.g.toLowerCase(Locale.ROOT).contains("websocket")) {
                lowerCase = "ssh-ws";
            } else {
                lowerCase = a0.h ? "ssh-ssl" : "ssh";
            }
            TextView textViewH3 = h0(lowerCase, 12, zEquals ? -15084638 : -7629666, false);
            textViewH3.setTypeface(Typeface.MONOSPACE);
            textViewH3.setGravity(8388613);
            textViewH3.setPadding(0, 0, r(10), 0);
            linearLayoutL2.addView(textViewH3);
            linearLayout2.addView(linearLayoutL2);
            linearLayout2.setOnClickListener(new S(this, c0020k, 1));
            imageViewX2.setOnClickListener(new S(this, c0020k, 0));
            imageViewX.setOnClickListener(new Q(this, a0, c0020k, 1));
            imageViewX3.setOnClickListener(new View.OnClickListener() { // from class: o.T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    final MainActivity mainActivity = this.a;
                    final boolean z = zEquals;
                    TextView textView = textViewH1;
                    final C0020k c0020k2 = c0020k;
                    String[] strArr = MainActivity.e1;
                    mainActivity.getClass();
                    if (z && !"stopped".equals(Z0.c)) {
                        mainActivity.i0("Disconnect first");
                        return;
                    }
                    new AlertDialog.Builder(mainActivity).setTitle("Delete profile").setMessage("Delete \"" + ((Object) textView.getText()) + "\" from this phone?").setPositiveButton("Delete", new DialogInterface.OnClickListener() { // from class: o.e0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            String[] strArr2 = MainActivity.e1;
                            MainActivity mainActivity2 = mainActivity;
                            if (z) {
                                mainActivity2.getClass();
                            } else {
                                mainActivity2.Q();
                            }
                            AbstractC0022l.h(mainActivity2, c0020k2.a);
                            mainActivity2.u(AbstractC0022l.p(mainActivity2));
                            mainActivity2.M();
                        }
                    }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                }
            });
            this.F.addView(linearLayout2, D(0, 0, 8));
            i2 = 13;
            i3 = -7629666;
        }
    }

    public final void N() {
        String str;
        String str2;
        TextView textView = this.H0;
        if (textView == null) {
            return;
        }
        textView.setText(this.y0.isChecked() ? "Every app goes through the tunnel" : "Only apps using the local proxy");
        String strA = AbstractC0042v0.a(this.l0);
        int length = strA.isEmpty() ? 0 : strA.split("[,\\s]+").length;
        TextView textView2 = this.I0;
        if (length == 0) {
            str = "None";
        } else if (length == 1) {
            str = "1 app";
        } else {
            str = length + " apps";
        }
        textView2.setText(str);
        this.J0.setText(String.valueOf(G(this.m0, 1080)));
        this.K0.setText(String.valueOf(G(this.n0, 8080)));
        boolean zIsChecked = this.p0.isChecked();
        TextView textView3 = this.v0;
        if (this.y0.isChecked()) {
            str2 = zIsChecked ? "WhatsApp & Telegram calls, games" : "Off · only TCP apps work";
        } else {
            str2 = "Needs VPN mode";
        }
        textView3.setText(str2);
        this.w0.setText(String.valueOf(G(this.o0, 7300)));
        LinearLayout linearLayout = this.x0;
        if (linearLayout != null) {
            linearLayout.setVisibility(zIsChecked ? 0 : 8);
        }
        boolean zIsChecked2 = this.q0.isChecked();
        this.s0.setText(zIsChecked2 ? "Pings through the tunnel to keep it alive" : "Off");
        this.t0.setText(Math.max(3, Math.min(300, G(this.r0, 10))) + " s");
        LinearLayout linearLayout2 = this.u0;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(zIsChecked2 ? 0 : 8);
        }
        p();
    }

    public final GradientDrawable O(int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        int rgb = i & 16777215;
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setColors(new int[]{0xE6000000 | rgb, 0xB8000000 | rgb});
        gradientDrawable.setCornerRadius(i2);
        int stroke = i3 == 0 ? 0x38FFFFFF : (i3 & 16777215) | 0xA0000000;
        gradientDrawable.setStroke(r(1), stroke);
        return gradientDrawable;
    }

    public final void P(G g, boolean z, InterfaceC0048y0 interfaceC0048y0) {
        if (g.a) {
            long j = g.h;
            if (j > 0) {
                char[] cArr = L.a;
                if (j <= System.currentTimeMillis() / 1000) {
                    i0("The expiry date is in the past");
                    return;
                }
            }
        }
        A0 a0L = L();
        if (!g.d) {
            a0L.G = "";
            a0L.H = "";
        }
        String strB = L.b(this);
        i0(z ? "Creating link…" : "Creating file…");
        new Thread(new V(this, a0L, g, strB, interfaceC0048y0)).start();
    }

    public final void Q() {
        if (this.O == null || !"stopped".equals(Z0.c) || z()) {
            return;
        }
        AbstractC0022l.v(this, L());
    }

    public final void R(String str, String str2, String str3, boolean z) {
        if (Build.VERSION.SDK_INT < 29 && checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 7);
            i0("Allow storage access, then tap Save again");
            return;
        }
        if (str.isEmpty()) {
            str = "profile";
        }
        String strConcat = str.concat(str2);
        try {
            L.k(this, strConcat, str3);
            if (z) {
                i0("Saved to Download/OneSSH/" + strConcat + ".onessh");
            }
        } catch (Exception e) {
            o("OneSSH profile", str3);
            i0(e.getMessage() + " (copied instead)");
        }
    }

    public final void S() {
        if (this.N0) {
            return;
        }
        A0 a0 = new A0();
        a0.I = this.y0.isChecked();
        a0.J = AbstractC0042v0.a(this.l0);
        a0.K = G(this.m0, 1080);
        a0.O = G(this.n0, 8080);
        a0.L = this.z0.isChecked();
        a0.M = l0();
        Switch r2 = this.q0;
        a0.N = (r2 == null || !r2.isChecked()) ? 0 : Math.max(3, Math.min(300, G(this.r0, 10)));
        AbstractC0022l.w(this, a0);
    }

    public final ScrollView T(View view) {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.addView(view);
        return scrollView;
    }

    public final LinearLayout U(LinearLayout linearLayout, String str, boolean z) {
        TextView textViewH0 = h0(str.concat(z ? "   ▴" : "   ▾"), 14, -1643021, true);
        textViewH0.setPadding(r(4), r(12), r(4), r(8));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(r(4), 0, 0, r(4));
        linearLayout2.setVisibility(z ? 0 : 8);
        textViewH0.setOnClickListener(new Q(linearLayout2, textViewH0, str));
        linearLayout.addView(textViewH0);
        linearLayout.addView(linearLayout2);
        return linearLayout2;
    }

    public final LinearLayout V(LinearLayout linearLayout, String str) {
        TextView textViewH0 = h0(str.toUpperCase(Locale.ROOT), 12, -7629666, true);
        textViewH0.setLetterSpacing(0.12f);
        linearLayout.addView(textViewH0, D(18, 22, 8));
        LinearLayout linearLayoutL = l();
        linearLayoutL.setBackground(O(-15328478, r(18), -14275272));
        linearLayoutL.setPadding(0, r(2), 0, r(2));
        linearLayout.addView(linearLayoutL);
        return linearLayoutL;
    }

    public final void W(String str) {
        LinearLayout linearLayout;
        if ("stopped".equals(Z0.c)) {
            A0 a0 = this.a;
            if (a0.j && !str.equals(a0.a)) {
                i0("This profile is locked");
                return;
            }
            this.h = str;
            this.s.setText(AbstractC0024m.c(str));
            TextView[] textViewArr = {this.t, this.u, this.v};
            for (int i = 0; i < 3; i++) {
                TextView textView = textViewArr[i];
                textView.setBackground(null);
                textView.setTextColor(-7629666);
            }
            TextView textView2 = "ssh".equals(str) ? this.u : "v2ray".equals(str) ? this.v : this.t;
            textView2.setBackground(O(-15084638, r(12), 0));
            textView2.setTextColor(-16373729);
            boolean zEquals = "edge".equals(str);
            boolean zEquals2 = "ssh".equals(str);
            boolean zEquals3 = "v2ray".equals(str);
            this.J.setVisibility(zEquals ? 0 : 8);
            this.K.setVisibility(zEquals ? 0 : 8);
            this.M.setVisibility(zEquals2 ? 0 : 8);
            this.N.setVisibility(zEquals3 ? 0 : 8);
            this.L.setVisibility(zEquals3 ? 8 : 0);
            if (this.a.j) {
                this.b.setVisibility(0);
                if (this.a.k) {
                    this.J.setVisibility(8);
                    this.K.setVisibility(8);
                    this.M.setVisibility(8);
                    this.N.setVisibility(8);
                }
                A0 a1 = this.a;
                if (a1.j && a1.m && !a1.G.isEmpty()) {
                    linearLayout = this.L;
                }
                n0();
            }
            linearLayout = this.b;
            linearLayout.setVisibility(8);
            n0();
        }
    }

    public final LinearLayout X(LinearLayout linearLayout, int i, int i2, String str, TextView[] textViewArr) {
        if (linearLayout.getChildCount() > 0) {
            View view = new View(this);
            view.setBackgroundColor(-14932688);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
            layoutParams.setMargins(r(68), 0, 0, 0);
            linearLayout.addView(view, layoutParams);
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(r(16), r(13), r(14), r(13));
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(i);
        imageView.setColorFilter(i2);
        imageView.setPadding(r(8), r(8), r(8), r(8));
        imageView.setBackground(O((16777215 & i2) | 637534208, r(11), 0));
        linearLayout2.addView(imageView, new LinearLayout.LayoutParams(r(38), r(38)));
        LinearLayout linearLayoutL = l();
        linearLayoutL.setPadding(r(14), 0, r(10), 0);
        linearLayoutL.addView(h0(str, 15, -1643021, true));
        TextView textViewH0 = h0("", 12, -7629666, false);
        linearLayoutL.addView(textViewH0, D(0, 2, 0));
        linearLayout2.addView(linearLayoutL, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (textViewArr != null) {
            textViewArr[0] = textViewH0;
        }
        linearLayout.addView(linearLayout2);
        return linearLayout2;
    }

    public final void Y(int i) {
        this.g0 = i;
        int i2 = f1[i];
        this.d0.setText(e1[i] + "   ▾");
        int i3 = i2 & 1;
        b0(this.Y, i3 != 0);
        b0(this.Z, i3 != 0);
        int i4 = i2 & 2;
        b0(this.b0, i4 != 0);
        this.e0.setVisibility(i4 != 0 ? 0 : 8);
        this.f0.setVisibility(i4 != 0 ? 0 : 8);
        int i5 = i2 & 4;
        b0(this.a0, i5 != 0);
        this.c0.setChecked(i5 != 0);
    }

    public final void Z(String str, String str2) {
        this.X0.put(str, str2);
        if ("proto".equals(str)) {
            String[][] strArr = i1;
            String str3 = str2;
            for (int i = 0; i < 7; i++) {
                String[] strArr2 = strArr[i];
                if (strArr2[0].equals(str2)) {
                    str3 = strArr2[1];
                }
            }
            str2 = str3;
        }
        TextView textView = (TextView) this.Y0.get(str);
        if (textView != null) {
            textView.setText(str2 + "   ▾");
        }
    }

    public final TextView a(LinearLayout linearLayout, String str, String str2, boolean z) {
        TextView textViewH0 = h0(str + "\n" + str2, 12, z ? -16373729 : -1643021, true);
        textViewH0.setGravity(17);
        textViewH0.setPadding(r(4), r(10), r(4), r(10));
        textViewH0.setBackground(O(z ? -15084638 : -15789029, r(12), z ? 0 : -14275272));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(r(4), 0, r(4), 0);
        linearLayout.addView(textViewH0, layoutParams);
        return textViewH0;
    }

    public final boolean a0() {
        if ("stopped".equals(Z0.c)) {
            return false;
        }
        i0("Disconnect to change this");
        return true;
    }

    public final void b0(EditText editText, boolean z) {
        ViewGroup viewGroup = (ViewGroup) editText.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(editText);
        editText.setVisibility(z ? 0 : 8);
        int i = (iIndexOfChild <= 0 || viewGroup.getChildAt(iIndexOfChild + (-1)) != this.f0) ? iIndexOfChild - 1 : iIndexOfChild - 2;
        if (i >= 0) {
            viewGroup.getChildAt(i).setVisibility(z ? 0 : 8);
        }
    }

    public final void c(String str) {
        int iIndexOf = str.indexOf("[html] ");
        if (iIndexOf >= 0) {
            String strSubstring = str.substring(iIndexOf + 7);
            this.B0.append(str.substring(0, iIndexOf));
            this.B0.append(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(strSubstring, 0) : Html.fromHtml(strSubstring));
            this.B0.append("\n");
            return;
        }
        int iIndexOf2 = str.indexOf("[banner] ");
        if (iIndexOf2 < 0) {
            this.B0.append(str.concat("\n"));
            return;
        }
        String strSubstring2 = str.substring(iIndexOf2 + 9);
        CharSequence charSequenceFromHtml = strSubstring2;
        if (Build.VERSION.SDK_INT >= 24) {
            charSequenceFromHtml = Html.fromHtml(strSubstring2, 0);
        }
        this.B0.append(str.substring(0, iIndexOf2));
        this.B0.append(charSequenceFromHtml);
        this.B0.append("\n");
    }

    public final void c0(String str, String str2) {
        TextView textView = new TextView(this);
        char[] cArr = L.a;
        String strReplaceAll = str2 != null ? str2.replaceAll("(?is)<(script|style|iframe|object|embed)[^>]*>.*?</\\1\\s*>", "").replaceAll("(?i)\\son\\w+\\s*=\\s*(\"[^\"]*\"|'[^']*'|[^\\s>]+)", "").replaceAll("(?i)javascript:", "") : "";
        CharSequence charSequenceFromHtml = strReplaceAll;
        if (Build.VERSION.SDK_INT >= 24) {
            charSequenceFromHtml = Html.fromHtml(strReplaceAll, 0);
        }
        textView.setText(charSequenceFromHtml);
        textView.setTextSize(15.0f);
        textView.setPadding(r(22), r(12), r(22), r(4));
        new AlertDialog.Builder(this).setTitle(str).setView(T(textView)).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(String str) {
        int i = 2;
        if (!"stopped".equals(Z0.c)) {
            i0("Disconnect first");
            return;
        }
        String strTrim = str.trim();
        try {
            L.h(strTrim);
            i0("Getting config from the cloud…");
            new Thread(new RunnableC0011f0(this, strTrim, i)).start();
        } catch (Exception unused) {
            byte[] bArr = F.a;
            boolean z = false;
            if (strTrim == null || !strTrim.trim().startsWith("onessh-lock://")) {
                try {
                    A0 a0L = AbstractC0022l.l(strTrim, this.a.j ? new A0() : L());
                    Q();
                    this.O0 = false;
                    AbstractC0022l.b(this, a0L);
                    u(AbstractC0022l.p(this));
                    M();
                    i0(AbstractC0024m.c(a0L.a).concat(" profile imported"));
                    return;
                } catch (Exception unused2) {
                    i0("Not a valid OneSSH or V2Ray link");
                    return;
                }
            }
            try {
                byte[] bArrA = F.a(strTrim);
                if (bArrA.length > 5 && ((2 & bArrA[4]) ? 1 : 0) != 0) {
                    z = true;
                }
                String str2 = "cloud.onessh.net";
                String str3 = null;
                byte[] bArr2 = null;
                if (z) {
                    f(strTrim, "cloud.onessh.net", null);
                } else {
                    new Thread(new V(this, strTrim, str3, bArr2, str2)).start();
                }
            } catch (Exception unused3) {
                i0("Not a valid locked config");
            }
        }
    }

    public final void d0(int i) {
        TextView textView;
        boolean z = this.b1 == 1 && i != 1;
        this.b1 = i;
        this.i.setVisibility(i == 0 ? 0 : 8);
        this.j.setVisibility(i == 1 ? 0 : 8);
        this.k.setVisibility(i == 2 ? 0 : 8);
        this.l.setVisibility(i == 3 ? 0 : 8);
        this.m.setVisibility(i == 4 ? 0 : 8);
        if (i == 3) {
            p();
        }
        F(this.r, i == 4 ? -15084638 : -7629666);
        F(this.q, i == 3 ? -15084638 : -7629666);
        if (i != 3) {
            S();
        }
        F(this.n, i == 0 ? -15084638 : -7629666);
        F(this.f0o, i == 1 ? -15084638 : -7629666);
        F(this.p, i == 2 ? -15084638 : -7629666);
        if (z && this.O != null) {
            if (z()) {
                this.O0 = false;
                u(AbstractC0022l.p(this));
            } else {
                Q();
            }
        }
        if (i == 1 && (textView = this.I) != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(z() ? "New " : "");
            sb.append(AbstractC0024m.c(this.h));
            sb.append(" profile");
            textView.setText(sb.toString());
        }
        if (i == 0) {
            n0();
            M();
        }
        if (i == 2) {
            this.C0.post(new RunnableC0005c0(this, 1));
        }
    }

    public final void e(String str) {
        String str2;
        O0 o0;
        int i = 0;
        boolean zEquals = "stopped".equals(str);
        String str3 = this.f;
        this.f = str;
        if (zEquals && (o0 = this.P0) != null) {
            Arrays.fill(o0.a, 0L);
            o0.b = 0;
            o0.invalidate();
            O0 o2 = this.Q0;
            Arrays.fill(o2.a, 0L);
            o2.b = 0;
            o2.invalidate();
            this.R0.setText("0 B");
            this.S0.setText("0 B");
        }
        str.getClass();
        int i2 = -20448;
        String str4 = "STOP";
        switch (str) {
            case "connecting":
                str2 = "Connecting…";
                break;
            case "connected":
                if (!"connected".equals(str3)) {
                    this.e.postDelayed(new RunnableC0005c0(this, i), 4000L);
                }
                str2 = "Connected";
                i2 = -15084638;
                break;
            case "reconnecting":
                str2 = "Reconnecting…";
                break;
            default:
                i2 = -7629666;
                str2 = "Disconnected";
                str4 = "CONNECT";
                break;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int buttonColor = zEquals ? -15328478 : (16777215 & i2) | 570425344;
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setColors(new int[]{0xE6000000 | (buttonColor & 16777215), 0xB8000000 | (buttonColor & 16777215)});
        gradientDrawable.setStroke(r(4), zEquals ? -15084638 : i2);
        this.w.setBackground(gradientDrawable);
        this.w.setText(str4);
        this.w.setTextColor(zEquals ? -15084638 : i2);
        this.x.setText(str2);
        this.x.setTextColor(i2);
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setEnabled(zEquals);
        }
        if (zEquals) {
            this.y.setText("00:00:00");
        }
        updateConnectionAnimation(str, str3);
    }

    private void updateConnectionAnimation(String state, String previousState) {
        if ("connecting".equals(state) || "reconnecting".equals(state)) {
            if (this.connectionFlash != null) {
                this.connectionFlash.animate().cancel();
                this.connectionFlash.setVisibility(View.GONE);
            }
            if (this.connectingPulse == null || !this.connectingPulse.isRunning()) {
                this.connectingPulse = ObjectAnimator.ofFloat(this.w, View.ALPHA, 1.0f, 0.28f);
                this.connectingPulse.setDuration(650L);
                this.connectingPulse.setRepeatCount(ValueAnimator.INFINITE);
                this.connectingPulse.setRepeatMode(ValueAnimator.REVERSE);
                this.connectingPulse.start();
            }
            return;
        }

        stopConnectionPulse();
        if ("connected".equals(state) && !"connected".equals(previousState)) {
            showConnectionFlash();
        } else if (this.connectionFlash != null) {
            this.connectionFlash.animate().cancel();
            this.connectionFlash.setVisibility(View.GONE);
            this.connectionFlash.setAlpha(0.0f);
        }
    }

    private void stopConnectionPulse() {
        if (this.connectingPulse != null) {
            this.connectingPulse.cancel();
            this.connectingPulse = null;
        }
        if (this.w != null) {
            this.w.animate().cancel();
            this.w.setAlpha(1.0f);
        }
    }

    private void showConnectionFlash() {
        final LightningFlashView flash = this.connectionFlash;
        if (flash == null) {
            return;
        }
        flash.animate().cancel();
        flash.setVisibility(View.VISIBLE);
        flash.setAlpha(0.0f);
        flash.setScaleX(0.7f);
        flash.setScaleY(0.7f);
        flash.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).withEndAction(new Runnable() {
            @Override
            public void run() {
                flash.animate().alpha(0.0f).scaleX(1.25f).scaleY(1.25f).setDuration(700L).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        flash.setVisibility(View.GONE);
                    }
                }).start();
            }
        }).start();
    }

    private void showCloudDetails() {
        A0 profile = this.a;
        if (profile == null || profile.q == null || profile.q.trim().isEmpty()) {
            i0("No imported cloud profile is selected");
            return;
        }

        String host = "";
        int port = 0;
        String protocol = profile.a == null ? "Unknown" : AbstractC0024m.c(profile.a);
        try {
            if ("ssh".equals(profile.a)) {
                host = profile.c;
                port = profile.d;
            } else if ("v2ray".equals(profile.a)) {
                j1 parsed = j1.g(profile.r);
                host = parsed.b;
                port = parsed.d;
                if (host == null || host.trim().isEmpty()) {
                    Object rawSettings = parsed.e == null ? null : parsed.e.get("settings");
                    if (rawSettings instanceof Map) {
                        Map settings = (Map) rawSettings;
                        Object rawEndpoints = settings.get("vnext");
                        if (!(rawEndpoints instanceof List)) {
                            rawEndpoints = settings.get("servers");
                        }
                        if (rawEndpoints instanceof List && !((List) rawEndpoints).isEmpty()) {
                            Object rawEndpoint = ((List) rawEndpoints).get(0);
                            if (rawEndpoint instanceof Map) {
                                Map endpoint = (Map) rawEndpoint;
                                Object rawHost = endpoint.get("address");
                                Object rawPort = endpoint.get("port");
                                host = rawHost == null ? "" : String.valueOf(rawHost);
                                port = rawPort instanceof Number ? ((Number) rawPort).intValue() : Integer.parseInt(String.valueOf(rawPort));
                            }
                        }
                    }
                }
            } else {
                host = profile.s;
                port = profile.t;
            }
        } catch (RuntimeException exception) {
            Z0.b("Could not read the imported cloud server details");
        }

        StringBuilder details = new StringBuilder();
        details.append("Protocol: ").append(protocol);
        details.append("\nStatus: ").append(profile.j ? "Locked cloud profile" : "Cloud profile");
        details.append("\nServer: ").append(host == null || host.trim().isEmpty() ? "Unavailable" : host.trim());
        if (port > 0) {
            details.append("\nPort: ").append(port);
        }
        details.append("\nExpires: ");
        details.append(profile.l > 0 ? new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.US).format(new Date(profile.l * 1000)) : "Never");
        new AlertDialog.Builder(this).setTitle("Cloud").setMessage(details.toString()).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
    }

    private void updateCloudRow(A0 profile) {
        if (this.cloudRow != null) {
            boolean hasCloudProfile = profile != null && profile.q != null && !profile.q.trim().isEmpty();
            this.cloudRow.setVisibility(hasCloudProfile ? View.VISIBLE : View.GONE);
        }
    }

    private static final class LightningFlashView extends View {
        private final Paint paint = new Paint(3);
        private final Path bolt = new Path();

        LightningFlashView(Context context) {
            super(context);
            this.paint.setColor(0xFF35F28C);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setShadowLayer(14.0f, 0.0f, 0.0f, 0xCC35F28C);
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.bolt.reset();
            this.bolt.moveTo(59.0f, 0.0f);
            this.bolt.lineTo(17.0f, 54.0f);
            this.bolt.lineTo(43.0f, 54.0f);
            this.bolt.lineTo(34.0f, 100.0f);
            this.bolt.lineTo(83.0f, 38.0f);
            this.bolt.lineTo(56.0f, 38.0f);
            this.bolt.close();
            canvas.save();
            canvas.scale(getWidth() / 100.0f, getHeight() / 100.0f);
            canvas.drawPath(this.bolt, this.paint);
            canvas.restore();
        }
    }

    public final void f(final String str, final String str2, final byte[] bArr) {
        final EditText editText = new EditText(this);
        editText.setInputType(129);
        editText.setHint("Password");
        new AlertDialog.Builder(this).setTitle("Password protected config").setView(editText).setPositiveButton("Open", new DialogInterface.OnClickListener() { // from class: o.W
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                new Thread(new V(mainActivity, str, editText.getText().toString(), bArr, str2)).start();
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    public final TextView f0(LinearLayout linearLayout, String str) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.addView(h0(str, 12, -7629666, false));
        TextView textViewH0 = h0("0 B/s", 18, -1643021, true);
        linearLayout2.addView(textViewH0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return textViewH0;
    }

    public final void g0() {
        new AlertDialog.Builder(this).setTitle("Unofficial copy").setMessage("This copy of OneSSH has been modified and cannot connect.\n\nPlease install the official OneSSH app from your provider.").setCancelable(false).setPositiveButton("Close", new X(this, 1)).show();
    }

    public final LinearLayout h(LinearLayout linearLayout, String str) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(O(-15328478, r(16), -14275272));
        linearLayout2.setPadding(r(16), r(14), r(16), r(14));
        TextView textViewH0 = h0(str.toUpperCase(Locale.ROOT), 12, -15084638, true);
        textViewH0.setLetterSpacing(0.08f);
        linearLayout2.addView(textViewH0, D(0, 0, 8));
        linearLayout.addView(linearLayout2, D(0, 0, 12));
        return linearLayout2;
    }

    public final TextView h0(String str, int i, int i2, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    public final ImageView i() {
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_chevron);
        imageView.setColorFilter(-10787211);
        return imageView;
    }

    public final void i0(String str) {
        Toast.makeText(this, str, 0).show();
    }

    public final TextView j(String str, String str2) {
        TextView textViewH0 = h0(str, 14, -7629666, true);
        textViewH0.setGravity(17);
        textViewH0.setPadding(0, r(10), 0, r(10));
        textViewH0.setOnClickListener(new S(this, str2, 2));
        return textViewH0;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee */
    public final void j0() {
        Intent intentPrepare;
        if (!"stopped".equals(Z0.c)) {
            int i = TunnelService.m;
            startService(new Intent(this, (Class<?>) TunnelService.class).setAction("net.onessh.onex.STOP"));
            return;
        }
        if (!AbstractC0045x.a(this)) {
            g0();
            return;
        }
        PowerManager powerManager = (PowerManager) getSystemService("power");
        if (powerManager != null && !powerManager.isIgnoringBatteryOptimizations(getPackageName())) {
            SharedPreferences sharedPreferences = getSharedPreferences("onessh_ui", 0);
            if (!sharedPreferences.getBoolean("asked_battery", false)) {
                sharedPreferences.edit().putBoolean("asked_battery", true).apply();
                new AlertDialog.Builder(this).setTitle("Keep OneSSH fast").setMessage("Your phone may slow down apps running in the background, which makes the tunnel very slow while you use other apps.\n\nAllow OneSSH to run without battery restrictions?").setPositiveButton("Allow", new X(this, 4)).setNegativeButton("Not now", new X(this, 5)).show();
                return;
            }
        }
        A0 a0L = L();
        String strF = L.f(this, a0L);
        if (strF == null) {
            if (a0L.c()) {
                if (!a0L.G.isEmpty() || "v2ray".equals(a0L.a)) {
                    strF = null;
                } else {
                    strF = "Enter your SSH username";
                }
            } else if ("edge".equals(a0L.a)) {
                if (a0L.s.isEmpty()) {
                    strF = "Enter the server / bug host";
                } else if (a0L.G.isEmpty()) {
                    strF = "Enter your SSH username";
                } else {
                    strF = null;
                }
            } else if (!"ssh".equals(a0L.a)) {
                try {
                    j1.g(a0L.r);
                    strF = null;
                } catch (Exception unused) {
                    strF = "Paste a valid V2Ray link";
                }
            } else if (a0L.c.isEmpty()) {
                strF = "Enter the SSH host";
            } else if (a0L.G.isEmpty()) {
                strF = "Enter your SSH username";
            } else {
                strF = null;
            }
        }
        if (strF != null) {
            i0(strF);
            d0(1);
            return;
        }
        S();
        AbstractC0022l.v(this, a0L);
        if (!a0L.I || (intentPrepare = VpnService.prepare(this)) == null) {
            A();
        } else {
            startActivityForResult(intentPrepare, 2);
        }
    }

    public final void k(LinearLayout linearLayout, final String str, final String[] strArr, final int[] iArr) {
        linearLayout.addView(h0(str, 12, -7629666, false), D(0, 8, 4));
        final TextView textViewH0 = h0(strArr[iArr[0]] + "   ▾", 15, -1643021, false);
        textViewH0.setPadding(r(14), r(11), r(14), r(11));
        textViewH0.setBackground(O(-15789029, r(10), -14275272));
        textViewH0.setOnClickListener(new View.OnClickListener() { // from class: o.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                AlertDialog.Builder title = new AlertDialog.Builder(mainActivity).setTitle(str);
                int[] iArr2 = iArr;
                TextView textView = textViewH0;
                String[] strArr3 = strArr;
                title.setItems(strArr3, new DialogInterfaceOnClickListenerC0015h0(iArr2, textView, strArr3, 2)).show();
            }
        });
        linearLayout.addView(textViewH0);
    }

    public final Switch k0(LinearLayout linearLayout, String str, String str2) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(h0(str, 15, -1643021, true));
        linearLayout3.addView(h0(str2, 12, -7629666, false));
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Switch r7 = new Switch(this);
        linearLayout2.addView(r7);
        linearLayout.addView(linearLayout2, D(0, 8, 8));
        this.g.add(r7);
        return r7;
    }

    public final LinearLayout l() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(r(16), r(8), r(16), r(24));
        return linearLayout;
    }

    public final int l0() {
        Switch r0 = this.p0;
        if (r0 == null || !r0.isChecked()) {
            return 0;
        }
        int iG = G(this.o0, 7300);
        if (iG <= 0 || iG >= 65536) {
            return 7300;
        }
        return iG;
    }

    public final void m(boolean z) {
        try {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("OneSSH profile", AbstractC0022l.z(L(), z)));
            i0("Link copied");
        } catch (Exception unused) {
            i0("Could not make link");
        }
    }

    public final void m0() {
        String str;
        String str2;
        long[] jArr;
        long j = K0.G.get();
        long j2 = K0.H.get();
        long[] jArrB = D.b();
        if (jArrB != null && "v2ray".equals(this.h)) {
            j2 = jArrB[0];
            j = jArrB[1];
        }
        long jMax = Math.max(0L, j - this.D0);
        long jMax2 = Math.max(0L, j2 - this.E0);
        this.D0 = j;
        this.E0 = j2;
        boolean z = !"stopped".equals(Z0.c);
        TextView textView = this.z;
        if (z) {
            str = e0(jMax) + "/s";
        } else {
            str = "0 B/s";
        }
        textView.setText(str);
        TextView textView2 = this.A;
        if (z) {
            str2 = e0(jMax2) + "/s";
        } else {
            str2 = "0 B/s";
        }
        textView2.setText(str2);
        synchronized (i1.class) {
            SharedPreferences sharedPreferences = getSharedPreferences("onessh_usage", 0);
            long peakRx = sharedPreferences.getLong("peak_rx_bps", 0L);
            long peakTx = sharedPreferences.getLong("peak_tx_bps", 0L);
            long currentRxPeak = z ? Math.round(jMax * 8.0d) : 0L;
            long currentTxPeak = z ? Math.round(jMax2 * 8.0d) : 0L;
            long nextPeakRx = Math.max(peakRx, currentRxPeak);
            long nextPeakTx = Math.max(peakTx, currentTxPeak);
            if (nextPeakRx != peakRx || nextPeakTx != peakTx) {
                sharedPreferences.edit().putLong("peak_rx_bps", nextPeakRx).putLong("peak_tx_bps", nextPeakTx).apply();
            }
            peakRx = nextPeakRx;
            peakTx = nextPeakTx;
            jArr = new long[]{sharedPreferences.getLong("rx", 0L), sharedPreferences.getLong("tx", 0L), i1.c, i1.d, peakRx, peakTx};
        }
        this.B.setText("This session  ↓ " + e0(jArr[2]) + "  ↑ " + e0(jArr[3]) + "\nTotal usage  ↓ " + e0(jArr[0]) + "  ↑ " + e0(jArr[1]) + "\nPeak rate  ↓ " + formatMbps(jArr[4]) + "  ↑ " + formatMbps(jArr[5]) + "   (hold to reset)");
        TextView textView3 = this.G0;
        if (textView3 != null) {
            textView3.setText("↑ Upload    " + e0(jArr[1]) + "\n↓ Download  " + e0(jArr[0]) + "\nTotal        " + e0(jArr[0] + jArr[1]));
        }
        O0 o0 = this.P0;
        if (o0 != null) {
            long j3 = z ? jMax2 : 0L;
            int i = o0.b;
            o0.a[i] = j3;
            o0.b = (i + 1) % 90;
            o0.invalidate();
            O0 o2 = this.Q0;
            long j4 = z ? jMax : 0L;
            int i2 = o2.b;
            o2.a[i2] = j4;
            o2.b = (i2 + 1) % 90;
            o2.invalidate();
            this.R0.setText(z ? e0(jArr[3]) : "0 B");
            this.S0.setText(z ? e0(jArr[2]) : "0 B");
            TextView textView4 = this.T0;
            StringBuilder sb = new StringBuilder();
            sb.append(z ? e0(jMax2) : "0 B");
            sb.append("/s");
            textView4.setText(sb.toString());
            TextView textView5 = this.U0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z ? e0(jMax) : "0 B");
            sb2.append("/s");
            textView5.setText(sb2.toString());
            this.V0.setText("This session  ↑ " + e0(jArr[3]) + "   ↓ " + e0(jArr[2]) + "\nPeak  ↓ " + formatMbps(jArr[4]) + "   ↑ " + formatMbps(jArr[5]));
        }
        long jCurrentTimeMillis = Z0.d == 0 ? -1L : System.currentTimeMillis() - Z0.d;
        if (jCurrentTimeMillis >= 0) {
            long j5 = jCurrentTimeMillis / 1000;
            this.y.setText(String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(j5 / 3600), Long.valueOf((j5 / 60) % 60), Long.valueOf(j5 % 60)));
        }
    }

    private void restoreTrafficGraph(O0 graph, String key) {
        if (graph == null) {
            return;
        }
        Arrays.fill(graph.a, 0L);
        String history = getSharedPreferences("onessh_usage", 0).getString(key, "");
        int count = 0;
        if (history != null && !history.isEmpty()) {
            String[] samples = history.split(",");
            count = Math.min(samples.length, graph.a.length);
            int first = samples.length - count;
            for (int i = 0; i < count; i++) {
                try {
                    graph.a[i] = Math.max(0L, Long.parseLong(samples[first + i]));
                } catch (NumberFormatException exception) {
                    graph.a[i] = 0L;
                }
            }
        }
        graph.b = count % graph.a.length;
        graph.invalidate();
    }

    private void restoreTrafficHistory() {
        restoreTrafficGraph(this.Q0, "rx_history");
        restoreTrafficGraph(this.P0, "tx_history");
    }

    public final LinearLayout n(String str, String str2) {
        LinearLayout linearLayoutL = l();
        linearLayoutL.addView(h0(str, 12, -7629666, false), D(0, 8, 4));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        linearLayout.setBackground(O(-15789029, r(10), -14275272));
        linearLayout.setPadding(r(12), r(8), r(6), r(8));
        TextView textViewH0 = h0(str2, 14, -1643021, false);
        textViewH0.setTextIsSelectable(true);
        linearLayout.addView(textViewH0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewK = K("Copy");
        textViewK.setOnClickListener(new Q(this, str, str2, 0));
        linearLayout.addView(textViewK);
        linearLayoutL.addView(linearLayout);
        return linearLayoutL;
    }

    public final void n0() {
        String str;
        String str2;
        if (this.C == null || this.O == null) {
            return;
        }
        A0 a0L = L();
        StringBuilder sb = new StringBuilder();
        String str3 = "—";
        if (a0L.c()) {
            sb.append("🔒 ");
            sb.append(a0L.b.isEmpty() ? "Locked profile" : a0L.b);
            sb.append("\nProtocol ");
            sb.append(AbstractC0024m.c(a0L.a));
            long j = a0L.l;
            if (j > 0) {
                char[] cArr = L.a;
                long jCurrentTimeMillis = j - (System.currentTimeMillis() / 1000);
                sb.append("\nExpires  ");
                if (jCurrentTimeMillis <= 0) {
                    str = "expired";
                } else {
                    str = (jCurrentTimeMillis / 86400) + " days " + ((jCurrentTimeMillis % 86400) / 3600) + " h";
                }
                sb.append(str);
            }
        } else if ("edge".equals(a0L.a)) {
            sb.append("Server   ");
            sb.append(a0L.s.isEmpty() ? "—" : a0L.s);
            sb.append(':');
            sb.append(a0L.t);
            sb.append("\nSNI      ");
            sb.append(a0L.b().isEmpty() ? "—" : a0L.b());
            sb.append("\nHost     ");
            sb.append(a0L.a().isEmpty() ? "—" : a0L.a());
            sb.append("\nMode     ");
            if (a0L.C) {
                str = "Bypass";
            } else {
                str = a0L.u ? "TLS" : "Plain";
            }
            sb.append(str);
        } else if ("ssh".equals(a0L.a)) {
            sb.append("SSH      ");
            sb.append(a0L.c.isEmpty() ? "—" : a0L.c);
            sb.append(':');
            sb.append(a0L.d);
            if (!a0L.e.isEmpty()) {
                sb.append("\nFront    ");
                sb.append(a0L.e);
                sb.append(':');
                sb.append(a0L.f);
            }
            sb.append("\nMode     ");
            sb.append(a0L.h ? "SSL" : "TCP");
            sb.append(a0L.g.trim().isEmpty() ? "" : " + payload");
            if (a0L.h) {
                sb.append("\nSNI      ");
                str = a0L.i.isEmpty() ? "—" : a0L.i;
                sb.append(str);
            }
        } else {
            try {
                j1 j1VarG = j1.g(a0L.r);
                sb.append("Type     ");
                sb.append(j1VarG.a.toUpperCase(Locale.ROOT));
                sb.append("\nServer   ");
                sb.append(j1VarG.b);
                sb.append(':');
                sb.append(j1VarG.d);
                if (!j1VarG.c.isEmpty()) {
                    sb.append("\nName     ");
                    sb.append(j1VarG.c);
                }
            } catch (Exception unused) {
                str = "No V2Ray link yet. Paste one in Config.";
                sb.append(str);
            }
        }
        if (!"v2ray".equals(a0L.a)) {
            sb.append("\nAccount  ");
            if (!a0L.G.isEmpty()) {
                str3 = (a0L.j && a0L.m && !a0L.G.isEmpty()) ? "••••••" : a0L.G;
            }
            sb.append(str3);
        }
        sb.append("\nRouting  ");
        if (a0L.I) {
            str2 = "VPN (all apps)";
        } else {
            str2 = "Proxy 127.0.0.1:" + a0L.K;
        }
        sb.append(str2);
        this.C.setText(sb.toString());
        this.C.setTypeface(Typeface.MONOSPACE);
    }

    public final void o(String str, String str2) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
        i0("Copied");
    }

    public final void o0() {
        HashMap map = this.X0;
        String str = (String) map.get("proto");
        String str2 = (String) map.get("net");
        String str3 = (String) map.get("security");
        boolean zEquals = "json".equals(str);
        boolean zEquals2 = "ss".equals(str);
        boolean z = "socks".equals(str) || "http".equals(str);
        boolean z2 = (zEquals || zEquals2 || z) ? false : true;
        s0("json", zEquals);
        String[] strArr = {"address", "port"};
        for (int i = 0; i < 2; i++) {
            s0(strArr[i], !zEquals);
        }
        s0("id", z2);
        if (this.W0.get("id") != null) {
            ((TextView) ((ViewGroup) this.Z0.get("id")).getChildAt(0)).setText("trojan".equals(str) ? "Password" : "UUID");
        }
        s0("aid", "vmess".equals(str));
        s0("scy", "vmess".equals(str));
        s0("enc", "vless".equals(str));
        s0("flow", "vless".equals(str));
        s0("method", zEquals2);
        s0("user", z);
        s0("pass", zEquals2 || z);
        s0("transport", z2);
        boolean z3 = "ws".equals(str2) || "httpupgrade".equals(str2) || "xhttp".equals(str2) || "h2".equals(str2);
        boolean z4 = "tcp".equals(str2) && "http".equals(map.get("header"));
        s0("header", "tcp".equals(str2));
        s0("host", z3 || z4);
        s0("path", z3 || z4);
        s0("service", "grpc".equals(str2));
        s0("mode", "grpc".equals(str2) || "xhttp".equals(str2));
        boolean z5 = !"none".equals(str3);
        s0("sni", z5);
        s0("fp", z5);
        s0("alpn", "tls".equals(str3));
        s0("insecure", "tls".equals(str3));
        String[] strArr2 = {"pbk", "sid", "spx"};
        for (int i2 = 0; i2 < 3; i2++) {
            s0(strArr2[i2], "reality".equals(str3));
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 3) {
            if (i != 2) {
                return;
            }
            if (i2 == -1) {
                A();
                return;
            } else {
                i0("VPN permission refused. Turn VPN mode off to use proxy mode.");
                return;
            }
        }
        if (i2 != -1 || intent == null || intent.getData() == null) {
            return;
        }
        try {
            d(L.j(this, intent.getData()));
        } catch (Exception unused) {
            i0("Could not read the file");
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        LinearLayout linearLayout = this.d1;
        if (linearLayout != null) {
            if (linearLayout != null) {
                this.c1.removeView(linearLayout);
            }
            this.d1 = null;
        } else if (this.b1 != 0) {
            d0(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        boolean z;
        String str;
        int i = 3;
        super.onCreate(bundle);
        getWindow().setStatusBarColor(-15920873);
        getWindow().setNavigationBarColor(-15328478);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xFF101722, 0xFF0B121C, 0xFF0D1C21}));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(r(20), r(16), r(12), r(8));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        TextView textViewH0 = h0("OneSSH Pro", 24, -1643021, true);
        this.s = h0("Edge SSH", 13, -15084638, false);
        linearLayout3.addView(textViewH0);
        linearLayout3.addView(this.s);
        this.s.setVisibility(8);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageViewX = x(R.drawable.ic_settings);
        imageViewX.setOnClickListener(new Y(this, 10));
        ImageView imageViewX2 = x(R.drawable.ic_file);
        imageViewX2.setOnClickListener(new Y(this, 16));
        ImageView imageViewX3 = x(R.drawable.ic_more);
        imageViewX3.setOnClickListener(new Y(this, 23));
        ImageView[] imageViewArr = {imageViewX, imageViewX2, imageViewX3};
        for (int i2 = 0; i2 < 3; i2++) {
            ImageView imageView = imageViewArr[i2];
            imageView.setPadding(r(10), r(10), r(10), r(10));
            linearLayout2.addView(imageView);
        }
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout = new FrameLayout(this);
        LinearLayout linearLayoutL = l();
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setPadding(r(4), r(4), r(4), r(4));
        linearLayout4.setBackground(O(-15328478, r(16), -14275272));
        this.t = j("Edge SSH", "edge");
        this.u = j("SSH", "ssh");
        TextView textViewJ = j("V2Ray", "v2ray");
        this.v = textViewJ;
        TextView[] textViewArr = {this.t, this.u, textViewJ};
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            if (i3 >= i) {
                break;
            }
            TextView textView = textViewArr[i3];
            linearLayout4.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            arrayList.add(textView);
            i3++;
            i = 3;
        }
        linearLayoutL.addView(linearLayout4, D(0, 0, 24));
        linearLayout4.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(this);
        TextView textViewH1 = h0("CONNECT", 20, -1643021, true);
        this.w = textViewH1;
        textViewH1.setGravity(17);
        this.w.setLetterSpacing(0.08f);
        this.w.setOnClickListener(new Y(this, 14));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(r(190), r(190));
        layoutParams.gravity = 1;
        frameLayout2.addView(this.w, layoutParams);
        LightningFlashView lightningFlashView = new LightningFlashView(this);
        lightningFlashView.setVisibility(View.GONE);
        frameLayout2.addView(lightningFlashView, new FrameLayout.LayoutParams(r(52), r(68), 17));
        this.connectionFlash = lightningFlashView;
        linearLayoutL.addView(frameLayout2);
        TextView textViewH2 = h0("Disconnected", 18, -7629666, true);
        this.x = textViewH2;
        textViewH2.setGravity(17);
        linearLayoutL.addView(this.x, D(0, 18, 18));
        TextView textViewH3 = h0("00:00:00", 14, -7629666, false);
        this.y = textViewH3;
        textViewH3.setGravity(17);
        TextView textView2 = this.y;
        Typeface typeface = Typeface.MONOSPACE;
        textView2.setTypeface(typeface);
        linearLayoutL.addView(this.y, D(0, 4, 18));
        this.y.setVisibility(8);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setBackground(O(-15328478, r(16), -14275272));
        linearLayout5.setPadding(r(16), r(14), r(16), r(14));
        this.z = f0(linearLayout5, "↓ Download");
        this.A = f0(linearLayout5, "↑ Upload");
        linearLayoutL.addView(linearLayout5, D(0, 0, 12));
        linearLayout5.setVisibility(8);
        TextView textViewH4 = h0("", 12, -7629666, false);
        this.B = textViewH4;
        textViewH4.setGravity(17);
        this.B.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.b0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                new AlertDialog.Builder(mainActivity).setTitle("Reset data usage?").setMessage("Total download and upload will start again from zero.").setPositiveButton("Reset", new X(mainActivity, 6)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return true;
            }
        });
        linearLayoutL.addView(this.B, D(0, 0, 12));
        this.B.setVisibility(8);
        LinearLayout linearLayoutH = h(linearLayoutL, "Profile");
        TextView textViewH5 = h0("", 14, -1643021, false);
        this.C = textViewH5;
        textViewH5.setLineSpacing(r(3), 1.0f);
        linearLayoutH.addView(this.C);
        linearLayoutH.setVisibility(8);
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setGravity(16);
        linearLayout6.setPadding(r(4), 0, r(4), r(8));
        TextView textViewH6 = h0("PROFILES", 12, -15084638, true);
        this.G = textViewH6;
        textViewH6.setLetterSpacing(0.08f);
        linearLayout6.addView(this.G, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewK = K("＋  New");
        textViewK.setOnClickListener(new Y(this, 15));
        arrayList.add(textViewK);
        linearLayout6.addView(textViewK);
        linearLayoutL.addView(linearLayout6);
        LinearLayout linearLayoutL2 = l();
        this.F = linearLayoutL2;
        linearLayoutL.addView(linearLayoutL2, D(0, 0, 12));
        LinearLayout linearLayoutH2 = h(linearLayoutL, "Message");
        TextView textViewH7 = h0("", 14, -1643021, false);
        this.D = textViewH7;
        textViewH7.setLineSpacing(r(2), 1.0f);
        linearLayoutH2.addView(this.D);
        this.E = linearLayoutH2;
        linearLayoutH2.setVisibility(8);
        this.i = T(linearLayoutL);
        LinearLayout linearLayoutL3 = l();
        LinearLayout linearLayoutH3 = h(linearLayoutL3, "🔒 Locked profile");
        TextView textViewH8 = h0("", 14, -1643021, false);
        this.c = textViewH8;
        textViewH8.setLineSpacing(r(3), 1.0f);
        linearLayoutH3.addView(this.c);
        TextView textViewK2 = K("Remove profile");
        textViewK2.setTextColor(-41892);
        textViewK2.setOnClickListener(new Y(this, 20));
        linearLayoutH3.addView(textViewK2, D(0, 10, 0));
        arrayList.add(textViewK2);
        this.b = linearLayoutH3;
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setGravity(16);
        linearLayout7.setPadding(r(4), 0, 0, r(10));
        TextView textViewH9 = h0("‹", 30, -1643021, false);
        textViewH9.setPadding(r(2), 0, r(14), r(2));
        textViewH9.setOnClickListener(new Y(this, 21));
        linearLayout7.addView(textViewH9);
        TextView textViewH10 = h0("Edit profile", 18, -1643021, true);
        this.I = textViewH10;
        linearLayout7.addView(textViewH10, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewH11 = h0("Save", 14, -16373729, true);
        textViewH11.setPadding(r(22), r(9), r(22), r(9));
        textViewH11.setBackground(O(-15084638, r(18), 0));
        textViewH11.setOnClickListener(new Y(this, 22));
        arrayList.add(textViewH11);
        linearLayout7.addView(textViewH11);
        linearLayoutL3.addView(linearLayout7);
        this.H = y(h(linearLayoutL3, "Profile"), "Profile name", "", 1);
        LinearLayout linearLayoutH4 = h(linearLayoutL3, "Edge server");
        this.O = y(linearLayoutH4, "Server / bug host", "", 16);
        this.P = y(linearLayoutH4, "Port", "443", 2);
        this.U = k0(linearLayoutH4, "Bypass", "Recommended. Lets SNI and Host differ on the CDN.");
        this.Q = y(linearLayoutH4, "SNI", "", 16);
        this.R = y(linearLayoutH4, "Host", "", 16);
        this.J = linearLayoutH4;
        LinearLayout linearLayoutH5 = h(linearLayoutL3, "Edge advanced");
        this.V = k0(linearLayoutH5, "TLS", "Off = plain HTTP on port 80 (no SNI).");
        this.S = y(linearLayoutH5, "Fake SNI (TCP mode only)", "empty = off", 16);
        this.T = y(linearLayoutH5, "Fake TTL", "8", 2);
        this.K = linearLayoutH5;
        final int i4 = 4;
        this.V.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o.Z
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                MainActivity mainActivity = this.b;
                switch (i4) {
                    case 0:
                        String[] strArr = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.p();
                        break;
                    case 1:
                        String[] strArr2 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 2:
                        String[] strArr3 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 3:
                        String[] strArr4 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    default:
                        String strA = AbstractC0042v0.a(mainActivity.P);
                        if (z2 && strA.equals("80")) {
                            mainActivity.P.setText("443");
                        }
                        if (!z2 && strA.equals("443")) {
                            mainActivity.P.setText("80");
                            break;
                        }
                        break;
                }
            }
        });
        LinearLayout linearLayoutH6 = h(linearLayoutL3, "SSH server");
        linearLayoutH6.addView(h0("Mode", 12, -7629666, false), D(0, 6, 4));
        TextView textViewH12 = h0("SSH-Direct   ▾", 15, -1643021, true);
        this.d0 = textViewH12;
        textViewH12.setPadding(r(14), r(12), r(14), r(12));
        this.d0.setBackground(O(-15789029, r(10), -14275272));
        this.d0.setOnClickListener(new Y(this, 24));
        arrayList.add(this.d0);
        linearLayoutH6.addView(this.d0);
        this.W = y(linearLayoutH6, "SSH host", "", 16);
        this.X = y(linearLayoutH6, "SSH port", "22", 2);
        this.Y = y(linearLayoutH6, "Proxy host", "", 16);
        this.Z = y(linearLayoutH6, "Proxy port", "80", 2);
        Switch switchK0 = k0(linearLayoutH6, "SSL / TLS", "Wrap the connection in TLS with the SNI below.");
        this.c0 = switchK0;
        ((View) switchK0.getParent()).setVisibility(8);
        this.a0 = y(linearLayoutH6, "SNI", "", 16);
        this.b0 = y(linearLayoutH6, "Payload", "GET / HTTP/1.1[crlf]Host: [host][crlf]Upgrade: websocket[crlf][crlf]", 131072);
        TextView textViewH13 = h0("✎   Edit with payload generator", 14, -15084638, true);
        this.f0 = textViewH13;
        textViewH13.setGravity(17);
        this.f0.setPadding(r(12), r(11), r(12), r(11));
        this.f0.setBackground(O(-15789029, r(10), -14275272));
        this.f0.setOnClickListener(new Y(this, 25));
        arrayList.add(this.f0);
        linearLayoutH6.addView(this.f0, linearLayoutH6.indexOfChild(this.b0), D(0, 6, 8));
        this.b0.setSingleLine(false);
        this.b0.setMinLines(3);
        this.b0.setTypeface(typeface);
        this.b0.setTextSize(12.0f);
        TextView textViewH14 = h0("[host] [port] [host_port] [crlf] [lf] [split] [ua]", 11, -7629666, false);
        textViewH14.setTypeface(typeface);
        linearLayoutH6.addView(textViewH14);
        this.e0 = textViewH14;
        this.M = linearLayoutH6;
        LinearLayout linearLayoutH7 = h(linearLayoutL3, "V2Ray / Xray");
        TextView textViewK3 = K("Import share link");
        textViewK3.setOnClickListener(new Y(this, 26));
        arrayList.add(textViewK3);
        linearLayoutH7.addView(textViewK3, D(0, 0, 8));
        p0(linearLayoutH7, "proto", "Protocol", new String[]{"VLESS"});
        q0(linearLayoutH7, "json", "Xray outbound (JSON)", "{ \"protocol\": \"vless\", … }", 131072);
        HashMap map = this.W0;
        ((EditText) map.get("json")).setSingleLine(false);
        ((EditText) map.get("json")).setMinLines(5);
        ((EditText) map.get("json")).setTypeface(typeface);
        ((EditText) map.get("json")).setTextSize(12.0f);
        q0(linearLayoutH7, "address", "Address", "", 16);
        q0(linearLayoutH7, "port", "Port", "443", 2);
        q0(linearLayoutH7, "id", "UUID", "", 1);
        q0(linearLayoutH7, "aid", "Alter ID", "0", 2);
        p0(linearLayoutH7, "scy", "Security", m1);
        q0(linearLayoutH7, "enc", "Encryption", "none", 1);
        p0(linearLayoutH7, "flow", "Flow", l1);
        p0(linearLayoutH7, "method", "Method", n1);
        q0(linearLayoutH7, "user", "Username (optional)", "", 1);
        q0(linearLayoutH7, "pass", "Password", "", 1);
        LinearLayout linearLayoutR0 = r0(linearLayoutH7, "transport");
        TextView textViewH15 = h0("TRANSPORT", 12, -15084638, true);
        textViewH15.setLetterSpacing(0.08f);
        linearLayoutR0.addView(textViewH15, D(0, 16, 0));
        p0(linearLayoutR0, "net", "Transport", j1);
        p0(linearLayoutR0, "header", "Header type", o1);
        q0(linearLayoutR0, "host", "Host", "", 16);
        q0(linearLayoutR0, "path", "Path", "/", 16);
        q0(linearLayoutR0, "service", "Service name", "", 1);
        q0(linearLayoutR0, "mode", "Mode", "auto / packet-up / stream-up / multi", 1);
        TextView textViewH16 = h0("SECURITY", 12, -15084638, true);
        textViewH16.setLetterSpacing(0.08f);
        linearLayoutR0.addView(textViewH16, D(0, 16, 0));
        p0(linearLayoutR0, "security", "TLS", k1);
        q0(linearLayoutR0, "sni", "SNI", "", 16);
        p0(linearLayoutR0, "fp", "Fingerprint", p1);
        q0(linearLayoutR0, "alpn", "ALPN", "h2,http/1.1", 1);
        q0(linearLayoutR0, "pbk", "Public key", "", 1);
        q0(linearLayoutR0, "sid", "Short ID", "", 1);
        q0(linearLayoutR0, "spx", "SpiderX", "", 1);
        this.a1 = I(r0(linearLayoutR0, "insecure"), "Allow insecure certificate", false);
        o0();
        EditText editTextY = y(linearLayoutH7, "Share link", "vless:// vmess:// trojan:// ss://", 131072);
        this.h0 = editTextY;
        b0(editTextY, false);
        this.h0.setSingleLine(false);
        this.h0.setMinLines(3);
        this.h0.setTextSize(12.0f);
        this.i0 = h0("", 12, -7629666, false);
        this.h0.addTextChangedListener(new C0046x0(this));
        linearLayoutH7.addView(this.i0);
        this.i0.setVisibility(8);
        this.N = linearLayoutH7;
        LinearLayout linearLayoutH8 = h(linearLayoutL3, "SSH account");
        this.j0 = y(linearLayoutH8, "Username", "", 144);
        this.k0 = y(linearLayoutH8, "Password", "", 128);
        this.L = linearLayoutH8;
        TextView textViewH17 = h0("OneSSH · Edge SSH protocol", 11, -7629666, false);
        textViewH17.setGravity(17);
        linearLayoutL3.addView(textViewH17, D(0, 8, 8));
        this.j = T(linearLayoutL3);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(1);
        linearLayout8.setPadding(r(16), r(8), r(16), r(12));
        LinearLayout linearLayout9 = new LinearLayout(this);
        TextView textViewK4 = K("Copy");
        textViewK4.setOnClickListener(new Y(this, 18));
        TextView textViewK5 = K("Clear");
        textViewK5.setOnClickListener(new Y(this, 19));
        linearLayout9.addView(textViewK4);
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(r(8), 1));
        linearLayout9.addView(view);
        linearLayout9.addView(textViewK5);
        linearLayout8.addView(linearLayout9, D(0, 0, 10));
        ScrollView scrollView = new ScrollView(this);
        this.C0 = scrollView;
        scrollView.setBackground(O(-15328478, r(14), -14275272));
        TextView textViewH18 = h0("", 11, -1643021, false);
        this.B0 = textViewH18;
        textViewH18.setTypeface(typeface);
        this.B0.setTextIsSelectable(true);
        this.B0.setPadding(r(12), r(12), r(12), r(12));
        this.C0.addView(this.B0);
        linearLayout8.addView(this.C0, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.k = linearLayout8;
        LinearLayout linearLayoutL4 = l();
        linearLayoutL4.setPadding(r(16), r(4), r(16), r(28));
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setGravity(16);
        TextView textViewH19 = h0("‹", 30, -1643021, false);
        textViewH19.setPadding(r(4), 0, r(14), r(2));
        textViewH19.setOnClickListener(new Y(this, 0));
        linearLayout10.addView(textViewH19);
        linearLayout10.addView(h0("Settings", 26, -1643021, true));
        linearLayoutL4.addView(linearLayout10);
        TextView[] cloudSubtitle = new TextView[1];
        LinearLayout cloudRow = X(linearLayoutL4, R.drawable.ic_nav_config, -15084638, "Cloud", cloudSubtitle);
        cloudRow.setOnClickListener(view -> showCloudDetails());
        cloudSubtitle[0].setText("View imported server details");
        this.cloudRow = cloudRow;
        updateCloudRow(this.a);
        this.l0 = new EditText(this);
        this.m0 = new EditText(this);
        this.n0 = new EditText(this);
        this.o0 = new EditText(this);
        this.r0 = new EditText(this);
        LinearLayout linearLayoutV = V(linearLayoutL4, "Connection");
        TextView[] textViewArr2 = new TextView[1];
        LinearLayout linearLayoutX = X(linearLayoutV, R.drawable.ic_set_vpn, -15084638, "VPN mode", textViewArr2);
        this.H0 = textViewArr2[0];
        Switch r2 = new Switch(this);
        this.y0 = r2;
        linearLayoutX.addView(r2);
        arrayList.add(this.y0);
        final int i5 = 1;
        this.y0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o.Z
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                MainActivity mainActivity = this.b;
                switch (i5) {
                    case 0:
                        String[] strArr = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.p();
                        break;
                    case 1:
                        String[] strArr2 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 2:
                        String[] strArr3 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 3:
                        String[] strArr4 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    default:
                        String strA = AbstractC0042v0.a(mainActivity.P);
                        if (z2 && strA.equals("80")) {
                            mainActivity.P.setText("443");
                        }
                        if (!z2 && strA.equals("443")) {
                            mainActivity.P.setText("80");
                            break;
                        }
                        break;
                }
            }
        });
        linearLayoutX.setOnClickListener(new Y(this, 7));
        LinearLayout linearLayoutX2 = X(linearLayoutV, R.drawable.ic_set_call, -13315175, "Calls & UDP", textViewArr2);
        this.v0 = textViewArr2[0];
        Switch r3 = new Switch(this);
        this.p0 = r3;
        linearLayoutX2.addView(r3);
        arrayList.add(this.p0);
        final int i6 = 2;
        this.p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o.Z
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                MainActivity mainActivity = this.b;
                switch (i6) {
                    case 0:
                        String[] strArr = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.p();
                        break;
                    case 1:
                        String[] strArr2 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 2:
                        String[] strArr3 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 3:
                        String[] strArr4 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    default:
                        String strA = AbstractC0042v0.a(mainActivity.P);
                        if (z2 && strA.equals("80")) {
                            mainActivity.P.setText("443");
                        }
                        if (!z2 && strA.equals("443")) {
                            mainActivity.P.setText("80");
                            break;
                        }
                        break;
                }
            }
        });
        linearLayoutX2.setOnClickListener(new Y(this, 8));
        LinearLayout linearLayoutX3 = X(linearLayoutV, R.drawable.ic_set_port, -13315175, "UDPGW port", null);
        this.x0 = linearLayoutX3;
        TextView textViewH20 = h0("7300", 14, -7629666, false);
        this.w0 = textViewH20;
        textViewH20.setTypeface(typeface);
        linearLayoutX3.addView(this.w0);
        linearLayoutX3.addView(i());
        linearLayoutX3.setOnClickListener(new Y(this, 9));
        LinearLayout linearLayoutX4 = X(linearLayoutV, R.drawable.ic_set_ping, -20448, "Auto ping", textViewArr2);
        this.s0 = textViewArr2[0];
        Switch r4 = new Switch(this);
        this.q0 = r4;
        linearLayoutX4.addView(r4);
        arrayList.add(this.q0);
        final int i7 = 3;
        this.q0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o.Z
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                MainActivity mainActivity = this.b;
                switch (i7) {
                    case 0:
                        String[] strArr = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.p();
                        break;
                    case 1:
                        String[] strArr2 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 2:
                        String[] strArr3 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 3:
                        String[] strArr4 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    default:
                        String strA = AbstractC0042v0.a(mainActivity.P);
                        if (z2 && strA.equals("80")) {
                            mainActivity.P.setText("443");
                        }
                        if (!z2 && strA.equals("443")) {
                            mainActivity.P.setText("80");
                            break;
                        }
                        break;
                }
            }
        });
        linearLayoutX4.setOnClickListener(new Y(this, 11));
        LinearLayout linearLayoutX5 = X(linearLayoutV, R.drawable.ic_set_port, -20448, "Ping interval", null);
        this.u0 = linearLayoutX5;
        TextView textViewH21 = h0("10 s", 14, -7629666, false);
        this.t0 = textViewH21;
        linearLayoutX5.addView(textViewH21);
        linearLayoutX5.addView(i());
        linearLayoutX5.setOnClickListener(new Y(this, 12));
        LinearLayout linearLayoutX6 = X(linearLayoutV, R.drawable.ic_set_apps, -15084638, "Excluded apps", null);
        TextView textViewH22 = h0("None", 14, -7629666, false);
        this.I0 = textViewH22;
        linearLayoutX6.addView(textViewH22);
        linearLayoutX6.addView(i());
        linearLayoutX6.setOnClickListener(new Y(this, 13));
        LinearLayout linearLayoutX7 = X(linearLayoutV, R.drawable.ic_set_port, -15084638, "SOCKS5 port", null);
        TextView textViewH23 = h0("1080", 14, -7629666, false);
        this.J0 = textViewH23;
        textViewH23.setTypeface(typeface);
        linearLayoutX7.addView(this.J0);
        linearLayoutX7.addView(i());
        linearLayoutX7.setOnClickListener(new Y(this, 1));
        LinearLayout linearLayoutX8 = X(linearLayoutV, R.drawable.ic_set_globe, -15084638, "HTTP proxy port", null);
        TextView textViewH24 = h0("8080", 14, -7629666, false);
        this.K0 = textViewH24;
        textViewH24.setTypeface(typeface);
        linearLayoutX8.addView(this.K0);
        linearLayoutX8.addView(i());
        linearLayoutX8.setOnClickListener(new Y(this, 2));
        linearLayoutL4.addView(h0("Settings apply to every profile and are never exported.", 12, -10787211, false), D(18, 8, 0));
        LinearLayout linearLayoutV2 = V(linearLayoutL4, "Sharing");
        LinearLayout linearLayoutX9 = X(linearLayoutV2, R.drawable.ic_set_hotspot, -11622145, "Hotspot sharing", textViewArr2);
        final int i8 = 0;
        this.A0 = textViewArr2[0];
        Switch r5 = new Switch(this);
        this.z0 = r5;
        linearLayoutX9.addView(r5);
        arrayList.add(this.z0);
        this.z0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o.Z
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                MainActivity mainActivity = this.b;
                switch (i8) {
                    case 0:
                        String[] strArr = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.p();
                        break;
                    case 1:
                        String[] strArr2 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 2:
                        String[] strArr3 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    case 3:
                        String[] strArr4 = MainActivity.e1;
                        mainActivity.S();
                        mainActivity.N();
                        break;
                    default:
                        String strA = AbstractC0042v0.a(mainActivity.P);
                        if (z2 && strA.equals("80")) {
                            mainActivity.P.setText("443");
                        }
                        if (!z2 && strA.equals("443")) {
                            mainActivity.P.setText("80");
                            break;
                        }
                        break;
                }
            }
        });
        linearLayoutX9.setOnClickListener(new Y(this, 3));
        LinearLayout linearLayoutL5 = l();
        linearLayoutL5.setPadding(r(68), 0, r(16), r(14));
        LinearLayout linearLayout11 = new LinearLayout(this);
        linearLayout11.setGravity(16);
        linearLayout11.setBackground(O(-15853018, r(12), -14797488));
        linearLayout11.setPadding(r(14), r(10), r(6), r(10));
        TextView textViewH25 = h0("", 15, -7420417, true);
        this.L0 = textViewH25;
        textViewH25.setTypeface(Typeface.create(typeface, 1));
        linearLayout11.addView(this.L0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageViewX4 = x(R.drawable.ic_copy);
        imageViewX4.setColorFilter(-7420417);
        linearLayout11.addView(imageViewX4);
        linearLayout11.setOnClickListener(new Y(this, 4));
        linearLayoutL5.addView(linearLayout11);
        linearLayoutL5.addView(h0("On the other device: join your hotspot, then set Wi-Fi → Proxy → Manual to this address. Reconnect OneSSH after turning sharing on.", 12, -7629666, false), D(0, 8, 0));
        linearLayoutV2.addView(linearLayoutL5);
        this.M0 = linearLayoutL5;
        LinearLayout linearLayoutX10 = X(V(linearLayoutL4, "Device"), R.drawable.ic_set_chip, -4748289, "Hardware ID", textViewArr2);
        TextView textView3 = textViewArr2[0];
        this.d = textView3;
        textView3.setText(L.b(this));
        this.d.setTextColor(-2966273);
        this.d.setTypeface(Typeface.create(typeface, 1));
        this.d.setLetterSpacing(0.04f);
        ImageView imageViewX5 = x(R.drawable.ic_copy);
        imageViewX5.setColorFilter(-4748289);
        linearLayoutX10.addView(imageViewX5);
        View.OnClickListener y = new Y(this, 5);
        linearLayoutX10.setOnClickListener(y);
        imageViewX5.setOnClickListener(y);
        linearLayoutL4.addView(h0("Send it to your provider to receive a config locked to this phone.", 12, -10787211, false), D(18, 8, 0));
        LinearLayout linearLayoutV3 = V(linearLayoutL4, "About");
        LinearLayout linearLayoutX11 = X(linearLayoutV3, R.drawable.ic_set_info, -6642510, "Version", null);
        try {
            z = false;
            try {
                str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            } catch (Exception unused) {
                str = "—";
            }
        } catch (Exception unused2) {
            z = false;
        }
        linearLayoutX11.addView(h0(str, 14, -7629666, z));
        LinearLayout linearLayoutX12 = X(linearLayoutV3, R.drawable.ic_set_update, -15084638, "Check for updates", null);
        linearLayoutX12.addView(i());
        linearLayoutX12.setOnClickListener(new Y(this, 6));
        boolean zA = AbstractC0045x.a(this);
        X(linearLayoutV3, R.drawable.ic_set_verified, zA ? -15084638 : -38037, "App integrity", null).addView(h0(zA ? "Verified" : "Modified", 14, zA ? -15084638 : -38037, true));
        TextView textViewH26 = h0("OneSSH Pro", 13, -10787211, true);
        textViewH26.setGravity(17);
        linearLayoutL4.addView(textViewH26, D(0, 30, 0));
        TextView textViewH27 = h0("Fast · Private · Secure", 11, -11905950, false);
        textViewH27.setGravity(17);
        linearLayoutL4.addView(textViewH27, D(0, 2, 0));
        this.l = T(linearLayoutL4);
        LinearLayout linearLayoutL6 = l();
        linearLayoutL6.setPadding(r(16), r(8), r(16), r(16));
        this.P0 = new O0(this, -11622145);
        this.Q0 = new O0(this, -15084638);
        TextView[] textViewArrV = v(linearLayoutL6, "↑ Upload", this.P0);
        this.R0 = textViewArrV[0];
        this.T0 = textViewArrV[1];
        TextView[] textViewArrV2 = v(linearLayoutL6, "↓ Download", this.Q0);
        this.S0 = textViewArrV2[0];
        this.U0 = textViewArrV2[1];
        LinearLayout linearLayoutH9 = h(linearLayoutL6, "Usage");
        TextView textViewH28 = h0("", 14, -1643021, false);
        this.G0 = textViewH28;
        textViewH28.setTypeface(Typeface.MONOSPACE);
        this.G0.setLineSpacing(r(3), 1.0f);
        linearLayoutH9.addView(this.G0);
        TextView textViewH29 = h0("", 12, -7629666, false);
        this.V0 = textViewH29;
        linearLayoutH9.addView(textViewH29, D(0, 8, 0));
        View viewK = K("Reset totals");
        viewK.setOnClickListener(new Y(this, 17));
        linearLayoutH9.addView(viewK, D(0, 10, 0));
        linearLayoutH9.setVisibility(8);
        this.m = T(linearLayoutL6);
        frameLayout.addView(this.i);
        frameLayout.addView(this.j);
        frameLayout.addView(this.k);
        frameLayout.addView(this.l);
        frameLayout.addView(this.m);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout12 = new LinearLayout(this);
        linearLayout12.setBackgroundColor(-15328478);
        linearLayout12.setPadding(0, r(6), 0, r(6));
        this.n = E(R.drawable.ic_nav_home, "Home", 0);
        this.f0o = E(R.drawable.ic_nav_config, "Config", 1);
        this.p = E(R.drawable.ic_nav_logs, "Logs", 2);
        this.q = E(R.drawable.ic_settings, "Settings", 3);
        TextView textViewE = E(R.drawable.ic_nav_stats, "Stats", 4);
        this.r = textViewE;
        int i9 = 0;
        TextView[] textViewArr3 = {this.n, this.f0o, textViewE, this.p};
        int i10 = 0;
        while (i10 < 4) {
            linearLayout12.addView(textViewArr3[i10], new LinearLayout.LayoutParams(i9, -2, 1.0f));
            i10++;
            i9 = 0;
        }
        linearLayout.addView(linearLayout12);
        FrameLayout frameLayout3 = new FrameLayout(this);
        this.c1 = frameLayout3;
        frameLayout3.addView(linearLayout);
        setContentView(this.c1);
        B();
        u(AbstractC0022l.p(this));
        w(getIntent());
        d0(0);
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        w(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        stopConnectionPulse();
        ArrayDeque arrayDeque = Z0.a;
        synchronized (Z0.class) {
            Z0.b.remove(this);
        }
        this.e.removeCallbacks(this.F0);
        S();
        Q();
    }

    @Override // android.app.Activity
    public final void onResume() {
        AlertDialog alertDialog;
        int i = 0;
        super.onResume();
        if (!AbstractC0045x.a(this)) {
            g0();
        }
        if (h1.d == null || (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls())) {
            JSONObject jSONObject = h1.c;
            if (jSONObject != null && h1.e(this) < jSONObject.optLong("minVersion", 0L) && ((alertDialog = h1.e) == null || !alertDialog.isShowing())) {
                h1.h(this, jSONObject, true);
            }
        } else {
            File file = h1.d;
            h1.d = null;
            h1.d(this, file);
        }
        AbstractC0024m.e(this);
        Intent intent = getIntent();
        boolean z = intent != null && intent.getBooleanExtra("onessh_update", false);
        if (intent != null) {
            intent.removeExtra("onessh_update");
            intent.removeExtra("onessh_notice");
        }
        this.e.postDelayed(new U(this, z, i), 1200L);
        ArrayDeque arrayDeque = Z0.a;
        synchronized (Z0.class) {
            Z0.b.add(this);
        }
        this.B0.setText("");
        String[] strArrSplit = Z0.a().split("\n");
        int length = strArrSplit.length;
        while (i < length) {
            String str = strArrSplit[i];
            if (!str.isEmpty()) {
                c(str);
            }
            i++;
        }
        e(Z0.c);
        if ("stopped".equals(Z0.c)) {
            u(AbstractC0022l.p(this));
        }
        this.D0 = K0.G.get();
        this.E0 = K0.H.get();
        restoreTrafficHistory();
        this.e.post(this.F0);
    }

    public final void p() {
        String str;
        if (this.A0 == null) {
            return;
        }
        boolean zIsChecked = this.z0.isChecked();
        ArrayList arrayListO = AbstractC0022l.o();
        String str2 = arrayListO.isEmpty() ? null : (String) arrayListO.get(0);
        TextView textView = this.A0;
        if (zIsChecked) {
            str = str2 == null ? "On · turn on your hotspot" : "On · devices on your hotspot can connect";
        } else {
            str = "Off · only this phone uses the tunnel";
        }
        textView.setText(str);
        LinearLayout linearLayout = this.M0;
        if (linearLayout != null) {
            linearLayout.setVisibility(zIsChecked ? 0 : 8);
        }
        TextView textView2 = this.L0;
        if (textView2 != null) {
            StringBuilder sb = new StringBuilder();
            if (str2 == null) {
                str2 = "—";
            }
            sb.append(str2);
            sb.append(" : ");
            sb.append(G(this.n0, 8080));
            textView2.setText(sb.toString());
        }
    }

    public final void p0(LinearLayout linearLayout, String str, String str2, String[] strArr) {
        LinearLayout linearLayoutR0 = r0(linearLayout, str);
        linearLayoutR0.addView(h0(str2, 12, -7629666, false), D(0, 6, 4));
        TextView textViewH0 = h0(strArr[0] + "   ▾", 15, -1643021, false);
        textViewH0.setPadding(r(14), r(12), r(14), r(12));
        textViewH0.setBackground(O(-15789029, r(10), -14275272));
        textViewH0.setOnClickListener(new ViewOnClickListenerC0023l0(this, strArr, str, str2, 1));
        this.g.add(textViewH0);
        linearLayoutR0.addView(textViewH0);
        this.Y0.put(str, textViewH0);
        this.X0.put(str, "proto".equals(str) ? "vless" : strArr[0]);
    }

    public final void q() {
        String str;
        String strA = AbstractC0042v0.a(this.h0);
        if (strA.isEmpty()) {
            this.i0.setText("Paste a link, or use Import.");
            return;
        }
        try {
            j1 j1VarG = j1.g(strA);
            TextView textView = this.i0;
            StringBuilder sb = new StringBuilder();
            sb.append(j1VarG.a.toUpperCase(Locale.ROOT));
            sb.append(" · ");
            sb.append(j1VarG.b);
            sb.append(":");
            sb.append(j1VarG.d);
            if (j1VarG.c.isEmpty()) {
                str = "";
            } else {
                str = " · " + j1VarG.c;
            }
            sb.append(str);
            textView.setText(sb.toString());
            this.i0.setTextColor(-15084638);
        } catch (Exception e) {
            this.i0.setText("Not a valid link: " + e.getMessage());
            this.i0.setTextColor(-41892);
        }
    }

    public final void q0(LinearLayout linearLayout, String str, String str2, String str3, int i) {
        EditText editTextY = y(r0(linearLayout, str), str2, str3, i);
        ArrayList arrayList = this.g;
        arrayList.remove(editTextY);
        arrayList.add(editTextY);
        this.W0.put(str, editTextY);
    }

    public final int r(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public final LinearLayout r0(LinearLayout linearLayout, String str) {
        LinearLayout linearLayoutL = l();
        linearLayout.addView(linearLayoutL);
        this.Z0.put(str, linearLayoutL);
        return linearLayoutL;
    }

    public final void s(String str, String str2, EditText editText, boolean z) {
        if (a0()) {
            return;
        }
        LinearLayout linearLayoutL = l();
        linearLayoutL.setPadding(r(22), r(6), r(22), 0);
        linearLayoutL.addView(h0(str2, 13, -7629666, false), D(0, 0, 10));
        EditText editText2 = new EditText(this);
        editText2.setText(editText.getText());
        editText2.setTextColor(-1643021);
        editText2.setInputType(z ? 2 : 655361);
        editText2.setSingleLine(z);
        editText2.setSelection(editText2.getText().length());
        linearLayoutL.addView(editText2);
        new AlertDialog.Builder(this).setTitle(str).setView(linearLayoutL).setPositiveButton("Save", new DialogInterfaceOnClickListenerC0015h0(this, editText, editText2, 0)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    public final void s0(String str, boolean z) {
        View view = (View) this.Z0.get(str);
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final void t() {
        int i = 0;
        if (this.a.j) {
            i0("Locked profiles can't be shared");
        } else {
            new AlertDialog.Builder(this).setTitle("Share").setItems(new CharSequence[]{"Export profile (file / cloud link)", "Profile link (open)"}, new X(this, i)).show();
        }
    }

    public final void u(A0 a0) {
        this.a = a0;
        updateCloudRow(a0);
        StringBuilder sb = new StringBuilder();
        if (!a0.b.isEmpty()) {
            sb.append(a0.b);
            sb.append('\n');
        }
        sb.append("Protocol: ");
        sb.append(AbstractC0024m.c(a0.a));
        sb.append("\nExpires: ");
        sb.append(a0.l > 0 ? new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.US).format(new Date(a0.l * 1000)) : "never");
        if (!a0.q.isEmpty()) {
            sb.append("\nCloud: verified ✓");
        }
        this.c.setText(sb.toString());
        int i = 0;
        if (this.E != null) {
            String str = "";
            String strTrim = str;
            if (a0.j) {
                String str2 = a0.p;
                strTrim = str;
                if (str2 != null) {
                    char[] cArr = L.a;
                    strTrim = str2.replaceAll("(?is)<(script|style|iframe|object|embed)[^>]*>.*?</\\1\\s*>", "").replaceAll("(?i)\\son\\w+\\s*=\\s*(\"[^\"]*\"|'[^']*'|[^\\s>]+)", "").replaceAll("(?i)javascript:", "").trim();
                }
            }
            if (strTrim.isEmpty()) {
                this.E.setVisibility(8);
            } else {
                TextView textView = this.D;
                CharSequence charSequenceFromHtml = strTrim;
                if (Build.VERSION.SDK_INT >= 24) {
                    charSequenceFromHtml = Html.fromHtml(strTrim, 0);
                }
                textView.setText(charSequenceFromHtml);
                this.E.setVisibility(0);
            }
        }
        this.H.setText(a0.b);
        this.H.setEnabled(!a0.j);
        this.O.setText(a0.s);
        this.V.setChecked(a0.u);
        this.P.setText(String.valueOf(a0.t));
        this.U.setChecked(a0.C);
        this.Q.setText(a0.v);
        this.R.setText(a0.w);
        this.S.setText(a0.A);
        this.T.setText(String.valueOf(a0.B));
        this.W.setText(a0.c);
        this.X.setText(String.valueOf(a0.d));
        this.Y.setText(a0.e);
        this.Z.setText(String.valueOf(a0.f));
        this.c0.setChecked(a0.h);
        this.a0.setText(a0.i);
        this.b0.setText(a0.g);
        String str3 = a0.e;
        int i2 = (str3 == null || str3.trim().isEmpty()) ? 0 : 1;
        String str4 = a0.g;
        int i3 = i2 | ((str4 == null || str4.trim().isEmpty()) ? 0 : 2) | (a0.h ? 4 : 0);
        for (int i4 = 0; i4 < 8; i4++) {
            if (f1[i4] == i3) {
                i = i4;
                break;
            }
        }
        Y(i);
        this.h0.setText(a0.r);
        C(AbstractC0022l.x(a0.r));
        this.j0.setText(a0.G);
        this.k0.setText(a0.H);
        String str5 = a0.a;
        if (str5 == null) {
            str5 = "edge";
        }
        W(str5);
        q();
    }

    public final TextView[] v(LinearLayout linearLayout, String str, O0 o0) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(O(-15328478, r(16), -14275272));
        linearLayout2.setPadding(r(16), r(12), r(16), r(14));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setGravity(16);
        LinearLayout linearLayoutL = l();
        linearLayoutL.addView(h0(str, 15, -1643021, true));
        TextView textViewH0 = h0("0 B/s", 12, -7629666, false);
        linearLayoutL.addView(textViewH0);
        linearLayout3.addView(linearLayoutL, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewH1 = h0("0 B", 16, -1643021, true);
        textViewH1.setTypeface(Typeface.MONOSPACE);
        linearLayout3.addView(textViewH1);
        linearLayout2.addView(linearLayout3);
        linearLayout2.addView(o0, new LinearLayout.LayoutParams(-1, r(110)));
        ((LinearLayout.LayoutParams) o0.getLayoutParams()).setMargins(0, r(10), 0, 0);
        linearLayout.addView(linearLayout2, D(0, 0, 12));
        return new TextView[]{textViewH1, textViewH0};
    }

    public final void w(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        String scheme = data.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme)) {
            d(data.toString());
            return;
        }
        try {
            d(L.j(this, data));
        } catch (Exception unused) {
            i0("Could not read the file");
        }
    }

    public final ImageView x(int i) {
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(i);
        imageView.setColorFilter(-1643021);
        imageView.setPadding(r(8), r(4), r(8), r(4));
        return imageView;
    }

    public final EditText y(LinearLayout linearLayout, String str, String str2, int i) {
        linearLayout.addView(h0(str, 12, -7629666, false), D(0, 6, 4));
        EditText editText = new EditText(this);
        editText.setSingleLine(true);
        if (i != 2) {
            i = i == 131072 ? 655361 : i | 524289;
        }
        editText.setInputType(i);
        editText.setHint(str2);
        editText.setTextColor(-1643021);
        editText.setHintTextColor(-11840157);
        editText.setTextSize(15.0f);
        editText.setBackground(O(-15789029, r(10), -14275272));
        editText.setPadding(r(12), r(10), r(12), r(10));
        linearLayout.addView(editText, D(0, 0, 4));
        this.g.add(editText);
        return editText;
    }

    public final boolean z() {
        return this.O0 || AbstractC0022l.a(this).isEmpty();
    }
}
