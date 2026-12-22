package o;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.onessh.onex.MainActivity;
import net.onessh.onex.TunnelService;
import org.json.JSONObject;

/* JADX INFO: renamed from: o.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0004c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC0004c(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                RandomAccessFile randomAccessFile = (RandomAccessFile) obj2;
                try {
                    Thread.sleep(10000L);
                    break;
                } catch (InterruptedException unused) {
                }
                try {
                    randomAccessFile.close();
                    break;
                } catch (IOException unused2) {
                }
                ((File) obj).delete();
                break;
            case 1:
                I i = (I) obj;
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.getClass();
                try {
                    byte[] bArrA = F.a((String) i.a);
                    if (bArrA.length > 5 && (bArrA[4] & 2) != 0) {
                        mainActivity.f((String) i.a, (String) i.b, (byte[]) i.c);
                    }
                    break;
                } catch (Exception unused3) {
                }
                new Thread(new V(mainActivity, (String) i.a, (String) null, (byte[]) i.c, (String) i.b)).start();
                break;
            case 2:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity2 = (MainActivity) obj2;
                mainActivity2.getClass();
                J j = (J) obj;
                A0 a0 = j.a;
                mainActivity2.Q();
                mainActivity2.O0 = false;
                AbstractC0022l.b(mainActivity2, a0);
                mainActivity2.u(AbstractC0022l.p(mainActivity2));
                mainActivity2.M();
                StringBuilder sb = new StringBuilder();
                sb.append(j.c ? "🔒 " : "");
                sb.append(j.a.b.isEmpty() ? j.c ? "Locked config" : "Config" : j.a.b);
                sb.append(" imported");
                String string = sb.toString();
                String str = j.b;
                if (str == null || str.trim().isEmpty()) {
                    mainActivity2.i0(string);
                } else {
                    mainActivity2.c0(string, j.b);
                }
                break;
            case 3:
                String[] strArr3 = MainActivity.e1;
                ((InterfaceC0048y0) obj2).a((H) obj);
                break;
            case 4:
                Activity activity = (Activity) obj2;
                if (!activity.isFinishing()) {
                    float f = activity.getResources().getDisplayMetrics().density;
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    float f2 = 24.0f * f;
                    float f3 = 6.0f * f;
                    linearLayout.setPadding(Math.round(f2), Math.round(22.0f * f), Math.round(f2), Math.round(f3));
                    TextView textView = new TextView(activity);
                    textView.setText("MESSAGE");
                    textView.setTextSize(11.0f);
                    textView.setLetterSpacing(0.14f);
                    textView.setTextColor(-15084638);
                    Typeface typeface = Typeface.DEFAULT_BOLD;
                    textView.setTypeface(typeface);
                    linearLayout.addView(textView);
                    TextView textView2 = new TextView(activity);
                    JSONObject jSONObject = (JSONObject) obj;
                    textView2.setText(jSONObject.optString("title", "OneSSH"));
                    textView2.setTextSize(21.0f);
                    textView2.setTextColor(-1643021);
                    textView2.setTypeface(typeface);
                    textView2.setPadding(0, Math.round(f3), 0, Math.round(10.0f * f));
                    linearLayout.addView(textView2);
                    TextView textView3 = new TextView(activity);
                    textView3.setText(AbstractC0050z0.d(jSONObject.optString("message", "")));
                    textView3.setTextSize(15.0f);
                    textView3.setTextColor(-1643021);
                    textView3.setLineSpacing(4.0f * f, 1.0f);
                    linearLayout.addView(textView3);
                    String strOptString = jSONObject.optString("date", "");
                    if (!strOptString.isEmpty()) {
                        TextView textView4 = new TextView(activity);
                        textView4.setText(strOptString);
                        textView4.setTextSize(12.0f);
                        textView4.setTextColor(-7629666);
                        textView4.setPadding(0, Math.round(f * 12.0f), 0, 0);
                        linearLayout.addView(textView4);
                    }
                    new AlertDialog.Builder(activity).setView(linearLayout).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show().getButton(-1).setTextColor(-15084638);
                    break;
                }
                break;
            case 5:
                A0 a1 = (A0) obj;
                int i2 = TunnelService.m;
                TunnelService tunnelService = (TunnelService) obj2;
                tunnelService.getClass();
                try {
                    Thread.sleep(4000L);
                    while (tunnelService.c) {
                        String strA = L.a(tunnelService, a1, a1.O);
                        if (strA == null) {
                            strA = L.f(tunnelService, a1);
                        }
                        if (strA != null) {
                            Z0.b("⛔ " + strA);
                            String strA2 = AbstractC0022l.a(tunnelService);
                            if (!strA2.isEmpty()) {
                                AbstractC0022l.h(tunnelService, strA2);
                            }
                            tunnelService.d();
                        } else {
                            for (int i3 = 0; i3 < 60 && tunnelService.c; i3++) {
                                Thread.sleep(60000L);
                            }
                        }
                    }
                } catch (InterruptedException unused4) {
                    return;
                }
                break;
            case 6:
                T0 t0 = (T0) obj;
                int i4 = TunnelService.m;
                TunnelService tunnelService2 = (TunnelService) obj2;
                tunnelService2.getClass();
                try {
                    A0 a2 = tunnelService2.b;
                    a2.D = tunnelService2.e.a(tunnelService2, a2);
                    t0.b();
                } catch (Exception e) {
                    Z0.b(e.getMessage());
                    tunnelService2.d();
                    return;
                }
                break;
            default:
                Toast.makeText((Context) obj2, (String) obj, 0).show();
                break;
        }
    }
}
