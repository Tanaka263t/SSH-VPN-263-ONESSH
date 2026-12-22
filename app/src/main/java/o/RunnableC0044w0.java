package o;

import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0044w0 implements Runnable {
    public final /* synthetic */ MainActivity a;

    public RunnableC0044w0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = MainActivity.e1;
        MainActivity mainActivity = this.a;
        mainActivity.m0();
        mainActivity.e.postDelayed(this, 1000L);
    }
}
