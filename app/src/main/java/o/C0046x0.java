package o;

import android.text.Editable;
import android.text.TextWatcher;
import net.onessh.onex.MainActivity;

/* JADX INFO: renamed from: o.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046x0 implements TextWatcher {
    public final /* synthetic */ MainActivity a;

    public C0046x0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String[] strArr = MainActivity.e1;
        this.a.q();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
