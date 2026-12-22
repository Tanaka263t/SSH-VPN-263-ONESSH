package o;

import android.app.Activity;
import android.content.DialogInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ JSONObject c;

    public /* synthetic */ e1(Activity activity, JSONObject jSONObject, int i) {
        this.a = i;
        this.b = activity;
        this.c = jSONObject;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                h1.b(this.b, this.c);
                break;
            case 1:
                h1.b(this.b, this.c);
                break;
            default:
                this.b.getSharedPreferences("onessh_update", 0).edit().putLong("later_" + this.c.optLong("versionCode"), System.currentTimeMillis() + 72000000).apply();
                break;
        }
    }
}
