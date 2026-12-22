package o;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import net.onessh.app.R;
import net.onessh.onex.MainActivity;
import org.json.JSONObject;

/* JADX INFO: renamed from: o.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0050z0 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile boolean b;

    public static boolean a(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("until", 0L);
        return jSONObject.optLong("id", 0L) > 0 && (jOptLong == 0 || jOptLong > System.currentTimeMillis() / 1000);
    }

    public static void b(Context context, int i, String str, String str2, String str3) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26 && notificationManager.getNotificationChannel("news") == null) {
            notificationManager.createNotificationChannel(AbstractC0002b.b());
        }
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).putExtra(str3, true).addFlags(805306368), 201326592);
        Notification.Builder builderA = i2 >= 26 ? AbstractC0002b.a(context) : new Notification.Builder(context);
        builderA.setSmallIcon(R.drawable.ic_stat).setContentTitle(str).setContentText(str2).setStyle(new Notification.BigTextStyle().bigText(str2)).setAutoCancel(true).setContentIntent(activity);
        if (i2 < 26) {
            builderA.setPriority(1).setDefaults(-1);
        }
        try {
            notificationManager.notify(i, builderA.build());
        } catch (Exception unused) {
        }
    }

    public static void c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("onessh_news", 0);
        try {
            JSONObject jSONObject = new JSONObject(new String(h1.c(context, "https://cloud.onessh.net/api/update"), "UTF-8"));
            long jOptLong = jSONObject.optLong("versionCode", 0L);
            if (jOptLong > h1.e(context) && jOptLong > sharedPreferences.getLong("upd_notified", 0L)) {
                sharedPreferences.edit().putLong("upd_notified", jOptLong).apply();
                String strReplace = d(jSONObject.optString("notes", "")).toString().replace('\n', ' ').trim().replace("✅ ", "✅  ");
                String str = "Update available · OneSSH " + jSONObject.optString("versionName", "");
                if (strReplace.isEmpty()) {
                    strReplace = "Tap to update";
                }
                b(context, 7101, str, strReplace, "onessh_update");
            }
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject(new String(h1.c(context, "https://cloud.onessh.net/api/notice"), "UTF-8"));
            long jOptLong2 = jSONObject2.optLong("id", 0L);
            if (!a(jSONObject2) || jOptLong2 <= sharedPreferences.getLong("notified", 0L) || jOptLong2 <= sharedPreferences.getLong("shown", 0L)) {
                return;
            }
            sharedPreferences.edit().putLong("notified", jOptLong2).apply();
            b(context, 7102, jSONObject2.optString("title", "OneSSH"), d(jSONObject2.optString("message", "")).toString().replace('\n', ' ').trim(), "onessh_notice");
        } catch (Exception unused2) {
        }
    }

    public static CharSequence d(String str) {
        String strReplace = str.replace("\\n", "\n");
        if (!strReplace.contains("<")) {
            return strReplace;
        }
        String strReplace2 = strReplace.replace("\n", "<br>");
        return Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(strReplace2, 0) : Html.fromHtml(strReplace2);
    }
}
