package o;

import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.TextView;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0015h0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ DialogInterfaceOnClickListenerC0015h0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = (MainActivity) obj3;
                mainActivity.getClass();
                ((EditText) obj).setText(((EditText) obj2).getText().toString().trim());
                mainActivity.S();
                mainActivity.N();
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity2 = (MainActivity) obj3;
                mainActivity2.getClass();
                String str = (String) obj;
                mainActivity2.Z(str, "proto".equals(str) ? MainActivity.i1[i][0] : ((String[]) obj2)[i]);
                mainActivity2.o0();
                break;
            default:
                String[] strArr3 = MainActivity.e1;
                ((int[]) obj3)[0] = i;
                ((TextView) obj).setText(((String[]) obj2)[i] + "   ▾");
                break;
        }
    }
}
