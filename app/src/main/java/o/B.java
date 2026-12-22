package o;

import com.jcraft.jsch.ChannelDirectTCPIP;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class B extends OutputStream {
    public final Socket a;
    public final OutputStream b;
    public ByteArrayOutputStream c = new ByteArrayOutputStream();
    public volatile ChannelDirectTCPIP d;
    public boolean e;

    public B(Socket socket) {
        this.a = socket;
        this.b = socket.getOutputStream();
    }

    public final synchronized void a(byte[] bArr) {
        this.b.write(bArr);
        this.c.writeTo(this.b);
        this.c = null;
        this.b.flush();
        if (this.e) {
            C.a(this.a);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.e = true;
            if (this.c == null) {
                C.a(this.a);
            }
            ChannelDirectTCPIP channelDirectTCPIP = this.d;
            if (channelDirectTCPIP != null) {
                channelDirectTCPIP.disconnect();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final synchronized void flush() {
        if (this.c == null) {
            this.b.flush();
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = this.c;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.write(bArr, i, i2);
        } else {
            this.b.write(bArr, i, i2);
        }
    }
}
