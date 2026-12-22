package o;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ X(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [o.n0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
	at tmw3g7.w888ba.v3uzmn(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:17)
	at k46qp3.vk34n7.mye8t4(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:3)
	at jp2pm4.mye8t4.ur5k65(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:14)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:102)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:74)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:21)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:1)
	at bnppd2.aq9rv5.apply(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:44)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:32)
     */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                final MainActivity mainActivity = this.b;
                if (i != 0) {
                    if ("v2ray".equals(mainActivity.h)) {
                        mainActivity.m(false);
                        return;
                    } else {
                        new AlertDialog.Builder(mainActivity).setTitle("Profile link").setMessage("Include the SSH username and password?").setPositiveButton("Include", new X(mainActivity, 7)).setNegativeButton("Server only", new X(mainActivity, 8)).show();
                        return;
                    }
                }
                String[] strArr = MainActivity.e1;
                LinearLayout linearLayout = mainActivity.d1;
                if (linearLayout != null) {
                    mainActivity.c1.removeView(linearLayout);
                }
                mainActivity.d1 = null;
                final long[] jArr = {0};
                LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(1);
                linearLayout2.setBackgroundColor(-15920873);
                linearLayout2.setClickable(true);
                LinearLayout linearLayout3 = new LinearLayout(mainActivity);
                linearLayout3.setGravity(16);
                linearLayout3.setPadding(mainActivity.r(8), mainActivity.r(14), mainActivity.r(16), mainActivity.r(10));
                TextView textViewH0 = mainActivity.h0("←", 24, -1643021, true);
                textViewH0.setPadding(mainActivity.r(12), 0, mainActivity.r(16), 0);
                textViewH0.setOnClickListener(new Y(mainActivity, 27));
                linearLayout3.addView(textViewH0);
                LinearLayout linearLayout4 = new LinearLayout(mainActivity);
                linearLayout4.setOrientation(1);
                linearLayout4.addView(mainActivity.h0("Export profile", 20, -1643021, true));
                linearLayout4.addView(mainActivity.h0(AbstractC0024m.c(mainActivity.h), 12, -15084638, false));
                linearLayout3.addView(linearLayout4);
                linearLayout2.addView(linearLayout3);
                LinearLayout linearLayoutL = mainActivity.l();
                linearLayoutL.setPadding(mainActivity.r(16), mainActivity.r(4), mainActivity.r(16), mainActivity.r(16));
                LinearLayout linearLayoutH = mainActivity.h(linearLayoutL, "Profile");
                final EditText editTextY = mainActivity.y(linearLayoutH, "File name", "", 1);
                ArrayList arrayList = mainActivity.g;
                arrayList.remove(editTextY);
                editTextY.setText(mainActivity.a.b);
                final CheckBox checkBoxI = mainActivity.I(linearLayoutH, "Include my SSH username and password", false);
                if ("v2ray".equals(mainActivity.h)) {
                    checkBoxI.setVisibility(8);
                }
                LinearLayout linearLayoutH2 = mainActivity.h(linearLayoutL, "Protection");
                final Switch switchK0 = mainActivity.k0(linearLayoutH2, "Lock profile", "Users can connect but can't change the settings");
                arrayList.remove(switchK0);
                switchK0.setChecked(true);
                final LinearLayout linearLayoutL2 = mainActivity.l();
                linearLayoutH2.addView(linearLayoutL2);
                LinearLayout linearLayoutU = mainActivity.U(linearLayoutL2, "Hidden from users", true);
                final CheckBox checkBoxI2 = mainActivity.I(linearLayoutU, "Server, port, SNI, host & payload", true);
                final CheckBox checkBoxI3 = mainActivity.I(linearLayoutU, "SSH username & password", true);
                LinearLayout linearLayoutU2 = mainActivity.U(linearLayoutL2, "Restrictions", true);
                final CheckBox checkBoxI4 = mainActivity.I(linearLayoutU2, "Works on mobile data only", false);
                final CheckBox checkBoxI5 = mainActivity.I(linearLayoutU2, "Block rooted phones", false);
                final CheckBox checkBoxI6 = mainActivity.I(linearLayoutU2, "Lock to HWID", false);
                final LinearLayout linearLayoutL3 = mainActivity.l();
                final EditText editTextY2 = mainActivity.y(linearLayoutL3, "HWID(s), separate with commas", "", 1);
                arrayList.remove(editTextY2);
                TextView textViewK = mainActivity.K("Paste");
                final int i2 = 0;
                textViewK.setOnClickListener(new View.OnClickListener() { // from class: o.j0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditText editText = editTextY2;
                        MainActivity mainActivity2 = mainActivity;
                        switch (i2) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                ClipboardManager clipboardManager = (ClipboardManager) mainActivity2.getSystemService("clipboard");
                                if (clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip().getItemCount() > 0) {
                                    String strTrim = String.valueOf(clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(mainActivity2)).trim();
                                    String strA = AbstractC0042v0.a(editText);
                                    if (!strA.isEmpty()) {
                                        strTrim = strA + ", " + strTrim;
                                    }
                                    editText.setText(strTrim);
                                    break;
                                }
                                break;
                            default:
                                String[] strArr3 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.c0("Preview", editText.getText().toString());
                                break;
                        }
                    }
                });
                linearLayoutL3.addView(textViewK, mainActivity.D(0, 4, 6));
                linearLayoutL3.setVisibility(8);
                linearLayoutU2.addView(linearLayoutL3);
                checkBoxI6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.k0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        LinearLayout linearLayout5 = linearLayoutL3;
                        switch (i2) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                linearLayout5.setVisibility(z ? 0 : 8);
                                break;
                            default:
                                String[] strArr3 = MainActivity.e1;
                                linearLayout5.setVisibility(z ? 0 : 8);
                                break;
                        }
                    }
                });
                final CheckBox checkBoxI7 = mainActivity.I(linearLayoutU2, "Expiry date", false);
                final TextView textViewH1 = mainActivity.h0("Tap to choose", 13, -15084638, true);
                textViewH1.setPadding(mainActivity.r(36), 0, 0, mainActivity.r(6));
                textViewH1.setVisibility(8);
                linearLayoutU2.addView(textViewH1);
                textViewH1.setOnClickListener(new ViewOnClickListenerC0023l0(mainActivity, jArr, textViewH1, checkBoxI7, 0));
                checkBoxI7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.m0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        String[] strArr2 = MainActivity.e1;
                        MainActivity mainActivity2 = mainActivity;
                        mainActivity2.getClass();
                        int i3 = z ? 0 : 8;
                        TextView textView = textViewH1;
                        textView.setVisibility(i3);
                        long[] jArr2 = jArr;
                        if (z && jArr2[0] == 0) {
                            mainActivity2.J(jArr2, textView, checkBoxI7);
                        }
                        if (z) {
                            return;
                        }
                        jArr2[0] = 0;
                    }
                });
                final EditText editTextY3 = mainActivity.y(mainActivity.U(linearLayoutL2, "File password (optional)", false), "Password needed to import (files only, not cloud)", "", 128);
                arrayList.remove(editTextY3);
                final int i3 = 1;
                switchK0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.k0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        LinearLayout linearLayout5 = linearLayoutL2;
                        switch (i3) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                linearLayout5.setVisibility(z ? 0 : 8);
                                break;
                            default:
                                String[] strArr3 = MainActivity.e1;
                                linearLayout5.setVisibility(z ? 0 : 8);
                                break;
                        }
                    }
                });
                LinearLayout linearLayoutH3 = mainActivity.h(linearLayoutL, "Message for users");
                final EditText editTextY4 = mainActivity.y(linearLayoutH3, "Shown after import · HTML allowed", "", 131072);
                arrayList.remove(editTextY4);
                editTextY4.setSingleLine(false);
                editTextY4.setMinLines(3);
                TextView textViewK2 = mainActivity.K("Preview");
                final int i4 = 1;
                textViewK2.setOnClickListener(new View.OnClickListener() { // from class: o.j0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EditText editText = editTextY4;
                        MainActivity mainActivity2 = mainActivity;
                        switch (i4) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                ClipboardManager clipboardManager = (ClipboardManager) mainActivity2.getSystemService("clipboard");
                                if (clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip().getItemCount() > 0) {
                                    String strTrim = String.valueOf(clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(mainActivity2)).trim();
                                    String strA = AbstractC0042v0.a(editText);
                                    if (!strA.isEmpty()) {
                                        strTrim = strA + ", " + strTrim;
                                    }
                                    editText.setText(strTrim);
                                    break;
                                }
                                break;
                            default:
                                String[] strArr3 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.c0("Preview", editText.getText().toString());
                                break;
                        }
                    }
                });
                linearLayoutH3.addView(textViewK2, mainActivity.D(0, 6, 0));
                linearLayout2.addView(mainActivity.T(linearLayoutL), new LinearLayout.LayoutParams(-1, 0, 1.0f));
                LinearLayout linearLayout5 = new LinearLayout(mainActivity);
                linearLayout5.setBackgroundColor(-15328478);
                linearLayout5.setPadding(mainActivity.r(8), mainActivity.r(10), mainActivity.r(8), mainActivity.r(12));
                TextView textViewA = mainActivity.a(linearLayout5, "⤓", "Save", false);
                TextView textViewA2 = mainActivity.a(linearLayout5, "⇪", "Share", false);
                TextView textViewA3 = mainActivity.a(linearLayout5, "⧉", "Locked + open", false);
                TextView textViewA4 = mainActivity.a(linearLayout5, "☁", "Cloud link", true);
                linearLayout2.addView(linearLayout5);
                final ?? r2 = new Callable() { // from class: o.n0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String[] strArr2 = MainActivity.e1;
                        G g = new G();
                        g.a = true;
                        g.b = true;
                        g.c = true;
                        g.d = false;
                        long j = 0;
                        g.g = 0L;
                        g.h = 0L;
                        g.i = "";
                        g.j = "";
                        g.k = "";
                        g.l = "";
                        g.a = switchK0.isChecked();
                        g.b = checkBoxI2.isChecked();
                        g.c = checkBoxI3.isChecked();
                        g.e = g.a && checkBoxI4.isChecked();
                        g.f = g.a && checkBoxI5.isChecked();
                        if (g.a && checkBoxI7.isChecked()) {
                            j = jArr[0];
                        }
                        g.h = j;
                        g.i = (g.a && checkBoxI6.isChecked()) ? editTextY2.getText().toString() : "";
                        g.l = g.a ? editTextY3.getText().toString() : "";
                        g.d = checkBoxI.isChecked();
                        g.j = editTextY4.getText().toString();
                        g.k = AbstractC0042v0.a(editTextY);
                        return g;
                    }
                };
                final int i5 = 2;
                textViewA.setOnClickListener(new View.OnClickListener() { // from class: o.i0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final MainActivity mainActivity2 = mainActivity;
                        Callable callable = r2;
                        int i6 = 0;
                        switch (i5) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                mainActivity2.getClass();
                                final G g = (G) MainActivity.g(callable);
                                g.a = true;
                                final CallableC0027n0 callableC0027n0 = (CallableC0027n0) callable;
                                mainActivity2.P(g, false, new InterfaceC0048y0() { // from class: o.s0
                                    @Override // o.InterfaceC0048y0
                                    public final void a(H h) {
                                        String[] strArr3 = MainActivity.e1;
                                        MainActivity mainActivity3 = mainActivity2;
                                        mainActivity3.getClass();
                                        G g2 = g;
                                        mainActivity3.R(g2.k, "-locked", h.a, false);
                                        G g3 = (G) MainActivity.g(callableC0027n0);
                                        g3.a = false;
                                        g3.d = true;
                                        g3.l = "";
                                        mainActivity3.P(g3, false, new P(mainActivity3, g2, 0));
                                    }
                                });
                                break;
                            case 1:
                                String[] strArr3 = MainActivity.e1;
                                final MainActivity mainActivity3 = mainActivity;
                                mainActivity3.getClass();
                                final G g2 = (G) MainActivity.g(callable);
                                final long[] jArr2 = {0};
                                LinearLayout linearLayoutL4 = mainActivity3.l();
                                linearLayoutL4.setPadding(mainActivity3.r(20), mainActivity3.r(8), mainActivity3.r(20), 0);
                                linearLayoutL4.addView(mainActivity3.h0("How long should the link work?", 13, -7629666, false), mainActivity3.D(0, 0, 6));
                                final RadioGroup radioGroup = new RadioGroup(mainActivity3);
                                RadioButton radioButton = new RadioButton(mainActivity3);
                                final RadioButton radioButton2 = new RadioButton(mainActivity3);
                                final RadioButton radioButton3 = new RadioButton(mainActivity3);
                                radioButton.setText("Until I revoke it");
                                radioButton2.setText("One import only (link burns after use)");
                                radioButton3.setText("Until a date and time");
                                RadioButton[] radioButtonArr = {radioButton, radioButton2, radioButton3};
                                int i7 = 1;
                                int i8 = 0;
                                while (i8 < 3) {
                                    RadioButton radioButton4 = radioButtonArr[i8];
                                    radioButton4.setId(i7);
                                    radioGroup.addView(radioButton4);
                                    i8++;
                                    i7++;
                                }
                                radioGroup.check(radioButton2.getId());
                                linearLayoutL4.addView(radioGroup);
                                TextView textViewH2 = mainActivity3.h0("", 13, -15084638, true);
                                textViewH2.setPadding(mainActivity3.r(32), 0, 0, mainActivity3.r(4));
                                linearLayoutL4.addView(textViewH2);
                                radioButton3.setOnClickListener(new ViewOnClickListenerC0023l0(mainActivity3, jArr2, textViewH2, radioButton3, 2));
                                new AlertDialog.Builder(mainActivity3).setTitle("Create cloud link").setView(linearLayoutL4).setPositiveButton("Create", new DialogInterface.OnClickListener() { // from class: o.r0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface2, int i9) {
                                        int i10 = 1;
                                        String[] strArr4 = MainActivity.e1;
                                        MainActivity mainActivity4 = mainActivity3;
                                        mainActivity4.getClass();
                                        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                                        RadioButton radioButton5 = radioButton3;
                                        int id = radioButton5.getId();
                                        long[] jArr3 = jArr2;
                                        if (checkedRadioButtonId == id) {
                                            long j = jArr3[0];
                                            char[] cArr = L.a;
                                            if (j <= System.currentTimeMillis() / 1000) {
                                                mainActivity4.i0("Choose a future date for the link");
                                                return;
                                            }
                                        }
                                        G g3 = g2;
                                        g3.l = "";
                                        g3.m = true;
                                        g3.n = checkedRadioButtonId == radioButton2.getId();
                                        g3.g = checkedRadioButtonId == radioButton5.getId() ? jArr3[0] : 0L;
                                        mainActivity4.P(g3, true, new C0038t0(mainActivity4, i10));
                                    }
                                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                break;
                            case 2:
                                String[] strArr4 = MainActivity.e1;
                                mainActivity2.getClass();
                                G g3 = (G) MainActivity.g(callable);
                                mainActivity2.P(g3, false, new P(mainActivity2, g3, 1));
                                break;
                            default:
                                String[] strArr5 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.P((G) MainActivity.g(callable), false, new C0038t0(mainActivity2, i6));
                                break;
                        }
                    }
                });
                final int i6 = 3;
                textViewA2.setOnClickListener(new View.OnClickListener() { // from class: o.i0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final MainActivity mainActivity2 = mainActivity;
                        Callable callable = r2;
                        int i7 = 0;
                        switch (i6) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                mainActivity2.getClass();
                                final G g = (G) MainActivity.g(callable);
                                g.a = true;
                                final CallableC0027n0 callableC0027n0 = (CallableC0027n0) callable;
                                mainActivity2.P(g, false, new InterfaceC0048y0() { // from class: o.s0
                                    @Override // o.InterfaceC0048y0
                                    public final void a(H h) {
                                        String[] strArr3 = MainActivity.e1;
                                        MainActivity mainActivity3 = mainActivity2;
                                        mainActivity3.getClass();
                                        G g2 = g;
                                        mainActivity3.R(g2.k, "-locked", h.a, false);
                                        G g3 = (G) MainActivity.g(callableC0027n0);
                                        g3.a = false;
                                        g3.d = true;
                                        g3.l = "";
                                        mainActivity3.P(g3, false, new P(mainActivity3, g2, 0));
                                    }
                                });
                                break;
                            case 1:
                                String[] strArr3 = MainActivity.e1;
                                final MainActivity mainActivity3 = mainActivity;
                                mainActivity3.getClass();
                                final G g2 = (G) MainActivity.g(callable);
                                final long[] jArr2 = {0};
                                LinearLayout linearLayoutL4 = mainActivity3.l();
                                linearLayoutL4.setPadding(mainActivity3.r(20), mainActivity3.r(8), mainActivity3.r(20), 0);
                                linearLayoutL4.addView(mainActivity3.h0("How long should the link work?", 13, -7629666, false), mainActivity3.D(0, 0, 6));
                                final RadioGroup radioGroup = new RadioGroup(mainActivity3);
                                RadioButton radioButton = new RadioButton(mainActivity3);
                                final RadioButton radioButton2 = new RadioButton(mainActivity3);
                                final RadioButton radioButton3 = new RadioButton(mainActivity3);
                                radioButton.setText("Until I revoke it");
                                radioButton2.setText("One import only (link burns after use)");
                                radioButton3.setText("Until a date and time");
                                RadioButton[] radioButtonArr = {radioButton, radioButton2, radioButton3};
                                int i8 = 1;
                                int i9 = 0;
                                while (i9 < 3) {
                                    RadioButton radioButton4 = radioButtonArr[i9];
                                    radioButton4.setId(i8);
                                    radioGroup.addView(radioButton4);
                                    i9++;
                                    i8++;
                                }
                                radioGroup.check(radioButton2.getId());
                                linearLayoutL4.addView(radioGroup);
                                TextView textViewH2 = mainActivity3.h0("", 13, -15084638, true);
                                textViewH2.setPadding(mainActivity3.r(32), 0, 0, mainActivity3.r(4));
                                linearLayoutL4.addView(textViewH2);
                                radioButton3.setOnClickListener(new ViewOnClickListenerC0023l0(mainActivity3, jArr2, textViewH2, radioButton3, 2));
                                new AlertDialog.Builder(mainActivity3).setTitle("Create cloud link").setView(linearLayoutL4).setPositiveButton("Create", new DialogInterface.OnClickListener() { // from class: o.r0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface2, int i10) {
                                        int i11 = 1;
                                        String[] strArr4 = MainActivity.e1;
                                        MainActivity mainActivity4 = mainActivity3;
                                        mainActivity4.getClass();
                                        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                                        RadioButton radioButton5 = radioButton3;
                                        int id = radioButton5.getId();
                                        long[] jArr3 = jArr2;
                                        if (checkedRadioButtonId == id) {
                                            long j = jArr3[0];
                                            char[] cArr = L.a;
                                            if (j <= System.currentTimeMillis() / 1000) {
                                                mainActivity4.i0("Choose a future date for the link");
                                                return;
                                            }
                                        }
                                        G g3 = g2;
                                        g3.l = "";
                                        g3.m = true;
                                        g3.n = checkedRadioButtonId == radioButton2.getId();
                                        g3.g = checkedRadioButtonId == radioButton5.getId() ? jArr3[0] : 0L;
                                        mainActivity4.P(g3, true, new C0038t0(mainActivity4, i11));
                                    }
                                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                break;
                            case 2:
                                String[] strArr4 = MainActivity.e1;
                                mainActivity2.getClass();
                                G g3 = (G) MainActivity.g(callable);
                                mainActivity2.P(g3, false, new P(mainActivity2, g3, 1));
                                break;
                            default:
                                String[] strArr5 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.P((G) MainActivity.g(callable), false, new C0038t0(mainActivity2, i7));
                                break;
                        }
                    }
                });
                final int i7 = 0;
                textViewA3.setOnClickListener(new View.OnClickListener() { // from class: o.i0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final MainActivity mainActivity2 = mainActivity;
                        Callable callable = r2;
                        int i8 = 0;
                        switch (i7) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                mainActivity2.getClass();
                                final G g = (G) MainActivity.g(callable);
                                g.a = true;
                                final CallableC0027n0 callableC0027n0 = (CallableC0027n0) callable;
                                mainActivity2.P(g, false, new InterfaceC0048y0() { // from class: o.s0
                                    @Override // o.InterfaceC0048y0
                                    public final void a(H h) {
                                        String[] strArr3 = MainActivity.e1;
                                        MainActivity mainActivity3 = mainActivity2;
                                        mainActivity3.getClass();
                                        G g2 = g;
                                        mainActivity3.R(g2.k, "-locked", h.a, false);
                                        G g3 = (G) MainActivity.g(callableC0027n0);
                                        g3.a = false;
                                        g3.d = true;
                                        g3.l = "";
                                        mainActivity3.P(g3, false, new P(mainActivity3, g2, 0));
                                    }
                                });
                                break;
                            case 1:
                                String[] strArr3 = MainActivity.e1;
                                final MainActivity mainActivity3 = mainActivity;
                                mainActivity3.getClass();
                                final G g2 = (G) MainActivity.g(callable);
                                final long[] jArr2 = {0};
                                LinearLayout linearLayoutL4 = mainActivity3.l();
                                linearLayoutL4.setPadding(mainActivity3.r(20), mainActivity3.r(8), mainActivity3.r(20), 0);
                                linearLayoutL4.addView(mainActivity3.h0("How long should the link work?", 13, -7629666, false), mainActivity3.D(0, 0, 6));
                                final RadioGroup radioGroup = new RadioGroup(mainActivity3);
                                RadioButton radioButton = new RadioButton(mainActivity3);
                                final RadioButton radioButton2 = new RadioButton(mainActivity3);
                                final RadioButton radioButton3 = new RadioButton(mainActivity3);
                                radioButton.setText("Until I revoke it");
                                radioButton2.setText("One import only (link burns after use)");
                                radioButton3.setText("Until a date and time");
                                RadioButton[] radioButtonArr = {radioButton, radioButton2, radioButton3};
                                int i9 = 1;
                                int i10 = 0;
                                while (i10 < 3) {
                                    RadioButton radioButton4 = radioButtonArr[i10];
                                    radioButton4.setId(i9);
                                    radioGroup.addView(radioButton4);
                                    i10++;
                                    i9++;
                                }
                                radioGroup.check(radioButton2.getId());
                                linearLayoutL4.addView(radioGroup);
                                TextView textViewH2 = mainActivity3.h0("", 13, -15084638, true);
                                textViewH2.setPadding(mainActivity3.r(32), 0, 0, mainActivity3.r(4));
                                linearLayoutL4.addView(textViewH2);
                                radioButton3.setOnClickListener(new ViewOnClickListenerC0023l0(mainActivity3, jArr2, textViewH2, radioButton3, 2));
                                new AlertDialog.Builder(mainActivity3).setTitle("Create cloud link").setView(linearLayoutL4).setPositiveButton("Create", new DialogInterface.OnClickListener() { // from class: o.r0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface2, int i11) {
                                        int i12 = 1;
                                        String[] strArr4 = MainActivity.e1;
                                        MainActivity mainActivity4 = mainActivity3;
                                        mainActivity4.getClass();
                                        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                                        RadioButton radioButton5 = radioButton3;
                                        int id = radioButton5.getId();
                                        long[] jArr3 = jArr2;
                                        if (checkedRadioButtonId == id) {
                                            long j = jArr3[0];
                                            char[] cArr = L.a;
                                            if (j <= System.currentTimeMillis() / 1000) {
                                                mainActivity4.i0("Choose a future date for the link");
                                                return;
                                            }
                                        }
                                        G g3 = g2;
                                        g3.l = "";
                                        g3.m = true;
                                        g3.n = checkedRadioButtonId == radioButton2.getId();
                                        g3.g = checkedRadioButtonId == radioButton5.getId() ? jArr3[0] : 0L;
                                        mainActivity4.P(g3, true, new C0038t0(mainActivity4, i12));
                                    }
                                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                break;
                            case 2:
                                String[] strArr4 = MainActivity.e1;
                                mainActivity2.getClass();
                                G g3 = (G) MainActivity.g(callable);
                                mainActivity2.P(g3, false, new P(mainActivity2, g3, 1));
                                break;
                            default:
                                String[] strArr5 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.P((G) MainActivity.g(callable), false, new C0038t0(mainActivity2, i8));
                                break;
                        }
                    }
                });
                final int i8 = 1;
                textViewA4.setOnClickListener(new View.OnClickListener() { // from class: o.i0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final MainActivity mainActivity2 = mainActivity;
                        Callable callable = r2;
                        int i9 = 0;
                        switch (i8) {
                            case 0:
                                String[] strArr2 = MainActivity.e1;
                                mainActivity2.getClass();
                                final G g = (G) MainActivity.g(callable);
                                g.a = true;
                                final CallableC0027n0 callableC0027n0 = (CallableC0027n0) callable;
                                mainActivity2.P(g, false, new InterfaceC0048y0() { // from class: o.s0
                                    @Override // o.InterfaceC0048y0
                                    public final void a(H h) {
                                        String[] strArr3 = MainActivity.e1;
                                        MainActivity mainActivity3 = mainActivity2;
                                        mainActivity3.getClass();
                                        G g2 = g;
                                        mainActivity3.R(g2.k, "-locked", h.a, false);
                                        G g3 = (G) MainActivity.g(callableC0027n0);
                                        g3.a = false;
                                        g3.d = true;
                                        g3.l = "";
                                        mainActivity3.P(g3, false, new P(mainActivity3, g2, 0));
                                    }
                                });
                                break;
                            case 1:
                                String[] strArr3 = MainActivity.e1;
                                final MainActivity mainActivity3 = mainActivity;
                                mainActivity3.getClass();
                                final G g2 = (G) MainActivity.g(callable);
                                final long[] jArr2 = {0};
                                LinearLayout linearLayoutL4 = mainActivity3.l();
                                linearLayoutL4.setPadding(mainActivity3.r(20), mainActivity3.r(8), mainActivity3.r(20), 0);
                                linearLayoutL4.addView(mainActivity3.h0("How long should the link work?", 13, -7629666, false), mainActivity3.D(0, 0, 6));
                                final RadioGroup radioGroup = new RadioGroup(mainActivity3);
                                RadioButton radioButton = new RadioButton(mainActivity3);
                                final RadioButton radioButton2 = new RadioButton(mainActivity3);
                                final RadioButton radioButton3 = new RadioButton(mainActivity3);
                                radioButton.setText("Until I revoke it");
                                radioButton2.setText("One import only (link burns after use)");
                                radioButton3.setText("Until a date and time");
                                RadioButton[] radioButtonArr = {radioButton, radioButton2, radioButton3};
                                int i10 = 1;
                                int i11 = 0;
                                while (i11 < 3) {
                                    RadioButton radioButton4 = radioButtonArr[i11];
                                    radioButton4.setId(i10);
                                    radioGroup.addView(radioButton4);
                                    i11++;
                                    i10++;
                                }
                                radioGroup.check(radioButton2.getId());
                                linearLayoutL4.addView(radioGroup);
                                TextView textViewH2 = mainActivity3.h0("", 13, -15084638, true);
                                textViewH2.setPadding(mainActivity3.r(32), 0, 0, mainActivity3.r(4));
                                linearLayoutL4.addView(textViewH2);
                                radioButton3.setOnClickListener(new ViewOnClickListenerC0023l0(mainActivity3, jArr2, textViewH2, radioButton3, 2));
                                new AlertDialog.Builder(mainActivity3).setTitle("Create cloud link").setView(linearLayoutL4).setPositiveButton("Create", new DialogInterface.OnClickListener() { // from class: o.r0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface2, int i12) {
                                        int i13 = 1;
                                        String[] strArr4 = MainActivity.e1;
                                        MainActivity mainActivity4 = mainActivity3;
                                        mainActivity4.getClass();
                                        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                                        RadioButton radioButton5 = radioButton3;
                                        int id = radioButton5.getId();
                                        long[] jArr3 = jArr2;
                                        if (checkedRadioButtonId == id) {
                                            long j = jArr3[0];
                                            char[] cArr = L.a;
                                            if (j <= System.currentTimeMillis() / 1000) {
                                                mainActivity4.i0("Choose a future date for the link");
                                                return;
                                            }
                                        }
                                        G g3 = g2;
                                        g3.l = "";
                                        g3.m = true;
                                        g3.n = checkedRadioButtonId == radioButton2.getId();
                                        g3.g = checkedRadioButtonId == radioButton5.getId() ? jArr3[0] : 0L;
                                        mainActivity4.P(g3, true, new C0038t0(mainActivity4, i13));
                                    }
                                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                break;
                            case 2:
                                String[] strArr4 = MainActivity.e1;
                                mainActivity2.getClass();
                                G g3 = (G) MainActivity.g(callable);
                                mainActivity2.P(g3, false, new P(mainActivity2, g3, 1));
                                break;
                            default:
                                String[] strArr5 = MainActivity.e1;
                                mainActivity2.getClass();
                                mainActivity2.P((G) MainActivity.g(callable), false, new C0038t0(mainActivity2, i9));
                                break;
                        }
                    }
                });
                mainActivity.d1 = linearLayout2;
                mainActivity.c1.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
                return;
            case 1:
                String[] strArr2 = MainActivity.e1;
                this.b.finish();
                return;
            case 2:
                String[] strArr3 = MainActivity.e1;
                this.b.Y(i);
                return;
            case 3:
                MainActivity mainActivity2 = this.b;
                String[] strArr4 = MainActivity.e1;
                mainActivity2.getClass();
                synchronized (AbstractC0022l.class) {
                    mainActivity2.getSharedPreferences("onex", 0).edit().remove("profiles").remove("config").apply();
                }
                mainActivity2.getSharedPreferences("onessh_settings", 0).edit().putBoolean("vpn", true).putString("bypass", "").putInt("socks", 1080).putInt("http", 8080).putBoolean("share", false).putBoolean("udp", true).putInt("udpgw", 7300).putBoolean("ping", false).putInt("pingsec", 10).apply();
                i1.e(mainActivity2);
                mainActivity2.B();
                mainActivity2.u(AbstractC0022l.p(mainActivity2));
                mainActivity2.M();
                mainActivity2.m0();
                mainActivity2.d0(0);
                mainActivity2.i0("All data cleared");
                return;
            case 4:
                String[] strArr5 = MainActivity.e1;
                MainActivity mainActivity3 = this.b;
                mainActivity3.getClass();
                try {
                    mainActivity3.startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + mainActivity3.getPackageName())));
                    return;
                } catch (Exception unused) {
                    try {
                        mainActivity3.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            case 5:
                String[] strArr6 = MainActivity.e1;
                this.b.j0();
                return;
            case 6:
                String[] strArr7 = MainActivity.e1;
                MainActivity mainActivity4 = this.b;
                mainActivity4.getClass();
                i1.e(mainActivity4);
                mainActivity4.m0();
                return;
            case 7:
                String[] strArr8 = MainActivity.e1;
                this.b.m(true);
                return;
            case 8:
                String[] strArr9 = MainActivity.e1;
                this.b.m(false);
                return;
            case 9:
                String[] strArr10 = MainActivity.e1;
                MainActivity mainActivity5 = this.b;
                if (i == 0) {
                    ClipData primaryClip = ((ClipboardManager) mainActivity5.getSystemService("clipboard")).getPrimaryClip();
                    if (primaryClip == null || primaryClip.getItemCount() == 0) {
                        mainActivity5.i0("Clipboard is empty");
                        return;
                    } else {
                        CharSequence charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(mainActivity5);
                        mainActivity5.d(charSequenceCoerceToText == null ? "" : charSequenceCoerceToText.toString());
                        return;
                    }
                }
                mainActivity5.getClass();
                if (i == 1) {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("*/*");
                    mainActivity5.startActivityForResult(intent, 3);
                    return;
                }
                LinearLayout linearLayout6 = new LinearLayout(mainActivity5);
                linearLayout6.setOrientation(1);
                linearLayout6.setPadding(mainActivity5.r(20), mainActivity5.r(8), mainActivity5.r(20), 0);
                EditText editText = new EditText(mainActivity5);
                editText.setHint("Link or code");
                editText.setSingleLine(true);
                linearLayout6.addView(editText);
                TextView textView = new TextView(mainActivity5);
                textView.setText("Paste the cloud link or the import code you were given.");
                linearLayout6.addView(textView);
                new AlertDialog.Builder(mainActivity5).setTitle("Import from Cloud Link").setView(linearLayout6).setPositiveButton("Import", new DialogInterfaceOnClickListenerC0029o0(mainActivity5, editText, 0)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 10:
                String[] strArr11 = MainActivity.e1;
                MainActivity mainActivity6 = this.b;
                mainActivity6.getClass();
                String strA = AbstractC0022l.a(mainActivity6);
                if (!strA.isEmpty()) {
                    AbstractC0022l.h(mainActivity6, strA);
                }
                mainActivity6.u(AbstractC0022l.p(mainActivity6));
                mainActivity6.M();
                mainActivity6.i0("Profile removed");
                return;
            default:
                String[] strArr12 = MainActivity.e1;
                MainActivity mainActivity7 = this.b;
                mainActivity7.getClass();
                i1.e(mainActivity7);
                mainActivity7.m0();
                return;
        }
    }
}
