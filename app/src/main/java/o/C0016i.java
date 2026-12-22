package o;

import com.jcraft.jsch.juz.Compression;
import java.util.function.Supplier;
import java.util.zip.DataFormatException;

/* JADX INFO: renamed from: o.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0016i implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0016i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return ((Compression) this.b).lambda$init$0();
            case 1:
                return Compression.lambda$uncompress$1((DataFormatException) this.b);
            default:
                return ((com.jcraft.jsch.jzlib.Compression) this.b).lambda$init$0();
        }
    }
}
