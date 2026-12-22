package com.jcraft.jsch;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class UserAuthNone extends UserAuth {
    protected static final int SSH_MSG_SERVICE_ACCEPT = 6;
    protected static final int SSH_MSG_SERVICE_REQUEST = 5;
    private String methods;

    public String getMethods() {
        return this.methods;
    }

    public void setMethods(String str) {
        this.methods = str;
    }

    @Override // com.jcraft.jsch.UserAuth
    public boolean start(Session session) throws IOException, JSchException {
        super.start(session);
        this.packet.reset();
        this.buf.putByte((byte) 5);
        this.buf.putString(Util.str2byte("ssh-userauth"));
        session.write(this.packet);
        if (session.getLogger().isEnabled(1)) {
            session.getLogger().log(1, "SSH_MSG_SERVICE_REQUEST sent");
        }
        Buffer buffer = session.read(this.buf);
        this.buf = buffer;
        boolean z = buffer.getCommand() == 6;
        if (session.getLogger().isEnabled(1)) {
            session.getLogger().log(1, "SSH_MSG_SERVICE_ACCEPT received");
        }
        if (!z || !session.getConfig("enable_auth_none").equals("yes")) {
            return false;
        }
        byte[] bArrStr2byte = Util.str2byte(this.username);
        this.packet.reset();
        this.buf.putByte((byte) 50);
        this.buf.putString(bArrStr2byte);
        this.buf.putString(Util.str2byte("ssh-connection"));
        this.buf.putString(Util.str2byte("none"));
        session.write(this.packet);
        while (true) {
            Buffer buffer2 = session.read(this.buf);
            this.buf = buffer2;
            int command = buffer2.getCommand() & 255;
            if (command == 52) {
                return true;
            }
            if (command != 53) {
                if (command != 51) {
                    throw new JSchException("USERAUTH fail (" + command + ")");
                }
                this.buf.getInt();
                this.buf.getByte();
                this.buf.getByte();
                byte[] string = this.buf.getString();
                this.buf.getByte();
                setMethods(Util.byte2str(string));
                return false;
            }
            this.buf.getInt();
            this.buf.getByte();
            this.buf.getByte();
            byte[] string2 = this.buf.getString();
            this.buf.getString();
            String strByte2str = Util.byte2str(string2);
            UserInfo userInfo = this.userinfo;
            if (userInfo != null) {
                try {
                    userInfo.showMessage(strByte2str);
                } catch (RuntimeException unused) {
                }
            }
        }
    }
}
