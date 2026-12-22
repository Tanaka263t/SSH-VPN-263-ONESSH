package o;

import android.view.View;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Object c;

    public /* synthetic */ S(MainActivity mainActivity, Object obj, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                mainActivity.getClass();
                mainActivity.H(((C0020k) obj).a, true);
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                mainActivity.getClass();
                mainActivity.H(((C0020k) obj).a, false);
                break;
            default:
                String[] strArr3 = MainActivity.e1;
                mainActivity.W((String) obj);
                break;
        }
    }
}
