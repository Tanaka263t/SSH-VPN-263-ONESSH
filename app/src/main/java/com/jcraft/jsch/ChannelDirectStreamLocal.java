package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public class ChannelDirectStreamLocal extends ChannelDirectTCPIP {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final byte[] _type = Util.str2byte("direct-streamlocal@openssh.com");
    private String socketPath;

    public ChannelDirectStreamLocal() {
        this.type = _type;
        this.lwsize_max = LOCAL_WINDOW_SIZE_MAX;
        this.lwsize = LOCAL_WINDOW_SIZE_MAX;
        this.lmpsize = LOCAL_MAXIMUM_PACKET_SIZE;
    }

    @Override // com.jcraft.jsch.ChannelDirectTCPIP, com.jcraft.jsch.Channel
    public Packet genChannelOpenPacket() {
        String str = this.socketPath;
        if (str == null) {
            this.session.getLogger().log(4, "socketPath must be set");
            throw new RuntimeException("socketPath must be set");
        }
        Buffer buffer = new Buffer(this.session.getBufferMargin() + str.length() + 50);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        buffer.putString(Util.str2byte(this.socketPath));
        buffer.putString(Util.str2byte(this.originator_IP_address));
        buffer.putInt(this.originator_port);
        return packet;
    }

    public String getSocketPath() {
        return this.socketPath;
    }

    public void setSocketPath(String str) {
        this.socketPath = str;
    }
}
