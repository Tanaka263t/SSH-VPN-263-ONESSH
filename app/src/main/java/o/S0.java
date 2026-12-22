package o;

import com.jcraft.jsch.UIKeyboardInteractive;
import com.jcraft.jsch.UserInfo;

/* JADX INFO: loaded from: classes.dex */
public final class S0 implements UserInfo, UIKeyboardInteractive {
    public final String a;
    public final X0 b;

    public S0(String str, X0 x0) {
        this.a = str;
        this.b = x0;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final String getPassphrase() {
        return null;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final String getPassword() {
        return this.a;
    }

    @Override // com.jcraft.jsch.UIKeyboardInteractive
    public final String[] promptKeyboardInteractive(String str, String str2, String str3, String[] strArr, boolean[] zArr) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            strArr2[i] = this.a;
        }
        return strArr2;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final boolean promptPassphrase(String str) {
        return false;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final boolean promptPassword(String str) {
        return true;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final boolean promptYesNo(String str) {
        return true;
    }

    @Override // com.jcraft.jsch.UserInfo
    public final void showMessage(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        String str2 = "[banner] " + str.trim().replace("\n", " ");
        getClass();
        Z0.b(str2);
    }
}
