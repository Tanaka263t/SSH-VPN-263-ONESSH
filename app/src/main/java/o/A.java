package o;

import android.app.Activity;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ A(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C c = (C) this.b;
                ServerSocket serverSocket = (ServerSocket) this.d;
                boolean z = this.c;
                while (c.e) {
                    try {
                        Socket socketAccept = serverSocket.accept();
                        socketAccept.setTcpNoDelay(true);
                        Thread thread = new Thread(new A(c, z, socketAccept), "onex-client");
                        thread.setDaemon(true);
                        thread.start();
                    } catch (IOException unused) {
                        if (!c.e) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                C c2 = (C) this.b;
                c2.getClass();
                boolean z2 = this.c;
                Socket socket = (Socket) this.d;
                try {
                    if (z2) {
                        c2.c(socket);
                    } else {
                        c2.b(socket);
                    }
                } catch (Exception unused2) {
                    C.a(socket);
                    return;
                }
                break;
            default:
                h1.h((Activity) this.b, (JSONObject) this.d, this.c);
                break;
        }
    }

    public /* synthetic */ A(C c, boolean z, Socket socket) {
        this.a = 1;
        this.b = c;
        this.c = z;
        this.d = socket;
    }
}
