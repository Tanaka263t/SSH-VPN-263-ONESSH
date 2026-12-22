package com.jcraft.jsch.jce;

/* JADX INFO: loaded from: classes.dex */
public class HMACMD5ETM extends HMACMD5 {
    public HMACMD5ETM() {
        this.name = "hmac-md5-etm@openssh.com";
        this.etm = true;
    }
}
