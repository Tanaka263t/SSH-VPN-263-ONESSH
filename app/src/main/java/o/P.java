package o;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements InterfaceC0048y0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ P(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // o.InterfaceC0048y0
    public void a(H h) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                String[] strArr = MainActivity.e1;
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.getClass();
                mainActivity.R(((G) obj).k, "-open", h.a, false);
                mainActivity.i0("Saved locked and open copies to Download/OneSSH");
                break;
            default:
                String[] strArr2 = MainActivity.e1;
                MainActivity mainActivity2 = (MainActivity) obj2;
                mainActivity2.getClass();
                G g = (G) obj;
                mainActivity2.R(g.k, g.a ? "" : "-open", h.a, true);
                break;
        }
    }

    public void b(byte[] bArr, byte[] bArr2, int i, int i2) {
        OutputStream outputStream = (OutputStream) this.b;
        Socket socket = (Socket) this.c;
        byte[] bArr3 = new byte[bArr.length + 3 + i2];
        bArr3[0] = (byte) (i2 >> 8);
        bArr3[1] = (byte) i2;
        bArr3[2] = (byte) (bArr.length + 3);
        System.arraycopy(bArr, 0, bArr3, 3, bArr.length);
        System.arraycopy(bArr2, i, bArr3, bArr.length + 3, i2);
        try {
            synchronized (outputStream) {
                try {
                    outputStream.write(bArr3);
                    outputStream.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IOException unused) {
            C.a(socket);
        }
    }
}
