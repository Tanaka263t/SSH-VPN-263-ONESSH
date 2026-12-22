package o;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelDirectTCPIP;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: o.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0008e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0008e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:103:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:106:0x01be */
    /* JADX WARN: Code duplicated, block: B:97:0x01aa */
    @Override // java.lang.Runnable
    public final void run() {
        C c;
        Session session;
        ServerSocket serverSocket;
        ServerSocket serverSocket2;
        int i;
        Exception e;
        String str;
        OutputStream outputStream;
        switch (this.a) {
            case 0:
                ((ChannelDirectTCPIP) this.b).run();
                return;
            case 1:
                AbstractC0024m.d((Context) this.b);
                return;
            case 2:
                Activity activity = (Activity) this.b;
                try {
                    JSONObject jSONObject = new JSONObject(new String(h1.c(activity, "https://cloud.onessh.net/api/notice"), "UTF-8"));
                    SharedPreferences sharedPreferences = activity.getSharedPreferences("onessh_news", 0);
                    long jOptLong = jSONObject.optLong("id", 0L);
                    if (AbstractC0050z0.a(jSONObject) && jOptLong > sharedPreferences.getLong("shown", 0L)) {
                        sharedPreferences.edit().putLong("shown", jOptLong).putLong("notified", Math.max(jOptLong, sharedPreferences.getLong("notified", 0L))).apply();
                        AbstractC0050z0.a.post(new RunnableC0004c(activity, jSONObject, 4));
                    }
                    break;
                } catch (Exception unused) {
                } finally {
                    AbstractC0050z0.b = false;
                }
                return;
            case 3:
                ((Session) this.b).run();
                return;
            case 4:
                ((Channel) this.b).run();
                return;
            case 5:
                T0 t0 = (T0) this.b;
                t0.getClass();
                try {
                    C0038t0 c0038t0 = new C0038t0(t0, 2);
                    X0 x0 = t0.b;
                    C c2 = new C(c0038t0, x0);
                    t0.f = c2;
                    A0 a0 = t0.a;
                    int i2 = a0.I ? a0.M : 0;
                    c2.f = i2 > 0 ? new b1(c0038t0, x0, i2) : null;
                    C c3 = t0.f;
                    A0 a1 = t0.a;
                    c3.f(a1.K, a1.O, a1.L);
                    X0 x1 = t0.b;
                    String str2 = "SOCKS5 on 127.0.0.1:" + t0.a.K + ", HTTP proxy on 127.0.0.1:" + t0.a.O;
                    x1.getClass();
                    Z0.b(str2);
                    if (t0.a.L) {
                        t0.b.getClass();
                        Z0.b("Hotspot sharing on (proxy open to connected devices)");
                    }
                    int i3 = 0;
                    while (t0.d) {
                        t0.c.a(i3 == 0 ? "connecting" : "reconnecting");
                        try {
                            try {
                                Session sessionA = t0.a();
                                t0.e = sessionA;
                                try {
                                    t0.b.getClass();
                                    Z0.b("SSH connected");
                                    t0.c.a("connected");
                                    while (t0.d && sessionA.isConnected()) {
                                        Thread.sleep(1000L);
                                    }
                                    if (t0.d) {
                                        t0.b.getClass();
                                        Z0.b("SSH session dropped");
                                    }
                                    i = 0;
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                    String message = e.getMessage();
                                    if ((e instanceof JSchException) && message != null && message.contains("Auth fail")) {
                                        t0.b.getClass();
                                        str = "Wrong SSH username or password";
                                    } else if (message == null || !message.contains("rejected path or key")) {
                                        t0.b.getClass();
                                        Z0.b("Connect failed: " + message);
                                    } else {
                                        t0.b.getClass();
                                        str = "Check the Path and Key: they must match the server";
                                    }
                                    Z0.b(str);
                                    t0.d = false;
                                    c = t0.f;
                                    if (c != null) {
                                        c.e = false;
                                        try {
                                            serverSocket2 = c.c;
                                            if (serverSocket2 != null) {
                                                serverSocket2.close();
                                            }
                                            break;
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            serverSocket = c.d;
                                            if (serverSocket != null) {
                                                serverSocket.close();
                                            }
                                            break;
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    session = t0.e;
                                    if (session != null) {
                                        session.disconnect();
                                    }
                                    t0.e = null;
                                    t0.b.getClass();
                                    Z0.b("Stopped");
                                    t0.c.a("stopped");
                                    return;
                                }
                            } catch (InterruptedException unused4) {
                            }
                        } catch (Exception e3) {
                            i = i3;
                            e = e3;
                        }
                        Session session2 = t0.e;
                        t0.e = null;
                        if (session2 != null) {
                            session2.disconnect();
                        }
                        if (!t0.d) {
                            t0.d = false;
                            c = t0.f;
                            if (c != null) {
                                c.e = false;
                                try {
                                    serverSocket2 = c.c;
                                    if (serverSocket2 != null) {
                                        serverSocket2.close();
                                    }
                                    break;
                                } catch (IOException unused5) {
                                }
                                try {
                                    serverSocket = c.d;
                                    if (serverSocket != null) {
                                        serverSocket.close();
                                    }
                                    break;
                                } catch (IOException unused6) {
                                }
                            }
                            session = t0.e;
                            if (session != null) {
                                session.disconnect();
                            }
                            t0.e = null;
                            t0.b.getClass();
                            Z0.b("Stopped");
                            t0.c.a("stopped");
                            return;
                        }
                        i3 = i + 1;
                        Thread.sleep(Math.min(15000L, ((long) i3) * 1000));
                    }
                    t0.d = false;
                    c = t0.f;
                    if (c != null) {
                        c.e = false;
                        try {
                            serverSocket2 = c.c;
                            if (serverSocket2 != null) {
                                serverSocket2.close();
                            }
                            break;
                        } catch (IOException unused7) {
                        }
                        try {
                            serverSocket = c.d;
                            if (serverSocket != null) {
                                serverSocket.close();
                            }
                            break;
                        } catch (IOException unused8) {
                        }
                    }
                    session = t0.e;
                    if (session != null) {
                        session.disconnect();
                    }
                    t0.e = null;
                    t0.b.getClass();
                    Z0.b("Stopped");
                    break;
                } catch (Exception e4) {
                    X0 x2 = t0.b;
                    String str3 = "Cannot open local ports: " + e4.getMessage();
                    x2.getClass();
                    Z0.b(str3);
                    t0.d = false;
                }
                t0.c.a("stopped");
                return;
            default:
                b1 b1Var = (b1) this.b;
                b1Var.getClass();
                byte[] bArr = {3, 0, 1, 0, 0};
                while (true) {
                    try {
                        Thread.sleep(10000L);
                        synchronized (b1Var) {
                            try {
                                ChannelDirectTCPIP channelDirectTCPIP = b1Var.d;
                                outputStream = (channelDirectTCPIP == null || !channelDirectTCPIP.isConnected()) ? null : b1Var.f;
                                long jCurrentTimeMillis = System.currentTimeMillis() - 120000;
                                Iterator it = b1Var.g.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    a1 a1Var = (a1) b1Var.h.get(entry.getValue());
                                    if (a1Var == null || a1Var.c < jCurrentTimeMillis) {
                                        b1Var.h.remove(entry.getValue());
                                        it.remove();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (outputStream != null) {
                            try {
                                synchronized (outputStream) {
                                    try {
                                        outputStream.write(bArr);
                                        outputStream.flush();
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } catch (IOException unused9) {
                                b1Var.d();
                            }
                            break;
                        }
                    } catch (InterruptedException unused10) {
                        return;
                    }
                }
                break;
        }
    }
}
