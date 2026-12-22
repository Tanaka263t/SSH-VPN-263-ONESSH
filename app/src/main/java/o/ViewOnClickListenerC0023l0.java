package o;

import android.app.AlertDialog;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0023l0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ViewOnClickListenerC0023l0(MainActivity mainActivity, Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String[] strArr;
        int i = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                String[] strArr2 = MainActivity.e1;
                mainActivity.J((long[]) obj3, (TextView) obj2, (CheckBox) obj);
                break;
            case 1:
                if (!mainActivity.a.j) {
                    String str = (String) obj2;
                    String[] strArr3 = (String[]) obj3;
                    if ("proto".equals(str)) {
                        strArr = new String[7];
                        for (int i2 = 0; i2 < 7; i2++) {
                            strArr[i2] = MainActivity.i1[i2][1];
                        }
                    } else {
                        strArr = strArr3;
                    }
                    new AlertDialog.Builder(mainActivity).setTitle((String) obj).setItems(strArr, new DialogInterfaceOnClickListenerC0015h0(mainActivity, str, strArr3, i)).show();
                    break;
                }
                break;
            default:
                String[] strArr4 = MainActivity.e1;
                mainActivity.J((long[]) obj3, (TextView) obj2, (RadioButton) obj);
                break;
        }
    }
}
