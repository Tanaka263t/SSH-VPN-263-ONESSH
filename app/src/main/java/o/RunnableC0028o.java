package o;

import com.jcraft.jsch.ChannelDirectTCPIP;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: o.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0028o implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC0028o(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var;
        switch (this.a) {
            case 0:
                Process process = (Process) this.b;
                int[] iArr = (int[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                countDownLatch.countDown();
                                Z0.b("Bypass engine stopped");
                                return;
                            } else if (line.startsWith("READY ")) {
                                String strTrim = line.substring(6).trim();
                                iArr[0] = Integer.parseInt(strTrim.substring(strTrim.lastIndexOf(58) + 1));
                                countDownLatch.countDown();
                            } else if (!line.startsWith("link up")) {
                                Z0.b("edge: " + line);
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (Exception unused) {
                }
                break;
            default:
                b1 b1Var = (b1) this.b;
                ChannelDirectTCPIP channelDirectTCPIP = (ChannelDirectTCPIP) this.c;
                InputStream inputStream = (InputStream) this.d;
                b1Var.getClass();
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                byte[] bArr = new byte[70000];
                while (true) {
                    try {
                        int unsignedByte = dataInputStream.readUnsignedByte() | (dataInputStream.readUnsignedByte() << 8);
                        if (unsignedByte >= 3 && unsignedByte <= 70000) {
                            dataInputStream.readFully(bArr, 0, unsignedByte);
                            byte b = bArr[0];
                            int i = (bArr[1] & 255) | ((bArr[2] & 255) << 8);
                            if ((b & 1) == 0) {
                                int i2 = (b & 8) != 0 ? 18 : 6;
                                int i3 = i2 + 3;
                                if (unsignedByte >= i3) {
                                    synchronized (b1Var) {
                                        try {
                                            a1Var = (a1) b1Var.h.get(Integer.valueOf(i));
                                            if (a1Var != null) {
                                                a1Var.c = System.currentTimeMillis();
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    if (a1Var != null) {
                                        a1Var.a.b(a1Var.b, bArr, i3, (unsignedByte - 3) - i2);
                                    }
                                }
                            }
                        }
                    } catch (IOException unused2) {
                        synchronized (b1Var) {
                            try {
                                if (b1Var.d == channelDirectTCPIP) {
                                    b1Var.e();
                                }
                                return;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        synchronized (b1Var) {
                            try {
                                if (b1Var.d == channelDirectTCPIP) {
                                    b1Var.e();
                                }
                                throw th5;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                }
                throw new IOException("bad udpgw packet");
        }
    }
}
