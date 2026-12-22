package o;

import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import hev.htproxy.TProxyService;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static volatile boolean c;
    public boolean a;
    public Object b;

    public static long[] b() {
        if (!c) {
            return null;
        }
        try {
            long[] jArrTProxyGetStats = TProxyService.TProxyGetStats();
            if (jArrTProxyGetStats != null && jArrTProxyGetStats.length >= 4) {
                return new long[]{jArrTProxyGetStats[1], jArrTProxyGetStats[3]};
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String d(A0 a0) {
        StringBuilder sb = new StringBuilder("tunnel:\n  mtu: 8500\n  ipv4: 198.18.0.1\n  ipv6: 'fc00::1'\nsocks5:\n  port: ");
        sb.append(a0.K);
        sb.append("\n  address: 127.0.0.1\n  udp: '");
        sb.append("v2ray".equals(a0.a) ? "udp" : "tcp");
        sb.append("'\nmapdns:\n  address: 198.18.0.2\n  port: 53\n  network: 100.64.0.0\n  netmask: 255.192.0.0\n  cache-size: 10000\nmisc:\n  task-stack-size: 81920\n  connect-timeout: 15000\n  log-level: warn\n");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0111 */
    public synchronized void a(VpnService vpnService, A0 a0) {
        String str;
        ParcelFileDescriptor parcelFileDescriptor;
        try {
            if (this.a) {
                return;
            }
            try {
                File file = new File(vpnService.getFilesDir(), "hev.yml");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(d(a0).getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                    VpnService.Builder builderAddDnsServer = new VpnService.Builder(vpnService).setSession("OneSSH").setMtu(8500).addAddress("198.18.0.1", 32).addAddress("fc00::1", 128).addRoute("0.0.0.0", 0).addRoute("::", 0).addDnsServer("198.18.0.2");
                    try {
                        builderAddDnsServer.addDisallowedApplication(vpnService.getPackageName());
                        for (String str2 : a0.J.split("[,\\s]+")) {
                            if (!str2.isEmpty()) {
                                try {
                                    builderAddDnsServer.addDisallowedApplication(str2);
                                } catch (Exception unused) {
                                    Z0.b("Bypass app not installed: " + str2);
                                }
                            }
                        }
                        ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddDnsServer.establish();
                        this.b = parcelFileDescriptorEstablish;
                        if (parcelFileDescriptorEstablish == null) {
                            Z0.b("VPN permission missing - tap Connect again");
                            return;
                        }
                        if (TProxyService.TProxyStartService(file.getAbsolutePath(), ((ParcelFileDescriptor) this.b).getFd())) {
                            this.a = true;
                            c = true;
                            Z0.b("VPN on: all apps go through the tunnel");
                        } else {
                            Z0.b("VPN engine failed to start");
                            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) this.b;
                            if (parcelFileDescriptor2 != null) {
                                try {
                                    parcelFileDescriptor2.close();
                                } catch (Exception unused2) {
                                }
                                this.b = null;
                            }
                        }
                    } catch (Exception e) {
                        Z0.b("Cannot exclude OneX from its own VPN: " + e);
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (UnsatisfiedLinkError unused3) {
                str = "This build has no VPN engine (libhev-socks5-tunnel). Build the APK with the GitHub workflow, or use proxy mode.";
                Z0.b(str);
                parcelFileDescriptor = (ParcelFileDescriptor) this.b;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Exception unused4) {
                    }
                    this.b = null;
                }
            } catch (Throwable th3) {
                str = "VPN start failed: " + th3;
                Z0.b(str);
                parcelFileDescriptor = (ParcelFileDescriptor) this.b;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Exception unused5) {
                    }
                    this.b = null;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public synchronized void c() {
        try {
            if (this.a) {
                try {
                    TProxyService.TProxyStopService();
                } catch (Throwable unused) {
                }
                this.a = false;
                c = false;
                Z0.b("VPN off");
            }
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.b;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (Exception unused2) {
                }
                this.b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
