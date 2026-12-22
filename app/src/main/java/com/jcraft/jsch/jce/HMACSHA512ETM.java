package com.jcraft.jsch.jce;

/* JADX INFO: loaded from: classes.dex */
public class HMACSHA512ETM extends HMACSHA512 {
    public HMACSHA512ETM() {
        this.name = "hmac-sha2-512-etm@openssh.com";
        this.etm = true;
    }
}
