package o;

import java.io.IOException;
import java.io.UncheckedIOException;
import javax.net.ssl.SNIHostName;

/* JADX INFO: renamed from: o.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0012g {
    public static /* synthetic */ UncheckedIOException c(IOException iOException) {
        return new UncheckedIOException(iOException);
    }

    public static /* synthetic */ SNIHostName i(String str) {
        return new SNIHostName(str);
    }

    public static /* synthetic */ void j() {
    }
}
