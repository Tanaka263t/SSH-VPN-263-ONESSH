package o;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;

/* JADX INFO: renamed from: o.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0002b {
    public static /* synthetic */ Notification.Builder a(Context context) {
        return new Notification.Builder(context, "news");
    }

    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("news", "Updates & messages", 4);
    }

    public static /* synthetic */ Notification.Builder p(Context context) {
        return new Notification.Builder(context, "tunnel");
    }

    public static /* synthetic */ NotificationChannel q() {
        return new NotificationChannel("tunnel", "Connection", 2);
    }
}
