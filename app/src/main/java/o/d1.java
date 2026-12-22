package o;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ AlertDialog e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ d1(Activity activity, JSONObject jSONObject, boolean[] zArr, ProgressBar progressBar, TextView textView, AlertDialog alertDialog, boolean z) {
        this.b = activity;
        this.c = jSONObject;
        this.d = zArr;
        this.g = progressBar;
        this.h = textView;
        this.e = alertDialog;
        this.f = z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011c */
    /* JADX WARN: Code duplicated, block: B:73:0x013d */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x013d, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        AlertDialog.Builder cancelable;
        Exception e;
        char c;
        String str;
        long contentLengthLong;
        Throwable th;
        Object obj = this.h;
        Object obj2 = this.g;
        int i = 0;
        switch (this.a) {
            case 0:
                AlertDialog alertDialog = this.e;
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                File file = (File) obj2;
                if (this.d[0]) {
                    file.delete();
                    return;
                }
                String str2 = (String) obj;
                Activity activity = this.b;
                if (str2 != null) {
                    file.delete();
                    AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle("Update").setMessage(str2).setPositiveButton("Retry", new e1(activity, this.c, 0));
                    boolean z = this.f;
                    cancelable = positiveButton.setNegativeButton(z ? null : "Close", (DialogInterface.OnClickListener) null).setCancelable(!z);
                } else if (Build.VERSION.SDK_INT < 26 || activity.getPackageManager().canRequestPackageInstalls()) {
                    h1.d(activity, file);
                    return;
                } else {
                    h1.d = file;
                    cancelable = new AlertDialog.Builder(activity).setTitle("Allow installing").setMessage("To install the update, allow OneSSH to install apps on the next screen, then come back.").setPositiveButton("Open settings", new f1(activity, 0)).setCancelable(false);
                }
                cancelable.show();
                return;
            default:
                JSONObject jSONObject = this.c;
                boolean[] zArr = this.d;
                final ProgressBar progressBar = (ProgressBar) obj2;
                final TextView textView = (TextView) obj;
                Handler handler = h1.a;
                int i2 = Build.VERSION.SDK_INT;
                Activity activity2 = this.b;
                File file2 = i2 >= 24 ? new File(activity2.getCacheDir(), "update") : activity2.getExternalFilesDir("update");
                if (file2 == null) {
                    file2 = new File(activity2.getCacheDir(), "update");
                }
                file2.mkdirs();
                File file3 = new File(file2, "OneSSH.apk");
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    HttpURLConnection httpURLConnectionI = h1.i(activity2, jSONObject.getString("url"));
                    final long j = 0;
                    if (httpURLConnectionI.getContentLengthLong() > 0) {
                        try {
                            contentLengthLong = httpURLConnectionI.getContentLengthLong();
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            c = 0;
                            if (zArr[c]) {
                                str = null;
                            } else {
                                str = "Download failed: " + e.getMessage();
                            }
                        }
                    } else {
                        contentLengthLong = jSONObject.optLong("size", 0L);
                    }
                    final long j2 = contentLengthLong;
                    InputStream inputStream = httpURLConnectionI.getInputStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            byte[] bArr = new byte[65536];
                            long j3 = 0;
                            while (true) {
                                int i3 = inputStream.read(bArr);
                                if (i3 > 0) {
                                    try {
                                        if (zArr[i]) {
                                            fileOutputStream = fileOutputStream;
                                            throw new IOException("cancelled");
                                        }
                                        fileOutputStream.write(bArr, i, i3);
                                        messageDigest.update(bArr, i, i3);
                                        j += (long) i3;
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (jCurrentTimeMillis - j3 > 150) {
                                            handler.post(new Runnable() { // from class: o.c1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    long j4 = j2;
                                                    long j5 = j;
                                                    if (j4 > 0) {
                                                        progressBar.setProgress((int) ((1000 * j5) / j4));
                                                    }
                                                    textView.setText(String.format(Locale.ROOT, "%.1f / %.1f MB", Double.valueOf(j5 / 1000000.0d), Double.valueOf(j4 / 1000000.0d)));
                                                }
                                            });
                                            j3 = jCurrentTimeMillis;
                                        }
                                        bArr = bArr;
                                        fileOutputStream = fileOutputStream;
                                        i = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } else {
                                    fileOutputStream.close();
                                    inputStream.close();
                                    String strOptString = jSONObject.optString("sha256", "");
                                    StringBuilder sb = new StringBuilder();
                                    for (byte b : messageDigest.digest()) {
                                        sb.append(String.format("%02x", Byte.valueOf(b)));
                                    }
                                    if (strOptString.isEmpty() || strOptString.equalsIgnoreCase(sb.toString())) {
                                        str = null;
                                    } else {
                                        str = "The download was damaged. Please try again.";
                                    }
                                }
                                Throwable th3 = th;
                                try {
                                    fileOutputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileOutputStream = fileOutputStream;
                        }
                    } catch (Throwable th6) {
                        if (inputStream == null) {
                            throw th6;
                        }
                        try {
                            inputStream.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    c = 0;
                    if (zArr[c]) {
                        str = null;
                    } else {
                        str = "Download failed: " + e.getMessage();
                    }
                    handler.post(new d1(this.e, zArr, file3, str, activity2, jSONObject, this.f));
                    return;
                }
                handler.post(new d1(this.e, zArr, file3, str, activity2, jSONObject, this.f));
                return;
        }
    }

    public /* synthetic */ d1(AlertDialog alertDialog, boolean[] zArr, File file, String str, Activity activity, JSONObject jSONObject, boolean z) {
        this.e = alertDialog;
        this.d = zArr;
        this.g = file;
        this.h = str;
        this.b = activity;
        this.c = jSONObject;
        this.f = z;
    }
}
