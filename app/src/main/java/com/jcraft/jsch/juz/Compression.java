package com.jcraft.jsch.juz;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Logger;
import com.jcraft.jsch.Session;
import java.util.function.Supplier;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import o.C0016i;

/* JADX INFO: loaded from: classes.dex */
public class Compression implements com.jcraft.jsch.Compression {
    private static final int BUF_SIZE = 4096;
    private Deflater deflater;
    private byte[] inflated_buf;
    private Inflater inflater;
    private Session session;
    private final int buffer_margin = 52;
    private byte[] tmpbuf = new byte[BUF_SIZE];

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$init$0() {
        return "zlib using " + getClass().getCanonicalName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$uncompress$1(DataFormatException dataFormatException) {
        return "an exception during uncompress\n" + dataFormatException.toString();
    }

    private void logMessage(int i, Supplier<String> supplier) {
        Session session = this.session;
        Logger logger = session == null ? JSch.getLogger() : session.getLogger();
        if (logger.isEnabled(i)) {
            logger.log(i, (String) supplier.get());
        }
    }

    @Override // com.jcraft.jsch.Compression
    public byte[] compress(byte[] bArr, int i, int[] iArr) {
        int length = this.tmpbuf.length;
        int i2 = iArr[0];
        if (length < i2) {
            this.tmpbuf = new byte[i2 * 2];
        }
        this.deflater.setInput(bArr, i, i2 - i);
        while (true) {
            Deflater deflater = this.deflater;
            byte[] bArr2 = this.tmpbuf;
            int iDeflate = deflater.deflate(bArr2, 0, bArr2.length, 2);
            int i3 = i + iDeflate;
            int i4 = i3 + 52;
            if (bArr.length < i4) {
                byte[] bArr3 = new byte[i4 * 2];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                bArr = bArr3;
            }
            System.arraycopy(this.tmpbuf, 0, bArr, i, iDeflate);
            if (this.deflater.needsInput()) {
                iArr[0] = i3;
                return bArr;
            }
            i = i3;
        }
    }

    @Override // com.jcraft.jsch.Compression
    public void end() {
        this.inflated_buf = null;
        Inflater inflater = this.inflater;
        if (inflater != null) {
            inflater.end();
            this.inflater = null;
        }
        Deflater deflater = this.deflater;
        if (deflater != null) {
            deflater.end();
            this.deflater = null;
        }
        this.session = null;
    }

    @Override // com.jcraft.jsch.Compression
    public void init(int i, int i2) {
        if (i == 1) {
            this.deflater = new Deflater(i2);
        } else if (i == 0) {
            this.inflater = new Inflater();
            this.inflated_buf = new byte[BUF_SIZE];
        }
        logMessage(0, new C0016i(this, 0));
    }

    @Override // com.jcraft.jsch.Compression
    public byte[] uncompress(byte[] bArr, int i, int[] iArr) {
        DataFormatException e;
        int i2;
        this.inflater.setInput(bArr, i, iArr[0]);
        int i3 = 0;
        while (true) {
            try {
                Inflater inflater = this.inflater;
                byte[] bArr2 = this.tmpbuf;
                int iInflate = inflater.inflate(bArr2, 0, bArr2.length);
                byte[] bArr3 = this.inflated_buf;
                i2 = i3 + iInflate;
                if (bArr3.length < i2) {
                    byte[] bArr4 = new byte[i2];
                    System.arraycopy(bArr3, 0, bArr4, 0, i3);
                    this.inflated_buf = bArr4;
                }
                System.arraycopy(this.tmpbuf, 0, this.inflated_buf, i3, iInflate);
                try {
                    if (this.inflater.getRemaining() <= 0) {
                        break;
                    }
                    i3 = i2;
                } catch (DataFormatException e2) {
                    e = e2;
                    i3 = i2;
                    logMessage(2, new C0016i(e, 1));
                    i2 = i3;
                }
            } catch (DataFormatException e3) {
                e = e3;
            }
        }
        int length = bArr.length;
        byte[] bArr5 = this.inflated_buf;
        if (length < bArr5.length + i) {
            byte[] bArr6 = new byte[bArr5.length + i];
            System.arraycopy(bArr, 0, bArr6, 0, i);
            bArr = bArr6;
        }
        System.arraycopy(this.inflated_buf, 0, bArr, i, i2);
        iArr[0] = i2;
        return bArr;
    }

    @Override // com.jcraft.jsch.Compression
    public void init(int i, int i2, Session session) {
        this.session = session;
        init(i, i2);
    }
}
