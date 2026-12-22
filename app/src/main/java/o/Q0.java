package o;

import java.io.InputStream;
import javax.net.ssl.SSLEngineResult;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends InputStream {
    public final /* synthetic */ R0 a;

    public Q0(R0 r0) {
        this.a = r0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.i.remaining();
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        while (true) {
            R0 r0 = this.a;
            if (r0.i.hasRemaining()) {
                int iMin = Math.min(i2, r0.i.remaining());
                r0.i.get(bArr, i, iMin);
                return iMin;
            }
            if (r0.j) {
                return -1;
            }
            if (r0.a().getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                r0.b(R0.m);
            }
            if (r0.j && !r0.i.hasRemaining()) {
                return -1;
            }
        }
    }
}
