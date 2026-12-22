package o;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Proxy;
import com.jcraft.jsch.Session;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class T0 {
    public final A0 a;
    public final X0 b;
    public final U0 c;
    public volatile boolean d;
    public volatile Session e;
    public C f;
    public Thread g;

    public T0(A0 a0, X0 x0, U0 u0) {
        this.a = a0;
        this.b = x0;
        this.c = u0;
        if (a0.F == null) {
            a0.F = x0;
        }
    }

    public final Session a() throws JSchException {
        String str;
        String string;
        String str2;
        Proxy n0;
        A0 a0 = this.a;
        boolean zEquals = "ssh".equals(a0.a);
        boolean zC = a0.c();
        X0 x0 = this.b;
        if (zC) {
            x0.getClass();
            string = "Connecting (locked profile)";
        } else {
            if (zEquals) {
                String str3 = a0.e;
                boolean z = (str3 == null || str3.trim().isEmpty()) ? false : true;
                StringBuilder sb = new StringBuilder("Connecting to ");
                String str4 = "";
                if (z) {
                    str2 = a0.e.trim() + ":" + a0.f + " (front) -> ";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(a0.c.trim());
                sb.append(":");
                sb.append(a0.d);
                sb.append(a0.h ? " [SSL]" : "");
                String str5 = a0.g;
                if (str5 != null && !str5.trim().isEmpty()) {
                    str4 = " [payload]";
                }
                sb.append(str4);
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder("Connecting to ");
                sb2.append(a0.s);
                sb2.append(":");
                sb2.append(a0.t);
                if (a0.C) {
                    str = " (Bypass";
                } else {
                    str = a0.u ? " (TLS" : " (plain";
                }
                sb2.append(str);
                sb2.append(", SNI ");
                sb2.append(a0.b());
                sb2.append("), Host ");
                sb2.append(a0.a());
                string = sb2.toString();
            }
            x0.getClass();
        }
        Z0.b(string);
        Session session = new JSch().getSession(a0.G, zEquals ? a0.c.trim() : "edge-server", zEquals ? a0.d : 22);
        session.setPassword(a0.H);
        Properties properties = new Properties();
        properties.put("StrictHostKeyChecking", "no");
        properties.put("PreferredAuthentications", "password,keyboard-interactive");
        String str6 = "aes128-gcm@openssh.com,aes256-gcm@openssh.com,aes128-ctr,aes256-ctr,chacha20-poly1305@openssh.com," + JSch.getConfig("cipher.s2c");
        properties.put("cipher.s2c", str6);
        properties.put("cipher.c2s", str6);
        properties.put("compression.s2c", "none");
        properties.put("compression.c2s", "none");
        properties.put("server_host_key", JSch.getConfig("server_host_key") + ",ssh-rsa");
        properties.put("kex", JSch.getConfig("kex") + ",diffie-hellman-group14-sha1");
        session.setConfig(properties);
        session.setUserInfo(new S0(a0.H, x0));
        if (zEquals) {
            n0 = new N0(a0, x0);
        } else {
            I i = new I();
            i.a = a0;
            i.b = x0;
            n0 = i;
        }
        session.setProxy(n0);
        session.setServerAliveInterval(20000);
        session.setServerAliveCountMax(4);
        session.connect(45000);
        return session;
    }

    public final synchronized void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        Thread thread = new Thread(new RunnableC0008e(this, 5), "onex-tunnel");
        this.g = thread;
        thread.setDaemon(true);
        this.g.start();
    }

    public final synchronized void c() {
        try {
            this.d = false;
            C c = this.f;
            if (c != null) {
                c.e = false;
                try {
                    ServerSocket serverSocket = c.c;
                    if (serverSocket != null) {
                        serverSocket.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    ServerSocket serverSocket2 = c.d;
                    if (serverSocket2 != null) {
                        serverSocket2.close();
                    }
                } catch (IOException unused2) {
                }
            }
            Session session = this.e;
            if (session != null) {
                session.disconnect();
            }
            Thread thread = this.g;
            if (thread != null) {
                thread.interrupt();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
