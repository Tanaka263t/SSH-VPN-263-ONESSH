package com.jcraft.jsch;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class JSchAlgoNegoFailException extends JSchException {
    private static final long serialVersionUID = -1;
    private final String algorithmName;
    private final String jschProposal;
    private final String serverProposal;

    public JSchAlgoNegoFailException(int i, String str, String str2) {
        super(failString(i, str, str2));
        this.algorithmName = algorithmNameFromIndex(i);
        this.jschProposal = str;
        this.serverProposal = str2;
    }

    private static String algorithmNameFromIndex(int i) {
        switch (i) {
            case 0:
                return "kex";
            case 1:
                return "server_host_key";
            case 2:
                return "cipher.c2s";
            case 3:
                return "cipher.s2c";
            case 4:
                return "mac.c2s";
            case 5:
                return "mac.s2c";
            case 6:
                return "compression.c2s";
            case 7:
                return "compression.s2c";
            case 8:
                return "lang.c2s";
            case 9:
                return "lang.s2c";
            default:
                return "";
        }
    }

    private static String failString(int i, String str, String str2) {
        Locale locale = Locale.ROOT;
        return "Algorithm negotiation fail: algorithmName=\"" + algorithmNameFromIndex(i) + "\" jschProposal=\"" + str + "\" serverProposal=\"" + str2 + "\"";
    }

    public String getAlgorithmName() {
        return this.algorithmName;
    }

    public String getJSchProposal() {
        return this.jschProposal;
    }

    public String getServerProposal() {
        return this.serverProposal;
    }
}
