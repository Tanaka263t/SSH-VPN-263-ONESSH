package o;

import com.jcraft.jsch.Proxy;
import com.jcraft.jsch.SocketFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements Proxy {
    public final A0 a;
    public final X0 b;
    public Socket c;
    public M0 d;
    public J0 e;

    public N0(A0 a0, X0 x0) {
        this.a = a0;
        this.b = x0;
    }

    @Override // com.jcraft.jsch.Proxy
    public final void close() {
        try {
            Socket socket = this.c;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.jcraft.jsch.Proxy
    public final void connect(SocketFactory socketFactory, String str, int i, int i2) throws InterruptedException, NoSuchAlgorithmException, IOException, KeyManagementException {
        A0 a0 = this.a;
        String str2 = a0.e;
        int i3 = 1;
        boolean z = (str2 == null || str2.trim().isEmpty()) ? false : true;
        String strTrim = (z ? a0.e : a0.c).trim();
        int i4 = z ? a0.f : a0.d;
        Socket socket = new Socket();
        socket.setTcpNoDelay(true);
        socket.setKeepAlive(true);
        socket.connect(new InetSocketAddress(strTrim, i4), 15000);
        this.c = socket;
        boolean z2 = a0.h;
        X0 x0 = this.b;
        if (z2) {
            String str3 = a0.i;
            String strTrim2 = (str3 == null || str3.trim().isEmpty()) ? strTrim : a0.i.trim();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new C0035s(i3)}, new SecureRandom());
            SSLSocket sSLSocket = (SSLSocket) sSLContext.getSocketFactory().createSocket(socket, strTrim2, i4, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (!strTrim2.matches("[0-9.]+") && !strTrim2.contains(":")) {
                sSLParameters.setServerNames(Collections.singletonList(AbstractC0012g.i(strTrim2)));
            }
            sSLSocket.setSSLParameters(sSLParameters);
            sSLSocket.startHandshake();
            this.c = sSLSocket;
            String str4 = a0.c() ? "SSL handshake done" : "SSL handshake done (SNI " + strTrim2 + ")";
            x0.getClass();
            Z0.b(str4);
        }
        this.d = new M0(this.c.getInputStream());
        this.e = new J0(this.c.getOutputStream(), 1);
        String str5 = a0.g;
        String strTrim3 = str5 == null ? "" : str5.trim();
        if (strTrim3.isEmpty()) {
            return;
        }
        String strTrim4 = a0.c.trim();
        String strValueOf = String.valueOf(a0.d);
        String[] strArrSplit = strTrim3.replace("[host_port]", strTrim4 + ":" + strValueOf).replace("[host]", strTrim4).replace("[port]", strValueOf).replace("[protocol]", "HTTP/1.1").replace("[ua]", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36").replace("[crlf]", "\r\n").replace("[cr]", "\r").replace("[lf]", "\n").replace("[split]", "\u0000").replace("\\r", "\r").replace("\\n", "\n").split("\u0000", -1);
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            if (!strArrSplit[i5].isEmpty()) {
                this.e.write(strArrSplit[i5].getBytes(StandardCharsets.ISO_8859_1));
                this.e.flush();
            }
            if (i5 < strArrSplit.length - 1) {
                Thread.sleep(150L);
            }
        }
        String str6 = a0.c() ? "Payload sent" : "Payload sent to " + strTrim + ":" + i4;
        x0.getClass();
        Z0.b(str6);
    }

    @Override // com.jcraft.jsch.Proxy
    public final InputStream getInputStream() {
        return this.d;
    }

    @Override // com.jcraft.jsch.Proxy
    public final OutputStream getOutputStream() {
        return this.e;
    }

    @Override // com.jcraft.jsch.Proxy
    public final Socket getSocket() {
        return this.c;
    }
}
