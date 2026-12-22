package o;

import com.jcraft.jsch.Identity;

/* JADX INFO: renamed from: o.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0043w {
    public static boolean a(Identity identity) {
        throw new UnsupportedOperationException("not implemented");
    }

    public static byte[] b(Identity identity, byte[] bArr, String str) {
        return identity.getSignature(bArr);
    }
}
