package o;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends InputStream {
    public final PushbackInputStream a;
    public boolean b;

    public M0(InputStream inputStream) {
        this.a = new PushbackInputStream(inputStream, 8);
    }

    public final void a() throws IOException {
        PushbackInputStream pushbackInputStream;
        int i;
        while (true) {
            byte[] bArr = new byte[5];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                pushbackInputStream = this.a;
                if (i3 >= 5 || (i = pushbackInputStream.read(bArr, i3, 5 - i3)) < 0) {
                    break;
                } else {
                    i3 += i;
                }
            }
            if (i3 > 0) {
                pushbackInputStream.unread(bArr, 0, i3);
            }
            if (i3 < 5 || !new String(bArr, 0, 5, StandardCharsets.ISO_8859_1).equals("HTTP/")) {
                return;
            }
            int i4 = 0;
            while (i2 != 218762506) {
                int i5 = pushbackInputStream.read();
                if (i5 < 0) {
                    return;
                }
                i2 = (i2 << 8) | i5;
                i4++;
                if (i4 > 65536) {
                    throw new IOException("response header too long");
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.b) {
            this.b = true;
            a();
        }
        return this.a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.b) {
            this.b = true;
            a();
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 > 0) {
            K0.G.addAndGet(i3);
        }
        return i3;
    }
}
