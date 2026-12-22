package o;

import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ O(MainActivity mainActivity, Exception exc, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                mainActivity.getClass();
                mainActivity.i0("Export failed: " + exc.getMessage());
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                mainActivity.getClass();
                mainActivity.i0(exc.getMessage());
                break;
            default:
                String[] strArr3 = MainActivity.e1;
                mainActivity.getClass();
                mainActivity.i0(exc.getMessage() == null ? "Could not open the config" : exc.getMessage());
                break;
        }
    }
}
