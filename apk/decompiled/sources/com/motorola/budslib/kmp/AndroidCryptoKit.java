package com.motorola.budslib.kmp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.handshake.CryptoKit;
import defpackage.e3;
import defpackage.j;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.KeyAgreement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/AndroidCryptoKit;", "Lcom/motorola/budslib/kmp/handshake/CryptoKit;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidCryptoKit implements CryptoKit {
    public static final ECGenParameterSpec a = new ECGenParameterSpec("secp256r1");

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/budslib/kmp/AndroidCryptoKit$Companion;", "", "", "EC_ALGORITHM", "Ljava/lang/String;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public static byte[] c(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        if (bArr.length <= 32) {
            byte[] bArr2 = new byte[32];
            ArraysKt.q(bArr, bArr2, 32 - bArr.length, 0, 0, 12);
            return bArr2;
        }
        if (bArr[0] == 0) {
            return ArraysKt.r(bArr, 1, bArr.length);
        }
        j.x(e3.j("Byte array too large: ", bArr.length, " > 32"));
        return null;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(a);
        PublicKey publicKey = keyPairGenerator.generateKeyPair().getPublic();
        publicKey.getClass();
        ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArr), params));
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, ArraysKt.r(bArr2, 0, 32)), new BigInteger(1, ArraysKt.r(bArr2, 32, 64))), params));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(privateKeyGeneratePrivate);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(keyAgreement.generateSecret());
        bArrDigest.getClass();
        return ArraysKt.r(bArrDigest, 0, 16);
    }

    public final Pair b() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(a);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        privateKey.getClass();
        byte[] byteArray = ((ECPrivateKey) privateKey).getS().toByteArray();
        byteArray.getClass();
        byte[] bArrC = c(byteArray);
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        publicKey.getClass();
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        byte[] byteArray2 = eCPublicKey.getW().getAffineX().toByteArray();
        byteArray2.getClass();
        byte[] bArrC2 = c(byteArray2);
        byte[] byteArray3 = eCPublicKey.getW().getAffineY().toByteArray();
        byteArray3.getClass();
        return new Pair(bArrC, ArraysKt.L(bArrC2, c(byteArray3)));
    }
}
