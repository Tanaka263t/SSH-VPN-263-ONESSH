package com.jcraft.jsch.bc;

import com.jcraft.jsch.KEM;
import java.lang.reflect.Constructor;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.pqc.crypto.ntruprime.SNTRUPrimeKEMExtractor;
import org.bouncycastle.pqc.crypto.ntruprime.SNTRUPrimeKeyGenerationParameters;
import org.bouncycastle.pqc.crypto.ntruprime.SNTRUPrimeKeyPairGenerator;
import org.bouncycastle.pqc.crypto.ntruprime.SNTRUPrimeParameters;
import org.bouncycastle.pqc.crypto.ntruprime.SNTRUPrimePublicKeyParameters;

/* JADX INFO: loaded from: classes.dex */
public class SNTRUP761 implements KEM {
    SNTRUPrimeKEMExtractor extractor;
    SNTRUPrimePublicKeyParameters publicKey;

    public static SNTRUPrimeParameters sntrup761() throws NoSuchMethodException {
        if (SNTRUPrimeParameters.sntrup761.getSessionKeySize() == 256) {
            return SNTRUPrimeParameters.sntrup761;
        }
        Class cls = Integer.TYPE;
        Constructor declaredConstructor = SNTRUPrimeParameters.class.getDeclaredConstructor(String.class, cls, cls, cls, cls, cls, cls, cls, cls);
        declaredConstructor.setAccessible(true);
        return (SNTRUPrimeParameters) declaredConstructor.newInstance("sntrup761", 761, 4591, 286, 1158, 1007, 1158, 1763, 32);
    }

    @Override // com.jcraft.jsch.KEM
    public byte[] decapsulate(byte[] bArr) {
        return this.extractor.extractSecret(bArr);
    }

    @Override // com.jcraft.jsch.KEM
    public byte[] getPublicKey() {
        return this.publicKey.getEncoded();
    }

    @Override // com.jcraft.jsch.KEM
    public void init() {
        SNTRUPrimeKeyPairGenerator sNTRUPrimeKeyPairGenerator = new SNTRUPrimeKeyPairGenerator();
        sNTRUPrimeKeyPairGenerator.init(new SNTRUPrimeKeyGenerationParameters(new SecureRandom(), sntrup761()));
        AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair = sNTRUPrimeKeyPairGenerator.generateKeyPair();
        this.extractor = new SNTRUPrimeKEMExtractor(asymmetricCipherKeyPairGenerateKeyPair.getPrivate());
        this.publicKey = asymmetricCipherKeyPairGenerateKeyPair.getPublic();
    }
}
