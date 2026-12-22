package o;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class K0 {
    public static final AtomicLong G = new AtomicLong();
    public static final AtomicLong H = new AtomicLong();
    public static final byte[] I = new byte[0];
    public static final int J = Integer.getInteger("onex.chunk", 524288).intValue();
    public static final long K = Long.getLong("onex.ahead", 16777216L).longValue();
    public static final long L = Long.getLong("onex.stall", 0L).longValue();
    public long A;
    public final Semaphore B;
    public final ExecutorService C;
    public final LinkedBlockingQueue D;
    public final H0 E;
    public final J0 F;
    public final A0 a;
    public final X0 b;
    public final String c;
    public volatile boolean d;
    public volatile IOException e;
    public final LinkedBlockingQueue f;
    public volatile long g;
    public volatile long h;
    public volatile C0041v i;
    public final Object j;
    public final TreeMap k;
    public final AtomicLong l;
    public volatile long m;
    public final CopyOnWriteArrayList n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile long f2o;
    public volatile long p;
    public volatile double q;
    public final long[] r;
    public int s;
    public volatile long t;
    public final AtomicInteger u;
    public volatile int v;
    public volatile int w;
    public final Object x;
    public final ArrayDeque y;
    public int z;

    public K0(A0 a0, X0 x0) {
        String strSubstring;
        SecureRandom secureRandom = new SecureRandom();
        this.d = false;
        this.f = new LinkedBlockingQueue(512);
        this.g = 0L;
        this.h = 0L;
        this.j = new Object();
        this.k = new TreeMap();
        this.l = new AtomicLong();
        this.m = -1L;
        this.n = new CopyOnWriteArrayList();
        this.f2o = System.currentTimeMillis();
        long j = L;
        this.p = j <= 0 ? 1200L : j;
        this.q = 0.0d;
        this.r = new long[31];
        this.s = 0;
        this.t = 0L;
        this.u = new AtomicInteger();
        this.v = 0;
        this.w = 0;
        this.x = new Object();
        this.y = new ArrayDeque();
        this.z = 0;
        this.A = 0L;
        this.D = new LinkedBlockingQueue();
        this.E = new H0(this);
        this.F = new J0(this, 0);
        this.a = a0;
        this.b = x0;
        byte[] bArr = new byte[16];
        secureRandom.nextBytes(bArr);
        String strE = e(bArr);
        String str = a0.y;
        String strTrim = str == null ? "" : str.trim();
        while (strTrim.endsWith("/")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        strTrim = strTrim.startsWith("/") ? strTrim : "/".concat(strTrim);
        String str2 = strTrim.equals("/") ? "" : strTrim;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("/");
        sb.append(strE);
        sb.append(".");
        String str3 = a0.z;
        if (str3 == null || str3.isEmpty()) {
            strSubstring = "0";
        } else {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(new SecretKeySpec(str3.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
                strSubstring = e(mac.doFinal(strE.getBytes(StandardCharsets.US_ASCII))).substring(0, 32);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        sb.append(strSubstring);
        this.c = sb.toString();
        this.B = new Semaphore(Math.max(1, a0.P));
        this.C = Executors.newFixedThreadPool(Math.max(1, a0.P) + 1, new C0());
    }

    public static void a(final K0 k0) {
        final byte[] bArr;
        final long j;
        while (!k0.d) {
            try {
                k0.B.acquire();
                synchronized (k0.x) {
                    while (!k0.d && k0.z == 0) {
                        try {
                            k0.x.wait();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (k0.d) {
                        k0.B.release();
                        return;
                    }
                    int i = k0.z;
                    k0.a.getClass();
                    int iMin = Math.min(i, 262144);
                    bArr = new byte[iMin];
                    int i2 = 0;
                    while (i2 < iMin) {
                        byte[] bArr2 = (byte[]) k0.y.peekFirst();
                        int iMin2 = Math.min(bArr2.length, iMin - i2);
                        System.arraycopy(bArr2, 0, bArr, i2, iMin2);
                        i2 += iMin2;
                        if (iMin2 == bArr2.length) {
                            k0.y.pollFirst();
                        } else {
                            int length = bArr2.length - iMin2;
                            byte[] bArr3 = new byte[length];
                            System.arraycopy(bArr2, iMin2, bArr3, 0, length);
                            k0.y.pollFirst();
                            k0.y.addFirst(bArr3);
                        }
                    }
                    k0.z -= iMin;
                    j = k0.A;
                    k0.A = 1 + j;
                    k0.x.notifyAll();
                }
                k0.C.execute(new Runnable() { // from class: o.G0
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j2 = j;
                        byte[] bArr4 = bArr;
                        K0 k1 = this.a;
                        Semaphore semaphore = k1.B;
                        try {
                            k1.i(j2, bArr4);
                        } finally {
                            semaphore.release();
                        }
                    }
                });
            } catch (InterruptedException unused) {
                return;
            } catch (Exception e) {
                k0.d(new IOException("upload: " + e));
                return;
            }
        }
    }

    public static String e(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    public final void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.f.clear();
        this.f.offer(I);
        synchronized (this.x) {
            this.x.notifyAll();
        }
        C0041v c0041v = this.i;
        if (c0041v != null) {
            c0041v.close();
        }
        this.C.execute(new B0(this, 0));
        this.C.shutdown();
    }

    public final void c(long j, byte[] bArr) {
        Map.Entry entryFirstEntry;
        synchronized (this.j) {
            try {
                if (bArr.length > 0 && ((long) bArr.length) + j > this.g) {
                    if (j < this.g) {
                        bArr = Arrays.copyOfRange(bArr, (int) (this.g - j), bArr.length);
                        j = this.g;
                    }
                    byte[] bArr2 = (byte[]) this.k.get(Long.valueOf(j));
                    if (bArr2 == null || bArr2.length < bArr.length) {
                        this.k.put(Long.valueOf(j), bArr);
                    }
                }
                long j2 = this.g;
                while (!this.d && (entryFirstEntry = this.k.firstEntry()) != null && ((Long) entryFirstEntry.getKey()).longValue() <= this.g) {
                    this.k.pollFirstEntry();
                    long jLongValue = ((Long) entryFirstEntry.getKey()).longValue();
                    byte[] bArrCopyOfRange = (byte[]) entryFirstEntry.getValue();
                    if (((long) bArrCopyOfRange.length) + jLongValue > this.g) {
                        if (jLongValue < this.g) {
                            bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, (int) (this.g - jLongValue), bArrCopyOfRange.length);
                        }
                        while (!this.d && !this.f.offer(bArrCopyOfRange, 1L, TimeUnit.SECONDS)) {
                            try {
                            } catch (InterruptedException unused) {
                                return;
                            }
                        }
                        this.g += (long) bArrCopyOfRange.length;
                    }
                }
                if (this.g != j2) {
                    this.f2o = System.currentTimeMillis();
                }
                if (this.m >= 0 && this.g >= this.m && !this.d) {
                    getClass();
                    Z0.b("Server closed the session");
                    this.d = true;
                    this.f.offer(I);
                }
                this.j.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.g - this.h >= 524288) {
            long j3 = this.g;
            this.h = j3;
            if (this.B.tryAcquire()) {
                this.C.execute(new E0(this, j3));
            }
        }
    }

    public final void d(IOException iOException) {
        if (this.d) {
            return;
        }
        if (this.e == null) {
            this.e = iOException;
        }
        X0 x0 = this.b;
        String str = "Transport error: " + iOException.getMessage();
        x0.getClass();
        Z0.b(str);
        b();
    }

    public final void f(long j) {
        long j2;
        synchronized (this.r) {
            long[] jArr = this.r;
            int i = this.s;
            jArr[i % jArr.length] = j;
            int i2 = i + 1;
            this.s = i2;
            int iMin = Math.min(i2, jArr.length);
            long[] jArrCopyOf = Arrays.copyOf(this.r, iMin);
            Arrays.sort(jArrCopyOf);
            j2 = jArrCopyOf[iMin / 2];
        }
        this.q = j2;
        if (L <= 0) {
            this.p = Math.max(500L, Math.min(2000L, j2 * 3));
        }
    }

    public final C0041v g() throws IOException {
        C0041v c0041vB = C0041v.b(this.a, 30000);
        try {
            c0041vB.g("GET", 0, null, this.c + "/d?o=" + this.g + "&_=" + C0041v.d());
            return c0041vB;
        } catch (IOException e) {
            c0041vB.close();
            throw e;
        }
    }

    public final int h(String str, int i, byte[] bArr) throws IOException {
        C0041v c0041vB = (C0041v) this.D.poll();
        boolean z = c0041vB == null;
        if (z) {
            c0041vB = C0041v.b(this.a, 30000);
        }
        try {
            c0041vB.g("POST", i, bArr, str);
            C0006d c0006dF = c0041vB.f();
            while (((InputStream) c0006dF.c).read(new byte[4096]) >= 0) {
            }
            if (!c0041vB.e || this.d) {
                c0041vB.close();
            } else {
                this.D.offer(c0041vB);
            }
            return c0006dF.a;
        } catch (IOException e) {
            c0041vB.close();
            if (z || this.d) {
                throw e;
            }
            return h(str, i, bArr);
        }
    }

    public final void i(long j, byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (!this.d) {
            try {
                long j2 = this.g;
                int iH = h(this.c + "/u?s=" + j + "&a=" + j2 + "&_=" + C0041v.d(), bArr.length, bArr);
                if (iH == 200) {
                    if (j2 > this.h) {
                        this.h = j2;
                    }
                    H.addAndGet(bArr.length);
                    return;
                }
                if (iH != 503) {
                    d(new IOException("upload rejected (HTTP " + iH + ")"));
                    return;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > 45000) {
                    d(new IOException("upload keeps failing"));
                    return;
                } else {
                    i++;
                    try {
                        Thread.sleep(Math.min(3000L, ((long) i) * 100));
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (IOException unused2) {
                if (this.d) {
                    return;
                }
            }
        }
    }
}
