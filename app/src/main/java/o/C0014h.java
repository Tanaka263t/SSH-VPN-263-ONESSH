package o;

import com.jcraft.jsch.jzlib.Compression;
import java.util.function.Supplier;

/* JADX INFO: renamed from: o.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0014h implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0014h(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return Compression.lambda$compress$1(this.b);
            default:
                return Compression.lambda$uncompress$2(this.b);
        }
    }
}
