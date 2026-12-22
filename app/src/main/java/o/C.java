package o;

import com.jcraft.jsch.ChannelDirectTCPIP;
import com.jcraft.jsch.OneSshTune;
import com.jcraft.jsch.Session;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public static final AtomicLong g = new AtomicLong();
    public final C0038t0 a;
    public final X0 b;
    public ServerSocket c;
    public ServerSocket d;
    public volatile boolean e;
    public volatile b1 f;

    public C(C0038t0 c0038t0, X0 x0) {
        this.a = c0038t0;
        this.b = x0;
    }

    public static void a(Socket socket) {
        try {
            socket.close();
        } catch (IOException unused) {
        }
    }

    public static String[] e(String str, int i) {
        if (!str.startsWith("[")) {
            int iLastIndexOf = str.lastIndexOf(58);
            return (iLastIndexOf <= 0 || str.indexOf(58) != iLastIndexOf) ? new String[]{str, String.valueOf(i)} : new String[]{str.substring(0, iLastIndexOf), str.substring(iLastIndexOf + 1)};
        }
        int iIndexOf = str.indexOf(93);
        String strSubstring = str.substring(1, iIndexOf);
        int i2 = iIndexOf + 2;
        return new String[]{strSubstring, str.length() > i2 ? str.substring(i2) : String.valueOf(i)};
    }

    public final void b(Socket socket) {
        socket.setSoTimeout(30000);
        InputStream inputStream = socket.getInputStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (i != 218762506) {
            int i2 = inputStream.read();
            if (i2 < 0) {
                socket.close();
                return;
            }
            byteArrayOutputStream.write(i2);
            i = (i << 8) | i2;
            if (byteArrayOutputStream.size() > 65536) {
                socket.close();
                return;
            }
        }
        String[] strArrSplit = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.ISO_8859_1).split("\r\n");
        String[] strArrSplit2 = strArrSplit[0].split(" ");
        if (strArrSplit2.length < 3) {
            socket.close();
            return;
        }
        B b = new B(socket);
        if (strArrSplit2[0].equalsIgnoreCase("CONNECT")) {
            String[] strArrE = e(strArrSplit2[1], 443);
            if (d(strArrE[0], Integer.parseInt(strArrE[1]), inputStream, b)) {
                socket.setSoTimeout(0);
                b.a("HTTP/1.1 200 Connection established\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
                return;
            } else {
                socket.getOutputStream().write("HTTP/1.1 502 Bad Gateway\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
                socket.close();
                return;
            }
        }
        String str = strArrSplit2[1];
        if (!str.toLowerCase(Locale.ROOT).startsWith("http://")) {
            socket.close();
            return;
        }
        String strSubstring = str.substring(7);
        int iIndexOf = strSubstring.indexOf(47);
        String strSubstring2 = iIndexOf < 0 ? strSubstring : strSubstring.substring(0, iIndexOf);
        String strSubstring3 = iIndexOf < 0 ? "/" : strSubstring.substring(iIndexOf);
        String[] strArrE2 = e(strSubstring2, 80);
        StringBuilder sb = new StringBuilder();
        sb.append(strArrSplit2[0]);
        sb.append(' ');
        sb.append(strSubstring3);
        sb.append(' ');
        sb.append(strArrSplit2[2]);
        sb.append("\r\n");
        for (int i3 = 1; i3 < strArrSplit.length; i3++) {
            String str2 = strArrSplit[i3];
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (!str2.isEmpty() && !lowerCase.startsWith("proxy-connection:") && !lowerCase.startsWith("connection:") && !lowerCase.startsWith("keep-alive:")) {
                sb.append(str2);
                sb.append("\r\n");
            }
        }
        sb.append("Connection: close\r\n\r\n");
        if (d(strArrE2[0], Integer.parseInt(strArrE2[1]), new SequenceInputStream(new ByteArrayInputStream(sb.toString().getBytes(StandardCharsets.ISO_8859_1)), inputStream), b)) {
            socket.setSoTimeout(0);
            b.a(new byte[0]);
        } else {
            socket.getOutputStream().write("HTTP/1.1 502 Bad Gateway\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
            socket.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0136 */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 */
    /* JADX WARN: Code duplicated, block: B:66:0x0150 */
    /* JADX WARN: Code duplicated, block: B:68:0x015f */
    public final void c(Socket socket) {
        InetAddress byAddress;
        String str;
        int unsignedShort;
        B b;
        byte[] bArr;
        int i = 3;
        int i2 = 0;
        socket.setSoTimeout(30000);
        DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
        OutputStream outputStream = socket.getOutputStream();
        int i3 = 5;
        if (dataInputStream.readUnsignedByte() != 5) {
            socket.close();
            return;
        }
        dataInputStream.skipBytes(dataInputStream.readUnsignedByte());
        outputStream.write(new byte[]{5, 0});
        outputStream.flush();
        if (dataInputStream.readUnsignedByte() != 5) {
            socket.close();
            return;
        }
        int unsignedByte = dataInputStream.readUnsignedByte();
        dataInputStream.readUnsignedByte();
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        int i4 = 4;
        if (unsignedByte2 != 1) {
            if (unsignedByte2 == 3) {
                byte[] bArr2 = new byte[dataInputStream.readUnsignedByte()];
                dataInputStream.readFully(bArr2);
                str = new String(bArr2, StandardCharsets.US_ASCII);
            } else if (unsignedByte2 != 4) {
                socket.close();
                return;
            } else {
                byte[] bArr3 = new byte[16];
                dataInputStream.readFully(bArr3);
                byAddress = InetAddress.getByAddress(bArr3);
            }
            unsignedShort = dataInputStream.readUnsignedShort();
            if (unsignedByte == 5 || this.f == null) {
                if (unsignedByte != 1) {
                    outputStream.write(new byte[]{5, 7, 0, 1, 0, 0, 0, 0, 0, 0});
                    outputStream.flush();
                    socket.close();
                    return;
                }
                b = new B(socket);
                if (!d(str, unsignedShort, dataInputStream, b)) {
                    socket.setSoTimeout(0);
                    b.a(new byte[]{5, 0, 0, 1, 0, 0, 0, 0, 0, 0});
                } else {
                    outputStream.write(new byte[]{5, 5, 0, 1, 0, 0, 0, 0, 0, 0});
                    outputStream.flush();
                    socket.close();
                }
            }
            outputStream.write(new byte[]{5, 0, 0, 1, 0, 0, 0, 0, 0, 0});
            outputStream.flush();
            socket.setSoTimeout(0);
            b1 b1Var = this.f;
            String string = Long.toString(g.incrementAndGet());
            P p = new P(outputStream, socket, 2);
            int i5 = 65536;
            byte[] bArr4 = new byte[65536];
            while (this.e) {
                try {
                    try {
                        int unsignedShort2 = dataInputStream.readUnsignedShort();
                        int unsignedByte3 = dataInputStream.readUnsignedByte();
                        if (unsignedByte3 >= i3) {
                            int i6 = unsignedByte3 - i;
                            byte[] bArr5 = new byte[i6];
                            dataInputStream.readFully(bArr5);
                            if (unsignedShort2 <= i5) {
                                dataInputStream.readFully(bArr4, i2, unsignedShort2);
                                int i7 = bArr5[i2] & 255;
                                if (i7 != 1) {
                                    if (i7 == i4) {
                                        i4 = 16;
                                    } else {
                                        i4 = i7 == i ? bArr5[1] & 255 : -1;
                                    }
                                }
                                int i8 = i7 == i ? 2 : 1;
                                if (i4 < 0) {
                                    break;
                                }
                                int i9 = i4 + i8;
                                if (i6 < i9 + 2) {
                                    break;
                                }
                                int i10 = ((bArr5[i9] & 255) << 8) | (bArr5[i9 + 1] & 255);
                                if (i10 != 443) {
                                    try {
                                        InetAddress inetAddressF = b1.f(Arrays.copyOfRange(bArr5, i8, i9), i7);
                                        bArr = bArr4;
                                        b1Var.g(p, string, inetAddressF, i10, bArr5, bArr, unsignedShort2);
                                    } catch (IOException unused) {
                                        bArr = bArr4;
                                    }
                                    bArr4 = bArr;
                                }
                                i = 3;
                                i2 = 0;
                                i5 = 65536;
                                i3 = 5;
                                i4 = 4;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (IOException unused2) {
                    }
                } catch (Throwable th) {
                    b1Var.c(string);
                    a(socket);
                    throw th;
                }
            }
            b1Var.c(string);
            a(socket);
            return;
        }
        byte[] bArr6 = new byte[4];
        dataInputStream.readFully(bArr6);
        byAddress = InetAddress.getByAddress(bArr6);
        str = byAddress.getHostAddress();
        unsignedShort = dataInputStream.readUnsignedShort();
        if (unsignedByte == 5) {
        }
        if (unsignedByte != 1) {
            outputStream.write(new byte[]{5, 7, 0, 1, 0, 0, 0, 0, 0, 0});
            outputStream.flush();
            socket.close();
            return;
        }
        b = new B(socket);
        if (!d(str, unsignedShort, dataInputStream, b)) {
            socket.setSoTimeout(0);
            b.a(new byte[]{5, 0, 0, 1, 0, 0, 0, 0, 0, 0});
        } else {
            outputStream.write(new byte[]{5, 5, 0, 1, 0, 0, 0, 0, 0, 0});
            outputStream.flush();
            socket.close();
        }
    }

    public final boolean d(String str, int i, InputStream inputStream, B b) {
        Session session = ((T0) this.a.b).e;
        if (session != null && session.isConnected()) {
            try {
                ChannelDirectTCPIP channelDirectTCPIP = (ChannelDirectTCPIP) session.openChannel("direct-tcpip");
                channelDirectTCPIP.setHost(str);
                channelDirectTCPIP.setPort(i);
                channelDirectTCPIP.setOrgIPAddress("127.0.0.1");
                channelDirectTCPIP.setOrgPort(0);
                OneSshTune.bigWindow(channelDirectTCPIP, Integer.getInteger("onex.win", 16777216).intValue());
                channelDirectTCPIP.setInputStream(inputStream);
                channelDirectTCPIP.setOutputStream(b);
                channelDirectTCPIP.connect(15000);
                b.d = channelDirectTCPIP;
                return true;
            } catch (Exception e) {
                X0 x0 = this.b;
                String str2 = "Open " + str + ":" + i + " failed: " + e.getMessage();
                x0.getClass();
                Z0.b(str2);
            }
        }
        return false;
    }

    public final void f(int i, int i2, boolean z) {
        this.e = true;
        InetAddress byName = InetAddress.getByName(z ? "0.0.0.0" : "127.0.0.1");
        if (i > 0) {
            ServerSocket serverSocket = new ServerSocket();
            this.c = serverSocket;
            serverSocket.setReuseAddress(true);
            this.c.bind(new InetSocketAddress(byName, i), 128);
            Thread thread = new Thread(new A(this, this.c, true, 0), "onex-socks");
            thread.setDaemon(true);
            thread.start();
        }
        if (i2 > 0) {
            ServerSocket serverSocket2 = new ServerSocket();
            this.d = serverSocket2;
            serverSocket2.setReuseAddress(true);
            this.d.bind(new InetSocketAddress(byName, i2), 128);
            Thread thread2 = new Thread(new A(this, this.d, false, 0), "onex-http");
            thread2.setDaemon(true);
            thread2.start();
        }
    }
}
