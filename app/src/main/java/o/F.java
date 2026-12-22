package o;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public static final byte[] a = {79, 83, 88, 49};
    public static final byte[] b;

    static {
        new SecureRandom();
        b = new byte[]{79, 83, 88, 50};
    }

    public static byte[] a(String str) {
        String strTrim = str.trim();
        if (strTrim.startsWith("onessh-lock://")) {
            strTrim = strTrim.substring(14);
        }
        return j1.a(strTrim);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, bArr2));
        cipher.updateAAD(bArr3);
        return cipher.doFinal(bArr4);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
        mac.init(new SecretKeySpec(mac.doFinal(bArr), "HmacSHA256"));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArrDoFinal = new byte[0];
        int i = 1;
        while (byteArrayOutputStream.size() < 32) {
            mac.update(bArrDoFinal);
            mac.update(bArr3);
            mac.update((byte) i);
            bArrDoFinal = mac.doFinal();
            byteArrayOutputStream.write(bArrDoFinal);
            i++;
        }
        return Arrays.copyOf(byteArrayOutputStream.toByteArray(), 32);
    }

    public static byte[] d(String str, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrCopyOf = new byte[32];
        for (int i = 0; i < 32; i++) {
            bArrCopyOf[i] = (byte) (AbstractC0024m.a[i] ^ AbstractC0022l.a[i]);
        }
        if (str != null) {
            byte[] bArrH = h(str.getBytes(StandardCharsets.UTF_8), bArr);
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrH.length + 32);
            System.arraycopy(bArrH, 0, bArrCopyOf, 32, bArrH.length);
        }
        return c(bArrCopyOf, bArr, "onessh-lock-v1".getBytes(StandardCharsets.US_ASCII));
    }

    public static D e(String str, String str2) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        int i;
        byte[] bArrA = a(str);
        if (bArrA.length < 37 || !Arrays.equals(Arrays.copyOf(bArrA, 4), a)) {
            throw new IllegalArgumentException("not a OneSSH locked config");
        }
        byte b2 = bArrA[4];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, 5, 21);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrA, 21, 33);
        byte[] bArrCopyOf = Arrays.copyOf(bArrA, 33);
        int i2 = ByteBuffer.wrap(bArrA, 33, 4).getInt();
        if (i2 < 16 || (i = i2 + 37) > bArrA.length) {
            throw new IllegalArgumentException("damaged config");
        }
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArrA, 37, i);
        boolean z = (b2 & 1) != 0;
        if (z) {
            int i3 = ((bArrA[i] & 255) << 8) | (bArrA[i2 + 38] & 255);
            int i4 = i2 + 39;
            byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArrA, i4, i3 + i4);
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(j1.a("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEgqWdnXhtOSARxTt4r8blq5OIIgzEj3jDHYIKehZN78Mib5esWkmY8FZNerzMZY6mL3QqyNmOWIIwhazgGfgl8w==")));
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArrA, 0, i);
            if (!signature.verify(bArrCopyOfRange4)) {
                throw new SecurityException("config signature is not valid");
            }
        }
        boolean z2 = (b2 & 2) != 0;
        if (z2 && (str2 == null || str2.isEmpty())) {
            throw new SecurityException("password required");
        }
        if (!z2) {
            str2 = null;
        }
        try {
            String str3 = new String(b(d(str2, bArrCopyOfRange), bArrCopyOfRange2, bArrCopyOf, bArrCopyOfRange3), StandardCharsets.UTF_8);
            D d = new D();
            d.b = str3;
            d.a = z;
            return d;
        } catch (Exception unused) {
            throw new SecurityException(z2 ? "wrong password" : "config is damaged");
        }
    }

    public static String f(E e, byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        boolean z = e.b;
        if (z && (str == null || str.isEmpty())) {
            throw new SecurityException("password required");
        }
        byte[] bArr2 = new byte[8];
        for (int i = 0; i < 8; i++) {
            int i2 = i * 2;
            bArr2[i] = (byte) Integer.parseInt(e.a.substring(i2, i2 + 2), 16);
        }
        if (z) {
            byte[] bArrH = h(str.getBytes(StandardCharsets.UTF_8), bArr2);
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bArrH.length);
            System.arraycopy(bArrH, 0, bArrCopyOf, bArr.length, bArrH.length);
            bArr = c(bArrCopyOf, bArr2, "onessh-lock-v2-pw".getBytes(StandardCharsets.US_ASCII));
        }
        try {
            return new String(b(bArr, e.e, e.d, e.f), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            throw new SecurityException(z ? "wrong password" : "config is damaged");
        }
    }

    public static E g(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        int i;
        byte[] bArrA = a(str);
        if (bArrA.length < 30 || !Arrays.equals(Arrays.copyOf(bArrA, 4), b)) {
            throw new IllegalArgumentException("not an OSX2 config");
        }
        byte b2 = bArrA[4];
        StringBuilder sb = new StringBuilder();
        for (int i2 = 5; i2 < 13; i2++) {
            sb.append(String.format("%02x", Integer.valueOf(bArrA[i2] & 255)));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, 13, 25);
        int i3 = ByteBuffer.wrap(bArrA, 25, 4).getInt();
        if (i3 < 16 || (i = i3 + 29) >= bArrA.length) {
            throw new IllegalArgumentException("damaged config");
        }
        E e = new E(sb.toString(), (b2 & 2) != 0, Arrays.copyOf(bArrA, 25), bArrCopyOfRange, Arrays.copyOfRange(bArrA, 29, i));
        int i4 = i3 + 30;
        int i5 = bArrA[i] & 255;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = i4 + 1;
            int i8 = bArrA[i4] & 255;
            String str2 = new String(bArrA, i7, i8, StandardCharsets.US_ASCII);
            int i9 = i7 + i8;
            int i10 = ((bArrA[i9] & 255) << 8) | (bArrA[i9 + 1] & 255);
            int i11 = i9 + 2;
            e.c.put(str2, Arrays.copyOfRange(bArrA, i11, i11 + i10));
            i4 = i10 + 2 + i9;
        }
        int i12 = i4 + 2;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrA, i12, (((bArrA[i4] & 255) << 8) | (bArrA[1 + i4] & 255)) + i12);
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(j1.a("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEgqWdnXhtOSARxTt4r8blq5OIIgzEj3jDHYIKehZN78Mib5esWkmY8FZNerzMZY6mL3QqyNmOWIIwhazgGfgl8w==")));
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(bArrA, 0, i4);
        if (signature.verify(bArrCopyOfRange2)) {
            return e;
        }
        throw new SecurityException("config signature is not valid");
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        if (bArr.length == 0) {
            bArr = new byte[1];
        }
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        mac.update(bArr2);
        mac.update(new byte[]{0, 0, 0, 1});
        byte[] bArrDoFinal = mac.doFinal();
        byte[] bArr3 = (byte[]) bArrDoFinal.clone();
        for (int i = 1; i < 100000; i++) {
            bArrDoFinal = mac.doFinal(bArrDoFinal);
            for (int i2 = 0; i2 < bArr3.length; i2++) {
                bArr3[i2] = (byte) (bArr3[i2] ^ bArrDoFinal[i2]);
            }
        }
        return bArr3;
    }
}
