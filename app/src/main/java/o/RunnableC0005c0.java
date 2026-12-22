package o;

import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0005c0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ RunnableC0005c0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                mainActivity.getClass();
                h1.a(mainActivity, false, false);
                break;
            default:
                mainActivity.C0.fullScroll(130);
                break;
        }
    }
}
