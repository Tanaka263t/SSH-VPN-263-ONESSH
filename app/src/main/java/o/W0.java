package o;

import net.onessh.onex.TunnelService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TunnelService b;

    public /* synthetic */ W0(TunnelService tunnelService, int i) {
        this.a = i;
        this.b = tunnelService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        TunnelService tunnelService = this.b;
        switch (this.a) {
            case 0:
                int i = TunnelService.m;
                tunnelService.getClass();
                try {
                    Thread.sleep(20000L);
                    while (tunnelService.c) {
                        AbstractC0050z0.c(tunnelService);
                        for (int i2 = 0; i2 < 15 && tunnelService.c; i2++) {
                            Thread.sleep(60000L);
                        }
                    }
                } catch (InterruptedException unused) {
                    return;
                }
                break;
            default:
                int i3 = TunnelService.m;
                tunnelService.getClass();
                try {
                    tunnelService.f.a(tunnelService, tunnelService.b, new U0(tunnelService));
                    A0 a0 = tunnelService.b;
                    if (a0 != null && a0.I) {
                        z = true;
                    }
                    if (z) {
                        tunnelService.d.a(tunnelService, a0);
                    } else {
                        Z0.b("SOCKS5 on 127.0.0.1:" + tunnelService.b.K + ", HTTP on 127.0.0.1:" + tunnelService.b.O);
                    }
                    if (tunnelService.b.L) {
                        Z0.b("Hotspot sharing on (proxy open to connected devices)");
                    }
                    Z0.c("connected");
                    tunnelService.a(tunnelService.b("connected"));
                    tunnelService.e();
                    tunnelService.f();
                    tunnelService.g();
                } catch (Exception e) {
                    Z0.b("V2Ray: " + e.getMessage());
                    tunnelService.d();
                }
                break;
        }
    }
}
