package o;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: o.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030p {
    public Process a;

    public final int a(Context context, A0 a0) throws IOException {
        InetAddress inetAddress;
        File file = new File(context.getApplicationInfo().nativeLibraryDir, "libedge.so");
        if (!file.exists()) {
            throw new IOException("Bypass engine is not in this build");
        }
        InetAddress[] allByName = InetAddress.getAllByName(a0.s.trim());
        int length = allByName.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                inetAddress = allByName[0];
                break;
            }
            inetAddress = allByName[i];
            if (inetAddress instanceof Inet4Address) {
                break;
            }
            i++;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(inetAddress instanceof Inet6Address ? "[" + inetAddress.getHostAddress() + "]" : inetAddress.getHostAddress());
        sb.append(":");
        sb.append(a0.t);
        String string = sb.toString();
        ArrayList arrayList = new ArrayList();
        arrayList.add(file.getAbsolutePath());
        arrayList.add("-listen");
        arrayList.add("127.0.0.1:0");
        arrayList.add("-server");
        arrayList.add(string);
        arrayList.add("-sni");
        arrayList.add(a0.b());
        if (a0.x) {
            arrayList.add("-insecure");
        }
        arrayList.add("-conns");
        arrayList.add(String.valueOf(Math.max(1, Math.min(16, a0.Q))));
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.redirectErrorStream(true);
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = {"/apex/com.android.conscrypt/cacerts", "/system/etc/security/cacerts"};
        for (int i2 = 0; i2 < 2; i2++) {
            String str = strArr[i2];
            if (new File(str).isDirectory()) {
                if (sb2.length() > 0) {
                    sb2.append(':');
                }
                sb2.append(str);
            }
        }
        if (sb2.length() > 0) {
            processBuilder.environment().put("SSL_CERT_DIR", sb2.toString());
        }
        this.a = processBuilder.start();
        int[] iArr = {0};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread thread = new Thread(new RunnableC0028o(this.a, iArr, countDownLatch, 0), "onex-h3-log");
        thread.setDaemon(true);
        thread.start();
        try {
            countDownLatch.await(8L, TimeUnit.SECONDS);
            if (iArr[0] == 0) {
                Process process = this.a;
                if (process != null) {
                    process.destroy();
                    this.a = null;
                }
                throw new IOException("Bypass engine did not start");
            }
            Z0.b(a0.c() ? "Bypass engine ready" : "Bypass engine ready (SNI " + a0.b() + ")");
            return iArr[0];
        } catch (InterruptedException unused) {
            throw new IOException("interrupted");
        }
    }
}
