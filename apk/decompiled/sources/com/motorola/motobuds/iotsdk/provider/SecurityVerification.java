package com.motorola.motobuds.iotsdk.provider;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import defpackage.xb;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/iotsdk/provider/SecurityVerification;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SecurityVerification {
    public static final Set a = ArraysKt.Z(new String[]{"com.motorola.mobiledesktop", "com.moto.smartconnect"});
    public static final Set b = ArraysKt.Z(new String[]{"9D6EAE941E0746DBBA295D3B5551718DC6B5ADBB553B3268ACFC2DF6191AC3B6", "C463FA2A0351086DD6328D9DAF6218146EE1651521C1CB6B4C538F85EEEC7A3C", "AB92681535F44B602A9E7A383A55B1D678225B19DC1039EB3DC4B9B87711D5A6", "BE8804A55E9045A580D204979F6EFB15C058731AA1021B78C046FEAB8AE76A26"});
    public static volatile String c;

    public static String a(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        return ArraysKt.J(bArrDigest, "", new xb(7), 30);
    }

    public static String b(Context context) {
        String str = c;
        if (str != null) {
            return str;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728);
            packageInfo.getClass();
            byte[] bArr = (byte[]) CollectionsKt.y(c(packageInfo));
            if (bArr == null) {
                return null;
            }
            String strA = a(bArr);
            c = strA;
            return strA;
        } catch (Exception e) {
            Log.e("SecurityVerification", "Error retrieving own app signature hash: " + e.getMessage(), e);
            return null;
        }
    }

    public static List c(PackageInfo packageInfo) {
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo != null) {
            Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            if (apkContentsSigners != null) {
                ArrayList arrayList = new ArrayList(apkContentsSigners.length);
                for (Signature signature : apkContentsSigners) {
                    arrayList.add(signature.toByteArray());
                }
                return arrayList;
            }
        }
        return EmptyList.f;
    }

    public static boolean d(PackageManager packageManager, String str, Context context) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            packageInfo.getClass();
            List listC = c(packageInfo);
            if (listC.isEmpty()) {
                Log.w("SecurityVerification", "No signing certificates found for ".concat(str));
                return false;
            }
            String strB = b(context);
            if (!listC.isEmpty()) {
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    String strA = a((byte[]) it.next());
                    if (b.contains(strA)) {
                        return true;
                    }
                    if (strB != null && strA.equalsIgnoreCase(strB)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SecurityVerification", "Package not found: " + str + ": " + e.getMessage());
        } catch (Exception e2) {
            Log.e("SecurityVerification", l.l("Error validating signature for ", str, ": ", e2.getMessage()), e2);
        }
    }
}
