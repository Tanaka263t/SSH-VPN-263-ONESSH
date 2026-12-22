package o;

import android.content.ContextWrapper;
import net.onessh.onex.MainActivity;
import net.onessh.onex.TunnelService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ContextWrapper c;

    public /* synthetic */ U(ContextWrapper contextWrapper, boolean z, int i) {
        this.a = i;
        this.c = contextWrapper;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.c;
                boolean z = this.b;
                String[] strArr = MainActivity.e1;
                mainActivity.getClass();
                h1.a(mainActivity, false, z);
                if (AbstractC0050z0.b) {
                    return;
                }
                AbstractC0050z0.b = true;
                new Thread(new RunnableC0008e(mainActivity, 2), "onessh-news").start();
                return;
            default:
                TunnelService tunnelService = (TunnelService) this.c;
                boolean z2 = this.b;
                int i = TunnelService.m;
                tunnelService.getClass();
                while (tunnelService.c) {
                    try {
                        i1.f(tunnelService, z2);
                        Thread.sleep(2000L);
                    } catch (InterruptedException unused) {
                    }
                }
                i1.f(tunnelService, z2);
                synchronized (i1.class) {
                    i1.a = -1L;
                    i1.b = -1L;
                    i1.c = 0L;
                    i1.d = 0L;
                }
                return;
        }
    }
}
