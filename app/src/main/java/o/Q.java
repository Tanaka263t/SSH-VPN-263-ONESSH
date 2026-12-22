package o;

import android.app.AlertDialog;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ Q(LinearLayout linearLayout, TextView textView, String str) {
        this.a = 3;
        this.b = linearLayout;
        this.d = textView;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                ((MainActivity) this.b).o((String) this.c, (String) this.d);
                break;
            case 1:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity = (MainActivity) this.b;
                mainActivity.getClass();
                if (((A0) this.c).j) {
                    mainActivity.i0("Locked profiles can't be shared");
                } else if (mainActivity.H(((C0020k) this.d).a, false)) {
                    mainActivity.t();
                }
                break;
            case 2:
                MainActivity mainActivity2 = (MainActivity) this.b;
                AlertDialog[] alertDialogArr = (AlertDialog[]) this.c;
                String[] strArr3 = (String[]) this.d;
                String[] strArr4 = MainActivity.e1;
                mainActivity2.getClass();
                AlertDialog alertDialog = alertDialogArr[0];
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                String str = strArr3[0];
                if (!"stopped".equals(Z0.c)) {
                    mainActivity2.i0("Disconnect first");
                } else {
                    mainActivity2.Q();
                    A0 a0 = new A0();
                    a0.a = str;
                    if ("cfws".equals(str)) {
                        a0.a = "ssh";
                        a0.e = "172.66.0.157";
                        a0.f = 8880;
                        a0.c = "ws.onessh.net";
                        a0.d = 8880;
                        a0.g = "GET / HTTP/1.1[crlf]Host: [host][crlf]Upgrade: websocket[crlf]Connection: Upgrade[crlf][crlf]";
                    }
                    AbstractC0022l.d(mainActivity2, a0);
                    mainActivity2.O0 = true;
                    mainActivity2.u(a0);
                    mainActivity2.d0(1);
                }
                break;
            default:
                String[] strArr5 = MainActivity.e1;
                LinearLayout linearLayout = (LinearLayout) this.b;
                boolean z = linearLayout.getVisibility() != 0;
                linearLayout.setVisibility(z ? 0 : 8);
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.c);
                sb.append(z ? "   ▴" : "   ▾");
                ((TextView) this.d).setText(sb.toString());
                break;
        }
    }

    public /* synthetic */ Q(MainActivity mainActivity, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = obj;
        this.d = obj2;
    }
}
