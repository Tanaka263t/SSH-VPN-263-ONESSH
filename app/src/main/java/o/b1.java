package o;

import com.jcraft.jsch.ChannelDirectTCPIP;
import com.jcraft.jsch.OneSshTune;
import com.jcraft.jsch.Session;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {
    public static final HashMap k = new HashMap();
    public final C0038t0 a;
    public final X0 b;
    public final int c;
    public ChannelDirectTCPIP d;
    public Session e;
    public OutputStream f;
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public int i = 1;
    public boolean j;

    public b1(C0038t0 c0038t0, X0 x0, int i) {
        this.a = c0038t0;
        this.b = x0;
        this.c = i;
        Thread thread = new Thread(new RunnableC0008e(this, 6), "onex-udpgw-ka");
        thread.setDaemon(true);
        thread.start();
    }

    public static InetAddress f(byte[] bArr, int i) throws IOException {
        if (i == 1 || i == 4) {
            return InetAddress.getByAddress(bArr);
        }
        String str = new String(bArr, StandardCharsets.US_ASCII);
        HashMap map = k;
        synchronized (map) {
            try {
                Object[] objArr = (Object[]) map.get(str);
                if (objArr != null && ((Long) objArr[1]).longValue() > System.currentTimeMillis()) {
                    return (InetAddress) objArr[0];
                }
                InetAddress inetAddress = null;
                for (InetAddress inetAddress2 : InetAddress.getAllByName(str)) {
                    if (inetAddress2 instanceof Inet4Address) {
                        inetAddress = inetAddress2;
                        break;
                    }
                    if (inetAddress == null) {
                        inetAddress = inetAddress2;
                    }
                }
                if (inetAddress == null) {
                    throw new IOException("no address for ".concat(str));
                }
                HashMap map2 = k;
                synchronized (map2) {
                    map2.put(str, new Object[]{inetAddress, Long.valueOf(System.currentTimeMillis() + 300000)});
                }
                return inetAddress;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int a() {
        int i;
        HashMap map = this.h;
        if (map.size() >= 60000) {
            int iIntValue = -1;
            long j = Long.MAX_VALUE;
            for (Map.Entry entry : map.entrySet()) {
                if (((a1) entry.getValue()).c < j) {
                    long j2 = ((a1) entry.getValue()).c;
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    j = j2;
                }
            }
            map.remove(Integer.valueOf(iIntValue));
            this.g.values().remove(Integer.valueOf(iIntValue));
        }
        do {
            i = this.i;
            this.i = i >= 65535 ? 1 : i + 1;
        } while (map.containsKey(Integer.valueOf(i)));
        return i;
    }

    public final OutputStream b() {
        Session session = ((T0) this.a.b).e;
        if (session != null && session.isConnected()) {
            ChannelDirectTCPIP channelDirectTCPIP = this.d;
            if (channelDirectTCPIP != null && channelDirectTCPIP.isConnected() && this.e == session) {
                return this.f;
            }
            e();
            try {
                ChannelDirectTCPIP channelDirectTCPIP2 = (ChannelDirectTCPIP) session.openChannel("direct-tcpip");
                channelDirectTCPIP2.setHost("127.0.0.1");
                channelDirectTCPIP2.setPort(this.c);
                channelDirectTCPIP2.setOrgIPAddress("127.0.0.1");
                channelDirectTCPIP2.setOrgPort(0);
                OneSshTune.bigWindow(channelDirectTCPIP2, 4194304);
                OutputStream outputStream = channelDirectTCPIP2.getOutputStream();
                InputStream inputStream = channelDirectTCPIP2.getInputStream();
                channelDirectTCPIP2.connect(10000);
                this.d = channelDirectTCPIP2;
                this.e = session;
                this.f = outputStream;
                Thread thread = new Thread(new RunnableC0028o(this, channelDirectTCPIP2, inputStream, 1), "onex-udpgw");
                thread.setDaemon(true);
                thread.start();
                if (!this.j) {
                    this.j = true;
                    X0 x0 = this.b;
                    String str = "UDP (calls) on, via udpgw :" + this.c;
                    x0.getClass();
                    Z0.b(str);
                }
                return this.f;
            } catch (Exception unused) {
                if (!this.j) {
                    this.j = true;
                    X0 x1 = this.b;
                    String str2 = "UDP (calls) unavailable: server has no udpgw on port " + this.c;
                    x1.getClass();
                    Z0.b(str2);
                }
            }
        }
        return null;
    }

    public final synchronized void c(String str) {
        String str2 = str + "|";
        Iterator it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((String) entry.getKey()).startsWith(str2)) {
                this.h.remove(entry.getValue());
                it.remove();
            }
        }
    }

    public final synchronized void d() {
        e();
    }

    public final void e() {
        ChannelDirectTCPIP channelDirectTCPIP = this.d;
        if (channelDirectTCPIP != null) {
            try {
                channelDirectTCPIP.disconnect();
            } catch (Exception unused) {
            }
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.g.clear();
        this.h.clear();
    }

    public final void g(P p, String str, InetAddress inetAddress, int i, byte[] bArr, byte[] bArr2, int i2) {
        try {
            synchronized (this) {
                try {
                    OutputStream outputStreamB = b();
                    if (outputStreamB == null) {
                        return;
                    }
                    String str2 = str + "|" + Arrays.toString(bArr);
                    Integer numValueOf = (Integer) this.g.get(str2);
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(a());
                        this.g.put(str2, numValueOf);
                        this.h.put(numValueOf, new a1(p, bArr));
                    }
                    int iIntValue = numValueOf.intValue();
                    ((a1) this.h.get(numValueOf)).c = System.currentTimeMillis();
                    boolean z = inetAddress instanceof Inet6Address;
                    byte[] address = inetAddress.getAddress();
                    int length = address.length + 5 + i2;
                    byte[] bArr3 = new byte[length + 2];
                    bArr3[0] = (byte) length;
                    bArr3[1] = (byte) (length >> 8);
                    bArr3[2] = (byte) (z ? 8 : 0);
                    bArr3[3] = (byte) iIntValue;
                    bArr3[4] = (byte) (iIntValue >> 8);
                    System.arraycopy(address, 0, bArr3, 5, address.length);
                    bArr3[address.length + 5] = (byte) (i >> 8);
                    bArr3[address.length + 6] = (byte) i;
                    System.arraycopy(bArr2, 0, bArr3, address.length + 7, i2);
                    synchronized (outputStreamB) {
                        outputStreamB.write(bArr3);
                        outputStreamB.flush();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IOException unused) {
            d();
        }
    }
}
