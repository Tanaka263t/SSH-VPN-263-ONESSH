package net.onessh.onex;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.VpnService;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import java.io.File;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import net.onessh.app.R;
import net.onessh.onex.TunnelService;
import o.A0;
import o.AbstractC0002b;
import o.AbstractC0022l;
import o.AbstractC0024m;
import o.AbstractC0045x;
import o.C0006d;
import o.C0030p;
import o.D;
import o.L;
import o.RunnableC0004c;
import o.T0;
import o.U;
import o.U0;
import o.W0;
import o.X0;
import o.Z0;
import o.i1;
import o.l1;

/* JADX INFO: loaded from: classes.dex */
public class TunnelService extends VpnService {
    public static final /* synthetic */ int m = 0;
    public T0 a;
    public A0 b;
    public boolean c;
    public final D d = new D();
    public final C0030p e = new C0030p();
    public final l1 f = new l1();
    public PowerManager.WakeLock g;
    public WifiManager.WifiLock h;
    public Thread i;
    public Thread j;
    public Thread k;
    public Thread l;

    public static String c(int i) {
        Socket socket = new Socket(new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", i)));
        try {
            try {
                socket.setSoTimeout(8000);
                socket.connect(InetSocketAddress.createUnresolved("connectivitycheck.gstatic.com", 80), 8000);
                socket.getOutputStream().write("GET /generate_204 HTTP/1.1\r\nHost: connectivitycheck.gstatic.com\r\nConnection: close\r\n\r\n".getBytes("US-ASCII"));
                byte[] bArr = new byte[64];
                int i2 = socket.getInputStream().read(bArr);
                if (i2 <= 0) {
                    return "no answer";
                }
                String str = new String(bArr, 0, i2, "US-ASCII");
                return (str.startsWith("HTTP/1.") && (str.contains(" 204") || str.contains(" 200"))) ? null : str.split("\r\n")[0];
            } finally {
                try {
                    socket.close();
                } catch (Exception unused) {
                }
            }
        } catch (SocketTimeoutException unused2) {
            return "timeout";
        } catch (Exception e) {
            return e.getMessage() == null ? "error" : e.getMessage();
        }
    }

    public final void a(String str) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && notificationManager.getNotificationChannel("tunnel") == null) {
            notificationManager.createNotificationChannel(AbstractC0002b.q());
        }
        Notification notificationBuild = (i >= 26 ? AbstractC0002b.p(this) : new Notification.Builder(this)).setSmallIcon(R.drawable.ic_stat).setContentTitle("OneSSH Pro").setContentText(str).setOngoing(true).setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592)).addAction(new Notification.Action.Builder((Icon) null, "Disconnect", PendingIntent.getService(this, 1, new Intent(this, (Class<?>) TunnelService.class).setAction("net.onessh.onex.STOP"), 201326592)).build()).build();
        if (i >= 34) {
            startForeground(1, notificationBuild, 1073741824);
        } else {
            startForeground(1, notificationBuild);
        }
    }

    public final String b(String str) {
        String strC = AbstractC0024m.c(this.b.a);
        if (!str.equals("connected")) {
            return !str.equals("reconnecting") ? strC.concat(" · connecting…") : strC.concat(" · reconnecting…");
        }
        A0 a0 = this.b;
        if (a0 != null && a0.I) {
            return strC.concat(" · connected · VPN on");
        }
        return strC + " · connected · SOCKS 127.0.0.1:" + this.b.K;
    }

    public final synchronized void d() {
        if (!this.c && this.a == null) {
            stopSelf();
            return;
        }
        this.c = false;
        Thread thread = this.i;
        if (thread != null) {
            thread.interrupt();
            this.i = null;
        }
        Thread thread2 = this.j;
        if (thread2 != null) {
            thread2.interrupt();
            this.j = null;
        }
        Thread thread3 = this.k;
        if (thread3 != null) {
            thread3.interrupt();
            this.k = null;
        }
        Thread thread4 = this.l;
        if (thread4 != null) {
            thread4.interrupt();
            this.l = null;
        }
        T0 t0 = this.a;
        this.a = null;
        if (t0 != null) {
            t0.c();
        }
        this.d.c();
        C0030p c0030p = this.e;
        Process process = c0030p.a;
        if (process != null) {
            process.destroy();
            c0030p.a = null;
        }
        l1 l1Var = this.f;
        l1Var.b = true;
        Process process2 = l1Var.a;
        if (process2 != null) {
            process2.destroy();
            l1Var.a = null;
        }
        PowerManager.WakeLock wakeLock = this.g;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.g.release();
        }
        WifiManager.WifiLock wifiLock = this.h;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.h.release();
        }
        Z0.c("stopped");
        if (Build.VERSION.SDK_INT >= 24) {
            stopForeground(1);
        } else {
            stopForeground(true);
        }
        stopSelf();
    }

    public final synchronized void e() {
        String str;
        A0 a0 = this.b;
        if (a0 != null && (str = a0.q) != null && !str.isEmpty() && this.i == null) {
            Thread thread = new Thread(new RunnableC0004c(this, this.b, 5), "cloud-check");
            this.i = thread;
            thread.setDaemon(true);
            this.i.start();
        }
    }

    public final synchronized void f() {
        if (this.k != null) {
            return;
        }
        AbstractC0024m.e(this);
        Thread thread = new Thread(new W0(this, 0), "onessh-news");
        this.k = thread;
        thread.setDaemon(true);
        this.k.start();
    }

    public final synchronized void g() {
        A0 a0;
        int i;
        if (this.l == null && (a0 = this.b) != null && (i = a0.N) > 0) {
            final int iMax = Math.max(3, i);
            final int i2 = this.b.K;
            if (i2 <= 0) {
                i2 = 1080;
            }
            Thread thread = new Thread(new Runnable() { // from class: o.V0
                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    String str;
                    TunnelService tunnelService = this.a;
                    int i3 = i2;
                    int i4 = iMax;
                    int i5 = TunnelService.m;
                    tunnelService.getClass();
                    try {
                        Thread.sleep(3000L);
                        while (tunnelService.c) {
                            if ("connected".equals(Z0.c)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String strC = TunnelService.c(i3);
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (strC == null) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("[html] Ping 204 OK (<font color='");
                                    if (jCurrentTimeMillis2 < 150) {
                                        str = "#3FB950";
                                    } else if (jCurrentTimeMillis2 < 400) {
                                        str = "#D29922";
                                    } else {
                                        str = jCurrentTimeMillis2 < 800 ? "#F0883E" : "#F85149";
                                    }
                                    sb.append(str);
                                    sb.append("'><b>");
                                    sb.append(jCurrentTimeMillis2);
                                    sb.append("ms</b></font>)");
                                    string = sb.toString();
                                } else {
                                    string = "[html] <font color='#F85149'>Ping failed (" + TextUtils.htmlEncode(strC) + ")</font>";
                                }
                                Z0.b(string);
                                Thread.sleep(Math.max(1000L, (((long) i4) * 1000) - jCurrentTimeMillis2));
                            } else {
                                Thread.sleep(1000L);
                            }
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            }, "onessh-ping");
            this.l = thread;
            thread.setDaemon(true);
            this.l.start();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        T0 t0 = this.a;
        this.a = null;
        if (t0 != null) {
            t0.c();
        }
        this.d.c();
        C0030p c0030p = this.e;
        Process process = c0030p.a;
        if (process != null) {
            process.destroy();
            c0030p.a = null;
        }
        l1 l1Var = this.f;
        l1Var.b = true;
        Process process2 = l1Var.a;
        if (process2 != null) {
            process2.destroy();
            l1Var.a = null;
        }
        PowerManager.WakeLock wakeLock = this.g;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.g.release();
        }
        WifiManager.WifiLock wifiLock = this.h;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.h.release();
        }
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        Z0.b("VPN permission revoked by the system");
        d();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        String str;
        if ("net.onessh.onex.STOP".equals(intent == null ? null : intent.getAction())) {
            d();
            return 2;
        }
        if (!AbstractC0045x.a(this)) {
            Z0.b("This copy of OneSSH has been modified and cannot connect.");
            stopSelf();
            return 2;
        }
        a("Connecting…");
        if (!this.c) {
            this.c = true;
            this.b = AbstractC0022l.p(this);
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "onessh:tunnel");
            this.g = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.g.acquire();
            try {
                WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) getApplicationContext().getSystemService("wifi")).createWifiLock(3, "onessh:wifi");
                this.h = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
                this.h.acquire();
            } catch (Exception unused) {
            }
            A0 a0 = this.b;
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            boolean z2 = Build.SUPPORTED_64_BIT_ABIS.length > 0;
            try {
                ActivityManager activityManager = (ActivityManager) getSystemService("activity");
                if (activityManager.isLowRamDevice() || activityManager.getMemoryClass() <= 128) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception unused2) {
            }
            boolean z3 = iAvailableProcessors <= 4 || !z2 || z;
            if (z3) {
                a0.Q = Math.min(a0.Q, 4);
                a0.P = Math.min(a0.P, 4);
            }
            boolean z4 = Build.SUPPORTED_64_BIT_ABIS.length > 0;
            StringBuilder sb = new StringBuilder("Device: ");
            sb.append(Build.MANUFACTURER);
            sb.append(" ");
            sb.append(Build.MODEL);
            sb.append(", Android ");
            sb.append(Build.VERSION.RELEASE);
            sb.append(", ");
            sb.append(Runtime.getRuntime().availableProcessors());
            sb.append(" cores, ");
            sb.append(z4 ? "64-bit" : "32-bit");
            StringBuilder sb2 = z3 ? new StringBuilder(" - light mode (") : new StringBuilder(" - full speed (");
            sb2.append(a0.Q);
            sb2.append(" lanes)");
            sb.append(sb2.toString());
            Z0.b(sb.toString());
            String strF = L.f(this, this.b);
            if (strF != null) {
                Z0.b(strF);
                d();
                return 2;
            }
            StringBuilder sb3 = new StringBuilder("Starting ");
            sb3.append(AbstractC0024m.c(this.b.a));
            sb3.append(this.b.j ? " (locked profile)" : "");
            Z0.b(sb3.toString());
            synchronized (this) {
                i1.d();
                Thread thread = new Thread(new U(this, "v2ray".equals(this.b.a), 1), "usage");
                this.j = thread;
                thread.setDaemon(true);
                this.j.start();
            }
            if ("v2ray".equals(this.b.a)) {
                Z0.c("connecting");
                new Thread(new W0(this, 1), "xray-start").start();
            } else {
                if ("edge".equals(this.b.a)) {
                    A0 a1 = this.b;
                    if (!a1.C && a1.u && (str = a1.A) != null && !str.trim().isEmpty()) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            A0 a2 = this.b;
                            File cacheDir = getCacheDir();
                            A0 a3 = this.b;
                            String str2 = a3.A;
                            int i3 = a3.B;
                            C0006d c0006d = new C0006d();
                            c0006d.b = cacheDir;
                            c0006d.c = str2.trim();
                            c0006d.a = Math.max(1, Math.min(64, i3));
                            a2.E = c0006d;
                        } else {
                            Z0.b("Fake SNI needs Android 9+, sending normally");
                        }
                    }
                }
                this.a = new T0(this.b, new X0(), new U0(this));
                if ("edge".equals(this.b.a) && this.b.C) {
                    new Thread(new RunnableC0004c(this, this.a, 6), "edge-start").start();
                } else {
                    this.a.b();
                }
            }
        }
        return START_STICKY;
    }
}
