package com.motorola.buds.core.firmware;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.utils.AndroidResourceReader;
import com.motorola.buds.core.utils.ResourceReader;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.otalib.main.PublicUtilityMethods;
import defpackage.l;
import defpackage.u4;
import defpackage.wa;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import okio.Buffer;
import okio.ByteString;
import okio.FileSystem;
import okio.HashingSink;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareUtils;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FirmwareUtils {
    public static final Json a = JsonKt.a(new u4(14));

    public static double a(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        return Math.rint((d / 1048576.0d) * 100.0d) / 100.0d;
    }

    public static boolean b(long j, String str, String str2) {
        str.getClass();
        String strH = h(String.valueOf(j));
        String str3 = Path.g;
        Path pathA = Path.Companion.a(PublicUtilityMethods.b(null, str, strH), false);
        BudsLogger.a("FirmwareUtils", "checkFirmwareIntegrityMD5: modelName=" + str + ", targetVersion=" + j + ", otaFilePath=" + pathA);
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        if (!jvmSystemFileSystem.i(pathA) || str2 == null || StringsKt.B(str2)) {
            Log.i("FirmwareUtils", "checkFirmwareIntegrityMD5: File doesn't exist or checksum is null");
            return false;
        }
        Source sourceO = jvmSystemFileSystem.O(pathA);
        try {
            HashingSink hashingSink = new HashingSink(Okio.a(), "MD5");
            RealBufferedSource realBufferedSourceC = Okio.c(sourceO);
            try {
                realBufferedSourceC.u1(hashingSink);
                MessageDigest messageDigest = hashingSink.g;
                messageDigest.getClass();
                byte[] bArrDigest = messageDigest.digest();
                bArrDigest.getClass();
                String strE = new ByteString(bArrDigest).e();
                realBufferedSourceC.close();
                sourceO.close();
                boolean zA = Intrinsics.a(strE, str2);
                StringBuilder sbT = l.t("checkFirmwareIntegrityMD5: checksum: ", strE, " reqChecksum: ", str2, " - ");
                sbT.append(zA);
                BudsLogger.a("FirmwareUtils", sbT.toString());
                return zA;
            } catch (Throwable th) {
                realBufferedSourceC.close();
                throw th;
            }
        } catch (Throwable th2) {
            sourceO.close();
            throw th2;
        }
    }

    public static boolean c(Path path, String str) {
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        if (!jvmSystemFileSystem.i(path) || str == null || StringsKt.B(str)) {
            Log.i("FirmwareUtils", "checkFirmwareIntegrity: File doesn't exist or checksum is null");
            return false;
        }
        Source sourceO = jvmSystemFileSystem.O(path);
        try {
            HashingSink hashingSink = new HashingSink(Okio.a(), "SHA-256");
            RealBufferedSource realBufferedSourceC = Okio.c(sourceO);
            try {
                realBufferedSourceC.u1(hashingSink);
                MessageDigest messageDigest = hashingSink.g;
                messageDigest.getClass();
                byte[] bArrDigest = messageDigest.digest();
                bArrDigest.getClass();
                ByteString byteString = new ByteString(bArrDigest);
                realBufferedSourceC.close();
                sourceO.close();
                String string = StringsKt.f0(str).toString();
                boolean z = StringsKt.w(byteString.e(), string, true) || Intrinsics.a(byteString.a(), string);
                BudsLogger.a("FirmwareUtils", "checkFirmwareIntegritySHA256: " + z + ", expectedLength=" + string.length() + ", actualHex=" + byteString.e() + ", actualBase64=" + byteString.a());
                return z;
            } catch (Throwable th) {
                realBufferedSourceC.close();
                throw th;
            }
        } catch (Throwable th2) {
            sourceO.close();
            throw th2;
        }
    }

    public static FirmwareAssetPaths d(ResourceReader resourceReader, FirmwareDevice firmwareDevice) {
        Object obj;
        Object next;
        Object next2;
        List list;
        List list2;
        Object next3;
        resourceReader.getClass();
        firmwareDevice.getClass();
        String str = firmwareDevice.b;
        String str2 = firmwareDevice.d;
        String str3 = firmwareDevice.e;
        int i = firmwareDevice.f;
        StringBuilder sbT = l.t("getAssetPath: modelId='", str, "' internalName='", str2, "' colorId='");
        sbT.append(str3);
        sbT.append("' channelId=");
        sbT.append(i);
        BudsLogger.a("FirmwareUtils", sbT.toString());
        String strA = resourceReader.a("buds_features.json");
        if (strA == null) {
            throw new Exception("Could not read buds_features.json");
        }
        Log.i("FirmwareUtils", "getAssetPath: json length: " + strA.length());
        Json json = a;
        json.getClass();
        FeaturesDevices featuresDevices = (FeaturesDevices) json.a(FeaturesDevices.INSTANCE.serializer(), strA);
        Iterator it = featuresDevices.a.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.w(((FeaturesDeviceVariation) next).b, str2, true));
        FeaturesDeviceVariation featuresDeviceVariation = (FeaturesDeviceVariation) next;
        if (featuresDeviceVariation == null) {
            Iterator it2 = featuresDevices.a.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!StringsKt.w(((FeaturesDeviceVariation) next3).a, str, true));
            featuresDeviceVariation = (FeaturesDeviceVariation) next3;
            if (featuresDeviceVariation == null) {
                throw new Exception(l.l("Device variation not found for modelId: ", str, ", internalName: ", str2));
            }
        }
        String str4 = featuresDeviceVariation.b;
        List list3 = featuresDeviceVariation.c;
        if (list3 == null) {
            throw new Exception(l.j("Firmware list not found for device: ", str4));
        }
        Integer numD0 = StringsKt.d0(str3);
        int iIntValue = numD0 != null ? numD0.intValue() : -1;
        Iterator it3 = list3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            FeaturesFirmwareConfig featuresFirmwareConfig = (FeaturesFirmwareConfig) next2;
            List list4 = featuresFirmwareConfig.d;
            if (list4 != null && list4.contains(Integer.valueOf(i)) && ((list2 = featuresFirmwareConfig.e) == null || list2.contains(Integer.valueOf(iIntValue)))) {
                break;
            }
        }
        FeaturesFirmwareConfig featuresFirmwareConfig2 = (FeaturesFirmwareConfig) next2;
        if (featuresFirmwareConfig2 == null) {
            for (Object obj2 : list3) {
                FeaturesFirmwareConfig featuresFirmwareConfig3 = (FeaturesFirmwareConfig) obj2;
                if (featuresFirmwareConfig3.d == null && ((list = featuresFirmwareConfig3.e) == null || list.contains(Integer.valueOf(iIntValue)))) {
                    obj = obj2;
                    break;
                }
            }
            featuresFirmwareConfig2 = (FeaturesFirmwareConfig) obj;
            if (featuresFirmwareConfig2 == null && (featuresFirmwareConfig2 = (FeaturesFirmwareConfig) CollectionsKt.y(list3)) == null) {
                throw new Exception(wa.e(i, "Firmware config not found for channel: "));
            }
        }
        BudsLogger.a("FirmwareUtils", "getAssetPath: selected firmware config: " + featuresFirmwareConfig2);
        if (StringsKt.B(featuresFirmwareConfig2.a)) {
            throw new Exception(l.j("Firmware asset path is blank for device: ", str4));
        }
        String str5 = featuresDeviceVariation.a;
        String str6 = featuresDeviceVariation.b;
        String str7 = featuresFirmwareConfig2.a;
        String str8 = featuresFirmwareConfig2.f;
        return new FirmwareAssetPaths(str5, str6, str7, str8 == null ? str6 : str8, featuresFirmwareConfig2.e, featuresFirmwareConfig2.d, featuresFirmwareConfig2.b, featuresFirmwareConfig2.c);
    }

    public static FirmwareUpgradeData e(AndroidResourceReader androidResourceReader, FirmwareDevice firmwareDevice) {
        firmwareDevice.getClass();
        try {
            FirmwareAssetPaths firmwareAssetPathsD = d(androidResourceReader, firmwareDevice);
            if (!firmwareAssetPathsD.g) {
                return null;
            }
            String strA = androidResourceReader.a(firmwareAssetPathsD.c + "/upgrade.json");
            if (strA == null) {
                return null;
            }
            Json json = a;
            json.getClass();
            return (FirmwareUpgradeData) json.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean f(AndroidResourceReader androidResourceReader, FirmwareDevice firmwareDevice, Path path) {
        String str;
        Float fC0;
        firmwareDevice.getClass();
        FirmwareAssetPaths firmwareAssetPathsD = d(androidResourceReader, firmwareDevice);
        if (firmwareAssetPathsD.g) {
            Path pathH = path.h("firmware").h(firmwareAssetPathsD.d).h("upgrade.json");
            String strA = androidResourceReader.a(firmwareAssetPathsD.c + "/upgrade.json");
            if (strA != null) {
                Json json = a;
                json.getClass();
                FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) json.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
                FirmwareUpgradeData firmwareUpgradeDataG = g(pathH);
                float fFloatValue = (firmwareUpgradeDataG == null || (str = firmwareUpgradeDataG.a) == null || (fC0 = StringsKt.c0(str)) == null) ? 0.0f : fC0.floatValue();
                Float fC1 = StringsKt.c0(firmwareUpgradeData.a);
                BudsLogger.a("FirmwareUtils", "isOTAFromAssets: " + ((fC1 != null ? fC1.floatValue() : 0.0f) == fFloatValue));
                Float fC2 = StringsKt.c0(firmwareUpgradeData.a);
                if ((fC2 != null ? fC2.floatValue() : 0.0f) == fFloatValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public static FirmwareUpgradeData g(Path path) {
        Throwable th;
        String strR;
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        if (!jvmSystemFileSystem.i(path)) {
            return null;
        }
        try {
            RealBufferedSource realBufferedSourceC = Okio.c(jvmSystemFileSystem.O(path));
            try {
                Buffer buffer = realBufferedSourceC.g;
                buffer.Y0(realBufferedSourceC.f);
                strR = buffer.R();
                try {
                    realBufferedSourceC.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    realBufferedSourceC.close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                }
                th = th3;
                strR = null;
            }
            if (th != null) {
                throw th;
            }
            Json json = a;
            json.getClass();
            return (FirmwareUpgradeData) json.a(FirmwareUpgradeData.INSTANCE.serializer(), strR);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String h(String str) {
        str.getClass();
        return new Regex("[^a-zA-Z0-9._-]").g(str, "");
    }
}
