package o;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.jcraft.jsch.Argon2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ Y(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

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
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i = 12;
        int i2 = 2;
        final int i3 = 0;
        boolean zIsEmpty = true;
        zIsEmpty = true;
        zIsEmpty = true;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                this.b.d0(0);
                return;
            case 1:
                MainActivity mainActivity = this.b;
                mainActivity.s("SOCKS5 port", "Local port of the SOCKS5 proxy.", mainActivity.m0, true);
                return;
            case 2:
                MainActivity mainActivity2 = this.b;
                mainActivity2.s("HTTP proxy port", "Local port of the HTTP proxy.", mainActivity2.n0, true);
                return;
            case 3:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity3 = this.b;
                if (mainActivity3.a0()) {
                    return;
                }
                mainActivity3.z0.toggle();
                return;
            case 4:
                String[] strArr3 = MainActivity.e1;
                MainActivity mainActivity4 = this.b;
                mainActivity4.getClass();
                ArrayList arrayListO = AbstractC0022l.o();
                if (arrayListO.isEmpty()) {
                    mainActivity4.i0("Turn on your hotspot first");
                    return;
                }
                mainActivity4.o("Proxy", ((String) arrayListO.get(0)) + ":" + MainActivity.G(mainActivity4.n0, 8080));
                return;
            case 5:
                String[] strArr4 = MainActivity.e1;
                MainActivity mainActivity5 = this.b;
                ((ClipboardManager) mainActivity5.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("HWID", L.b(mainActivity5)));
                mainActivity5.i0("Hardware ID copied");
                return;
            case 6:
                String[] strArr5 = MainActivity.e1;
                MainActivity mainActivity6 = this.b;
                mainActivity6.getClass();
                h1.a(mainActivity6, true, false);
                return;
            case 7:
                String[] strArr6 = MainActivity.e1;
                MainActivity mainActivity7 = this.b;
                if (mainActivity7.a0()) {
                    return;
                }
                mainActivity7.y0.toggle();
                return;
            case 8:
                String[] strArr7 = MainActivity.e1;
                MainActivity mainActivity8 = this.b;
                if (mainActivity8.a0()) {
                    return;
                }
                mainActivity8.p0.toggle();
                return;
            case 9:
                MainActivity mainActivity9 = this.b;
                mainActivity9.s("UDPGW port", "Port of badvpn-udpgw on your server (usually 7300). Used for WhatsApp/Telegram calls, games and other UDP apps.", mainActivity9.o0, true);
                return;
            case 10:
                String[] strArr8 = MainActivity.e1;
                this.b.d0(3);
                return;
            case 11:
                String[] strArr9 = MainActivity.e1;
                MainActivity mainActivity10 = this.b;
                if (mainActivity10.a0()) {
                    return;
                }
                mainActivity10.q0.toggle();
                return;
            case 12:
                MainActivity mainActivity11 = this.b;
                mainActivity11.s("Ping interval", "Seconds between pings (3 or more). Shorter keeps weak lines alive better.", mainActivity11.r0, true);
                return;
            case 13:
                MainActivity mainActivity12 = this.b;
                mainActivity12.s("Excluded apps", "Package names of apps that should skip the VPN, separated by commas.", mainActivity12.l0, false);
                return;
            case 14:
                String[] strArr10 = MainActivity.e1;
                this.b.j0();
                return;
            case 15:
                MainActivity mainActivity13 = this.b;
                String[] strArr11 = MainActivity.e1;
                mainActivity13.getClass();
                if (!"stopped".equals(Z0.c)) {
                    mainActivity13.i0("Disconnect first");
                    return;
                }
                LinearLayout linearLayoutL = mainActivity13.l();
                int i4 = 18;
                linearLayoutL.setPadding(mainActivity13.r(18), mainActivity13.r(6), mainActivity13.r(18), mainActivity13.r(6));
                AlertDialog[] alertDialogArr = new AlertDialog[1];
                int i5 = 0;
                while (i5 < 3) {
                    String[] strArr12 = MainActivity.g1[i5];
                    LinearLayout linearLayout = new LinearLayout(mainActivity13);
                    linearLayout.setGravity(16);
                    linearLayout.setPadding(mainActivity13.r(14), mainActivity13.r(i), mainActivity13.r(14), mainActivity13.r(i));
                    linearLayout.setBackground(mainActivity13.O(-15328478, mainActivity13.r(14), -14275272));
                    TextView textViewH0 = mainActivity13.h0(strArr12[3], i4, -16379366, true);
                    textViewH0.setGravity(17);
                    textViewH0.setBackground(mainActivity13.O(MainActivity.h1[i5], mainActivity13.r(i), 0));
                    linearLayout.addView(textViewH0, new LinearLayout.LayoutParams(mainActivity13.r(42), mainActivity13.r(42)));
                    LinearLayout linearLayoutL2 = mainActivity13.l();
                    linearLayoutL2.setPadding(mainActivity13.r(14), 0, 0, 0);
                    linearLayoutL2.addView(mainActivity13.h0(strArr12[1], 16, -1643021, true));
                    linearLayoutL2.addView(mainActivity13.h0(strArr12[2], i, -7629666, false), mainActivity13.D(0, 2, 0));
                    linearLayout.addView(linearLayoutL2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    linearLayout.addView(mainActivity13.h0("›", 22, -7629666, false));
                    linearLayout.setOnClickListener(new Q(mainActivity13, alertDialogArr, strArr12, 2));
                    linearLayoutL.addView(linearLayout, mainActivity13.D(0, 0, 10));
                    i5++;
                    i4 = 18;
                    i = 12;
                }
                alertDialogArr[0] = new AlertDialog.Builder(mainActivity13).setTitle("New profile").setView(linearLayoutL).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case Argon2.V10 /* 16 */:
                String[] strArr13 = MainActivity.e1;
                final MainActivity mainActivity14 = this.b;
                mainActivity14.getClass();
                PopupMenu popupMenu = new PopupMenu(mainActivity14, view);
                popupMenu.getMenu().add(0, 1, 0, "Import config");
                popupMenu.getMenu().add(0, 2, 1, "Export config");
                final int i6 = zIsEmpty ? 1 : 0;
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o.a0
                    /* JADX WARN: Code duplicated, block: B:23:0x0087 */
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        String str2;
                        switch (i6) {
                            case 0:
                                MainActivity mainActivity15 = mainActivity14;
                                String[] strArr14 = MainActivity.e1;
                                mainActivity15.getClass();
                                if (menuItem.getItemId() != 1) {
                                    if (!"stopped".equals(Z0.c)) {
                                        mainActivity15.i0("Disconnect first");
                                    } else {
                                        new AlertDialog.Builder(mainActivity15).setTitle("Clear all data").setMessage("Delete every profile, reset all settings and the usage totals?\n\nThis can't be undone.").setPositiveButton("Clear", new X(mainActivity15, 3)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                    }
                                } else if ("stopped".equals(Z0.c)) {
                                    mainActivity15.S();
                                    A0 a0 = new A0();
                                    AbstractC0022l.d(mainActivity15, a0);
                                    if (mainActivity15.a.b.isEmpty()) {
                                        str2 = "Profile";
                                    } else {
                                        A0 a1 = mainActivity15.a;
                                        if (a1.j) {
                                            str2 = "Profile";
                                        } else {
                                            str2 = a1.b;
                                        }
                                    }
                                    a0.b = str2;
                                    AbstractC0022l.v(mainActivity15, a0);
                                    mainActivity15.u(a0);
                                    mainActivity15.M();
                                }
                                break;
                            default:
                                MainActivity mainActivity16 = mainActivity14;
                                String[] strArr15 = MainActivity.e1;
                                mainActivity16.getClass();
                                if (menuItem.getItemId() != 1) {
                                    mainActivity16.t();
                                } else if (!"stopped".equals(Z0.c)) {
                                    mainActivity16.i0("Disconnect first");
                                } else {
                                    new AlertDialog.Builder(mainActivity16).setTitle("Import config").setItems(new CharSequence[]{"Paste from clipboard", "Open file (.onessh)", "Import from Cloud Link"}, new X(mainActivity16, 9)).show();
                                }
                                break;
                        }
                        return true;
                    }
                });
                popupMenu.show();
                return;
            case 17:
                String[] strArr14 = MainActivity.e1;
                MainActivity mainActivity15 = this.b;
                mainActivity15.getClass();
                new AlertDialog.Builder(mainActivity15).setMessage("Reset the total uplink and downlink to zero?").setPositiveButton("Reset", new X(mainActivity15, 11)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 18:
                String[] strArr15 = MainActivity.e1;
                MainActivity mainActivity16 = this.b;
                ((ClipboardManager) mainActivity16.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("OneSSH log", Z0.a().replace("[html] ", "").replaceAll("<[^>]+>", "").replace("&amp;", "&")));
                mainActivity16.i0("Log copied");
                return;
            case Argon2.V13 /* 19 */:
                MainActivity mainActivity17 = this.b;
                String[] strArr16 = MainActivity.e1;
                mainActivity17.getClass();
                ArrayDeque arrayDeque = Z0.a;
                synchronized (Z0.class) {
                    Z0.a.clear();
                }
                mainActivity17.B0.setText("");
                return;
            case 20:
                String[] strArr17 = MainActivity.e1;
                MainActivity mainActivity18 = this.b;
                mainActivity18.getClass();
                new AlertDialog.Builder(mainActivity18).setTitle("Remove profile?").setMessage("The locked profile will be deleted from this phone.").setPositiveButton("Remove", new X(mainActivity18, 10)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 21:
                String[] strArr18 = MainActivity.e1;
                this.b.d0(0);
                return;
            case 22:
                MainActivity mainActivity19 = this.b;
                String[] strArr19 = MainActivity.e1;
                mainActivity19.getClass();
                if ("stopped".equals(Z0.c)) {
                    A0 a0L = mainActivity19.L();
                    if (!a0L.j) {
                        LinkedHashMap linkedHashMapX = AbstractC0022l.x(a0L.r);
                        if (!"json".equals(linkedHashMapX.get("proto")) ? !(linkedHashMapX.get("address") == null || ((String) linkedHashMapX.get("address")).isEmpty()) : a0L.r.trim().length() >= 3) {
                            zIsEmpty = false;
                        }
                        if (!"v2ray".equals(a0L.a)) {
                            zIsEmpty = ("ssh".equals(a0L.a) ? a0L.c : a0L.s).isEmpty();
                        }
                        if (zIsEmpty) {
                            if ("v2ray".equals(a0L.a)) {
                                str = "Enter the server address first";
                            } else {
                                str = "ssh".equals(a0L.a) ? "Enter the SSH host first" : "Enter the server first";
                            }
                        } else if (a0L.b.isEmpty()) {
                            a0L.b = MainActivity.b(a0L);
                        }
                    }
                    if (mainActivity19.z()) {
                        AbstractC0022l.b(mainActivity19, a0L);
                    } else {
                        AbstractC0022l.v(mainActivity19, a0L);
                    }
                    mainActivity19.O0 = false;
                    mainActivity19.u(AbstractC0022l.p(mainActivity19));
                    mainActivity19.M();
                    mainActivity19.i0("Profile saved");
                    mainActivity19.d0(0);
                    return;
                }
                str = "Disconnect first";
                mainActivity19.i0(str);
                return;
            case 23:
                String[] strArr20 = MainActivity.e1;
                final MainActivity mainActivity20 = this.b;
                mainActivity20.getClass();
                PopupMenu popupMenu2 = new PopupMenu(mainActivity20, view);
                popupMenu2.getMenu().add(0, 1, 0, "Reset profile");
                popupMenu2.getMenu().add(0, 2, 1, "Clear all data");
                popupMenu2.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o.a0
                    /* JADX WARN: Code duplicated, block: B:23:0x0087 */
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        String str2;
                        switch (i3) {
                            case 0:
                                MainActivity mainActivity110 = mainActivity20;
                                String[] strArr110 = MainActivity.e1;
                                mainActivity110.getClass();
                                if (menuItem.getItemId() != 1) {
                                    if (!"stopped".equals(Z0.c)) {
                                        mainActivity110.i0("Disconnect first");
                                    } else {
                                        new AlertDialog.Builder(mainActivity110).setTitle("Clear all data").setMessage("Delete every profile, reset all settings and the usage totals?\n\nThis can't be undone.").setPositiveButton("Clear", new X(mainActivity110, 3)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                                    }
                                } else if ("stopped".equals(Z0.c)) {
                                    mainActivity110.S();
                                    A0 a0 = new A0();
                                    AbstractC0022l.d(mainActivity110, a0);
                                    if (mainActivity110.a.b.isEmpty()) {
                                        str2 = "Profile";
                                    } else {
                                        A0 a1 = mainActivity110.a;
                                        if (a1.j) {
                                            str2 = "Profile";
                                        } else {
                                            str2 = a1.b;
                                        }
                                    }
                                    a0.b = str2;
                                    AbstractC0022l.v(mainActivity110, a0);
                                    mainActivity110.u(a0);
                                    mainActivity110.M();
                                }
                                break;
                            default:
                                MainActivity mainActivity111 = mainActivity20;
                                String[] strArr111 = MainActivity.e1;
                                mainActivity111.getClass();
                                if (menuItem.getItemId() != 1) {
                                    mainActivity111.t();
                                } else if (!"stopped".equals(Z0.c)) {
                                    mainActivity111.i0("Disconnect first");
                                } else {
                                    new AlertDialog.Builder(mainActivity111).setTitle("Import config").setItems(new CharSequence[]{"Paste from clipboard", "Open file (.onessh)", "Import from Cloud Link"}, new X(mainActivity111, 9)).show();
                                }
                                break;
                        }
                        return true;
                    }
                });
                popupMenu2.show();
                return;
            case 24:
                MainActivity mainActivity21 = this.b;
                if (mainActivity21.a.j) {
                    return;
                }
                new AlertDialog.Builder(mainActivity21).setTitle("SSH mode").setItems(MainActivity.e1, new X(mainActivity21, i2)).show();
                return;
            case 25:
                final MainActivity mainActivity22 = this.b;
                if (mainActivity22.a.j) {
                    return;
                }
                LinearLayout linearLayoutL3 = mainActivity22.l();
                linearLayoutL3.setPadding(mainActivity22.r(20), mainActivity22.r(4), mainActivity22.r(20), mainActivity22.r(8));
                final int[] iArr = {0};
                final int[] iArr2 = {0};
                final int[] iArr3 = {0};
                mainActivity22.k(linearLayoutL3, "Payload", MainActivity.s1, iArr);
                linearLayoutL3.addView(mainActivity22.h0("Host (bug host, e.g. on.onessh.net)", 12, -7629666, false), mainActivity22.D(0, 8, 4));
                final EditText editText = new EditText(mainActivity22);
                editText.setSingleLine(true);
                editText.setInputType(17);
                editText.setText(mainActivity22.W.getText().toString().trim());
                editText.setTextColor(-1643021);
                editText.setBackground(mainActivity22.O(-15789029, mainActivity22.r(10), -14275272));
                editText.setPadding(mainActivity22.r(14), mainActivity22.r(10), mainActivity22.r(14), mainActivity22.r(10));
                linearLayoutL3.addView(editText);
                mainActivity22.k(linearLayoutL3, "Request method", MainActivity.q1, iArr2);
                mainActivity22.k(linearLayoutL3, "Injection method", MainActivity.r1, iArr3);
                final CheckBox checkBoxI = mainActivity22.I(linearLayoutL3, "Front query", false);
                final CheckBox checkBoxI2 = mainActivity22.I(linearLayoutL3, "Back query", false);
                final CheckBox checkBoxI3 = mainActivity22.I(linearLayoutL3, "Online host", false);
                final CheckBox checkBoxI4 = mainActivity22.I(linearLayoutL3, "Reverse proxy", false);
                final CheckBox checkBoxI5 = mainActivity22.I(linearLayoutL3, "User agent", false);
                final CheckBox checkBoxI6 = mainActivity22.I(linearLayoutL3, "WebSocket", true);
                final CheckBox checkBoxI7 = mainActivity22.I(linearLayoutL3, "Keep-alive", false);
                new AlertDialog.Builder(mainActivity22).setTitle("Payload generator").setView(mainActivity22.T(linearLayoutL3)).setPositiveButton("Save payload", new DialogInterface.OnClickListener() { // from class: o.g0
                    /* JADX WARN: Code duplicated, block: B:49:0x0131 */
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i7) {
                        String string;
                        String string2;
                        String str2;
                        String[] strArr21 = MainActivity.e1;
                        MainActivity mainActivity23 = mainActivity22;
                        mainActivity23.getClass();
                        String strTrim = editText.getText().toString().trim();
                        if (strTrim.isEmpty()) {
                            strTrim = "[host]";
                        }
                        String str3 = MainActivity.q1[iArr2[0]];
                        if (checkBoxI.isChecked()) {
                            string = "/?" + strTrim + "@";
                        } else {
                            string = "/";
                        }
                        if (checkBoxI2.isChecked()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(string);
                            sb.append(string.contains("?") ? "&" : "?");
                            sb.append(strTrim);
                            string = sb.toString();
                        }
                        boolean zEquals = "CONNECT".equals(str3);
                        int[] iArr4 = iArr3;
                        if (zEquals) {
                            string = "[host_port]";
                        } else if (iArr4[0] == 1) {
                            string = "http://" + strTrim + string;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr5 = iArr;
                        if (iArr5[0] == 2) {
                            sb2.append("GET http://");
                            sb2.append(strTrim);
                            sb2.append("/ HTTP/1.1[crlf]Host: ");
                            sb2.append(strTrim);
                            sb2.append("[crlf][crlf]");
                        }
                        sb2.append(str3);
                        sb2.append(' ');
                        sb2.append(string);
                        sb2.append(" HTTP/1.1[crlf]Host: ");
                        sb2.append(iArr4[0] != 2 ? strTrim : "[host]");
                        sb2.append("[crlf]");
                        if (iArr4[0] == 2) {
                            sb2.append("X-Forward-Host: ");
                            sb2.append(strTrim);
                            sb2.append("[crlf]");
                        }
                        if (checkBoxI3.isChecked()) {
                            sb2.append("X-Online-Host: ");
                            sb2.append(strTrim);
                            sb2.append("[crlf]");
                        }
                        if (checkBoxI4.isChecked()) {
                            sb2.append("X-Forwarded-For: ");
                            sb2.append(strTrim);
                            sb2.append("[crlf]");
                        }
                        if (checkBoxI5.isChecked()) {
                            sb2.append("User-Agent: [ua][crlf]");
                        }
                        if (!checkBoxI6.isChecked()) {
                            str2 = checkBoxI7.isChecked() ? "Connection: Keep-Alive[crlf]" : "Upgrade: websocket[crlf]Connection: Upgrade[crlf]";
                            sb2.append("[crlf]");
                            string2 = sb2.toString();
                            if (iArr5[0] == 1) {
                                int iIndexOf = string2.indexOf("[crlf]");
                                StringBuilder sb3 = new StringBuilder();
                                int i8 = iIndexOf + 6;
                                sb3.append(string2.substring(0, i8));
                                sb3.append("[split]");
                                sb3.append(string2.substring(i8));
                                string2 = sb3.toString();
                            }
                            mainActivity23.b0.setText(string2);
                            mainActivity23.i0("Payload ready");
                        }
                        sb2.append(str2);
                        sb2.append("[crlf]");
                        string2 = sb2.toString();
                        if (iArr5[0] == 1) {
                            int iIndexOf2 = string2.indexOf("[crlf]");
                            StringBuilder sb4 = new StringBuilder();
                            int i9 = iIndexOf2 + 6;
                            sb4.append(string2.substring(0, i9));
                            sb4.append("[split]");
                            sb4.append(string2.substring(i9));
                            string2 = sb4.toString();
                        }
                        mainActivity23.b0.setText(string2);
                        mainActivity23.i0("Payload ready");
                    }
                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 26:
                MainActivity mainActivity23 = this.b;
                if (mainActivity23.a.j) {
                    return;
                }
                EditText editText2 = new EditText(mainActivity23);
                editText2.setHint("vless:// vmess:// trojan:// ss:// socks:// http://");
                editText2.setMinLines(3);
                new AlertDialog.Builder(mainActivity23).setTitle("Import share link").setView(editText2).setPositiveButton("Import", new DialogInterfaceOnClickListenerC0029o0(mainActivity23, editText2, 1)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            default:
                String[] strArr21 = MainActivity.e1;
                MainActivity mainActivity24 = this.b;
                LinearLayout linearLayout2 = mainActivity24.d1;
                if (linearLayout2 != null) {
                    mainActivity24.c1.removeView(linearLayout2);
                }
                mainActivity24.d1 = null;
                return;
        }
    }
}
