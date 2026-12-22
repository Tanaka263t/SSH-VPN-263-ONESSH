package o;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends OutputStream {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ J0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.a) {
            case 0:
                ((K0) this.b).b();
                break;
            case 1:
                ((OutputStream) this.b).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.a) {
            case 1:
                ((OutputStream) this.b).flush();
                break;
            case 2:
                ((R0) this.b).d.flush();
                break;
            default:
                super.flush();
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        switch (this.a) {
            case 0:
                write(new byte[]{(byte) i}, 0, 1);
                break;
            case 1:
                ((OutputStream) this.b).write(i);
                K0.H.incrementAndGet();
                break;
            default:
                write(new byte[]{(byte) i}, 0, 1);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053 */
    /* JADX WARN: Code duplicated, block: B:25:0x005b */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 */
    /* JADX WARN: Code duplicated, block: B:28:0x006a */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        switch (this.a) {
            case 0:
                if (i2 == 0) {
                    return;
                }
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                synchronized (((K0) this.b).x) {
                    while (!((K0) this.b).d) {
                        try {
                            K0 k0 = (K0) this.b;
                            if (k0.z >= 4194304) {
                                k0.x.wait();
                            } else {
                                if (((K0) this.b).d) {
                                    if (((K0) this.b).e != null) {
                                        throw ((K0) this.b).e;
                                    }
                                    throw new IOException("closed");
                                }
                                ((K0) this.b).y.addLast(bArr2);
                                K0 k1 = (K0) this.b;
                                k1.z += i2;
                                k1.x.notifyAll();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (((K0) this.b).d) {
                        if (((K0) this.b).e != null) {
                            throw ((K0) this.b).e;
                        }
                        throw new IOException("closed");
                    }
                    ((K0) this.b).y.addLast(bArr2);
                    K0 k2 = (K0) this.b;
                    k2.z += i2;
                    k2.x.notifyAll();
                }
                return;
            case 1:
                ((OutputStream) this.b).write(bArr, i, i2);
                K0.H.addAndGet(i2);
                return;
            default:
                if (i2 > 0) {
                    ((R0) this.b).b(ByteBuffer.wrap(bArr, i, i2));
                    return;
                }
                return;
        }
    }
}
