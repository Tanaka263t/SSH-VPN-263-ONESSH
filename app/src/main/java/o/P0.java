package o;

import javax.net.ssl.SSLEngineResult;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class P0 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SSLEngineResult.Status.values().length];
        b = iArr;
        try {
            iArr[SSLEngineResult.Status.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[SSLEngineResult.Status.CLOSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[SSLEngineResult.HandshakeStatus.values().length];
        a = iArr2;
        try {
            iArr2[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
