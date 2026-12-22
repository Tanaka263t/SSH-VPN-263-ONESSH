package o;

import android.content.DialogInterface;
import android.content.Intent;
import android.widget.EditText;
import java.util.LinkedHashMap;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0029o0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Object c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0029o0(MainActivity mainActivity, Object obj, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                mainActivity.getClass();
                String strA = AbstractC0042v0.a((EditText) obj);
                try {
                    L.h(strA);
                    mainActivity.d(strA);
                } catch (Exception unused) {
                    mainActivity.i0("That is not a valid cloud link");
                    return;
                }
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                mainActivity.getClass();
                LinkedHashMap linkedHashMapX = AbstractC0022l.x(((EditText) obj).getText().toString());
                mainActivity.C(linkedHashMapX);
                String str = (String) linkedHashMapX.get("name");
                if (str != null && !str.isEmpty() && mainActivity.H.getText().toString().trim().isEmpty()) {
                    mainActivity.H.setText(str);
                    break;
                }
                break;
            default:
                String[] strArr3 = MainActivity.e1;
                mainActivity.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", ((K) obj).b);
                mainActivity.startActivity(Intent.createChooser(intent, "Share link"));
                break;
        }
    }
}
