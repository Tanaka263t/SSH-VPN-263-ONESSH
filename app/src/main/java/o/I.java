package o;

import com.jcraft.jsch.Proxy;
import com.jcraft.jsch.SocketFactory;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Proxy {
    public Object a;
    public Object b;
    public Object c;

    @Override // com.jcraft.jsch.Proxy
    public void close() {
        K0 k0 = (K0) this.c;
        if (k0 != null) {
            k0.b();
        }
    }

    @Override // com.jcraft.jsch.Proxy
    public void connect(SocketFactory socketFactory, String str, int i, int i2) throws IOException {
        Thread thread;
        final K0 k0 = new K0((A0) this.a, (X0) this.b);
        this.c = k0;
        A0 a0 = k0.a;
        int iMax = Math.max(1, Math.min(16, a0.Q));
        if (iMax > 1) {
            C0041v c0041vB = C0041v.b(a0, 30000);
            int i3 = 0;
            while (i3 < iMax) {
                final C0041v c0041v = i3 == 0 ? c0041vB : null;
                final int i4 = 0;
                Thread thread2 = new Thread(new Runnable() { // from class: o.D0
                    /* JADX WARN: Code duplicated, block: B:215:0x036b */
                    /* JADX WARN: Code duplicated, block: B:219:0x0377 */
                    /* JADX WARN: Code duplicated, block: B:221:0x0384 */
                    /* JADX WARN: Code duplicated, block: B:222:0x0387 */
                    /* JADX WARN: Code duplicated, block: B:224:0x0391 */
                    /* JADX WARN: Code duplicated, block: B:225:0x0393 */
                    /* JADX WARN: Code duplicated, block: B:229:0x03b8 */
                    /* JADX WARN: Code duplicated, block: B:231:0x03bd */
                    /* JADX WARN: Code duplicated, block: B:296:0x0164 */
                    /* JADX WARN: Code duplicated, block: B:297:0x0119 */
                    /* JADX WARN: Code duplicated, block: B:310:0x0419 */
                    /* JADX WARN: Code duplicated, block: B:311:0x039d */
                    /* JADX WARN: Code duplicated, block: B:58:0x0100 */
                    /* JADX WARN: Code duplicated, block: B:62:0x0108 */
                    /* JADX WARN: Code duplicated, block: B:64:0x0110 */
                    /* JADX WARN: Code duplicated, block: B:68:0x0134 */
                    /* JADX WARN: Code duplicated, block: B:70:0x0137 */
                    /* JADX WARN: Instruction removed from duplicated block: B:231:0x03bd, please report this as an issue */
                    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0137, please report this as an issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v10 */
                    /* JADX WARN: Type inference failed for: r12v11 */
                    /* JADX WARN: Type inference failed for: r12v12 */
                    /* JADX WARN: Type inference failed for: r12v13 */
                    /* JADX WARN: Type inference failed for: r12v14 */
                    /* JADX WARN: Type inference failed for: r12v15 */
                    /* JADX WARN: Type inference failed for: r12v16, types: [long] */
                    /* JADX WARN: Type inference failed for: r12v17, types: [long] */
                    /* JADX WARN: Type inference failed for: r12v18 */
                    /* JADX WARN: Type inference failed for: r12v19 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v20 */
                    /* JADX WARN: Type inference failed for: r12v21 */
                    /* JADX WARN: Type inference failed for: r12v22 */
                    /* JADX WARN: Type inference failed for: r12v23, types: [long] */
                    /* JADX WARN: Type inference failed for: r12v25 */
                    /* JADX WARN: Type inference failed for: r12v29 */
                    /* JADX WARN: Type inference failed for: r12v3 */
                    /* JADX WARN: Type inference failed for: r12v30 */
                    /* JADX WARN: Type inference failed for: r12v31 */
                    /* JADX WARN: Type inference failed for: r12v32 */
                    /* JADX WARN: Type inference failed for: r12v33 */
                    /* JADX WARN: Type inference failed for: r12v34 */
                    /* JADX WARN: Type inference failed for: r12v35 */
                    /* JADX WARN: Type inference failed for: r12v36 */
                    /* JADX WARN: Type inference failed for: r12v37 */
                    /* JADX WARN: Type inference failed for: r12v38 */
                    /* JADX WARN: Type inference failed for: r12v39 */
                    /* JADX WARN: Type inference failed for: r12v4 */
                    /* JADX WARN: Type inference failed for: r12v40 */
                    /* JADX WARN: Type inference failed for: r12v41 */
                    /* JADX WARN: Type inference failed for: r12v42 */
                    /* JADX WARN: Type inference failed for: r12v43 */
                    /* JADX WARN: Type inference failed for: r17v0 */
                    /* JADX WARN: Type inference failed for: r17v1, types: [long] */
                    /* JADX WARN: Type inference failed for: r17v2 */
                    /* JADX WARN: Type inference failed for: r17v3 */
                    /* JADX WARN: Type inference failed for: r17v4 */
                    /* JADX WARN: Type inference failed for: r23v1 */
                    /* JADX WARN: Type inference failed for: r23v10 */
                    /* JADX WARN: Type inference failed for: r23v11 */
                    /* JADX WARN: Type inference failed for: r23v12 */
                    /* JADX WARN: Type inference failed for: r23v13 */
                    /* JADX WARN: Type inference failed for: r23v14 */
                    /* JADX WARN: Type inference failed for: r23v15 */
                    /* JADX WARN: Type inference failed for: r23v16 */
                    /* JADX WARN: Type inference failed for: r23v17 */
                    /* JADX WARN: Type inference failed for: r23v18 */
                    /* JADX WARN: Type inference failed for: r23v19 */
                    /* JADX WARN: Type inference failed for: r23v2 */
                    /* JADX WARN: Type inference failed for: r23v20 */
                    /* JADX WARN: Type inference failed for: r23v21 */
                    /* JADX WARN: Type inference failed for: r23v22 */
                    /* JADX WARN: Type inference failed for: r23v23 */
                    /* JADX WARN: Type inference failed for: r23v24 */
                    /* JADX WARN: Type inference failed for: r23v25 */
                    /* JADX WARN: Type inference failed for: r23v26 */
                    /* JADX WARN: Type inference failed for: r23v27 */
                    /* JADX WARN: Type inference failed for: r23v28 */
                    /* JADX WARN: Type inference failed for: r23v3 */
                    /* JADX WARN: Type inference failed for: r23v4 */
                    /* JADX WARN: Type inference failed for: r23v5 */
                    /* JADX WARN: Type inference failed for: r23v6 */
                    /* JADX WARN: Type inference failed for: r23v7 */
                    /* JADX WARN: Type inference failed for: r23v8 */
                    /* JADX WARN: Type inference failed for: r23v9 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r17;
                        ?? r23;
                        long j;
                        ?? r12;
                        long j2;
                        IOException e;
                        ?? r24;
                        ?? r13;
                        ?? r25;
                        ?? r14;
                        long jCurrentTimeMillis;
                        long j3;
                        ?? r26;
                        ?? r15;
                        ?? r27;
                        String str2;
                        long j4;
                        IOException e2;
                        String str3;
                        long jCurrentTimeMillis2;
                        String str4;
                        int i5 = i4;
                        K0 k1 = k0;
                        switch (i5) {
                            case 0:
                                C0041v c0041v2 = c0041v;
                                k1.getClass();
                                I0 i0 = new I0();
                                k1.n.add(i0);
                                long j5 = 0;
                                int i6 = 0;
                                while (!k1.d) {
                                    AtomicLong atomicLong = k1.l;
                                    long j6 = K0.J;
                                    long andAdd = atomicLong.getAndAdd(j6);
                                    long j7 = j6 + andAdd;
                                    i0.b = j7;
                                    i0.a = andAdd;
                                    i0.c = System.currentTimeMillis();
                                    synchronized (k1.j) {
                                        while (!k1.d && andAdd - k1.g > K0.K) {
                                            try {
                                                long j8 = j7;
                                                k1.j.wait(500L);
                                                j7 = j8;
                                            } catch (InterruptedException unused) {
                                                return;
                                            }
                                            break;
                                        }
                                        r17 = j7;
                                    }
                                    C0041v c0041vB2 = c0041v2;
                                    long jMin = andAdd;
                                    while (true) {
                                        if (k1.d || jMin >= r17) {
                                            j2 = j5;
                                            j = andAdd;
                                        } else {
                                            j2 = j5;
                                            if (k1.m < 0 || jMin < k1.m) {
                                                try {
                                                    try {
                                                        if (jMin < k1.g) {
                                                            try {
                                                                j = andAdd;
                                                                r12 = r17;
                                                                jMin = Math.min(k1.g, (long) r12);
                                                                i0.a = jMin;
                                                                r12 = r12;
                                                            } catch (IOException e3) {
                                                                e = e3;
                                                                j = andAdd;
                                                                r12 = r17;
                                                                r24 = r12;
                                                                r13 = r12;
                                                                r14 = r13;
                                                                r25 = r24;
                                                                if (c0041vB2 != null) {
                                                                    c0041vB2.close();
                                                                }
                                                                c0041vB2 = null;
                                                                i0.d = null;
                                                                if (k1.d) {
                                                                    return;
                                                                }
                                                                if (System.currentTimeMillis() - i0.e < 1000) {
                                                                    r15 = r14;
                                                                    r26 = r25;
                                                                    j5 = j2;
                                                                    r12 = r15;
                                                                    r23 = r26;
                                                                } else {
                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                    if (j2 == 0) {
                                                                        j5 = jCurrentTimeMillis;
                                                                    } else {
                                                                        j5 = j2;
                                                                    }
                                                                    if (jCurrentTimeMillis - j5 > 45000) {
                                                                        k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                        return;
                                                                    }
                                                                    i6++;
                                                                    if (i6 > 1) {
                                                                        X0 x0 = k1.b;
                                                                        String str5 = "Lane reconnect (" + e.getMessage() + ")";
                                                                        x0.getClass();
                                                                        Z0.b(str5);
                                                                    }
                                                                    j3 = ((long) i6) * 150;
                                                                    try {
                                                                        Thread.sleep(Math.min(3000L, j3));
                                                                        break;
                                                                    } catch (InterruptedException unused2) {
                                                                    }
                                                                    r12 = j3;
                                                                    r23 = r25;
                                                                }
                                                                andAdd = j;
                                                                r17 = r23;
                                                            }
                                                        } else {
                                                            j = andAdd;
                                                            r12 = r17;
                                                        }
                                                        long j9 = jMin;
                                                        if (j9 < r12) {
                                                            try {
                                                                if (c0041vB2 == null) {
                                                                    c0041vB2 = C0041v.b(k1.a, 30000);
                                                                }
                                                                try {
                                                                    i0.d = c0041vB2;
                                                                    i0.c = System.currentTimeMillis();
                                                                    long j10 = i0.c;
                                                                    boolean z = j9 < k1.t;
                                                                    try {
                                                                        c0041vB2.g("GET", 0, null, k1.c + "/d?o=" + j9 + "&n=" + (r12 - j9) + "&w=10000&a=" + k1.g + "&_=" + C0041v.d());
                                                                        long j11 = j10;
                                                                        C0006d c0006dF = c0041vB2.f();
                                                                        int i7 = c0006dF.a;
                                                                        if (i7 == 503 || i7 == 504 || (i7 >= 520 && i7 <= 524)) {
                                                                            r27 = r12;
                                                                            try {
                                                                                while (((InputStream) c0006dF.c).read(new byte[4096]) >= 0) {
                                                                                }
                                                                                if (!c0041vB2.e) {
                                                                                    c0041vB2.close();
                                                                                    c0041vB2 = null;
                                                                                }
                                                                                jMin = j9;
                                                                                r15 = r12;
                                                                                r26 = r27;
                                                                            } catch (IOException e4) {
                                                                                e = e4;
                                                                                jMin = j9;
                                                                                r14 = r12;
                                                                                r25 = r27;
                                                                                if (c0041vB2 != null) {
                                                                                    c0041vB2.close();
                                                                                }
                                                                                c0041vB2 = null;
                                                                                i0.d = null;
                                                                                if (k1.d) {
                                                                                    return;
                                                                                }
                                                                                if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                    r15 = r14;
                                                                                    r26 = r25;
                                                                                } else {
                                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                                    if (j2 == 0) {
                                                                                        j5 = jCurrentTimeMillis;
                                                                                    } else {
                                                                                        j5 = j2;
                                                                                    }
                                                                                    if (jCurrentTimeMillis - j5 > 45000) {
                                                                                        k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                        return;
                                                                                    }
                                                                                    i6++;
                                                                                    if (i6 > 1) {
                                                                                        X0 x1 = k1.b;
                                                                                        String str6 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                        x1.getClass();
                                                                                        Z0.b(str6);
                                                                                    }
                                                                                    j3 = ((long) i6) * 150;
                                                                                    try {
                                                                                        Thread.sleep(Math.min(3000L, j3));
                                                                                        break;
                                                                                    } catch (InterruptedException unused3) {
                                                                                    }
                                                                                    r12 = j3;
                                                                                    r23 = r25;
                                                                                }
                                                                                andAdd = j;
                                                                                r17 = r23;
                                                                            }
                                                                            j5 = j2;
                                                                            r12 = r15;
                                                                            r23 = r26;
                                                                            andAdd = j;
                                                                            r17 = r23;
                                                                        } else {
                                                                            if (i7 != 200) {
                                                                                if (i7 == 404) {
                                                                                    str2 = "server rejected path or key (404)";
                                                                                } else if (i7 == 502) {
                                                                                    str2 = "server could not reach SSH (502)";
                                                                                } else {
                                                                                    str2 = "session lost (HTTP " + c0006dF.a + ")";
                                                                                }
                                                                                k1.d(new IOException(str2));
                                                                                return;
                                                                            }
                                                                            DataInputStream dataInputStream = new DataInputStream((InputStream) c0006dF.c);
                                                                            jMin = j9;
                                                                            boolean z2 = true;
                                                                            r12 = r12;
                                                                            ?? r28 = r23;
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        int unsignedByte = dataInputStream.readUnsignedByte();
                                                                                        int unsignedShort = dataInputStream.readUnsignedShort();
                                                                                        byte[] bArr = new byte[unsignedShort];
                                                                                        r28 = r12;
                                                                                        r14 = 0;
                                                                                        r12 = 0;
                                                                                        ?? CurrentTimeMillis = 0;
                                                                                        try {
                                                                                            dataInputStream.readFully(bArr, 0, unsignedShort);
                                                                                            try {
                                                                                                if (unsignedByte != 0 || unsignedShort <= 0) {
                                                                                                    j4 = j11;
                                                                                                    if (unsignedByte == 2) {
                                                                                                        k1.m = jMin;
                                                                                                        k1.c(jMin, new byte[0]);
                                                                                                    }
                                                                                                } else {
                                                                                                    CurrentTimeMillis = System.currentTimeMillis();
                                                                                                    i0.c = CurrentTimeMillis;
                                                                                                    if (z2) {
                                                                                                        if (z) {
                                                                                                            k1.f(i0.c - j11);
                                                                                                        }
                                                                                                        z2 = false;
                                                                                                    }
                                                                                                    long j12 = unsignedShort;
                                                                                                    boolean z3 = z2;
                                                                                                    long j13 = jMin + j12;
                                                                                                    j4 = j11;
                                                                                                    if (j13 > k1.t) {
                                                                                                        k1.t = j13;
                                                                                                    }
                                                                                                    k1.c(jMin, bArr);
                                                                                                    try {
                                                                                                        i0.a = j13;
                                                                                                        K0.G.addAndGet(j12);
                                                                                                        jMin = j13;
                                                                                                        z2 = z3;
                                                                                                    } catch (IOException e5) {
                                                                                                        e = e5;
                                                                                                        jMin = j13;
                                                                                                        r13 = j12;
                                                                                                        r24 = r28;
                                                                                                        r14 = r13;
                                                                                                        r25 = r24;
                                                                                                        if (c0041vB2 != null) {
                                                                                                            c0041vB2.close();
                                                                                                        }
                                                                                                        c0041vB2 = null;
                                                                                                        i0.d = null;
                                                                                                        if (k1.d) {
                                                                                                            return;
                                                                                                        }
                                                                                                        if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                                            r15 = r14;
                                                                                                            r26 = r25;
                                                                                                            j5 = j2;
                                                                                                            r12 = r15;
                                                                                                            r23 = r26;
                                                                                                        } else {
                                                                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                                                                            if (j2 == 0) {
                                                                                                                j5 = jCurrentTimeMillis;
                                                                                                            } else {
                                                                                                                j5 = j2;
                                                                                                            }
                                                                                                            if (jCurrentTimeMillis - j5 > 45000) {
                                                                                                                k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                                                return;
                                                                                                            }
                                                                                                            i6++;
                                                                                                            if (i6 > 1) {
                                                                                                                X0 x2 = k1.b;
                                                                                                                String str7 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                                                x2.getClass();
                                                                                                                Z0.b(str7);
                                                                                                            }
                                                                                                            j3 = ((long) i6) * 150;
                                                                                                            try {
                                                                                                                Thread.sleep(Math.min(3000L, j3));
                                                                                                                break;
                                                                                                            } catch (InterruptedException unused4) {
                                                                                                            }
                                                                                                            r12 = j3;
                                                                                                            r23 = r25;
                                                                                                        }
                                                                                                        andAdd = j;
                                                                                                        r17 = r23;
                                                                                                    }
                                                                                                }
                                                                                                r12 = r28;
                                                                                                j11 = j4;
                                                                                                r28 = r28;
                                                                                            } catch (IOException e6) {
                                                                                                e = e6;
                                                                                                r13 = CurrentTimeMillis;
                                                                                                r24 = r28;
                                                                                            }
                                                                                        } catch (IOException e7) {
                                                                                            e = e7;
                                                                                            r25 = r28;
                                                                                            if (c0041vB2 != null) {
                                                                                                c0041vB2.close();
                                                                                            }
                                                                                            c0041vB2 = null;
                                                                                            i0.d = null;
                                                                                            if (k1.d) {
                                                                                                return;
                                                                                            }
                                                                                            if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                                r15 = r14;
                                                                                                r26 = r25;
                                                                                                j5 = j2;
                                                                                                r12 = r15;
                                                                                                r23 = r26;
                                                                                            } else {
                                                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                                                if (j2 == 0) {
                                                                                                    j5 = jCurrentTimeMillis;
                                                                                                } else {
                                                                                                    j5 = j2;
                                                                                                }
                                                                                                if (jCurrentTimeMillis - j5 > 45000) {
                                                                                                    k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                                    return;
                                                                                                }
                                                                                                i6++;
                                                                                                if (i6 > 1) {
                                                                                                    X0 x3 = k1.b;
                                                                                                    String str8 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                                    x3.getClass();
                                                                                                    Z0.b(str8);
                                                                                                }
                                                                                                j3 = ((long) i6) * 150;
                                                                                                try {
                                                                                                    Thread.sleep(Math.min(3000L, j3));
                                                                                                    break;
                                                                                                } catch (InterruptedException unused5) {
                                                                                                }
                                                                                                r12 = j3;
                                                                                                r23 = r25;
                                                                                            }
                                                                                            andAdd = j;
                                                                                            r17 = r23;
                                                                                        }
                                                                                    } catch (IOException e8) {
                                                                                        e = e8;
                                                                                        r14 = r12;
                                                                                        r25 = r28;
                                                                                    }
                                                                                } catch (EOFException unused6) {
                                                                                    r23 = r12;
                                                                                    if (!c0041vB2.e) {
                                                                                        c0041vB2.close();
                                                                                        c0041vB2 = null;
                                                                                    }
                                                                                    i6 = 0;
                                                                                    andAdd = j;
                                                                                    r17 = r23;
                                                                                    j5 = 0;
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (IOException e9) {
                                                                        e = e9;
                                                                        r27 = r12;
                                                                    }
                                                                } catch (IOException e10) {
                                                                    e = e10;
                                                                    r27 = r12;
                                                                }
                                                            } catch (IOException e11) {
                                                                e = e11;
                                                                jMin = j9;
                                                                r24 = r12;
                                                                r13 = r12;
                                                                r14 = r13;
                                                                r25 = r24;
                                                                if (c0041vB2 != null) {
                                                                    c0041vB2.close();
                                                                }
                                                                c0041vB2 = null;
                                                                i0.d = null;
                                                                if (k1.d) {
                                                                    return;
                                                                }
                                                                if (System.currentTimeMillis() - i0.e < 1000) {
                                                                    r15 = r14;
                                                                    r26 = r25;
                                                                    j5 = j2;
                                                                    r12 = r15;
                                                                    r23 = r26;
                                                                } else {
                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                    if (j2 == 0) {
                                                                        j5 = jCurrentTimeMillis;
                                                                    } else {
                                                                        j5 = j2;
                                                                    }
                                                                    if (jCurrentTimeMillis - j5 > 45000) {
                                                                        k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                        return;
                                                                    }
                                                                    i6++;
                                                                    if (i6 > 1) {
                                                                        X0 x4 = k1.b;
                                                                        String str9 = "Lane reconnect (" + e.getMessage() + ")";
                                                                        x4.getClass();
                                                                        Z0.b(str9);
                                                                    }
                                                                    j3 = ((long) i6) * 150;
                                                                    try {
                                                                        Thread.sleep(Math.min(3000L, j3));
                                                                        break;
                                                                    } catch (InterruptedException unused7) {
                                                                    }
                                                                    r12 = j3;
                                                                    r23 = r25;
                                                                }
                                                                andAdd = j;
                                                                r17 = r23;
                                                            }
                                                        }
                                                    } catch (IOException e12) {
                                                        e = e12;
                                                    }
                                                } catch (IOException e13) {
                                                    e = e13;
                                                    j = andAdd;
                                                    r24 = r17;
                                                    r13 = r12;
                                                }
                                            } else {
                                                j = andAdd;
                                            }
                                        }
                                        break;
                                    }
                                    i0.a = -1L;
                                    i0.b = -1L;
                                    if (k1.m >= 0 && j >= k1.m) {
                                        if (c0041vB2 != null) {
                                            c0041vB2.close();
                                            return;
                                        }
                                        return;
                                    }
                                    c0041v2 = c0041vB2;
                                    j5 = j2;
                                }
                                if (c0041v2 != null) {
                                    c0041v2.close();
                                    return;
                                }
                                return;
                            default:
                                C0041v c0041vG = c0041v;
                                long j14 = 0;
                                int i8 = 0;
                                while (!k1.d) {
                                    String str10 = ")";
                                    try {
                                        try {
                                            if (c0041vG == null) {
                                                c0041vG = k1.g();
                                            }
                                            k1.i = c0041vG;
                                            C0006d c0006dF2 = c0041vG.f();
                                            int i9 = c0006dF2.a;
                                            if (i9 != 200) {
                                                if (i9 == 404) {
                                                    str4 = "server rejected path or key (404)";
                                                } else if (i9 == 502) {
                                                    str4 = "server could not reach SSH (502)";
                                                } else {
                                                    str4 = "session lost (HTTP " + c0006dF2.a + ")";
                                                }
                                                k1.d(new IOException(str4));
                                                return;
                                            }
                                            DataInputStream dataInputStream2 = new DataInputStream((InputStream) c0006dF2.c);
                                            byte[] bArr2 = new byte[65535];
                                            try {
                                                while (!k1.d) {
                                                    try {
                                                        int unsignedByte2 = dataInputStream2.readUnsignedByte();
                                                        int unsignedShort2 = dataInputStream2.readUnsignedShort();
                                                        dataInputStream2.readFully(bArr2, 0, unsignedShort2);
                                                        try {
                                                            if (unsignedByte2 != 0 || unsignedShort2 <= 0) {
                                                                str3 = str10;
                                                                if (unsignedByte2 == 2) {
                                                                    k1.b.getClass();
                                                                    Z0.b("Server closed the session");
                                                                    k1.d = true;
                                                                    k1.f.offer(K0.I);
                                                                    c0041vG.close();
                                                                    return;
                                                                }
                                                                j14 = 0;
                                                                i8 = 0;
                                                                if (c0041vG != null) {
                                                                    c0041vG.close();
                                                                }
                                                                if (k1.d) {
                                                                    return;
                                                                }
                                                                jCurrentTimeMillis2 = System.currentTimeMillis();
                                                                if (j14 == 0) {
                                                                    j14 = jCurrentTimeMillis2;
                                                                }
                                                                if (jCurrentTimeMillis2 - j14 > 45000) {
                                                                    k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                                    return;
                                                                }
                                                                i8++;
                                                                if (i8 > 1) {
                                                                    X0 x5 = k1.b;
                                                                    String str11 = "Download reconnect (" + e2.getMessage() + str3;
                                                                    x5.getClass();
                                                                    Z0.b(str11);
                                                                }
                                                                try {
                                                                    Thread.sleep(Math.min(3000L, ((long) i8) * 150));
                                                                } catch (InterruptedException unused8) {
                                                                }
                                                                c0041vG = null;
                                                            } else {
                                                                try {
                                                                    byte[] bArr3 = new byte[unsignedShort2];
                                                                    System.arraycopy(bArr2, 0, bArr3, 0, unsignedShort2);
                                                                    while (true) {
                                                                        if (k1.d) {
                                                                            str3 = str10;
                                                                        } else {
                                                                            str3 = str10;
                                                                            if (!k1.f.offer(bArr3, 1L, TimeUnit.SECONDS)) {
                                                                                str10 = str3;
                                                                            }
                                                                        }
                                                                    }
                                                                    long j15 = unsignedShort2;
                                                                    k1.g += j15;
                                                                    K0.G.addAndGet(j15);
                                                                    if (k1.g - k1.h >= 524288) {
                                                                        long j16 = k1.g;
                                                                        k1.h = j16;
                                                                        if (k1.B.tryAcquire()) {
                                                                            k1.C.execute(new E0(k1, j16));
                                                                        }
                                                                    }
                                                                } catch (IOException e14) {
                                                                    e2 = e14;
                                                                    str3 = str10;
                                                                }
                                                            }
                                                            j14 = 0;
                                                            i8 = 0;
                                                            str10 = str3;
                                                        } catch (IOException e15) {
                                                            e2 = e15;
                                                        }
                                                    } catch (EOFException unused9) {
                                                        str3 = str10;
                                                        try {
                                                            c0041vG.close();
                                                        } catch (IOException e16) {
                                                            e2 = e16;
                                                            if (c0041vG != null) {
                                                                c0041vG.close();
                                                            }
                                                            if (k1.d) {
                                                                return;
                                                            }
                                                            jCurrentTimeMillis2 = System.currentTimeMillis();
                                                            if (j14 == 0) {
                                                                j14 = jCurrentTimeMillis2;
                                                            }
                                                            if (jCurrentTimeMillis2 - j14 > 45000) {
                                                                k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                                return;
                                                            }
                                                            i8++;
                                                            if (i8 > 1) {
                                                                X0 x6 = k1.b;
                                                                String str12 = "Download reconnect (" + e2.getMessage() + str3;
                                                                x6.getClass();
                                                                Z0.b(str12);
                                                            }
                                                            try {
                                                                Thread.sleep(Math.min(3000L, ((long) i8) * 150));
                                                            } catch (InterruptedException unused10) {
                                                            }
                                                        }
                                                        c0041vG = null;
                                                    }
                                                }
                                                c0041vG.close();
                                            } catch (IOException e17) {
                                                e2 = e17;
                                                if (c0041vG != null) {
                                                    c0041vG.close();
                                                }
                                                if (k1.d) {
                                                    return;
                                                }
                                                jCurrentTimeMillis2 = System.currentTimeMillis();
                                                if (j14 == 0) {
                                                    j14 = jCurrentTimeMillis2;
                                                }
                                                if (jCurrentTimeMillis2 - j14 > 45000) {
                                                    k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                    return;
                                                }
                                                i8++;
                                                if (i8 > 1) {
                                                    X0 x7 = k1.b;
                                                    String str13 = "Download reconnect (" + e2.getMessage() + str3;
                                                    x7.getClass();
                                                    Z0.b(str13);
                                                }
                                                try {
                                                    Thread.sleep(Math.min(3000L, ((long) i8) * 150));
                                                } catch (InterruptedException unused11) {
                                                }
                                            }
                                            str3 = str10;
                                            c0041vG = null;
                                        } catch (InterruptedException unused12) {
                                            return;
                                        }
                                    } catch (IOException e18) {
                                        e2 = e18;
                                        str3 = ")";
                                    }
                                }
                                return;
                        }
                    }
                }, "onex-lane-" + i3);
                thread2.setDaemon(true);
                thread2.start();
                i3++;
            }
            Thread thread3 = new Thread(new B0(k0, 1), "onex-watchdog");
            thread3.setDaemon(true);
            thread3.start();
            thread = new Thread(new B0(k0, 2), "onex-up");
        } else {
            final C0041v c0041vG = k0.g();
            final int i5 = 1;
            Thread thread4 = new Thread(new Runnable() { // from class: o.D0
                /* JADX WARN: Code duplicated, block: B:215:0x036b */
                /* JADX WARN: Code duplicated, block: B:219:0x0377 */
                /* JADX WARN: Code duplicated, block: B:221:0x0384 */
                /* JADX WARN: Code duplicated, block: B:222:0x0387 */
                /* JADX WARN: Code duplicated, block: B:224:0x0391 */
                /* JADX WARN: Code duplicated, block: B:225:0x0393 */
                /* JADX WARN: Code duplicated, block: B:229:0x03b8 */
                /* JADX WARN: Code duplicated, block: B:231:0x03bd */
                /* JADX WARN: Code duplicated, block: B:296:0x0164 */
                /* JADX WARN: Code duplicated, block: B:297:0x0119 */
                /* JADX WARN: Code duplicated, block: B:310:0x0419 */
                /* JADX WARN: Code duplicated, block: B:311:0x039d */
                /* JADX WARN: Code duplicated, block: B:58:0x0100 */
                /* JADX WARN: Code duplicated, block: B:62:0x0108 */
                /* JADX WARN: Code duplicated, block: B:64:0x0110 */
                /* JADX WARN: Code duplicated, block: B:68:0x0134 */
                /* JADX WARN: Code duplicated, block: B:70:0x0137 */
                /* JADX WARN: Instruction removed from duplicated block: B:231:0x03bd, please report this as an issue */
                /* JADX WARN: Instruction removed from duplicated block: B:70:0x0137, please report this as an issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r12v1 */
                /* JADX WARN: Type inference failed for: r12v10 */
                /* JADX WARN: Type inference failed for: r12v11 */
                /* JADX WARN: Type inference failed for: r12v12 */
                /* JADX WARN: Type inference failed for: r12v13 */
                /* JADX WARN: Type inference failed for: r12v14 */
                /* JADX WARN: Type inference failed for: r12v15 */
                /* JADX WARN: Type inference failed for: r12v16, types: [long] */
                /* JADX WARN: Type inference failed for: r12v17, types: [long] */
                /* JADX WARN: Type inference failed for: r12v18 */
                /* JADX WARN: Type inference failed for: r12v19 */
                /* JADX WARN: Type inference failed for: r12v2 */
                /* JADX WARN: Type inference failed for: r12v20 */
                /* JADX WARN: Type inference failed for: r12v21 */
                /* JADX WARN: Type inference failed for: r12v22 */
                /* JADX WARN: Type inference failed for: r12v23, types: [long] */
                /* JADX WARN: Type inference failed for: r12v25 */
                /* JADX WARN: Type inference failed for: r12v29 */
                /* JADX WARN: Type inference failed for: r12v3 */
                /* JADX WARN: Type inference failed for: r12v30 */
                /* JADX WARN: Type inference failed for: r12v31 */
                /* JADX WARN: Type inference failed for: r12v32 */
                /* JADX WARN: Type inference failed for: r12v33 */
                /* JADX WARN: Type inference failed for: r12v34 */
                /* JADX WARN: Type inference failed for: r12v35 */
                /* JADX WARN: Type inference failed for: r12v36 */
                /* JADX WARN: Type inference failed for: r12v37 */
                /* JADX WARN: Type inference failed for: r12v38 */
                /* JADX WARN: Type inference failed for: r12v39 */
                /* JADX WARN: Type inference failed for: r12v4 */
                /* JADX WARN: Type inference failed for: r12v40 */
                /* JADX WARN: Type inference failed for: r12v41 */
                /* JADX WARN: Type inference failed for: r12v42 */
                /* JADX WARN: Type inference failed for: r12v43 */
                /* JADX WARN: Type inference failed for: r17v0 */
                /* JADX WARN: Type inference failed for: r17v1, types: [long] */
                /* JADX WARN: Type inference failed for: r17v2 */
                /* JADX WARN: Type inference failed for: r17v3 */
                /* JADX WARN: Type inference failed for: r17v4 */
                /* JADX WARN: Type inference failed for: r23v1 */
                /* JADX WARN: Type inference failed for: r23v10 */
                /* JADX WARN: Type inference failed for: r23v11 */
                /* JADX WARN: Type inference failed for: r23v12 */
                /* JADX WARN: Type inference failed for: r23v13 */
                /* JADX WARN: Type inference failed for: r23v14 */
                /* JADX WARN: Type inference failed for: r23v15 */
                /* JADX WARN: Type inference failed for: r23v16 */
                /* JADX WARN: Type inference failed for: r23v17 */
                /* JADX WARN: Type inference failed for: r23v18 */
                /* JADX WARN: Type inference failed for: r23v19 */
                /* JADX WARN: Type inference failed for: r23v2 */
                /* JADX WARN: Type inference failed for: r23v20 */
                /* JADX WARN: Type inference failed for: r23v21 */
                /* JADX WARN: Type inference failed for: r23v22 */
                /* JADX WARN: Type inference failed for: r23v23 */
                /* JADX WARN: Type inference failed for: r23v24 */
                /* JADX WARN: Type inference failed for: r23v25 */
                /* JADX WARN: Type inference failed for: r23v26 */
                /* JADX WARN: Type inference failed for: r23v27 */
                /* JADX WARN: Type inference failed for: r23v28 */
                /* JADX WARN: Type inference failed for: r23v3 */
                /* JADX WARN: Type inference failed for: r23v4 */
                /* JADX WARN: Type inference failed for: r23v5 */
                /* JADX WARN: Type inference failed for: r23v6 */
                /* JADX WARN: Type inference failed for: r23v7 */
                /* JADX WARN: Type inference failed for: r23v8 */
                /* JADX WARN: Type inference failed for: r23v9 */
                @Override // java.lang.Runnable
                public final void run() {
                    ?? r17;
                    ?? r23;
                    long j;
                    ?? r12;
                    long j2;
                    IOException e;
                    ?? r24;
                    ?? r13;
                    ?? r25;
                    ?? r14;
                    long jCurrentTimeMillis;
                    long j3;
                    ?? r26;
                    ?? r15;
                    ?? r27;
                    String str2;
                    long j4;
                    IOException e2;
                    String str3;
                    long jCurrentTimeMillis2;
                    String str4;
                    int i6 = i5;
                    K0 k1 = k0;
                    switch (i6) {
                        case 0:
                            C0041v c0041v2 = c0041vG;
                            k1.getClass();
                            I0 i0 = new I0();
                            k1.n.add(i0);
                            long j5 = 0;
                            int i7 = 0;
                            while (!k1.d) {
                                AtomicLong atomicLong = k1.l;
                                long j6 = K0.J;
                                long andAdd = atomicLong.getAndAdd(j6);
                                long j7 = j6 + andAdd;
                                i0.b = j7;
                                i0.a = andAdd;
                                i0.c = System.currentTimeMillis();
                                synchronized (k1.j) {
                                    while (!k1.d && andAdd - k1.g > K0.K) {
                                        try {
                                            long j8 = j7;
                                            k1.j.wait(500L);
                                            j7 = j8;
                                        } catch (InterruptedException unused) {
                                            return;
                                        }
                                        break;
                                    }
                                    r17 = j7;
                                }
                                C0041v c0041vB2 = c0041v2;
                                long jMin = andAdd;
                                while (true) {
                                    if (k1.d || jMin >= r17) {
                                        j2 = j5;
                                        j = andAdd;
                                    } else {
                                        j2 = j5;
                                        if (k1.m < 0 || jMin < k1.m) {
                                            try {
                                                try {
                                                    if (jMin < k1.g) {
                                                        try {
                                                            j = andAdd;
                                                            r12 = r17;
                                                            jMin = Math.min(k1.g, (long) r12);
                                                            i0.a = jMin;
                                                            r12 = r12;
                                                        } catch (IOException e3) {
                                                            e = e3;
                                                            j = andAdd;
                                                            r12 = r17;
                                                            r24 = r12;
                                                            r13 = r12;
                                                            r14 = r13;
                                                            r25 = r24;
                                                            if (c0041vB2 != null) {
                                                                c0041vB2.close();
                                                            }
                                                            c0041vB2 = null;
                                                            i0.d = null;
                                                            if (k1.d) {
                                                                return;
                                                            }
                                                            if (System.currentTimeMillis() - i0.e < 1000) {
                                                                r15 = r14;
                                                                r26 = r25;
                                                                j5 = j2;
                                                                r12 = r15;
                                                                r23 = r26;
                                                            } else {
                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                if (j2 == 0) {
                                                                    j5 = jCurrentTimeMillis;
                                                                } else {
                                                                    j5 = j2;
                                                                }
                                                                if (jCurrentTimeMillis - j5 > 45000) {
                                                                    k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                    return;
                                                                }
                                                                i7++;
                                                                if (i7 > 1) {
                                                                    X0 x4 = k1.b;
                                                                    String str9 = "Lane reconnect (" + e.getMessage() + ")";
                                                                    x4.getClass();
                                                                    Z0.b(str9);
                                                                }
                                                                j3 = ((long) i7) * 150;
                                                                try {
                                                                    Thread.sleep(Math.min(3000L, j3));
                                                                    break;
                                                                } catch (InterruptedException unused7) {
                                                                }
                                                                r12 = j3;
                                                                r23 = r25;
                                                            }
                                                            andAdd = j;
                                                            r17 = r23;
                                                        }
                                                    } else {
                                                        j = andAdd;
                                                        r12 = r17;
                                                    }
                                                    long j9 = jMin;
                                                    if (j9 < r12) {
                                                        try {
                                                            if (c0041vB2 == null) {
                                                                c0041vB2 = C0041v.b(k1.a, 30000);
                                                            }
                                                            try {
                                                                i0.d = c0041vB2;
                                                                i0.c = System.currentTimeMillis();
                                                                long j10 = i0.c;
                                                                boolean z = j9 < k1.t;
                                                                try {
                                                                    c0041vB2.g("GET", 0, null, k1.c + "/d?o=" + j9 + "&n=" + (r12 - j9) + "&w=10000&a=" + k1.g + "&_=" + C0041v.d());
                                                                    long j11 = j10;
                                                                    C0006d c0006dF = c0041vB2.f();
                                                                    int i8 = c0006dF.a;
                                                                    if (i8 == 503 || i8 == 504 || (i8 >= 520 && i8 <= 524)) {
                                                                        r27 = r12;
                                                                        try {
                                                                            while (((InputStream) c0006dF.c).read(new byte[4096]) >= 0) {
                                                                            }
                                                                            if (!c0041vB2.e) {
                                                                                c0041vB2.close();
                                                                                c0041vB2 = null;
                                                                            }
                                                                            jMin = j9;
                                                                            r15 = r12;
                                                                            r26 = r27;
                                                                        } catch (IOException e4) {
                                                                            e = e4;
                                                                            jMin = j9;
                                                                            r14 = r12;
                                                                            r25 = r27;
                                                                            if (c0041vB2 != null) {
                                                                                c0041vB2.close();
                                                                            }
                                                                            c0041vB2 = null;
                                                                            i0.d = null;
                                                                            if (k1.d) {
                                                                                return;
                                                                            }
                                                                            if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                r15 = r14;
                                                                                r26 = r25;
                                                                            } else {
                                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                                if (j2 == 0) {
                                                                                    j5 = jCurrentTimeMillis;
                                                                                } else {
                                                                                    j5 = j2;
                                                                                }
                                                                                if (jCurrentTimeMillis - j5 > 45000) {
                                                                                    k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                    return;
                                                                                }
                                                                                i7++;
                                                                                if (i7 > 1) {
                                                                                    X0 x5 = k1.b;
                                                                                    String str10 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                    x5.getClass();
                                                                                    Z0.b(str10);
                                                                                }
                                                                                j3 = ((long) i7) * 150;
                                                                                try {
                                                                                    Thread.sleep(Math.min(3000L, j3));
                                                                                    break;
                                                                                } catch (InterruptedException unused8) {
                                                                                }
                                                                                r12 = j3;
                                                                                r23 = r25;
                                                                            }
                                                                            andAdd = j;
                                                                            r17 = r23;
                                                                        }
                                                                        j5 = j2;
                                                                        r12 = r15;
                                                                        r23 = r26;
                                                                        andAdd = j;
                                                                        r17 = r23;
                                                                    } else {
                                                                        if (i8 != 200) {
                                                                            if (i8 == 404) {
                                                                                str2 = "server rejected path or key (404)";
                                                                            } else if (i8 == 502) {
                                                                                str2 = "server could not reach SSH (502)";
                                                                            } else {
                                                                                str2 = "session lost (HTTP " + c0006dF.a + ")";
                                                                            }
                                                                            k1.d(new IOException(str2));
                                                                            return;
                                                                        }
                                                                        DataInputStream dataInputStream = new DataInputStream((InputStream) c0006dF.c);
                                                                        jMin = j9;
                                                                        boolean z2 = true;
                                                                        r12 = r12;
                                                                        ?? r28 = r23;
                                                                        while (true) {
                                                                            try {
                                                                                try {
                                                                                    int unsignedByte = dataInputStream.readUnsignedByte();
                                                                                    int unsignedShort = dataInputStream.readUnsignedShort();
                                                                                    byte[] bArr = new byte[unsignedShort];
                                                                                    r28 = r12;
                                                                                    r14 = 0;
                                                                                    r12 = 0;
                                                                                    ?? CurrentTimeMillis = 0;
                                                                                    try {
                                                                                        dataInputStream.readFully(bArr, 0, unsignedShort);
                                                                                        try {
                                                                                            if (unsignedByte != 0 || unsignedShort <= 0) {
                                                                                                j4 = j11;
                                                                                                if (unsignedByte == 2) {
                                                                                                    k1.m = jMin;
                                                                                                    k1.c(jMin, new byte[0]);
                                                                                                }
                                                                                            } else {
                                                                                                CurrentTimeMillis = System.currentTimeMillis();
                                                                                                i0.c = CurrentTimeMillis;
                                                                                                if (z2) {
                                                                                                    if (z) {
                                                                                                        k1.f(i0.c - j11);
                                                                                                    }
                                                                                                    z2 = false;
                                                                                                }
                                                                                                long j12 = unsignedShort;
                                                                                                boolean z3 = z2;
                                                                                                long j13 = jMin + j12;
                                                                                                j4 = j11;
                                                                                                if (j13 > k1.t) {
                                                                                                    k1.t = j13;
                                                                                                }
                                                                                                k1.c(jMin, bArr);
                                                                                                try {
                                                                                                    i0.a = j13;
                                                                                                    K0.G.addAndGet(j12);
                                                                                                    jMin = j13;
                                                                                                    z2 = z3;
                                                                                                } catch (IOException e5) {
                                                                                                    e = e5;
                                                                                                    jMin = j13;
                                                                                                    r13 = j12;
                                                                                                    r24 = r28;
                                                                                                    r14 = r13;
                                                                                                    r25 = r24;
                                                                                                    if (c0041vB2 != null) {
                                                                                                        c0041vB2.close();
                                                                                                    }
                                                                                                    c0041vB2 = null;
                                                                                                    i0.d = null;
                                                                                                    if (k1.d) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                                        r15 = r14;
                                                                                                        r26 = r25;
                                                                                                        j5 = j2;
                                                                                                        r12 = r15;
                                                                                                        r23 = r26;
                                                                                                    } else {
                                                                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                                                                        if (j2 == 0) {
                                                                                                            j5 = jCurrentTimeMillis;
                                                                                                        } else {
                                                                                                            j5 = j2;
                                                                                                        }
                                                                                                        if (jCurrentTimeMillis - j5 > 45000) {
                                                                                                            k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                                            return;
                                                                                                        }
                                                                                                        i7++;
                                                                                                        if (i7 > 1) {
                                                                                                            X0 x6 = k1.b;
                                                                                                            String str11 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                                            x6.getClass();
                                                                                                            Z0.b(str11);
                                                                                                        }
                                                                                                        j3 = ((long) i7) * 150;
                                                                                                        try {
                                                                                                            Thread.sleep(Math.min(3000L, j3));
                                                                                                            break;
                                                                                                        } catch (InterruptedException unused9) {
                                                                                                        }
                                                                                                        r12 = j3;
                                                                                                        r23 = r25;
                                                                                                    }
                                                                                                    andAdd = j;
                                                                                                    r17 = r23;
                                                                                                }
                                                                                            }
                                                                                            r12 = r28;
                                                                                            j11 = j4;
                                                                                            r28 = r28;
                                                                                        } catch (IOException e6) {
                                                                                            e = e6;
                                                                                            r13 = CurrentTimeMillis;
                                                                                            r24 = r28;
                                                                                        }
                                                                                    } catch (IOException e7) {
                                                                                        e = e7;
                                                                                        r25 = r28;
                                                                                        if (c0041vB2 != null) {
                                                                                            c0041vB2.close();
                                                                                        }
                                                                                        c0041vB2 = null;
                                                                                        i0.d = null;
                                                                                        if (k1.d) {
                                                                                            return;
                                                                                        }
                                                                                        if (System.currentTimeMillis() - i0.e < 1000) {
                                                                                            r15 = r14;
                                                                                            r26 = r25;
                                                                                            j5 = j2;
                                                                                            r12 = r15;
                                                                                            r23 = r26;
                                                                                        } else {
                                                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                                                            if (j2 == 0) {
                                                                                                j5 = jCurrentTimeMillis;
                                                                                            } else {
                                                                                                j5 = j2;
                                                                                            }
                                                                                            if (jCurrentTimeMillis - j5 > 45000) {
                                                                                                k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                                                return;
                                                                                            }
                                                                                            i7++;
                                                                                            if (i7 > 1) {
                                                                                                X0 x7 = k1.b;
                                                                                                String str12 = "Lane reconnect (" + e.getMessage() + ")";
                                                                                                x7.getClass();
                                                                                                Z0.b(str12);
                                                                                            }
                                                                                            j3 = ((long) i7) * 150;
                                                                                            try {
                                                                                                Thread.sleep(Math.min(3000L, j3));
                                                                                                break;
                                                                                            } catch (InterruptedException unused10) {
                                                                                            }
                                                                                            r12 = j3;
                                                                                            r23 = r25;
                                                                                        }
                                                                                        andAdd = j;
                                                                                        r17 = r23;
                                                                                    }
                                                                                } catch (IOException e8) {
                                                                                    e = e8;
                                                                                    r14 = r12;
                                                                                    r25 = r28;
                                                                                }
                                                                            } catch (EOFException unused6) {
                                                                                r23 = r12;
                                                                                if (!c0041vB2.e) {
                                                                                    c0041vB2.close();
                                                                                    c0041vB2 = null;
                                                                                }
                                                                                i7 = 0;
                                                                                andAdd = j;
                                                                                r17 = r23;
                                                                                j5 = 0;
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (IOException e9) {
                                                                    e = e9;
                                                                    r27 = r12;
                                                                }
                                                            } catch (IOException e10) {
                                                                e = e10;
                                                                r27 = r12;
                                                            }
                                                        } catch (IOException e11) {
                                                            e = e11;
                                                            jMin = j9;
                                                            r24 = r12;
                                                            r13 = r12;
                                                            r14 = r13;
                                                            r25 = r24;
                                                            if (c0041vB2 != null) {
                                                                c0041vB2.close();
                                                            }
                                                            c0041vB2 = null;
                                                            i0.d = null;
                                                            if (k1.d) {
                                                                return;
                                                            }
                                                            if (System.currentTimeMillis() - i0.e < 1000) {
                                                                r15 = r14;
                                                                r26 = r25;
                                                                j5 = j2;
                                                                r12 = r15;
                                                                r23 = r26;
                                                            } else {
                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                if (j2 == 0) {
                                                                    j5 = jCurrentTimeMillis;
                                                                } else {
                                                                    j5 = j2;
                                                                }
                                                                if (jCurrentTimeMillis - j5 > 45000) {
                                                                    k1.d(new IOException("download keeps failing: " + e.getMessage()));
                                                                    return;
                                                                }
                                                                i7++;
                                                                if (i7 > 1) {
                                                                    X0 x8 = k1.b;
                                                                    String str13 = "Lane reconnect (" + e.getMessage() + ")";
                                                                    x8.getClass();
                                                                    Z0.b(str13);
                                                                }
                                                                j3 = ((long) i7) * 150;
                                                                try {
                                                                    Thread.sleep(Math.min(3000L, j3));
                                                                    break;
                                                                } catch (InterruptedException unused11) {
                                                                }
                                                                r12 = j3;
                                                                r23 = r25;
                                                            }
                                                            andAdd = j;
                                                            r17 = r23;
                                                        }
                                                    }
                                                } catch (IOException e12) {
                                                    e = e12;
                                                }
                                            } catch (IOException e13) {
                                                e = e13;
                                                j = andAdd;
                                                r24 = r17;
                                                r13 = r12;
                                            }
                                        } else {
                                            j = andAdd;
                                        }
                                    }
                                    break;
                                }
                                i0.a = -1L;
                                i0.b = -1L;
                                if (k1.m >= 0 && j >= k1.m) {
                                    if (c0041vB2 != null) {
                                        c0041vB2.close();
                                        return;
                                    }
                                    return;
                                }
                                c0041v2 = c0041vB2;
                                j5 = j2;
                            }
                            if (c0041v2 != null) {
                                c0041v2.close();
                                return;
                            }
                            return;
                        default:
                            C0041v c0041vG2 = c0041vG;
                            long j14 = 0;
                            int i9 = 0;
                            while (!k1.d) {
                                String str14 = ")";
                                try {
                                    try {
                                        if (c0041vG2 == null) {
                                            c0041vG2 = k1.g();
                                        }
                                        k1.i = c0041vG2;
                                        C0006d c0006dF2 = c0041vG2.f();
                                        int i10 = c0006dF2.a;
                                        if (i10 != 200) {
                                            if (i10 == 404) {
                                                str4 = "server rejected path or key (404)";
                                            } else if (i10 == 502) {
                                                str4 = "server could not reach SSH (502)";
                                            } else {
                                                str4 = "session lost (HTTP " + c0006dF2.a + ")";
                                            }
                                            k1.d(new IOException(str4));
                                            return;
                                        }
                                        DataInputStream dataInputStream2 = new DataInputStream((InputStream) c0006dF2.c);
                                        byte[] bArr2 = new byte[65535];
                                        try {
                                            while (!k1.d) {
                                                try {
                                                    int unsignedByte2 = dataInputStream2.readUnsignedByte();
                                                    int unsignedShort2 = dataInputStream2.readUnsignedShort();
                                                    dataInputStream2.readFully(bArr2, 0, unsignedShort2);
                                                    try {
                                                        if (unsignedByte2 != 0 || unsignedShort2 <= 0) {
                                                            str3 = str14;
                                                            if (unsignedByte2 == 2) {
                                                                k1.b.getClass();
                                                                Z0.b("Server closed the session");
                                                                k1.d = true;
                                                                k1.f.offer(K0.I);
                                                                c0041vG2.close();
                                                                return;
                                                            }
                                                            j14 = 0;
                                                            i9 = 0;
                                                            if (c0041vG2 != null) {
                                                                c0041vG2.close();
                                                            }
                                                            if (k1.d) {
                                                                return;
                                                            }
                                                            jCurrentTimeMillis2 = System.currentTimeMillis();
                                                            if (j14 == 0) {
                                                                j14 = jCurrentTimeMillis2;
                                                            }
                                                            if (jCurrentTimeMillis2 - j14 > 45000) {
                                                                k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                                return;
                                                            }
                                                            i9++;
                                                            if (i9 > 1) {
                                                                X0 x9 = k1.b;
                                                                String str15 = "Download reconnect (" + e2.getMessage() + str3;
                                                                x9.getClass();
                                                                Z0.b(str15);
                                                            }
                                                            try {
                                                                Thread.sleep(Math.min(3000L, ((long) i9) * 150));
                                                            } catch (InterruptedException unused12) {
                                                            }
                                                            c0041vG2 = null;
                                                        } else {
                                                            try {
                                                                byte[] bArr3 = new byte[unsignedShort2];
                                                                System.arraycopy(bArr2, 0, bArr3, 0, unsignedShort2);
                                                                while (true) {
                                                                    if (k1.d) {
                                                                        str3 = str14;
                                                                    } else {
                                                                        str3 = str14;
                                                                        if (!k1.f.offer(bArr3, 1L, TimeUnit.SECONDS)) {
                                                                            str14 = str3;
                                                                        }
                                                                    }
                                                                }
                                                                long j15 = unsignedShort2;
                                                                k1.g += j15;
                                                                K0.G.addAndGet(j15);
                                                                if (k1.g - k1.h >= 524288) {
                                                                    long j16 = k1.g;
                                                                    k1.h = j16;
                                                                    if (k1.B.tryAcquire()) {
                                                                        k1.C.execute(new E0(k1, j16));
                                                                    }
                                                                }
                                                            } catch (IOException e14) {
                                                                e2 = e14;
                                                                str3 = str14;
                                                            }
                                                        }
                                                        j14 = 0;
                                                        i9 = 0;
                                                        str14 = str3;
                                                    } catch (IOException e15) {
                                                        e2 = e15;
                                                    }
                                                } catch (EOFException unused13) {
                                                    str3 = str14;
                                                    try {
                                                        c0041vG2.close();
                                                    } catch (IOException e17) {
                                                        e2 = e17;
                                                        if (c0041vG2 != null) {
                                                            c0041vG2.close();
                                                        }
                                                        if (k1.d) {
                                                            return;
                                                        }
                                                        jCurrentTimeMillis2 = System.currentTimeMillis();
                                                        if (j14 == 0) {
                                                            j14 = jCurrentTimeMillis2;
                                                        }
                                                        if (jCurrentTimeMillis2 - j14 > 45000) {
                                                            k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                            return;
                                                        }
                                                        i9++;
                                                        if (i9 > 1) {
                                                            X0 x10 = k1.b;
                                                            String str16 = "Download reconnect (" + e2.getMessage() + str3;
                                                            x10.getClass();
                                                            Z0.b(str16);
                                                        }
                                                        try {
                                                            Thread.sleep(Math.min(3000L, ((long) i9) * 150));
                                                        } catch (InterruptedException unused14) {
                                                        }
                                                    }
                                                    c0041vG2 = null;
                                                }
                                            }
                                            c0041vG2.close();
                                        } catch (IOException e18) {
                                            e2 = e18;
                                            if (c0041vG2 != null) {
                                                c0041vG2.close();
                                            }
                                            if (k1.d) {
                                                return;
                                            }
                                            jCurrentTimeMillis2 = System.currentTimeMillis();
                                            if (j14 == 0) {
                                                j14 = jCurrentTimeMillis2;
                                            }
                                            if (jCurrentTimeMillis2 - j14 > 45000) {
                                                k1.d(new IOException("download keeps failing: " + e2.getMessage()));
                                                return;
                                            }
                                            i9++;
                                            if (i9 > 1) {
                                                X0 x11 = k1.b;
                                                String str17 = "Download reconnect (" + e2.getMessage() + str3;
                                                x11.getClass();
                                                Z0.b(str17);
                                            }
                                            try {
                                                Thread.sleep(Math.min(3000L, ((long) i9) * 150));
                                            } catch (InterruptedException unused15) {
                                            }
                                        }
                                        str3 = str14;
                                        c0041vG2 = null;
                                    } catch (InterruptedException unused16) {
                                        return;
                                    }
                                } catch (IOException e19) {
                                    e2 = e19;
                                    str3 = ")";
                                }
                            }
                            return;
                    }
                }
            }, "onex-dl");
            thread4.setDaemon(true);
            thread4.start();
            thread = new Thread(new B0(k0, 2), "onex-up");
        }
        thread.setDaemon(true);
        thread.start();
    }

    @Override // com.jcraft.jsch.Proxy
    public InputStream getInputStream() {
        return ((K0) this.c).E;
    }

    @Override // com.jcraft.jsch.Proxy
    public OutputStream getOutputStream() {
        return ((K0) this.c).F;
    }

    @Override // com.jcraft.jsch.Proxy
    public Socket getSocket() {
        return null;
    }
}
