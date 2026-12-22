package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
abstract class DHECN extends KeyExchange {
    private static final int SSH_MSG_KEX_ECDH_INIT = 30;
    private static final int SSH_MSG_KEX_ECDH_REPLY = 31;
    byte[] I_C;
    byte[] I_S;
    byte[] Q_C;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;
    byte[] e;
    private ECDH ecdh;
    protected int key_size;
    private Packet packet;
    protected String sha_name;
    private int state;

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
            HASH hash = (HASH) Class.forName(session.getConfig(this.sha_name)).asSubclass(HASH.class).getDeclaredConstructor(null).newInstance(null);
            this.sha = hash;
            hash.init();
            Buffer buffer = new Buffer();
            this.buf = buffer;
            Packet packet = new Packet(buffer);
            this.packet = packet;
            packet.reset();
            this.buf.putByte((byte) 30);
            try {
                ECDH ecdh = (ECDH) Class.forName(session.getConfig("ecdh-sha2-nistp")).asSubclass(ECDH.class).getDeclaredConstructor(null).newInstance(null);
                this.ecdh = ecdh;
                ecdh.init(this.key_size);
                byte[] q = this.ecdh.getQ();
                this.Q_C = q;
                this.buf.putString(q);
                if (bArr == null) {
                    return;
                }
                session.write(this.packet);
                if (session.getLogger().isEnabled(1)) {
                    session.getLogger().log(1, "SSH_MSG_KEX_ECDH_INIT sent");
                    session.getLogger().log(1, "expecting SSH_MSG_KEX_ECDH_REPLY");
                }
                this.state = SSH_MSG_KEX_ECDH_REPLY;
            } catch (Exception e) {
                throw new JSchException(e.toString(), e);
            }
        } catch (Exception e2) {
            throw new JSchException(e2.toString(), e2);
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public boolean next(Buffer buffer) {
        if (this.state != SSH_MSG_KEX_ECDH_REPLY) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i = buffer.getByte();
        if (i != SSH_MSG_KEX_ECDH_REPLY) {
            if (this.session.getLogger().isEnabled(3)) {
                this.session.getLogger().log(3, "type: must be SSH_MSG_KEX_ECDH_REPLY " + i);
            }
            return false;
        }
        this.K_S = buffer.getString();
        byte[] string = buffer.getString();
        byte[][] bArrFromPoint = KeyPairECDSA.fromPoint(string);
        if (!this.ecdh.validate(bArrFromPoint[0], bArrFromPoint[1])) {
            return false;
        }
        this.K = encodeAsMPInt(normalize(this.ecdh.getSecret(bArrFromPoint[0], bArrFromPoint[1])));
        byte[] string2 = buffer.getString();
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putString(this.Q_C);
        this.buf.putString(string);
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
        boolean zVerify = verify(Util.byte2str(bArr3, 4, i2), this.K_S, 4 + i2, string2);
        this.state = 0;
        return zVerify;
    }
}
