package o;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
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
import java.util.HashMap;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: renamed from: o.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0041v implements Closeable {
    public static final SecureRandom f = new SecureRandom();
    public static volatile SSLSocketFactory g;
    public static volatile SSLContext h;
    public static volatile boolean i;
    public final Socket a;
    public final BufferedInputStream b;
    public final BufferedOutputStream c;
    public final A0 d;
    public boolean e;

    public C0041v(A0 a0, Socket socket) {
        this(a0, socket, socket.getInputStream(), socket.getOutputStream());
    }

    public static SSLSocketFactory a() throws NoSuchAlgorithmException, KeyManagementException {
        int i2 = 0;
        if (g == null) {
            C0035s c0035s = new C0035s(i2);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{c0035s}, f);
            h = sSLContext;
            g = sSLContext.getSocketFactory();
        }
        return g;
    }

    public static C0041v b(A0 a0, int i2) {
        String str;
        boolean z = true;
        if (a0.D > 0) {
            Socket socket = new Socket();
            socket.setTcpNoDelay(true);
            socket.connect(new InetSocketAddress("127.0.0.1", a0.D), 5000);
            socket.setSoTimeout(i2);
            return new C0041v(a0, socket);
        }
        Socket socket2 = new Socket();
        socket2.setTcpNoDelay(true);
        socket2.setKeepAlive(true);
        socket2.connect(new InetSocketAddress(a0.s.trim(), a0.t), 15000);
        socket2.setSoTimeout(i2);
        if (!a0.u) {
            return new C0041v(a0, socket2);
        }
        String strB = a0.b();
        if (a0.E != null && (str = a0.A) != null && !str.trim().isEmpty()) {
            try {
                return c(a0, socket2, strB);
            } catch (IOException e) {
                try {
                    socket2.close();
                } catch (IOException unused) {
                }
                throw e;
            } catch (Exception e2) {
                try {
                    socket2.close();
                } catch (IOException unused2) {
                }
                throw new IOException("TLS setup failed: " + e2, e2);
            }
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) (a0.x ? a() : (SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(socket2, strB, a0.t, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (!strB.matches("[0-9.]+") && !strB.contains(":")) {
                z = false;
            }
            if (!z) {
                AbstractC0012g.j();
                sSLParameters.setServerNames(Collections.singletonList(AbstractC0012g.i(strB)));
            }
            try {
                sSLParameters.setApplicationProtocols(new String[]{"http/1.1"});
            } catch (Throwable unused3) {
            }
            sSLSocket.setSSLParameters(sSLParameters);
            sSLSocket.setSoTimeout(i2);
            sSLSocket.startHandshake();
            if (!a0.x && !HttpsURLConnection.getDefaultHostnameVerifier().verify(strB, sSLSocket.getSession())) {
                sSLSocket.close();
                throw new IOException("TLS certificate does not match ".concat(strB));
            }
            return new C0041v(a0, sSLSocket);
        } catch (IOException e3) {
            try {
                socket2.close();
            } catch (IOException unused4) {
            }
            throw e3;
        } catch (Exception e4) {
            try {
                socket2.close();
            } catch (IOException unused5) {
            }
            throw new IOException("TLS setup failed: " + e4, e4);
        }
    }

    public static C0041v c(A0 a0, Socket socket, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        SSLContext sSLContext;
        R0 r0;
        SSLEngine sSLEngine;
        String str2;
        int i2;
        SSLEngineResult sSLEngineResultB;
        if (a0.x) {
            a();
            sSLContext = h;
        } else {
            sSLContext = SSLContext.getDefault();
        }
        SSLEngine sSLEngineCreateSSLEngine = sSLContext.createSSLEngine(str, a0.t);
        sSLEngineCreateSSLEngine.setUseClientMode(true);
        SSLParameters sSLParameters = sSLEngineCreateSSLEngine.getSSLParameters();
        if (!str.matches("[0-9.]+") && !str.contains(":")) {
            sSLParameters.setServerNames(Collections.singletonList(AbstractC0012g.i(str)));
        }
        try {
            sSLParameters.setApplicationProtocols(new String[]{"http/1.1"});
            loop0: while (true) {
                SSLEngineResult.HandshakeStatus handshakeStatus = sSLEngine.getHandshakeStatus();
                while (true) {
                    if (handshakeStatus == SSLEngineResult.HandshakeStatus.FINISHED || handshakeStatus == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                        break loop0;
                    }
                    i2 = P0.a[handshakeStatus.ordinal()];
                    if (i2 == 1) {
                        sSLEngineResultB = r0.b(R0.m);
                    } else {
                        if (i2 != 2) {
                            break;
                        }
                        sSLEngineResultB = r0.a();
                    }
                    handshakeStatus = sSLEngineResultB.getHandshakeStatus();
                }
                if (i2 == 3) {
                    while (true) {
                        Runnable delegatedTask = sSLEngine.getDelegatedTask();
                        if (delegatedTask != null) {
                            delegatedTask.run();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        sSLEngineCreateSSLEngine.setSSLParameters(sSLParameters);
        r0 = new R0(sSLEngineCreateSSLEngine, socket, a0.E);
        sSLEngine = r0.a;
        sSLEngine.beginHandshake();
        if (!a0.x && !HttpsURLConnection.getDefaultHostnameVerifier().verify(str, r0.a.getSession())) {
            throw new IOException("TLS certificate does not match ".concat(str));
        }
        if (!i && a0.F != null) {
            i = true;
            X0 x0 = a0.F;
            if (a0.c()) {
                str2 = "TLS up";
            } else {
                str2 = "TLS up with fake SNI " + a0.A + " (TTL " + a0.B + ")";
            }
            x0.getClass();
            Z0.b(str2);
        }
        return new C0041v(a0, socket, r0.k, r0.l);
    }

    public static String d() {
        SecureRandom secureRandom = f;
        int iNextInt = secureRandom.nextInt(200) + 16;
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        StringBuilder sb = new StringBuilder(iNextInt);
        for (int i2 = 0; i2 < iNextInt; i2++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.a.close();
        } catch (IOException unused) {
        }
    }

    public final String e() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        do {
            int i2 = this.b.read();
            if (i2 < 0) {
                throw new EOFException("connection closed");
            }
            if (i2 == 10) {
                return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.ISO_8859_1);
            }
            if (i2 != 13) {
                byteArrayOutputStream.write(i2);
            }
        } while (byteArrayOutputStream.size() <= 16384);
        throw new IOException("header line too long");
    }

    public final C0006d f() {
        Object c0039u;
        C0006d c0006d = new C0006d();
        c0006d.b = new HashMap();
        do {
            String strE = e();
            String[] strArrSplit = strE.split(" ", 3);
            if (strArrSplit.length >= 2 && strArrSplit[0].startsWith("HTTP/")) {
                c0006d.a = Integer.parseInt(strArrSplit[1]);
                ((HashMap) c0006d.b).clear();
                while (true) {
                    String strE2 = e();
                    if (strE2.isEmpty()) {
                        break;
                    }
                    int iIndexOf = strE2.indexOf(58);
                    if (iIndexOf > 0) {
                        ((HashMap) c0006d.b).put(strE2.substring(0, iIndexOf).trim().toLowerCase(Locale.ROOT), strE2.substring(iIndexOf + 1).trim());
                    }
                }
            } else {
                throw new IOException("bad response: ".concat(strE));
            }
        } while (c0006d.a == 100);
        if ("close".equalsIgnoreCase((String) ((HashMap) c0006d.b).get("connection"))) {
            this.e = false;
        }
        String str = (String) ((HashMap) c0006d.b).get("transfer-encoding");
        BufferedInputStream bufferedInputStream = this.b;
        if (str == null || !str.toLowerCase(Locale.ROOT).contains("chunked")) {
            if (((HashMap) c0006d.b).containsKey("content-length")) {
                c0039u = new C0039u(bufferedInputStream, Long.parseLong((String) ((HashMap) c0006d.b).get("content-length")));
            } else {
                this.e = false;
                c0006d.c = bufferedInputStream;
            }
            return c0006d;
        }
        c0039u = new C0037t(bufferedInputStream);
        c0006d.c = c0039u;
        return c0006d;
    }

    public final void g(String str, int i2, byte[] bArr, String str2) {
        StringBuilder sb = new StringBuilder(512);
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(" HTTP/1.1\r\nHost: ");
        sb.append(this.d.a());
        sb.append("\r\nUser-Agent: Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36\r\nAccept: */*\r\nAccept-Language: en-US,en;q=0.9\r\nCache-Control: no-cache\r\nConnection: keep-alive\r\n");
        if (bArr != null) {
            sb.append("Content-Type: application/octet-stream\r\nContent-Length: ");
            sb.append(i2);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        BufferedOutputStream bufferedOutputStream = this.c;
        bufferedOutputStream.write(sb.toString().getBytes(StandardCharsets.ISO_8859_1));
        if (bArr != null && i2 > 0) {
            bufferedOutputStream.write(bArr, 0, i2);
        }
        bufferedOutputStream.flush();
    }

    public C0041v(A0 a0, Socket socket, InputStream inputStream, OutputStream outputStream) {
        this.e = true;
        this.d = a0;
        this.a = socket;
        this.b = new BufferedInputStream(inputStream, 32768);
        this.c = new BufferedOutputStream(outputStream, 32768);
    }
}
