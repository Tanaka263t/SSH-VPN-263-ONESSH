package o;

import android.os.Handler;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ V(MainActivity mainActivity, String str, String str2, byte[] bArr, String str3) {
        this.b = mainActivity;
        this.c = str;
        this.d = str2;
        this.f = bArr;
        this.e = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                String str = this.c;
                String str2 = (String) this.d;
                byte[] bArr = (byte[]) this.f;
                String str3 = (String) this.e;
                MainActivity mainActivity = this.b;
                Handler handler = mainActivity.e;
                try {
                    handler.post(new RunnableC0004c(mainActivity, L.g(mainActivity, str, str2, mainActivity.a.j ? new A0() : mainActivity.L(), bArr, str3), 2));
                } catch (Exception e) {
                    handler.post(new O(mainActivity, e, 2));
                    return;
                }
                break;
            default:
                A0 a0 = (A0) this.d;
                G g = (G) this.e;
                String str4 = this.c;
                InterfaceC0048y0 interfaceC0048y0 = (InterfaceC0048y0) this.f;
                MainActivity mainActivity2 = this.b;
                Handler handler2 = mainActivity2.e;
                try {
                    handler2.post(new RunnableC0004c(interfaceC0048y0, L.c(a0, g, str4), 3));
                } catch (Exception e2) {
                    handler2.post(new O(mainActivity2, e2, 0));
                }
                break;
        }
    }

    public /* synthetic */ V(MainActivity mainActivity, A0 a0, G g, String str, InterfaceC0048y0 interfaceC0048y0) {
        this.b = mainActivity;
        this.d = a0;
        this.e = g;
        this.c = str;
        this.f = interfaceC0048y0;
    }
}
