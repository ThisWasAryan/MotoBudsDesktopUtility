package com.motorola.otalib;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.AndroidDB$getDescription$1;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.data.db.DatabaseDriverFactory;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.PublicUtilityMethods;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.CheckUpdateHandler;
import com.motorola.otalib.main.checkUpdate.DevicePollingInfo;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidBackgroundDownloader;
import com.motorola.otalib.platform.AndroidFileSystem;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.AndroidNetworkClient;
import com.motorola.otalib.platform.AndroidNetworkMonitor;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.OtaContext;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.aa;
import defpackage.e3;
import defpackage.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.datetime.Clock;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/OTALibrary;", "", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OTALibrary {
    public static final Set h = ArraysKt.Z(new String[]{"primaryKey", "accsSerialNumber", "sourceSha1", "internalName", "manufacturer", "colorId", "modelId", "product", "contextKey", "mccmnc", "mccmnc2", "imei", "imei2", "triggeredBy", "carrier", "provisionedTime", "apkPackageName", "apkVersion", "otaLibVersion", "mobileModel", "userLanguage"});
    public final AndroidKeyValueStorage a;
    public final AndroidDB b;
    public final AndroidNetworkMonitor c;
    public final ContextScope d;
    public final Json e = JsonKt.a(new aa(20));
    public final LibCussm f;
    public final CheckUpdateHandler g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/OTALibrary$Companion;", "", "", "", "CHECK_REQUEST_STRING_FIELDS", "Ljava/util/Set;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public OTALibrary(OtaContext otaContext, AndroidKeyValueStorage androidKeyValueStorage, DatabaseDriverFactory databaseDriverFactory, AndroidDB androidDB, AndroidNetworkMonitor androidNetworkMonitor, AndroidNetworkClient androidNetworkClient, AndroidFileSystem androidFileSystem, ContextScope contextScope) {
        this.a = androidKeyValueStorage;
        this.b = androidDB;
        this.c = androidNetworkMonitor;
        this.d = contextScope;
        if (PlatformActualsKt.b == null) {
            PlatformActualsKt.b = new AndroidBackgroundDownloader(otaContext.a);
        }
        LibCussm libCussm = new LibCussm(otaContext, androidKeyValueStorage, androidDB, androidNetworkMonitor, androidNetworkClient, androidFileSystem, contextScope);
        this.f = libCussm;
        this.g = new CheckUpdateHandler(androidNetworkClient, androidKeyValueStorage, libCussm, androidDB);
    }

    public static final CheckRequestObj a(OTALibrary oTALibrary, String str) {
        Json json = oTALibrary.e;
        Object objC = json.c(str);
        if (!(objC instanceof JsonObject)) {
            return (CheckRequestObj) json.a(CheckRequestObj.INSTANCE.serializer(), str);
        }
        Map map = (Map) objC;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            String strI = (String) entry.getKey();
            if (StringsKt.S(strI, "_", false)) {
                strI = StringsKt.I(strI, "_");
            }
            linkedHashMap.put(strI, entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getKey();
            Object objB = (JsonElement) entry2.getValue();
            if (h.contains(str2) && (objB instanceof JsonPrimitive)) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) objB;
                if (!jsonPrimitive.getF()) {
                    objB = JsonElementKt.b(jsonPrimitive.getH());
                }
            }
            linkedHashMap2.put(key, objB);
        }
        KSerializer<CheckRequestObj> kSerializerSerializer = CheckRequestObj.INSTANCE.serializer();
        JsonObject jsonObject = new JsonObject(linkedHashMap2);
        kSerializerSerializer.getClass();
        return (CheckRequestObj) TreeJsonDecoderKt.a(json, jsonObject, kSerializerSerializer);
    }

    public static final void b(OTALibrary oTALibrary, String str, String str2, String str3) {
        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
        installStatusInfo.z(302);
        installStatusInfo.A(str3);
        installStatusInfo.y(PublicUtilityMethods.OtaState.IDLE);
        if (str2 != null && !StringsKt.B(str2)) {
            installStatusInfo.s(str2);
        }
        OTALibraryDelegate oTALibraryDelegate = oTALibrary.f.h;
        if (oTALibraryDelegate != null) {
            oTALibraryDelegate.b(str, installStatusInfo.toString(), false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x016b  */
    public static final boolean c(OTALibrary oTALibrary, CheckRequestObj checkRequestObj) throws Throwable {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        long jLongValue;
        AndroidKeyValueStorage androidKeyValueStorage = oTALibrary.a;
        LibCussm libCussm = oTALibrary.f;
        String contextKey = checkRequestObj.getContextKey();
        String strX = checkRequestObj.x();
        if (oTALibrary.c.a()) {
            if (checkRequestObj.D().equalsIgnoreCase("polling") && checkRequestObj.getIsProductionDevice()) {
                String accsSerialNumber = checkRequestObj.getAccsSerialNumber();
                String contextKey2 = checkRequestObj.getContextKey();
                DevicePollingInfo.INSTANCE.getClass();
                long mLastPollingInfo = DevicePollingInfo.Companion.a(androidKeyValueStorage, accsSerialNumber, contextKey2).getMLastPollingInfo();
                long jA = Clock.System.a().a();
                if (mLastPollingInfo > 0 && jA - mLastPollingInfo < 86400000 && !checkRequestObj.getForceDownload()) {
                    OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b(e()), "Polling request rejected: 24-hour interval constraint violated");
                    libCussm.l(strX, 311, "Early polling attempt");
                    return false;
                }
            }
            if (!StringsKt.B(strX)) {
                libCussm.getClass();
                AndroidDB androidDB = libCussm.c;
                boolean zQ = libCussm.q(strX);
                AndroidKeyValueStorage androidKeyValueStorage2 = libCussm.b;
                if (zQ) {
                    String strP = libCussm.p(strX);
                    UpdateSessionInfo.INSTANCE.getClass();
                    CheckRequestObj checkRequestObj2 = UpdateSessionInfo.Companion.b(androidKeyValueStorage2, strX).getCheckRequestObj();
                    String strA = checkRequestObj2 != null ? checkRequestObj2.A() : null;
                    if (strA == null) {
                        strA = "";
                    }
                    ApplicationEnv.PackageState packageStateO = libCussm.o(strX);
                    String strA2 = checkRequestObj.A();
                    String sourceSha1 = checkRequestObj.getSourceSha1();
                    String string = sourceSha1 != null ? StringsKt.f0(sourceSha1).toString() : null;
                    String str = string != null ? string : "";
                    ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.n;
                    if ((packageStateO == packageState || packageStateO == ApplicationEnv.PackageState.l || packageStateO == ApplicationEnv.PackageState.m) && !StringsKt.B(strP)) {
                        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
                        if (StringsKt.e0(strP) != null) {
                            j = 0;
                            installStatusInfo.x(checkRequestObj.getSourceVersion());
                            Long lE0 = StringsKt.e0(strP);
                            if (lE0 != null) {
                                installStatusInfo.C(lE0.longValue());
                            }
                        } else {
                            j = 0;
                            installStatusInfo.w(checkRequestObj.getSourceSha1());
                            installStatusInfo.B(strP);
                        }
                        installStatusInfo.s(checkRequestObj.getAccsSerialNumber());
                        installStatusInfo.y(PublicUtilityMethods.OtaState.Result);
                        Long lE1 = StringsKt.e0(strP);
                        boolean z4 = !StringsKt.B(str) && strP.equalsIgnoreCase(str);
                        if (strP.equals(strA2) || z4) {
                            z = true;
                        } else {
                            if (lE1 != null) {
                                if (lE1.longValue() == checkRequestObj.getSourceVersion()) {
                                    z = true;
                                }
                            }
                            z = false;
                        }
                        boolean z5 = strA.equals(strA2) || (!StringsKt.B(str) && strA.equalsIgnoreCase(str));
                        if (z) {
                            installStatusInfo.z(200);
                        } else if ((packageStateO != packageState && packageStateO != ApplicationEnv.PackageState.l && packageStateO != ApplicationEnv.PackageState.m) || z5 || z) {
                            if ((packageStateO == packageState || packageStateO == ApplicationEnv.PackageState.l || packageStateO == ApplicationEnv.PackageState.m) && z5) {
                                installStatusInfo.t(false);
                                installStatusInfo.z(312);
                                installStatusInfo.A("Device booted from source. Expected " + strP + ", but is still " + strA2);
                                installStatusInfo.v(PublicUtilityMethods.STATUS_CODE.ERROR_BOOTED_FROM_SRC);
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                if (installStatusInfo.getStatusCode() == 200) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                libCussm.t(checkRequestObj.getContextKey(), installStatusInfo.toString(), z3);
                            }
                        } else {
                            installStatusInfo.t(false);
                            installStatusInfo.z(301);
                            installStatusInfo.A("Target info " + strP + " is not matching with source info " + strA2);
                            installStatusInfo.v(PublicUtilityMethods.STATUS_CODE.ERROR_VERSION_MISMATCH);
                        }
                        z2 = true;
                        if (z2) {
                            if (installStatusInfo.getStatusCode() == 200) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            libCussm.t(checkRequestObj.getContextKey(), installStatusInfo.toString(), z3);
                        }
                    } else {
                        j = 0;
                        z2 = false;
                    }
                    if (!z2) {
                        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, strX);
                        updateSessionInfoB.m(checkRequestObj);
                        UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX, updateSessionInfoB, true);
                        if (!((libCussm.o(strX) == ApplicationEnv.PackageState.h) && checkRequestObj.getForceDownload())) {
                            libCussm.o.remove(strX);
                            AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(strX);
                            if (androidDB$getDescription$1A != null) {
                                libCussm.s(strX, androidDB$getDescription$1A);
                            }
                        }
                        UpdateSessionInfo updateSessionInfoB2 = UpdateSessionInfo.Companion.b(androidKeyValueStorage2, strX);
                        AndroidDB$getDescription$1 androidDB$getDescription$1A2 = androidDB.a(strX);
                        if (androidDB$getDescription$1A2 != null) {
                            long jA2 = Clock.System.a().a();
                            if (updateSessionInfoB2.getLastHealthCheck() > j) {
                                jLongValue = updateSessionInfoB2.getLastHealthCheck();
                            } else {
                                Long l = androidDB$getDescription$1A2.a.a;
                                jLongValue = ((long) (l != null ? (int) l.longValue() : 0)) * 1000;
                            }
                            if (jLongValue > j && 604800000 + jLongValue <= jA2) {
                                androidDB.f(strX, androidDB$getDescription$1A2.getState(), true, "PreInstallHealthCheck", "PreInstallHealthCheck", updateSessionInfoB2.toString());
                                updateSessionInfoB2.p(jA2);
                                UpdateSessionInfo.Companion.c(androidKeyValueStorage2, strX, updateSessionInfoB2, true);
                            } else if (updateSessionInfoB2.getLastHealthCheck() == j) {
                                if (jLongValue > j) {
                                    jA2 = jLongValue;
                                }
                                updateSessionInfoB2.p(jA2);
                                UpdateSessionInfo.Companion.c(androidKeyValueStorage2, strX, updateSessionInfoB2, true);
                            }
                            libCussm.u();
                        }
                        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(e()), l.k("Duplicate check request while busy for ", strX, "; running state machine instead"));
                        libCussm.u();
                        return false;
                    }
                }
            }
            if (!StringsKt.B(strX)) {
                UpdateSessionInfo.INSTANCE.getClass();
                if (androidKeyValueStorage.b("otalib.session.".concat(strX)).length() > 0) {
                    ApplicationEnv.PackageState packageStateO2 = libCussm.o(strX);
                    if (packageStateO2 != ApplicationEnv.PackageState.f && packageStateO2 != ApplicationEnv.PackageState.o) {
                        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(e()), l.k("Session already running for ", strX, "; running state machine"));
                        libCussm.u();
                        return false;
                    }
                    OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b(e()), e3.m("Terminal or stale state ", packageStateO2.name(), " detected for ", strX, "; clearing and proceeding"));
                    UpdateSessionInfo.Companion.a(androidKeyValueStorage, strX);
                    androidKeyValueStorage.remove("otalib.pending_recheck.".concat(strX));
                    oTALibrary.b.d(strX);
                }
            }
            return true;
        }
        InstallStatusInfo installStatusInfo2 = new InstallStatusInfo();
        installStatusInfo2.z(201);
        installStatusInfo2.A("No network");
        installStatusInfo2.y(PublicUtilityMethods.OtaState.IDLE);
        if (!StringsKt.B(checkRequestObj.getAccsSerialNumber())) {
            installStatusInfo2.s(checkRequestObj.getAccsSerialNumber());
        }
        OTALibraryDelegate oTALibraryDelegate = libCussm.h;
        if (oTALibraryDelegate != null) {
            oTALibraryDelegate.b(contextKey, installStatusInfo2.toString(), false);
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public static String e() {
        String strConcat;
        Context context = PlatformActualsKt.a;
        String packageName = context != null ? context.getPackageName() : null;
        if (packageName == null) {
            strConcat = "";
        } else {
            String str = StringsKt.B(packageName) ? null : packageName;
            if (str != null) {
                strConcat = "+".concat(str);
            } else {
                strConcat = "";
            }
        }
        return "OtaLib".concat(strConcat);
    }

    public final void d(String str) {
        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(e()), "checkForUpdate (JSON) called");
        BuildersKt.c(this.d, null, null, new OTALibrary$checkForUpdate$1(this, str, null), 3);
    }
}
