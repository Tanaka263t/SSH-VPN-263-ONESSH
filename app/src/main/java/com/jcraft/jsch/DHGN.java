package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
abstract class DHGN extends KeyExchange {
    private static final int SSH_MSG_KEXDH_INIT = 30;
    private static final int SSH_MSG_KEXDH_REPLY = 31;
    byte[] I_C;
    byte[] I_S;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;
    DH dh;
    byte[] e;
    private Packet packet;
    private int state;

    public abstract byte[] G();

    public abstract byte[] P();

    @Override // com.jcraft.jsch.KeyExchange
    public int getState() {
        return this.state;
    }

    @Override // com.jcraft.jsch.KeyExchange
    public void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws JSchException {
        this.V_S = bArr;
        this.V_C = bArr2;
        this.I_S = bArr3;
        this.I_C = bArr4;
        try {
            HASH hash = (HASH) Class.forName(session.getConfig(sha_name())).asSubclass(HASH.class).getDeclaredConstructor(null).newInstance(null);
            this.sha = hash;
            hash.init();
            Buffer buffer = new Buffer();
            this.buf = buffer;
            this.packet = new Packet(buffer);
            try {
                DH dh = (DH) Class.forName(session.getConfig("dh")).asSubclass(DH.class).getDeclaredConstructor(null).newInstance(null);
                this.dh = dh;
                dh.init();
                this.dh.setP(P());
                this.dh.setG(G());
                this.e = this.dh.getE();
                this.packet.reset();
                this.buf.putByte((byte) 30);
                this.buf.putMPInt(this.e);
                if (bArr == null) {
                    return;
                }
                session.write(this.packet);
                if (session.getLogger().isEnabled(1)) {
                    session.getLogger().log(1, "SSH_MSG_KEXDH_INIT sent");
                    session.getLogger().log(1, "expecting SSH_MSG_KEXDH_REPLY");
                }
                this.state = SSH_MSG_KEXDH_REPLY;
            } catch (Exception e) {
                throw new JSchException(e.toString(), e);
            }
        } catch (Exception e2) {
            throw new JSchException(e2.toString(), e2);
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public boolean next(Buffer buffer) {
        if (this.state != SSH_MSG_KEXDH_REPLY) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i = buffer.getByte();
        if (i != SSH_MSG_KEXDH_REPLY) {
            if (this.session.getLogger().isEnabled(3)) {
                this.session.getLogger().log(3, "type: must be SSH_MSG_KEXDH_REPLY " + i);
            }
            return false;
        }
        this.K_S = buffer.getString();
        byte[] mPInt = buffer.getMPInt();
        byte[] string = buffer.getString();
        this.dh.setF(mPInt);
        this.dh.checkRange();
        this.K = encodeAsMPInt(normalize(this.dh.getK()));
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putMPInt(this.e);
        this.buf.putMPInt(mPInt);
        int length = this.buf.getLength();
        byte[] bArr = new byte[length];
        this.buf.getByte(bArr);
        this.sha.update(bArr, 0, length);
        HASH hash = this.sha;
        byte[] bArr2 = this.K;
        hash.update(bArr2, 0, bArr2.length);
        this.H = this.sha.digest();
        byte[] bArr3 = this.K_S;
        int i2 = ((bArr3[0] << 24) & (-16777216)) | ((bArr3[1] << 16) & 16711680) | ((bArr3[2] << 8) & 65280) | (bArr3[3] & 255);
        boolean zVerify = verify(Util.byte2str(bArr3, 4, i2), this.K_S, 4 + i2, string);
        this.state = 0;
        return zVerify;
    }

    public abstract String sha_name();
}
