package com.jcraft.jsch.jzlib;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
final class Inflate {
    private static final int BAD = 13;
    private static final int BLOCKS = 7;
    private static final int CHECK1 = 11;
    private static final int CHECK2 = 10;
    private static final int CHECK3 = 9;
    private static final int CHECK4 = 8;
    private static final int COMMENT = 21;
    private static final int DICT0 = 6;
    private static final int DICT1 = 5;
    private static final int DICT2 = 4;
    private static final int DICT3 = 3;
    private static final int DICT4 = 2;
    private static final int DONE = 12;
    private static final int EXLEN = 18;
    private static final int EXTRA = 19;
    private static final int FLAG = 1;
    private static final int FLAGS = 23;
    private static final int HCRC = 22;
    private static final int HEAD = 14;
    static final int INFLATE_ANY = 1073741824;
    private static final int LENGTH = 15;
    private static final int MAX_WBITS = 15;
    private static final int METHOD = 0;
    private static final int NAME = 20;
    private static final int OS = 17;
    private static final int PRESET_DICT = 32;
    private static final int TIME = 16;
    private static final int Z_BUF_ERROR = -5;
    private static final int Z_DATA_ERROR = -3;
    private static final int Z_DEFLATED = 8;
    private static final int Z_ERRNO = -1;
    static final int Z_FINISH = 4;
    static final int Z_FULL_FLUSH = 3;
    private static final int Z_MEM_ERROR = -4;
    private static final int Z_NEED_DICT = 2;
    static final int Z_NO_FLUSH = 0;
    private static final int Z_OK = 0;
    static final int Z_PARTIAL_FLUSH = 1;
    private static final int Z_STREAM_END = 1;
    private static final int Z_STREAM_ERROR = -2;
    static final int Z_SYNC_FLUSH = 2;
    private static final int Z_VERSION_ERROR = -6;
    private static byte[] mark = {0, 0, -1, -1};
    InfBlocks blocks;
    private int flags;
    int marker;
    int method;
    int mode;
    long need;
    int wbits;
    int wrap;
    private final ZStream z;
    long was = -1L;
    private int need_bytes = -1;
    private byte[] crcbuf = new byte[4];
    GZIPHeader gheader = null;
    private ByteArrayOutputStream tmp_string = null;

    public static class Return extends Exception {
        private static final long serialVersionUID = -1;
        int r;

        public Return(int i) {
            this.r = i;
        }
    }

    public Inflate(ZStream zStream) {
        this.z = zStream;
    }

    private void checksum(int i, long j) {
        for (int i2 = 0; i2 < i; i2++) {
            this.crcbuf[i2] = (byte) (255 & j);
            j >>= 8;
        }
        this.z.adler.update(this.crcbuf, 0, i);
    }

    private int readBytes(int i, int i2) throws Return {
        if (this.tmp_string == null) {
            this.tmp_string = new ByteArrayOutputStream();
        }
        while (this.need > 0) {
            ZStream zStream = this.z;
            int i3 = zStream.avail_in;
            if (i3 == 0) {
                throw new Return(i);
            }
            zStream.avail_in = i3 - 1;
            zStream.total_in++;
            byte[] bArr = zStream.next_in;
            int i4 = zStream.next_in_index;
            byte b = bArr[i4];
            this.tmp_string.write(bArr, i4, 1);
            ZStream zStream2 = this.z;
            zStream2.adler.update(zStream2.next_in, zStream2.next_in_index, 1);
            this.z.next_in_index++;
            this.need--;
            i = i2;
        }
        return i;
    }

    private int readString(int i, int i2) throws Return {
        if (this.tmp_string == null) {
            this.tmp_string = new ByteArrayOutputStream();
        }
        while (true) {
            ZStream zStream = this.z;
            int i3 = zStream.avail_in;
            if (i3 == 0) {
                throw new Return(i);
            }
            zStream.avail_in = i3 - 1;
            zStream.total_in++;
            byte[] bArr = zStream.next_in;
            int i4 = zStream.next_in_index;
            byte b = bArr[i4];
            if (b != 0) {
                this.tmp_string.write(bArr, i4, 1);
            }
            ZStream zStream2 = this.z;
            zStream2.adler.update(zStream2.next_in, zStream2.next_in_index, 1);
            this.z.next_in_index++;
            if (b == 0) {
                return i2;
            }
            i = i2;
        }
    }

    public GZIPHeader getGZIPHeader() {
        return this.gheader;
    }

