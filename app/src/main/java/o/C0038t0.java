package o;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.LinearLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0038t0 implements InterfaceC0048y0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0038t0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // o.InterfaceC0048y0
    public void a(H h) {
        String str;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = (MainActivity) obj;
                mainActivity.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", h.a);
                mainActivity.startActivity(Intent.createChooser(intent, "Share profile"));
                break;
            default:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity2 = (MainActivity) obj;
                mainActivity2.getClass();
                if (!h.b.isEmpty()) {
                    K k = (K) h.b.get(0);
                    LinearLayout linearLayoutL = mainActivity2.l();
                    linearLayoutL.setPadding(mainActivity2.r(20), mainActivity2.r(8), mainActivity2.r(20), 0);
                    linearLayoutL.addView(mainActivity2.n("Link", k.b));
                    if (!k.a.isEmpty()) {
                        linearLayoutL.addView(mainActivity2.n("Import code", k.a));
                    }
                    if (k.d) {
                        str = "Works for one import";
                    } else if (k.c > 0) {
                        str = "Works until " + new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.US).format(new Date(k.c * 1000));
                    } else {
                        str = "Works until you revoke it";
                    }
                    linearLayoutL.addView(mainActivity2.h0(str + " · active", 12, -7629666, false), mainActivity2.D(0, 8, 0));
                    new AlertDialog.Builder(mainActivity2).setTitle("Cloud link ready").setView(linearLayoutL).setPositiveButton("Share", new DialogInterfaceOnClickListenerC0029o0(mainActivity2, k, 2)).setNegativeButton("Done", (DialogInterface.OnClickListener) null).show();
                } else {
                    mainActivity2.i0("The server did not return a link");
                }
                break;
        }
    }
}
