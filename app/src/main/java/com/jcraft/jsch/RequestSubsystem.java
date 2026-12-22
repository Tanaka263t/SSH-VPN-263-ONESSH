package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
class RequestSubsystem extends Request {
    private String subsystem = null;

    @Override // com.jcraft.jsch.Request
    public void request(Session session, Channel channel) {
        super.request(session, channel);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 98);
        buffer.putInt(channel.getRecipient());
        buffer.putString(Util.str2byte("subsystem"));
        buffer.putByte(waitForReply() ? (byte) 1 : (byte) 0);
        buffer.putString(Util.str2byte(this.subsystem));
        write(packet);
    }

    public void request(Session session, Channel channel, String str, boolean z) {
        setReply(z);
        this.subsystem = str;
        request(session, channel);
    }
}
