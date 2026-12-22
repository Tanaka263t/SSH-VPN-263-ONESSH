package o;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends InputStream {
    public byte[] a;
    public int b;
    public final /* synthetic */ K0 c;

    public H0(K0 k0) {
        this.c = k0;
    }

    @Override // java.io.InputStream
    public final int available() {
        byte[] bArr = this.a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length - this.b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.b();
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
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        try {
            byte[] bArr2 = this.a;
            if (bArr2 == null || this.b >= bArr2.length) {
                byte[] bArr3 = (byte[]) this.c.f.take();
                this.a = bArr3;
                this.b = 0;
                byte[] bArr4 = K0.I;
                if (bArr3 == bArr4) {
                    this.c.f.offer(bArr4);
                    if (this.c.e == null) {
                        return -1;
                    }
                    throw this.c.e;
                }
            }
            int iMin = Math.min(i2, this.a.length - this.b);
            System.arraycopy(this.a, this.b, bArr, i, iMin);
            this.b += iMin;
            return iMin;
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }
}
