package com.jcraft.jsch.jzlib;

/* JADX INFO: loaded from: classes.dex */
final class InfCodes {
    private static final int BADCODE = 9;
    private static final int COPY = 5;
    private static final int DIST = 3;
    private static final int DISTEXT = 4;
    private static final int END = 8;
    private static final int LEN = 1;
    private static final int LENEXT = 2;
    private static final int LIT = 6;
    private static final int START = 0;
    private static final int WASH = 7;
    private static final int Z_BUF_ERROR = -5;
    private static final int Z_DATA_ERROR = -3;
    private static final int Z_ERRNO = -1;
    private static final int Z_MEM_ERROR = -4;
    private static final int Z_NEED_DICT = 2;
    private static final int Z_OK = 0;
    private static final int Z_STREAM_END = 1;
    private static final int Z_STREAM_ERROR = -2;
    private static final int Z_VERSION_ERROR = -6;
    private static final int[] inflate_mask = {0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
    byte dbits;
    int dist;
    int[] dtree;
    int dtree_index;
    int get;
    byte lbits;
    int len;
    int lit;
    int[] ltree;
    int ltree_index;
    int mode;
    int need;
    private final InfBlocks s;
    int[] tree;
    int tree_index = 0;
    private final ZStream z;

    public InfCodes(ZStream zStream, InfBlocks infBlocks) {
        this.z = zStream;
        this.s = infBlocks;
    }

    public void free(ZStream zStream) {
    }

    /* JADX WARN: Code duplicated, block: B:61:0x015f */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3 */
    public int inflate_fast(int i, int i2, int[] iArr, int i3, int[] iArr2, int i4, InfBlocks infBlocks, ZStream zStream) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = zStream.next_in_index;
        int i13 = zStream.avail_in;
        int i14 = infBlocks.bitb;
        int i15 = infBlocks.bitk;
        int i16 = infBlocks.write;
        int i17 = infBlocks.read;
        int i18 = i16 < i17 ? (i17 - i16) - 1 : infBlocks.end - i16;
        int[] iArr3 = inflate_mask;
        int i19 = iArr3[i];
        int i20 = iArr3[i2];
        loop0: while (true) {
            if (i15 >= 20) {
                int i21 = i14 & i19;
                int i22 = (i3 + i21) * 3;
                int i23 = iArr[i22];
                if (i23 != 0) {
                    while (true) {
                        int i24 = iArr[i22 + 1];
                        i14 >>= i24;
                        i15 -= i24;
                        if ((i23 & 16) == 0) {
                            if ((i23 & 64) != 0) {
                                if ((i23 & 32) == 0) {
                                    zStream.msg = "invalid literal/length code";
                                    i7 = zStream.avail_in - i13;
                                    i8 = i15 >> 3;
                                    if (i8 >= i7) {
                                        break loop0;
                                    }
                                    i7 = i8;
                                    break loop0;
                                }
                                int i25 = zStream.avail_in - i13;
                                int i26 = i15 >> 3;
                                if (i26 < i25) {
                                    i25 = i26;
                                }
                                int i27 = i12 - i25;
                                infBlocks.bitb = i14;
                                infBlocks.bitk = i15 - (i25 << 3);
                                zStream.avail_in = i13 + i25;
                                zStream.total_in += (long) (i27 - zStream.next_in_index);
                                zStream.next_in_index = i27;
                                infBlocks.write = i16;
                                return 1;
                            }
                            i21 = i21 + iArr[i22 + 2] + (inflate_mask[i23] & i14);
                            i22 = (i3 + i21) * 3;
                            i23 = iArr[i22];
                            if (i23 == 0) {
                                int i28 = iArr[i22 + 1];
                                i14 >>= i28;
                                i15 -= i28;
                                i9 = i16 + 1;
                                infBlocks.window[i16] = (byte) iArr[i22 + 2];
                            }
                        } else {
                            int i29 = i23 & 15;
                            int i30 = iArr[i22 + 2] + (inflate_mask[i29] & i14);
                            i14 >>= i29;
                            i15 -= i29;
                            while (i15 < 15) {
                                i13--;
                                i14 |= (zStream.next_in[i12] & 255) << i15;
                                i15 += 8;
                                i12++;
                            }
                            int i31 = i14 & i20;
                            int i32 = (i4 + i31) * 3;
                            int i33 = iArr2[i32];
                            while (true) {
                                int i34 = iArr2[i32 + 1];
                                i14 >>= i34;
                                i15 -= i34;
                                if ((i33 & 16) == 0) {
                                    if ((i33 & 64) != 0) {
                                        zStream.msg = "invalid distance code";
                                        i7 = zStream.avail_in - i13;
                                        i8 = i15 >> 3;
                                        if (i8 >= i7) {
                                            break loop0;
                                        }
                                        i7 = i8;
                                        break loop0;
                                    }
                                    i31 = i31 + iArr2[i32 + 2] + (inflate_mask[i33] & i14);
                                    i32 = (i4 + i31) * 3;
                                    i33 = iArr2[i32];
                                } else {
                                    int i35 = i33 & 15;
                                    int i36 = i12;
                                    int i37 = i13;
                                    while (i15 < i35) {
                                        i37--;
                                        i14 |= (zStream.next_in[i36] & 255) << i15;
                                        i15 += 8;
                                        i36++;
                                    }
                                    int i38 = iArr2[i32 + 2] + (inflate_mask[i35] & i14);
                                    int i39 = i14 >> i35;
                                    int i40 = i15 - i35;
                                    int i41 = i18 - i30;
                                    if (i16 >= i38) {
                                        int i42 = i16 - i38;
                                        int i43 = i16 - i42;
                                        if (i43 <= 0 || 2 <= i43) {
                                            byte[] bArr = infBlocks.window;
                                            System.arraycopy(bArr, i42, bArr, i16, 2);
                                            i16 += 2;
                                            i5 = i42 + 2;
                                        } else {
                                            byte[] bArr2 = infBlocks.window;
                                            int i44 = i16 + 1;
                                            int i45 = i42 + 1;
                                            bArr2[i16] = bArr2[i42];
                                            i16 += 2;
                                            i5 = i42 + 2;
                                            bArr2[i44] = bArr2[i45];
                                        }
                                        i30 += Z_STREAM_ERROR;
                                    } else {
                                        i5 = i16 - i38;
                                        do {
                                            i6 = infBlocks.end;
                                            i5 += i6;
                                        } while (i5 < 0);
                                        int i46 = i6 - i5;
                                        if (i30 > i46) {
                                            i30 -= i46;
                                            int i47 = i16 - i5;
                                            if (i47 <= 0 || i46 <= i47) {
                                                byte[] bArr3 = infBlocks.window;
                                                System.arraycopy(bArr3, i5, bArr3, i16, i46);
                                                i16 += i46;
                                            } else {
                                                while (true) {
                                                    byte[] bArr4 = infBlocks.window;
                                                    int i48 = i5 + 1;
                                                    bArr4[i16] = bArr4[i5];
                                                    i46--;
                                                    i16++;
                                                    if (i46 == 0) {
                                                        break;
                                                    }
                                                    i5 = i48;
                                                }
                                            }
                                            i5 = 0;
                                        }
                                    }
                                    int i49 = i16 - i5;
                                    if (i49 <= 0 || i30 <= i49) {
                                        byte[] bArr5 = infBlocks.window;
                                        System.arraycopy(bArr5, i5, bArr5, i16, i30);
                                        i16 += i30;
                                    } else {
                                        while (true) {
                                            byte[] bArr6 = infBlocks.window;
                                            int i50 = i5 + 1;
                                            bArr6[i16] = bArr6[i5];
                                            i30--;
                                            i16++;
                                            if (i30 == 0) {
                                                break;
                                            }
                                            i5 = i50;
                                        }
                                    }
                                    i13 = i37;
                                    i12 = i36;
                                    i14 = i39;
                                    i15 = i40;
                                    i18 = i41;
                                    if (i18 >= 258 || i13 < 10) {
                                        i10 = zStream.avail_in - i13;
                                        i11 = i15 >> 3;
                                        if (i11 < i10) {
                                            i10 = i11;
                                        }
                                        int i51 = i12 - i10;
                                        infBlocks.bitb = i14;
                                        infBlocks.bitk = i15 - (i10 << 3);
                                        zStream.avail_in = i13 + i10;
                                        zStream.total_in += (long) (i51 - zStream.next_in_index);
                                        zStream.next_in_index = i51;
                                        infBlocks.write = i16;
                                        return 0;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int i52 = iArr[i22 + 1];
                    i14 >>= i52;
                    i15 -= i52;
                    i9 = i16 + 1;
                    infBlocks.window[i16] = (byte) iArr[i22 + 2];
                }
                i18--;
                i16 = i9;
                if (i18 >= 258) {
                }
                i10 = zStream.avail_in - i13;
                i11 = i15 >> 3;
                if (i11 < i10) {
                    i10 = i11;
                }
                int i53 = i12 - i10;
                infBlocks.bitb = i14;
                infBlocks.bitk = i15 - (i10 << 3);
                zStream.avail_in = i13 + i10;
                zStream.total_in += (long) (i53 - zStream.next_in_index);
                zStream.next_in_index = i53;
                infBlocks.write = i16;
                return 0;
            }
            i13--;
            i14 |= (zStream.next_in[i12] & 255) << i15;
            i15 += 8;
            i12++;
        }
        int i54 = i12 - i7;
        infBlocks.bitb = i14;
        infBlocks.bitk = i15 - (i7 << 3);
        zStream.avail_in = i13 + i7;
        zStream.total_in += (long) (i54 - zStream.next_in_index);
        zStream.next_in_index = i54;
        infBlocks.write = i16;
        return Z_DATA_ERROR;
    }

    public void init(int i, int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        this.mode = 0;
        this.lbits = (byte) i;
        this.dbits = (byte) i2;
        this.ltree = iArr;
        this.ltree_index = i3;
        this.dtree = iArr2;
        this.dtree_index = i4;
        this.tree = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0248 */
    /* JADX WARN: Code duplicated, block: B:102:0x024a */
    /* JADX WARN: Code duplicated, block: B:111:0x02a4 */
    /* JADX WARN: Code duplicated, block: B:131:0x0348 */
    /* JADX WARN: Code duplicated, block: B:132:0x034a */
    /* JADX WARN: Code duplicated, block: B:138:0x0398 */
    /* JADX WARN: Code duplicated, block: B:146:0x03bb */
    /* JADX WARN: Code duplicated, block: B:161:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:163:0x035d */
    /* JADX WARN: Code duplicated, block: B:164:0x03a9 */
    /* JADX WARN: Code duplicated, block: B:166:0x025d */
    /* JADX WARN: Code duplicated, block: B:167:0x02a0 */
    /* JADX WARN: Code duplicated, block: B:169:0x038f */
    /* JADX WARN: Code duplicated, block: B:170:0x039c */
    /* JADX WARN: Code duplicated, block: B:171:0x03b7 */
    /* JADX WARN: Code duplicated, block: B:172:0x0291 */
    /* JADX WARN: Code duplicated, block: B:173:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:177:0x03ad */
    /* JADX WARN: Code duplicated, block: B:178:0x03bf */
    /* JADX WARN: Code duplicated, block: B:59:0x0174 */
    /* JADX WARN: Code duplicated, block: B:62:0x017e */
    /* JADX WARN: Code duplicated, block: B:63:0x0180 */
    /* JADX WARN: Code duplicated, block: B:68:0x018c */
    /* JADX WARN: Code duplicated, block: B:69:0x0190 */
    /* JADX WARN: Code duplicated, block: B:72:0x0194 */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:80:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:88:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:89:0x01e8 */
    public int proc(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr2;
        int i11;
        int i12;
        InfBlocks infBlocks;
        int i13;
        InfBlocks infBlocks2;
        int i14;
        InfBlocks infBlocks3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        ZStream zStream = this.z;
        int i20 = zStream.next_in_index;
        int i21 = zStream.avail_in;
        InfBlocks infBlocks4 = this.s;
        int i22 = infBlocks4.bitb;
        int i23 = infBlocks4.bitk;
        int i24 = infBlocks4.write;
        int i25 = infBlocks4.read;
        int i26 = i24 < i25 ? (i25 - i24) - 1 : infBlocks4.end - i24;
        int i27 = i20;
        int i28 = i21;
        int iInflate_fast = i;
        while (true) {
            int i29 = this.mode;
            int i30 = BADCODE;
            switch (i29) {
                case 0:
                    if (i26 >= 258 && i28 >= 10) {
                        InfBlocks infBlocks5 = this.s;
                        infBlocks5.bitb = i22;
                        infBlocks5.bitk = i23;
                        ZStream zStream2 = this.z;
                        zStream2.avail_in = i28;
                        zStream2.total_in += (long) (i27 - zStream2.next_in_index);
                        zStream2.next_in_index = i27;
                        infBlocks5.write = i24;
                        iInflate_fast = inflate_fast(this.lbits, this.dbits, this.ltree, this.ltree_index, this.dtree, this.dtree_index, infBlocks5, zStream2);
                        ZStream zStream3 = this.z;
                        i27 = zStream3.next_in_index;
                        i28 = zStream3.avail_in;
                        InfBlocks infBlocks6 = this.s;
                        int i31 = infBlocks6.bitb;
                        int i32 = infBlocks6.bitk;
                        int i33 = infBlocks6.write;
                        int i34 = infBlocks6.read;
                        int i35 = i33 < i34 ? (i34 - i33) - 1 : infBlocks6.end - i33;
                        if (iInflate_fast != 0) {
                            if (iInflate_fast == 1) {
                                i30 = 7;
                            }
                            this.mode = i30;
                            i26 = i35;
                            i22 = i31;
                            i23 = i32;
                            i24 = i33;
                        } else {
                            i26 = i35;
                            i22 = i31;
                            i23 = i32;
                            i24 = i33;
                        }
                        break;
                    }
                    this.need = this.lbits;
                    this.tree = this.ltree;
                    this.tree_index = this.ltree_index;
                    this.mode = 1;
                    i3 = this.need;
                    while (i23 < i3) {
                        if (i28 != 0) {
                            InfBlocks infBlocks7 = this.s;
                            infBlocks7.bitb = i22;
                            infBlocks7.bitk = i23;
                            ZStream zStream4 = this.z;
                            zStream4.avail_in = i28;
                            zStream4.total_in += (long) (i27 - zStream4.next_in_index);
                            zStream4.next_in_index = i27;
                            infBlocks7.write = i24;
                            return infBlocks7.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    i4 = (this.tree_index + (inflate_mask[i3] & i22)) * 3;
                    iArr = this.tree;
                    int i36 = iArr[i4 + 1];
                    i22 >>>= i36;
                    i23 -= i36;
                    i5 = iArr[i4];
                    if (i5 == 0) {
                        this.lit = iArr[i4 + 2];
                        i6 = 6;
                    } else if ((i5 & 16) != 0) {
                        this.get = i5 & 15;
                        this.len = iArr[i4 + 2];
                        i6 = 2;
                    } else if ((i5 & 64) == 0) {
                        this.need = i5;
                        i7 = i4 / 3;
                        i8 = iArr[i4 + 2];
                        this.tree_index = i7 + i8;
                    } else {
                        if ((i5 & 32) != 0) {
                            this.mode = BADCODE;
                            ZStream zStream5 = this.z;
                            zStream5.msg = "invalid literal/length code";
                            InfBlocks infBlocks8 = this.s;
                            infBlocks8.bitb = i22;
                            infBlocks8.bitk = i23;
                            zStream5.avail_in = i28;
                            zStream5.total_in += (long) (i27 - zStream5.next_in_index);
                            zStream5.next_in_index = i27;
                            infBlocks8.write = i24;
                            return infBlocks8.inflate_flush(Z_DATA_ERROR);
                        }
                        this.mode = 7;
                    }
                    this.mode = i6;
                    break;
                case 1:
                    i3 = this.need;
                    while (i23 < i3) {
                        if (i28 != 0) {
                            InfBlocks infBlocks9 = this.s;
                            infBlocks9.bitb = i22;
                            infBlocks9.bitk = i23;
                            ZStream zStream6 = this.z;
                            zStream6.avail_in = i28;
                            zStream6.total_in += (long) (i27 - zStream6.next_in_index);
                            zStream6.next_in_index = i27;
                            infBlocks9.write = i24;
                            return infBlocks9.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    i4 = (this.tree_index + (inflate_mask[i3] & i22)) * 3;
                    iArr = this.tree;
                    int i37 = iArr[i4 + 1];
                    i22 >>>= i37;
                    i23 -= i37;
                    i5 = iArr[i4];
                    if (i5 == 0) {
                        this.lit = iArr[i4 + 2];
                        i6 = 6;
                    } else if ((i5 & 16) != 0) {
                        this.get = i5 & 15;
                        this.len = iArr[i4 + 2];
                        i6 = 2;
                    } else if ((i5 & 64) == 0) {
                        this.need = i5;
                        i7 = i4 / 3;
                        i8 = iArr[i4 + 2];
                        this.tree_index = i7 + i8;
                    } else {
                        if ((i5 & 32) != 0) {
                            this.mode = BADCODE;
                            ZStream zStream7 = this.z;
                            zStream7.msg = "invalid literal/length code";
                            InfBlocks infBlocks10 = this.s;
                            infBlocks10.bitb = i22;
                            infBlocks10.bitk = i23;
                            zStream7.avail_in = i28;
                            zStream7.total_in += (long) (i27 - zStream7.next_in_index);
                            zStream7.next_in_index = i27;
                            infBlocks10.write = i24;
                            return infBlocks10.inflate_flush(Z_DATA_ERROR);
                        }
                        this.mode = 7;
                    }
                    this.mode = i6;
                    break;
                case 2:
                    int i38 = this.get;
                    while (i23 < i38) {
                        if (i28 == 0) {
                            InfBlocks infBlocks11 = this.s;
                            infBlocks11.bitb = i22;
                            infBlocks11.bitk = i23;
                            ZStream zStream8 = this.z;
                            zStream8.avail_in = i28;
                            zStream8.total_in += (long) (i27 - zStream8.next_in_index);
                            zStream8.next_in_index = i27;
                            infBlocks11.write = i24;
                            return infBlocks11.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    this.len += inflate_mask[i38] & i22;
                    i22 >>= i38;
                    i23 -= i38;
                    this.need = this.dbits;
                    this.tree = this.dtree;
                    this.tree_index = this.dtree_index;
                    this.mode = 3;
                    i9 = this.need;
                    while (i23 < i9) {
                        if (i28 != 0) {
                            InfBlocks infBlocks12 = this.s;
                            infBlocks12.bitb = i22;
                            infBlocks12.bitk = i23;
                            ZStream zStream9 = this.z;
                            zStream9.avail_in = i28;
                            zStream9.total_in += (long) (i27 - zStream9.next_in_index);
                            zStream9.next_in_index = i27;
                            infBlocks12.write = i24;
                            return infBlocks12.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    i10 = (this.tree_index + (inflate_mask[i9] & i22)) * 3;
                    iArr2 = this.tree;
                    int i39 = iArr2[i10 + 1];
                    i22 >>= i39;
                    i23 -= i39;
                    i11 = iArr2[i10];
                    if ((i11 & 16) != 0) {
                        this.get = i11 & 15;
                        this.dist = iArr2[i10 + 2];
                        i6 = 4;
                        this.mode = i6;
                    } else {
                        if ((i11 & 64) == 0) {
                            this.mode = BADCODE;
                            ZStream zStream10 = this.z;
                            zStream10.msg = "invalid distance code";
                            InfBlocks infBlocks13 = this.s;
                            infBlocks13.bitb = i22;
                            infBlocks13.bitk = i23;
                            zStream10.avail_in = i28;
                            zStream10.total_in += (long) (i27 - zStream10.next_in_index);
                            zStream10.next_in_index = i27;
                            infBlocks13.write = i24;
                            return infBlocks13.inflate_flush(Z_DATA_ERROR);
                        }
                        this.need = i11;
                        i7 = i10 / 3;
                        i8 = iArr2[i10 + 2];
                        this.tree_index = i7 + i8;
                    }
                    break;
                case 3:
                    i9 = this.need;
                    while (i23 < i9) {
                        if (i28 != 0) {
                            InfBlocks infBlocks14 = this.s;
                            infBlocks14.bitb = i22;
                            infBlocks14.bitk = i23;
                            ZStream zStream11 = this.z;
                            zStream11.avail_in = i28;
                            zStream11.total_in += (long) (i27 - zStream11.next_in_index);
                            zStream11.next_in_index = i27;
                            infBlocks14.write = i24;
                            return infBlocks14.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    i10 = (this.tree_index + (inflate_mask[i9] & i22)) * 3;
                    iArr2 = this.tree;
                    int i310 = iArr2[i10 + 1];
                    i22 >>= i310;
                    i23 -= i310;
                    i11 = iArr2[i10];
                    if ((i11 & 16) != 0) {
                        this.get = i11 & 15;
                        this.dist = iArr2[i10 + 2];
                        i6 = 4;
                        this.mode = i6;
                    } else {
                        if ((i11 & 64) == 0) {
                            this.mode = BADCODE;
                            ZStream zStream12 = this.z;
                            zStream12.msg = "invalid distance code";
                            InfBlocks infBlocks15 = this.s;
                            infBlocks15.bitb = i22;
                            infBlocks15.bitk = i23;
                            zStream12.avail_in = i28;
                            zStream12.total_in += (long) (i27 - zStream12.next_in_index);
                            zStream12.next_in_index = i27;
                            infBlocks15.write = i24;
                            return infBlocks15.inflate_flush(Z_DATA_ERROR);
                        }
                        this.need = i11;
                        i7 = i10 / 3;
                        i8 = iArr2[i10 + 2];
                        this.tree_index = i7 + i8;
                    }
                    break;
                case 4:
                    int i40 = this.get;
                    while (i23 < i40) {
                        if (i28 == 0) {
                            InfBlocks infBlocks16 = this.s;
                            infBlocks16.bitb = i22;
                            infBlocks16.bitk = i23;
                            ZStream zStream13 = this.z;
                            zStream13.avail_in = i28;
                            zStream13.total_in += (long) (i27 - zStream13.next_in_index);
                            zStream13.next_in_index = i27;
                            infBlocks16.write = i24;
                            return infBlocks16.inflate_flush(iInflate_fast);
                        }
                        i28--;
                        i22 |= (this.z.next_in[i27] & 255) << i23;
                        i23 += 8;
                        i27++;
                        iInflate_fast = 0;
                    }
                    this.dist += inflate_mask[i40] & i22;
                    i22 >>= i40;
                    i23 -= i40;
                    this.mode = 5;
                    i12 = i24 - this.dist;
                    while (i12 < 0) {
                        i12 += this.s.end;
                    }
                    while (this.len != 0) {
                        if (i26 == 0) {
                            infBlocks2 = this.s;
                            i14 = infBlocks2.end;
                            if (i24 == i14 && (i19 = infBlocks2.read) != 0) {
                                if (i19 > 0) {
                                    i26 = i19 - 1;
                                } else {
                                    i26 = i14;
                                }
                                i24 = 0;
                            }
                            if (i26 == 0) {
                                infBlocks2.write = i24;
                                iInflate_fast = infBlocks2.inflate_flush(iInflate_fast);
                                infBlocks3 = this.s;
                                i15 = infBlocks3.write;
                                i16 = infBlocks3.read;
                                if (i15 < i16) {
                                    i17 = (i16 - i15) - 1;
                                } else {
                                    i17 = infBlocks3.end - i15;
                                }
                                i18 = infBlocks3.end;
                                if (i15 == i18 && i16 != 0) {
                                    if (i16 > 0) {
                                        i18 = i16 - 1;
                                    }
                                    i17 = i18;
                                    i15 = 0;
                                }
                                if (i17 == 0) {
                                    infBlocks3.bitb = i22;
                                    infBlocks3.bitk = i23;
                                    ZStream zStream14 = this.z;
                                    zStream14.avail_in = i28;
                                    zStream14.total_in += (long) (i27 - zStream14.next_in_index);
                                    zStream14.next_in_index = i27;
                                    infBlocks3.write = i15;
                                    return infBlocks3.inflate_flush(iInflate_fast);
                                }
                                i24 = i15;
                                i26 = i17;
                            }
                        }
                        infBlocks = this.s;
                        byte[] bArr = infBlocks.window;
                        int i41 = i24 + 1;
                        i13 = i12 + 1;
                        bArr[i24] = bArr[i12];
                        i26--;
                        if (i13 == infBlocks.end) {
                            i12 = 0;
                        } else {
                            i12 = i13;
                        }
                        this.len--;
                        i24 = i41;
                    }
                    this.mode = 0;
                    break;
                case 5:
                    i12 = i24 - this.dist;
                    while (i12 < 0) {
                        i12 += this.s.end;
                    }
                    while (this.len != 0) {
                        if (i26 == 0) {
                            infBlocks2 = this.s;
                            i14 = infBlocks2.end;
                            if (i24 == i14) {
                                if (i19 > 0) {
                                    i26 = i19 - 1;
                                } else {
                                    i26 = i14;
                                }
                                i24 = 0;
                            }
                            if (i26 == 0) {
                                infBlocks2.write = i24;
                                iInflate_fast = infBlocks2.inflate_flush(iInflate_fast);
                                infBlocks3 = this.s;
                                i15 = infBlocks3.write;
                                i16 = infBlocks3.read;
                                if (i15 < i16) {
                                    i17 = (i16 - i15) - 1;
                                } else {
                                    i17 = infBlocks3.end - i15;
                                }
                                i18 = infBlocks3.end;
                                if (i15 == i18) {
                                    if (i16 > 0) {
                                        i18 = i16 - 1;
                                    }
                                    i17 = i18;
                                    i15 = 0;
                                }
                                if (i17 == 0) {
                                    infBlocks3.bitb = i22;
                                    infBlocks3.bitk = i23;
                                    ZStream zStream15 = this.z;
                                    zStream15.avail_in = i28;
                                    zStream15.total_in += (long) (i27 - zStream15.next_in_index);
                                    zStream15.next_in_index = i27;
                                    infBlocks3.write = i15;
                                    return infBlocks3.inflate_flush(iInflate_fast);
                                }
                                i24 = i15;
                                i26 = i17;
                            }
                        }
                        infBlocks = this.s;
                        byte[] bArr2 = infBlocks.window;
                        int i42 = i24 + 1;
                        i13 = i12 + 1;
                        bArr2[i24] = bArr2[i12];
                        i26--;
                        if (i13 == infBlocks.end) {
                            i12 = 0;
                        } else {
                            i12 = i13;
                        }
                        this.len--;
                        i24 = i42;
                    }
                    this.mode = 0;
                    break;
                case 6:
                    if (i26 == 0) {
                        InfBlocks infBlocks17 = this.s;
                        int i43 = infBlocks17.end;
                        if (i24 == i43 && (i2 = infBlocks17.read) != 0) {
                            i26 = i2 > 0 ? i2 - 1 : i43;
                            i24 = 0;
                        }
                        if (i26 == 0) {
                            infBlocks17.write = i24;
                            int iInflate_flush = infBlocks17.inflate_flush(iInflate_fast);
                            InfBlocks infBlocks18 = this.s;
                            int i44 = infBlocks18.write;
                            int i45 = infBlocks18.read;
                            int i46 = i44 < i45 ? (i45 - i44) - 1 : infBlocks18.end - i44;
                            int i47 = infBlocks18.end;
                            if (i44 == i47 && i45 != 0) {
                                if (i45 > 0) {
                                    i47 = i45 - 1;
                                }
                                i46 = i47;
                                i44 = 0;
                            }
                            if (i46 == 0) {
                                infBlocks18.bitb = i22;
                                infBlocks18.bitk = i23;
                                ZStream zStream16 = this.z;
                                zStream16.avail_in = i28;
                                zStream16.total_in += (long) (i27 - zStream16.next_in_index);
                                zStream16.next_in_index = i27;
                                infBlocks18.write = i44;
                                return infBlocks18.inflate_flush(iInflate_flush);
                            }
                            i24 = i44;
                            i26 = i46;
                        }
                    }
                    this.s.window[i24] = (byte) this.lit;
                    i26--;
                    this.mode = 0;
                    i24++;
                    iInflate_fast = 0;
                    break;
                case 7:
                    if (i23 > 7) {
                        i23 -= 8;
                        i28++;
                        i27--;
                    }
                    InfBlocks infBlocks19 = this.s;
                    infBlocks19.write = i24;
                    int iInflate_flush2 = infBlocks19.inflate_flush(iInflate_fast);
                    InfBlocks infBlocks20 = this.s;
                    int i48 = infBlocks20.write;
                    int i49 = infBlocks20.read;
                    if (i48 >= i49) {
                        int i50 = infBlocks20.end;
                    }
                    if (i49 != i48) {
                        infBlocks20.bitb = i22;
                        infBlocks20.bitk = i23;
                        ZStream zStream17 = this.z;
                        zStream17.avail_in = i28;
                        zStream17.total_in += (long) (i27 - zStream17.next_in_index);
                        zStream17.next_in_index = i27;
                        infBlocks20.write = i48;
                        return infBlocks20.inflate_flush(iInflate_flush2);
                    }
                    this.mode = 8;
                    i24 = i48;
                    InfBlocks infBlocks21 = this.s;
                    infBlocks21.bitb = i22;
                    infBlocks21.bitk = i23;
                    ZStream zStream18 = this.z;
                    zStream18.avail_in = i28;
                    zStream18.total_in += (long) (i27 - zStream18.next_in_index);
                    zStream18.next_in_index = i27;
                    infBlocks21.write = i24;
                    return infBlocks21.inflate_flush(1);
                case 8:
                    InfBlocks infBlocks22 = this.s;
                    infBlocks22.bitb = i22;
                    infBlocks22.bitk = i23;
                    ZStream zStream19 = this.z;
                    zStream19.avail_in = i28;
                    zStream19.total_in += (long) (i27 - zStream19.next_in_index);
                    zStream19.next_in_index = i27;
                    infBlocks22.write = i24;
                    return infBlocks22.inflate_flush(1);
                case BADCODE /* 9 */:
                    InfBlocks infBlocks23 = this.s;
                    infBlocks23.bitb = i22;
                    infBlocks23.bitk = i23;
                    ZStream zStream20 = this.z;
                    zStream20.avail_in = i28;
                    zStream20.total_in += (long) (i27 - zStream20.next_in_index);
                    zStream20.next_in_index = i27;
                    infBlocks23.write = i24;
                    return infBlocks23.inflate_flush(Z_DATA_ERROR);
                default:
                    InfBlocks infBlocks24 = this.s;
                    infBlocks24.bitb = i22;
                    infBlocks24.bitk = i23;
                    ZStream zStream21 = this.z;
                    zStream21.avail_in = i28;
                    zStream21.total_in += (long) (i27 - zStream21.next_in_index);
                    zStream21.next_in_index = i27;
                    infBlocks24.write = i24;
                    return infBlocks24.inflate_flush(Z_STREAM_ERROR);
            }
        }
    }
}
