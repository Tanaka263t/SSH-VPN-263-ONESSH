package o;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class R0 {
    public static final ByteBuffer m = ByteBuffer.allocate(0);
    public final SSLEngine a;
    public final Socket b;
    public final InputStream c;
    public final OutputStream d;
    public final C0006d e;
    public ByteBuffer g;
    public ByteBuffer h;
    public ByteBuffer i;
    public boolean j;
    public boolean f = true;
    public final Q0 k = new Q0(this);
    public final J0 l = new J0(this, 2);

    public R0(SSLEngine sSLEngine, Socket socket, C0006d c0006d) {
        this.a = sSLEngine;
        this.b = socket;
        this.c = socket.getInputStream();
        this.d = socket.getOutputStream();
        this.e = c0006d;
        SSLSession session = sSLEngine.getSession();
        this.g = ByteBuffer.allocate(session.getPacketBufferSize());
        this.h = ByteBuffer.allocate(session.getPacketBufferSize());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(session.getApplicationBufferSize());
        this.i = byteBufferAllocate;
        byteBufferAllocate.flip();
    }

    public final SSLEngineResult a() throws IOException {
        SSLEngine sSLEngine = this.a;
        while (true) {
            this.g.flip();
            this.i.compact();
            try {
                SSLEngineResult sSLEngineResultUnwrap = sSLEngine.unwrap(this.g, this.i);
                this.i.flip();
                this.g.compact();
                int i = P0.b[sSLEngineResultUnwrap.getStatus().ordinal()];
                if (i == 1) {
                    if (sSLEngineResultUnwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_TASK) {
                        while (true) {
                            Runnable delegatedTask = sSLEngine.getDelegatedTask();
                            if (delegatedTask == null) {
                                break;
                            }
                            delegatedTask.run();
                        }
                    }
                    return sSLEngineResultUnwrap;
                }
                if (i == 2) {
                    this.j = true;
                    return sSLEngineResultUnwrap;
                }
                if (i == 3) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.i.capacity() * 2);
                    byteBufferAllocate.put(this.i);
                    byteBufferAllocate.flip();
                    this.i = byteBufferAllocate;
                } else if (i == 4) {
                    if (!this.g.hasRemaining()) {
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(this.g.capacity() * 2);
                        this.g.flip();
                        byteBufferAllocate2.put(this.g);
                        this.g = byteBufferAllocate2;
                    }
                    int i2 = this.c.read(this.g.array(), this.g.position() + this.g.arrayOffset(), this.g.remaining());
                    if (i2 < 0) {
                        throw new EOFException("connection closed during TLS");
                    }
                    ByteBuffer byteBuffer = this.g;
                    byteBuffer.position(byteBuffer.position() + i2);
                } else {
                    continue;
                }
            } catch (Throwable th) {
                this.i.flip();
                this.g.compact();
                throw th;
            }
        }
    }

    public final synchronized SSLEngineResult b(ByteBuffer byteBuffer) {
        SSLEngineResult sSLEngineResultWrap;
        C0006d c0006d;
        while (true) {
            try {
                this.h.clear();
                sSLEngineResultWrap = this.a.wrap(byteBuffer, this.h);
                if (sSLEngineResultWrap.getStatus() == SSLEngineResult.Status.BUFFER_OVERFLOW) {
                    this.h = ByteBuffer.allocate(this.h.capacity() * 2);
                } else {
                    if (sSLEngineResultWrap.getStatus() == SSLEngineResult.Status.CLOSED) {
                        throw new EOFException("TLS closed");
                    }
                    this.h.flip();
                    if (this.h.hasRemaining()) {
                        byte[] bArr = new byte[this.h.remaining()];
                        this.h.get(bArr);
                        if (!this.f || (c0006d = this.e) == null) {
                            this.f = false;
                            this.d.write(bArr);
                            this.d.flush();
                        } else {
                            this.f = false;
                            c0006d.a(this.b, this.d, bArr);
                        }
                    }
                    if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_TASK) {
                        while (true) {
                            Runnable delegatedTask = this.a.getDelegatedTask();
                            if (delegatedTask == null) {
                                break;
                            }
                            delegatedTask.run();
                        }
                        sSLEngineResultWrap = new SSLEngineResult(sSLEngineResultWrap.getStatus(), this.a.getHandshakeStatus(), sSLEngineResultWrap.bytesConsumed(), sSLEngineResultWrap.bytesProduced());
                    }
                    if (!byteBuffer.hasRemaining()) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sSLEngineResultWrap;
    }
}
