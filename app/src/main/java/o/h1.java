package o;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile boolean b;
    public static volatile JSONObject c;
    public static File d;
    public static AlertDialog e;

    public static void a(final Activity activity, final boolean z, final boolean z2) {
        if (b) {
            return;
        }
        final SharedPreferences sharedPreferences = activity.getSharedPreferences("onessh_update", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || z2 || c != null || jCurrentTimeMillis - sharedPreferences.getLong("checked", 0L) >= 120000) {
            b = true;
            if (z) {
                a.post(new RunnableC0004c(activity, "Checking for updates…", 7));
            }
            new Thread(new Runnable() { // from class: o.g1
                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject;
                    Activity activity2 = activity;
                    SharedPreferences sharedPreferences2 = sharedPreferences;
                    boolean z3 = z;
                    boolean z4 = z2;
                    try {
                        jSONObject = new JSONObject(new String(h1.c(activity2, "https://cloud.onessh.net/api/update"), "UTF-8"));
                        try {
                            sharedPreferences2.edit().putLong("checked", System.currentTimeMillis()).apply();
                        } catch (Exception unused) {
                            if (z3) {
                                h1.a.post(new RunnableC0004c(activity2, "Couldn't reach the update server", 7));
                            }
                        }
                    } catch (Exception unused2) {
                        jSONObject = null;
                    }
                    boolean z5 = false;
                    h1.b = false;
                    if (jSONObject == null) {
                        return;
                    }
                    long jE = h1.e(activity2);
                    long jOptLong = jSONObject.optLong("versionCode", 0L);
                    boolean z6 = jOptLong > jE;
                    if (z6 && jE < jSONObject.optLong("minVersion", 0L)) {
                        z5 = true;
                    }
                    h1.c = z5 ? jSONObject : null;
                    if (!z6) {
                        if (z3) {
                            h1.a.post(new RunnableC0004c(activity2, "You have the latest version", 7));
                            return;
                        }
                        return;
                    }
                    if (!z3 && !z4 && !z5) {
                        if (sharedPreferences2.getLong("later_" + jOptLong, 0L) > System.currentTimeMillis()) {
                            return;
                        }
                    }
                    h1.a.post(new A(activity2, jSONObject, z5, 2));
                }
            }, "onessh-update").start();
        }
    }

    public static void b(Activity activity, JSONObject jSONObject) {
        float f = activity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(activity);
        int i = 1;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(j(f, 24), j(f, 22), j(f, 24), j(f, 18));
        linearLayout.addView(f(activity, "Downloading OneSSH " + jSONObject.optString("versionName", ""), 17, -1643021, true));
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        progressBar.setMax(1000);
        linearLayout.addView(progressBar, g(j(f, 16)));
        TextView textViewF = f(activity, "Starting…", 13, -7629666, false);
        textViewF.setTypeface(Typeface.MONOSPACE);
        linearLayout.addView(textViewF, g(j(f, 6)));
        boolean[] zArr = {false};
        boolean z = c != null;
        AlertDialog.Builder cancelable = new AlertDialog.Builder(activity).setView(linearLayout).setCancelable(false);
        if (!z) {
            cancelable.setNegativeButton("Cancel", new f1(zArr, i));
        }
        AlertDialog alertDialogShow = cancelable.show();
        e = alertDialogShow;
        new Thread(new d1(activity, jSONObject, zArr, progressBar, textViewF, alertDialogShow, z), "onessh-update-dl").start();
    }

    public static byte[] c(Context context, String str) throws IOException {
        InputStream inputStream = i(context, str).getInputStream();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0 || byteArrayOutputStream.size() >= 65536) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            inputStream.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void d(Activity activity, File file) {
        Uri uriFromFile;
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = Uri.parse("content://" + activity.getPackageName() + ".update/OneSSH.apk");
        } else {
            uriFromFile = Uri.fromFile(file);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        try {
            activity.startActivity(intent);
        } catch (Exception e2) {
            a.post(new RunnableC0004c(activity, "Couldn't open the installer: " + e2.getMessage(), 7));
        }
    }

    public static long e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static TextView f(Context context, String str, int i, int i2, boolean z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textView.setGravity(8388611);
        return textView;
    }

    public static LinearLayout.LayoutParams g(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    public static void h(Activity activity, JSONObject jSONObject, boolean z) {
        int i = 1;
        if (activity.isFinishing()) {
            return;
        }
        AlertDialog alertDialog = e;
        if (alertDialog != null && alertDialog.isShowing()) {
            e.dismiss();
        }
        float f = activity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(j(f, 24), j(f, 22), j(f, 24), j(f, 8));
        TextView textViewF = f(activity, z ? "REQUIRED UPDATE" : "UPDATE AVAILABLE", 11, z ? -20448 : -15084638, true);
        textViewF.setLetterSpacing(0.14f);
        linearLayout.addView(textViewF);
        linearLayout.addView(f(activity, "OneSSH " + jSONObject.optString("versionName", ""), 24, -1643021, true), g(j(f, 6)));
        long jOptLong = jSONObject.optLong("size", 0L);
        StringBuilder sb = new StringBuilder();
        sb.append(jOptLong > 0 ? String.format(Locale.ROOT, "%.1f MB", Double.valueOf(jOptLong / 1000000.0d)) : "");
        sb.append(jSONObject.optString("date").isEmpty() ? "" : "  ·  " + jSONObject.optString("date"));
        linearLayout.addView(f(activity, sb.toString(), 13, -7629666, false), g(j(f, 2)));
        String strTrim = jSONObject.optString("notes", "").trim();
        if (!strTrim.isEmpty()) {
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-15789029);
            gradientDrawable.setCornerRadius(j(f, 14));
            gradientDrawable.setStroke(1, -14275272);
            linearLayout2.setBackground(gradientDrawable);
            linearLayout2.setPadding(j(f, 16), j(f, 12), j(f, 16), j(f, 12));
            linearLayout2.addView(f(activity, "What's new", 12, -7629666, true));
            StringBuilder sb2 = new StringBuilder();
            for (String str : strTrim.split("\\\\n|\n")) {
                String strTrim2 = str.trim();
                if (!strTrim2.isEmpty()) {
                    if (sb2.length() > 0) {
                        sb2.append('\n');
                    }
                    if (Character.isLetterOrDigit(strTrim2.codePointAt(0)) && Character.isLetterOrDigit(strTrim2.codePointBefore(strTrim2.length()))) {
                        strTrim2 = "•  ".concat(strTrim2);
                    }
                    sb2.append(strTrim2);
                }
            }
            TextView textViewF2 = f(activity, sb2.toString(), 14, -1643021, false);
            textViewF2.setLineSpacing(j(f, 4), 1.0f);
            linearLayout2.addView(textViewF2, g(j(f, 6)));
            ScrollView scrollView = new ScrollView(activity);
            scrollView.addView(linearLayout2);
            linearLayout.addView(scrollView, g(j(f, 16)));
        }
        if (z) {
            linearLayout.addView(f(activity, "This version is required to keep using OneSSH.", 13, -20448, false), g(j(f, 14)));
        }
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setView(linearLayout).setPositiveButton("Update now", new e1(activity, jSONObject, i));
        if (!z) {
            positiveButton.setNegativeButton("Later", new e1(activity, jSONObject, 2));
        }
        AlertDialog alertDialogShow = positiveButton.setCancelable(!z).show();
        e = alertDialogShow;
        alertDialogShow.getButton(-1).setTextColor(-15084638);
    }

    public static HttpURLConnection i(Context context, String str) {
        IOException iOException = null;
        for (Proxy proxy : k(context)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection(proxy);
                httpURLConnection.setConnectTimeout(proxy == Proxy.NO_PROXY ? 6000 : 15000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setRequestProperty("User-Agent", "OneSSH/" + e(context));
                httpURLConnection.setInstanceFollowRedirects(true);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    return httpURLConnection;
                }
                httpURLConnection.disconnect();
                iOException = new IOException("HTTP " + responseCode);
            } catch (IOException e2) {
                if (iOException == null) {
                    iOException = e2;
                }
            }
        }
        if (iOException != null) {
            throw iOException;
        }
        throw new IOException("no route");
    }

    public static int j(float f, int i) {
        return Math.round(i * f);
    }

    public static ArrayList k(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Proxy.NO_PROXY);
        if ("connected".equals(Z0.c)) {
            A0 a0 = new A0();
            AbstractC0022l.d(context, a0);
            if (a0.O > 0) {
                arrayList.add(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", a0.O)));
            }
            if (a0.K > 0) {
                arrayList.add(new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", a0.K)));
            }
        }
        return arrayList;
    }
}
