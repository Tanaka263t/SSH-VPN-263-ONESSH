package o;

import android.os.Handler;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0011f0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC0011f0(MainActivity mainActivity, String str, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        MainActivity mainActivity = this.b;
        String str = this.c;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                mainActivity.e(str);
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                mainActivity.c(str);
                mainActivity.C0.post(new RunnableC0005c0(mainActivity, i));
                break;
            default:
                Handler handler = mainActivity.e;
                try {
                    handler.post(new RunnableC0004c(mainActivity, L.d(mainActivity, str), i));
                } catch (Exception e) {
                    handler.post(new O(mainActivity, e, i));
                }
                break;
        }
    }
}
