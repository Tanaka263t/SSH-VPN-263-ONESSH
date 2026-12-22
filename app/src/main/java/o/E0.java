package o;

import java.io.IOException;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements Runnable {
    public final /* synthetic */ K0 a;
    public final /* synthetic */ long b;

    public /* synthetic */ E0(K0 k0, long j) {
        this.a = k0;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.b;
        K0 k0 = this.a;
        Semaphore semaphore = k0.B;
        try {
            k0.h(k0.c + "/u?a=" + j + "&_=" + C0041v.d(), 0, new byte[0]);
        } catch (IOException unused) {
        } finally {
            semaphore.release();
        }
    }
}
