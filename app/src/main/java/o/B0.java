package o;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ K0 b;

    public /* synthetic */ B0(K0 k0, int i) {
        this.a = i;
        this.b = k0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        Iterator it;
        long j2;
        switch (this.a) {
            case 0:
                K0 k0 = this.b;
                k0.getClass();
                try {
                    C0041v c0041vB = C0041v.b(k0.a, 5000);
                    c0041vB.g("POST", 0, new byte[0], k0.c + "/x");
                    c0041vB.f();
                    c0041vB.close();
                    while (true) {
                        C0041v c0041v = (C0041v) k0.D.poll();
                        if (c0041v == null) {
                            return;
                        } else {
                            c0041v.close();
                        }
                    }
                } catch (Exception unused) {
                }
                break;
            case 1:
                final K0 k1 = this.b;
                k1.getClass();
                boolean z = Boolean.getBoolean("onex.debug");
                long j3 = -1;
                long j4 = 0;
                while (!k1.d) {
                    try {
                        Thread.sleep(100L);
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!z || jCurrentTimeMillis - j4 <= 5000) {
                        j4 = j4;
                    } else {
                        PrintStream printStream = System.err;
                        StringBuilder sb = new StringBuilder("watchdog ");
                        sb.append("kicks=" + k1.w + " rescues=" + k1.v + " stallMs=" + k1.p + " ttfb=" + ((long) k1.q) + "ms");
                        printStream.println(sb.toString());
                        j4 = jCurrentTimeMillis;
                    }
                    synchronized (k1.j) {
                        try {
                            final long j5 = k1.g;
                            if (!k1.k.isEmpty()) {
                                long jLongValue = ((Long) k1.k.firstKey()).longValue();
                                if (jCurrentTimeMillis - k1.f2o < k1.p) {
                                    j = j3;
                                } else {
                                    Iterator it2 = k1.n.iterator();
                                    while (it2.hasNext()) {
                                        I0 i0 = (I0) it2.next();
                                        if (i0.a < 0 || i0.a > j5 || j5 >= i0.b) {
                                            it = it2;
                                            j2 = j3;
                                        } else {
                                            j2 = j3;
                                            if (jCurrentTimeMillis - i0.c >= k1.p) {
                                                it = it2;
                                                if (jCurrentTimeMillis - i0.e > k1.p * 2) {
                                                    i0.e = jCurrentTimeMillis;
                                                    k1.w++;
                                                    C0041v c0041v2 = i0.d;
                                                    if (c0041v2 != null) {
                                                        c0041v2.close();
                                                    }
                                                }
                                            } else {
                                                it = it2;
                                            }
                                        }
                                        j3 = j2;
                                        it2 = it;
                                    }
                                    j = j3;
                                    if (k1.u.get() < 2) {
                                        k1.u.incrementAndGet();
                                        final long jMin = Math.min(jLongValue, ((long) K0.J) + j5);
                                        Thread thread = new Thread(new Runnable() { // from class: o.F0
                                            @Override // java.lang.Runnable
                                            public final void run() throws Throwable {
                                                Throwable th;
                                                K0 k2 = k1;
                                                long j6 = j5;
                                                long j7 = jMin;
                                                k2.getClass();
                                                I0 i1 = new I0();
                                                i1.a = j6;
                                                i1.b = j7;
                                                i1.c = System.currentTimeMillis();
                                                i1.e = i1.c;
                                                k2.n.add(i1);
                                                C0041v c0041v3 = null;
                                                try {
                                                    k2.v++;
                                                    C0041v c0041vB2 = C0041v.b(k2.a, 15000);
                                                    try {
                                                        i1.d = c0041vB2;
                                                        i1.c = System.currentTimeMillis();
                                                        while (!k2.d && j6 < j7 && k2.g < j7) {
                                                            c0041vB2.g("GET", 0, null, k2.c + "/d?o=" + j6 + "&n=" + (j7 - j6) + "&w=5000&a=" + k2.g + "&_=" + C0041v.d());
                                                            C0006d c0006dF = c0041vB2.f();
                                                            if (c0006dF.a != 200) {
                                                                do {
                                                                } while (((InputStream) c0006dF.c).read(new byte[4096]) >= 0);
                                                            } else {
                                                                DataInputStream dataInputStream = new DataInputStream((InputStream) c0006dF.c);
                                                                while (true) {
                                                                    try {
                                                                        int unsignedByte = dataInputStream.readUnsignedByte();
                                                                        int unsignedShort = dataInputStream.readUnsignedShort();
                                                                        byte[] bArr = new byte[unsignedShort];
                                                                        dataInputStream.readFully(bArr, 0, unsignedShort);
                                                                        if (unsignedByte == 0 && unsignedShort > 0) {
                                                                            i1.c = System.currentTimeMillis();
                                                                            k2.c(j6, bArr);
                                                                            j6 += (long) unsignedShort;
                                                                            i1.a = j6;
                                                                        }
                                                                    } catch (EOFException unused3) {
                                                                        if (!c0041vB2.e) {
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c0041vB2.close();
                                                    } catch (IOException unused4) {
                                                        c0041v3 = c0041vB2;
                                                        if (c0041v3 != null) {
                                                            c0041v3.close();
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        c0041v3 = c0041vB2;
                                                        if (c0041v3 != null) {
                                                            c0041v3.close();
                                                        }
                                                        k2.n.remove(i1);
                                                        k2.u.decrementAndGet();
                                                        throw th;
                                                    }
                                                } catch (IOException unused5) {
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                                k2.n.remove(i1);
                                                k2.u.decrementAndGet();
                                            }
                                        }, "onex-rescue");
                                        thread.setDaemon(true);
                                        thread.start();
                                    }
                                    k1.f2o = jCurrentTimeMillis;
                                }
                                j3 = j;
                            } else if (j5 != j3) {
                                j3 = j5;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return;
            default:
                K0.a(this.b);
                return;
        }
    }
}
