package o;

import android.os.ParcelFileDescriptor;
import android.system.Int64Ref;
import android.system.Os;
import android.system.OsConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.net.Inet6Address;
import java.net.Socket;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

/* JADX INFO: renamed from: o.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006d {
    public int a;
    public Serializable b;
    public Object c;

    public void a(Socket socket, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length;
        SecureRandom secureRandom = AbstractC0026n.a;
        Charset charset = StandardCharsets.US_ASCII;
        byte[] bytes = ((String) this.c).getBytes(charset);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC0026n.a(byteArrayOutputStream, 0);
        AbstractC0026n.a(byteArrayOutputStream, bytes.length + 5);
        AbstractC0026n.a(byteArrayOutputStream, bytes.length + 3);
        byteArrayOutputStream.write(0);
        AbstractC0026n.a(byteArrayOutputStream, bytes.length);
        byteArrayOutputStream.write(bytes, 0, bytes.length);
        AbstractC0026n.a(byteArrayOutputStream, 10);
        AbstractC0026n.a(byteArrayOutputStream, 6);
        AbstractC0026n.a(byteArrayOutputStream, 4);
        AbstractC0026n.a(byteArrayOutputStream, 29);
        AbstractC0026n.a(byteArrayOutputStream, 23);
        AbstractC0026n.a(byteArrayOutputStream, 13);
        AbstractC0026n.a(byteArrayOutputStream, 10);
        AbstractC0026n.a(byteArrayOutputStream, 8);
        AbstractC0026n.a(byteArrayOutputStream, 1027);
        AbstractC0026n.a(byteArrayOutputStream, 2052);
        AbstractC0026n.a(byteArrayOutputStream, 1025);
        AbstractC0026n.a(byteArrayOutputStream, 1283);
        byte[] bytes2 = "http/1.1".getBytes(charset);
        AbstractC0026n.a(byteArrayOutputStream, 16);
        AbstractC0026n.a(byteArrayOutputStream, bytes2.length + 3);
        AbstractC0026n.a(byteArrayOutputStream, bytes2.length + 1);
        byteArrayOutputStream.write(bytes2.length);
        byteArrayOutputStream.write(bytes2, 0, bytes2.length);
        AbstractC0026n.a(byteArrayOutputStream, 43);
        AbstractC0026n.a(byteArrayOutputStream, 5);
        byteArrayOutputStream.write(4);
        AbstractC0026n.a(byteArrayOutputStream, 772);
        AbstractC0026n.a(byteArrayOutputStream, 771);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        AbstractC0026n.a(byteArrayOutputStream2, 771);
        byte[] bArr2 = new byte[32];
        SecureRandom secureRandom2 = AbstractC0026n.a;
        secureRandom2.nextBytes(bArr2);
        byteArrayOutputStream2.write(bArr2, 0, 32);
        byteArrayOutputStream2.write(32);
        byte[] bArr3 = new byte[32];
        secureRandom2.nextBytes(bArr3);
        byteArrayOutputStream2.write(bArr3, 0, 32);
        int[] iArr = {4865, 4866, 4867, 49195, 49199, 49196, 49200, 52393, 52392};
        AbstractC0026n.a(byteArrayOutputStream2, 18);
        for (int i = 0; i < 9; i++) {
            AbstractC0026n.a(byteArrayOutputStream2, iArr[i]);
        }
        byteArrayOutputStream2.write(1);
        byteArrayOutputStream2.write(0);
        AbstractC0026n.a(byteArrayOutputStream2, byteArray.length);
        byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
        byteArrayOutputStream3.write(22);
        AbstractC0026n.a(byteArrayOutputStream3, 769);
        AbstractC0026n.a(byteArrayOutputStream3, byteArray2.length + 4);
        byteArrayOutputStream3.write(1);
        byteArrayOutputStream3.write((byteArray2.length >> 16) & 255);
        AbstractC0026n.a(byteArrayOutputStream3, byteArray2.length & 65535);
        byteArrayOutputStream3.write(byteArray2, 0, byteArray2.length);
        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
        if (byteArray3.length > length) {
            byteArray3 = null;
        }
        if (byteArray3 == null) {
            outputStream.write(bArr);
            outputStream.flush();
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorFromSocket = ParcelFileDescriptor.fromSocket(socket);
        File fileCreateTempFile = File.createTempFile("onex", ".fk", (File) this.b);
        RandomAccessFile randomAccessFile = new RandomAccessFile(fileCreateTempFile, "rw");
        boolean z = socket.getInetAddress() instanceof Inet6Address;
        int i2 = z ? OsConstants.IPPROTO_IPV6 : OsConstants.IPPROTO_IP;
        int i3 = z ? OsConstants.IPV6_UNICAST_HOPS : OsConstants.IP_TTL;
        FileDescriptor fileDescriptor = parcelFileDescriptorFromSocket.getFileDescriptor();
        try {
            try {
                randomAccessFile.write(byteArray3);
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, byteArray3.length);
                Os.setsockoptInt(fileDescriptor, i2, i3, this.a);
                AbstractC0000a.e();
                Int64Ref int64RefD = AbstractC0000a.d();
                long length2 = byteArray3.length;
                while (length2 > 0) {
                    long jSendfile = Os.sendfile(fileDescriptor, randomAccessFile.getFD(), int64RefD, length2);
                    if (jSendfile <= 0) {
                        throw new IOException("sendfile sent nothing");
                    }
                    length2 -= jSendfile;
                }
                Thread.sleep(40L);
                map.position(0);
                map.put(bArr, 0, byteArray3.length);
                map.force();
                Os.setsockoptInt(fileDescriptor, i2, i3, -1);
                outputStream.write(bArr, byteArray3.length, bArr.length - byteArray3.length);
                outputStream.flush();
                try {
                    parcelFileDescriptorFromSocket.close();
                } catch (IOException unused) {
                }
                new Thread(new RunnableC0004c(randomAccessFile, fileCreateTempFile, 0), "onex-fk-clean").start();
            } catch (Throwable th) {
                try {
                    parcelFileDescriptorFromSocket.close();
                } catch (IOException unused2) {
                }
                new Thread(new RunnableC0004c(randomAccessFile, fileCreateTempFile, 0), "onex-fk-clean").start();
                throw th;
            }
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("fake SNI send failed: " + e2, e2);
        }
    }
}
