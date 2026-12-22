package o;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import net.onessh.onex.TunnelService;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {
    public Process a;
    public volatile boolean b;

    public final void a(Context context, final A0 a0, final U0 u0) throws IOException {
        String str;
        String string;
        File file = new File(context.getApplicationInfo().nativeLibraryDir, "libxray.so");
        if (!file.exists()) {
            throw new IOException("V2Ray engine is not in this build");
        }
        j1 j1VarG = j1.g(a0.r);
        if (a0.c()) {
            string = "V2Ray: locked profile";
        } else {
            StringBuilder sb = new StringBuilder("V2Ray: ");
            sb.append(j1VarG.a.toUpperCase());
            sb.append(" ");
            sb.append(j1VarG.b);
            sb.append(":");
            sb.append(j1VarG.d);
            if (j1VarG.c.isEmpty()) {
                str = "";
            } else {
                str = " (" + j1VarG.c + ")";
            }
            sb.append(str);
            string = sb.toString();
        }
        Z0.b(string);
        File file2 = new File(context.getFilesDir(), "xray.json");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(j1VarG.l(a0.K, a0.O, a0.L).getBytes(StandardCharsets.UTF_8));
            fileOutputStream.close();
            ProcessBuilder processBuilder = new ProcessBuilder(file.getAbsolutePath(), "run", "-c", file2.getAbsolutePath());
            processBuilder.environment().put("XRAY_LOCATION_ASSET", context.getFilesDir().getAbsolutePath());
            processBuilder.redirectErrorStream(true);
            this.b = false;
            final Process processStart = processBuilder.start();
            this.a = processStart;
            Thread thread = new Thread(new Runnable() { // from class: o.k1
                @Override // java.lang.Runnable
                public final void run() {
                    l1 l1Var = this.a;
                    Process process = processStart;
                    A0 a1 = a0;
                    U0 u1 = u0;
                    l1Var.getClass();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (line.contains("[Warning]") || line.contains("[Error]") || line.contains("failed") || line.contains("started")) {
                                    if (!a1.c()) {
                                        Z0.b("V2Ray: " + line.replaceFirst("^\\S+ \\S+ ", ""));
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        bufferedReader.close();
                    } catch (Exception unused) {
                    }
                    if (l1Var.b) {
                        return;
                    }
                    Z0.b("V2Ray engine stopped");
                    u1.getClass();
                    int i = TunnelService.m;
                    u1.a.d();
                }
            }, "xray-log");
            thread.setDaemon(true);
            thread.start();
            long jCurrentTimeMillis = System.currentTimeMillis() + 10000;
            while (System.currentTimeMillis() < jCurrentTimeMillis) {
                try {
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress("127.0.0.1", a0.K), 300);
                        socket.close();
                        return;
                    } catch (Throwable th) {
                        try {
                            socket.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException unused2) {
                    }
                }
            }
            this.b = true;
            Process process = this.a;
            if (process != null) {
                process.destroy();
                this.a = null;
            }
            throw new IOException("V2Ray engine did not start (check the link)");
        } catch (Throwable th3) {
            try {
                fileOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
