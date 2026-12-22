package com.jcraft.jsch.jzlib;

/* JADX INFO: loaded from: classes.dex */
final class InfBlocks {
    private static final int BTREE = 4;
    private static final int CODES = 6;
    private static final int DONE = 8;
    private static final int DRY = 7;
    private static final int DTREE = 5;
    private static final int LENS = 1;
    private static final int MANY = 1440;
    private static final int STORED = 2;
    private static final int TABLE = 3;
    private static final int TYPE = 0;
    private static final int Z_BUF_ERROR = -5;
    private static final int Z_DATA_ERROR = -3;
    private static final int Z_ERRNO = -1;
    private static final int Z_MEM_ERROR = -4;
    private static final int Z_NEED_DICT = 2;
    private static final int Z_OK = 0;
    private static final int Z_STREAM_END = 1;
    private static final int Z_STREAM_ERROR = -2;
    private static final int Z_VERSION_ERROR = -6;
    int bitb;
    int bitk;
    int[] blens;
    private boolean check;
    private final InfCodes codes;
    int end;
    int index;
    int last;
    int left;
    int mode;
    int read;
    int table;
    byte[] window;
    int write;
    private final ZStream z;
    private static final int[] inflate_mask = {0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
    private static final int BAD = 9;
    static final int[] border = {16, 17, 18, 0, 8, 7, BAD, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    int[] bb = new int[1];
    int[] tb = new int[1];
    int[] bl = new int[1];
    int[] bd = new int[1];
    int[][] tl = new int[1][];
    int[][] td = new int[1][];
    int[] tli = new int[1];
    int[] tdi = new int[1];
    private final InfTree inftree = new InfTree();
    int[] hufts = new int[4320];

    public InfBlocks(ZStream zStream, int i) {
        this.z = zStream;
        this.codes = new InfCodes(zStream, this);
        this.window = new byte[i];
        this.end = i;
        this.check = zStream.istate.wrap != 0;
        this.mode = 0;
        reset();
    }

    public void free() {
        reset();
        this.window = null;
        this.hufts = null;
    }

    public int inflate_flush(int i) {
        ZStream zStream = this.z;
        int i2 = zStream.next_out_index;
        int i3 = this.read;
        int i4 = this.write;
        if (i3 > i4) {
            i4 = this.end;
        }
        int i5 = i4 - i3;
        int i6 = zStream.avail_out;
        if (i5 > i6) {
            i5 = i6;
        }
        if (i5 != 0 && i == Z_BUF_ERROR) {
            i = 0;
        }
        zStream.avail_out = i6 - i5;
        zStream.total_out += (long) i5;
        if (this.check && i5 > 0) {
            zStream.adler.update(this.window, i3, i5);
        }
        System.arraycopy(this.window, i3, this.z.next_out, i2, i5);
        int i7 = i2 + i5;
        int i8 = i3 + i5;
        int i9 = this.end;
        if (i8 == i9) {
            if (this.write == i9) {
                this.write = 0;
            }
            int i10 = this.write;
            ZStream zStream2 = this.z;
            int i11 = zStream2.avail_out;
            if (i10 > i11) {
                i10 = i11;
            }
            if (i10 != 0 && i == Z_BUF_ERROR) {
                i = 0;
            }
            zStream2.avail_out = i11 - i10;
            zStream2.total_out += (long) i10;
            if (this.check && i10 > 0) {
                zStream2.adler.update(this.window, 0, i10);
            }
            System.arraycopy(this.window, 0, this.z.next_out, i7, i10);
            i7 += i10;
            i8 = i10;
        }
        this.z.next_out_index = i7;
        this.read = i8;
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x031b */
    /* JADX WARN: Code duplicated, block: B:103:0x031d */
    /* JADX WARN: Code duplicated, block: B:108:0x0366 */
    /* JADX WARN: Code duplicated, block: B:211:0x00ec */
    /* JADX WARN: Code duplicated, block: B:212:0x0150 */
    /* JADX WARN: Code duplicated, block: B:213:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:214:0x0227 */
    /* JADX WARN: Code duplicated, block: B:215:0x0257 */
    /* JADX WARN: Code duplicated, block: B:216:0x02bf */
    /* JADX WARN: Code duplicated, block: B:217:0x0330 */
    /* JADX WARN: Code duplicated, block: B:218:0x036d */
    /* JADX WARN: Code duplicated, block: B:243:0x0130 */
    /* JADX WARN: Code duplicated, block: B:244:0x0188 */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:44:0x0123 */
    /* JADX WARN: Code duplicated, block: B:48:0x0152 */
    /* JADX WARN: Code duplicated, block: B:51:0x0173 */
    /* JADX WARN: Code duplicated, block: B:58:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:61:0x01eb */
    /* JADX WARN: Code duplicated, block: B:66:0x022c */
    /* JADX WARN: Code duplicated, block: B:68:0x0243 */
    /* JADX WARN: Code duplicated, block: B:70:0x0248 */
    /* JADX WARN: Code duplicated, block: B:73:0x0250 */
    /* JADX WARN: Code duplicated, block: B:84:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:86:0x02aa */
    /* JADX WARN: Code duplicated, block: B:87:0x02ac */
    /* JADX WARN: Code duplicated, block: B:92:0x02fa */
    /* JADX WARN: Code duplicated, block: B:93:0x0309 */
    /* JADX WARN: Code duplicated, block: B:95:0x030d */
    /* JADX WARN: Code duplicated, block: B:96:0x030f */
    /* JADX WARN: Code duplicated, block: B:98:0x0313 */
    /* JADX WARN: Code duplicated, block: B:99:0x0316 */
    public int proc(int i) {
        int i2;
        int iProc;
        int i3;
        int i4;
        int i5;
        int iInflate_trees_dynamic;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iInflate_trees_bits;
        int i15;
        int i16;
        ZStream zStream = this.z;
        int i17 = zStream.next_in_index;
        int i18 = zStream.avail_in;
        int i19 = this.bitb;
        int i20 = this.bitk;
        int i21 = this.write;
        int i22 = this.read;
        int i23 = i21 < i22 ? (i22 - i21) - 1 : this.end - i21;
        int i24 = i21;
        int i25 = i20;
        int i26 = i19;
        int i27 = i17;
        int i28 = i18;
        int i29 = i;
        while (true) {
            char c = 0;
            switch (this.mode) {
                case 0:
                    for (int i30 = 3; i25 < i30; i30 = 3) {
                        if (i28 == 0) {
                            this.bitb = i26;
                            this.bitk = i25;
                            ZStream zStream2 = this.z;
                            zStream2.avail_in = i28;
                            zStream2.total_in += (long) (i27 - zStream2.next_in_index);
                            zStream2.next_in_index = i27;
                            this.write = i24;
                            return inflate_flush(i29);
                        }
                        i28--;
                        i26 |= (this.z.next_in[i27] & 255) << i25;
                        i25 += 8;
                        i27++;
                        i29 = 0;
                    }
                    this.last = i26 & 1;
                    int i31 = (i26 & 7) >>> 1;
                    if (i31 != 0) {
                        if (i31 == 1) {
                            InfTree.inflate_trees_fixed(this.bl, this.bd, this.tl, this.td, this.z);
                            this.codes.init(this.bl[0], this.bd[0], this.tl[0], 0, this.td[0], 0);
                            i26 >>>= 3;
                            i25 += Z_DATA_ERROR;
                            i16 = 6;
                        } else if (i31 == 2) {
                            i26 >>>= 3;
                            i25 += Z_DATA_ERROR;
                            i16 = 3;
                        } else if (i31 == 3) {
                            int i32 = i26 >>> 3;
                            int i33 = i25 + Z_DATA_ERROR;
                            this.mode = BAD;
                            ZStream zStream3 = this.z;
                            zStream3.msg = "invalid block type";
                            this.bitb = i32;
                            this.bitk = i33;
                            zStream3.avail_in = i28;
                            zStream3.total_in += (long) (i27 - zStream3.next_in_index);
                            zStream3.next_in_index = i27;
                            this.write = i24;
                            return inflate_flush(Z_DATA_ERROR);
                        }
                        this.mode = i16;
                    } else {
                        int i34 = i25 + Z_DATA_ERROR;
                        int i35 = i34 & 7;
                        i26 = (i26 >>> 3) >>> i35;
                        i25 = i34 - i35;
                        this.mode = 1;
                    }
                    break;
                case 1:
                    while (i25 < 32) {
                        if (i28 == 0) {
                            this.bitb = i26;
                            this.bitk = i25;
                            ZStream zStream4 = this.z;
                            zStream4.avail_in = i28;
                            zStream4.total_in += (long) (i27 - zStream4.next_in_index);
                            zStream4.next_in_index = i27;
                            this.write = i24;
                            return inflate_flush(i29);
                        }
                        i28--;
                        i26 |= (this.z.next_in[i27] & 255) << i25;
                        i25 += 8;
                        i27++;
                        i29 = 0;
                    }
                    int i36 = 65535 & i26;
                    if ((((~i26) >>> 16) & 65535) != i36) {
                        this.mode = BAD;
                        ZStream zStream5 = this.z;
                        zStream5.msg = "invalid stored block lengths";
                        this.bitb = i26;
                        this.bitk = i25;
                        zStream5.avail_in = i28;
                        zStream5.total_in += (long) (i27 - zStream5.next_in_index);
                        zStream5.next_in_index = i27;
                        this.write = i24;
                        return inflate_flush(Z_DATA_ERROR);
                    }
                    this.left = i36;
                    this.mode = i36 != 0 ? 2 : this.last != 0 ? 7 : 0;
                    i26 = 0;
                    i25 = 0;
                    break;
                    break;
                case 2:
                    if (i28 == 0) {
                        this.bitb = i26;
                        this.bitk = i25;
                        ZStream zStream6 = this.z;
                        zStream6.avail_in = i28;
                        zStream6.total_in += (long) (i27 - zStream6.next_in_index);
                        zStream6.next_in_index = i27;
                        this.write = i24;
                        return inflate_flush(i29);
                    }
                    if (i23 == 0) {
                        int i37 = this.end;
                        if (i24 == i37 && (i2 = this.read) != 0) {
                            i23 = i2 > 0 ? i2 - 1 : i37;
                            i24 = 0;
                        }
                        if (i23 == 0) {
                            this.write = i24;
                            int iInflate_flush = inflate_flush(i29);
                            i24 = this.write;
                            int i38 = this.read;
                            int i39 = i24 < i38 ? (i38 - i24) - 1 : this.end - i24;
                            int i40 = this.end;
                            if (i24 != i40 || i38 == 0) {
                                i23 = i39;
                            } else {
                                if (i38 > 0) {
                                    i40 = i38 - 1;
                                }
                                i23 = i40;
                                i24 = 0;
                            }
                            if (i23 == 0) {
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream7 = this.z;
                                zStream7.avail_in = i28;
                                zStream7.total_in += (long) (i27 - zStream7.next_in_index);
                                zStream7.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(iInflate_flush);
                            }
                        }
                    }
                    int i41 = this.left;
                    if (i41 > i28) {
                        i41 = i28;
                    }
                    if (i41 > i23) {
                        i41 = i23;
                    }
                    System.arraycopy(this.z.next_in, i27, this.window, i24, i41);
                    i27 += i41;
                    i28 -= i41;
                    i24 += i41;
                    i23 -= i41;
                    int i42 = this.left - i41;
                    this.left = i42;
                    if (i42 == 0) {
                        this.mode = this.last != 0 ? 7 : 0;
                    }
                    i29 = 0;
                    break;
                    break;
                case 3:
                    while (i25 < 14) {
                        if (i28 == 0) {
                            this.bitb = i26;
                            this.bitk = i25;
                            ZStream zStream8 = this.z;
                            zStream8.avail_in = i28;
                            zStream8.total_in += (long) (i27 - zStream8.next_in_index);
                            zStream8.next_in_index = i27;
                            this.write = i24;
                            return inflate_flush(i29);
                        }
                        i28--;
                        i26 |= (this.z.next_in[i27] & 255) << i25;
                        i25 += 8;
                        i27++;
                        i29 = 0;
                    }
                    int i43 = i26 & 16383;
                    this.table = i43;
                    int i44 = i26 & 31;
                    if (i44 > 29 || (i15 = (i43 >> 5) & 31) > 29) {
                        this.mode = BAD;
                        ZStream zStream9 = this.z;
                        zStream9.msg = "too many length or distance symbols";
                        this.bitb = i26;
                        this.bitk = i25;
                        zStream9.avail_in = i28;
                        zStream9.total_in += (long) (i27 - zStream9.next_in_index);
                        zStream9.next_in_index = i27;
                        this.write = i24;
                        return inflate_flush(Z_DATA_ERROR);
                    }
                    int i45 = i44 + 258 + i15;
                    int[] iArr = this.blens;
                    if (iArr == null || iArr.length < i45) {
                        this.blens = new int[i45];
                    } else {
                        for (int i46 = 0; i46 < i45; i46++) {
                            this.blens[i46] = 0;
                        }
                    }
                    i26 >>>= 14;
                    i25 -= 14;
                    this.index = 0;
                    this.mode = 4;
                    for (int i47 = 4; this.index < (this.table >>> 10) + i47; i47 = 4) {
                        while (i25 < 3) {
                            if (i28 != 0) {
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream10 = this.z;
                                zStream10.avail_in = i28;
                                zStream10.total_in += (long) (i27 - zStream10.next_in_index);
                                zStream10.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(i29);
                            }
                            i28--;
                            i26 |= (this.z.next_in[i27] & 255) << i25;
                            i25 += 8;
                            i27++;
                            i29 = 0;
                        }
                        int[] iArr2 = this.blens;
                        int[] iArr3 = border;
                        int i48 = this.index;
                        this.index = i48 + 1;
                        iArr2[iArr3[i48]] = i26 & 7;
                        i26 >>>= 3;
                        i25 += Z_DATA_ERROR;
                    }
                    while (true) {
                        i14 = this.index;
                        if (i14 >= 19) {
                            int[] iArr4 = this.bb;
                            iArr4[0] = 7;
                            iInflate_trees_bits = this.inftree.inflate_trees_bits(this.blens, iArr4, this.tb, this.hufts, this.z);
                            if (iInflate_trees_bits != 0) {
                                if (iInflate_trees_bits == Z_DATA_ERROR) {
                                    this.blens = null;
                                    this.mode = BAD;
                                }
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream11 = this.z;
                                zStream11.avail_in = i28;
                                zStream11.total_in += (long) (i27 - zStream11.next_in_index);
                                zStream11.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(iInflate_trees_bits);
                            }
                            this.index = 0;
                            this.mode = 5;
                            while (true) {
                                i5 = this.table;
                                if (this.index >= (i5 & 31) + 258 + ((i5 >> 5) & 31)) {
                                    this.tb[c] = -1;
                                    int[] iArr5 = this.bl;
                                    iArr5[c] = BAD;
                                    int[] iArr6 = this.bd;
                                    iArr6[c] = 6;
                                    iInflate_trees_dynamic = this.inftree.inflate_trees_dynamic((i5 & 31) + 257, ((i5 >> 5) & 31) + 1, this.blens, iArr5, iArr6, this.tli, this.tdi, this.hufts, this.z);
                                    if (iInflate_trees_dynamic != 0) {
                                        if (iInflate_trees_dynamic == Z_DATA_ERROR) {
                                            this.blens = null;
                                            this.mode = BAD;
                                        }
                                        this.bitb = i26;
                                        this.bitk = i25;
                                        ZStream zStream12 = this.z;
                                        zStream12.avail_in = i28;
                                        zStream12.total_in += (long) (i27 - zStream12.next_in_index);
                                        zStream12.next_in_index = i27;
                                        this.write = i24;
                                        return inflate_flush(iInflate_trees_dynamic);
                                    }
                                    InfCodes infCodes = this.codes;
                                    int i49 = this.bl[0];
                                    int i50 = this.bd[0];
                                    int[] iArr7 = this.hufts;
                                    infCodes.init(i49, i50, iArr7, this.tli[0], iArr7, this.tdi[0]);
                                    this.mode = 6;
                                } else {
                                    i6 = this.bb[0];
                                    while (i25 < i6) {
                                        if (i28 == 0) {
                                            this.bitb = i26;
                                            this.bitk = i25;
                                            ZStream zStream13 = this.z;
                                            zStream13.avail_in = i28;
                                            zStream13.total_in += (long) (i27 - zStream13.next_in_index);
                                            zStream13.next_in_index = i27;
                                            this.write = i24;
                                            return inflate_flush(i29);
                                        }
                                        i28--;
                                        i26 |= (this.z.next_in[i27] & 255) << i25;
                                        i25 += 8;
                                        i27++;
                                        i29 = 0;
                                    }
                                    int i51 = this.tb[0];
                                    int[] iArr8 = this.hufts;
                                    int[] iArr9 = inflate_mask;
                                    i7 = iArr8[(((iArr9[i6] & i26) + i51) * 3) + 1];
                                    i8 = iArr8[((i51 + (iArr9[i7] & i26)) * 3) + 2];
                                    if (i8 < 16) {
                                        i26 >>>= i7;
                                        i25 -= i7;
                                        int[] iArr10 = this.blens;
                                        int i52 = this.index;
                                        this.index = i52 + 1;
                                        iArr10[i52] = i8;
                                    } else {
                                        if (i8 == 18) {
                                            i9 = 7;
                                        } else {
                                            i9 = i8 - 14;
                                        }
                                        if (i8 == 18) {
                                            i10 = 11;
                                        } else {
                                            i10 = 3;
                                        }
                                        while (i25 < i7 + i9) {
                                            if (i28 == 0) {
                                                this.bitb = i26;
                                                this.bitk = i25;
                                                ZStream zStream14 = this.z;
                                                zStream14.avail_in = i28;
                                                zStream14.total_in += (long) (i27 - zStream14.next_in_index);
                                                zStream14.next_in_index = i27;
                                                this.write = i24;
                                                return inflate_flush(i29);
                                            }
                                            i28--;
                                            i26 |= (this.z.next_in[i27] & 255) << i25;
                                            i25 += 8;
                                            i27++;
                                            i29 = 0;
                                        }
                                        int i53 = i26 >>> i7;
                                        i11 = i10 + (inflate_mask[i9] & i53);
                                        i26 = i53 >>> i9;
                                        i25 = (i25 - i7) - i9;
                                        i12 = this.index;
                                        i13 = this.table;
                                        if (i12 + i11 <= (i13 & 31) + 258 + ((i13 >> 5) & 31) || (i8 == 16 && i12 < 1)) {
                                            this.blens = null;
                                            this.mode = BAD;
                                            ZStream zStream15 = this.z;
                                            zStream15.msg = "invalid bit length repeat";
                                            this.bitb = i26;
                                            this.bitk = i25;
                                            zStream15.avail_in = i28;
                                            zStream15.total_in += (long) (i27 - zStream15.next_in_index);
                                            zStream15.next_in_index = i27;
                                            this.write = i24;
                                            return inflate_flush(Z_DATA_ERROR);
                                        }
                                        int i54 = i8 == 16 ? this.blens[i12 - 1] : 0;
                                        while (true) {
                                            int i55 = i12 + 1;
                                            this.blens[i12] = i54;
                                            i11--;
                                            if (i11 == 0) {
                                                this.index = i55;
                                            } else {
                                                i12 = i55;
                                            }
                                        }
                                    }
                                    c = 0;
                                }
                            }
                            this.bitb = i26;
                            this.bitk = i25;
                            ZStream zStream16 = this.z;
                            zStream16.avail_in = i28;
                            zStream16.total_in += (long) (i27 - zStream16.next_in_index);
                            zStream16.next_in_index = i27;
                            this.write = i24;
                            iProc = this.codes.proc(i29);
                            if (iProc != 1) {
                                return inflate_flush(iProc);
                            }
                            this.codes.free(this.z);
                            ZStream zStream17 = this.z;
                            i27 = zStream17.next_in_index;
                            i28 = zStream17.avail_in;
                            i26 = this.bitb;
                            i25 = this.bitk;
                            i24 = this.write;
                            i3 = this.read;
                            if (i24 < i3) {
                                i4 = (i3 - i24) - 1;
                            } else {
                                i4 = this.end - i24;
                            }
                            i23 = i4;
                            if (this.last == 0) {
                                this.mode = 0;
                                i29 = 0;
                            } else {
                                this.mode = 7;
                                i29 = 0;
                            }
                        } else {
                            int[] iArr11 = this.blens;
                            int[] iArr12 = border;
                            this.index = i14 + 1;
                            iArr11[iArr12[i14]] = 0;
                        }
                        break;
                    }
                    break;
                case 4:
                    while (this.index < (this.table >>> 10) + i47) {
                        while (i25 < 3) {
                            if (i28 != 0) {
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream18 = this.z;
                                zStream18.avail_in = i28;
                                zStream18.total_in += (long) (i27 - zStream18.next_in_index);
                                zStream18.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(i29);
                            }
                            i28--;
                            i26 |= (this.z.next_in[i27] & 255) << i25;
                            i25 += 8;
                            i27++;
                            i29 = 0;
                        }
                        int[] iArr13 = this.blens;
                        int[] iArr14 = border;
                        int i410 = this.index;
                        this.index = i410 + 1;
                        iArr13[iArr14[i410]] = i26 & 7;
                        i26 >>>= 3;
                        i25 += Z_DATA_ERROR;
                    }
                    while (true) {
                        i14 = this.index;
                        if (i14 >= 19) {
                            int[] iArr15 = this.blens;
                            int[] iArr16 = border;
                            this.index = i14 + 1;
                            iArr15[iArr16[i14]] = 0;
                        } else {
                            int[] iArr17 = this.bb;
                            iArr17[0] = 7;
                            iInflate_trees_bits = this.inftree.inflate_trees_bits(this.blens, iArr17, this.tb, this.hufts, this.z);
                            if (iInflate_trees_bits != 0) {
                                if (iInflate_trees_bits == Z_DATA_ERROR) {
                                    this.blens = null;
                                    this.mode = BAD;
                                }
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream19 = this.z;
                                zStream19.avail_in = i28;
                                zStream19.total_in += (long) (i27 - zStream19.next_in_index);
                                zStream19.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(iInflate_trees_bits);
                            }
                            this.index = 0;
                            this.mode = 5;
                            while (true) {
                                i5 = this.table;
                                if (this.index >= (i5 & 31) + 258 + ((i5 >> 5) & 31)) {
                                    this.tb[c] = -1;
                                    int[] iArr18 = this.bl;
                                    iArr18[c] = BAD;
                                    int[] iArr19 = this.bd;
                                    iArr19[c] = 6;
                                    iInflate_trees_dynamic = this.inftree.inflate_trees_dynamic((i5 & 31) + 257, ((i5 >> 5) & 31) + 1, this.blens, iArr18, iArr19, this.tli, this.tdi, this.hufts, this.z);
                                    if (iInflate_trees_dynamic != 0) {
                                        if (iInflate_trees_dynamic == Z_DATA_ERROR) {
                                            this.blens = null;
                                            this.mode = BAD;
                                        }
                                        this.bitb = i26;
                                        this.bitk = i25;
                                        ZStream zStream110 = this.z;
                                        zStream110.avail_in = i28;
                                        zStream110.total_in += (long) (i27 - zStream110.next_in_index);
                                        zStream110.next_in_index = i27;
                                        this.write = i24;
                                        return inflate_flush(iInflate_trees_dynamic);
                                    }
                                    InfCodes infCodes2 = this.codes;
                                    int i411 = this.bl[0];
                                    int i56 = this.bd[0];
                                    int[] iArr20 = this.hufts;
                                    infCodes2.init(i411, i56, iArr20, this.tli[0], iArr20, this.tdi[0]);
                                    this.mode = 6;
                                    this.bitb = i26;
                                    this.bitk = i25;
                                    ZStream zStream111 = this.z;
                                    zStream111.avail_in = i28;
                                    zStream111.total_in += (long) (i27 - zStream111.next_in_index);
                                    zStream111.next_in_index = i27;
                                    this.write = i24;
                                    iProc = this.codes.proc(i29);
                                    if (iProc != 1) {
                                        return inflate_flush(iProc);
                                    }
                                    this.codes.free(this.z);
                                    ZStream zStream112 = this.z;
                                    i27 = zStream112.next_in_index;
                                    i28 = zStream112.avail_in;
                                    i26 = this.bitb;
                                    i25 = this.bitk;
                                    i24 = this.write;
                                    i3 = this.read;
                                    if (i24 < i3) {
                                        i4 = (i3 - i24) - 1;
                                    } else {
                                        i4 = this.end - i24;
                                    }
                                    i23 = i4;
                                    if (this.last == 0) {
                                        this.mode = 0;
                                        i29 = 0;
                                    } else {
                                        this.mode = 7;
                                        i29 = 0;
                                    }
                                } else {
                                    i6 = this.bb[0];
                                    while (i25 < i6) {
                                        if (i28 == 0) {
                                            this.bitb = i26;
                                            this.bitk = i25;
                                            ZStream zStream113 = this.z;
                                            zStream113.avail_in = i28;
                                            zStream113.total_in += (long) (i27 - zStream113.next_in_index);
                                            zStream113.next_in_index = i27;
                                            this.write = i24;
                                            return inflate_flush(i29);
                                        }
                                        i28--;
                                        i26 |= (this.z.next_in[i27] & 255) << i25;
                                        i25 += 8;
                                        i27++;
                                        i29 = 0;
                                    }
                                    int i57 = this.tb[0];
                                    int[] iArr21 = this.hufts;
                                    int[] iArr22 = inflate_mask;
                                    i7 = iArr21[(((iArr22[i6] & i26) + i57) * 3) + 1];
                                    i8 = iArr21[((i57 + (iArr22[i7] & i26)) * 3) + 2];
                                    if (i8 < 16) {
                                        if (i8 == 18) {
                                            i9 = 7;
                                        } else {
                                            i9 = i8 - 14;
                                        }
                                        if (i8 == 18) {
                                            i10 = 11;
                                        } else {
                                            i10 = 3;
                                        }
                                        while (i25 < i7 + i9) {
                                            if (i28 == 0) {
                                                this.bitb = i26;
                                                this.bitk = i25;
                                                ZStream zStream114 = this.z;
                                                zStream114.avail_in = i28;
                                                zStream114.total_in += (long) (i27 - zStream114.next_in_index);
                                                zStream114.next_in_index = i27;
                                                this.write = i24;
                                                return inflate_flush(i29);
                                            }
                                            i28--;
                                            i26 |= (this.z.next_in[i27] & 255) << i25;
                                            i25 += 8;
                                            i27++;
                                            i29 = 0;
                                        }
                                        int i58 = i26 >>> i7;
                                        i11 = i10 + (inflate_mask[i9] & i58);
                                        i26 = i58 >>> i9;
                                        i25 = (i25 - i7) - i9;
                                        i12 = this.index;
                                        i13 = this.table;
                                        if (i12 + i11 <= (i13 & 31) + 258 + ((i13 >> 5) & 31)) {
                                        }
                                        this.blens = null;
                                        this.mode = BAD;
                                        ZStream zStream115 = this.z;
                                        zStream115.msg = "invalid bit length repeat";
                                        this.bitb = i26;
                                        this.bitk = i25;
                                        zStream115.avail_in = i28;
                                        zStream115.total_in += (long) (i27 - zStream115.next_in_index);
                                        zStream115.next_in_index = i27;
                                        this.write = i24;
                                        return inflate_flush(Z_DATA_ERROR);
                                    }
                                    i26 >>>= i7;
                                    i25 -= i7;
                                    int[] iArr110 = this.blens;
                                    int i59 = this.index;
                                    this.index = i59 + 1;
                                    iArr110[i59] = i8;
                                    c = 0;
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 5:
                    while (true) {
                        i5 = this.table;
                        if (this.index >= (i5 & 31) + 258 + ((i5 >> 5) & 31)) {
                            this.tb[c] = -1;
                            int[] iArr111 = this.bl;
                            iArr111[c] = BAD;
                            int[] iArr112 = this.bd;
                            iArr112[c] = 6;
                            iInflate_trees_dynamic = this.inftree.inflate_trees_dynamic((i5 & 31) + 257, ((i5 >> 5) & 31) + 1, this.blens, iArr111, iArr112, this.tli, this.tdi, this.hufts, this.z);
                            if (iInflate_trees_dynamic != 0) {
                                if (iInflate_trees_dynamic == Z_DATA_ERROR) {
                                    this.blens = null;
                                    this.mode = BAD;
                                }
                                this.bitb = i26;
                                this.bitk = i25;
                                ZStream zStream116 = this.z;
                                zStream116.avail_in = i28;
                                zStream116.total_in += (long) (i27 - zStream116.next_in_index);
                                zStream116.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(iInflate_trees_dynamic);
                            }
                            InfCodes infCodes3 = this.codes;
                            int i412 = this.bl[0];
                            int i510 = this.bd[0];
                            int[] iArr23 = this.hufts;
                            infCodes3.init(i412, i510, iArr23, this.tli[0], iArr23, this.tdi[0]);
                            this.mode = 6;
                            this.bitb = i26;
                            this.bitk = i25;
                            ZStream zStream117 = this.z;
                            zStream117.avail_in = i28;
                            zStream117.total_in += (long) (i27 - zStream117.next_in_index);
                            zStream117.next_in_index = i27;
                            this.write = i24;
                            iProc = this.codes.proc(i29);
                            if (iProc != 1) {
                                return inflate_flush(iProc);
                            }
                            this.codes.free(this.z);
                            ZStream zStream118 = this.z;
                            i27 = zStream118.next_in_index;
                            i28 = zStream118.avail_in;
                            i26 = this.bitb;
                            i25 = this.bitk;
                            i24 = this.write;
                            i3 = this.read;
                            if (i24 < i3) {
                                i4 = (i3 - i24) - 1;
                            } else {
                                i4 = this.end - i24;
                            }
                            i23 = i4;
                            if (this.last == 0) {
                                this.mode = 0;
                                i29 = 0;
                            } else {
                                this.mode = 7;
                                i29 = 0;
                            }
                        } else {
                            i6 = this.bb[0];
                            while (i25 < i6) {
                                if (i28 == 0) {
                                    this.bitb = i26;
                                    this.bitk = i25;
                                    ZStream zStream119 = this.z;
                                    zStream119.avail_in = i28;
                                    zStream119.total_in += (long) (i27 - zStream119.next_in_index);
                                    zStream119.next_in_index = i27;
                                    this.write = i24;
                                    return inflate_flush(i29);
                                }
                                i28--;
                                i26 |= (this.z.next_in[i27] & 255) << i25;
                                i25 += 8;
                                i27++;
                                i29 = 0;
                            }
                            int i511 = this.tb[0];
                            int[] iArr24 = this.hufts;
                            int[] iArr25 = inflate_mask;
                            i7 = iArr24[(((iArr25[i6] & i26) + i511) * 3) + 1];
                            i8 = iArr24[((i511 + (iArr25[i7] & i26)) * 3) + 2];
                            if (i8 < 16) {
                                if (i8 == 18) {
                                    i9 = 7;
                                } else {
                                    i9 = i8 - 14;
                                }
                                if (i8 == 18) {
                                    i10 = 11;
                                } else {
                                    i10 = 3;
                                }
                                while (i25 < i7 + i9) {
                                    if (i28 == 0) {
                                        this.bitb = i26;
                                        this.bitk = i25;
                                        ZStream zStream1110 = this.z;
                                        zStream1110.avail_in = i28;
                                        zStream1110.total_in += (long) (i27 - zStream1110.next_in_index);
                                        zStream1110.next_in_index = i27;
                                        this.write = i24;
                                        return inflate_flush(i29);
                                    }
                                    i28--;
                                    i26 |= (this.z.next_in[i27] & 255) << i25;
                                    i25 += 8;
                                    i27++;
                                    i29 = 0;
                                }
                                int i512 = i26 >>> i7;
                                i11 = i10 + (inflate_mask[i9] & i512);
                                i26 = i512 >>> i9;
                                i25 = (i25 - i7) - i9;
                                i12 = this.index;
                                i13 = this.table;
                                if (i12 + i11 <= (i13 & 31) + 258 + ((i13 >> 5) & 31)) {
                                }
                                this.blens = null;
                                this.mode = BAD;
                                ZStream zStream1111 = this.z;
                                zStream1111.msg = "invalid bit length repeat";
                                this.bitb = i26;
                                this.bitk = i25;
                                zStream1111.avail_in = i28;
                                zStream1111.total_in += (long) (i27 - zStream1111.next_in_index);
                                zStream1111.next_in_index = i27;
                                this.write = i24;
                                return inflate_flush(Z_DATA_ERROR);
                            }
                            i26 >>>= i7;
                            i25 -= i7;
                            int[] iArr113 = this.blens;
                            int i513 = this.index;
                            this.index = i513 + 1;
                            iArr113[i513] = i8;
                            c = 0;
                        }
                        break;
                    }
                    break;
                case 6:
                    this.bitb = i26;
                    this.bitk = i25;
                    ZStream zStream1112 = this.z;
                    zStream1112.avail_in = i28;
                    zStream1112.total_in += (long) (i27 - zStream1112.next_in_index);
                    zStream1112.next_in_index = i27;
                    this.write = i24;
                    iProc = this.codes.proc(i29);
                    if (iProc != 1) {
                        return inflate_flush(iProc);
                    }
                    this.codes.free(this.z);
                    ZStream zStream1113 = this.z;
                    i27 = zStream1113.next_in_index;
                    i28 = zStream1113.avail_in;
                    i26 = this.bitb;
                    i25 = this.bitk;
                    i24 = this.write;
                    i3 = this.read;
                    if (i24 < i3) {
                        i4 = (i3 - i24) - 1;
                    } else {
                        i4 = this.end - i24;
                    }
                    i23 = i4;
                    if (this.last == 0) {
                        this.mode = 0;
                        i29 = 0;
                    } else {
                        this.mode = 7;
                        i29 = 0;
                    }
                    break;
                    break;
                case 7:
                    break;
                case 8:
                    this.bitb = i26;
                    this.bitk = i25;
                    ZStream zStream20 = this.z;
                    zStream20.avail_in = i28;
                    zStream20.total_in += (long) (i27 - zStream20.next_in_index);
                    zStream20.next_in_index = i27;
                    this.write = i24;
                    return inflate_flush(1);
                case BAD /* 9 */:
                    this.bitb = i26;
                    this.bitk = i25;
                    ZStream zStream21 = this.z;
                    zStream21.avail_in = i28;
                    zStream21.total_in += (long) (i27 - zStream21.next_in_index);
                    zStream21.next_in_index = i27;
                    this.write = i24;
                    return inflate_flush(Z_DATA_ERROR);
                default:
                    this.bitb = i26;
                    this.bitk = i25;
                    ZStream zStream22 = this.z;
                    zStream22.avail_in = i28;
                    zStream22.total_in += (long) (i27 - zStream22.next_in_index);
                    zStream22.next_in_index = i27;
                    this.write = i24;
                    return inflate_flush(Z_STREAM_ERROR);
            }
        }
        this.write = i24;
        int iInflate_flush2 = inflate_flush(i29);
        i24 = this.write;
        if (this.read != i24) {
            this.bitb = i26;
            this.bitk = i25;
            ZStream zStream23 = this.z;
            zStream23.avail_in = i28;
            zStream23.total_in += (long) (i27 - zStream23.next_in_index);
            zStream23.next_in_index = i27;
            this.write = i24;
            return inflate_flush(iInflate_flush2);
        }
        this.mode = 8;
        this.bitb = i26;
        this.bitk = i25;
        ZStream zStream24 = this.z;
        zStream24.avail_in = i28;
        zStream24.total_in += (long) (i27 - zStream24.next_in_index);
        zStream24.next_in_index = i27;
        this.write = i24;
        return inflate_flush(1);
    }

    public void reset() {
        if (this.mode == 6) {
            this.codes.free(this.z);
        }
        this.mode = 0;
        this.bitk = 0;
        this.bitb = 0;
        this.write = 0;
        this.read = 0;
        if (this.check) {
            this.z.adler.reset();
        }
    }

    public void set_dictionary(byte[] bArr, int i, int i2) {
        System.arraycopy(bArr, i, this.window, 0, i2);
        this.write = i2;
        this.read = i2;
    }

    public int sync_point() {
        return this.mode == 1 ? 1 : 0;
    }
}
