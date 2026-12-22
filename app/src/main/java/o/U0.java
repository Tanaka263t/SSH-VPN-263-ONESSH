package o;

import net.onessh.onex.TunnelService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 {
    public final /* synthetic */ TunnelService a;

    public /* synthetic */ U0(TunnelService tunnelService) {
        this.a = tunnelService;
    }

    public void a(String str) {
        int i = TunnelService.m;
        TunnelService tunnelService = this.a;
        tunnelService.getClass();
        Z0.c(str);
        if ("stopped".equals(str)) {
            tunnelService.d();
            return;
        }
        if ("connected".equals(str)) {
            A0 a0 = tunnelService.b;
            if (a0 != null && a0.I) {
                tunnelService.d.a(tunnelService, a0);
            }
        }
        if ("connected".equals(str)) {
            tunnelService.e();
            tunnelService.f();
            tunnelService.g();
        }
        tunnelService.a(tunnelService.b(str));
    }
}
