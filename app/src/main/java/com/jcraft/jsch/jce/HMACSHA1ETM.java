package com.jcraft.jsch.jce;

/* JADX INFO: loaded from: classes.dex */
public class HMACSHA1ETM extends HMACSHA1 {
    public HMACSHA1ETM() {
        this.name = "hmac-sha1-etm@openssh.com";
        this.etm = true;
    }
}
