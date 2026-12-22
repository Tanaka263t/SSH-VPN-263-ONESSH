package o;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: o.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0037t extends InputStream {
    public final InputStream a;
    public long b = 0L;
    public boolean c = false;

    public C0037t(InputStream inputStream) {
        this.a = inputStream;
    }

    public final String a() throws IOException {
        StringBuilder sb = new StringBuilder();
        do {
            int i = this.a.read();
            if (i == 10) {
                return sb.toString();
            }
            if (i < 0) {
                throw new EOFException("chunked stream cut");
            }
            if (i != 13) {
                sb.append((char) i);
            }
        } while (sb.length() <= 1024);
        throw new IOException("bad chunk header");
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
        if (this.c) {
            return -1;
        }
        if (this.b == 0) {
            String strA = a();
            int iIndexOf = strA.indexOf(59);
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
            long j = Long.parseLong(strA.trim(), 16);
            this.b = j;
            if (j == 0) {
                while (!a().isEmpty()) {
                }
                this.c = true;
                return -1;
            }
        }
        int i3 = this.a.read(bArr, i, (int) Math.min(i2, this.b));
        if (i3 < 0) {
            throw new EOFException("chunked stream cut");
        }
        long j2 = this.b - ((long) i3);
        this.b = j2;
        if (j2 == 0) {
            a();
        }
        return i3;
    }
}
