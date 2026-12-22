package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public class JSchSessionDisconnectException extends JSchException {
    private static final long serialVersionUID = -1;
    private final String description;
    private final String languageTag;
    private final int reasonCode;

    public JSchSessionDisconnectException(String str, int i, String str2, String str3) {
        super(str);
        this.reasonCode = i;
        this.description = str2;
        this.languageTag = str3;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLanguageTag() {
        return this.languageTag;
    }

    public int getReasonCode() {
        return this.reasonCode;
    }
}
