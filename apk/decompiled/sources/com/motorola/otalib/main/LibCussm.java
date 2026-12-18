package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.OTALibraryDelegate;
import com.motorola.otalib.cdsservice.CdsEndpoints;
import com.motorola.otalib.cdsservice.WebResponse;
import com.motorola.otalib.cdsservice.WebService;
import com.motorola.otalib.cdsservice.requestdataobjects.StateRequest;
import com.motorola.otalib.cdsservice.requestdataobjects.builders.StateRequestBuilder;
import com.motorola.otalib.cdsservice.responsedataobjects.StateResponse;
import com.motorola.otalib.cdsservice.responsedataobjects.builders.StateResponseBuilder;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.AndroidDB$entityToStatus$1;
import com.motorola.otalib.common.Environment.AndroidDB$getDescription$1;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.errorCodes.ErrorCodeMapper;
import com.motorola.otalib.common.errorCodes.UpdaterEngineErrorCodes;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.utils.UpgradeUtils;
import com.motorola.otalib.db.StatusEntity;
import com.motorola.otalib.main.Downloader.LibDownloadHandler;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidFileSystem;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.AndroidNetworkClient;
import com.motorola.otalib.platform.AndroidNetworkMonitor;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.OtaContext;
import defpackage.e3;
import defpackage.g8;
import defpackage.j;
import defpackage.l;
import defpackage.o;
import defpackage.wa;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.datetime.Clock;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/main/LibCussm;", "", "Companion", "StateEventStatus", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LibCussm {
    public static final Json q = JsonKt.a(new g8(15));
    public final OtaContext a;
    public final AndroidKeyValueStorage b;
    public final AndroidDB c;
    public final AndroidNetworkMonitor d;
    public final AndroidNetworkClient e;
    public final AndroidFileSystem f;
    public final ContextScope g;
    public OTALibraryDelegate h;
    public final WebService i;
    public LibDownloadHandler j;
    public Job l;
    public boolean n;
    public StateEventStatus k = StateEventStatus.f;
    public final MutexImpl m = new MutexImpl();
    public final HashMap o = new HashMap();
    public final Lazy p = LazyKt.b(new o(21, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/otalib/main/LibCussm$Companion;", "", "", "MAX_DOWNLOAD_INTERRUPTION_RETRIES", "I", "Lkotlinx/serialization/json/Json;", "jsonParser", "Lkotlinx/serialization/json/Json;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/LibCussm$StateEventStatus;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class StateEventStatus {
        public static final StateEventStatus f;
        public static final StateEventStatus g;
        public static final StateEventStatus h;
        public static final /* synthetic */ StateEventStatus[] i;
        public static final /* synthetic */ EnumEntries j;

        static {
            StateEventStatus stateEventStatus = new StateEventStatus("IDLE", 0);
            f = stateEventStatus;
            StateEventStatus stateEventStatus2 = new StateEventStatus("SENDING", 1);
            g = stateEventStatus2;
            StateEventStatus stateEventStatus3 = new StateEventStatus("WAITING_FOR_NETWORK", 2);
            h = stateEventStatus3;
            StateEventStatus[] stateEventStatusArr = {stateEventStatus, stateEventStatus2, stateEventStatus3};
            i = stateEventStatusArr;
            j = EnumEntriesKt.a(stateEventStatusArr);
        }

        public static StateEventStatus valueOf(String str) {
            return (StateEventStatus) Enum.valueOf(StateEventStatus.class, str);
        }

        public static StateEventStatus[] values() {
            return (StateEventStatus[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ApplicationEnv.PackageState.values().length];
            try {
                ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.f;
                iArr[15] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public LibCussm(OtaContext otaContext, AndroidKeyValueStorage androidKeyValueStorage, AndroidDB androidDB, AndroidNetworkMonitor androidNetworkMonitor, AndroidNetworkClient androidNetworkClient, AndroidFileSystem androidFileSystem, ContextScope contextScope) {
        this.a = otaContext;
        this.b = androidKeyValueStorage;
        this.c = androidDB;
        this.d = androidNetworkMonitor;
        this.e = androidNetworkClient;
        this.f = androidFileSystem;
        this.g = contextScope;
        this.i = new WebService(androidNetworkClient);
    }

    public static final void a(LibCussm libCussm, String str, UpdateSessionInfo updateSessionInfo, String str2) {
        if (updateSessionInfo.getKeepPackage()) {
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), l.k("Post-Result firmware cleanup skipped for ", str, ": keepPackage=true"));
            return;
        }
        CheckRequestObj checkRequestObj = updateSessionInfo.getCheckRequestObj();
        if (checkRequestObj == null) {
            return;
        }
        String internalName = checkRequestObj.getInternalName();
        if (StringsKt.B(internalName)) {
            internalName = null;
        }
        if (internalName == null || StringsKt.B(str2)) {
            return;
        }
        List listB = libCussm.c.b();
        if (listB != null && !listB.isEmpty()) {
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), l.k("Post-Result firmware cleanup deferred for ", str, ": other versions still active"));
            return;
        }
        String strB = PublicUtilityMethods.b(libCussm.a, internalName, str2);
        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), "Post-Result firmware cleanup for " + str + ": deleted=" + new File(strB).delete() + " path=" + strB);
    }

    public static final Boolean e(LibCussm libCussm, String str, boolean z, InstallStatusInfo installStatusInfo) throws Throwable {
        AndroidKeyValueStorage androidKeyValueStorage = libCussm.b;
        AndroidDB androidDB = libCussm.c;
        AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str);
        if (androidDB$getDescription$1A == null) {
            return Boolean.FALSE;
        }
        UpdateSessionInfo.INSTANCE.getClass();
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str);
        ApplicationEnv.PackageState state = androidDB$getDescription$1A.getState();
        ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.o;
        if (state == packageState) {
            OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), "Ignoring status update " + installStatusInfo.h() + " for " + str + " as session is already in Result state");
            return Boolean.FALSE;
        }
        if (androidDB$getDescription$1A.getState() == ApplicationEnv.PackageState.h && installStatusInfo.h() == ApplicationEnv.PackageState.i) {
            androidDB.g(str, installStatusInfo.h(), "");
            libCussm.u();
            return Boolean.TRUE;
        }
        ApplicationEnv.PackageState state2 = androidDB$getDescription$1A.getState();
        ApplicationEnv.PackageState packageState2 = ApplicationEnv.PackageState.m;
        if (state2 == packageState2 && installStatusInfo.h() == ApplicationEnv.PackageState.l) {
            androidDB.f(str, installStatusInfo.h(), z, "", "", updateSessionInfoB.toString());
            libCussm.u();
            return Boolean.TRUE;
        }
        if ((androidDB$getDescription$1A.getState() == ApplicationEnv.PackageState.l || androidDB$getDescription$1A.getState() == packageState2) && installStatusInfo.h() == ApplicationEnv.PackageState.n) {
            androidDB.f(str, installStatusInfo.h(), z, "", "", updateSessionInfoB.toString());
            libCussm.u();
            return Boolean.TRUE;
        }
        if (installStatusInfo.h() != packageState) {
            return Boolean.FALSE;
        }
        PublicUtilityMethods.STATUS_CODE status_codeG = installStatusInfo.getReportingError();
        if (status_codeG == null) {
            status_codeG = PublicUtilityMethods.STATUS_CODE.ERROR_OTHER_FIRMWARE_FAILURE;
        }
        CheckRequestObj checkRequestObj = updateSessionInfoB.getCheckRequestObj();
        if (checkRequestObj != null) {
            String strJ = installStatusInfo.getSourceSha1();
            if (strJ == null || StringsKt.B(strJ)) {
                checkRequestObj.a0(installStatusInfo.getSourceVersion());
            } else {
                checkRequestObj.Z(installStatusInfo.getSourceSha1());
            }
            updateSessionInfoB.o(installStatusInfo.getKeepPackage());
            updateSessionInfoB.t(installStatusInfo.getStatusCode());
            updateSessionInfoB.u(installStatusInfo.getStatusMessage());
            UpdateSessionInfo.Companion.c(androidKeyValueStorage, checkRequestObj.x(), updateSessionInfoB, true);
            if (z) {
                status_codeG = PublicUtilityMethods.STATUS_CODE.SUCCESS;
            }
            androidDB.f(str, installStatusInfo.h(), z, installStatusInfo.getStatusMessage(), status_codeG.name(), updateSessionInfoB.toString());
        }
        libCussm.u();
        return Boolean.TRUE;
    }

    public static final boolean g(LibCussm libCussm, List list) {
        int i;
        Set setZ = ArraysKt.Z(new ApplicationEnv.PackageState[]{ApplicationEnv.PackageState.j, ApplicationEnv.PackageState.k});
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                Set set = setZ;
                AndroidDB$getDescription$1 androidDB$getDescription$1A = libCussm.c.a((String) it.next());
                if (CollectionsKt.p(set, androidDB$getDescription$1A != null ? androidDB$getDescription$1A.getState() : null) && (i = i + 1) < 0) {
                    CollectionsKt.d0();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        return i == 0;
    }

    public static final void h(LibCussm libCussm, String str, ApplicationEnv.Database.Descriptor descriptor, CheckRequestObj checkRequestObj) throws Throwable {
        AndroidDB androidDB = libCussm.c;
        AndroidKeyValueStorage androidKeyValueStorage = libCussm.b;
        AndroidNetworkMonitor androidNetworkMonitor = libCussm.d;
        LibDownloadHandler libDownloadHandler = libCussm.j;
        if (libDownloadHandler == null || !libDownloadHandler.p.b()) {
            AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str);
            ApplicationEnv.PackageState state = androidDB$getDescription$1A != null ? androidDB$getDescription$1A.getState() : null;
            if (state != ApplicationEnv.PackageState.k) {
                OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), "startDownload: state moved to " + state + " before download start for " + str + " — skipping stale dispatch");
                return;
            }
            MetaData metaDataB = descriptor.b();
            if (metaDataB == null) {
                return;
            }
            UpdateSessionInfo.INSTANCE.getClass();
            if (androidKeyValueStorage.c("otalib.download.pausedByUser.".concat(str))) {
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), "Skipping startDownload because user paused pk=".concat(str));
                return;
            }
            String str2 = metaDataB.get_wifiUrl();
            if (str2 == null) {
                str2 = "";
            }
            String str3 = metaDataB.get_cellularUrl();
            String str4 = str3 != null ? str3 : "";
            boolean z = checkRequestObj.getAllowOverMeteredNetwork() || UpdateSessionInfo.Companion.b(androidKeyValueStorage, str).getUserAllowedOverMeteredNetwork();
            String str5 = (!androidNetworkMonitor.c() ? StringsKt.B(str4) : !StringsKt.B(str2)) ? str4 : str2;
            boolean zC = androidNetworkMonitor.c();
            boolean zV = metaDataB.v();
            boolean zB = androidNetworkMonitor.b();
            boolean z2 = !StringsKt.B(str2);
            boolean zB2 = true ^ StringsKt.B(str4);
            StringBuilder sb = new StringBuilder("Download channel selection: isWifi=");
            sb.append(zC);
            sb.append(", wifiOnly=");
            sb.append(zV);
            sb.append(", metered=");
            e3.C(sb, zB, ", allowMetered=", z, ", wifiUrlPresent=");
            sb.append(z2);
            sb.append(", cellularUrlPresent=");
            sb.append(zB2);
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), sb.toString());
            if (StringsKt.B(str5)) {
                libCussm.m(-1, str, "No valid download URL", "RS_FAIL");
                return;
            }
            metaDataB.E(str5);
            LibDownloadHandler libDownloadHandler2 = new LibDownloadHandler(libCussm.a, libCussm, androidKeyValueStorage, androidNetworkMonitor, libCussm.f, checkRequestObj.getInternalName(), checkRequestObj.getContextKey(), metaDataB.get_version(), str, checkRequestObj.getAllowOnRoaming(), metaDataB.v(), z, descriptor, androidDB);
            libCussm.j = libDownloadHandler2;
            libDownloadHandler2.e(descriptor);
        }
    }

    public final Pair i(String str, int i, String str2, PublicUtilityMethods.OtaState otaState) {
        PublicUtilityMethods.STATUS_CODE status_code;
        String sourceSha1;
        String accsSerialNumber;
        String contextKey;
        String string;
        UpdateSessionInfo.INSTANCE.getClass();
        CheckRequestObj checkRequestObj = UpdateSessionInfo.Companion.b(this.b, str).getCheckRequestObj();
        String strG0 = (checkRequestObj == null || (contextKey = checkRequestObj.getContextKey()) == null || (string = StringsKt.f0(contextKey).toString()) == null) ? null : StringsKt.g0(string, '\"');
        if (strG0 == null || StringsKt.B(strG0)) {
            strG0 = null;
        }
        if (strG0 != null) {
            str = strG0;
        }
        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
        installStatusInfo.z(i);
        installStatusInfo.A(str2);
        installStatusInfo.y(otaState);
        if (i == 301) {
            status_code = PublicUtilityMethods.STATUS_CODE.ERROR_VERSION_MISMATCH;
        } else if (i == 302 || i == 304) {
            status_code = PublicUtilityMethods.STATUS_CODE.ERROR_OTHER_FIRMWARE_FAILURE;
        } else if (i != 305) {
            status_code = i != 312 ? null : PublicUtilityMethods.STATUS_CODE.ERROR_BOOTED_FROM_SRC;
        } else {
            status_code = PublicUtilityMethods.STATUS_CODE.ERROR_CORRUPT_FIRMWARE;
        }
        installStatusInfo.v(status_code);
        if (checkRequestObj != null && (accsSerialNumber = checkRequestObj.getAccsSerialNumber()) != null) {
            String str3 = StringsKt.B(accsSerialNumber) ? null : accsSerialNumber;
            if (str3 != null) {
                installStatusInfo.s(str3);
            }
        }
        if (checkRequestObj == null || (sourceSha1 = checkRequestObj.getSourceSha1()) == null || !(!StringsKt.B(sourceSha1))) {
            if ((checkRequestObj != null ? checkRequestObj.getSourceVersion() : 0L) > 0) {
                checkRequestObj.getClass();
                installStatusInfo.x(checkRequestObj.getSourceVersion());
            }
        } else {
            installStatusInfo.w(checkRequestObj.getSourceSha1());
        }
        return new Pair(str, installStatusInfo);
    }

    public final void j(String str) throws Throwable {
        AndroidDB androidDB = this.c;
        AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str);
        if (androidDB$getDescription$1A == null) {
            return;
        }
        ApplicationEnv.PackageState state = androidDB$getDescription$1A.getState();
        ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.o;
        if (state == packageState) {
            return;
        }
        UpdateSessionInfo.INSTANCE.getClass();
        AndroidKeyValueStorage androidKeyValueStorage = this.b;
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str);
        updateSessionInfoB.u("Server cancelled");
        updateSessionInfoB.t(304);
        UpdateSessionInfo.Companion.c(androidKeyValueStorage, str, updateSessionInfoB, true);
        androidDB.f(str, packageState, false, "Server cancelled", "CANCELED_BY_SERVER.", updateSessionInfoB.toString());
        u();
    }

    public final void k(String str) {
        str.getClass();
        this.b.remove("download_interrupt_retry_".concat(str));
    }

    public final void l(String str, int i, String str2) {
        str.getClass();
        Pair pairI = i(str, i, str2, PublicUtilityMethods.OtaState.IDLE);
        String str3 = (String) pairI.f;
        InstallStatusInfo installStatusInfo = (InstallStatusInfo) pairI.g;
        OTALibraryDelegate oTALibraryDelegate = this.h;
        if (oTALibraryDelegate != null) {
            oTALibraryDelegate.b(str3, installStatusInfo.toString(), false);
        }
    }

    public final void m(int i, String str, String str2, String str3) throws Throwable {
        CheckRequestObj checkRequestObj;
        str.getClass();
        k(str);
        AndroidDB androidDB = this.c;
        AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str);
        if (androidDB$getDescription$1A == null) {
            Pair pairI = i(str, i, str2, PublicUtilityMethods.OtaState.Result);
            String str4 = (String) pairI.f;
            InstallStatusInfo installStatusInfo = (InstallStatusInfo) pairI.g;
            OTALibraryDelegate oTALibraryDelegate = this.h;
            if (oTALibraryDelegate != null) {
                oTALibraryDelegate.b(str4, installStatusInfo.toString(), false);
                return;
            }
            return;
        }
        UpdateSessionInfo.INSTANCE.getClass();
        AndroidKeyValueStorage androidKeyValueStorage = this.b;
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str);
        updateSessionInfoB.t(i);
        updateSessionInfoB.u(str2);
        UpdateSessionInfo.Companion.c(androidKeyValueStorage, str, updateSessionInfoB, true);
        ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.o;
        String str5 = androidDB$getDescription$1A.a.d;
        if (str5 == null) {
            str5 = "";
        }
        androidDB.f(str, packageState, false, str2, str3, str5);
        u();
        if (i != 304 || (checkRequestObj = updateSessionInfoB.getCheckRequestObj()) == null) {
            return;
        }
        BuildersKt.c(this.g, null, null, new LibCussm$failProgress$1(this, str, checkRequestObj, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0041 -> B:20:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.motorola.otalib.main.LibCussm$flushUpgradeStatusQueue$1
            if (r0 == 0) goto L13
            r0 = r6
            com.motorola.otalib.main.LibCussm$flushUpgradeStatusQueue$1 r0 = (com.motorola.otalib.main.LibCussm$flushUpgradeStatusQueue$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            com.motorola.otalib.main.LibCussm$flushUpgradeStatusQueue$1 r0 = new com.motorola.otalib.main.LibCussm$flushUpgradeStatusQueue$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L2a
            int r2 = r0.i
            kotlin.ResultKt.b(r6)
            goto L44
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            r5 = 0
            return r5
        L31:
            kotlin.ResultKt.b(r6)
            r2 = r3
        L35:
            r6 = 32
            if (r2 >= r6) goto L4f
            r0.i = r2
            r0.l = r4
            java.lang.Object r6 = r5.v(r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L4d
            goto L4f
        L4d:
            int r2 = r2 + r4
            goto L35
        L4f:
            com.motorola.otalib.common.Environment.AndroidDB r5 = r5.c
            com.motorola.otalib.common.Environment.AndroidDB$entityToStatus$1 r5 = r5.c()
            if (r5 != 0) goto L58
            r3 = r4
        L58:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.main.LibCussm.n(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final ApplicationEnv.PackageState o(String str) {
        ApplicationEnv.PackageState state;
        str.getClass();
        AndroidDB$getDescription$1 androidDB$getDescription$1A = this.c.a(str);
        return (androidDB$getDescription$1A == null || (state = androidDB$getDescription$1A.getState()) == null) ? ApplicationEnv.PackageState.f : state;
    }

    public final String p(String str) {
        MetaData metaDataB;
        str.getClass();
        AndroidDB$getDescription$1 androidDB$getDescription$1A = this.c.a(str);
        if (androidDB$getDescription$1A != null && (metaDataB = androidDB$getDescription$1A.b()) != null) {
            String str2 = metaDataB.get_displayVersion();
            Long lE0 = str2 != null ? StringsKt.e0(str2) : null;
            if ((lE0 != null ? lE0.longValue() : -1L) > 0) {
                return String.valueOf(lE0);
            }
            Long lE1 = StringsKt.e0(metaDataB.get_version());
            if ((lE1 != null ? lE1.longValue() : -1L) > 0) {
                return String.valueOf(lE1);
            }
            String str3 = metaDataB.get_targetSha1();
            if (str3 != null) {
                return str3;
            }
        }
        return "";
    }

    public final boolean q(String str) {
        AndroidDB$getDescription$1 androidDB$getDescription$1A = this.c.a(str);
        return (androidDB$getDescription$1A == null || androidDB$getDescription$1A.getState() == ApplicationEnv.PackageState.o) ? false : true;
    }

    public final boolean r(String str) {
        MetaData metaDataB;
        AndroidDB$getDescription$1 androidDB$getDescription$1A = this.c.a(str);
        return (androidDB$getDescription$1A == null || (metaDataB = androidDB$getDescription$1A.b()) == null || !metaDataB.u()) ? false : true;
    }

    public final void s(String str, ApplicationEnv.Database.Descriptor descriptor) {
        String strG0;
        String contextKey;
        String string;
        HashMap map = this.o;
        AndroidKeyValueStorage androidKeyValueStorage = this.b;
        try {
            PublicUtilityMethods.OtaState otaStateA = UpgradeUtils.a(descriptor.getState());
            UpdateSessionInfo.INSTANCE.getClass();
            UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str);
            InstallStatusInfo installStatusInfo = new InstallStatusInfo(this.a, str, androidKeyValueStorage, descriptor, updateSessionInfoB.getMStatusCode(), this.f);
            boolean zEqualsIgnoreCase = WhenMappings.a[descriptor.getState().ordinal()] == 1 ? descriptor.getStatus().equalsIgnoreCase("RS_OK") : true;
            CheckRequestObj checkRequestObj = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str).getCheckRequestObj();
            if (checkRequestObj == null || (contextKey = checkRequestObj.getContextKey()) == null || (string = StringsKt.f0(contextKey).toString()) == null || (strG0 = StringsKt.g0(string, '\"')) == null) {
                strG0 = str;
            }
            String str2 = descriptor.getState().name() + "|" + descriptor.getStatus() + "|" + descriptor.a() + "|" + strG0 + "|" + zEqualsIgnoreCase + "|" + updateSessionInfoB.getMStatusCode();
            if (Intrinsics.a(map.get(str), str2)) {
                return;
            }
            map.put(str, str2);
            OTALibraryDelegate oTALibraryDelegate = this.h;
            if (oTALibraryDelegate != null) {
                oTALibraryDelegate.a(otaStateA);
            }
            OTALibraryDelegate oTALibraryDelegate2 = this.h;
            if (oTALibraryDelegate2 != null) {
                oTALibraryDelegate2.b(strG0, String.valueOf(installStatusInfo), zEqualsIgnoreCase);
            }
        } catch (Exception unused) {
        }
    }

    public final void t(String str, String str2, boolean z) {
        str.getClass();
        BuildersKt.c(this.g, null, null, new LibCussm$onStatusUpdateBackToLib$1(str2, str, this, z, null), 3);
    }

    public final void u() {
        BuildersKt.c(this.g, null, null, new LibCussm$runStateMachine$1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x0263  */
    /* JADX WARN: Code duplicated, block: B:110:0x026a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0278  */
    /* JADX WARN: Code duplicated, block: B:115:0x027b  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:128:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f6 A[LOOP:0: B:126:0x02d4->B:131:0x02f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0305  */
    /* JADX WARN: Code duplicated, block: B:141:0x0323  */
    /* JADX WARN: Code duplicated, block: B:147:0x0340 A[EDGE_INSN: B:147:0x0340->B:148:0x0342 BREAK  A[LOOP:0: B:126:0x02d4->B:131:0x02f6]] */
    /* JADX WARN: Code duplicated, block: B:149:0x0344  */
    /* JADX WARN: Code duplicated, block: B:152:0x0355  */
    /* JADX WARN: Code duplicated, block: B:155:0x0387  */
    /* JADX WARN: Code duplicated, block: B:158:0x0398  */
    /* JADX WARN: Code duplicated, block: B:161:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:166:0x0408  */
    /* JADX WARN: Code duplicated, block: B:167:0x040b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0436  */
    /* JADX WARN: Code duplicated, block: B:173:0x0450  */
    /* JADX WARN: Code duplicated, block: B:176:0x0463  */
    /* JADX WARN: Code duplicated, block: B:179:0x0476  */
    /* JADX WARN: Code duplicated, block: B:182:0x0489  */
    /* JADX WARN: Code duplicated, block: B:185:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:188:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:191:0x0514  */
    /* JADX WARN: Code duplicated, block: B:193:0x0519  */
    /* JADX WARN: Code duplicated, block: B:196:0x051f  */
    /* JADX WARN: Code duplicated, block: B:201:0x052d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0535  */
    /* JADX WARN: Code duplicated, block: B:204:0x0538  */
    /* JADX WARN: Code duplicated, block: B:206:0x0540  */
    /* JADX WARN: Code duplicated, block: B:207:0x0543  */
    /* JADX WARN: Code duplicated, block: B:210:0x05a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:211:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:271:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[LOOP:1: B:133:0x02ff->B:275:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:? A[LOOP:2: B:139:0x031d->B:278:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x019c  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x023b  */
    public final Object v(ContinuationImpl continuationImpl) throws Throwable {
        LibCussm$sendUpgradeStatusIfPending$1 libCussm$sendUpgradeStatusIfPending$1;
        UpdateSessionInfo updateSessionInfo;
        String str;
        Object obj;
        String strC;
        int iHashCode;
        String str2;
        String strB;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean isProductionDevice;
        String trackingId;
        String str7;
        UpdateSessionInfo updateSessionInfo2;
        String str8;
        String string;
        String strA;
        Iterator it;
        UpdateSessionInfo updateSessionInfo3;
        Iterator it2;
        Iterator it3;
        String strSubstring;
        String str9;
        String str10;
        String strR;
        String strG;
        String userLanguage;
        JsonObjectBuilder jsonObjectBuilder;
        String contextKey;
        String provisionedTime;
        String str11;
        String otaLibVersion;
        String string2;
        String lowerCase;
        int iHashCode2;
        String str12;
        ApplicationEnv.Database.Status status;
        Ref.ObjectRef objectRef;
        CheckRequestObj checkRequestObj;
        String str13;
        Long lE0;
        long jLongValue;
        AndroidDB$getDescription$1 androidDB$getDescription$1A;
        MetaData metaDataB;
        StateResponse stateResponseA;
        String trackingId2;
        if (continuationImpl instanceof LibCussm$sendUpgradeStatusIfPending$1) {
            libCussm$sendUpgradeStatusIfPending$1 = (LibCussm$sendUpgradeStatusIfPending$1) continuationImpl;
            int i = libCussm$sendUpgradeStatusIfPending$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                libCussm$sendUpgradeStatusIfPending$1.n = i - Integer.MIN_VALUE;
            } else {
                libCussm$sendUpgradeStatusIfPending$1 = new LibCussm$sendUpgradeStatusIfPending$1(this, continuationImpl);
            }
        } else {
            libCussm$sendUpgradeStatusIfPending$1 = new LibCussm$sendUpgradeStatusIfPending$1(this, continuationImpl);
        }
        LibCussm$sendUpgradeStatusIfPending$1 libCussm$sendUpgradeStatusIfPending$2 = libCussm$sendUpgradeStatusIfPending$1;
        Object objC = libCussm$sendUpgradeStatusIfPending$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = libCussm$sendUpgradeStatusIfPending$2.n;
        AndroidKeyValueStorage androidKeyValueStorage = this.b;
        AndroidDB androidDB = this.c;
        String str14 = "LibCusSM";
        if (i2 == 0) {
            ResultKt.b(objC);
            if (this.k != StateEventStatus.f) {
                return Boolean.FALSE;
            }
            AndroidDB$entityToStatus$1 androidDB$entityToStatus$1C = androidDB.c();
            if (androidDB$entityToStatus$1C == null) {
                w();
                return Boolean.FALSE;
            }
            StatusEntity statusEntity = androidDB$entityToStatus$1C.a;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            UpdateSessionInfo.Companion companion = UpdateSessionInfo.INSTANCE;
            String str15 = statusEntity.c;
            companion.getClass();
            objectRef2.f = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str15);
            if (statusEntity.f.equals("Querying") || statusEntity.f.equals("ABApplyingPatch") || statusEntity.f.equals("Upgrading") || statusEntity.f.equals("Result")) {
                String str16 = statusEntity.i;
                if (str16 == null) {
                    str16 = "";
                }
                try {
                    Json json = UpdateSessionInfo.jsonConfig;
                    json.getClass();
                    updateSessionInfo = (UpdateSessionInfo) json.a(companion.serializer(), str16);
                } catch (Exception unused) {
                    updateSessionInfo = null;
                }
                if (updateSessionInfo == null) {
                    updateSessionInfo = (UpdateSessionInfo) objectRef2.f;
                }
                objectRef2.f = updateSessionInfo;
            }
            CheckRequestObj checkRequestObj2 = ((UpdateSessionInfo) objectRef2.f).getCheckRequestObj();
            if (checkRequestObj2 == null) {
                OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), l.l("CRITICAL: Missing checkRequestObj for status POST. State=", statusEntity.f, ", DeviceVersion=", statusEntity.c));
                this.k = StateEventStatus.f;
                if (!statusEntity.f.equals("Result")) {
                    return Boolean.FALSE;
                }
                OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("LibCusSM"), "Result with missing checkRequestObj is irrecoverable — bypassing CDS POST to unblock cleanup for ".concat(statusEntity.c));
                androidDB.e((int) statusEntity.a);
                return Boolean.TRUE;
            }
            this.k = StateEventStatus.g;
            if (!r(statusEntity.c) || statusEntity.f.equalsIgnoreCase("Result")) {
                str = "";
            } else {
                ((UpdateSessionInfo) objectRef2.f).s("wait");
                UpdateSessionInfo.Companion companion2 = UpdateSessionInfo.INSTANCE;
                String strX = checkRequestObj2.x();
                UpdateSessionInfo updateSessionInfo4 = (UpdateSessionInfo) objectRef2.f;
                companion2.getClass();
                UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX, updateSessionInfo4, true);
                String str17 = statusEntity.c;
                if (this.l != null || (androidDB$getDescription$1A = androidDB.a(str17)) == null || (metaDataB = androidDB$getDescription$1A.b()) == null) {
                    str = "";
                } else {
                    int iH = metaDataB.h();
                    if (iH < 1) {
                        iH = 1;
                    }
                    androidDB$entityToStatus$1C = androidDB$entityToStatus$1C;
                    long j = ((long) iH) * 1000;
                    str14 = "LibCusSM";
                    obj = "Result";
                    objectRef2 = objectRef2;
                    str = "";
                    this.l = BuildersKt.c(this.g, null, null, new LibCussm$startServiceControlTimer$1(j, this, str17, metaDataB, null), 3);
                }
                strC = androidDB$entityToStatus$1C.c();
                iHashCode = strC.hashCode();
                if (iHashCode != -2068005284) {
                    if (iHashCode != -1275948503) {
                        if (iHashCode != 78295194 && strC.equals("RS_OK")) {
                            str2 = "DONE";
                        } else {
                            str2 = "IGNORED";
                        }
                    } else if (strC.equals("RS_TEMP_OK")) {
                        str2 = "PROCESSING";
                    } else {
                        str2 = "IGNORED";
                    }
                } else if (strC.equals("RS_FAIL")) {
                    str2 = "FAILED";
                } else {
                    str2 = "IGNORED";
                }
                strB = androidDB$entityToStatus$1C.b();
                if (statusEntity.f.equals(obj)) {
                    lE0 = StringsKt.e0(p(checkRequestObj2.x()));
                    if (lE0 != null) {
                        jLongValue = lE0.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    String str18 = str2;
                    str4 = strB;
                    long sourceVersion = checkRequestObj2.getSourceVersion();
                    str3 = str18;
                    StringBuilder sbI = wa.i(sourceVersion, "Result state version validation: current=", ", target=");
                    sbI.append(jLongValue);
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(str14), sbI.toString());
                    if (!androidDB$entityToStatus$1C.c().equals("RS_OK") && sourceVersion != jLongValue && jLongValue > 0) {
                        StringBuilder sbI2 = wa.i(jLongValue, "Result posting: Device booted from source! Expected ", " but got ");
                        sbI2.append(sourceVersion);
                        OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b(str14), sbI2.toString());
                        str5 = "ERROR_BOOTED_FROM_SRC : Device firmware version not updated";
                        str6 = "FAILED";
                    }
                    String str19 = StringsKt.m(androidDB$entityToStatus$1C.b(), "PreInstallHealthCheck", true) ? "PreInstallHealthCheck" : statusEntity.f;
                    isProductionDevice = checkRequestObj2.getIsProductionDevice();
                    String strA2 = CdsEndpoints.a(checkRequestObj2.getContextKey());
                    trackingId = statusEntity.k;
                    if (trackingId == null) {
                        trackingId = str;
                    }
                    if (trackingId.length() == 0 && (trackingId = ((UpdateSessionInfo) objectRef2.f).getTrackingId()) == null) {
                        trackingId = "unknown";
                    }
                    if (isProductionDevice) {
                        str7 = "moto-cds.appspot.com";
                    } else {
                        str7 = "moto-cds-staging.appspot.com";
                    }
                    String strA3 = CdsEndpoints.a(strA2);
                    StringBuilder sbT = l.t("https://", str7, "/cds/upgrade/1/state/t/", trackingId, "/s/");
                    sbT.append(str19);
                    sbT.append("/ctx/ota/key/");
                    sbT.append(strA3);
                    String string3 = sbT.toString();
                    updateSessionInfo2 = (UpdateSessionInfo) objectRef2.f;
                    str8 = statusEntity.j;
                    if (str8 == null) {
                        str8 = str;
                    }
                    string = StringsKt.f0(checkRequestObj2.getAccsSerialNumber()).toString();
                    if (string.length() == 0) {
                        string = checkRequestObj2.x();
                    }
                    String str20 = string;
                    strA = checkRequestObj2.A();
                    if (strA.length() == 0) {
                        strA = "0";
                    }
                    it = ErrorCodeMapper.a.iterator();
                    while (true) {
                        updateSessionInfo3 = updateSessionInfo2;
                        if (it.hasNext()) {
                            it2 = ErrorCodeMapper.b.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = UpdaterEngineErrorCodes.b.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            strSubstring = null;
                                            break;
                                        }
                                        str9 = (String) it3.next();
                                        if (StringsKt.m(str5, str9, false)) {
                                            strSubstring = str9.substring(0, str9.length() - 1);
                                            break;
                                        }
                                    }
                                    if (strSubstring == null) {
                                        break;
                                    }
                                    strSubstring = "OTHER";
                                    break;
                                }
                                str10 = (String) it2.next();
                                if (StringsKt.m(str5, str10, false)) {
                                    strSubstring = str10;
                                    break;
                                }
                            }
                        } else {
                            str13 = (String) it.next();
                            if (StringsKt.m(str5, str13, false)) {
                                strSubstring = str13.substring(0, str13.length() - 1);
                                break;
                            }
                            updateSessionInfo2 = updateSessionInfo3;
                        }
                    }
                    if (strSubstring == null) {
                        strSubstring = "UNKNOWN";
                    }
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    strR = checkRequestObj2.r();
                    if (strR.length() == 0) {
                        strR = "Motorola";
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder2, "manufacturer", strR);
                    JsonElementBuildersKt.c(jsonObjectBuilder2, "model", checkRequestObj2.getModelId());
                    JsonElementBuildersKt.c(jsonObjectBuilder2, "product", checkRequestObj2.getProduct());
                    JsonElementBuildersKt.a(jsonObjectBuilder2, "isPRC", Boolean.valueOf(checkRequestObj2.getIsPRCDevice()));
                    strG = checkRequestObj2.g();
                    if (strG.length() == 0) {
                        strG = "0";
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder2, "carrier", strG);
                    userLanguage = checkRequestObj2.getUserLanguage();
                    if (userLanguage.length() == 0) {
                        userLanguage = "en_IN";
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder2, "userLanguage", userLanguage);
                    JsonObject jsonObjectA = jsonObjectBuilder2.a();
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.c(jsonObjectBuilder, "clientIdentity", "motorola-ota-client-app");
                    JsonElementBuildersKt.c(jsonObjectBuilder, "brand", checkRequestObj2.getColorId());
                    JsonElementBuildersKt.c(jsonObjectBuilder, "buildDevice", checkRequestObj2.getInternalName());
                    contextKey = checkRequestObj2.getContextKey();
                    if (contextKey.length() == 0 && (contextKey = checkRequestObj2.getSourceSha1()) == null) {
                        contextKey = str;
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder, "otaSourceSha1", contextKey);
                    JsonElementBuildersKt.c(jsonObjectBuilder, "buildId", strA);
                    JsonElementBuildersKt.c(jsonObjectBuilder, "buildDisplayId", strA + "_" + checkRequestObj2.getProduct());
                    JsonElementBuildersKt.c(jsonObjectBuilder, "network", str);
                    provisionedTime = checkRequestObj2.getProvisionedTime();
                    if (provisionedTime.length() == 0) {
                        str11 = "0";
                    } else {
                        str11 = provisionedTime;
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder, "provisionedTime", str11);
                    JsonElementBuildersKt.c(jsonObjectBuilder, "colorId", checkRequestObj2.getColorId());
                    JsonElementBuildersKt.c(jsonObjectBuilder, "apkPackageName", checkRequestObj2.getApkPackageName());
                    JsonElementBuildersKt.c(jsonObjectBuilder, "apkVersion", checkRequestObj2.getApkVersion());
                    otaLibVersion = checkRequestObj2.getOtaLibVersion();
                    if (otaLibVersion.length() == 0) {
                        otaLibVersion = "1.03.035";
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder, "OtaLibVersion", otaLibVersion);
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mobileModel", checkRequestObj2.getMobileModel());
                    if (!StringsKt.B(checkRequestObj2.getMccmnc())) {
                        JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc", checkRequestObj2.getMccmnc());
                    }
                    if (!StringsKt.B(checkRequestObj2.getImei())) {
                        JsonElementBuildersKt.c(jsonObjectBuilder, "imei", checkRequestObj2.getImei());
                    }
                    if (!StringsKt.B(checkRequestObj2.getMccmnc2())) {
                        JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc2", checkRequestObj2.getMccmnc2());
                    }
                    if (!StringsKt.B(checkRequestObj2.getImei2())) {
                        JsonElementBuildersKt.c(jsonObjectBuilder, "imei2", checkRequestObj2.getImei2());
                    }
                    JsonElementBuildersKt.c(jsonObjectBuilder, "clientState", str19);
                    JsonElementBuildersKt.c(jsonObjectBuilder, "assetVersion", String.valueOf(checkRequestObj2.getAssetVersion()));
                    JsonObject jsonObjectA2 = jsonObjectBuilder.a();
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.c(jsonObjectBuilder3, "serialNumber", checkRequestObj2.getAccsSerialNumber());
                    JsonObject jsonObjectA3 = jsonObjectBuilder3.a();
                    if (str6.equals("FAILED") || !updateSessionInfo3.getUploadFailureLogsEnabled()) {
                        string2 = null;
                    } else {
                        StringBuilder sbT2 = l.t("state=", str19, ", status=", strSubstring, ", info=");
                        sbT2.append(str5);
                        sbT2.append(", reportingTag=");
                        sbT2.append(str8);
                        sbT2.append(", timestamp=");
                        sbT2.append(Clock.System.a().a());
                        string2 = sbT2.toString();
                    }
                    long contentTimeSTamp = updateSessionInfo3.getContentTimeSTamp();
                    String strL = e3.l(str6, ":", strSubstring);
                    lowerCase = checkRequestObj2.D().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    iHashCode2 = lowerCase.hashCode();
                    if (iHashCode2 != -801304888) {
                        if (iHashCode2 != 3599307) {
                            if (iHashCode2 != 109329021 && lowerCase.equals("setup")) {
                                str12 = "UPGRADED_VIA_INTIAL_SETUP";
                            } else {
                                str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                            }
                        } else if (lowerCase.equals("user")) {
                            str12 = "UPGRADED_VIA_PULL";
                        } else {
                            str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                        }
                    } else if (lowerCase.equals("pairing")) {
                        str12 = "UPGRADED_VIA_PAIR";
                    } else {
                        str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                    }
                    String str21 = str12;
                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                    JsonElementBuildersKt.c(jsonObjectBuilder4, "state", str19);
                    String strB2 = StateRequestBuilder.a.b(StateRequest.INSTANCE.serializer(), new StateRequest(str20, null, contentTimeSTamp, jsonObjectA, jsonObjectA2, jsonObjectA3, null, str5, string2, "serialNumber", strL, str8, str21, jsonObjectBuilder4.a()));
                    Map mapG = MapsKt.g(new Pair("User-Agent", "motorola-ota-client"), new Pair("Content-Type", "application/json"));
                    status = androidDB$entityToStatus$1C;
                    libCussm$sendUpgradeStatusIfPending$2.i = status;
                    libCussm$sendUpgradeStatusIfPending$2.j = objectRef2;
                    libCussm$sendUpgradeStatusIfPending$2.k = checkRequestObj2;
                    libCussm$sendUpgradeStatusIfPending$2.n = 1;
                    objC = this.i.c(string3, strB2, mapG, libCussm$sendUpgradeStatusIfPending$2);
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    objectRef = objectRef2;
                    checkRequestObj = checkRequestObj2;
                } else {
                    str3 = str2;
                    str4 = strB;
                }
                str5 = str4;
                str6 = str3;
                if (StringsKt.m(androidDB$entityToStatus$1C.b(), "PreInstallHealthCheck", true)) {
                }
                isProductionDevice = checkRequestObj2.getIsProductionDevice();
                String strA4 = CdsEndpoints.a(checkRequestObj2.getContextKey());
                trackingId = statusEntity.k;
                if (trackingId == null) {
                    trackingId = str;
                }
                if (trackingId.length() == 0) {
                    trackingId = "unknown";
                }
                if (isProductionDevice) {
                    str7 = "moto-cds.appspot.com";
                } else {
                    str7 = "moto-cds-staging.appspot.com";
                }
                String strA5 = CdsEndpoints.a(strA4);
                StringBuilder sbT3 = l.t("https://", str7, "/cds/upgrade/1/state/t/", trackingId, "/s/");
                sbT3.append(str19);
                sbT3.append("/ctx/ota/key/");
                sbT3.append(strA5);
                String string4 = sbT3.toString();
                updateSessionInfo2 = (UpdateSessionInfo) objectRef2.f;
                str8 = statusEntity.j;
                if (str8 == null) {
                    str8 = str;
                }
                string = StringsKt.f0(checkRequestObj2.getAccsSerialNumber()).toString();
                if (string.length() == 0) {
                    string = checkRequestObj2.x();
                }
                String str22 = string;
                strA = checkRequestObj2.A();
                if (strA.length() == 0) {
                    strA = "0";
                }
                it = ErrorCodeMapper.a.iterator();
                while (true) {
                    updateSessionInfo3 = updateSessionInfo2;
                    if (it.hasNext()) {
                        it2 = ErrorCodeMapper.b.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = UpdaterEngineErrorCodes.b.values().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        strSubstring = null;
                                        break;
                                    }
                                    str9 = (String) it3.next();
                                    if (StringsKt.m(str5, str9, false)) {
                                        strSubstring = str9.substring(0, str9.length() - 1);
                                        break;
                                    }
                                }
                                if (strSubstring == null) {
                                    break;
                                }
                                strSubstring = "OTHER";
                                break;
                            }
                            str10 = (String) it2.next();
                            if (StringsKt.m(str5, str10, false)) {
                                strSubstring = str10;
                                break;
                            }
                        }
                    } else {
                        str13 = (String) it.next();
                        if (StringsKt.m(str5, str13, false)) {
                            strSubstring = str13.substring(0, str13.length() - 1);
                            break;
                        }
                        updateSessionInfo2 = updateSessionInfo3;
                    }
                }
                if (strSubstring == null) {
                    strSubstring = "UNKNOWN";
                }
                JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                strR = checkRequestObj2.r();
                if (strR.length() == 0) {
                    strR = "Motorola";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder5, "manufacturer", strR);
                JsonElementBuildersKt.c(jsonObjectBuilder5, "model", checkRequestObj2.getModelId());
                JsonElementBuildersKt.c(jsonObjectBuilder5, "product", checkRequestObj2.getProduct());
                JsonElementBuildersKt.a(jsonObjectBuilder5, "isPRC", Boolean.valueOf(checkRequestObj2.getIsPRCDevice()));
                strG = checkRequestObj2.g();
                if (strG.length() == 0) {
                    strG = "0";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder5, "carrier", strG);
                userLanguage = checkRequestObj2.getUserLanguage();
                if (userLanguage.length() == 0) {
                    userLanguage = "en_IN";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder5, "userLanguage", userLanguage);
                JsonObject jsonObjectA4 = jsonObjectBuilder5.a();
                jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientIdentity", "motorola-ota-client-app");
                JsonElementBuildersKt.c(jsonObjectBuilder, "brand", checkRequestObj2.getColorId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDevice", checkRequestObj2.getInternalName());
                contextKey = checkRequestObj2.getContextKey();
                if (contextKey.length() == 0) {
                    contextKey = str;
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "otaSourceSha1", contextKey);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildId", strA);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDisplayId", strA + "_" + checkRequestObj2.getProduct());
                JsonElementBuildersKt.c(jsonObjectBuilder, "network", str);
                provisionedTime = checkRequestObj2.getProvisionedTime();
                if (provisionedTime.length() == 0) {
                    str11 = "0";
                } else {
                    str11 = provisionedTime;
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "provisionedTime", str11);
                JsonElementBuildersKt.c(jsonObjectBuilder, "colorId", checkRequestObj2.getColorId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkPackageName", checkRequestObj2.getApkPackageName());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkVersion", checkRequestObj2.getApkVersion());
                otaLibVersion = checkRequestObj2.getOtaLibVersion();
                if (otaLibVersion.length() == 0) {
                    otaLibVersion = "1.03.035";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "OtaLibVersion", otaLibVersion);
                JsonElementBuildersKt.c(jsonObjectBuilder, "mobileModel", checkRequestObj2.getMobileModel());
                if (!StringsKt.B(checkRequestObj2.getMccmnc())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc", checkRequestObj2.getMccmnc());
                }
                if (!StringsKt.B(checkRequestObj2.getImei())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei", checkRequestObj2.getImei());
                }
                if (!StringsKt.B(checkRequestObj2.getMccmnc2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc2", checkRequestObj2.getMccmnc2());
                }
                if (!StringsKt.B(checkRequestObj2.getImei2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei2", checkRequestObj2.getImei2());
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientState", str19);
                JsonElementBuildersKt.c(jsonObjectBuilder, "assetVersion", String.valueOf(checkRequestObj2.getAssetVersion()));
                JsonObject jsonObjectA5 = jsonObjectBuilder.a();
                JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder6, "serialNumber", checkRequestObj2.getAccsSerialNumber());
                JsonObject jsonObjectA6 = jsonObjectBuilder6.a();
                if (str6.equals("FAILED")) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                long contentTimeSTamp2 = updateSessionInfo3.getContentTimeSTamp();
                String strL2 = e3.l(str6, ":", strSubstring);
                lowerCase = checkRequestObj2.D().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                iHashCode2 = lowerCase.hashCode();
                if (iHashCode2 != -801304888) {
                    if (iHashCode2 != 3599307) {
                        if (iHashCode2 != 109329021) {
                            str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                        } else {
                            str12 = "UPGRADED_VIA_INTIAL_SETUP";
                        }
                    } else if (lowerCase.equals("user")) {
                        str12 = "UPGRADED_VIA_PULL";
                    } else {
                        str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                    }
                } else if (lowerCase.equals("pairing")) {
                    str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                } else {
                    str12 = "UPGRADED_VIA_PAIR";
                }
                String str23 = str12;
                JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder7, "state", str19);
                String strB3 = StateRequestBuilder.a.b(StateRequest.INSTANCE.serializer(), new StateRequest(str22, null, contentTimeSTamp2, jsonObjectA4, jsonObjectA5, jsonObjectA6, null, str5, string2, "serialNumber", strL2, str8, str23, jsonObjectBuilder7.a()));
                Map mapG2 = MapsKt.g(new Pair("User-Agent", "motorola-ota-client"), new Pair("Content-Type", "application/json"));
                status = androidDB$entityToStatus$1C;
                libCussm$sendUpgradeStatusIfPending$2.i = status;
                libCussm$sendUpgradeStatusIfPending$2.j = objectRef2;
                libCussm$sendUpgradeStatusIfPending$2.k = checkRequestObj2;
                libCussm$sendUpgradeStatusIfPending$2.n = 1;
                objC = this.i.c(string4, strB3, mapG2, libCussm$sendUpgradeStatusIfPending$2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRef2;
                checkRequestObj = checkRequestObj2;
            }
            obj = "Result";
            strC = androidDB$entityToStatus$1C.c();
            iHashCode = strC.hashCode();
            if (iHashCode != -2068005284) {
                if (iHashCode != -1275948503) {
                    if (iHashCode != 78295194) {
                        str2 = "IGNORED";
                    } else {
                        str2 = "DONE";
                    }
                } else if (strC.equals("RS_TEMP_OK")) {
                    str2 = "IGNORED";
                } else {
                    str2 = "PROCESSING";
                }
            } else if (strC.equals("RS_FAIL")) {
                str2 = "IGNORED";
            } else {
                str2 = "FAILED";
            }
            strB = androidDB$entityToStatus$1C.b();
            if (statusEntity.f.equals(obj)) {
                lE0 = StringsKt.e0(p(checkRequestObj2.x()));
                if (lE0 != null) {
                    jLongValue = lE0.longValue();
                } else {
                    jLongValue = 0;
                }
                String str110 = str2;
                str4 = strB;
                long sourceVersion2 = checkRequestObj2.getSourceVersion();
                str3 = str110;
                StringBuilder sbI3 = wa.i(sourceVersion2, "Result state version validation: current=", ", target=");
                sbI3.append(jLongValue);
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(str14), sbI3.toString());
                if (!androidDB$entityToStatus$1C.c().equals("RS_OK")) {
                }
                if (StringsKt.m(androidDB$entityToStatus$1C.b(), "PreInstallHealthCheck", true)) {
                }
                isProductionDevice = checkRequestObj2.getIsProductionDevice();
                String strA6 = CdsEndpoints.a(checkRequestObj2.getContextKey());
                trackingId = statusEntity.k;
                if (trackingId == null) {
                    trackingId = str;
                }
                if (trackingId.length() == 0) {
                    trackingId = "unknown";
                }
                if (isProductionDevice) {
                    str7 = "moto-cds.appspot.com";
                } else {
                    str7 = "moto-cds-staging.appspot.com";
                }
                String strA7 = CdsEndpoints.a(strA6);
                StringBuilder sbT4 = l.t("https://", str7, "/cds/upgrade/1/state/t/", trackingId, "/s/");
                sbT4.append(str19);
                sbT4.append("/ctx/ota/key/");
                sbT4.append(strA7);
                String string5 = sbT4.toString();
                updateSessionInfo2 = (UpdateSessionInfo) objectRef2.f;
                str8 = statusEntity.j;
                if (str8 == null) {
                    str8 = str;
                }
                string = StringsKt.f0(checkRequestObj2.getAccsSerialNumber()).toString();
                if (string.length() == 0) {
                    string = checkRequestObj2.x();
                }
                String str24 = string;
                strA = checkRequestObj2.A();
                if (strA.length() == 0) {
                    strA = "0";
                }
                it = ErrorCodeMapper.a.iterator();
                while (true) {
                    updateSessionInfo3 = updateSessionInfo2;
                    if (it.hasNext()) {
                        it2 = ErrorCodeMapper.b.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = UpdaterEngineErrorCodes.b.values().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        strSubstring = null;
                                        break;
                                    }
                                    str9 = (String) it3.next();
                                    if (StringsKt.m(str5, str9, false)) {
                                        strSubstring = str9.substring(0, str9.length() - 1);
                                        break;
                                    }
                                }
                                if (strSubstring == null) {
                                    break;
                                }
                                strSubstring = "OTHER";
                                break;
                            }
                            str10 = (String) it2.next();
                            if (StringsKt.m(str5, str10, false)) {
                                strSubstring = str10;
                                break;
                            }
                        }
                    } else {
                        str13 = (String) it.next();
                        if (StringsKt.m(str5, str13, false)) {
                            strSubstring = str13.substring(0, str13.length() - 1);
                            break;
                        }
                        updateSessionInfo2 = updateSessionInfo3;
                    }
                }
                if (strSubstring == null) {
                    strSubstring = "UNKNOWN";
                }
                JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
                strR = checkRequestObj2.r();
                if (strR.length() == 0) {
                    strR = "Motorola";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder8, "manufacturer", strR);
                JsonElementBuildersKt.c(jsonObjectBuilder8, "model", checkRequestObj2.getModelId());
                JsonElementBuildersKt.c(jsonObjectBuilder8, "product", checkRequestObj2.getProduct());
                JsonElementBuildersKt.a(jsonObjectBuilder8, "isPRC", Boolean.valueOf(checkRequestObj2.getIsPRCDevice()));
                strG = checkRequestObj2.g();
                if (strG.length() == 0) {
                    strG = "0";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder8, "carrier", strG);
                userLanguage = checkRequestObj2.getUserLanguage();
                if (userLanguage.length() == 0) {
                    userLanguage = "en_IN";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder8, "userLanguage", userLanguage);
                JsonObject jsonObjectA7 = jsonObjectBuilder8.a();
                jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientIdentity", "motorola-ota-client-app");
                JsonElementBuildersKt.c(jsonObjectBuilder, "brand", checkRequestObj2.getColorId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDevice", checkRequestObj2.getInternalName());
                contextKey = checkRequestObj2.getContextKey();
                if (contextKey.length() == 0) {
                    contextKey = str;
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "otaSourceSha1", contextKey);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildId", strA);
                JsonElementBuildersKt.c(jsonObjectBuilder, "buildDisplayId", strA + "_" + checkRequestObj2.getProduct());
                JsonElementBuildersKt.c(jsonObjectBuilder, "network", str);
                provisionedTime = checkRequestObj2.getProvisionedTime();
                if (provisionedTime.length() == 0) {
                    str11 = "0";
                } else {
                    str11 = provisionedTime;
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "provisionedTime", str11);
                JsonElementBuildersKt.c(jsonObjectBuilder, "colorId", checkRequestObj2.getColorId());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkPackageName", checkRequestObj2.getApkPackageName());
                JsonElementBuildersKt.c(jsonObjectBuilder, "apkVersion", checkRequestObj2.getApkVersion());
                otaLibVersion = checkRequestObj2.getOtaLibVersion();
                if (otaLibVersion.length() == 0) {
                    otaLibVersion = "1.03.035";
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "OtaLibVersion", otaLibVersion);
                JsonElementBuildersKt.c(jsonObjectBuilder, "mobileModel", checkRequestObj2.getMobileModel());
                if (!StringsKt.B(checkRequestObj2.getMccmnc())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc", checkRequestObj2.getMccmnc());
                }
                if (!StringsKt.B(checkRequestObj2.getImei())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei", checkRequestObj2.getImei());
                }
                if (!StringsKt.B(checkRequestObj2.getMccmnc2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc2", checkRequestObj2.getMccmnc2());
                }
                if (!StringsKt.B(checkRequestObj2.getImei2())) {
                    JsonElementBuildersKt.c(jsonObjectBuilder, "imei2", checkRequestObj2.getImei2());
                }
                JsonElementBuildersKt.c(jsonObjectBuilder, "clientState", str19);
                JsonElementBuildersKt.c(jsonObjectBuilder, "assetVersion", String.valueOf(checkRequestObj2.getAssetVersion()));
                JsonObject jsonObjectA8 = jsonObjectBuilder.a();
                JsonObjectBuilder jsonObjectBuilder9 = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder9, "serialNumber", checkRequestObj2.getAccsSerialNumber());
                JsonObject jsonObjectA9 = jsonObjectBuilder9.a();
                if (str6.equals("FAILED")) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                long contentTimeSTamp3 = updateSessionInfo3.getContentTimeSTamp();
                String strL3 = e3.l(str6, ":", strSubstring);
                lowerCase = checkRequestObj2.D().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                iHashCode2 = lowerCase.hashCode();
                if (iHashCode2 != -801304888) {
                    if (iHashCode2 != 3599307) {
                        if (iHashCode2 != 109329021) {
                            str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                        } else {
                            str12 = "UPGRADED_VIA_INTIAL_SETUP";
                        }
                    } else if (lowerCase.equals("user")) {
                        str12 = "UPGRADED_VIA_PULL";
                    } else {
                        str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                    }
                } else if (lowerCase.equals("pairing")) {
                    str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                } else {
                    str12 = "UPGRADED_VIA_PAIR";
                }
                String str25 = str12;
                JsonObjectBuilder jsonObjectBuilder10 = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder10, "state", str19);
                String strB4 = StateRequestBuilder.a.b(StateRequest.INSTANCE.serializer(), new StateRequest(str24, null, contentTimeSTamp3, jsonObjectA7, jsonObjectA8, jsonObjectA9, null, str5, string2, "serialNumber", strL3, str8, str25, jsonObjectBuilder10.a()));
                Map mapG3 = MapsKt.g(new Pair("User-Agent", "motorola-ota-client"), new Pair("Content-Type", "application/json"));
                status = androidDB$entityToStatus$1C;
                libCussm$sendUpgradeStatusIfPending$2.i = status;
                libCussm$sendUpgradeStatusIfPending$2.j = objectRef2;
                libCussm$sendUpgradeStatusIfPending$2.k = checkRequestObj2;
                libCussm$sendUpgradeStatusIfPending$2.n = 1;
                objC = this.i.c(string5, strB4, mapG3, libCussm$sendUpgradeStatusIfPending$2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRef2;
                checkRequestObj = checkRequestObj2;
            } else {
                str3 = str2;
                str4 = strB;
            }
            str5 = str4;
            str6 = str3;
            if (StringsKt.m(androidDB$entityToStatus$1C.b(), "PreInstallHealthCheck", true)) {
            }
            isProductionDevice = checkRequestObj2.getIsProductionDevice();
            String strA8 = CdsEndpoints.a(checkRequestObj2.getContextKey());
            trackingId = statusEntity.k;
            if (trackingId == null) {
                trackingId = str;
            }
            if (trackingId.length() == 0) {
                trackingId = "unknown";
            }
            if (isProductionDevice) {
                str7 = "moto-cds.appspot.com";
            } else {
                str7 = "moto-cds-staging.appspot.com";
            }
            String strA9 = CdsEndpoints.a(strA8);
            StringBuilder sbT5 = l.t("https://", str7, "/cds/upgrade/1/state/t/", trackingId, "/s/");
            sbT5.append(str19);
            sbT5.append("/ctx/ota/key/");
            sbT5.append(strA9);
            String string6 = sbT5.toString();
            updateSessionInfo2 = (UpdateSessionInfo) objectRef2.f;
            str8 = statusEntity.j;
            if (str8 == null) {
                str8 = str;
            }
            string = StringsKt.f0(checkRequestObj2.getAccsSerialNumber()).toString();
            if (string.length() == 0) {
                string = checkRequestObj2.x();
            }
            String str26 = string;
            strA = checkRequestObj2.A();
            if (strA.length() == 0) {
                strA = "0";
            }
            it = ErrorCodeMapper.a.iterator();
            while (true) {
                updateSessionInfo3 = updateSessionInfo2;
                if (it.hasNext()) {
                    it2 = ErrorCodeMapper.b.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = UpdaterEngineErrorCodes.b.values().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    strSubstring = null;
                                    break;
                                }
                                str9 = (String) it3.next();
                                if (StringsKt.m(str5, str9, false)) {
                                    strSubstring = str9.substring(0, str9.length() - 1);
                                    break;
                                }
                            }
                            if (strSubstring == null) {
                                break;
                            }
                            strSubstring = "OTHER";
                            break;
                        }
                        str10 = (String) it2.next();
                        if (StringsKt.m(str5, str10, false)) {
                            strSubstring = str10;
                            break;
                        }
                    }
                } else {
                    str13 = (String) it.next();
                    if (StringsKt.m(str5, str13, false)) {
                        strSubstring = str13.substring(0, str13.length() - 1);
                        break;
                    }
                    updateSessionInfo2 = updateSessionInfo3;
                }
            }
            if (strSubstring == null) {
                strSubstring = "UNKNOWN";
            }
            JsonObjectBuilder jsonObjectBuilder11 = new JsonObjectBuilder();
            strR = checkRequestObj2.r();
            if (strR.length() == 0) {
                strR = "Motorola";
            }
            JsonElementBuildersKt.c(jsonObjectBuilder11, "manufacturer", strR);
            JsonElementBuildersKt.c(jsonObjectBuilder11, "model", checkRequestObj2.getModelId());
            JsonElementBuildersKt.c(jsonObjectBuilder11, "product", checkRequestObj2.getProduct());
            JsonElementBuildersKt.a(jsonObjectBuilder11, "isPRC", Boolean.valueOf(checkRequestObj2.getIsPRCDevice()));
            strG = checkRequestObj2.g();
            if (strG.length() == 0) {
                strG = "0";
            }
            JsonElementBuildersKt.c(jsonObjectBuilder11, "carrier", strG);
            userLanguage = checkRequestObj2.getUserLanguage();
            if (userLanguage.length() == 0) {
                userLanguage = "en_IN";
            }
            JsonElementBuildersKt.c(jsonObjectBuilder11, "userLanguage", userLanguage);
            JsonObject jsonObjectA10 = jsonObjectBuilder11.a();
            jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.c(jsonObjectBuilder, "clientIdentity", "motorola-ota-client-app");
            JsonElementBuildersKt.c(jsonObjectBuilder, "brand", checkRequestObj2.getColorId());
            JsonElementBuildersKt.c(jsonObjectBuilder, "buildDevice", checkRequestObj2.getInternalName());
            contextKey = checkRequestObj2.getContextKey();
            if (contextKey.length() == 0) {
                contextKey = str;
            }
            JsonElementBuildersKt.c(jsonObjectBuilder, "otaSourceSha1", contextKey);
            JsonElementBuildersKt.c(jsonObjectBuilder, "buildId", strA);
            JsonElementBuildersKt.c(jsonObjectBuilder, "buildDisplayId", strA + "_" + checkRequestObj2.getProduct());
            JsonElementBuildersKt.c(jsonObjectBuilder, "network", str);
            provisionedTime = checkRequestObj2.getProvisionedTime();
            if (provisionedTime.length() == 0) {
                str11 = "0";
            } else {
                str11 = provisionedTime;
            }
            JsonElementBuildersKt.c(jsonObjectBuilder, "provisionedTime", str11);
            JsonElementBuildersKt.c(jsonObjectBuilder, "colorId", checkRequestObj2.getColorId());
            JsonElementBuildersKt.c(jsonObjectBuilder, "apkPackageName", checkRequestObj2.getApkPackageName());
            JsonElementBuildersKt.c(jsonObjectBuilder, "apkVersion", checkRequestObj2.getApkVersion());
            otaLibVersion = checkRequestObj2.getOtaLibVersion();
            if (otaLibVersion.length() == 0) {
                otaLibVersion = "1.03.035";
            }
            JsonElementBuildersKt.c(jsonObjectBuilder, "OtaLibVersion", otaLibVersion);
            JsonElementBuildersKt.c(jsonObjectBuilder, "mobileModel", checkRequestObj2.getMobileModel());
            if (!StringsKt.B(checkRequestObj2.getMccmnc())) {
                JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc", checkRequestObj2.getMccmnc());
            }
            if (!StringsKt.B(checkRequestObj2.getImei())) {
                JsonElementBuildersKt.c(jsonObjectBuilder, "imei", checkRequestObj2.getImei());
            }
            if (!StringsKt.B(checkRequestObj2.getMccmnc2())) {
                JsonElementBuildersKt.c(jsonObjectBuilder, "mccmnc2", checkRequestObj2.getMccmnc2());
            }
            if (!StringsKt.B(checkRequestObj2.getImei2())) {
                JsonElementBuildersKt.c(jsonObjectBuilder, "imei2", checkRequestObj2.getImei2());
            }
            JsonElementBuildersKt.c(jsonObjectBuilder, "clientState", str19);
            JsonElementBuildersKt.c(jsonObjectBuilder, "assetVersion", String.valueOf(checkRequestObj2.getAssetVersion()));
            JsonObject jsonObjectA11 = jsonObjectBuilder.a();
            JsonObjectBuilder jsonObjectBuilder12 = new JsonObjectBuilder();
            JsonElementBuildersKt.c(jsonObjectBuilder12, "serialNumber", checkRequestObj2.getAccsSerialNumber());
            JsonObject jsonObjectA12 = jsonObjectBuilder12.a();
            if (str6.equals("FAILED")) {
                string2 = null;
            } else {
                string2 = null;
            }
            long contentTimeSTamp4 = updateSessionInfo3.getContentTimeSTamp();
            String strL4 = e3.l(str6, ":", strSubstring);
            lowerCase = checkRequestObj2.D().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            iHashCode2 = lowerCase.hashCode();
            if (iHashCode2 != -801304888) {
                if (iHashCode2 != 3599307) {
                    if (iHashCode2 != 109329021) {
                        str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                    } else {
                        str12 = "UPGRADED_VIA_INTIAL_SETUP";
                    }
                } else if (lowerCase.equals("user")) {
                    str12 = "UPGRADED_VIA_PULL";
                } else {
                    str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
                }
            } else if (lowerCase.equals("pairing")) {
                str12 = "UPGRADED_VIA_UNKNOWN_METHOD";
            } else {
                str12 = "UPGRADED_VIA_PAIR";
            }
            String str27 = str12;
            JsonObjectBuilder jsonObjectBuilder13 = new JsonObjectBuilder();
            JsonElementBuildersKt.c(jsonObjectBuilder13, "state", str19);
            String strB5 = StateRequestBuilder.a.b(StateRequest.INSTANCE.serializer(), new StateRequest(str26, null, contentTimeSTamp4, jsonObjectA10, jsonObjectA11, jsonObjectA12, null, str5, string2, "serialNumber", strL4, str8, str27, jsonObjectBuilder13.a()));
            Map mapG4 = MapsKt.g(new Pair("User-Agent", "motorola-ota-client"), new Pair("Content-Type", "application/json"));
            status = androidDB$entityToStatus$1C;
            libCussm$sendUpgradeStatusIfPending$2.i = status;
            libCussm$sendUpgradeStatusIfPending$2.j = objectRef2;
            libCussm$sendUpgradeStatusIfPending$2.k = checkRequestObj2;
            libCussm$sendUpgradeStatusIfPending$2.n = 1;
            objC = this.i.c(string6, strB5, mapG4, libCussm$sendUpgradeStatusIfPending$2);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRef2;
            checkRequestObj = checkRequestObj2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            checkRequestObj = libCussm$sendUpgradeStatusIfPending$2.k;
            objectRef = libCussm$sendUpgradeStatusIfPending$2.j;
            status = libCussm$sendUpgradeStatusIfPending$2.i;
            ResultKt.b(objC);
            str14 = "LibCusSM";
        }
        WebResponse webResponse = (WebResponse) objC;
        int i3 = webResponse.a;
        if (i3 != 200) {
            this.k = i3 == 0 ? StateEventStatus.h : StateEventStatus.f;
            if (r(status.a())) {
                w();
                ((UpdateSessionInfo) objectRef.f).s("continue");
                UpdateSessionInfo.Companion companion3 = UpdateSessionInfo.INSTANCE;
                String strX2 = checkRequestObj.x();
                UpdateSessionInfo updateSessionInfo5 = (UpdateSessionInfo) objectRef.f;
                companion3.getClass();
                UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX2, updateSessionInfo5, true);
                u();
            }
            return Boolean.FALSE;
        }
        String str28 = webResponse.b;
        if (str28 == null) {
            stateResponseA = null;
        } else {
            try {
                stateResponseA = StateResponseBuilder.a(JsonElementKt.f(Json.d.c(str28)));
            } catch (Exception e) {
                OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("StateResponseBuilder"), "from(jsonString) caught exception :" + e);
                stateResponseA = null;
            }
        }
        if (stateResponseA == null) {
            this.k = StateEventStatus.f;
            return Boolean.FALSE;
        }
        int id = status.getId();
        String strX3 = checkRequestObj.x();
        this.k = StateEventStatus.f;
        UpdateSessionInfo.INSTANCE.getClass();
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, strX3);
        androidDB.e(id);
        updateSessionInfoB.p(Clock.System.a().a());
        if (Intrinsics.a(updateSessionInfoB.getTrackingId(), stateResponseA.getTrackingId()) || (trackingId2 = stateResponseA.getTrackingId()) == null || trackingId2.length() == 0) {
            if (!stateResponseA.getProceed()) {
                w();
                updateSessionInfoB.s("cancel");
                UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX3, updateSessionInfoB, true);
                if (r(strX3)) {
                    u();
                } else {
                    CheckRequestObj checkRequestObj3 = updateSessionInfoB.getCheckRequestObj();
                    if (checkRequestObj3 != null) {
                        try {
                            androidKeyValueStorage.a("otalib.pending_recheck.".concat(strX3), q.b(CheckRequestObj.INSTANCE.serializer(), checkRequestObj3));
                        } catch (Exception e2) {
                            OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b(str14), l.j("Failed to persist pending recheck for cancel: ", e2.getMessage()));
                        }
                    }
                    j(strX3);
                }
            } else if (r(strX3)) {
                w();
                updateSessionInfoB.s("continue");
                if (stateResponseA.getContextTimeStamp() != updateSessionInfoB.getContentTimeSTamp() && q(strX3)) {
                    JsonObject content = stateResponseA.getContent();
                    androidDB.h(content != null ? content.toString() : "{}", strX3);
                    updateSessionInfoB.n(stateResponseA.getContextTimeStamp());
                }
                UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX3, updateSessionInfoB, true);
                u();
            } else {
                UpdateSessionInfo.Companion.c(androidKeyValueStorage, strX3, updateSessionInfoB, true);
            }
        }
        return Boolean.TRUE;
    }

    public final void w() {
        Job job = this.l;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.l = null;
    }
}