    public boolean inParsingHeader() {
        int i = this.mode;
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == HEAD) {
            return true;
        }
        switch (i) {
            case 16:
            case OS /* 17 */:
            case EXLEN /* 18 */:
            case 19:
            case NAME /* 20 */:
            case COMMENT /* 21 */:
            case HCRC /* 22 */:
            case FLAGS /* 23 */:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0156 */
    /* JADX WARN: Code duplicated, block: B:106:0x015a */
    /* JADX WARN: Code duplicated, block: B:113:0x016e */
    /* JADX WARN: Code duplicated, block: B:114:0x0178 */
    /* JADX WARN: Code duplicated, block: B:192:0x02ab */
    /* JADX WARN: Code duplicated, block: B:196:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:200:0x0307 */
    /* JADX WARN: Code duplicated, block: B:204:0x0335 */
    /* JADX WARN: Code duplicated, block: B:206:0x0357 */
    /* JADX WARN: Code duplicated, block: B:209:0x0389 */
    /* JADX WARN: Code duplicated, block: B:210:0x038c */
    /* JADX WARN: Code duplicated, block: B:211:0x038e */
    /* JADX WARN: Code duplicated, block: B:217:0x039d */
    /* JADX WARN: Code duplicated, block: B:233:0x03d4 */
    /* JADX WARN: Code duplicated, block: B:235:0x03da */
    /* JADX WARN: Code duplicated, block: B:245:0x0402 */
    /* JADX WARN: Code duplicated, block: B:246:0x0403 */
    /* JADX WARN: Code duplicated, block: B:249:0x042e */
    /* JADX WARN: Code duplicated, block: B:250:0x042f */
    /* JADX WARN: Code duplicated, block: B:253:0x0459 */
    /* JADX WARN: Code duplicated, block: B:254:0x045a */
    /* JADX WARN: Code duplicated, block: B:257:0x0484 */
    /* JADX WARN: Code duplicated, block: B:258:0x0485 */
    /* JADX WARN: Code duplicated, block: B:267:0x0166 */
    /* JADX WARN: Code duplicated, block: B:269:0x0114 */
    /* JADX WARN: Code duplicated, block: B:271:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:273:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:281:0x013d */
    /* JADX WARN: Code duplicated, block: B:307:0x0104 */
    /* JADX WARN: Code duplicated, block: B:308:0x010a */
    /* JADX WARN: Code duplicated, block: B:309:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:310:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:311:0x018a */
    /* JADX WARN: Code duplicated, block: B:317:0x019c */
    /* JADX WARN: Code duplicated, block: B:318:0x019c */
    /* JADX WARN: Code duplicated, block: B:329:0x02aa */
    /* JADX WARN: Code duplicated, block: B:32:0x0069 */
    /* JADX WARN: Code duplicated, block: B:330:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:331:0x0306 */
    /* JADX WARN: Code duplicated, block: B:332:0x0334 */
    /* JADX WARN: Code duplicated, block: B:334:0x03e6 */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 */
    /* JADX WARN: Code duplicated, block: B:40:0x0085 */
    /* JADX WARN: Code duplicated, block: B:43:0x0098 */
    /* JADX WARN: Code duplicated, block: B:50:0x00af */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:76:0x0108 */
    /* JADX WARN: Code duplicated, block: B:82:0x011c */
    /* JADX WARN: Code duplicated, block: B:89:0x012d */
    /* JADX WARN: Code duplicated, block: B:91:0x0131 */
    /* JADX WARN: Code duplicated, block: B:97:0x0145 */
    public int inflate(int i) {
        ZStream zStream;
        int i2;
        int i3;
        ZStream zStream2;
        int i4;
        ZStream zStream3;
        int i5;
        int i6;
        String str;
        ZStream zStream4;
        int i7;
        long j;
        int i8;
        int i9;
        long j2;
        GZIPHeader gZIPHeader;
        ZStream zStream5;
        int i10;
        ZStream zStream6;
        int i11;
        ZStream zStream7;
        int i12;
        ZStream zStream8;
        int i13;
        int i14;
        ZStream zStream9;
        String str2;
        GZIPHeader gZIPHeader2;
        long j3;
        GZIPHeader gZIPHeader3;
        GZIPHeader gZIPHeader4;
        GZIPHeader gZIPHeader5;
        GZIPHeader gZIPHeader6;
        GZIPHeader gZIPHeader7;
        byte[] byteArray;
        int length;
        byte[] bArr;
        GZIPHeader gZIPHeader8;
        GZIPHeader gZIPHeader9;
        GZIPHeader gZIPHeader10;
        ZStream zStream10;
        String str3;
        GZIPHeader gZIPHeader11;
        ZStream zStream11 = this.z;
        int i15 = Z_STREAM_ERROR;
        int i16 = 0;
        if (zStream11 == null || zStream11.next_in == null) {
            if (i == 4 && this.mode == HEAD) {
                return 0;
            }
            return Z_STREAM_ERROR;
        }
        int iProc = Z_BUF_ERROR;
        int i17 = i == 4 ? Z_BUF_ERROR : 0;
        while (true) {
            switch (this.mode) {
                case 2:
                    zStream8 = this.z;
                    i13 = zStream8.avail_in;
                    if (i13 == 0) {
                        return iProc;
                    }
                    zStream8.avail_in = i13 - 1;
                    zStream8.total_in++;
                    byte[] bArr2 = zStream8.next_in;
                    int i18 = zStream8.next_in_index;
                    zStream8.next_in_index = i18 + 1;
                    this.need = ((long) ((bArr2[i18] & 255) << 24)) & 4278190080L;
                    this.mode = 3;
                    iProc = i17;
                    zStream7 = this.z;
                    i12 = zStream7.avail_in;
                    if (i12 == 0) {
                        return iProc;
                    }
                    zStream7.avail_in = i12 - 1;
                    zStream7.total_in++;
                    long j4 = this.need;
                    byte[] bArr3 = zStream7.next_in;
                    int i19 = zStream7.next_in_index;
                    zStream7.next_in_index = i19 + 1;
                    this.need = j4 + (((long) ((bArr3[i19] & 255) << 16)) & 16711680);
                    this.mode = 4;
                    iProc = i17;
                    zStream6 = this.z;
                    i11 = zStream6.avail_in;
                    if (i11 == 0) {
                        return iProc;
                    }
                    zStream6.avail_in = i11 - 1;
                    zStream6.total_in++;
                    long j5 = this.need;
                    byte[] bArr4 = zStream6.next_in;
                    int i20 = zStream6.next_in_index;
                    zStream6.next_in_index = i20 + 1;
                    this.need = j5 + (((long) ((bArr4[i20] & 255) << 8)) & 65280);
                    this.mode = 5;
                    zStream5 = this.z;
                    i10 = zStream5.avail_in;
                    if (i10 == 0) {
                        return i17;
                    }
                    zStream5.avail_in = i10 - 1;
                    zStream5.total_in++;
                    long j6 = this.need;
                    byte[] bArr5 = zStream5.next_in;
                    int i21 = zStream5.next_in_index;
                    zStream5.next_in_index = i21 + 1;
                    long j7 = j6 + (((long) bArr5[i21]) & 255);
                    this.need = j7;
                    zStream5.adler.reset(j7);
                    this.mode = 6;
                    return 2;
                case 3:
                    zStream7 = this.z;
                    i12 = zStream7.avail_in;
                    if (i12 == 0) {
                        return iProc;
                    }
                    zStream7.avail_in = i12 - 1;
                    zStream7.total_in++;
                    long j8 = this.need;
                    byte[] bArr6 = zStream7.next_in;
                    int i110 = zStream7.next_in_index;
                    zStream7.next_in_index = i110 + 1;
                    this.need = j8 + (((long) ((bArr6[i110] & 255) << 16)) & 16711680);
                    this.mode = 4;
                    iProc = i17;
                    zStream6 = this.z;
                    i11 = zStream6.avail_in;
                    if (i11 == 0) {
                        return iProc;
                    }
                    zStream6.avail_in = i11 - 1;
                    zStream6.total_in++;
                    long j9 = this.need;
                    byte[] bArr7 = zStream6.next_in;
                    int i22 = zStream6.next_in_index;
                    zStream6.next_in_index = i22 + 1;
                    this.need = j9 + (((long) ((bArr7[i22] & 255) << 8)) & 65280);
                    this.mode = 5;
                    zStream5 = this.z;
                    i10 = zStream5.avail_in;
                    if (i10 == 0) {
                        return i17;
                    }
                    zStream5.avail_in = i10 - 1;
                    zStream5.total_in++;
                    long j10 = this.need;
                    byte[] bArr8 = zStream5.next_in;
                    int i23 = zStream5.next_in_index;
                    zStream5.next_in_index = i23 + 1;
                    long j11 = j10 + (((long) bArr8[i23]) & 255);
                    this.need = j11;
                    zStream5.adler.reset(j11);
                    this.mode = 6;
                    return 2;
                case 4:
                    zStream6 = this.z;
                    i11 = zStream6.avail_in;
                    if (i11 == 0) {
                        return iProc;
                    }
                    zStream6.avail_in = i11 - 1;
                    zStream6.total_in++;
                    long j12 = this.need;
                    byte[] bArr9 = zStream6.next_in;
                    int i24 = zStream6.next_in_index;
                    zStream6.next_in_index = i24 + 1;
                    this.need = j12 + (((long) ((bArr9[i24] & 255) << 8)) & 65280);
                    this.mode = 5;
                    zStream5 = this.z;
                    i10 = zStream5.avail_in;
                    if (i10 == 0) {
                        return i17;
                    }
                    zStream5.avail_in = i10 - 1;
                    zStream5.total_in++;
                    long j13 = this.need;
                    byte[] bArr10 = zStream5.next_in;
                    int i25 = zStream5.next_in_index;
                    zStream5.next_in_index = i25 + 1;
                    long j14 = j13 + (((long) bArr10[i25]) & 255);
                    this.need = j14;
                    zStream5.adler.reset(j14);
                    this.mode = 6;
                    return 2;
                case 5:
                    i17 = iProc;
                    zStream5 = this.z;
                    i10 = zStream5.avail_in;
                    if (i10 == 0) {
                        return i17;
                    }
                    zStream5.avail_in = i10 - 1;
                    zStream5.total_in++;
                    long j15 = this.need;
                    byte[] bArr11 = zStream5.next_in;
                    int i26 = zStream5.next_in_index;
                    zStream5.next_in_index = i26 + 1;
                    long j16 = j15 + (((long) bArr11[i26]) & 255);
                    this.need = j16;
                    zStream5.adler.reset(j16);
                    this.mode = 6;
                    return 2;
                case 6:
                    this.mode = BAD;
                    this.z.msg = "need dictionary";
                    this.marker = 0;
                    return Z_STREAM_ERROR;
                case 7:
                    iProc = this.blocks.proc(iProc);
                    if (iProc == Z_DATA_ERROR) {
                        this.mode = BAD;
                        this.marker = i16;
                    } else {
                        if (iProc == 0) {
                            iProc = i17;
                        }
                        if (iProc != 1) {
                            return iProc;
                        }
                        this.was = this.z.adler.getValue();
                        this.blocks.reset();
                        if (this.wrap == 0) {
                            this.mode = DONE;
                            iProc = i17;
                        } else {
                            this.mode = 8;
                            iProc = i17;
                            zStream2 = this.z;
                            i4 = zStream2.avail_in;
                            if (i4 == 0) {
                                return iProc;
                            }
                            zStream2.avail_in = i4 - 1;
                            zStream2.total_in++;
                            byte[] bArr12 = zStream2.next_in;
                            int i27 = zStream2.next_in_index;
                            zStream2.next_in_index = i27 + 1;
                            this.need = ((long) ((bArr12[i27] & 255) << 24)) & 4278190080L;
                            this.mode = CHECK3;
                            iProc = i17;
                            zStream = this.z;
                            i2 = zStream.avail_in;
                            if (i2 == 0) {
                                return iProc;
                            }
                            zStream.avail_in = i2 - 1;
                            zStream.total_in++;
                            long j17 = this.need;
                            byte[] bArr13 = zStream.next_in;
                            int i28 = zStream.next_in_index;
                            zStream.next_in_index = i28 + 1;
                            this.need = j17 + (((long) ((bArr13[i28] & 255) << 16)) & 16711680);
                            this.mode = CHECK2;
                            i3 = i17;
                            zStream3 = this.z;
                            i5 = zStream3.avail_in;
                            if (i5 == 0) {
                                return i3;
                            }
                            zStream3.avail_in = i5 - 1;
                            zStream3.total_in++;
                            long j18 = this.need;
                            byte[] bArr14 = zStream3.next_in;
                            int i29 = zStream3.next_in_index;
                            zStream3.next_in_index = i29 + 1;
                            this.need = j18 + (((long) ((bArr14[i29] & 255) << 8)) & 65280);
                            this.mode = CHECK1;
                            i6 = i17;
                            zStream4 = this.z;
                            i7 = zStream4.avail_in;
                            if (i7 == 0) {
                                return i6;
                            }
                            zStream4.avail_in = i7 - 1;
                            zStream4.total_in++;
                            long j19 = this.need;
                            byte[] bArr15 = zStream4.next_in;
                            int i30 = zStream4.next_in_index;
                            zStream4.next_in_index = i30 + 1;
                            j = j19 + (((long) bArr15[i30]) & 255);
                            this.need = j;
                            i8 = this.flags;
                            if (i8 != 0) {
                                this.need = (((j & (-16777216)) >> 24) | ((j & 16711680) >> 8) | ((j & 65280) << 8) | ((j & 65535) << 24)) & 4294967295L;
                            }
                            i9 = (int) this.was;
                            j2 = this.need;
                            if (i9 != ((int) j2)) {
                                zStream4.msg = "incorrect data check";
                            } else if (i8 != 0 && (gZIPHeader = this.gheader) != null) {
                                gZIPHeader.crc = j2;
                            }
                            this.mode = 15;
                            iProc = i17;
                            if (this.wrap != 0 || this.flags == 0) {
                                str = this.z.msg;
                                if (str != null || !str.equals("incorrect data check")) {
                                    this.mode = DONE;
                                    return 1;
                                }
                                this.mode = BAD;
                                this.marker = 5;
                            } else {
                                try {
                                    iProc = readBytes(4, iProc, i17);
                                    String str4 = this.z.msg;
                                    if (str4 == null || !str4.equals("incorrect data check")) {
                                        long j20 = this.need;
                                        ZStream zStream12 = this.z;
                                        if (j20 == (zStream12.total_out & 4294967295L)) {
                                            zStream12.msg = null;
                                            this.mode = DONE;
                                            return 1;
                                        }
                                        zStream12.msg = "incorrect length check";
                                        this.mode = BAD;
                                    } else {
                                        this.mode = BAD;
                                        this.marker = 5;
                                    }
                                } catch (Return e) {
                                    return e.r;
                                }
                            }
                            i15 = Z_STREAM_ERROR;
                            i16 = 0;
                        }
                    }
                    break;
                case 8:
                    zStream2 = this.z;
                    i4 = zStream2.avail_in;
                    if (i4 == 0) {
                        return iProc;
                    }
                    zStream2.avail_in = i4 - 1;
                    zStream2.total_in++;
                    byte[] bArr16 = zStream2.next_in;
                    int i210 = zStream2.next_in_index;
                    zStream2.next_in_index = i210 + 1;
                    this.need = ((long) ((bArr16[i210] & 255) << 24)) & 4278190080L;
                    this.mode = CHECK3;
                    iProc = i17;
                    zStream = this.z;
                    i2 = zStream.avail_in;
                    if (i2 == 0) {
                        return iProc;
                    }
                    zStream.avail_in = i2 - 1;
                    zStream.total_in++;
                    long j110 = this.need;
                    byte[] bArr17 = zStream.next_in;
                    int i211 = zStream.next_in_index;
                    zStream.next_in_index = i211 + 1;
                    this.need = j110 + (((long) ((bArr17[i211] & 255) << 16)) & 16711680);
                    this.mode = CHECK2;
                    i3 = i17;
                    zStream3 = this.z;
                    i5 = zStream3.avail_in;
                    if (i5 == 0) {
                        return i3;
                    }
                    zStream3.avail_in = i5 - 1;
                    zStream3.total_in++;
                    long j111 = this.need;
                    byte[] bArr18 = zStream3.next_in;
                    int i212 = zStream3.next_in_index;
                    zStream3.next_in_index = i212 + 1;
                    this.need = j111 + (((long) ((bArr18[i212] & 255) << 8)) & 65280);
                    this.mode = CHECK1;
                    i6 = i17;
                    zStream4 = this.z;
                    i7 = zStream4.avail_in;
                    if (i7 == 0) {
                        return i6;
                    }
                    zStream4.avail_in = i7 - 1;
                    zStream4.total_in++;
                    long j112 = this.need;
                    byte[] bArr19 = zStream4.next_in;
                    int i31 = zStream4.next_in_index;
                    zStream4.next_in_index = i31 + 1;
                    j = j112 + (((long) bArr19[i31]) & 255);
                    this.need = j;
                    i8 = this.flags;
                    if (i8 != 0) {
                        this.need = (((j & (-16777216)) >> 24) | ((j & 16711680) >> 8) | ((j & 65280) << 8) | ((j & 65535) << 24)) & 4294967295L;
                    }
                    i9 = (int) this.was;
                    j2 = this.need;
                    if (i9 != ((int) j2)) {
                        zStream4.msg = "incorrect data check";
                    } else if (i8 != 0) {
                        gZIPHeader.crc = j2;
                    }
                    this.mode = 15;
                    iProc = i17;
                    if (this.wrap != 0) {
                        str = this.z.msg;
                        if (str != null) {
                        }
                        this.mode = DONE;
                        return 1;
                    }
                    str = this.z.msg;
                    if (str != null) {
                    }
                    this.mode = DONE;
                    return 1;
                    break;
                case CHECK3 /* 9 */:
                    zStream = this.z;
                    i2 = zStream.avail_in;
                    if (i2 == 0) {
                        return iProc;
                    }
                    zStream.avail_in = i2 - 1;
                    zStream.total_in++;
                    long j113 = this.need;
                    byte[] bArr110 = zStream.next_in;
                    int i213 = zStream.next_in_index;
                    zStream.next_in_index = i213 + 1;
                    this.need = j113 + (((long) ((bArr110[i213] & 255) << 16)) & 16711680);
                    this.mode = CHECK2;
                    i3 = i17;
                    zStream3 = this.z;
                    i5 = zStream3.avail_in;
                    if (i5 == 0) {
                        return i3;
                    }
                    zStream3.avail_in = i5 - 1;
                    zStream3.total_in++;
                    long j114 = this.need;
                    byte[] bArr111 = zStream3.next_in;
                    int i214 = zStream3.next_in_index;
                    zStream3.next_in_index = i214 + 1;
                    this.need = j114 + (((long) ((bArr111[i214] & 255) << 8)) & 65280);
                    this.mode = CHECK1;
                    i6 = i17;
                    zStream4 = this.z;
                    i7 = zStream4.avail_in;
                    if (i7 == 0) {
                        return i6;
                    }
                    zStream4.avail_in = i7 - 1;
                    zStream4.total_in++;
                    long j115 = this.need;
                    byte[] bArr112 = zStream4.next_in;
                    int i32 = zStream4.next_in_index;
                    zStream4.next_in_index = i32 + 1;
                    j = j115 + (((long) bArr112[i32]) & 255);
                    this.need = j;
                    i8 = this.flags;
                    if (i8 != 0) {
                        this.need = (((j & (-16777216)) >> 24) | ((j & 16711680) >> 8) | ((j & 65280) << 8) | ((j & 65535) << 24)) & 4294967295L;
                    }
                    i9 = (int) this.was;
                    j2 = this.need;
                    if (i9 != ((int) j2)) {
                        zStream4.msg = "incorrect data check";
                    } else if (i8 != 0) {
                        gZIPHeader.crc = j2;
                    }
                    this.mode = 15;
                    iProc = i17;
                    if (this.wrap != 0) {
                        str = this.z.msg;
                        if (str != null) {
                        }
                        this.mode = DONE;
                        return 1;
                    }
                    str = this.z.msg;
                    if (str != null) {
                    }
                    this.mode = DONE;
                    return 1;
                    break;
                case CHECK2 /* 10 */:
                    i3 = iProc;
                    zStream3 = this.z;
                    i5 = zStream3.avail_in;
                    if (i5 == 0) {
                        return i3;
                    }
                    zStream3.avail_in = i5 - 1;
                    zStream3.total_in++;
                    long j116 = this.need;
                    byte[] bArr113 = zStream3.next_in;
                    int i215 = zStream3.next_in_index;
                    zStream3.next_in_index = i215 + 1;
                    this.need = j116 + (((long) ((bArr113[i215] & 255) << 8)) & 65280);
                    this.mode = CHECK1;
                    i6 = i17;
                    zStream4 = this.z;
                    i7 = zStream4.avail_in;
                    if (i7 == 0) {
                        return i6;
                    }
                    zStream4.avail_in = i7 - 1;
                    zStream4.total_in++;
                    long j117 = this.need;
                    byte[] bArr114 = zStream4.next_in;
                    int i33 = zStream4.next_in_index;
                    zStream4.next_in_index = i33 + 1;
                    j = j117 + (((long) bArr114[i33]) & 255);
                    this.need = j;
                    i8 = this.flags;
                    if (i8 != 0) {
                        this.need = (((j & (-16777216)) >> 24) | ((j & 16711680) >> 8) | ((j & 65280) << 8) | ((j & 65535) << 24)) & 4294967295L;
                    }
                    i9 = (int) this.was;
                    j2 = this.need;
                    if (i9 != ((int) j2)) {
                        zStream4.msg = "incorrect data check";
                    } else if (i8 != 0) {
                        gZIPHeader.crc = j2;
                    }
                    this.mode = 15;
                    iProc = i17;
                    if (this.wrap != 0) {
                        str = this.z.msg;
                        if (str != null) {
                        }
                        this.mode = DONE;
                        return 1;
                    }
                    str = this.z.msg;
                    if (str != null) {
                    }
                    this.mode = DONE;
                    return 1;
                    break;
                case CHECK1 /* 11 */:
                    i6 = iProc;
                    zStream4 = this.z;
                    i7 = zStream4.avail_in;
                    if (i7 == 0) {
                        return i6;
                    }
                    zStream4.avail_in = i7 - 1;
                    zStream4.total_in++;
                    long j118 = this.need;
                    byte[] bArr115 = zStream4.next_in;
                    int i34 = zStream4.next_in_index;
                    zStream4.next_in_index = i34 + 1;
                    j = j118 + (((long) bArr115[i34]) & 255);
                    this.need = j;
                    i8 = this.flags;
                    if (i8 != 0) {
                        this.need = (((j & (-16777216)) >> 24) | ((j & 16711680) >> 8) | ((j & 65280) << 8) | ((j & 65535) << 24)) & 4294967295L;
                    }
                    i9 = (int) this.was;
                    j2 = this.need;
                    if (i9 != ((int) j2)) {
                        zStream4.msg = "incorrect data check";
                    } else if (i8 != 0) {
                        gZIPHeader.crc = j2;
                    }
                    this.mode = 15;
                    iProc = i17;
                    if (this.wrap != 0) {
                        str = this.z.msg;
                        if (str != null) {
                        }
                        this.mode = DONE;
                        return 1;
                    }
                    str = this.z.msg;
                    if (str != null) {
                    }
                    this.mode = DONE;
                    return 1;
                case DONE /* 12 */:
                    return 1;
                case BAD /* 13 */:
                    return Z_DATA_ERROR;
                case HEAD /* 14 */:
                    if (this.wrap != 0) {
                        try {
                            iProc = readBytes(2, iProc, i17);
                            int i35 = this.wrap;
                            if ((i35 == 4 || (i35 & 2) != 0) && this.need == 35615) {
                                if (i35 == 4) {
                                    this.wrap = 2;
                                }
                                this.z.adler = new CRC32();
                                checksum(2, this.need);
                                if (this.gheader == null) {
                                    this.gheader = new GZIPHeader();
                                }
                                i14 = FLAGS;
                                this.mode = i14;
                            } else {
                                if ((i35 & 2) == 0) {
                                    this.flags = i16;
                                    long j21 = this.need;
                                    int i36 = (int) j21;
                                    int i37 = i36 & 255;
                                    this.method = i37;
                                    int i38 = (int) (j21 >> 8);
                                    int i39 = i38 & 255;
                                    if (((i35 & 1) != 0 && ((i37 << 8) + i39) % 31 == 0) || (i36 & 15) == 8) {
                                        if ((i36 & 15) != 8) {
                                            this.mode = BAD;
                                            zStream9 = this.z;
                                            str2 = "unknown compression method";
                                        } else {
                                            if (i35 == 4) {
                                                this.wrap = 1;
                                            }
                                            if ((i37 >> 4) + 8 > this.wbits) {
                                                this.mode = BAD;
                                                zStream9 = this.z;
                                                str2 = "invalid window size";
                                            } else {
                                                this.z.adler = new Adler32();
                                                if ((i38 & PRESET_DICT) != 0) {
                                                    this.mode = 2;
                                                    zStream8 = this.z;
                                                    i13 = zStream8.avail_in;
                                                    if (i13 == 0) {
                                                        return iProc;
                                                    }
                                                    zStream8.avail_in = i13 - 1;
                                                    zStream8.total_in++;
                                                    byte[] bArr20 = zStream8.next_in;
                                                    int i111 = zStream8.next_in_index;
                                                    zStream8.next_in_index = i111 + 1;
                                                    this.need = ((long) ((bArr20[i111] & 255) << 24)) & 4278190080L;
                                                    this.mode = 3;
                                                    iProc = i17;
                                                    zStream7 = this.z;
                                                    i12 = zStream7.avail_in;
                                                    if (i12 == 0) {
                                                        return iProc;
                                                    }
                                                    zStream7.avail_in = i12 - 1;
                                                    zStream7.total_in++;
                                                    long j22 = this.need;
                                                    byte[] bArr21 = zStream7.next_in;
                                                    int i112 = zStream7.next_in_index;
                                                    zStream7.next_in_index = i112 + 1;
                                                    this.need = j22 + (((long) ((bArr21[i112] & 255) << 16)) & 16711680);
                                                    this.mode = 4;
                                                    iProc = i17;
                                                    zStream6 = this.z;
                                                    i11 = zStream6.avail_in;
                                                    if (i11 == 0) {
                                                        return iProc;
                                                    }
                                                    zStream6.avail_in = i11 - 1;
                                                    zStream6.total_in++;
                                                    long j119 = this.need;
                                                    byte[] bArr22 = zStream6.next_in;
                                                    int i216 = zStream6.next_in_index;
                                                    zStream6.next_in_index = i216 + 1;
                                                    this.need = j119 + (((long) ((bArr22[i216] & 255) << 8)) & 65280);
                                                    this.mode = 5;
                                                    zStream5 = this.z;
                                                    i10 = zStream5.avail_in;
                                                    if (i10 == 0) {
                                                        return i17;
                                                    }
                                                    zStream5.avail_in = i10 - 1;
                                                    zStream5.total_in++;
                                                    long j120 = this.need;
                                                    byte[] bArr116 = zStream5.next_in;
                                                    int i217 = zStream5.next_in_index;
                                                    zStream5.next_in_index = i217 + 1;
                                                    long j121 = j120 + (((long) bArr116[i217]) & 255);
                                                    this.need = j121;
                                                    zStream5.adler.reset(j121);
                                                    this.mode = 6;
                                                    return 2;
                                                }
                                            }
                                        }
                                        zStream9.msg = str2;
                                    } else if (i35 == 4) {
                                        ZStream zStream13 = this.z;
                                        zStream13.next_in_index -= 2;
                                        zStream13.avail_in += 2;
                                        zStream13.total_in -= 2;
                                        this.wrap = i16;
                                    }
                                }
                                this.mode = BAD;
                                zStream9 = this.z;
                                str2 = "incorrect header check";
                                zStream9.msg = str2;
                            }
                        } catch (Return e2) {
                            return e2.r;
                        }
                        break;
                    }
                    i14 = 7;
                    this.mode = i14;
                    break;
                case 15:
                    if (this.wrap != 0) {
                        str = this.z.msg;
                        if (str != null) {
                        }
                        this.mode = DONE;
                        return 1;
                    }
                    str = this.z.msg;
                    if (str != null) {
                    }
                    this.mode = DONE;
                    return 1;
                    break;
                case 16:
                    try {
                        iProc = readBytes(4, iProc, i17);
                        gZIPHeader11 = this.gheader;
                        if (gZIPHeader11 != null) {
                            gZIPHeader11.setModifiedTime(this.need);
                        }
                        if ((this.flags & 512) != 0) {
                            checksum(4, this.need);
                        }
                        this.mode = OS;
                        try {
                            iProc = readBytes(2, iProc, i17);
                            gZIPHeader10 = this.gheader;
                            if (gZIPHeader10 != null) {
                                long j23 = this.need;
                                gZIPHeader10.xflags = ((int) j23) & 255;
                                gZIPHeader10.os = (((int) j23) >> 8) & 255;
                            }
                            if ((this.flags & 512) != 0) {
                                checksum(2, this.need);
                            }
                            this.mode = EXLEN;
                            if ((this.flags & 1024) != 0) {
                                try {
                                    iProc = readBytes(2, iProc, i17);
                                    gZIPHeader8 = this.gheader;
                                    if (gZIPHeader8 != null) {
                                        gZIPHeader8.extra = new byte[65535 & ((int) this.need)];
                                    }
                                    if ((this.flags & 512) != 0) {
                                        checksum(2, this.need);
                                    }
                                } catch (Return e3) {
                                    return e3.r;
                                }
                            } else {
                                gZIPHeader9 = this.gheader;
                                if (gZIPHeader9 != null) {
                                    gZIPHeader9.extra = null;
                                }
                            }
                            this.mode = 19;
                            if ((this.flags & 1024) != 0) {
                                try {
                                    iProc = readBytes(iProc, i17);
                                    if (this.gheader != null) {
                                        byteArray = this.tmp_string.toByteArray();
                                        this.tmp_string = null;
                                        length = byteArray.length;
                                        bArr = this.gheader.extra;
                                        if (length == bArr.length) {
                                            System.arraycopy(byteArray, i16, bArr, i16, byteArray.length);
                                            this.mode = NAME;
                                            if ((this.flags & 2048) != 0) {
                                                try {
                                                    iProc = readString(iProc, i17);
                                                    gZIPHeader5 = this.gheader;
                                                    if (gZIPHeader5 != null) {
                                                        gZIPHeader5.name = this.tmp_string.toByteArray();
                                                    }
                                                    this.tmp_string = null;
                                                } catch (Return e4) {
                                                    return e4.r;
                                                }
                                            } else {
                                                gZIPHeader6 = this.gheader;
                                                if (gZIPHeader6 != null) {
                                                    gZIPHeader6.name = null;
                                                }
                                            }
                                            this.mode = COMMENT;
                                            if ((this.flags & 4096) != 0) {
                                                try {
                                                    iProc = readString(iProc, i17);
                                                    gZIPHeader3 = this.gheader;
                                                    if (gZIPHeader3 != null) {
                                                        gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                    }
                                                    this.tmp_string = null;
                                                } catch (Return e5) {
                                                    return e5.r;
                                                }
                                            } else {
                                                gZIPHeader4 = this.gheader;
                                                if (gZIPHeader4 != null) {
                                                    gZIPHeader4.comment = null;
                                                }
                                            }
                                            this.mode = HCRC;
                                            if ((this.flags & 512) != 0) {
                                                try {
                                                    iProc = readBytes(2, iProc, i17);
                                                    gZIPHeader2 = this.gheader;
                                                    if (gZIPHeader2 != null) {
                                                        j3 = 65535;
                                                        gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                    } else {
                                                        j3 = 65535;
                                                    }
                                                    if (this.need != (j3 & this.z.adler.getValue())) {
                                                        this.mode = BAD;
                                                        this.z.msg = "header crc mismatch";
                                                        this.marker = 5;
                                                    } else {
                                                        this.z.adler = new CRC32();
                                                        i14 = 7;
                                                        this.mode = i14;
                                                    }
                                                } catch (Return e6) {
                                                    return e6.r;
                                                }
                                            } else {
                                                this.z.adler = new CRC32();
                                                i14 = 7;
                                                this.mode = i14;
                                            }
                                        } else {
                                            this.z.msg = "bad extra field length";
                                            this.mode = BAD;
                                        }
                                    } else {
                                        this.mode = NAME;
                                        if ((this.flags & 2048) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader5 = this.gheader;
                                                if (gZIPHeader5 != null) {
                                                    gZIPHeader5.name = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e7) {
                                                return e7.r;
                                            }
                                        } else {
                                            gZIPHeader6 = this.gheader;
                                            if (gZIPHeader6 != null) {
                                                gZIPHeader6.name = null;
                                            }
                                        }
                                        this.mode = COMMENT;
                                        if ((this.flags & 4096) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader3 = this.gheader;
                                                if (gZIPHeader3 != null) {
                                                    gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e8) {
                                                return e8.r;
                                            }
                                        } else {
                                            gZIPHeader4 = this.gheader;
                                            if (gZIPHeader4 != null) {
                                                gZIPHeader4.comment = null;
                                            }
                                        }
                                        this.mode = HCRC;
                                        if ((this.flags & 512) != 0) {
                                            try {
                                                iProc = readBytes(2, iProc, i17);
                                                gZIPHeader2 = this.gheader;
                                                if (gZIPHeader2 != null) {
                                                    j3 = 65535;
                                                    gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                } else {
                                                    j3 = 65535;
                                                }
                                                if (this.need != (j3 & this.z.adler.getValue())) {
                                                    this.mode = BAD;
                                                    this.z.msg = "header crc mismatch";
                                                    this.marker = 5;
                                                } else {
                                                    this.z.adler = new CRC32();
                                                    i14 = 7;
                                                    this.mode = i14;
                                                }
                                            } catch (Return e9) {
                                                return e9.r;
                                            }
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    }
                                } catch (Return e10) {
                                    return e10.r;
                                }
                            } else {
                                gZIPHeader7 = this.gheader;
                                if (gZIPHeader7 != null) {
                                    gZIPHeader7.extra = null;
                                }
                                this.mode = NAME;
                                if ((this.flags & 2048) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader5 = this.gheader;
                                        if (gZIPHeader5 != null) {
                                            gZIPHeader5.name = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e11) {
                                        return e11.r;
                                    }
                                } else {
                                    gZIPHeader6 = this.gheader;
                                    if (gZIPHeader6 != null) {
                                        gZIPHeader6.name = null;
                                    }
                                }
                                this.mode = COMMENT;
                                if ((this.flags & 4096) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader3 = this.gheader;
                                        if (gZIPHeader3 != null) {
                                            gZIPHeader3.comment = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e12) {
                                        return e12.r;
                                    }
                                } else {
                                    gZIPHeader4 = this.gheader;
                                    if (gZIPHeader4 != null) {
                                        gZIPHeader4.comment = null;
                                    }
                                }
                                this.mode = HCRC;
                                if ((this.flags & 512) != 0) {
                                    try {
                                        iProc = readBytes(2, iProc, i17);
                                        gZIPHeader2 = this.gheader;
                                        if (gZIPHeader2 != null) {
                                            j3 = 65535;
                                            gZIPHeader2.hcrc = (int) (this.need & 65535);
                                        } else {
                                            j3 = 65535;
                                        }
                                        if (this.need != (j3 & this.z.adler.getValue())) {
                                            this.mode = BAD;
                                            this.z.msg = "header crc mismatch";
                                            this.marker = 5;
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    } catch (Return e13) {
                                        return e13.r;
                                    }
                                } else {
                                    this.z.adler = new CRC32();
                                    i14 = 7;
                                    this.mode = i14;
                                }
                            }
                        } catch (Return e14) {
                            return e14.r;
                        }
                    } catch (Return e15) {
                        return e15.r;
                    }
                    break;
                case OS /* 17 */:
                    try {
                        iProc = readBytes(2, iProc, i17);
                        gZIPHeader10 = this.gheader;
                        if (gZIPHeader10 != null) {
                            long j24 = this.need;
                            gZIPHeader10.xflags = ((int) j24) & 255;
                            gZIPHeader10.os = (((int) j24) >> 8) & 255;
                        }
                        if ((this.flags & 512) != 0) {
                            checksum(2, this.need);
                        }
                        this.mode = EXLEN;
                        if ((this.flags & 1024) != 0) {
                            try {
                                iProc = readBytes(2, iProc, i17);
                                gZIPHeader8 = this.gheader;
                                if (gZIPHeader8 != null) {
                                    gZIPHeader8.extra = new byte[65535 & ((int) this.need)];
                                }
                                if ((this.flags & 512) != 0) {
                                    checksum(2, this.need);
                                }
                            } catch (Return e16) {
                                return e16.r;
                            }
                        } else {
                            gZIPHeader9 = this.gheader;
                            if (gZIPHeader9 != null) {
                                gZIPHeader9.extra = null;
                            }
                        }
                        this.mode = 19;
                        if ((this.flags & 1024) != 0) {
                            try {
                                iProc = readBytes(iProc, i17);
                                if (this.gheader != null) {
                                    byteArray = this.tmp_string.toByteArray();
                                    this.tmp_string = null;
                                    length = byteArray.length;
                                    bArr = this.gheader.extra;
                                    if (length == bArr.length) {
                                        System.arraycopy(byteArray, i16, bArr, i16, byteArray.length);
                                        this.mode = NAME;
                                        if ((this.flags & 2048) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader5 = this.gheader;
                                                if (gZIPHeader5 != null) {
                                                    gZIPHeader5.name = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e17) {
                                                return e17.r;
                                            }
                                        } else {
                                            gZIPHeader6 = this.gheader;
                                            if (gZIPHeader6 != null) {
                                                gZIPHeader6.name = null;
                                            }
                                        }
                                        this.mode = COMMENT;
                                        if ((this.flags & 4096) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader3 = this.gheader;
                                                if (gZIPHeader3 != null) {
                                                    gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e18) {
                                                return e18.r;
                                            }
                                        } else {
                                            gZIPHeader4 = this.gheader;
                                            if (gZIPHeader4 != null) {
                                                gZIPHeader4.comment = null;
                                            }
                                        }
                                        this.mode = HCRC;
                                        if ((this.flags & 512) != 0) {
                                            try {
                                                iProc = readBytes(2, iProc, i17);
                                                gZIPHeader2 = this.gheader;
                                                if (gZIPHeader2 != null) {
                                                    j3 = 65535;
                                                    gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                } else {
                                                    j3 = 65535;
                                                }
                                                if (this.need != (j3 & this.z.adler.getValue())) {
                                                    this.mode = BAD;
                                                    this.z.msg = "header crc mismatch";
                                                    this.marker = 5;
                                                } else {
                                                    this.z.adler = new CRC32();
                                                    i14 = 7;
                                                    this.mode = i14;
                                                }
                                            } catch (Return e19) {
                                                return e19.r;
                                            }
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    } else {
                                        this.z.msg = "bad extra field length";
                                        this.mode = BAD;
                                    }
                                } else {
                                    this.mode = NAME;
                                    if ((this.flags & 2048) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader5 = this.gheader;
                                            if (gZIPHeader5 != null) {
                                                gZIPHeader5.name = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e110) {
                                            return e110.r;
                                        }
                                    } else {
                                        gZIPHeader6 = this.gheader;
                                        if (gZIPHeader6 != null) {
                                            gZIPHeader6.name = null;
                                        }
                                    }
                                    this.mode = COMMENT;
                                    if ((this.flags & 4096) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader3 = this.gheader;
                                            if (gZIPHeader3 != null) {
                                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e111) {
                                            return e111.r;
                                        }
                                    } else {
                                        gZIPHeader4 = this.gheader;
                                        if (gZIPHeader4 != null) {
                                            gZIPHeader4.comment = null;
                                        }
                                    }
                                    this.mode = HCRC;
                                    if ((this.flags & 512) != 0) {
                                        try {
                                            iProc = readBytes(2, iProc, i17);
                                            gZIPHeader2 = this.gheader;
                                            if (gZIPHeader2 != null) {
                                                j3 = 65535;
                                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                                            } else {
                                                j3 = 65535;
                                            }
                                            if (this.need != (j3 & this.z.adler.getValue())) {
                                                this.mode = BAD;
                                                this.z.msg = "header crc mismatch";
                                                this.marker = 5;
                                            } else {
                                                this.z.adler = new CRC32();
                                                i14 = 7;
                                                this.mode = i14;
                                            }
                                        } catch (Return e112) {
                                            return e112.r;
                                        }
                                    } else {
                                        this.z.adler = new CRC32();
                                        i14 = 7;
                                        this.mode = i14;
                                    }
                                }
                            } catch (Return e113) {
                                return e113.r;
                            }
                        } else {
                            gZIPHeader7 = this.gheader;
                            if (gZIPHeader7 != null) {
                                gZIPHeader7.extra = null;
                            }
                            this.mode = NAME;
                            if ((this.flags & 2048) != 0) {
                                try {
                                    iProc = readString(iProc, i17);
                                    gZIPHeader5 = this.gheader;
                                    if (gZIPHeader5 != null) {
                                        gZIPHeader5.name = this.tmp_string.toByteArray();
                                    }
                                    this.tmp_string = null;
                                } catch (Return e114) {
                                    return e114.r;
                                }
                            } else {
                                gZIPHeader6 = this.gheader;
                                if (gZIPHeader6 != null) {
                                    gZIPHeader6.name = null;
                                }
                            }
                            this.mode = COMMENT;
                            if ((this.flags & 4096) != 0) {
                                try {
                                    iProc = readString(iProc, i17);
                                    gZIPHeader3 = this.gheader;
                                    if (gZIPHeader3 != null) {
                                        gZIPHeader3.comment = this.tmp_string.toByteArray();
                                    }
                                    this.tmp_string = null;
                                } catch (Return e115) {
                                    return e115.r;
                                }
                            } else {
                                gZIPHeader4 = this.gheader;
                                if (gZIPHeader4 != null) {
                                    gZIPHeader4.comment = null;
                                }
                            }
                            this.mode = HCRC;
                            if ((this.flags & 512) != 0) {
                                try {
                                    iProc = readBytes(2, iProc, i17);
                                    gZIPHeader2 = this.gheader;
                                    if (gZIPHeader2 != null) {
                                        j3 = 65535;
                                        gZIPHeader2.hcrc = (int) (this.need & 65535);
                                    } else {
                                        j3 = 65535;
                                    }
                                    if (this.need != (j3 & this.z.adler.getValue())) {
                                        this.mode = BAD;
                                        this.z.msg = "header crc mismatch";
                                        this.marker = 5;
                                    } else {
                                        this.z.adler = new CRC32();
                                        i14 = 7;
                                        this.mode = i14;
                                    }
                                } catch (Return e116) {
                                    return e116.r;
                                }
                            } else {
                                this.z.adler = new CRC32();
                                i14 = 7;
                                this.mode = i14;
                            }
                        }
                    } catch (Return e117) {
                        return e117.r;
                    }
                    break;
                case EXLEN /* 18 */:
                    if ((this.flags & 1024) != 0) {
                        try {
                            iProc = readBytes(2, iProc, i17);
                            gZIPHeader8 = this.gheader;
                            if (gZIPHeader8 != null) {
                                gZIPHeader8.extra = new byte[65535 & ((int) this.need)];
                            }
                            if ((this.flags & 512) != 0) {
                                checksum(2, this.need);
                            }
                        } catch (Return e118) {
                            return e118.r;
                        }
                    } else {
                        gZIPHeader9 = this.gheader;
                        if (gZIPHeader9 != null) {
                            gZIPHeader9.extra = null;
                        }
                    }
                    this.mode = 19;
                    if ((this.flags & 1024) != 0) {
                        try {
                            iProc = readBytes(iProc, i17);
                            if (this.gheader != null) {
                                byteArray = this.tmp_string.toByteArray();
                                this.tmp_string = null;
                                length = byteArray.length;
                                bArr = this.gheader.extra;
                                if (length == bArr.length) {
                                    System.arraycopy(byteArray, i16, bArr, i16, byteArray.length);
                                    this.mode = NAME;
                                    if ((this.flags & 2048) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader5 = this.gheader;
                                            if (gZIPHeader5 != null) {
                                                gZIPHeader5.name = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e119) {
                                            return e119.r;
                                        }
                                    } else {
                                        gZIPHeader6 = this.gheader;
                                        if (gZIPHeader6 != null) {
                                            gZIPHeader6.name = null;
                                        }
                                    }
                                    this.mode = COMMENT;
                                    if ((this.flags & 4096) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader3 = this.gheader;
                                            if (gZIPHeader3 != null) {
                                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e1110) {
                                            return e1110.r;
                                        }
                                    } else {
                                        gZIPHeader4 = this.gheader;
                                        if (gZIPHeader4 != null) {
                                            gZIPHeader4.comment = null;
                                        }
                                    }
                                    this.mode = HCRC;
                                    if ((this.flags & 512) != 0) {
                                        try {
                                            iProc = readBytes(2, iProc, i17);
                                            gZIPHeader2 = this.gheader;
                                            if (gZIPHeader2 != null) {
                                                j3 = 65535;
                                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                                            } else {
                                                j3 = 65535;
                                            }
                                            if (this.need != (j3 & this.z.adler.getValue())) {
                                                this.mode = BAD;
                                                this.z.msg = "header crc mismatch";
                                                this.marker = 5;
                                            } else {
                                                this.z.adler = new CRC32();
                                                i14 = 7;
                                                this.mode = i14;
                                            }
                                        } catch (Return e1111) {
                                            return e1111.r;
                                        }
                                    } else {
                                        this.z.adler = new CRC32();
                                        i14 = 7;
                                        this.mode = i14;
                                    }
                                } else {
                                    this.z.msg = "bad extra field length";
                                    this.mode = BAD;
                                }
                            } else {
                                this.mode = NAME;
                                if ((this.flags & 2048) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader5 = this.gheader;
                                        if (gZIPHeader5 != null) {
                                            gZIPHeader5.name = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e1112) {
                                        return e1112.r;
                                    }
                                } else {
                                    gZIPHeader6 = this.gheader;
                                    if (gZIPHeader6 != null) {
                                        gZIPHeader6.name = null;
                                    }
                                }
                                this.mode = COMMENT;
                                if ((this.flags & 4096) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader3 = this.gheader;
                                        if (gZIPHeader3 != null) {
                                            gZIPHeader3.comment = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e1113) {
                                        return e1113.r;
                                    }
                                } else {
                                    gZIPHeader4 = this.gheader;
                                    if (gZIPHeader4 != null) {
                                        gZIPHeader4.comment = null;
                                    }
                                }
                                this.mode = HCRC;
                                if ((this.flags & 512) != 0) {
                                    try {
                                        iProc = readBytes(2, iProc, i17);
                                        gZIPHeader2 = this.gheader;
                                        if (gZIPHeader2 != null) {
                                            j3 = 65535;
                                            gZIPHeader2.hcrc = (int) (this.need & 65535);
                                        } else {
                                            j3 = 65535;
                                        }
                                        if (this.need != (j3 & this.z.adler.getValue())) {
                                            this.mode = BAD;
                                            this.z.msg = "header crc mismatch";
                                            this.marker = 5;
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    } catch (Return e1114) {
                                        return e1114.r;
                                    }
                                } else {
                                    this.z.adler = new CRC32();
                                    i14 = 7;
                                    this.mode = i14;
                                }
                            }
                        } catch (Return e1115) {
                            return e1115.r;
                        }
                    } else {
                        gZIPHeader7 = this.gheader;
                        if (gZIPHeader7 != null) {
                            gZIPHeader7.extra = null;
                        }
                        this.mode = NAME;
                        if ((this.flags & 2048) != 0) {
                            try {
                                iProc = readString(iProc, i17);
                                gZIPHeader5 = this.gheader;
                                if (gZIPHeader5 != null) {
                                    gZIPHeader5.name = this.tmp_string.toByteArray();
                                }
                                this.tmp_string = null;
                            } catch (Return e1116) {
                                return e1116.r;
                            }
                        } else {
                            gZIPHeader6 = this.gheader;
                            if (gZIPHeader6 != null) {
                                gZIPHeader6.name = null;
                            }
                        }
                        this.mode = COMMENT;
                        if ((this.flags & 4096) != 0) {
                            try {
                                iProc = readString(iProc, i17);
                                gZIPHeader3 = this.gheader;
                                if (gZIPHeader3 != null) {
                                    gZIPHeader3.comment = this.tmp_string.toByteArray();
                                }
                                this.tmp_string = null;
                            } catch (Return e1117) {
                                return e1117.r;
                            }
                        } else {
                            gZIPHeader4 = this.gheader;
                            if (gZIPHeader4 != null) {
                                gZIPHeader4.comment = null;
                            }
                        }
                        this.mode = HCRC;
                        if ((this.flags & 512) != 0) {
                            try {
                                iProc = readBytes(2, iProc, i17);
                                gZIPHeader2 = this.gheader;
                                if (gZIPHeader2 != null) {
                                    j3 = 65535;
                                    gZIPHeader2.hcrc = (int) (this.need & 65535);
                                } else {
                                    j3 = 65535;
                                }
                                if (this.need != (j3 & this.z.adler.getValue())) {
                                    this.mode = BAD;
                                    this.z.msg = "header crc mismatch";
                                    this.marker = 5;
                                } else {
                                    this.z.adler = new CRC32();
                                    i14 = 7;
                                    this.mode = i14;
                                }
                            } catch (Return e1118) {
                                return e1118.r;
                            }
                        } else {
                            this.z.adler = new CRC32();
                            i14 = 7;
                            this.mode = i14;
                        }
                    }
                    break;
                case 19:
                    if ((this.flags & 1024) != 0) {
                        try {
                            iProc = readBytes(iProc, i17);
                            if (this.gheader != null) {
                                byteArray = this.tmp_string.toByteArray();
                                this.tmp_string = null;
                                length = byteArray.length;
                                bArr = this.gheader.extra;
                                if (length == bArr.length) {
                                    System.arraycopy(byteArray, i16, bArr, i16, byteArray.length);
                                    this.mode = NAME;
                                    if ((this.flags & 2048) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader5 = this.gheader;
                                            if (gZIPHeader5 != null) {
                                                gZIPHeader5.name = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e1119) {
                                            return e1119.r;
                                        }
                                    } else {
                                        gZIPHeader6 = this.gheader;
                                        if (gZIPHeader6 != null) {
                                            gZIPHeader6.name = null;
                                        }
                                    }
                                    this.mode = COMMENT;
                                    if ((this.flags & 4096) != 0) {
                                        try {
                                            iProc = readString(iProc, i17);
                                            gZIPHeader3 = this.gheader;
                                            if (gZIPHeader3 != null) {
                                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                                            }
                                            this.tmp_string = null;
                                        } catch (Return e11110) {
                                            return e11110.r;
                                        }
                                    } else {
                                        gZIPHeader4 = this.gheader;
                                        if (gZIPHeader4 != null) {
                                            gZIPHeader4.comment = null;
                                        }
                                    }
                                    this.mode = HCRC;
                                    if ((this.flags & 512) != 0) {
                                        try {
                                            iProc = readBytes(2, iProc, i17);
                                            gZIPHeader2 = this.gheader;
                                            if (gZIPHeader2 != null) {
                                                j3 = 65535;
                                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                                            } else {
                                                j3 = 65535;
                                            }
                                            if (this.need != (j3 & this.z.adler.getValue())) {
                                                this.mode = BAD;
                                                this.z.msg = "header crc mismatch";
                                                this.marker = 5;
                                            } else {
                                                this.z.adler = new CRC32();
                                                i14 = 7;
                                                this.mode = i14;
                                            }
                                        } catch (Return e11111) {
                                            return e11111.r;
                                        }
                                    } else {
                                        this.z.adler = new CRC32();
                                        i14 = 7;
                                        this.mode = i14;
                                    }
                                } else {
                                    this.z.msg = "bad extra field length";
                                    this.mode = BAD;
                                }
                            } else {
                                this.mode = NAME;
                                if ((this.flags & 2048) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader5 = this.gheader;
                                        if (gZIPHeader5 != null) {
                                            gZIPHeader5.name = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e11112) {
                                        return e11112.r;
                                    }
                                } else {
                                    gZIPHeader6 = this.gheader;
                                    if (gZIPHeader6 != null) {
                                        gZIPHeader6.name = null;
                                    }
                                }
                                this.mode = COMMENT;
                                if ((this.flags & 4096) != 0) {
                                    try {
                                        iProc = readString(iProc, i17);
                                        gZIPHeader3 = this.gheader;
                                        if (gZIPHeader3 != null) {
                                            gZIPHeader3.comment = this.tmp_string.toByteArray();
                                        }
                                        this.tmp_string = null;
                                    } catch (Return e11113) {
                                        return e11113.r;
                                    }
                                } else {
                                    gZIPHeader4 = this.gheader;
                                    if (gZIPHeader4 != null) {
                                        gZIPHeader4.comment = null;
                                    }
                                }
                                this.mode = HCRC;
                                if ((this.flags & 512) != 0) {
                                    try {
                                        iProc = readBytes(2, iProc, i17);
                                        gZIPHeader2 = this.gheader;
                                        if (gZIPHeader2 != null) {
                                            j3 = 65535;
                                            gZIPHeader2.hcrc = (int) (this.need & 65535);
                                        } else {
                                            j3 = 65535;
                                        }
                                        if (this.need != (j3 & this.z.adler.getValue())) {
                                            this.mode = BAD;
                                            this.z.msg = "header crc mismatch";
                                            this.marker = 5;
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    } catch (Return e11114) {
                                        return e11114.r;
                                    }
                                } else {
                                    this.z.adler = new CRC32();
                                    i14 = 7;
                                    this.mode = i14;
                                }
                            }
                        } catch (Return e11115) {
                            return e11115.r;
                        }
                    } else {
                        gZIPHeader7 = this.gheader;
                        if (gZIPHeader7 != null) {
                            gZIPHeader7.extra = null;
                        }
                        this.mode = NAME;
                        if ((this.flags & 2048) != 0) {
                            try {
                                iProc = readString(iProc, i17);
                                gZIPHeader5 = this.gheader;
                                if (gZIPHeader5 != null) {
                                    gZIPHeader5.name = this.tmp_string.toByteArray();
                                }
                                this.tmp_string = null;
                            } catch (Return e11116) {
                                return e11116.r;
                            }
                        } else {
                            gZIPHeader6 = this.gheader;
                            if (gZIPHeader6 != null) {
                                gZIPHeader6.name = null;
                            }
                        }
                        this.mode = COMMENT;
                        if ((this.flags & 4096) != 0) {
                            try {
                                iProc = readString(iProc, i17);
                                gZIPHeader3 = this.gheader;
                                if (gZIPHeader3 != null) {
                                    gZIPHeader3.comment = this.tmp_string.toByteArray();
                                }
                                this.tmp_string = null;
                            } catch (Return e11117) {
                                return e11117.r;
                            }
                        } else {
                            gZIPHeader4 = this.gheader;
                            if (gZIPHeader4 != null) {
                                gZIPHeader4.comment = null;
                            }
                        }
                        this.mode = HCRC;
                        if ((this.flags & 512) != 0) {
                            try {
                                iProc = readBytes(2, iProc, i17);
                                gZIPHeader2 = this.gheader;
                                if (gZIPHeader2 != null) {
                                    j3 = 65535;
                                    gZIPHeader2.hcrc = (int) (this.need & 65535);
                                } else {
                                    j3 = 65535;
                                }
                                if (this.need != (j3 & this.z.adler.getValue())) {
                                    this.mode = BAD;
                                    this.z.msg = "header crc mismatch";
                                    this.marker = 5;
                                } else {
                                    this.z.adler = new CRC32();
                                    i14 = 7;
                                    this.mode = i14;
                                }
                            } catch (Return e11118) {
                                return e11118.r;
                            }
                        } else {
                            this.z.adler = new CRC32();
                            i14 = 7;
                            this.mode = i14;
                        }
                    }
                    break;
                case NAME /* 20 */:
                    if ((this.flags & 2048) != 0) {
                        try {
                            iProc = readString(iProc, i17);
                            gZIPHeader5 = this.gheader;
                            if (gZIPHeader5 != null) {
                                gZIPHeader5.name = this.tmp_string.toByteArray();
                            }
                            this.tmp_string = null;
                        } catch (Return e11119) {
                            return e11119.r;
                        }
                    } else {
                        gZIPHeader6 = this.gheader;
                        if (gZIPHeader6 != null) {
                            gZIPHeader6.name = null;
                        }
                    }
                    this.mode = COMMENT;
                    if ((this.flags & 4096) != 0) {
                        try {
                            iProc = readString(iProc, i17);
                            gZIPHeader3 = this.gheader;
                            if (gZIPHeader3 != null) {
                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                            }
                            this.tmp_string = null;
                        } catch (Return e111110) {
                            return e111110.r;
                        }
                    } else {
                        gZIPHeader4 = this.gheader;
                        if (gZIPHeader4 != null) {
                            gZIPHeader4.comment = null;
                        }
                    }
                    this.mode = HCRC;
                    if ((this.flags & 512) != 0) {
                        try {
                            iProc = readBytes(2, iProc, i17);
                            gZIPHeader2 = this.gheader;
                            if (gZIPHeader2 != null) {
                                j3 = 65535;
                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                            } else {
                                j3 = 65535;
                            }
                            if (this.need != (j3 & this.z.adler.getValue())) {
                                this.mode = BAD;
                                this.z.msg = "header crc mismatch";
                                this.marker = 5;
                            } else {
                                this.z.adler = new CRC32();
                                i14 = 7;
                                this.mode = i14;
                            }
                        } catch (Return e111111) {
                            return e111111.r;
                        }
                    } else {
                        this.z.adler = new CRC32();
                        i14 = 7;
                        this.mode = i14;
                    }
                    break;
                case COMMENT /* 21 */:
                    if ((this.flags & 4096) != 0) {
                        try {
                            iProc = readString(iProc, i17);
                            gZIPHeader3 = this.gheader;
                            if (gZIPHeader3 != null) {
                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                            }
                            this.tmp_string = null;
                        } catch (Return e111112) {
                            return e111112.r;
                        }
                    } else {
                        gZIPHeader4 = this.gheader;
                        if (gZIPHeader4 != null) {
                            gZIPHeader4.comment = null;
                        }
                    }
                    this.mode = HCRC;
                    if ((this.flags & 512) != 0) {
                        try {
                            iProc = readBytes(2, iProc, i17);
                            gZIPHeader2 = this.gheader;
                            if (gZIPHeader2 != null) {
                                j3 = 65535;
                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                            } else {
                                j3 = 65535;
                            }
                            if (this.need != (j3 & this.z.adler.getValue())) {
                                this.mode = BAD;
                                this.z.msg = "header crc mismatch";
                                this.marker = 5;
                            } else {
                                this.z.adler = new CRC32();
                                i14 = 7;
                                this.mode = i14;
                            }
                        } catch (Return e111113) {
                            return e111113.r;
                        }
                    } else {
                        this.z.adler = new CRC32();
                        i14 = 7;
                        this.mode = i14;
                    }
                    break;
                case HCRC /* 22 */:
                    if ((this.flags & 512) != 0) {
                        try {
                            iProc = readBytes(2, iProc, i17);
                            gZIPHeader2 = this.gheader;
                            if (gZIPHeader2 != null) {
                                j3 = 65535;
                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                            } else {
                                j3 = 65535;
                            }
                            if (this.need != (j3 & this.z.adler.getValue())) {
                                this.mode = BAD;
                                this.z.msg = "header crc mismatch";
                                this.marker = 5;
                            } else {
                                this.z.adler = new CRC32();
                                i14 = 7;
                                this.mode = i14;
                            }
                        } catch (Return e111114) {
                            return e111114.r;
                        }
                    } else {
                        this.z.adler = new CRC32();
                        i14 = 7;
                        this.mode = i14;
                    }
                    break;
                case FLAGS /* 23 */:
                    try {
                        iProc = readBytes(2, iProc, i17);
                        long j25 = this.need;
                        int i40 = (int) j25;
                        this.flags = i40 & 65535;
                        if ((i40 & 255) != 8) {
                            zStream10 = this.z;
                            str3 = "unknown compression method";
                            zStream10.msg = str3;
                            this.mode = BAD;
                        } else if ((57344 & i40) != 0) {
                            zStream10 = this.z;
                            str3 = "unknown header flags set";
                            zStream10.msg = str3;
                            this.mode = BAD;
                        } else {
                            if ((i40 & 512) != 0) {
                                checksum(2, j25);
                            }
                            this.mode = 16;
                            try {
                                iProc = readBytes(4, iProc, i17);
                                gZIPHeader11 = this.gheader;
                                if (gZIPHeader11 != null) {
                                    gZIPHeader11.setModifiedTime(this.need);
                                }
                                if ((this.flags & 512) != 0) {
                                    checksum(4, this.need);
                                }
                                this.mode = OS;
                                try {
                                    iProc = readBytes(2, iProc, i17);
                                    gZIPHeader10 = this.gheader;
                                    if (gZIPHeader10 != null) {
                                        long j26 = this.need;
                                        gZIPHeader10.xflags = ((int) j26) & 255;
                                        gZIPHeader10.os = (((int) j26) >> 8) & 255;
                                    }
                                    if ((this.flags & 512) != 0) {
                                        checksum(2, this.need);
                                    }
                                    this.mode = EXLEN;
                                    if ((this.flags & 1024) != 0) {
                                        try {
                                            iProc = readBytes(2, iProc, i17);
                                            gZIPHeader8 = this.gheader;
                                            if (gZIPHeader8 != null) {
                                                gZIPHeader8.extra = new byte[65535 & ((int) this.need)];
                                            }
                                            if ((this.flags & 512) != 0) {
                                                checksum(2, this.need);
                                            }
                                        } catch (Return e1120) {
                                            return e1120.r;
                                        }
                                    } else {
                                        gZIPHeader9 = this.gheader;
                                        if (gZIPHeader9 != null) {
                                            gZIPHeader9.extra = null;
                                        }
                                    }
                                    this.mode = 19;
                                    if ((this.flags & 1024) != 0) {
                                        try {
                                            iProc = readBytes(iProc, i17);
                                            if (this.gheader != null) {
                                                byteArray = this.tmp_string.toByteArray();
                                                this.tmp_string = null;
                                                length = byteArray.length;
                                                bArr = this.gheader.extra;
                                                if (length == bArr.length) {
                                                    System.arraycopy(byteArray, i16, bArr, i16, byteArray.length);
                                                    this.mode = NAME;
                                                    if ((this.flags & 2048) != 0) {
                                                        try {
                                                            iProc = readString(iProc, i17);
                                                            gZIPHeader5 = this.gheader;
                                                            if (gZIPHeader5 != null) {
                                                                gZIPHeader5.name = this.tmp_string.toByteArray();
                                                            }
                                                            this.tmp_string = null;
                                                        } catch (Return e111115) {
                                                            return e111115.r;
                                                        }
                                                    } else {
                                                        gZIPHeader6 = this.gheader;
                                                        if (gZIPHeader6 != null) {
                                                            gZIPHeader6.name = null;
                                                        }
                                                    }
                                                    this.mode = COMMENT;
                                                    if ((this.flags & 4096) != 0) {
                                                        try {
                                                            iProc = readString(iProc, i17);
                                                            gZIPHeader3 = this.gheader;
                                                            if (gZIPHeader3 != null) {
                                                                gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                            }
                                                            this.tmp_string = null;
                                                        } catch (Return e111116) {
                                                            return e111116.r;
                                                        }
                                                    } else {
                                                        gZIPHeader4 = this.gheader;
                                                        if (gZIPHeader4 != null) {
                                                            gZIPHeader4.comment = null;
                                                        }
                                                    }
                                                    this.mode = HCRC;
                                                    if ((this.flags & 512) != 0) {
                                                        try {
                                                            iProc = readBytes(2, iProc, i17);
                                                            gZIPHeader2 = this.gheader;
                                                            if (gZIPHeader2 != null) {
                                                                j3 = 65535;
                                                                gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                            } else {
                                                                j3 = 65535;
                                                            }
                                                            if (this.need != (j3 & this.z.adler.getValue())) {
                                                                this.mode = BAD;
                                                                this.z.msg = "header crc mismatch";
                                                                this.marker = 5;
                                                            } else {
                                                                this.z.adler = new CRC32();
                                                                i14 = 7;
                                                                this.mode = i14;
                                                            }
                                                        } catch (Return e111117) {
                                                            return e111117.r;
                                                        }
                                                    } else {
                                                        this.z.adler = new CRC32();
                                                        i14 = 7;
                                                        this.mode = i14;
                                                    }
                                                } else {
                                                    this.z.msg = "bad extra field length";
                                                    this.mode = BAD;
                                                }
                                            } else {
                                                this.mode = NAME;
                                                if ((this.flags & 2048) != 0) {
                                                    try {
                                                        iProc = readString(iProc, i17);
                                                        gZIPHeader5 = this.gheader;
                                                        if (gZIPHeader5 != null) {
                                                            gZIPHeader5.name = this.tmp_string.toByteArray();
                                                        }
                                                        this.tmp_string = null;
                                                    } catch (Return e111118) {
                                                        return e111118.r;
                                                    }
                                                } else {
                                                    gZIPHeader6 = this.gheader;
                                                    if (gZIPHeader6 != null) {
                                                        gZIPHeader6.name = null;
                                                    }
                                                }
                                                this.mode = COMMENT;
                                                if ((this.flags & 4096) != 0) {
                                                    try {
                                                        iProc = readString(iProc, i17);
                                                        gZIPHeader3 = this.gheader;
                                                        if (gZIPHeader3 != null) {
                                                            gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                        }
                                                        this.tmp_string = null;
                                                    } catch (Return e111119) {
                                                        return e111119.r;
                                                    }
                                                } else {
                                                    gZIPHeader4 = this.gheader;
                                                    if (gZIPHeader4 != null) {
                                                        gZIPHeader4.comment = null;
                                                    }
                                                }
                                                this.mode = HCRC;
                                                if ((this.flags & 512) != 0) {
                                                    try {
                                                        iProc = readBytes(2, iProc, i17);
                                                        gZIPHeader2 = this.gheader;
                                                        if (gZIPHeader2 != null) {
                                                            j3 = 65535;
                                                            gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                        } else {
                                                            j3 = 65535;
                                                        }
                                                        if (this.need != (j3 & this.z.adler.getValue())) {
                                                            this.mode = BAD;
                                                            this.z.msg = "header crc mismatch";
                                                            this.marker = 5;
                                                        } else {
                                                            this.z.adler = new CRC32();
                                                            i14 = 7;
                                                            this.mode = i14;
                                                        }
                                                    } catch (Return e1111110) {
                                                        return e1111110.r;
                                                    }
                                                } else {
                                                    this.z.adler = new CRC32();
                                                    i14 = 7;
                                                    this.mode = i14;
                                                }
                                            }
                                        } catch (Return e111120) {
                                            return e111120.r;
                                        }
                                    } else {
                                        gZIPHeader7 = this.gheader;
                                        if (gZIPHeader7 != null) {
                                            gZIPHeader7.extra = null;
                                        }
                                        this.mode = NAME;
                                        if ((this.flags & 2048) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader5 = this.gheader;
                                                if (gZIPHeader5 != null) {
                                                    gZIPHeader5.name = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e1111111) {
                                                return e1111111.r;
                                            }
                                        } else {
                                            gZIPHeader6 = this.gheader;
                                            if (gZIPHeader6 != null) {
                                                gZIPHeader6.name = null;
                                            }
                                        }
                                        this.mode = COMMENT;
                                        if ((this.flags & 4096) != 0) {
                                            try {
                                                iProc = readString(iProc, i17);
                                                gZIPHeader3 = this.gheader;
                                                if (gZIPHeader3 != null) {
                                                    gZIPHeader3.comment = this.tmp_string.toByteArray();
                                                }
                                                this.tmp_string = null;
                                            } catch (Return e1111112) {
                                                return e1111112.r;
                                            }
                                        } else {
                                            gZIPHeader4 = this.gheader;
                                            if (gZIPHeader4 != null) {
                                                gZIPHeader4.comment = null;
                                            }
                                        }
                                        this.mode = HCRC;
                                        if ((this.flags & 512) != 0) {
                                            try {
                                                iProc = readBytes(2, iProc, i17);
                                                gZIPHeader2 = this.gheader;
                                                if (gZIPHeader2 != null) {
                                                    j3 = 65535;
                                                    gZIPHeader2.hcrc = (int) (this.need & 65535);
                                                } else {
                                                    j3 = 65535;
                                                }
                                                if (this.need != (j3 & this.z.adler.getValue())) {
                                                    this.mode = BAD;
                                                    this.z.msg = "header crc mismatch";
                                                    this.marker = 5;
                                                } else {
                                                    this.z.adler = new CRC32();
                                                    i14 = 7;
                                                    this.mode = i14;
                                                }
                                            } catch (Return e1111113) {
                                                return e1111113.r;
                                            }
                                        } else {
                                            this.z.adler = new CRC32();
                                            i14 = 7;
                                            this.mode = i14;
                                        }
                                    }
                                } catch (Return e1121) {
                                    return e1121.r;
                                }
                            } catch (Return e120) {
                                return e120.r;
                            }
                        }
                    } catch (Return e20) {
                        return e20.r;
                    }
                    break;
                default:
                    return i15;
            }
        }
    }

    public int inflateEnd() {
        InfBlocks infBlocks = this.blocks;
        if (infBlocks == null) {
            return 0;
        }
        infBlocks.free();
        return 0;
    }

    public int inflateInit(int i) {
        this.z.msg = null;
        this.blocks = null;
        this.wrap = 0;
        if (i < 0) {
            i = -i;
        } else if ((INFLATE_ANY & i) != 0) {
            this.wrap = 4;
            int i2 = (-1073741825) & i;
            if (i2 < 48) {
                i &= 15;
            } else {
                i = i2;
            }
        } else {
            if ((i & (-32)) != 0) {
                this.wrap = 4;
            } else {
                this.wrap = (i >> 4) + 1;
                if (i < 48) {
                }
            }
            i &= 15;
        }
        if (i < 8 || i > 15) {
            inflateEnd();
            return Z_STREAM_ERROR;
        }
        this.wbits = i;
        this.blocks = new InfBlocks(this.z, 1 << i);
        inflateReset();
        return 0;
    }

    public int inflateReset() {
        ZStream zStream = this.z;
        if (zStream == null) {
            return Z_STREAM_ERROR;
        }
        zStream.total_out = 0L;
        zStream.total_in = 0L;
        zStream.msg = null;
        this.mode = HEAD;
        this.need_bytes = -1;
        this.blocks.reset();
        return 0;
    }

    public int inflateSetDictionary(byte[] bArr, int i) {
        int i2;
        int i3;
        ZStream zStream = this.z;
        if (zStream == null) {
            return Z_STREAM_ERROR;
        }
        int i4 = this.mode;
        if (i4 != 6 && this.wrap != 0) {
            return Z_STREAM_ERROR;
        }
        if (i4 == 6) {
            long value = zStream.adler.getValue();
            this.z.adler.reset();
            this.z.adler.update(bArr, 0, i);
            if (this.z.adler.getValue() != value) {
                return Z_DATA_ERROR;
            }
        }
        this.z.adler.reset();
        int i5 = this.wbits;
        if (i >= (1 << i5)) {
            i2 = (1 << i5) - 1;
            i3 = i - i2;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.blocks.set_dictionary(bArr, i3, i2);
        this.mode = 7;
        return 0;
    }

    public int inflateSync() {
        ZStream zStream = this.z;
        if (zStream == null) {
            return Z_STREAM_ERROR;
        }
        if (this.mode != BAD) {
            this.mode = BAD;
            this.marker = 0;
        }
        int i = zStream.avail_in;
        if (i == 0) {
            return Z_BUF_ERROR;
        }
        int i2 = zStream.next_in_index;
        int i3 = this.marker;
        while (i != 0 && i3 < 4) {
            byte b = this.z.next_in[i2];
            if (b == mark[i3]) {
                i3++;
            } else {
                i3 = b != 0 ? 0 : 4 - i3;
            }
            i2++;
            i--;
        }
        ZStream zStream2 = this.z;
        long j = zStream2.total_in + ((long) (i2 - zStream2.next_in_index));
        zStream2.total_in = j;
        zStream2.next_in_index = i2;
        zStream2.avail_in = i;
        this.marker = i3;
        if (i3 != 4) {
            return Z_DATA_ERROR;
        }
        long j2 = zStream2.total_out;
        inflateReset();
        ZStream zStream3 = this.z;
        zStream3.total_in = j;
        zStream3.total_out = j2;
        this.mode = 7;
        return 0;
    }

    public int inflateSyncPoint() {
        InfBlocks infBlocks;
        return (this.z == null || (infBlocks = this.blocks) == null) ? Z_STREAM_ERROR : infBlocks.sync_point();
    }

    private int readBytes(int i, int i2, int i3) throws Return {
        long j;
        long j2;
        if (this.need_bytes == -1) {
            this.need_bytes = i;
            this.need = 0L;
        }
        while (true) {
            int i4 = this.need_bytes;
            if (i4 <= 0) {
                if (i != 2) {
                    if (i == 4) {
                        j = this.need;
                        j2 = 4294967295L;
                    }
                    this.need_bytes = -1;
                    return i2;
                }
                j = this.need;
                j2 = 65535;
                this.need = j & j2;
                this.need_bytes = -1;
                return i2;
            }
            ZStream zStream = this.z;
            int i5 = zStream.avail_in;
            if (i5 == 0) {
                throw new Return(i2);
            }
            zStream.avail_in = i5 - 1;
            zStream.total_in++;
            long j3 = this.need;
            byte[] bArr = zStream.next_in;
            int i6 = zStream.next_in_index;
            zStream.next_in_index = i6 + 1;
            this.need = j3 | ((long) ((bArr[i6] & 255) << ((i - i4) * 8)));
            this.need_bytes = i4 - 1;
            i2 = i3;
        }
    }
}
