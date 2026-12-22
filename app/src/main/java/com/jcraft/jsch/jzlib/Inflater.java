package com.jcraft.jsch.jzlib;

/* JADX INFO: loaded from: classes.dex */
final class Inflater extends ZStream {
    private static final int DEF_WBITS = 15;
    private static final int MAX_MEM_LEVEL = 9;
    private static final int MAX_WBITS = 15;
    private static final int Z_BUF_ERROR = -5;
    private static final int Z_DATA_ERROR = -3;
    private static final int Z_ERRNO = -1;
    private static final int Z_FINISH = 4;
    private static final int Z_FULL_FLUSH = 3;
    private static final int Z_MEM_ERROR = -4;
    private static final int Z_NEED_DICT = 2;
    private static final int Z_NO_FLUSH = 0;
    private static final int Z_OK = 0;
    private static final int Z_PARTIAL_FLUSH = 1;
    private static final int Z_STREAM_END = 1;
    private static final int Z_STREAM_ERROR = -2;
    private static final int Z_SYNC_FLUSH = 2;
    private static final int Z_VERSION_ERROR = -6;
    private boolean finished;
    private boolean param_nowrap;
    private int param_w;
    private JZlib.WrapperType param_wrapperType;

    public Inflater() {
        this.param_w = -1;
        this.param_wrapperType = null;
        this.param_nowrap = false;
        this.finished = false;
        init();
    }

    @Override // com.jcraft.jsch.jzlib.ZStream
    public int end() {
        this.finished = true;
        Inflate inflate = this.istate;
        return inflate == null ? Z_STREAM_ERROR : inflate.inflateEnd();
    }

    @Override // com.jcraft.jsch.jzlib.ZStream
    public boolean finished() {
        return this.istate.mode == 12;
    }

    @Override // com.jcraft.jsch.jzlib.ZStream
    public int inflate(int i) {
        Inflate inflate = this.istate;
        if (inflate == null) {
            return Z_STREAM_ERROR;
        }
        int iInflate = inflate.inflate(i);
        if (iInflate == 1) {
            this.finished = true;
        }
        return iInflate;
    }

    public int init() {
        return init(15);
    }

    public void reset() {
        this.finished = false;
        JZlib.WrapperType wrapperType = this.param_wrapperType;
        if (wrapperType != null) {
            init(this.param_w, wrapperType);
        } else {
            init(this.param_w, this.param_nowrap);
        }
    }

    public int setDictionary(byte[] bArr, int i) {
        Inflate inflate = this.istate;
        return inflate == null ? Z_STREAM_ERROR : inflate.inflateSetDictionary(bArr, i);
    }

    public int sync() {
        Inflate inflate = this.istate;
        return inflate == null ? Z_STREAM_ERROR : inflate.inflateSync();
    }

    public int syncPoint() {
        Inflate inflate = this.istate;
        return inflate == null ? Z_STREAM_ERROR : inflate.inflateSyncPoint();
    }

    public Inflater(int i) {
        this(i, false);
    }

    public int init(int i) {
        return init(i, false);
    }

    public Inflater(int i, JZlib.WrapperType wrapperType) throws GZIPException {
        this.param_nowrap = false;
        this.finished = false;
        this.param_w = i;
        this.param_wrapperType = wrapperType;
        int iInit = init(i, wrapperType);
        if (iInit == 0) {
            return;
        }
        throw new GZIPException(iInit + ": " + this.msg);
    }

    public int init(int i, JZlib.WrapperType wrapperType) {
        boolean z;
        if (wrapperType == JZlib.W_NONE) {
            z = true;
        } else {
            if (wrapperType == JZlib.W_GZIP) {
                i += 16;
            } else if (wrapperType == JZlib.W_ANY) {
                i |= 1073741824;
            }
            z = false;
        }
        return init(i, z);
    }

    public Inflater(int i, boolean z) throws GZIPException {
        this.param_wrapperType = null;
        this.finished = false;
        this.param_w = i;
        this.param_nowrap = z;
        int iInit = init(i, z);
        if (iInit == 0) {
            return;
        }
        throw new GZIPException(iInit + ": " + this.msg);
    }

    public int init(int i, boolean z) {
        this.finished = false;
        Inflate inflate = new Inflate(this);
        this.istate = inflate;
        if (z) {
            i = -i;
        }
        return inflate.inflateInit(i);
    }

    public Inflater(JZlib.WrapperType wrapperType) {
        this(15, wrapperType);
    }

    public int init(JZlib.WrapperType wrapperType) {
        return init(15, wrapperType);
    }

    public Inflater(boolean z) {
        this(15, z);
    }

    public int init(boolean z) {
        return init(15, z);
    }
}
