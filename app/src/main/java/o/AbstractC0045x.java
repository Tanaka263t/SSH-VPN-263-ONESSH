package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.security.MessageDigest;

/* JADX INFO: renamed from: o.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0045x {
    public static final byte[] a = {73, -28, 15, -16, -77, 24, 79, 95, 19, -14, 113, -61, -8, -80, -32, -114, 103, 125, -121, -36, 92, -42, 98, -42, 109, 124, -47, 51, 42, 28, -93, 1};
    public static final byte[] b = {48, -118, 124, -118, 66, -68, 95, -11, 35, -51, 44, -66, -106, 75, 55, -98, 113, 32, 76, 103, -38, -71, 60, -1, -36, -73, -46, 32, 70, 71, -108, -105};
    public static final String c = "net.onessh.app";
    public static volatile Boolean d;

    public static boolean a(Context context) {
        Signature[] signingCertificateHistory;
        Boolean boolValueOf = d;
        if (boolValueOf == null) {
            boolean z = false;
            try {
                String str = c;
                if (str.equals(context.getPackageName()) && (context.getApplicationInfo().flags & 2) == 0) {
                    PackageManager packageManager = context.getPackageManager();
                    if (Build.VERSION.SDK_INT >= 28) {
                        PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
                        if (packageInfo.signingInfo != null && !packageInfo.signingInfo.hasMultipleSigners()) {
                            signingCertificateHistory = packageInfo.signingInfo.getSigningCertificateHistory();
                        }
                    } else {
                        signingCertificateHistory = packageManager.getPackageInfo(str, 64).signatures;
                    }
                    if (signingCertificateHistory != null && signingCertificateHistory.length != 0) {
                        byte[] bArr = new byte[32];
                        int i = 0;
                        while (true) {
                            byte[] bArr2 = a;
                            if (i >= 32) {
                                break;
                            }
                            bArr[i] = (byte) (bArr2[i] ^ b[i]);
                            i++;
                        }
                        for (Signature signature : signingCertificateHistory) {
                            if (MessageDigest.isEqual(MessageDigest.getInstance("SHA-256").digest(signature.toByteArray()), bArr)) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            boolValueOf = Boolean.valueOf(z);
            d = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
