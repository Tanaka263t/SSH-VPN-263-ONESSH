package com.jcraft.jsch;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class LocalIdentityRepository implements IdentityRepository {
    private static final String name = "Local Identity Repository";
    private Vector<Identity> identities = new Vector<>();
    private JSch.InstanceLogger instLogger;

    public LocalIdentityRepository(JSch.InstanceLogger instanceLogger) {
        this.instLogger = instanceLogger;
    }

    private void removeDupulicates() {
        Vector vector = new Vector();
        int size = this.identities.size();
        if (size == 0) {
            return;
        }
        for (int i = 0; i < size; i++) {
            Identity identityElementAt = this.identities.elementAt(i);
            byte[] publicKeyBlob = identityElementAt.getPublicKeyBlob();
            if (publicKeyBlob != null) {
                for (int i2 = i + 1; i2 < size; i2++) {
                    Identity identityElementAt2 = this.identities.elementAt(i2);
                    byte[] publicKeyBlob2 = identityElementAt2.getPublicKeyBlob();
                    if (publicKeyBlob2 != null && Util.array_equals(publicKeyBlob, publicKeyBlob2) && identityElementAt.isEncrypted() == identityElementAt2.isEncrypted()) {
                        vector.addElement(publicKeyBlob);
                        break;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < vector.size(); i3++) {
            remove((byte[]) vector.elementAt(i3));
        }
    }

    public synchronized void add(Identity identity) {
        if (!this.identities.contains(identity)) {
            byte[] publicKeyBlob = identity.getPublicKeyBlob();
            if (publicKeyBlob == null) {
                this.identities.addElement(identity);
                return;
            }
            for (int i = 0; i < this.identities.size(); i++) {
                byte[] publicKeyBlob2 = this.identities.elementAt(i).getPublicKeyBlob();
                if (publicKeyBlob2 != null && Util.array_equals(publicKeyBlob, publicKeyBlob2)) {
                    if (identity.isEncrypted() || !this.identities.elementAt(i).isEncrypted()) {
                        return;
                    } else {
                        remove(publicKeyBlob2);
                    }
                }
            }
            this.identities.addElement(identity);
        }
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized Vector<Identity> getIdentities() {
        Vector<Identity> vector;
        removeDupulicates();
        vector = new Vector<>();
        for (int i = 0; i < this.identities.size(); i++) {
            vector.addElement(this.identities.elementAt(i));
        }
        return vector;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public String getName() {
        return name;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public int getStatus() {
        return 2;
    }

    public synchronized void remove(Identity identity) {
        try {
            if (this.identities.contains(identity)) {
                this.identities.removeElement(identity);
                identity.clear();
            } else {
                remove(identity.getPublicKeyBlob());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized void removeAll() {
        for (int i = 0; i < this.identities.size(); i++) {
            try {
                this.identities.elementAt(i).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.identities.removeAllElements();
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized boolean add(byte[] bArr) {
        try {
            add(IdentityFile.newInstance("from remote:", bArr, null, this.instLogger));
        } catch (JSchException unused) {
            return false;
        }
        return true;
    }

    @Override // com.jcraft.jsch.IdentityRepository
    public synchronized boolean remove(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (int i = 0; i < this.identities.size(); i++) {
            Identity identityElementAt = this.identities.elementAt(i);
            byte[] publicKeyBlob = identityElementAt.getPublicKeyBlob();
            if (publicKeyBlob != null && Util.array_equals(bArr, publicKeyBlob)) {
                this.identities.removeElement(identityElementAt);
                identityElementAt.clear();
                return true;
            }
        }
        return false;
    }
}
