package com.jcraft.jsch;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class UserAuthPublicKey extends UserAuth {
    private boolean _start(Session session, List<Identity> list, List<String> list2, List<String> list3) throws IOException, JSchException {
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList arrayList3;
        int command;
        int i;
        ArrayList arrayList4;
        Iterator<Identity> it;
        list3 = list3;
        boolean z2 = false;
        if (session.auth_failures >= session.max_auth_tries) {
            return false;
        }
        boolean zEquals = session.getConfig("enable_pubkey_auth_query").equals("yes");
        boolean zEquals2 = session.getConfig("try_additional_pubkey_algorithms").equals("yes");
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (String str : list2) {
            if (str.equals("ssh-rsa") || str.equals("rsa-sha2-256") || str.equals("rsa-sha2-512") || str.equals("ssh-rsa-sha224@ssh.com") || str.equals("ssh-rsa-sha256@ssh.com") || str.equals("ssh-rsa-sha384@ssh.com") || str.equals("ssh-rsa-sha512@ssh.com")) {
                arrayList5.add(str);
            } else {
                arrayList6.add(str);
            }
        }
        byte[] bArrStr2byte = Util.str2byte(this.username);
        Iterator<Identity> it2 = list.iterator();
        while (it2.hasNext()) {
            Identity next = it2.next();
            if (session.auth_failures >= session.max_auth_tries) {
                return z2;
            }
            decryptKey(session, next);
            String algName = next.getAlgName();
            if (algName.equals("ssh-rsa")) {
                arrayList = new ArrayList(arrayList5);
            } else if (arrayList6.contains(algName)) {
                arrayList = new ArrayList(1);
                arrayList.add(algName);
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                z = zEquals;
                arrayList5 = arrayList5;
                arrayList2 = arrayList6;
                bArr = bArrStr2byte;
                it2 = it2;
                if (session.getLogger().isEnabled(0)) {
                    session.getLogger().log(0, algName + " cannot be used as public key type for identity " + next.getName());
                }
                z2 = false;
                zEquals = z;
                bArrStr2byte = bArr;
                arrayList5 = arrayList5;
                arrayList6 = arrayList2;
                it2 = it2;
            } else {
                while (true) {
                    if (arrayList.isEmpty() || session.auth_failures >= session.max_auth_tries) {
                        arrayList5 = arrayList5;
                        arrayList2 = arrayList6;
                        it2 = it2;
                        list3 = list3;
                        zEquals = zEquals;
                        bArrStr2byte = bArrStr2byte;
                    } else {
                        byte[] publicKeyBlob = next.getPublicKeyBlob();
                        if (publicKeyBlob == null || !zEquals) {
                            z = zEquals;
                            arrayList5 = arrayList5;
                            arrayList2 = arrayList6;
                            it2 = it2;
                            arrayList3 = null;
                        } else {
                            Iterator it3 = arrayList.iterator();
                            int i2 = 51;
                            while (true) {
                                if (!it3.hasNext()) {
                                    z = zEquals;
                                    arrayList2 = arrayList6;
                                    it2 = it2;
                                    command = i2;
                                    i = 60;
                                    arrayList3 = null;
                                    break;
                                }
                                String str2 = (String) it3.next();
                                it3.remove();
                                if (list3.contains(str2)) {
                                    z = zEquals;
                                    if (!(next instanceof AgentIdentity)) {
                                        if (session.getLogger().isEnabled(0)) {
                                            session.getLogger().log(0, str2 + " not available for identity " + next.getName());
                                        }
                                        zEquals = z;
                                    }
                                } else {
                                    z = zEquals;
                                }
                                this.packet.reset();
                                this.buf.putByte((byte) 50);
                                this.buf.putString(bArrStr2byte);
                                this.buf.putString(Util.str2byte("ssh-connection"));
                                this.buf.putString(Util.str2byte("publickey"));
                                this.buf.putByte((byte) 0);
                                this.buf.putString(Util.str2byte(str2));
                                this.buf.putString(publicKeyBlob);
                                session.write(this.packet);
                                while (true) {
                                    Buffer buffer = session.read(this.buf);
                                    this.buf = buffer;
                                    command = buffer.getCommand() & 255;
                                    if (command == 60) {
                                        arrayList2 = arrayList6;
                                        if (session.getLogger().isEnabled(0)) {
                                            session.getLogger().log(0, str2 + " preauth success");
                                        }
                                        arrayList3 = new ArrayList(1);
                                        arrayList3.add(str2);
                                        i = 60;
                                        break;
                                    }
                                    arrayList4 = arrayList6;
                                    it = it2;
                                    if (command == 51) {
                                        if (!session.getLogger().isEnabled(0)) {
                                            break;
                                        }
                                        session.getLogger().log(0, str2 + " preauth failure");
                                        break;
                                    }
                                    if (command != 53) {
                                        if (!session.getLogger().isEnabled(0)) {
                                            break;
                                        }
                                        session.getLogger().log(0, str2 + " preauth failure command (" + command + ")");
                                        break;
                                    }
                                    this.buf.getInt();
                                    this.buf.getByte();
                                    this.buf.getByte();
                                    byte[] string = this.buf.getString();
                                    this.buf.getString();
                                    String strByte2str = Util.byte2str(string);
                                    UserInfo userInfo = this.userinfo;
                                    if (userInfo != null) {
                                        userInfo.showMessage(strByte2str);
                                    }
                                    arrayList6 = arrayList4;
                                    it2 = it;
                                }
                                i2 = command;
                                zEquals = z;
                                arrayList6 = arrayList4;
                                it2 = it;
                            }
                            if (command != i) {
                            }
                            zEquals = z;
                        }
                        if (!next.isEncrypted()) {
                            if (publicKeyBlob == null) {
                                publicKeyBlob = next.getPublicKeyBlob();
                            }
                            if (publicKeyBlob != null) {
                                if (arrayList3 == null) {
                                    arrayList3 = arrayList;
                                }
                                if (!arrayList3.isEmpty()) {
                                    Iterator it4 = arrayList3.iterator();
                                    while (true) {
                                        if (!it4.hasNext() || session.auth_failures >= session.max_auth_tries) {
                                            list3 = list3;
                                            zEquals = z;
                                            bArrStr2byte = bArrStr2byte;
                                            arrayList5 = arrayList5;
                                            arrayList6 = arrayList2;
                                            it2 = it2;
                                        } else {
                                            String str3 = (String) it4.next();
                                            it4.remove();
                                            if (!list3.contains(str3) || (next instanceof AgentIdentity)) {
                                                this.packet.reset();
                                                this.buf.putByte((byte) 50);
                                                this.buf.putString(bArrStr2byte);
                                                this.buf.putString(Util.str2byte("ssh-connection"));
                                                this.buf.putString(Util.str2byte("publickey"));
                                                this.buf.putByte((byte) 1);
                                                this.buf.putString(Util.str2byte(str3));
                                                this.buf.putString(publicKeyBlob);
                                                byte[] sessionId = session.getSessionId();
                                                int length = sessionId.length;
                                                int i3 = length + 4;
                                                Iterator it5 = it4;
                                                byte[] bArr2 = new byte[(this.buf.index + i3) - 5];
                                                bArr2[0] = (byte) (length >>> 24);
                                                bArr2[1] = (byte) (length >>> 16);
                                                bArr2[2] = (byte) (length >>> 8);
                                                bArr = bArrStr2byte;
                                                bArr2[3] = (byte) length;
                                                System.arraycopy(sessionId, 0, bArr2, 4, length);
                                                Buffer buffer2 = this.buf;
                                                System.arraycopy(buffer2.buffer, 5, bArr2, i3, buffer2.index - 5);
                                                byte[] signature = next.getSignature(bArr2, str3);
                                                if (signature != null) {
                                                    this.buf.putString(signature);
                                                    session.write(this.packet);
                                                    while (true) {
                                                        Buffer buffer3 = session.read(this.buf);
                                                        this.buf = buffer3;
                                                        int command2 = buffer3.getCommand() & 255;
                                                        if (command2 == 52) {
                                                            if (!session.getLogger().isEnabled(0)) {
                                                                return true;
                                                            }
                                                            session.getLogger().log(0, str3 + " auth success");
                                                            return true;
                                                        }
                                                        if (command2 != 53) {
                                                            if (command2 != 51) {
                                                                if (!session.getLogger().isEnabled(0)) {
                                                                    break;
                                                                }
                                                                session.getLogger().log(0, str3 + " auth failure command (" + command2 + ")");
                                                                break;
                                                            }
                                                            this.buf.getInt();
                                                            this.buf.getByte();
                                                            this.buf.getByte();
                                                            byte[] string2 = this.buf.getString();
                                                            if (this.buf.getByte() != 0) {
                                                                throw new JSchPartialAuthException(Util.byte2str(string2));
                                                            }
                                                            session.auth_failures++;
                                                            if (session.getLogger().isEnabled(0)) {
                                                                session.getLogger().log(0, str3 + " auth failure");
                                                            }
                                                            if (session.auth_failures < session.max_auth_tries) {
                                                                if (!zEquals2) {
                                                                    z2 = false;
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                            return false;
                                                        }
                                                        this.buf.getInt();
                                                        this.buf.getByte();
                                                        this.buf.getByte();
                                                        byte[] string3 = this.buf.getString();
                                                        this.buf.getString();
                                                        String strByte2str2 = Util.byte2str(string3);
                                                        UserInfo userInfo2 = this.userinfo;
                                                        if (userInfo2 != null) {
                                                            userInfo2.showMessage(strByte2str2);
                                                        }
                                                    }
                                                } else if (session.getLogger().isEnabled(0)) {
                                                    session.getLogger().log(0, str3 + " signature failure");
                                                }
                                                list3 = list3;
                                                it4 = it5;
                                                bArrStr2byte = bArr;
                                            } else if (session.getLogger().isEnabled(0)) {
                                                session.getLogger().log(0, str3 + " not available for identity " + next.getName());
                                            }
                                        }
                                    }
                                    zEquals = z;
                                    bArrStr2byte = bArr;
                                    arrayList5 = arrayList5;
                                    arrayList6 = arrayList2;
                                    it2 = it2;
                                }
                            }
                        }
                        zEquals = z;
                    }
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList2;
                    it2 = it2;
                    z2 = false;
                }
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a */
    private void decryptKey(Session session, Identity identity) throws JSchException {
        byte[] bArr;
        byte[] bArrStr2byte;
        int i = 5;
        do {
            bArr = null;
            if (!identity.isEncrypted()) {
                bArrStr2byte = null;
            } else {
                if (this.userinfo == null) {
                    throw new JSchException("USERAUTH fail");
                }
                if (identity.isEncrypted()) {
                    if (!this.userinfo.promptPassphrase("Passphrase for " + identity.getName())) {
                        throw new JSchAuthCancelException("publickey");
                    }
                }
                String passphrase = this.userinfo.getPassphrase();
                if (passphrase != null) {
                    bArrStr2byte = Util.str2byte(passphrase);
                } else {
                    bArrStr2byte = null;
                }
            }
            if (!(identity.isEncrypted() && bArrStr2byte == null) && identity.setPassphrase(bArrStr2byte)) {
                if (bArrStr2byte != null && (session.getIdentityRepository() instanceof IdentityRepositoryWrapper)) {
                    ((IdentityRepositoryWrapper) session.getIdentityRepository()).check();
                }
                bArr = bArrStr2byte;
                break;
            }
            Util.bzero(bArrStr2byte);
            i--;
        } while (i != 0);
        Util.bzero(bArr);
    }

    @Override // com.jcraft.jsch.UserAuth
    public boolean start(Session session) {
        super.start(session);
        Vector<Identity> identities = session.getIdentityRepository().getIdentities();
        synchronized (identities) {
            try {
                if (identities.size() <= 0) {
                    return false;
                }
                String config = session.getConfig("PubkeyAcceptedAlgorithms");
                if (session.getLogger().isEnabled(0)) {
                    session.getLogger().log(0, "PubkeyAcceptedAlgorithms = " + config);
                }
                String[] unavailableSignatures = session.getUnavailableSignatures();
                List<String> listEmptyList = (unavailableSignatures == null || unavailableSignatures.length <= 0) ? Collections.emptyList() : Arrays.asList(unavailableSignatures);
                if (!listEmptyList.isEmpty() && session.getLogger().isEnabled(0)) {
                    session.getLogger().log(0, "Signature algorithms unavailable for non-agent identities = " + listEmptyList);
                }
                List<String> listAsList = Arrays.asList(Util.split(config, ","));
                if (listAsList.isEmpty()) {
                    return false;
                }
                String[] serverSigAlgs = session.getServerSigAlgs();
                if (serverSigAlgs != null && serverSigAlgs.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listAsList) {
                        int length = serverSigAlgs.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                arrayList2.add(str);
                                break;
                            }
                            if (str.equals(serverSigAlgs[i])) {
                                arrayList.add(str);
                                break;
                            }
                            i++;
                        }
                    }
                    if (!arrayList.isEmpty() && session.getLogger().isEnabled(0)) {
                        session.getLogger().log(0, "PubkeyAcceptedAlgorithms in server-sig-algs = " + arrayList);
                    }
                    if (!arrayList2.isEmpty() && session.getLogger().isEnabled(0)) {
                        session.getLogger().log(0, "PubkeyAcceptedAlgorithms not in server-sig-algs = " + arrayList2);
                    }
                    if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                        if (_start(session, identities, arrayList, listEmptyList)) {
                            return true;
                        }
                        return _start(session, identities, arrayList2, listEmptyList);
                    }
                } else if (session.getLogger().isEnabled(0)) {
                    session.getLogger().log(0, "No server-sig-algs found, using PubkeyAcceptedAlgorithms = " + listAsList);
                }
                return _start(session, identities, listAsList, listEmptyList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
