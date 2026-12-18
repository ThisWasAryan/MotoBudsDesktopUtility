package com.motorola.buds.core.firmware;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.Preferences;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.utils.AndroidResourceReader;
import com.motorola.budslib.kmp.BudsKitImpl;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.utils.CommonFlow;
import com.motorola.dfulib.sdk.DeviceProtocol;
import com.motorola.dfulib.sdk.OTAStatus;
import com.motorola.dfulib.sdk.OTATask;
import com.motorola.dfulib.sdk.OtaCMD;
import com.motorola.dfulib.server.OTAServiceConfig;
import com.motorola.dfulib.server.OtaDfuManager;
import com.motorola.otalib.OTALibrary;
import com.motorola.otalib.OTALibraryDelegate;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.OtaLibService;
import com.motorola.otalib.main.PublicUtilityMethods;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import defpackage.e3;
import defpackage.h6;
import defpackage.i6;
import defpackage.j;
import defpackage.l;
import defpackage.q1;
import defpackage.wa;
import defpackage.y5;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.datetime.Clock;
import kotlinx.serialization.json.Json;
import okio.FileMetadata;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareController;", "", "InstallError", "OTAFirmwareState", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FirmwareController {
    public final FirmwareRepository a;
    public final AndroidResourceReader b;
    public final Path c;
    public final BudsDatabaseManager d;
    public final BackgroundPresenceManager e;
    public final NotificationProvider f;
    public final Set g = ArraysKt.Z(new Integer[]{0, 303});
    public final Set h = SetsKt.d(304);
    public final Set i = ArraysKt.Z(new Integer[]{201, 302, 308, 310, 311, 506, 404});
    public final ContextScope j = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.b(), Dispatchers.a));
    public final MutableStateFlow k;
    public final Object l;
    public final LinkedHashSet m;
    public final LinkedHashMap n;
    public final LinkedHashMap o;
    public final LinkedHashMap p;
    public final LinkedHashSet q;
    public final LinkedHashSet r;
    public final LinkedHashMap s;
    public OtaLibService t;
    public final FirmwareController$otaDelegate$1 u;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.buds.core.firmware.FirmwareController$InstallError[], still in use, count: 1, list:
  (r0v1 com.motorola.buds.core.firmware.FirmwareController$InstallError[]) from 0x004c: INVOKE (r0v1 com.motorola.buds.core.firmware.FirmwareController$InstallError[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:77)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareController$InstallError;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class InstallError {
        INTERRUPT_CASE(601),
        INTERRUPT_DISCONNECT(602),
        FLASHING_FAILED(603),
        BAD_STATE(604),
        /* JADX INFO: Fake field, exist only in values array */
        SERVICE_TIMEOUT(605),
        APP_CRASH(606);

        public static final /* synthetic */ EnumEntries m;
        public final int f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[InstallError.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    InstallError installError = InstallError.INTERRUPT_CASE;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    InstallError installError2 = InstallError.INTERRUPT_CASE;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    InstallError installError3 = InstallError.INTERRUPT_CASE;
                    iArr[3] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    InstallError installError4 = InstallError.INTERRUPT_CASE;
                    iArr[4] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    InstallError installError5 = InstallError.INTERRUPT_CASE;
                    iArr[5] = 6;
                } catch (NoSuchFieldError unused6) {
                }
            }
        }

        static {
            m = EnumEntriesKt.a(installErrorArr);
        }

        public InstallError(int i) {
            super(str, i);
            this.f = i;
        }

        public static InstallError valueOf(String str) {
            return (InstallError) Enum.valueOf(InstallError.class, str);
        }

        public static InstallError[] values() {
            return (InstallError[]) l.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            int iOrdinal = ordinal();
            int i = this.f;
            if (iOrdinal == 0) {
                return i + ": Install Failed!!. Reason: Buds out of case";
            }
            if (iOrdinal == 1) {
                return i + ": Install Failed!!. Reason: Buds disconnected";
            }
            if (iOrdinal == 2) {
                return i + ": Install Failed!!. Reason: Buds flashing failed";
            }
            if (iOrdinal == 3) {
                return i + ": Install Failed!!. Reason: Buds OTA state is incorrect";
            }
            if (iOrdinal == 4) {
                return i + ": Install Failed!!. Reason: Foreground service Timeout";
            }
            if (iOrdinal != 5) {
                y5.d();
                return null;
            }
            return i + ": Install Failed!!. Reason: App crashed while installing";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareController$OTAFirmwareState;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class OTAFirmwareState {
        public static final OTAFirmwareState f;
        public static final OTAFirmwareState g;
        public static final OTAFirmwareState h;
        public static final OTAFirmwareState i;
        public static final OTAFirmwareState j;
        public static final OTAFirmwareState k;
        public static final OTAFirmwareState l;
        public static final OTAFirmwareState m;
        public static final OTAFirmwareState n;
        public static final OTAFirmwareState o;
        public static final OTAFirmwareState p;
        public static final /* synthetic */ OTAFirmwareState[] q;
        public static final /* synthetic */ EnumEntries r;

        static {
            OTAFirmwareState oTAFirmwareState = new OTAFirmwareState("IDLE", 0);
            f = oTAFirmwareState;
            OTAFirmwareState oTAFirmwareState2 = new OTAFirmwareState("CHECKING", 1);
            g = oTAFirmwareState2;
            OTAFirmwareState oTAFirmwareState3 = new OTAFirmwareState("CHECKED", 2);
            h = oTAFirmwareState3;
            OTAFirmwareState oTAFirmwareState4 = new OTAFirmwareState("CHECK_FAIL", 3);
            i = oTAFirmwareState4;
            OTAFirmwareState oTAFirmwareState5 = new OTAFirmwareState("DOWNLOADING", 4);
            j = oTAFirmwareState5;
            OTAFirmwareState oTAFirmwareState6 = new OTAFirmwareState("DOWNLOADED", 5);
            k = oTAFirmwareState6;
            OTAFirmwareState oTAFirmwareState7 = new OTAFirmwareState("DOWNLOAD_FAIL", 6);
            l = oTAFirmwareState7;
            OTAFirmwareState oTAFirmwareState8 = new OTAFirmwareState("INSTALLING", 7);
            m = oTAFirmwareState8;
            OTAFirmwareState oTAFirmwareState9 = new OTAFirmwareState("INSTALLED", 8);
            n = oTAFirmwareState9;
            OTAFirmwareState oTAFirmwareState10 = new OTAFirmwareState("INSTALL_FAIL", 9);
            o = oTAFirmwareState10;
            OTAFirmwareState oTAFirmwareState11 = new OTAFirmwareState("STOPPED", 10);
            p = oTAFirmwareState11;
            OTAFirmwareState[] oTAFirmwareStateArr = {oTAFirmwareState, oTAFirmwareState2, oTAFirmwareState3, oTAFirmwareState4, oTAFirmwareState5, oTAFirmwareState6, oTAFirmwareState7, oTAFirmwareState8, oTAFirmwareState9, oTAFirmwareState10, oTAFirmwareState11};
            q = oTAFirmwareStateArr;
            r = EnumEntriesKt.a(oTAFirmwareStateArr);
        }

        public static OTAFirmwareState valueOf(String str) {
            return (OTAFirmwareState) Enum.valueOf(OTAFirmwareState.class, str);
        }

        public static OTAFirmwareState[] values() {
            return (OTAFirmwareState[]) q.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PublicUtilityMethods.OtaState.values().length];
            try {
                iArr[PublicUtilityMethods.OtaState.WaitingForInstallPermission.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PublicUtilityMethods.OtaState.Installing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PublicUtilityMethods.OtaState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[InstallError.values().length];
            try {
                InstallError installError = InstallError.INTERRUPT_CASE;
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                InstallError installError2 = InstallError.INTERRUPT_CASE;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                InstallError installError3 = InstallError.INTERRUPT_CASE;
                iArr2[3] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                InstallError installError4 = InstallError.INTERRUPT_CASE;
                iArr2[2] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                InstallError installError5 = InstallError.INTERRUPT_CASE;
                iArr2[4] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                InstallError installError6 = InstallError.INTERRUPT_CASE;
                iArr2[5] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r8v32, types: [com.motorola.buds.core.firmware.FirmwareController$otaDelegate$1] */
    public FirmwareController(FirmwareRepository firmwareRepository, AndroidResourceReader androidResourceReader, Path path, BudsDatabaseManager budsDatabaseManager, BackgroundPresenceManager backgroundPresenceManager, NotificationProvider notificationProvider) {
        this.a = firmwareRepository;
        this.b = androidResourceReader;
        this.c = path;
        this.d = budsDatabaseManager;
        this.e = backgroundPresenceManager;
        this.f = notificationProvider;
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(EmptyMap.f);
        this.k = mutableStateFlowA;
        new CommonFlow(FlowKt.c(mutableStateFlowA));
        this.l = new Object();
        this.m = new LinkedHashSet();
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashSet();
        this.r = new LinkedHashSet();
        this.s = new LinkedHashMap();
        this.u = new OTALibraryDelegate() { // from class: com.motorola.buds.core.firmware.FirmwareController$otaDelegate$1
            @Override // com.motorola.otalib.OTALibraryDelegate
            public final void a(PublicUtilityMethods.OtaState otaState) {
                otaState.getClass();
                BudsLogger.a("FirmwareController", "onStateChanged: state=" + otaState.name());
            }

            @Override // com.motorola.otalib.OTALibraryDelegate
            public final void b(String str, String str2, boolean z) {
                String str3;
                Float fC0;
                str.getClass();
                Log.i("FirmwareController", "onStatusUpdate: contextKey=" + str + ", status=" + z + ", info=" + str2);
                InstallStatusInfo.INSTANCE.getClass();
                InstallStatusInfo installStatusInfoA = InstallStatusInfo.Companion.a(str2);
                if (installStatusInfoA == null) {
                    Log.e("FirmwareController", "onStatusUpdate: Ignoring OTA status update: unable to parse InstallStatusInfo", null);
                    return;
                }
                FirmwareController firmwareController = this.a;
                LinkedHashSet linkedHashSet = firmwareController.q;
                LinkedHashMap linkedHashMap = firmwareController.p;
                ContextScope contextScope = firmwareController.j;
                FirmwareDevice firmwareDevice = (FirmwareDevice) firmwareController.s.get(installStatusInfoA.getAccSerialNumber());
                if (firmwareDevice == null) {
                    return;
                }
                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                long targetVersion = installStatusInfoA.getTargetVersion();
                int statusCode = installStatusInfoA.getStatusCode();
                PublicUtilityMethods.OtaState state = installStatusInfoA.getState();
                String strName = state.name();
                String statusMessage = installStatusInfoA.getStatusMessage();
                long size = installStatusInfoA.getSize();
                long progress = installStatusInfoA.getProgress();
                boolean critical = installStatusInfoA.getCritical();
                StringBuilder sbQ = e3.q("Parsed status info: state=", statusCode, strName, ", statusCode=", ", statusMessage=");
                sbQ.append(statusMessage);
                sbQ.append(", targetVersion=");
                sbQ.append(targetVersion);
                sbQ.append(", size=");
                sbQ.append(size);
                sbQ.append(", progress=");
                sbQ.append(progress);
                sbQ.append(", critical=");
                sbQ.append(critical);
                BudsLogger.a("FirmwareController", sbQ.toString());
                if (z) {
                    int i = FirmwareController.WhenMappings.a[state.ordinal()];
                    if (i == 1) {
                        BuildersKt.c(contextScope, null, null, new FirmwareController$handleStatusUpdate$1(firmwareController, firmwareDevice, targetVersion, installStatusInfoA, null), 3);
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            BudsLogger.a("FirmwareController", "Ignoring OTA cloud status for check flow: state=" + state.name());
                            return;
                        }
                        Log.i("FirmwareController", "OTA cloud result: no update available. statusCode=" + statusCode);
                        firmwareController.h(firmwareDevice);
                        firmwareController.v(commonBluetoothDevice.a, FirmwareController.OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice, 12));
                        firmwareController.m(new h6(firmwareDevice, 13));
                        firmwareController.u(firmwareDevice, null, false);
                        return;
                    }
                    LinkedHashMap linkedHashMap2 = firmwareController.o;
                    String str4 = commonBluetoothDevice.a;
                    String str5 = (String) linkedHashMap2.get(str4);
                    if (str5 != null) {
                        if (!linkedHashSet.contains(str4) && !firmwareController.r.contains(str4)) {
                            linkedHashSet.add(str4);
                            Log.i("FirmwareController", "onStatusUpdate: User consent approved. Installing...");
                            firmwareController.s(firmwareDevice, str5, false);
                        }
                    } else if (!linkedHashSet.contains(str4)) {
                        Log.e("FirmwareController", "onStatusUpdate: Notifying ota lib failed state after possible app crash", null);
                        firmwareController.p(firmwareDevice, false, FirmwareController.InstallError.APP_CRASH);
                        BuildersKt.c(contextScope, null, null, new FirmwareController$handleStatusUpdate$2(firmwareController, firmwareDevice, null), 3);
                        return;
                    } else {
                        Log.e("FirmwareController", "onStatusUpdate: install state called before check for " + firmwareDevice, null);
                        firmwareController.n(firmwareDevice, FirmwareController.InstallError.BAD_STATE);
                    }
                    firmwareController.u(firmwareDevice, (FirmwareUpgradeData) linkedHashMap.get(str4), true);
                    return;
                }
                AndroidResourceReader androidResourceReader2 = firmwareController.b;
                int statusCode2 = installStatusInfoA.getStatusCode();
                PublicUtilityMethods.OtaState state2 = installStatusInfoA.getState();
                String str6 = commonBluetoothDevice.a;
                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.j) {
                    Log.i("FirmwareController", "onStatusUpdate: Downloading failed.");
                    firmwareController.v(str6, FirmwareController.OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice, 1));
                    return;
                }
                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.m) {
                    Log.i("FirmwareController", "onStatusUpdate: Installing failed.");
                    firmwareController.n(firmwareDevice, FirmwareController.InstallError.FLASHING_FAILED);
                    firmwareController.u(firmwareDevice, (FirmwareUpgradeData) linkedHashMap.get(str6), true);
                    return;
                }
                try {
                    Path pathH = firmwareController.c.h("firmware").h(FirmwareUtils.d(androidResourceReader2, firmwareDevice).d);
                    BudsLogger.a("FirmwareUtils", "cleanUpCacheFolder: cache Path: " + pathH);
                    try {
                        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
                        if (jvmSystemFileSystem.i(pathH)) {
                            Iterator it = jvmSystemFileSystem.k(pathH).iterator();
                            while (it.hasNext()) {
                                FileSystem.f.f((Path) it.next());
                            }
                        }
                    } catch (Exception e) {
                        Log.e("FirmwareUtils", "cleanUpCacheFolder: Error deleting cache directory", e);
                    }
                } catch (Exception e2) {
                    Log.e("FirmwareController", "cleanupCachedFirmware: unable to resolve cache path", e2);
                }
                BuildersKt.c(contextScope, null, null, new FirmwareController$handleFailedStatus$2(firmwareController, firmwareDevice, null), 3);
                if (firmwareController.g.contains(Integer.valueOf(statusCode2)) && state2 == PublicUtilityMethods.OtaState.IDLE) {
                    Log.i("FirmwareController", "onStatusUpdate: no update available. statusCode=" + statusCode2);
                    firmwareController.h(firmwareDevice);
                    firmwareController.v(str6, FirmwareController.OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice, 2));
                    firmwareController.m(new h6(firmwareDevice, 3));
                    firmwareController.u(firmwareDevice, null, false);
                    return;
                }
                if (firmwareController.h.contains(Integer.valueOf(statusCode2))) {
                    Log.w("FirmwareController", "onStatusUpdate: OTA cloud result ignored. statusCode=" + statusCode2);
                    firmwareController.v(str6, FirmwareController.OTAFirmwareState.f);
                    return;
                }
                if (firmwareController.i.contains(Integer.valueOf(statusCode2))) {
                    Log.w("FirmwareController", "onStatusUpdate: OTA cloud result should fall back to cached/assets flow. statusCode=" + statusCode2);
                    BuildersKt.c(contextScope, null, null, new FirmwareController$handleFailedStatus$5(firmwareController, firmwareDevice, null), 3);
                    return;
                }
                Log.e("FirmwareController", "onStatusUpdate: OTA cloud check failed. statusCode=" + statusCode2 + ", message=" + installStatusInfoA.getStatusMessage(), null);
                firmwareController.v(str6, FirmwareController.OTAFirmwareState.i);
                firmwareController.m(new i6(firmwareDevice, statusCode2, 0));
                FirmwareUpgradeData firmwareUpgradeDataE = FirmwareUtils.e(androidResourceReader2, firmwareDevice);
                firmwareController.u(firmwareDevice, (FirmwareUpgradeData) linkedHashMap.get(str6), ((firmwareUpgradeDataE == null || (str3 = firmwareUpgradeDataE.a) == null || (fC0 = StringsKt.c0(str3)) == null) ? 0.0f : fC0.floatValue()) > firmwareDevice.g);
                BuildersKt.c(contextScope, null, null, new FirmwareController$handleFailedStatus$7(firmwareController, firmwareDevice, null), 3);
            }

            @Override // com.motorola.otalib.OTALibraryDelegate
            public final void c(long j) {
                BudsLogger.a("FirmwareController", "onProgressUpdated: progress=" + j);
            }
        };
        Log.i("FirmwareController", "initializeOtaLibrary: ensuring OTA service is ready");
        j();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(FirmwareController firmwareController, FirmwareDevice firmwareDevice, boolean z, ContinuationImpl continuationImpl) {
        FirmwareController$canCheckNextFirmwareFromLib$1 firmwareController$canCheckNextFirmwareFromLib$1;
        if (continuationImpl instanceof FirmwareController$canCheckNextFirmwareFromLib$1) {
            firmwareController$canCheckNextFirmwareFromLib$1 = (FirmwareController$canCheckNextFirmwareFromLib$1) continuationImpl;
            int i = firmwareController$canCheckNextFirmwareFromLib$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                firmwareController$canCheckNextFirmwareFromLib$1.l = i - Integer.MIN_VALUE;
            } else {
                firmwareController$canCheckNextFirmwareFromLib$1 = new FirmwareController$canCheckNextFirmwareFromLib$1(firmwareController, continuationImpl);
            }
        } else {
            firmwareController$canCheckNextFirmwareFromLib$1 = new FirmwareController$canCheckNextFirmwareFromLib$1(firmwareController, continuationImpl);
        }
        Object objB = firmwareController$canCheckNextFirmwareFromLib$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = firmwareController$canCheckNextFirmwareFromLib$1.l;
        boolean z2 = true;
        if (i2 == 0) {
            ResultKt.b(objB);
            BudsDatabaseManager budsDatabaseManager = firmwareController.d;
            String str = firmwareDevice.a.a;
            firmwareController$canCheckNextFirmwareFromLib$1.i = z;
            firmwareController$canCheckNextFirmwareFromLib$1.l = 1;
            objB = budsDatabaseManager.b(str, firmwareController$canCheckNextFirmwareFromLib$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = firmwareController$canCheckNextFirmwareFromLib$1.i;
            ResultKt.b(objB);
        }
        FirmwareEntity firmwareEntity = (FirmwareEntity) objB;
        long lastChecked = firmwareEntity != null ? firmwareEntity.getLastChecked() : 0L;
        long jA = lastChecked <= 0 ? Long.MAX_VALUE : (Clock.System.a().a() - lastChecked) / 86400000;
        StringBuilder sbI = wa.i(lastChecked, "canCheckNextFirmwareFromLib: savedTime: ", " elapsedDays=");
        sbI.append(jA);
        sbI.append(" userInitiated=");
        sbI.append(z);
        BudsLogger.a("FirmwareController", sbI.toString());
        if (lastChecked > 0 && !z && jA < 1) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static final boolean b(FirmwareController firmwareController, FirmwareDevice firmwareDevice, boolean z) {
        String str;
        Long lE0;
        String str2 = firmwareDevice.a.a;
        String str3 = firmwareDevice.b;
        String str4 = firmwareDevice.c;
        float f = firmwareDevice.g;
        StringBuilder sbT = l.t("checkForUpdate start: device=", str2, ", modelId=", str3, ", modelName=");
        sbT.append(str4);
        sbT.append(", currentVersion=");
        sbT.append(f);
        sbT.append(", userInitiated=");
        sbT.append(z);
        Log.i("FirmwareController", sbT.toString());
        OtaLibService otaLibServiceJ = firmwareController.j();
        BudsLogger.a("FirmwareController", "build Checkrequest: device: " + firmwareDevice + " isUserInitiated: " + z);
        Json json = FirmwareUtils.a;
        BudsLogger.a("FirmwareController", "build Checkrequest: device: " + firmwareDevice + " isProduction: " + FirmwareUtilsKt.b);
        BudsLogger.a("FirmwareController", "build Checkrequest: device: " + firmwareDevice + " isPRC: " + FirmwareUtilsKt.a);
        PublicUtilityMethods.TRIGGER_BY trigger_by = z ? PublicUtilityMethods.TRIGGER_BY.user : PublicUtilityMethods.TRIGGER_BY.polling;
        String strE = e(firmwareDevice);
        CheckRequestObj checkRequestObj = new CheckRequestObj();
        checkRequestObj.a0((long) f);
        checkRequestObj.V(FirmwareUtilsKt.a);
        checkRequestObj.P();
        checkRequestObj.Q();
        checkRequestObj.I();
        checkRequestObj.H();
        checkRequestObj.M(String.valueOf(firmwareDevice.f));
        checkRequestObj.X(FirmwareUtilsKt.b);
        checkRequestObj.b0(trigger_by);
        checkRequestObj.O(strE);
        checkRequestObj.G(firmwareDevice.a());
        checkRequestObj.S();
        checkRequestObj.N(firmwareDevice.e);
        checkRequestObj.U(str3);
        checkRequestObj.W();
        checkRequestObj.K("");
        checkRequestObj.R(firmwareDevice.d);
        checkRequestObj.Z(PublicUtilityMethods.a(str3));
        FirmwareUpgradeData firmwareUpgradeDataE = FirmwareUtils.e(firmwareController.b, firmwareDevice);
        if (firmwareUpgradeDataE != null && (str = firmwareUpgradeDataE.a) != null && (lE0 = StringsKt.e0(str)) != null) {
            checkRequestObj.L(lE0.longValue());
        }
        String strB = Json.d.b(CheckRequestObj.INSTANCE.serializer(), checkRequestObj);
        Log.i("FirmwareController", "CheckRequest: ".concat(strB));
        try {
            Log.i("FirmwareController", "Invoking OtaLibService.checkForUpdate");
            OTALibrary oTALibrary = otaLibServiceJ.a;
            if (oTALibrary != null) {
                oTALibrary.d(strB);
            }
            return true;
        } catch (Exception e) {
            Log.e("FirmwareController", "Failed to trigger cloud check", e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0306  */
    /* JADX WARN: Code duplicated, block: B:106:0x0341  */
    /* JADX WARN: Code duplicated, block: B:111:0x034e  */
    /* JADX WARN: Code duplicated, block: B:117:0x036a  */
    /* JADX WARN: Code duplicated, block: B:119:0x036d A[Catch: Exception -> 0x0346, TryCatch #29 {Exception -> 0x0346, blocks: (B:116:0x0367, B:119:0x036d, B:122:0x0373, B:125:0x0379, B:131:0x0387, B:133:0x038b, B:140:0x03dd, B:142:0x03e1, B:144:0x03e7), top: B:409:0x0367 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0370  */
    /* JADX WARN: Code duplicated, block: B:122:0x0373 A[Catch: Exception -> 0x0346, TryCatch #29 {Exception -> 0x0346, blocks: (B:116:0x0367, B:119:0x036d, B:122:0x0373, B:125:0x0379, B:131:0x0387, B:133:0x038b, B:140:0x03dd, B:142:0x03e1, B:144:0x03e7), top: B:409:0x0367 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0376  */
    /* JADX WARN: Code duplicated, block: B:125:0x0379 A[Catch: Exception -> 0x0346, TryCatch #29 {Exception -> 0x0346, blocks: (B:116:0x0367, B:119:0x036d, B:122:0x0373, B:125:0x0379, B:131:0x0387, B:133:0x038b, B:140:0x03dd, B:142:0x03e1, B:144:0x03e7), top: B:409:0x0367 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0384  */
    /* JADX WARN: Code duplicated, block: B:133:0x038b A[Catch: Exception -> 0x0346, TRY_LEAVE, TryCatch #29 {Exception -> 0x0346, blocks: (B:116:0x0367, B:119:0x036d, B:122:0x0373, B:125:0x0379, B:131:0x0387, B:133:0x038b, B:140:0x03dd, B:142:0x03e1, B:144:0x03e7), top: B:409:0x0367 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0393  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d9 A[Catch: Exception -> 0x0437, TRY_LEAVE, TryCatch #3 {Exception -> 0x0437, blocks: (B:114:0x035a, B:136:0x0394, B:138:0x03d9), top: B:359:0x035a }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:140:0x03dd A[Catch: Exception -> 0x0346, TRY_ENTER, TryCatch #29 {Exception -> 0x0346, blocks: (B:116:0x0367, B:119:0x036d, B:122:0x0373, B:125:0x0379, B:131:0x0387, B:133:0x038b, B:140:0x03dd, B:142:0x03e1, B:144:0x03e7), top: B:409:0x0367 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:149:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x0401  */
    /* JADX WARN: Code duplicated, block: B:169:0x043f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0449  */
    /* JADX WARN: Code duplicated, block: B:174:0x044a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0450  */
    /* JADX WARN: Code duplicated, block: B:182:0x0477  */
    /* JADX WARN: Code duplicated, block: B:190:0x04af  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:205:0x052f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0578  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:210:0x057a  */
    /* JADX WARN: Code duplicated, block: B:215:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:221:0x0606  */
    /* JADX WARN: Code duplicated, block: B:223:0x0609 A[Catch: Exception -> 0x0600, TryCatch #20 {Exception -> 0x0600, blocks: (B:218:0x05f3, B:223:0x0609, B:226:0x0619, B:229:0x061f), top: B:392:0x05f3 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0616  */
    /* JADX WARN: Code duplicated, block: B:226:0x0619 A[Catch: Exception -> 0x0600, TryCatch #20 {Exception -> 0x0600, blocks: (B:218:0x05f3, B:223:0x0609, B:226:0x0619, B:229:0x061f), top: B:392:0x05f3 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x061c  */
    /* JADX WARN: Code duplicated, block: B:229:0x061f A[Catch: Exception -> 0x0600, TRY_LEAVE, TryCatch #20 {Exception -> 0x0600, blocks: (B:218:0x05f3, B:223:0x0609, B:226:0x0619, B:229:0x061f), top: B:392:0x05f3 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0626  */
    /* JADX WARN: Code duplicated, block: B:236:0x0688  */
    /* JADX WARN: Code duplicated, block: B:240:0x068f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0691  */
    /* JADX WARN: Code duplicated, block: B:246:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:248:0x06c6 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x06d5 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:258:0x06e6 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:261:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:262:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:264:0x06f3 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:267:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:268:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:270:0x0700 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0705  */
    /* JADX WARN: Code duplicated, block: B:273:0x0709 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x0714 A[Catch: Exception -> 0x06dd, TryCatch #8 {Exception -> 0x06dd, blocks: (B:244:0x06a6, B:250:0x06d5, B:258:0x06e6, B:264:0x06f3, B:270:0x0700, B:273:0x0709, B:275:0x070d, B:278:0x0719, B:277:0x0714, B:248:0x06c6), top: B:369:0x06a6 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x0736  */
    /* JADX WARN: Code duplicated, block: B:287:0x073c A[Catch: Exception -> 0x074f, TRY_LEAVE, TryCatch #13 {Exception -> 0x074f, blocks: (B:285:0x0738, B:287:0x073c), top: B:378:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x0753  */
    /* JADX WARN: Code duplicated, block: B:32:0x010d  */
    /* JADX WARN: Code duplicated, block: B:333:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:334:0x07df  */
    /* JADX WARN: Code duplicated, block: B:336:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:337:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:340:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:341:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:344:0x0811  */
    /* JADX WARN: Code duplicated, block: B:345:0x083f  */
    /* JADX WARN: Code duplicated, block: B:347:0x0843  */
    /* JADX WARN: Code duplicated, block: B:350:0x089c  */
    /* JADX WARN: Code duplicated, block: B:359:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0443 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0141  */
    /* JADX WARN: Code duplicated, block: B:392:0x05f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0367 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x016e  */
    /* JADX WARN: Code duplicated, block: B:44:0x017c  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0218  */
    /* JADX WARN: Code duplicated, block: B:53:0x0253  */
    /* JADX WARN: Code duplicated, block: B:55:0x025b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0267  */
    /* JADX WARN: Code duplicated, block: B:58:0x0272  */
    /* JADX WARN: Code duplicated, block: B:61:0x0295  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x02af  */
    /* JADX WARN: Code duplicated, block: B:71:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:90:0x02e8  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x017c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.StringBuilder] */
    public static final Object c(FirmwareController firmwareController, FirmwareDevice firmwareDevice, boolean z, ContinuationImpl continuationImpl) throws IOException {
        String str;
        FirmwareController$checkUpdateFromCache$1 firmwareController$checkUpdateFromCache$1;
        CoroutineSingletons coroutineSingletons;
        Object obj;
        String str2;
        String str3;
        Object objO;
        FirmwareDevice firmwareDevice2;
        boolean z2;
        long jLongValue;
        float f;
        FirmwareController$checkUpdateFromCache$1 firmwareController$checkUpdateFromCache$2;
        String str4;
        FirmwareAssetPaths firmwareAssetPathsD;
        boolean z3;
        Path pathH;
        JvmSystemFileSystem jvmSystemFileSystem;
        Path pathH2;
        Path pathH3;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        FirmwareCache firmwareCache;
        String strU;
        String strU2;
        Ref.ObjectRef objectRef;
        int i;
        ?? r10;
        boolean zF;
        String str10;
        String str11;
        ?? r11;
        FirmwareUpgradeData firmwareUpgradeDataG;
        String str12;
        String str13;
        String str14;
        boolean z4;
        Double d;
        boolean zC;
        boolean z5;
        int i2;
        boolean z6;
        float fFloatValue;
        boolean z7;
        ?? r12;
        String str15;
        String str16;
        ?? r13;
        ?? r6;
        String str17;
        Float fC0;
        String str18;
        String str19;
        PreferenceDataStore preferenceDataStore;
        boolean z8;
        Object objO2;
        CoroutineSingletons coroutineSingletons2;
        int i3;
        int i4;
        String strA;
        FirmwareUpgradeData firmwareUpgradeDataG2;
        FirmwareUpgradeData firmwareUpgradeData;
        float fFloatValue2;
        Float fC1;
        float fFloatValue3;
        String str20;
        Float fC2;
        Source sourceB;
        Source sourceB2;
        RealBufferedSink realBufferedSinkB;
        RealBufferedSink realBufferedSinkB2;
        boolean z9;
        long jLongValue2;
        String str21;
        String str22;
        Object objO3;
        boolean z10;
        long j;
        Object obj2;
        boolean z11;
        int i5;
        FirmwareDevice firmwareDevice3;
        int i6;
        FirmwareDevice firmwareDevice4;
        long j2;
        String str23;
        PreferenceDataStore preferenceDataStore2;
        Object objO4;
        CoroutineSingletons coroutineSingletons3;
        Ref.ObjectRef objectRef2;
        String str24;
        FirmwareDevice firmwareDevice5;
        Object obj3;
        long j3;
        Ref.ObjectRef objectRef3;
        FirmwareCache firmwareCache2;
        int i7;
        int i8;
        long j4;
        String str25;
        long j5;
        PreferenceDataStore preferenceDataStore3;
        boolean z12;
        String str26;
        Object objO5;
        CoroutineSingletons coroutineSingletons4;
        String str27;
        int i9;
        boolean z13;
        FirmwareCache firmwareCache3;
        long j6;
        String str28;
        Object obj4;
        boolean z14;
        long j7;
        FirmwareCache firmwareCache4;
        int i10;
        long j8;
        long jLongValue3;
        CoroutineSingletons coroutineSingletons5;
        Object objO6;
        int i11;
        long j9;
        int i12;
        Object obj5;
        long j10;
        int i13;
        Ref.ObjectRef objectRef4;
        FirmwareCache firmwareCache5;
        ?? r7;
        ?? r3;
        ?? r4;
        FirmwareUpgradeData firmwareUpgradeData2;
        String str29;
        Object obj6;
        int i14;
        String str30;
        boolean zBooleanValue;
        FirmwareUpgradeData firmwareUpgradeDataG3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str31;
        String str32;
        String str33;
        boolean zB;
        Boolean boolValueOf3;
        float f2;
        float f3;
        boolean z15;
        String str34;
        double dRint;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        Map map;
        String strValueOf;
        String str40;
        String str41;
        Path path = firmwareController.c;
        AndroidResourceReader androidResourceReader = firmwareController.b;
        PreferenceDataStore preferenceDataStore4 = firmwareController.a.a;
        if (continuationImpl instanceof FirmwareController$checkUpdateFromCache$1) {
            firmwareController$checkUpdateFromCache$1 = (FirmwareController$checkUpdateFromCache$1) continuationImpl;
            str = "checkUpdateFromCache: downloaded MD5 integrityOk=";
            int i15 = firmwareController$checkUpdateFromCache$1.w;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                firmwareController$checkUpdateFromCache$1.w = i15 - Integer.MIN_VALUE;
            }
            Object obj7 = firmwareController$checkUpdateFromCache$1.u;
            coroutineSingletons = CoroutineSingletons.f;
            obj = obj7;
            str2 = ", isAvailable=";
            str3 = "FirmwareController";
            switch (firmwareController$checkUpdateFromCache$1.w) {
                case 0:
                    ResultKt.b(obj);
                    Log.i("FirmwareController", "checkUpdateFromCache: " + firmwareDevice + " checkAssets: " + z);
                    final String str42 = firmwareDevice.c;
                    str42.getClass();
                    final Flow data = preferenceDataStore4.a.getD();
                    Flow<Long> flow = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data.b(new AnonymousClass2(flowCollector, str42), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice;
                    firmwareController$checkUpdateFromCache$1.n = z;
                    firmwareController$checkUpdateFromCache$1.w = 1;
                    objO = FlowKt.o(flow, firmwareController$checkUpdateFromCache$1);
                    if (objO == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    firmwareDevice2 = firmwareDevice;
                    z2 = z;
                    jLongValue = ((Number) objO).longValue();
                    String str43 = firmwareDevice2.c;
                    f = firmwareDevice2.g;
                    firmwareController$checkUpdateFromCache$2 = firmwareController$checkUpdateFromCache$1;
                    str4 = ", isAvailable=";
                    Log.i("FirmwareController", "checkUpdateFromCache: model=" + str43 + ", currentVersion=" + f + ", lastDownloadedVersion=" + jLongValue + ", checkAssets=" + z2);
                    Json json = FirmwareUtils.a;
                    firmwareAssetPathsD = FirmwareUtils.d(androidResourceReader, firmwareDevice2);
                    String str44 = firmwareAssetPathsD.c;
                    z3 = z2;
                    pathH = path.h("firmware").h(firmwareAssetPathsD.d);
                    jvmSystemFileSystem = FileSystem.f;
                    if (!jvmSystemFileSystem.i(pathH)) {
                        jvmSystemFileSystem.d(pathH);
                    }
                    pathH2 = pathH.h("OTA.bin");
                    pathH3 = pathH.h("upgrade.json");
                    str5 = str44 + "/OTA.bin";
                    str6 = str44 + "/upgrade.json";
                    if (firmwareAssetPathsD.g) {
                        if (jvmSystemFileSystem.i(pathH2)) {
                            BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache found!!");
                            strA = androidResourceReader.a(str6);
                            if (strA == null) {
                                strA = "";
                            }
                            str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                            firmwareUpgradeDataG2 = FirmwareUtils.g(pathH3);
                            str9 = "checkUpdateFromCache: asset metadata version=";
                            Json json2 = FirmwareUtils.a;
                            json2.getClass();
                            str7 = "checkUpdateFromCache: source=";
                            firmwareUpgradeData = (FirmwareUpgradeData) json2.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
                            if (firmwareUpgradeDataG2 != null || (str20 = firmwareUpgradeDataG2.a) == null || (fC2 = StringsKt.c0(str20)) == null) {
                                fFloatValue2 = jLongValue;
                            } else {
                                fFloatValue2 = fC2.floatValue();
                            }
                            if (z3) {
                                fC1 = StringsKt.c0(firmwareUpgradeData.a);
                                if (fC1 != null) {
                                    fFloatValue3 = fC1.floatValue();
                                } else {
                                    fFloatValue3 = 0.0f;
                                }
                                if (fFloatValue3 > fFloatValue2) {
                                }
                            }
                        } else {
                            BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache directory is empty");
                            str7 = "checkUpdateFromCache: source=";
                            str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                            str9 = "checkUpdateFromCache: asset metadata version=";
                        }
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: copying assets to cache");
                        sourceB = androidResourceReader.b(str5);
                        if (sourceB != null) {
                            try {
                                realBufferedSinkB2 = Okio.b(jvmSystemFileSystem.M(pathH2, false));
                                try {
                                    realBufferedSinkB2.Y0(sourceB);
                                    realBufferedSinkB2.close();
                                    sourceB.close();
                                } catch (Throwable th) {
                                    realBufferedSinkB2.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                sourceB.close();
                                throw th2;
                            }
                        }
                        sourceB2 = androidResourceReader.b(str6);
                        if (sourceB2 != null) {
                            try {
                                realBufferedSinkB = Okio.b(jvmSystemFileSystem.M(pathH3, false));
                                try {
                                    realBufferedSinkB.Y0(sourceB2);
                                    realBufferedSinkB.close();
                                    sourceB2.close();
                                } catch (Throwable th3) {
                                    realBufferedSinkB.close();
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                sourceB2.close();
                                throw th4;
                            }
                        }
                    } else {
                        str7 = "checkUpdateFromCache: source=";
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        str9 = "checkUpdateFromCache: asset metadata version=";
                    }
                    strU = pathH2.f.u();
                    strU2 = pathH3.f.u();
                    firmwareCache = new FirmwareCache(strU, strU2);
                    Log.i("FirmwareController", "checkUpdateFromCache: resolved cache paths bin=" + strU + ", upgradeJson=" + strU2);
                    objectRef = new Ref.ObjectRef();
                    try {
                        zF = FirmwareUtils.f(androidResourceReader, firmwareDevice2, path);
                        if (zF) {
                            str10 = "assets";
                        } else {
                            str10 = "downloaded-cache";
                        }
                        Log.i("FirmwareController", str7.concat(str10));
                        if (zF) {
                            str18 = str4;
                            str19 = ", current=";
                            try {
                                final String str45 = firmwareDevice2.c;
                                try {
                                    str45.getClass();
                                    preferenceDataStore = preferenceDataStore4;
                                    final Flow data2 = preferenceDataStore.a.getD();
                                    Flow<Long> flow2 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                        @SourceDebugExtension
                                        public final class AnonymousClass2<T> implements FlowCollector {
                                            public final /* synthetic */ FlowCollector f;
                                            public final /* synthetic */ String g;

                                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                            public final class AnonymousClass1 extends ContinuationImpl {
                                                public /* synthetic */ Object i;
                                                public int j;

                                                public AnonymousClass1(Continuation continuation) {
                                                    super(continuation);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    this.i = obj;
                                                    this.j |= Integer.MIN_VALUE;
                                                    return AnonymousClass2.this.emit(null, this);
                                                }
                                            }

                                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                                this.f = flowCollector;
                                                this.g = str;
                                            }

                                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                            @Override // kotlinx.coroutines.flow.FlowCollector
                                            public final Object emit(Object obj, Continuation continuation) {
                                                AnonymousClass1 anonymousClass1;
                                                if (continuation instanceof AnonymousClass1) {
                                                    anonymousClass1 = (AnonymousClass1) continuation;
                                                    int i = anonymousClass1.j;
                                                    if ((i & Integer.MIN_VALUE) != 0) {
                                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                                    } else {
                                                        anonymousClass1 = new AnonymousClass1(continuation);
                                                    }
                                                } else {
                                                    anonymousClass1 = new AnonymousClass1(continuation);
                                                }
                                                Object obj2 = anonymousClass1.i;
                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                int i2 = anonymousClass1.j;
                                                if (i2 == 0) {
                                                    ResultKt.b(obj2);
                                                    Preferences.Key key = FirmwareRepository.b;
                                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                                    anonymousClass1.j = 1;
                                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                                        return coroutineSingletons;
                                                    }
                                                } else {
                                                    if (i2 != 1) {
                                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                                        return null;
                                                    }
                                                    ResultKt.b(obj2);
                                                }
                                                return Unit.a;
                                            }
                                        }

                                        @Override // kotlinx.coroutines.flow.Flow
                                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                            Object objB = data2.b(new AnonymousClass2(flowCollector, str45), continuation);
                                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                                        }
                                    };
                                    firmwareController$checkUpdateFromCache$1 = firmwareController$checkUpdateFromCache$2;
                                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                                    z8 = z3;
                                    firmwareController$checkUpdateFromCache$1.n = z8;
                                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                                    firmwareController$checkUpdateFromCache$1.s = 0;
                                    firmwareController$checkUpdateFromCache$1.t = 0;
                                    firmwareController$checkUpdateFromCache$1.o = zF;
                                    firmwareController$checkUpdateFromCache$1.w = 2;
                                    objO2 = FlowKt.o(flow2, firmwareController$checkUpdateFromCache$1);
                                    coroutineSingletons2 = coroutineSingletons;
                                    if (objO2 == coroutineSingletons2) {
                                        return coroutineSingletons2;
                                    }
                                    obj = objO2;
                                    i3 = 0;
                                    i4 = 0;
                                    try {
                                        z9 = zF;
                                        str4 = str18;
                                        try {
                                            jLongValue2 = ((Number) obj).longValue();
                                            final String str46 = firmwareDevice2.c;
                                            try {
                                                str46.getClass();
                                                str21 = str19;
                                                final Flow data3 = preferenceDataStore.a.getD();
                                                str22 = "FirmwareController";
                                                try {
                                                    Flow<String> flow3 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                                                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                        @SourceDebugExtension
                                                        public final class AnonymousClass2<T> implements FlowCollector {
                                                            public final /* synthetic */ FlowCollector f;
                                                            public final /* synthetic */ String g;

                                                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                                                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                                            public final class AnonymousClass1 extends ContinuationImpl {
                                                                public /* synthetic */ Object i;
                                                                public int j;

                                                                public AnonymousClass1(Continuation continuation) {
                                                                    super(continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    this.i = obj;
                                                                    this.j |= Integer.MIN_VALUE;
                                                                    return AnonymousClass2.this.emit(null, this);
                                                                }
                                                            }

                                                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                                                this.f = flowCollector;
                                                                this.g = str;
                                                            }

                                                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                                            @Override // kotlinx.coroutines.flow.FlowCollector
                                                            public final Object emit(Object obj, Continuation continuation) {
                                                                AnonymousClass1 anonymousClass1;
                                                                if (continuation instanceof AnonymousClass1) {
                                                                    anonymousClass1 = (AnonymousClass1) continuation;
                                                                    int i = anonymousClass1.j;
                                                                    if ((i & Integer.MIN_VALUE) != 0) {
                                                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                                                    } else {
                                                                        anonymousClass1 = new AnonymousClass1(continuation);
                                                                    }
                                                                } else {
                                                                    anonymousClass1 = new AnonymousClass1(continuation);
                                                                }
                                                                Object obj2 = anonymousClass1.i;
                                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                int i2 = anonymousClass1.j;
                                                                if (i2 == 0) {
                                                                    ResultKt.b(obj2);
                                                                    Preferences.Key key = FirmwareRepository.b;
                                                                    Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                                                    anonymousClass1.j = 1;
                                                                    if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                                                        return coroutineSingletons;
                                                                    }
                                                                } else {
                                                                    if (i2 != 1) {
                                                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                                                        return null;
                                                                    }
                                                                    ResultKt.b(obj2);
                                                                }
                                                                return Unit.a;
                                                            }
                                                        }

                                                        @Override // kotlinx.coroutines.flow.Flow
                                                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                                            Object objB = data3.b(new AnonymousClass2(flowCollector, str46), continuation);
                                                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                                                        }
                                                    };
                                                    try {
                                                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                                                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                                                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                                                        firmwareController$checkUpdateFromCache$1.n = z8;
                                                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                                                        firmwareController$checkUpdateFromCache$1.s = i3;
                                                        firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                                                        firmwareController$checkUpdateFromCache$1.o = z9;
                                                        firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                                                        firmwareController$checkUpdateFromCache$1.w = 3;
                                                        objO3 = FlowKt.o(flow3, firmwareController$checkUpdateFromCache$1);
                                                        if (objO3 == coroutineSingletons2) {
                                                            return coroutineSingletons2;
                                                        }
                                                        z10 = z8;
                                                        j = jLongValue2;
                                                        obj2 = objO3;
                                                        z11 = z9;
                                                        i6 = i4;
                                                        firmwareDevice4 = firmwareDevice2;
                                                        j2 = j;
                                                        try {
                                                            str23 = (String) obj2;
                                                            final String str47 = firmwareDevice4.c;
                                                            str47.getClass();
                                                            CoroutineSingletons coroutineSingletons6 = coroutineSingletons2;
                                                            final Flow data4 = preferenceDataStore.a.getD();
                                                            preferenceDataStore2 = preferenceDataStore;
                                                            Flow<String> flow4 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                                                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                                                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                @SourceDebugExtension
                                                                public final class AnonymousClass2<T> implements FlowCollector {
                                                                    public final /* synthetic */ FlowCollector f;
                                                                    public final /* synthetic */ String g;

                                                                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                                                                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                    @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                                                    public final class AnonymousClass1 extends ContinuationImpl {
                                                                        public /* synthetic */ Object i;
                                                                        public int j;

                                                                        public AnonymousClass1(Continuation continuation) {
                                                                            super(continuation);
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            this.i = obj;
                                                                            this.j |= Integer.MIN_VALUE;
                                                                            return AnonymousClass2.this.emit(null, this);
                                                                        }
                                                                    }

                                                                    public AnonymousClass2(FlowCollector flowCollector, String str) {
                                                                        this.f = flowCollector;
                                                                        this.g = str;
                                                                    }

                                                                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                                                    @Override // kotlinx.coroutines.flow.FlowCollector
                                                                    public final Object emit(Object obj, Continuation continuation) {
                                                                        AnonymousClass1 anonymousClass1;
                                                                        if (continuation instanceof AnonymousClass1) {
                                                                            anonymousClass1 = (AnonymousClass1) continuation;
                                                                            int i = anonymousClass1.j;
                                                                            if ((i & Integer.MIN_VALUE) != 0) {
                                                                                anonymousClass1.j = i - Integer.MIN_VALUE;
                                                                            } else {
                                                                                anonymousClass1 = new AnonymousClass1(continuation);
                                                                            }
                                                                        } else {
                                                                            anonymousClass1 = new AnonymousClass1(continuation);
                                                                        }
                                                                        Object obj2 = anonymousClass1.i;
                                                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                        int i2 = anonymousClass1.j;
                                                                        if (i2 == 0) {
                                                                            ResultKt.b(obj2);
                                                                            Preferences.Key key = FirmwareRepository.b;
                                                                            Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                                                            anonymousClass1.j = 1;
                                                                            if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                                                                return coroutineSingletons;
                                                                            }
                                                                        } else {
                                                                            if (i2 != 1) {
                                                                                j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                return null;
                                                                            }
                                                                            ResultKt.b(obj2);
                                                                        }
                                                                        return Unit.a;
                                                                    }
                                                                }

                                                                @Override // kotlinx.coroutines.flow.Flow
                                                                public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                                                    Object objB = data4.b(new AnonymousClass2(flowCollector, str47), continuation);
                                                                    return objB == CoroutineSingletons.f ? objB : Unit.a;
                                                                }
                                                            };
                                                            firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                                                            firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                                                            firmwareController$checkUpdateFromCache$1.k = objectRef;
                                                            firmwareController$checkUpdateFromCache$1.l = str23;
                                                            firmwareController$checkUpdateFromCache$1.n = z10;
                                                            firmwareController$checkUpdateFromCache$1.p = jLongValue;
                                                            firmwareController$checkUpdateFromCache$1.s = i3;
                                                            firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                                                            firmwareController$checkUpdateFromCache$1.o = z11;
                                                            firmwareController$checkUpdateFromCache$1.q = j2;
                                                            firmwareController$checkUpdateFromCache$1.w = 4;
                                                            objO4 = FlowKt.o(flow4, firmwareController$checkUpdateFromCache$1);
                                                            coroutineSingletons3 = coroutineSingletons6;
                                                            if (objO4 == coroutineSingletons3) {
                                                                return coroutineSingletons3;
                                                            }
                                                            objectRef2 = objectRef;
                                                            str24 = str23;
                                                            firmwareDevice5 = firmwareDevice4;
                                                            obj3 = objO4;
                                                            j3 = j2;
                                                            i8 = i6;
                                                            j4 = jLongValue;
                                                            try {
                                                                str25 = (String) obj3;
                                                                final String str48 = firmwareDevice5.c;
                                                                str48.getClass();
                                                                j5 = j3;
                                                                CoroutineSingletons coroutineSingletons7 = coroutineSingletons3;
                                                                preferenceDataStore3 = preferenceDataStore2;
                                                                final Flow data5 = preferenceDataStore3.a.getD();
                                                                Flow<Long> flow5 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                                                                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                    @SourceDebugExtension
                                                                    public final class AnonymousClass2<T> implements FlowCollector {
                                                                        public final /* synthetic */ FlowCollector f;
                                                                        public final /* synthetic */ String g;

                                                                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                                                                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                                                        public final class AnonymousClass1 extends ContinuationImpl {
                                                                            public /* synthetic */ Object i;
                                                                            public int j;

                                                                            public AnonymousClass1(Continuation continuation) {
                                                                                super(continuation);
                                                                            }

                                                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Object invokeSuspend(Object obj) {
                                                                                this.i = obj;
                                                                                this.j |= Integer.MIN_VALUE;
                                                                                return AnonymousClass2.this.emit(null, this);
                                                                            }
                                                                        }

                                                                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                                                                            this.f = flowCollector;
                                                                            this.g = str;
                                                                        }

                                                                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                                                        @Override // kotlinx.coroutines.flow.FlowCollector
                                                                        public final Object emit(Object obj, Continuation continuation) {
                                                                            AnonymousClass1 anonymousClass1;
                                                                            if (continuation instanceof AnonymousClass1) {
                                                                                anonymousClass1 = (AnonymousClass1) continuation;
                                                                                int i = anonymousClass1.j;
                                                                                if ((i & Integer.MIN_VALUE) != 0) {
                                                                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                                                                } else {
                                                                                    anonymousClass1 = new AnonymousClass1(continuation);
                                                                                }
                                                                            } else {
                                                                                anonymousClass1 = new AnonymousClass1(continuation);
                                                                            }
                                                                            Object obj2 = anonymousClass1.i;
                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                            int i2 = anonymousClass1.j;
                                                                            if (i2 == 0) {
                                                                                ResultKt.b(obj2);
                                                                                Preferences.Key key = FirmwareRepository.b;
                                                                                Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                                                                Long l2 = new Long(l != null ? l.longValue() : -1L);
                                                                                anonymousClass1.j = 1;
                                                                                if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                                                                    return coroutineSingletons;
                                                                                }
                                                                            } else {
                                                                                if (i2 != 1) {
                                                                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                    return null;
                                                                                }
                                                                                ResultKt.b(obj2);
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    }

                                                                    @Override // kotlinx.coroutines.flow.Flow
                                                                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                                                        Object objB = data5.b(new AnonymousClass2(flowCollector, str48), continuation);
                                                                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                                                                    }
                                                                };
                                                                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                                                                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                                                                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                                                                firmwareController$checkUpdateFromCache$1.l = str24;
                                                                firmwareController$checkUpdateFromCache$1.m = str25;
                                                                firmwareController$checkUpdateFromCache$1.n = z10;
                                                                firmwareController$checkUpdateFromCache$1.p = j4;
                                                                firmwareController$checkUpdateFromCache$1.s = i3;
                                                                firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                                                                firmwareController$checkUpdateFromCache$1.o = z11;
                                                                z12 = z11;
                                                                str26 = str24;
                                                                firmwareController$checkUpdateFromCache$1.q = j5;
                                                                firmwareController$checkUpdateFromCache$1.w = 5;
                                                                objO5 = FlowKt.o(flow5, firmwareController$checkUpdateFromCache$1);
                                                                coroutineSingletons4 = coroutineSingletons7;
                                                                if (objO5 == coroutineSingletons4) {
                                                                    return coroutineSingletons4;
                                                                }
                                                                boolean z16 = i8 == true ? 1 : 0;
                                                                str27 = str25;
                                                                i9 = z16 ? 1 : 0;
                                                                z13 = z10;
                                                                firmwareCache3 = firmwareCache;
                                                                j6 = j4;
                                                                str28 = str26;
                                                                obj4 = objO5;
                                                                z14 = z12;
                                                                j7 = j5;
                                                                try {
                                                                    j8 = j7;
                                                                    jLongValue3 = ((Number) obj4).longValue();
                                                                    coroutineSingletons5 = coroutineSingletons4;
                                                                    final String str49 = firmwareDevice5.c;
                                                                    str49.getClass();
                                                                    final Flow data6 = preferenceDataStore3.a.getD();
                                                                    Flow<Boolean> flow6 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                                                                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                                                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                        @SourceDebugExtension
                                                                        public final class AnonymousClass2<T> implements FlowCollector {
                                                                            public final /* synthetic */ FlowCollector f;
                                                                            public final /* synthetic */ String g;

                                                                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                                                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                                                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                                                            public final class AnonymousClass1 extends ContinuationImpl {
                                                                                public /* synthetic */ Object i;
                                                                                public int j;

                                                                                public AnonymousClass1(Continuation continuation) {
                                                                                    super(continuation);
                                                                                }

                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                public final Object invokeSuspend(Object obj) {
                                                                                    this.i = obj;
                                                                                    this.j |= Integer.MIN_VALUE;
                                                                                    return AnonymousClass2.this.emit(null, this);
                                                                                }
                                                                            }

                                                                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                                                                this.f = flowCollector;
                                                                                this.g = str;
                                                                            }

                                                                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                                                            @Override // kotlinx.coroutines.flow.FlowCollector
                                                                            public final Object emit(Object obj, Continuation continuation) {
                                                                                AnonymousClass1 anonymousClass1;
                                                                                if (continuation instanceof AnonymousClass1) {
                                                                                    anonymousClass1 = (AnonymousClass1) continuation;
                                                                                    int i = anonymousClass1.j;
                                                                                    if ((i & Integer.MIN_VALUE) != 0) {
                                                                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                                                                    } else {
                                                                                        anonymousClass1 = new AnonymousClass1(continuation);
                                                                                    }
                                                                                } else {
                                                                                    anonymousClass1 = new AnonymousClass1(continuation);
                                                                                }
                                                                                Object obj2 = anonymousClass1.i;
                                                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                                int i2 = anonymousClass1.j;
                                                                                if (i2 == 0) {
                                                                                    ResultKt.b(obj2);
                                                                                    Preferences.Key key = FirmwareRepository.b;
                                                                                    Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                                                                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                                                                    anonymousClass1.j = 1;
                                                                                    if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                                                                        return coroutineSingletons;
                                                                                    }
                                                                                } else {
                                                                                    if (i2 != 1) {
                                                                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                        return null;
                                                                                    }
                                                                                    ResultKt.b(obj2);
                                                                                }
                                                                                return Unit.a;
                                                                            }
                                                                        }

                                                                        @Override // kotlinx.coroutines.flow.Flow
                                                                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                                                            Object objB = data6.b(new AnonymousClass2(flowCollector, str49), continuation);
                                                                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                                                                        }
                                                                    };
                                                                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                                                                    firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                                                                    firmwareController$checkUpdateFromCache$1.k = objectRef2;
                                                                    firmwareController$checkUpdateFromCache$1.l = str28;
                                                                    firmwareController$checkUpdateFromCache$1.m = str27;
                                                                    firmwareController$checkUpdateFromCache$1.n = z13;
                                                                    firmwareController$checkUpdateFromCache$1.p = j6;
                                                                    firmwareController$checkUpdateFromCache$1.s = i3;
                                                                    firmwareController$checkUpdateFromCache$1.t = i9;
                                                                    firmwareController$checkUpdateFromCache$1.o = z14;
                                                                    firmwareController$checkUpdateFromCache$1.q = j8;
                                                                    firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                                                                    firmwareController$checkUpdateFromCache$1.w = 6;
                                                                    objO6 = FlowKt.o(flow6, firmwareController$checkUpdateFromCache$1);
                                                                    if (objO6 == coroutineSingletons5) {
                                                                        return coroutineSingletons5;
                                                                    }
                                                                    i11 = i3;
                                                                    j9 = j8;
                                                                    firmwareDevice2 = firmwareDevice5;
                                                                    i12 = i9;
                                                                    obj5 = objO6;
                                                                    j10 = jLongValue3;
                                                                    objectRef = objectRef2;
                                                                    firmwareCache = firmwareCache3;
                                                                    try {
                                                                        zBooleanValue = ((Boolean) obj5).booleanValue();
                                                                        Json json3 = FirmwareUtils.a;
                                                                        String str50 = Path.g;
                                                                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                                                                        if (str28 != null) {
                                                                            try {
                                                                                boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                                                                            } catch (Exception e) {
                                                                                e = e;
                                                                                r12 = i12;
                                                                                str3 = str22;
                                                                                str2 = str4;
                                                                                r11 = r12;
                                                                                i = 1;
                                                                                r10 = r11;
                                                                                Log.e(str3, "checkUpdateFromCache failed", e);
                                                                                firmwareDevice2 = firmwareDevice2;
                                                                                r7 = r10;
                                                                                i2 = i;
                                                                                r6 = r7;
                                                                                if (i2 != 0) {
                                                                                    r3 = i;
                                                                                } else {
                                                                                    r3 = 0;
                                                                                }
                                                                                if (r6 != 0) {
                                                                                    r4 = i;
                                                                                } else {
                                                                                    r4 = 0;
                                                                                }
                                                                                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                                if (firmwareUpgradeData2 != null) {
                                                                                    str29 = firmwareUpgradeData2.a;
                                                                                } else {
                                                                                    str29 = null;
                                                                                }
                                                                                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                                if (i2 != 0) {
                                                                                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 0));
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 6));
                                                                                } else if (r6 != 0) {
                                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                    firmwareController.h(firmwareDevice2);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                                } else {
                                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                    firmwareController.h(firmwareDevice2);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                                }
                                                                                return Unit.a;
                                                                            }
                                                                        } else {
                                                                            boolValueOf = null;
                                                                        }
                                                                        if (str27 != null) {
                                                                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                                                                        } else {
                                                                            boolValueOf2 = null;
                                                                        }
                                                                        if (firmwareUpgradeDataG3 != null) {
                                                                            str31 = firmwareUpgradeDataG3.a;
                                                                        } else {
                                                                            str31 = null;
                                                                        }
                                                                        if (firmwareUpgradeDataG3 != null) {
                                                                            str32 = firmwareUpgradeDataG3.h;
                                                                        } else {
                                                                            str32 = null;
                                                                        }
                                                                        i14 = i12;
                                                                        try {
                                                                            str33 = str27;
                                                                            str3 = str22;
                                                                            try {
                                                                                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                                                                                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                                                                                Log.i(str3, str + zB);
                                                                                if (zB) {
                                                                                    f2 = j9;
                                                                                    try {
                                                                                        f3 = firmwareDevice2.g;
                                                                                        if (f2 > f3) {
                                                                                            z15 = true;
                                                                                        } else {
                                                                                            z15 = false;
                                                                                        }
                                                                                        try {
                                                                                            StringBuilder sb = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                                                                                            sb.append(j9);
                                                                                            sb.append(str21);
                                                                                            sb.append(f3);
                                                                                            str34 = str4;
                                                                                            try {
                                                                                                sb.append(str34);
                                                                                                sb.append(z15);
                                                                                                Log.i(str3, sb.toString());
                                                                                                String strH = FirmwareUtils.h(String.valueOf(j9));
                                                                                                if (j10 <= 0) {
                                                                                                    dRint = 0.0d;
                                                                                                } else {
                                                                                                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                                                                                                }
                                                                                                double d2 = dRint;
                                                                                                if (firmwareUpgradeDataG3 != null || (str41 = firmwareUpgradeDataG3.c) == null) {
                                                                                                    str35 = str33;
                                                                                                } else {
                                                                                                    str35 = str41;
                                                                                                }
                                                                                                if (firmwareUpgradeDataG3 != null) {
                                                                                                    str36 = firmwareUpgradeDataG3.d;
                                                                                                } else {
                                                                                                    str36 = null;
                                                                                                }
                                                                                                if (str36 == null) {
                                                                                                    str37 = "";
                                                                                                } else {
                                                                                                    str37 = str36;
                                                                                                }
                                                                                                if (firmwareUpgradeDataG3 != null) {
                                                                                                    str38 = firmwareUpgradeDataG3.e;
                                                                                                } else {
                                                                                                    str38 = null;
                                                                                                }
                                                                                                if (str38 == null) {
                                                                                                    str39 = "";
                                                                                                } else {
                                                                                                    str39 = str38;
                                                                                                }
                                                                                                if (firmwareUpgradeDataG3 != null) {
                                                                                                    map = firmwareUpgradeDataG3.g;
                                                                                                } else {
                                                                                                    map = null;
                                                                                                }
                                                                                                if (firmwareUpgradeDataG3 != null || (str40 = firmwareUpgradeDataG3.h) == null) {
                                                                                                    strValueOf = String.valueOf(j9);
                                                                                                } else {
                                                                                                    strValueOf = FirmwareUtils.h(str40);
                                                                                                }
                                                                                                objectRef.f = new FirmwareUpgradeData(strH, d2, str35, str37, str39, zBooleanValue, map, strValueOf);
                                                                                                i2 = i11;
                                                                                                str2 = str34;
                                                                                                firmwareDevice2 = firmwareDevice2;
                                                                                                z6 = z15;
                                                                                                i = 1;
                                                                                                r6 = z6;
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                str2 = str34;
                                                                                                r11 = z15 ? 1 : 0;
                                                                                                i = 1;
                                                                                                r10 = r11;
                                                                                                Log.e(str3, "checkUpdateFromCache failed", e);
                                                                                                firmwareDevice2 = firmwareDevice2;
                                                                                                r7 = r10;
                                                                                                i2 = i;
                                                                                                r6 = r7;
                                                                                            }
                                                                                        } catch (Exception e3) {
                                                                                            e = e3;
                                                                                            str34 = str4;
                                                                                        }
                                                                                    } catch (Exception e4) {
                                                                                        e = e4;
                                                                                        r11 = i14 == true ? 1 : 0;
                                                                                        str2 = str4;
                                                                                    }
                                                                                } else {
                                                                                    str30 = str4;
                                                                                    try {
                                                                                        String str51 = firmwareDevice2.c;
                                                                                        if (str28 != null) {
                                                                                            i = 1;
                                                                                            try {
                                                                                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                                                                                            } catch (Exception e5) {
                                                                                                e = e5;
                                                                                                r10 = i14;
                                                                                                str2 = str30;
                                                                                                Log.e(str3, "checkUpdateFromCache failed", e);
                                                                                                firmwareDevice2 = firmwareDevice2;
                                                                                                r7 = r10;
                                                                                            }
                                                                                        } else {
                                                                                            i = 1;
                                                                                            boolValueOf3 = null;
                                                                                        }
                                                                                        BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str51 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                                                                                        r7 = i14 == true ? 1 : 0;
                                                                                        str2 = str30;
                                                                                        firmwareDevice2 = firmwareDevice2;
                                                                                    } catch (Exception e6) {
                                                                                        e = e6;
                                                                                        i = 1;
                                                                                        r10 = i14;
                                                                                        str2 = str30;
                                                                                        Log.e(str3, "checkUpdateFromCache failed", e);
                                                                                        firmwareDevice2 = firmwareDevice2;
                                                                                        r7 = r10;
                                                                                        i2 = i;
                                                                                        r6 = r7;
                                                                                        if (i2 != 0) {
                                                                                            r3 = i;
                                                                                        } else {
                                                                                            r3 = 0;
                                                                                        }
                                                                                        if (r6 != 0) {
                                                                                            r4 = i;
                                                                                        } else {
                                                                                            r4 = 0;
                                                                                        }
                                                                                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                                        if (firmwareUpgradeData2 != null) {
                                                                                            str29 = firmwareUpgradeData2.a;
                                                                                        } else {
                                                                                            str29 = null;
                                                                                        }
                                                                                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                                        if (i2 != 0) {
                                                                                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                                            firmwareController.m(new h6(firmwareDevice2, 0));
                                                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                                            firmwareController.m(new h6(firmwareDevice2, 6));
                                                                                        } else if (r6 != 0) {
                                                                                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                            firmwareController.h(firmwareDevice2);
                                                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                            firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                            firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                            firmwareController.u(firmwareDevice2, null, false);
                                                                                        } else {
                                                                                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                            firmwareController.h(firmwareDevice2);
                                                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                            firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                            firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                            firmwareController.u(firmwareDevice2, null, false);
                                                                                        }
                                                                                        return Unit.a;
                                                                                    }
                                                                                    i2 = i;
                                                                                    r6 = r7;
                                                                                }
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                str30 = str4;
                                                                                i = 1;
                                                                                r10 = i14;
                                                                                str2 = str30;
                                                                                Log.e(str3, "checkUpdateFromCache failed", e);
                                                                                firmwareDevice2 = firmwareDevice2;
                                                                                r7 = r10;
                                                                                i2 = i;
                                                                                r6 = r7;
                                                                                if (i2 != 0) {
                                                                                    r3 = i;
                                                                                } else {
                                                                                    r3 = 0;
                                                                                }
                                                                                if (r6 != 0) {
                                                                                    r4 = i;
                                                                                } else {
                                                                                    r4 = 0;
                                                                                }
                                                                                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                                if (firmwareUpgradeData2 != null) {
                                                                                    str29 = firmwareUpgradeData2.a;
                                                                                } else {
                                                                                    str29 = null;
                                                                                }
                                                                                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                                if (i2 != 0) {
                                                                                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 0));
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 6));
                                                                                } else if (r6 != 0) {
                                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                    firmwareController.h(firmwareDevice2);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                                } else {
                                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                    firmwareController.h(firmwareDevice2);
                                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                                }
                                                                                return Unit.a;
                                                                            }
                                                                        } catch (Exception e8) {
                                                                            e = e8;
                                                                            str3 = str22;
                                                                            str30 = str4;
                                                                            i = 1;
                                                                            r10 = i14;
                                                                            str2 = str30;
                                                                            Log.e(str3, "checkUpdateFromCache failed", e);
                                                                            firmwareDevice2 = firmwareDevice2;
                                                                            r7 = r10;
                                                                            i2 = i;
                                                                            r6 = r7;
                                                                            if (i2 != 0) {
                                                                                r3 = i;
                                                                            } else {
                                                                                r3 = 0;
                                                                            }
                                                                            if (r6 != 0) {
                                                                                r4 = i;
                                                                            } else {
                                                                                r4 = 0;
                                                                            }
                                                                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                            if (firmwareUpgradeData2 != null) {
                                                                                str29 = firmwareUpgradeData2.a;
                                                                            } else {
                                                                                str29 = null;
                                                                            }
                                                                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                            if (i2 != 0) {
                                                                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                                firmwareController.m(new h6(firmwareDevice2, 0));
                                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                                firmwareController.m(new h6(firmwareDevice2, 6));
                                                                            } else if (r6 != 0) {
                                                                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                firmwareController.h(firmwareDevice2);
                                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                firmwareController.u(firmwareDevice2, null, false);
                                                                            } else {
                                                                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                                firmwareController.h(firmwareDevice2);
                                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                                firmwareController.m(new h6(firmwareDevice2, 8));
                                                                                firmwareController.m(new h6(firmwareDevice2, 9));
                                                                                firmwareController.u(firmwareDevice2, null, false);
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    } catch (Exception e9) {
                                                                        e = e9;
                                                                        i14 = i12;
                                                                    }
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    str3 = str22;
                                                                    str2 = str4;
                                                                    i = 1;
                                                                    firmwareDevice2 = firmwareDevice5;
                                                                    i10 = i9;
                                                                    firmwareCache = firmwareCache3;
                                                                    objectRef = objectRef2;
                                                                    r10 = i10;
                                                                    Log.e(str3, "checkUpdateFromCache failed", e);
                                                                    firmwareDevice2 = firmwareDevice2;
                                                                    r7 = r10;
                                                                    i2 = i;
                                                                    r6 = r7;
                                                                    if (i2 != 0) {
                                                                        r3 = i;
                                                                    } else {
                                                                        r3 = 0;
                                                                    }
                                                                    if (r6 != 0) {
                                                                        r4 = i;
                                                                    } else {
                                                                        r4 = 0;
                                                                    }
                                                                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                    if (firmwareUpgradeData2 != null) {
                                                                        str29 = firmwareUpgradeData2.a;
                                                                    } else {
                                                                        str29 = null;
                                                                    }
                                                                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                    if (i2 != 0) {
                                                                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                        firmwareController.m(new h6(firmwareDevice2, 0));
                                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                        firmwareController.m(new h6(firmwareDevice2, 6));
                                                                    } else if (r6 != 0) {
                                                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                        firmwareController.h(firmwareDevice2);
                                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                                                        firmwareController.u(firmwareDevice2, null, false);
                                                                    } else {
                                                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                        firmwareController.h(firmwareDevice2);
                                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                                                        firmwareController.u(firmwareDevice2, null, false);
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                str3 = str22;
                                                                str2 = str4;
                                                                i = 1;
                                                                firmwareDevice2 = firmwareDevice5;
                                                                i10 = i8;
                                                                objectRef = objectRef2;
                                                                r10 = i10;
                                                                Log.e(str3, "checkUpdateFromCache failed", e);
                                                                firmwareDevice2 = firmwareDevice2;
                                                                r7 = r10;
                                                                i2 = i;
                                                                r6 = r7;
                                                                if (i2 != 0) {
                                                                    r3 = i;
                                                                } else {
                                                                    r3 = 0;
                                                                }
                                                                if (r6 != 0) {
                                                                    r4 = i;
                                                                } else {
                                                                    r4 = 0;
                                                                }
                                                                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                                if (firmwareUpgradeData2 != null) {
                                                                    str29 = firmwareUpgradeData2.a;
                                                                } else {
                                                                    str29 = null;
                                                                }
                                                                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                                if (i2 != 0) {
                                                                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                    firmwareController.m(new h6(firmwareDevice2, 0));
                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                    firmwareController.m(new h6(firmwareDevice2, 6));
                                                                } else if (r6 != 0) {
                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                    firmwareController.h(firmwareDevice2);
                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                } else {
                                                                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                    firmwareController.h(firmwareDevice2);
                                                                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                    firmwareController.m(new h6(firmwareDevice2, 8));
                                                                    firmwareController.m(new h6(firmwareDevice2, 9));
                                                                    firmwareController.u(firmwareDevice2, null, false);
                                                                }
                                                                return Unit.a;
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            str3 = str22;
                                                            str2 = str4;
                                                            i = 1;
                                                            firmwareDevice2 = firmwareDevice4;
                                                            r10 = i6;
                                                            Log.e(str3, "checkUpdateFromCache failed", e);
                                                            firmwareDevice2 = firmwareDevice2;
                                                            r7 = r10;
                                                            i2 = i;
                                                            r6 = r7;
                                                            if (i2 != 0) {
                                                                r3 = i;
                                                            } else {
                                                                r3 = 0;
                                                            }
                                                            if (r6 != 0) {
                                                                r4 = i;
                                                            } else {
                                                                r4 = 0;
                                                            }
                                                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                            if (firmwareUpgradeData2 != null) {
                                                                str29 = firmwareUpgradeData2.a;
                                                            } else {
                                                                str29 = null;
                                                            }
                                                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                            if (i2 != 0) {
                                                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                                firmwareController.m(new h6(firmwareDevice2, 0));
                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                                firmwareController.m(new h6(firmwareDevice2, 6));
                                                            } else if (r6 != 0) {
                                                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                firmwareController.h(firmwareDevice2);
                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                firmwareController.m(new h6(firmwareDevice2, 8));
                                                                firmwareController.m(new h6(firmwareDevice2, 9));
                                                                firmwareController.u(firmwareDevice2, null, false);
                                                            } else {
                                                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                                firmwareController.h(firmwareDevice2);
                                                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                                firmwareController.m(new h6(firmwareDevice2, 8));
                                                                firmwareController.m(new h6(firmwareDevice2, 9));
                                                                firmwareController.u(firmwareDevice2, null, false);
                                                            }
                                                            return Unit.a;
                                                        }
                                                    } catch (Exception e13) {
                                                        e = e13;
                                                        str3 = str22;
                                                        str2 = str4;
                                                        i = 1;
                                                        firmwareDevice2 = firmwareDevice2;
                                                        r10 = i4;
                                                        Log.e(str3, "checkUpdateFromCache failed", e);
                                                        firmwareDevice2 = firmwareDevice2;
                                                        r7 = r10;
                                                        i2 = i;
                                                        r6 = r7;
                                                        if (i2 != 0) {
                                                            r3 = i;
                                                        } else {
                                                            r3 = 0;
                                                        }
                                                        if (r6 != 0) {
                                                            r4 = i;
                                                        } else {
                                                            r4 = 0;
                                                        }
                                                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                        if (firmwareUpgradeData2 != null) {
                                                            str29 = firmwareUpgradeData2.a;
                                                        } else {
                                                            str29 = null;
                                                        }
                                                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                        if (i2 != 0) {
                                                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                            firmwareController.m(new h6(firmwareDevice2, 0));
                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                            firmwareController.m(new h6(firmwareDevice2, 6));
                                                        } else if (r6 != 0) {
                                                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                            firmwareController.h(firmwareDevice2);
                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                            firmwareController.m(new h6(firmwareDevice2, 8));
                                                            firmwareController.m(new h6(firmwareDevice2, 9));
                                                            firmwareController.u(firmwareDevice2, null, false);
                                                        } else {
                                                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                            firmwareController.h(firmwareDevice2);
                                                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                            firmwareController.m(new h6(firmwareDevice2, 8));
                                                            firmwareController.m(new h6(firmwareDevice2, 9));
                                                            firmwareController.u(firmwareDevice2, null, false);
                                                        }
                                                        return Unit.a;
                                                    }
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    str3 = str22;
                                                    str2 = str4;
                                                    i = 1;
                                                    firmwareDevice2 = firmwareDevice2;
                                                    r10 = i4;
                                                    Log.e(str3, "checkUpdateFromCache failed", e);
                                                    firmwareDevice2 = firmwareDevice2;
                                                    r7 = r10;
                                                    i2 = i;
                                                    r6 = r7;
                                                    if (i2 != 0) {
                                                        r3 = i;
                                                    } else {
                                                        r3 = 0;
                                                    }
                                                    if (r6 != 0) {
                                                        r4 = i;
                                                    } else {
                                                        r4 = 0;
                                                    }
                                                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                                    if (firmwareUpgradeData2 != null) {
                                                        str29 = firmwareUpgradeData2.a;
                                                    } else {
                                                        str29 = null;
                                                    }
                                                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                                    if (i2 != 0) {
                                                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                                        firmwareController.m(new h6(firmwareDevice2, 0));
                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                                        firmwareController.m(new h6(firmwareDevice2, 6));
                                                    } else if (r6 != 0) {
                                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                        firmwareController.h(firmwareDevice2);
                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                                        firmwareController.u(firmwareDevice2, null, false);
                                                    } else {
                                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                                        firmwareController.h(firmwareDevice2);
                                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                                        firmwareController.u(firmwareDevice2, null, false);
                                                    }
                                                    return Unit.a;
                                                }
                                            } catch (Exception e15) {
                                                e = e15;
                                                str3 = "FirmwareController";
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            str3 = "FirmwareController";
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        str2 = str18;
                                        str3 = "FirmwareController";
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    str2 = str18;
                                    i = 1;
                                    firmwareDevice2 = firmwareDevice2;
                                    r10 = 0;
                                    Log.e(str3, "checkUpdateFromCache failed", e);
                                    firmwareDevice2 = firmwareDevice2;
                                    r7 = r10;
                                    i2 = i;
                                    r6 = r7;
                                    if (i2 != 0) {
                                        r3 = i;
                                    } else {
                                        r3 = 0;
                                    }
                                    if (r6 != 0) {
                                        r4 = i;
                                    } else {
                                        r4 = 0;
                                    }
                                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                                    if (firmwareUpgradeData2 != null) {
                                        str29 = firmwareUpgradeData2.a;
                                    } else {
                                        str29 = null;
                                    }
                                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                                    if (i2 != 0) {
                                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                        firmwareController.m(new h6(firmwareDevice2, 0));
                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                        firmwareController.m(new h6(firmwareDevice2, 6));
                                    } else if (r6 != 0) {
                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                        firmwareController.h(firmwareDevice2);
                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                        firmwareController.u(firmwareDevice2, null, false);
                                    } else {
                                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                        firmwareController.h(firmwareDevice2);
                                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                        firmwareController.m(new h6(firmwareDevice2, 8));
                                        firmwareController.m(new h6(firmwareDevice2, 9));
                                        firmwareController.u(firmwareDevice2, null, false);
                                    }
                                    return Unit.a;
                                }
                            } catch (Exception e19) {
                                e = e19;
                                str2 = str18;
                            }
                            break;
                        } else {
                            try {
                                String str52 = Path.g;
                                firmwareUpgradeDataG = FirmwareUtils.g(Path.Companion.a(strU2, false));
                                if (firmwareUpgradeDataG != null) {
                                    try {
                                        str12 = firmwareUpgradeDataG.d;
                                    } catch (Exception e20) {
                                        e = e20;
                                        str2 = str4;
                                        r11 = 0;
                                        i = 1;
                                        r10 = r11;
                                        Log.e(str3, "checkUpdateFromCache failed", e);
                                        firmwareDevice2 = firmwareDevice2;
                                        r7 = r10;
                                        i2 = i;
                                        r6 = r7;
                                    }
                                } else {
                                    str12 = null;
                                }
                                if (firmwareUpgradeDataG != null) {
                                    str13 = firmwareUpgradeDataG.a;
                                } else {
                                    str13 = null;
                                }
                                if (firmwareUpgradeDataG != null) {
                                    str14 = firmwareUpgradeDataG.h;
                                } else {
                                    str14 = null;
                                }
                                if (str12 != null || StringsKt.B(str12)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                boolean z17 = !z4;
                                if (firmwareUpgradeDataG != null) {
                                    d = new Double(firmwareUpgradeDataG.b);
                                } else {
                                    d = null;
                                }
                                Log.i("FirmwareController", str9 + str13 + ", versionName=" + str14 + ", sha256Present=" + z17 + ", size=" + d);
                                zC = FirmwareUtils.c(Path.Companion.a(strU, false), str12);
                                StringBuilder sb2 = new StringBuilder(str8);
                                sb2.append(zC);
                                Log.i("FirmwareController", sb2.toString());
                                if (zC) {
                                    objectRef.f = firmwareUpgradeDataG;
                                    if (firmwareUpgradeDataG != null || (str17 = firmwareUpgradeDataG.a) == null || (fC0 = StringsKt.c0(str17)) == null) {
                                        fFloatValue = 0.0f;
                                    } else {
                                        fFloatValue = fC0.floatValue();
                                    }
                                    if (fFloatValue > f) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (firmwareUpgradeDataG != null) {
                                        try {
                                            str15 = firmwareUpgradeDataG.a;
                                        } catch (Exception e21) {
                                            e = e21;
                                            r12 = z7;
                                            firmwareDevice2 = firmwareDevice2;
                                            str3 = "FirmwareController";
                                            str2 = str4;
                                            r11 = r12;
                                            i = 1;
                                            r10 = r11;
                                            Log.e(str3, "checkUpdateFromCache failed", e);
                                            firmwareDevice2 = firmwareDevice2;
                                            r7 = r10;
                                            i2 = i;
                                            r6 = r7;
                                        }
                                    } else {
                                        str15 = null;
                                    }
                                    try {
                                        StringBuilder sb3 = new StringBuilder("checkUpdateFromCache: asset versionCompare target=");
                                        sb3.append(str15);
                                        sb3.append(", current=");
                                        sb3.append(f);
                                        str16 = str4;
                                        try {
                                            sb3.append(str16);
                                            sb3.append(z7);
                                            Log.i("FirmwareController", sb3.toString());
                                            str3 = "FirmwareController";
                                            i2 = 0;
                                            i = 1;
                                            r6 = z7;
                                            str2 = str16;
                                        } catch (Exception e22) {
                                            e = e22;
                                            r13 = z7;
                                            firmwareDevice2 = firmwareDevice2;
                                            str2 = str16;
                                            str3 = "FirmwareController";
                                            r11 = r13;
                                            i = 1;
                                            r10 = r11;
                                            Log.e(str3, "checkUpdateFromCache failed", e);
                                            firmwareDevice2 = firmwareDevice2;
                                            r7 = r10;
                                            i2 = i;
                                            r6 = r7;
                                        }
                                    } catch (Exception e23) {
                                        e = e23;
                                        str16 = str4;
                                    }
                                    break;
                                } else {
                                    str11 = str4;
                                    if (str12 != null) {
                                        try {
                                            if (StringsKt.B(str12)) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            StringBuilder sb4 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                                            sb4.append(strU);
                                            sb4.append(", checksumPresent=");
                                            sb4.append(!z5);
                                            Log.e("FirmwareController", sb4.toString(), null);
                                            str2 = str11;
                                            str3 = "FirmwareController";
                                            i2 = 1;
                                            z6 = false;
                                            i = 1;
                                            r6 = z6;
                                        } catch (Exception e24) {
                                            e = e24;
                                            str2 = str11;
                                            r11 = 0;
                                            i = 1;
                                            r10 = r11;
                                            Log.e(str3, "checkUpdateFromCache failed", e);
                                            firmwareDevice2 = firmwareDevice2;
                                            r7 = r10;
                                            i2 = i;
                                            r6 = r7;
                                        }
                                    } else {
                                        z5 = true;
                                        StringBuilder sb5 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                                        sb5.append(strU);
                                        sb5.append(", checksumPresent=");
                                        sb5.append(!z5);
                                        Log.e("FirmwareController", sb5.toString(), null);
                                        str2 = str11;
                                        str3 = "FirmwareController";
                                        i2 = 1;
                                        z6 = false;
                                        i = 1;
                                        r6 = z6;
                                    }
                                }
                            } catch (Exception e25) {
                                e = e25;
                                str11 = str4;
                            }
                        }
                    } catch (Exception e26) {
                        e = e26;
                        str2 = str4;
                    }
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0 || (obj6 = objectRef.f) == null) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: update available from cache, version=" + ((FirmwareUpgradeData) obj6).a);
                        firmwareController.u(firmwareDevice2, (FirmwareUpgradeData) objectRef.f, false);
                        LinkedHashMap linkedHashMap = firmwareController.p;
                        CommonBluetoothDevice commonBluetoothDevice = firmwareDevice2.a;
                        CommonBluetoothDevice commonBluetoothDevice2 = firmwareDevice2.a;
                        linkedHashMap.put(commonBluetoothDevice.a, objectRef.f);
                        firmwareController.o.put(commonBluetoothDevice2.a, firmwareCache.a);
                        firmwareController.v(commonBluetoothDevice2.a, OTAFirmwareState.h);
                        firmwareController.m(new q1(firmwareDevice2, 16, objectRef));
                        firmwareController.v(commonBluetoothDevice2.a, OTAFirmwareState.k);
                        firmwareController.m(new h6(firmwareDevice2, 7));
                    }
                    return Unit.a;
                case 1:
                    z2 = firmwareController$checkUpdateFromCache$1.n;
                    firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                    ResultKt.b(obj);
                    objO = obj;
                    jLongValue = ((Number) objO).longValue();
                    String str410 = firmwareDevice2.c;
                    f = firmwareDevice2.g;
                    firmwareController$checkUpdateFromCache$2 = firmwareController$checkUpdateFromCache$1;
                    str4 = ", isAvailable=";
                    Log.i("FirmwareController", "checkUpdateFromCache: model=" + str410 + ", currentVersion=" + f + ", lastDownloadedVersion=" + jLongValue + ", checkAssets=" + z2);
                    Json json4 = FirmwareUtils.a;
                    firmwareAssetPathsD = FirmwareUtils.d(androidResourceReader, firmwareDevice2);
                    String str411 = firmwareAssetPathsD.c;
                    z3 = z2;
                    pathH = path.h("firmware").h(firmwareAssetPathsD.d);
                    jvmSystemFileSystem = FileSystem.f;
                    if (!jvmSystemFileSystem.i(pathH)) {
                        jvmSystemFileSystem.d(pathH);
                    }
                    pathH2 = pathH.h("OTA.bin");
                    pathH3 = pathH.h("upgrade.json");
                    str5 = str411 + "/OTA.bin";
                    str6 = str411 + "/upgrade.json";
                    if (firmwareAssetPathsD.g) {
                        if (jvmSystemFileSystem.i(pathH2)) {
                            BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache directory is empty");
                            str7 = "checkUpdateFromCache: source=";
                            str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                            str9 = "checkUpdateFromCache: asset metadata version=";
                        } else {
                            BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache found!!");
                            strA = androidResourceReader.a(str6);
                            if (strA == null) {
                                strA = "";
                            }
                            str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                            firmwareUpgradeDataG2 = FirmwareUtils.g(pathH3);
                            str9 = "checkUpdateFromCache: asset metadata version=";
                            Json json5 = FirmwareUtils.a;
                            json5.getClass();
                            str7 = "checkUpdateFromCache: source=";
                            firmwareUpgradeData = (FirmwareUpgradeData) json5.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
                            if (firmwareUpgradeDataG2 != null) {
                                fFloatValue2 = jLongValue;
                            } else {
                                fFloatValue2 = jLongValue;
                            }
                            if (z3) {
                                fC1 = StringsKt.c0(firmwareUpgradeData.a);
                                if (fC1 != null) {
                                    fFloatValue3 = fC1.floatValue();
                                } else {
                                    fFloatValue3 = 0.0f;
                                }
                                if (fFloatValue3 > fFloatValue2) {
                                }
                            }
                        }
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: copying assets to cache");
                        sourceB = androidResourceReader.b(str5);
                        if (sourceB != null) {
                            realBufferedSinkB2 = Okio.b(jvmSystemFileSystem.M(pathH2, false));
                            realBufferedSinkB2.Y0(sourceB);
                            realBufferedSinkB2.close();
                            sourceB.close();
                        }
                        sourceB2 = androidResourceReader.b(str6);
                        if (sourceB2 != null) {
                            realBufferedSinkB = Okio.b(jvmSystemFileSystem.M(pathH3, false));
                            realBufferedSinkB.Y0(sourceB2);
                            realBufferedSinkB.close();
                            sourceB2.close();
                        }
                    } else {
                        str7 = "checkUpdateFromCache: source=";
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        str9 = "checkUpdateFromCache: asset metadata version=";
                    }
                    strU = pathH2.f.u();
                    strU2 = pathH3.f.u();
                    firmwareCache = new FirmwareCache(strU, strU2);
                    Log.i("FirmwareController", "checkUpdateFromCache: resolved cache paths bin=" + strU + ", upgradeJson=" + strU2);
                    objectRef = new Ref.ObjectRef();
                    zF = FirmwareUtils.f(androidResourceReader, firmwareDevice2, path);
                    if (zF) {
                        str10 = "assets";
                    } else {
                        str10 = "downloaded-cache";
                    }
                    Log.i("FirmwareController", str7.concat(str10));
                    if (zF) {
                        str18 = str4;
                        str19 = ", current=";
                        final String str412 = firmwareDevice2.c;
                        str412.getClass();
                        preferenceDataStore = preferenceDataStore4;
                        final Flow data7 = preferenceDataStore.a.getD();
                        Flow<Long> flow7 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                        Long l2 = new Long(l != null ? l.longValue() : -1L);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data7.b(new AnonymousClass2(flowCollector, str412), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1 = firmwareController$checkUpdateFromCache$2;
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        z8 = z3;
                        firmwareController$checkUpdateFromCache$1.n = z8;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = 0;
                        firmwareController$checkUpdateFromCache$1.t = 0;
                        firmwareController$checkUpdateFromCache$1.o = zF;
                        firmwareController$checkUpdateFromCache$1.w = 2;
                        objO2 = FlowKt.o(flow7, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons2 = coroutineSingletons;
                        if (objO2 == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                        obj = objO2;
                        i3 = 0;
                        i4 = 0;
                        z9 = zF;
                        str4 = str18;
                        jLongValue2 = ((Number) obj).longValue();
                        final String str413 = firmwareDevice2.c;
                        str413.getClass();
                        str21 = str19;
                        final Flow data8 = preferenceDataStore.a.getD();
                        str22 = "FirmwareController";
                        Flow<String> flow8 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data8.b(new AnonymousClass2(flowCollector, str413), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        firmwareController$checkUpdateFromCache$1.n = z8;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z9;
                        firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                        firmwareController$checkUpdateFromCache$1.w = 3;
                        objO3 = FlowKt.o(flow8, firmwareController$checkUpdateFromCache$1);
                        if (objO3 == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                        z10 = z8;
                        j = jLongValue2;
                        obj2 = objO3;
                        z11 = z9;
                        i6 = i4;
                        firmwareDevice4 = firmwareDevice2;
                        j2 = j;
                        str23 = (String) obj2;
                        final String str414 = firmwareDevice4.c;
                        str414.getClass();
                        CoroutineSingletons coroutineSingletons8 = coroutineSingletons2;
                        final Flow data9 = preferenceDataStore.a.getD();
                        preferenceDataStore2 = preferenceDataStore;
                        Flow<String> flow9 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data9.b(new AnonymousClass2(flowCollector, str414), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        firmwareController$checkUpdateFromCache$1.l = str23;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        firmwareController$checkUpdateFromCache$1.q = j2;
                        firmwareController$checkUpdateFromCache$1.w = 4;
                        objO4 = FlowKt.o(flow9, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons3 = coroutineSingletons8;
                        if (objO4 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        objectRef2 = objectRef;
                        str24 = str23;
                        firmwareDevice5 = firmwareDevice4;
                        obj3 = objO4;
                        j3 = j2;
                        i8 = i6;
                        j4 = jLongValue;
                        str25 = (String) obj3;
                        final String str415 = firmwareDevice5.c;
                        str415.getClass();
                        j5 = j3;
                        CoroutineSingletons coroutineSingletons9 = coroutineSingletons3;
                        preferenceDataStore3 = preferenceDataStore2;
                        final Flow data10 = preferenceDataStore3.a.getD();
                        Flow<Long> flow10 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                        Long l2 = new Long(l != null ? l.longValue() : -1L);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data10.b(new AnonymousClass2(flowCollector, str415), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str24;
                        firmwareController$checkUpdateFromCache$1.m = str25;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = j4;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        z12 = z11;
                        str26 = str24;
                        firmwareController$checkUpdateFromCache$1.q = j5;
                        firmwareController$checkUpdateFromCache$1.w = 5;
                        objO5 = FlowKt.o(flow10, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons4 = coroutineSingletons9;
                        if (objO5 == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        boolean z18 = i8 == true ? 1 : 0;
                        str27 = str25;
                        i9 = z18 ? 1 : 0;
                        z13 = z10;
                        firmwareCache3 = firmwareCache;
                        j6 = j4;
                        str28 = str26;
                        obj4 = objO5;
                        z14 = z12;
                        j7 = j5;
                        j8 = j7;
                        jLongValue3 = ((Number) obj4).longValue();
                        coroutineSingletons5 = coroutineSingletons4;
                        final String str416 = firmwareDevice5.c;
                        str416.getClass();
                        final Flow data11 = preferenceDataStore3.a.getD();
                        Flow<Boolean> flow11 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data11.b(new AnonymousClass2(flowCollector, str416), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str28;
                        firmwareController$checkUpdateFromCache$1.m = str27;
                        firmwareController$checkUpdateFromCache$1.n = z13;
                        firmwareController$checkUpdateFromCache$1.p = j6;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i9;
                        firmwareController$checkUpdateFromCache$1.o = z14;
                        firmwareController$checkUpdateFromCache$1.q = j8;
                        firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                        firmwareController$checkUpdateFromCache$1.w = 6;
                        objO6 = FlowKt.o(flow11, firmwareController$checkUpdateFromCache$1);
                        if (objO6 == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        i11 = i3;
                        j9 = j8;
                        firmwareDevice2 = firmwareDevice5;
                        i12 = i9;
                        obj5 = objO6;
                        j10 = jLongValue3;
                        objectRef = objectRef2;
                        firmwareCache = firmwareCache3;
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json6 = FirmwareUtils.a;
                        String str53 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            f2 = j9;
                            f3 = firmwareDevice2.g;
                            if (f2 > f3) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            StringBuilder sb6 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                            sb6.append(j9);
                            sb6.append(str21);
                            sb6.append(f3);
                            str34 = str4;
                            sb6.append(str34);
                            sb6.append(z15);
                            Log.i(str3, sb6.toString());
                            String strH2 = FirmwareUtils.h(String.valueOf(j9));
                            if (j10 <= 0) {
                                dRint = 0.0d;
                            } else {
                                dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                            }
                            double d3 = dRint;
                            if (firmwareUpgradeDataG3 != null) {
                                str35 = str33;
                            } else {
                                str35 = str33;
                            }
                            if (firmwareUpgradeDataG3 != null) {
                                str36 = firmwareUpgradeDataG3.d;
                            } else {
                                str36 = null;
                            }
                            if (str36 == null) {
                                str37 = "";
                            } else {
                                str37 = str36;
                            }
                            if (firmwareUpgradeDataG3 != null) {
                                str38 = firmwareUpgradeDataG3.e;
                            } else {
                                str38 = null;
                            }
                            if (str38 == null) {
                                str39 = "";
                            } else {
                                str39 = str38;
                            }
                            if (firmwareUpgradeDataG3 != null) {
                                map = firmwareUpgradeDataG3.g;
                            } else {
                                map = null;
                            }
                            if (firmwareUpgradeDataG3 != null) {
                                strValueOf = String.valueOf(j9);
                            } else {
                                strValueOf = String.valueOf(j9);
                            }
                            objectRef.f = new FirmwareUpgradeData(strH2, d3, str35, str37, str39, zBooleanValue, map, strValueOf);
                            i2 = i11;
                            str2 = str34;
                            firmwareDevice2 = firmwareDevice2;
                            z6 = z15;
                            i = 1;
                            r6 = z6;
                        } else {
                            str30 = str4;
                            String str54 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str54 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                        }
                        break;
                    } else {
                        String str55 = Path.g;
                        firmwareUpgradeDataG = FirmwareUtils.g(Path.Companion.a(strU2, false));
                        if (firmwareUpgradeDataG != null) {
                            str12 = firmwareUpgradeDataG.d;
                        } else {
                            str12 = null;
                        }
                        if (firmwareUpgradeDataG != null) {
                            str13 = firmwareUpgradeDataG.a;
                        } else {
                            str13 = null;
                        }
                        if (firmwareUpgradeDataG != null) {
                            str14 = firmwareUpgradeDataG.h;
                        } else {
                            str14 = null;
                        }
                        if (str12 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        boolean z19 = !z4;
                        if (firmwareUpgradeDataG != null) {
                            d = new Double(firmwareUpgradeDataG.b);
                        } else {
                            d = null;
                        }
                        Log.i("FirmwareController", str9 + str13 + ", versionName=" + str14 + ", sha256Present=" + z19 + ", size=" + d);
                        zC = FirmwareUtils.c(Path.Companion.a(strU, false), str12);
                        StringBuilder sb7 = new StringBuilder(str8);
                        sb7.append(zC);
                        Log.i("FirmwareController", sb7.toString());
                        if (zC) {
                            objectRef.f = firmwareUpgradeDataG;
                            if (firmwareUpgradeDataG != null) {
                                fFloatValue = 0.0f;
                            } else {
                                fFloatValue = 0.0f;
                            }
                            if (fFloatValue > f) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (firmwareUpgradeDataG != null) {
                                str15 = firmwareUpgradeDataG.a;
                            } else {
                                str15 = null;
                            }
                            StringBuilder sb8 = new StringBuilder("checkUpdateFromCache: asset versionCompare target=");
                            sb8.append(str15);
                            sb8.append(", current=");
                            sb8.append(f);
                            str16 = str4;
                            sb8.append(str16);
                            sb8.append(z7);
                            Log.i("FirmwareController", sb8.toString());
                            str3 = "FirmwareController";
                            i2 = 0;
                            i = 1;
                            r6 = z7;
                            str2 = str16;
                            break;
                        } else {
                            str11 = str4;
                            if (str12 != null) {
                                if (StringsKt.B(str12)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                StringBuilder sb9 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                                sb9.append(strU);
                                sb9.append(", checksumPresent=");
                                sb9.append(!z5);
                                Log.e("FirmwareController", sb9.toString(), null);
                                str2 = str11;
                                str3 = "FirmwareController";
                                i2 = 1;
                                z6 = false;
                                i = 1;
                                r6 = z6;
                            } else {
                                z5 = true;
                                StringBuilder sb10 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                                sb10.append(strU);
                                sb10.append(", checksumPresent=");
                                sb10.append(!z5);
                                Log.e("FirmwareController", sb10.toString(), null);
                                str2 = str11;
                                str3 = "FirmwareController";
                                i2 = 1;
                                z6 = false;
                                i = 1;
                                r6 = z6;
                            }
                        }
                    }
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                case 2:
                    boolean z20 = firmwareController$checkUpdateFromCache$1.o;
                    i5 = firmwareController$checkUpdateFromCache$1.t;
                    int i16 = firmwareController$checkUpdateFromCache$1.s;
                    jLongValue = firmwareController$checkUpdateFromCache$1.p;
                    boolean z21 = firmwareController$checkUpdateFromCache$1.n;
                    objectRef = firmwareController$checkUpdateFromCache$1.k;
                    firmwareCache = firmwareController$checkUpdateFromCache$1.j;
                    firmwareDevice3 = firmwareController$checkUpdateFromCache$1.i;
                    try {
                        ResultKt.b(obj);
                        zF = z20;
                        str19 = ", current=";
                        str18 = ", isAvailable=";
                        z8 = z21;
                        preferenceDataStore = preferenceDataStore4;
                        i3 = i16;
                        i4 = i5;
                        firmwareDevice2 = firmwareDevice3;
                        coroutineSingletons2 = coroutineSingletons;
                        z9 = zF;
                        str4 = str18;
                        jLongValue2 = ((Number) obj).longValue();
                        final String str417 = firmwareDevice2.c;
                        str417.getClass();
                        str21 = str19;
                        final Flow data12 = preferenceDataStore.a.getD();
                        str22 = "FirmwareController";
                        Flow<String> flow12 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data12.b(new AnonymousClass2(flowCollector, str417), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        firmwareController$checkUpdateFromCache$1.n = z8;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z9;
                        firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                        firmwareController$checkUpdateFromCache$1.w = 3;
                        objO3 = FlowKt.o(flow12, firmwareController$checkUpdateFromCache$1);
                        if (objO3 == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                        z10 = z8;
                        j = jLongValue2;
                        obj2 = objO3;
                        z11 = z9;
                        i6 = i4;
                        firmwareDevice4 = firmwareDevice2;
                        j2 = j;
                        str23 = (String) obj2;
                        final String str418 = firmwareDevice4.c;
                        str418.getClass();
                        CoroutineSingletons coroutineSingletons10 = coroutineSingletons2;
                        final Flow data13 = preferenceDataStore.a.getD();
                        preferenceDataStore2 = preferenceDataStore;
                        Flow<String> flow13 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data13.b(new AnonymousClass2(flowCollector, str418), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        firmwareController$checkUpdateFromCache$1.l = str23;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        firmwareController$checkUpdateFromCache$1.q = j2;
                        firmwareController$checkUpdateFromCache$1.w = 4;
                        objO4 = FlowKt.o(flow13, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons3 = coroutineSingletons10;
                        if (objO4 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        objectRef2 = objectRef;
                        str24 = str23;
                        firmwareDevice5 = firmwareDevice4;
                        obj3 = objO4;
                        j3 = j2;
                        i8 = i6;
                        j4 = jLongValue;
                        str25 = (String) obj3;
                        final String str419 = firmwareDevice5.c;
                        str419.getClass();
                        j5 = j3;
                        CoroutineSingletons coroutineSingletons11 = coroutineSingletons3;
                        preferenceDataStore3 = preferenceDataStore2;
                        final Flow data14 = preferenceDataStore3.a.getD();
                        Flow<Long> flow14 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                        Long l2 = new Long(l != null ? l.longValue() : -1L);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data14.b(new AnonymousClass2(flowCollector, str419), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str24;
                        firmwareController$checkUpdateFromCache$1.m = str25;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = j4;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        z12 = z11;
                        str26 = str24;
                        firmwareController$checkUpdateFromCache$1.q = j5;
                        firmwareController$checkUpdateFromCache$1.w = 5;
                        objO5 = FlowKt.o(flow14, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons4 = coroutineSingletons11;
                        if (objO5 == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        boolean z110 = i8 == true ? 1 : 0;
                        str27 = str25;
                        i9 = z110 ? 1 : 0;
                        z13 = z10;
                        firmwareCache3 = firmwareCache;
                        j6 = j4;
                        str28 = str26;
                        obj4 = objO5;
                        z14 = z12;
                        j7 = j5;
                        j8 = j7;
                        jLongValue3 = ((Number) obj4).longValue();
                        coroutineSingletons5 = coroutineSingletons4;
                        final String str4110 = firmwareDevice5.c;
                        str4110.getClass();
                        final Flow data15 = preferenceDataStore3.a.getD();
                        Flow<Boolean> flow15 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data15.b(new AnonymousClass2(flowCollector, str4110), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str28;
                        firmwareController$checkUpdateFromCache$1.m = str27;
                        firmwareController$checkUpdateFromCache$1.n = z13;
                        firmwareController$checkUpdateFromCache$1.p = j6;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i9;
                        firmwareController$checkUpdateFromCache$1.o = z14;
                        firmwareController$checkUpdateFromCache$1.q = j8;
                        firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                        firmwareController$checkUpdateFromCache$1.w = 6;
                        objO6 = FlowKt.o(flow15, firmwareController$checkUpdateFromCache$1);
                        if (objO6 == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        i11 = i3;
                        j9 = j8;
                        firmwareDevice2 = firmwareDevice5;
                        i12 = i9;
                        obj5 = objO6;
                        j10 = jLongValue3;
                        objectRef = objectRef2;
                        firmwareCache = firmwareCache3;
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json7 = FirmwareUtils.a;
                        String str56 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                            break;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            str30 = str4;
                            String str57 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str57 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                            if (i2 != 0) {
                                r3 = i;
                            } else {
                                r3 = 0;
                            }
                            if (r6 != 0) {
                                r4 = i;
                            } else {
                                r4 = 0;
                            }
                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                            if (firmwareUpgradeData2 != null) {
                                str29 = firmwareUpgradeData2.a;
                            } else {
                                str29 = null;
                            }
                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                            if (i2 != 0) {
                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                firmwareController.m(new h6(firmwareDevice2, 0));
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                firmwareController.m(new h6(firmwareDevice2, 6));
                            } else if (r6 != 0) {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            } else {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            }
                            return Unit.a;
                        }
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb11 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb11.append(j9);
                        sb11.append(str21);
                        sb11.append(f3);
                        str34 = str4;
                        sb11.append(str34);
                        sb11.append(z15);
                        Log.i(str3, sb11.toString());
                        String strH3 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d4 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH3, d4, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    } catch (Exception e27) {
                        e = e27;
                        r11 = i5;
                        str3 = "FirmwareController";
                        firmwareDevice2 = firmwareDevice3;
                        i = 1;
                        r10 = r11;
                        Log.e(str3, "checkUpdateFromCache failed", e);
                        firmwareDevice2 = firmwareDevice2;
                        r7 = r10;
                        i2 = i;
                        r6 = r7;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    }
                case 3:
                    long j11 = firmwareController$checkUpdateFromCache$1.q;
                    z11 = firmwareController$checkUpdateFromCache$1.o;
                    int i17 = firmwareController$checkUpdateFromCache$1.t;
                    int i18 = firmwareController$checkUpdateFromCache$1.s;
                    jLongValue = firmwareController$checkUpdateFromCache$1.p;
                    boolean z22 = firmwareController$checkUpdateFromCache$1.n;
                    objectRef3 = firmwareController$checkUpdateFromCache$1.k;
                    firmwareCache2 = firmwareController$checkUpdateFromCache$1.j;
                    i7 = i17;
                    firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                    try {
                        ResultKt.b(obj);
                        str4 = ", isAvailable=";
                        str21 = ", current=";
                        obj2 = obj;
                        str22 = "FirmwareController";
                        z10 = z22;
                        objectRef = objectRef3;
                        firmwareCache = firmwareCache2;
                        j = j11;
                        preferenceDataStore = preferenceDataStore4;
                        i3 = i18;
                        coroutineSingletons2 = coroutineSingletons;
                        i6 = i7;
                        firmwareDevice4 = firmwareDevice2;
                        j2 = j;
                        str23 = (String) obj2;
                        final String str4111 = firmwareDevice4.c;
                        str4111.getClass();
                        CoroutineSingletons coroutineSingletons12 = coroutineSingletons2;
                        final Flow data16 = preferenceDataStore.a.getD();
                        preferenceDataStore2 = preferenceDataStore;
                        Flow<String> flow16 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data16.b(new AnonymousClass2(flowCollector, str4111), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef;
                        firmwareController$checkUpdateFromCache$1.l = str23;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = jLongValue;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        firmwareController$checkUpdateFromCache$1.q = j2;
                        firmwareController$checkUpdateFromCache$1.w = 4;
                        objO4 = FlowKt.o(flow16, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons3 = coroutineSingletons12;
                        if (objO4 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        objectRef2 = objectRef;
                        str24 = str23;
                        firmwareDevice5 = firmwareDevice4;
                        obj3 = objO4;
                        j3 = j2;
                        i8 = i6;
                        j4 = jLongValue;
                        str25 = (String) obj3;
                        final String str4112 = firmwareDevice5.c;
                        str4112.getClass();
                        j5 = j3;
                        CoroutineSingletons coroutineSingletons13 = coroutineSingletons3;
                        preferenceDataStore3 = preferenceDataStore2;
                        final Flow data17 = preferenceDataStore3.a.getD();
                        Flow<Long> flow17 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                        Long l2 = new Long(l != null ? l.longValue() : -1L);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data17.b(new AnonymousClass2(flowCollector, str4112), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str24;
                        firmwareController$checkUpdateFromCache$1.m = str25;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = j4;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        z12 = z11;
                        str26 = str24;
                        firmwareController$checkUpdateFromCache$1.q = j5;
                        firmwareController$checkUpdateFromCache$1.w = 5;
                        objO5 = FlowKt.o(flow17, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons4 = coroutineSingletons13;
                        if (objO5 == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        boolean z111 = i8 == true ? 1 : 0;
                        str27 = str25;
                        i9 = z111 ? 1 : 0;
                        z13 = z10;
                        firmwareCache3 = firmwareCache;
                        j6 = j4;
                        str28 = str26;
                        obj4 = objO5;
                        z14 = z12;
                        j7 = j5;
                        j8 = j7;
                        jLongValue3 = ((Number) obj4).longValue();
                        coroutineSingletons5 = coroutineSingletons4;
                        final String str4113 = firmwareDevice5.c;
                        str4113.getClass();
                        final Flow data18 = preferenceDataStore3.a.getD();
                        Flow<Boolean> flow18 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data18.b(new AnonymousClass2(flowCollector, str4113), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str28;
                        firmwareController$checkUpdateFromCache$1.m = str27;
                        firmwareController$checkUpdateFromCache$1.n = z13;
                        firmwareController$checkUpdateFromCache$1.p = j6;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i9;
                        firmwareController$checkUpdateFromCache$1.o = z14;
                        firmwareController$checkUpdateFromCache$1.q = j8;
                        firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                        firmwareController$checkUpdateFromCache$1.w = 6;
                        objO6 = FlowKt.o(flow18, firmwareController$checkUpdateFromCache$1);
                        if (objO6 == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        i11 = i3;
                        j9 = j8;
                        firmwareDevice2 = firmwareDevice5;
                        i12 = i9;
                        obj5 = objO6;
                        j10 = jLongValue3;
                        objectRef = objectRef2;
                        firmwareCache = firmwareCache3;
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json8 = FirmwareUtils.a;
                        String str58 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                            break;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            str30 = str4;
                            String str59 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str59 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                            if (i2 != 0) {
                                r3 = i;
                            } else {
                                r3 = 0;
                            }
                            if (r6 != 0) {
                                r4 = i;
                            } else {
                                r4 = 0;
                            }
                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                            if (firmwareUpgradeData2 != null) {
                                str29 = firmwareUpgradeData2.a;
                            } else {
                                str29 = null;
                            }
                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                            if (i2 != 0) {
                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                firmwareController.m(new h6(firmwareDevice2, 0));
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                firmwareController.m(new h6(firmwareDevice2, 6));
                            } else if (r6 != 0) {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            } else {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            }
                            return Unit.a;
                        }
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb12 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb12.append(j9);
                        sb12.append(str21);
                        sb12.append(f3);
                        str34 = str4;
                        sb12.append(str34);
                        sb12.append(z15);
                        Log.i(str3, sb12.toString());
                        String strH4 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d5 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH4, d5, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    } catch (Exception e28) {
                        e = e28;
                        firmwareDevice2 = firmwareDevice2;
                        objectRef = objectRef3;
                        firmwareCache = firmwareCache2;
                        r11 = i7;
                        i = 1;
                        r10 = r11;
                        Log.e(str3, "checkUpdateFromCache failed", e);
                        firmwareDevice2 = firmwareDevice2;
                        r7 = r10;
                        i2 = i;
                        r6 = r7;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    }
                case 4:
                    j3 = firmwareController$checkUpdateFromCache$1.q;
                    z11 = firmwareController$checkUpdateFromCache$1.o;
                    int i19 = firmwareController$checkUpdateFromCache$1.t;
                    int i20 = firmwareController$checkUpdateFromCache$1.s;
                    jLongValue = firmwareController$checkUpdateFromCache$1.p;
                    boolean z23 = firmwareController$checkUpdateFromCache$1.n;
                    String str60 = firmwareController$checkUpdateFromCache$1.l;
                    objectRef2 = firmwareController$checkUpdateFromCache$1.k;
                    i7 = i19;
                    firmwareCache4 = firmwareController$checkUpdateFromCache$1.j;
                    firmwareDevice5 = firmwareController$checkUpdateFromCache$1.i;
                    try {
                        ResultKt.b(obj);
                        preferenceDataStore2 = preferenceDataStore4;
                        i3 = i20;
                        coroutineSingletons3 = coroutineSingletons;
                        i8 = i7;
                        str4 = ", isAvailable=";
                        str21 = ", current=";
                        str24 = str60;
                        obj3 = obj;
                        firmwareCache = firmwareCache4;
                        str22 = "FirmwareController";
                        z10 = z23;
                        j4 = jLongValue;
                        str25 = (String) obj3;
                        final String str4114 = firmwareDevice5.c;
                        str4114.getClass();
                        j5 = j3;
                        CoroutineSingletons coroutineSingletons14 = coroutineSingletons3;
                        preferenceDataStore3 = preferenceDataStore2;
                        final Flow data19 = preferenceDataStore3.a.getD();
                        Flow<Long> flow19 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                        Long l2 = new Long(l != null ? l.longValue() : -1L);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data19.b(new AnonymousClass2(flowCollector, str4114), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str24;
                        firmwareController$checkUpdateFromCache$1.m = str25;
                        firmwareController$checkUpdateFromCache$1.n = z10;
                        firmwareController$checkUpdateFromCache$1.p = j4;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                        firmwareController$checkUpdateFromCache$1.o = z11;
                        z12 = z11;
                        str26 = str24;
                        firmwareController$checkUpdateFromCache$1.q = j5;
                        firmwareController$checkUpdateFromCache$1.w = 5;
                        objO5 = FlowKt.o(flow19, firmwareController$checkUpdateFromCache$1);
                        coroutineSingletons4 = coroutineSingletons14;
                        if (objO5 == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        boolean z112 = i8 == true ? 1 : 0;
                        str27 = str25;
                        i9 = z112 ? 1 : 0;
                        z13 = z10;
                        firmwareCache3 = firmwareCache;
                        j6 = j4;
                        str28 = str26;
                        obj4 = objO5;
                        z14 = z12;
                        j7 = j5;
                        j8 = j7;
                        jLongValue3 = ((Number) obj4).longValue();
                        coroutineSingletons5 = coroutineSingletons4;
                        final String str4115 = firmwareDevice5.c;
                        str4115.getClass();
                        final Flow data110 = preferenceDataStore3.a.getD();
                        Flow<Boolean> flow110 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data110.b(new AnonymousClass2(flowCollector, str4115), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str28;
                        firmwareController$checkUpdateFromCache$1.m = str27;
                        firmwareController$checkUpdateFromCache$1.n = z13;
                        firmwareController$checkUpdateFromCache$1.p = j6;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i9;
                        firmwareController$checkUpdateFromCache$1.o = z14;
                        firmwareController$checkUpdateFromCache$1.q = j8;
                        firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                        firmwareController$checkUpdateFromCache$1.w = 6;
                        objO6 = FlowKt.o(flow110, firmwareController$checkUpdateFromCache$1);
                        if (objO6 == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        i11 = i3;
                        j9 = j8;
                        firmwareDevice2 = firmwareDevice5;
                        i12 = i9;
                        obj5 = objO6;
                        j10 = jLongValue3;
                        objectRef = objectRef2;
                        firmwareCache = firmwareCache3;
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json9 = FirmwareUtils.a;
                        String str510 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                            break;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            str30 = str4;
                            String str511 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str511 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                            if (i2 != 0) {
                                r3 = i;
                            } else {
                                r3 = 0;
                            }
                            if (r6 != 0) {
                                r4 = i;
                            } else {
                                r4 = 0;
                            }
                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                            if (firmwareUpgradeData2 != null) {
                                str29 = firmwareUpgradeData2.a;
                            } else {
                                str29 = null;
                            }
                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                            if (i2 != 0) {
                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                firmwareController.m(new h6(firmwareDevice2, 0));
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                firmwareController.m(new h6(firmwareDevice2, 6));
                            } else if (r6 != 0) {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            } else {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            }
                            return Unit.a;
                        }
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb13 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb13.append(j9);
                        sb13.append(str21);
                        sb13.append(f3);
                        str34 = str4;
                        sb13.append(str34);
                        sb13.append(z15);
                        Log.i(str3, sb13.toString());
                        String strH5 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d6 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH5, d6, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    } catch (Exception e29) {
                        e = e29;
                        firmwareCache = firmwareCache4;
                        firmwareDevice2 = firmwareDevice5;
                        objectRef = objectRef2;
                        r11 = i7;
                        i = 1;
                        r10 = r11;
                        Log.e(str3, "checkUpdateFromCache failed", e);
                        firmwareDevice2 = firmwareDevice2;
                        r7 = r10;
                        i2 = i;
                        r6 = r7;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    }
                case 5:
                    j7 = firmwareController$checkUpdateFromCache$1.q;
                    z14 = firmwareController$checkUpdateFromCache$1.o;
                    i13 = firmwareController$checkUpdateFromCache$1.t;
                    int i21 = firmwareController$checkUpdateFromCache$1.s;
                    long j12 = firmwareController$checkUpdateFromCache$1.p;
                    boolean z24 = firmwareController$checkUpdateFromCache$1.n;
                    String str61 = firmwareController$checkUpdateFromCache$1.m;
                    String str62 = firmwareController$checkUpdateFromCache$1.l;
                    objectRef4 = firmwareController$checkUpdateFromCache$1.k;
                    firmwareCache5 = firmwareController$checkUpdateFromCache$1.j;
                    firmwareDevice5 = firmwareController$checkUpdateFromCache$1.i;
                    try {
                        ResultKt.b(obj);
                        preferenceDataStore3 = preferenceDataStore4;
                        i3 = i21;
                        str28 = str62;
                        z13 = z24;
                        j6 = j12;
                        str4 = ", isAvailable=";
                        str21 = ", current=";
                        coroutineSingletons4 = coroutineSingletons;
                        str27 = str61;
                        i9 = i13;
                        objectRef2 = objectRef4;
                        obj4 = obj;
                        str22 = "FirmwareController";
                        firmwareCache3 = firmwareCache5;
                        j8 = j7;
                        jLongValue3 = ((Number) obj4).longValue();
                        coroutineSingletons5 = coroutineSingletons4;
                        final String str4116 = firmwareDevice5.c;
                        str4116.getClass();
                        final Flow data111 = preferenceDataStore3.a.getD();
                        Flow<Boolean> flow111 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @SourceDebugExtension
                            public final class AnonymousClass2<T> implements FlowCollector {
                                public final /* synthetic */ FlowCollector f;
                                public final /* synthetic */ String g;

                                /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                                public final class AnonymousClass1 extends ContinuationImpl {
                                    public /* synthetic */ Object i;
                                    public int j;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.i = obj;
                                        this.j |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.f = flowCollector;
                                    this.g = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.j;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.j = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.i;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i2 = anonymousClass1.j;
                                    if (i2 == 0) {
                                        ResultKt.b(obj2);
                                        Preferences.Key key = FirmwareRepository.b;
                                        Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                        anonymousClass1.j = 1;
                                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj2);
                                    }
                                    return Unit.a;
                                }
                            }

                            @Override // kotlinx.coroutines.flow.Flow
                            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                                Object objB = data111.b(new AnonymousClass2(flowCollector, str4116), continuation);
                                return objB == CoroutineSingletons.f ? objB : Unit.a;
                            }
                        };
                        firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                        firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                        firmwareController$checkUpdateFromCache$1.k = objectRef2;
                        firmwareController$checkUpdateFromCache$1.l = str28;
                        firmwareController$checkUpdateFromCache$1.m = str27;
                        firmwareController$checkUpdateFromCache$1.n = z13;
                        firmwareController$checkUpdateFromCache$1.p = j6;
                        firmwareController$checkUpdateFromCache$1.s = i3;
                        firmwareController$checkUpdateFromCache$1.t = i9;
                        firmwareController$checkUpdateFromCache$1.o = z14;
                        firmwareController$checkUpdateFromCache$1.q = j8;
                        firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                        firmwareController$checkUpdateFromCache$1.w = 6;
                        objO6 = FlowKt.o(flow111, firmwareController$checkUpdateFromCache$1);
                        if (objO6 == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        i11 = i3;
                        j9 = j8;
                        firmwareDevice2 = firmwareDevice5;
                        i12 = i9;
                        obj5 = objO6;
                        j10 = jLongValue3;
                        objectRef = objectRef2;
                        firmwareCache = firmwareCache3;
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json10 = FirmwareUtils.a;
                        String str512 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                            break;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            str30 = str4;
                            String str513 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str513 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                            if (i2 != 0) {
                                r3 = i;
                            } else {
                                r3 = 0;
                            }
                            if (r6 != 0) {
                                r4 = i;
                            } else {
                                r4 = 0;
                            }
                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                            if (firmwareUpgradeData2 != null) {
                                str29 = firmwareUpgradeData2.a;
                            } else {
                                str29 = null;
                            }
                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                            if (i2 != 0) {
                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                firmwareController.m(new h6(firmwareDevice2, 0));
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                firmwareController.m(new h6(firmwareDevice2, 6));
                            } else if (r6 != 0) {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            } else {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            }
                            return Unit.a;
                        }
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb14 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb14.append(j9);
                        sb14.append(str21);
                        sb14.append(f3);
                        str34 = str4;
                        sb14.append(str34);
                        sb14.append(z15);
                        Log.i(str3, sb14.toString());
                        String strH6 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d7 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH6, d7, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    } catch (Exception e30) {
                        e = e30;
                        r11 = i13;
                        objectRef = objectRef4;
                        firmwareDevice2 = firmwareDevice5;
                        str3 = "FirmwareController";
                        firmwareCache = firmwareCache5;
                        i = 1;
                        r10 = r11;
                        Log.e(str3, "checkUpdateFromCache failed", e);
                        firmwareDevice2 = firmwareDevice2;
                        r7 = r10;
                        i2 = i;
                        r6 = r7;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    }
                case 6:
                    j10 = firmwareController$checkUpdateFromCache$1.r;
                    j9 = firmwareController$checkUpdateFromCache$1.q;
                    i12 = firmwareController$checkUpdateFromCache$1.t;
                    i11 = firmwareController$checkUpdateFromCache$1.s;
                    str27 = firmwareController$checkUpdateFromCache$1.m;
                    str28 = firmwareController$checkUpdateFromCache$1.l;
                    objectRef = firmwareController$checkUpdateFromCache$1.k;
                    firmwareCache = firmwareController$checkUpdateFromCache$1.j;
                    firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                    try {
                        ResultKt.b(obj);
                        str4 = ", isAvailable=";
                        str21 = ", current=";
                        obj5 = obj;
                        str22 = "FirmwareController";
                        zBooleanValue = ((Boolean) obj5).booleanValue();
                        Json json11 = FirmwareUtils.a;
                        String str514 = Path.g;
                        firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                        if (str28 != null) {
                            boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            boolValueOf = null;
                        }
                        if (str27 != null) {
                            boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str31 = firmwareUpgradeDataG3.a;
                        } else {
                            str31 = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str32 = firmwareUpgradeDataG3.h;
                            break;
                        } else {
                            str32 = null;
                        }
                        i14 = i12;
                        str33 = str27;
                        str3 = str22;
                        Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                        zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                        Log.i(str3, str + zB);
                        if (zB) {
                            str30 = str4;
                            String str515 = firmwareDevice2.c;
                            if (str28 != null) {
                                i = 1;
                                boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                            } else {
                                i = 1;
                                boolValueOf3 = null;
                            }
                            BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str515 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                            r7 = i14 == true ? 1 : 0;
                            str2 = str30;
                            firmwareDevice2 = firmwareDevice2;
                            i2 = i;
                            r6 = r7;
                            if (i2 != 0) {
                                r3 = i;
                            } else {
                                r3 = 0;
                            }
                            if (r6 != 0) {
                                r4 = i;
                            } else {
                                r4 = 0;
                            }
                            firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                            if (firmwareUpgradeData2 != null) {
                                str29 = firmwareUpgradeData2.a;
                            } else {
                                str29 = null;
                            }
                            Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                            if (i2 != 0) {
                                BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                                firmwareController.m(new h6(firmwareDevice2, 0));
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                                firmwareController.m(new h6(firmwareDevice2, 6));
                            } else if (r6 != 0) {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            } else {
                                Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                                firmwareController.h(firmwareDevice2);
                                firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                                firmwareController.m(new h6(firmwareDevice2, 8));
                                firmwareController.m(new h6(firmwareDevice2, 9));
                                firmwareController.u(firmwareDevice2, null, false);
                            }
                            return Unit.a;
                        }
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb15 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb15.append(j9);
                        sb15.append(str21);
                        sb15.append(f3);
                        str34 = str4;
                        sb15.append(str34);
                        sb15.append(z15);
                        Log.i(str3, sb15.toString());
                        String strH7 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d8 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH7, d8, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    } catch (Exception e31) {
                        e = e31;
                        r13 = i12;
                        str3 = "FirmwareController";
                        r11 = r13;
                        i = 1;
                        r10 = r11;
                        Log.e(str3, "checkUpdateFromCache failed", e);
                        firmwareDevice2 = firmwareDevice2;
                        r7 = r10;
                        i2 = i;
                        r6 = r7;
                        if (i2 != 0) {
                            r3 = i;
                        } else {
                            r3 = 0;
                        }
                        if (r6 != 0) {
                            r4 = i;
                        } else {
                            r4 = 0;
                        }
                        firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                        if (firmwareUpgradeData2 != null) {
                            str29 = firmwareUpgradeData2.a;
                        } else {
                            str29 = null;
                        }
                        Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                        if (i2 != 0) {
                            BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                            firmwareController.m(new h6(firmwareDevice2, 0));
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                            firmwareController.m(new h6(firmwareDevice2, 6));
                        } else if (r6 != 0) {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        } else {
                            Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                            firmwareController.h(firmwareDevice2);
                            firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                            firmwareController.m(new h6(firmwareDevice2, 8));
                            firmwareController.m(new h6(firmwareDevice2, 9));
                            firmwareController.u(firmwareDevice2, null, false);
                        }
                        return Unit.a;
                    }
                default:
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
        str = "checkUpdateFromCache: downloaded MD5 integrityOk=";
        firmwareController$checkUpdateFromCache$1 = new FirmwareController$checkUpdateFromCache$1(firmwareController, continuationImpl);
        Object obj8 = firmwareController$checkUpdateFromCache$1.u;
        coroutineSingletons = CoroutineSingletons.f;
        obj = obj8;
        str2 = ", isAvailable=";
        str3 = "FirmwareController";
        switch (firmwareController$checkUpdateFromCache$1.w) {
            case 0:
                ResultKt.b(obj);
                Log.i("FirmwareController", "checkUpdateFromCache: " + firmwareDevice + " checkAssets: " + z);
                final String str420 = firmwareDevice.c;
                str420.getClass();
                final Flow data20 = preferenceDataStore4.a.getD();
                Flow<Long> flow20 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                Long l2 = new Long(l != null ? l.longValue() : -1L);
                                anonymousClass1.j = 1;
                                if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data20.b(new AnonymousClass2(flowCollector, str420), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice;
                firmwareController$checkUpdateFromCache$1.n = z;
                firmwareController$checkUpdateFromCache$1.w = 1;
                objO = FlowKt.o(flow20, firmwareController$checkUpdateFromCache$1);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
                firmwareDevice2 = firmwareDevice;
                z2 = z;
                jLongValue = ((Number) objO).longValue();
                String str4117 = firmwareDevice2.c;
                f = firmwareDevice2.g;
                firmwareController$checkUpdateFromCache$2 = firmwareController$checkUpdateFromCache$1;
                str4 = ", isAvailable=";
                Log.i("FirmwareController", "checkUpdateFromCache: model=" + str4117 + ", currentVersion=" + f + ", lastDownloadedVersion=" + jLongValue + ", checkAssets=" + z2);
                Json json12 = FirmwareUtils.a;
                firmwareAssetPathsD = FirmwareUtils.d(androidResourceReader, firmwareDevice2);
                String str4118 = firmwareAssetPathsD.c;
                z3 = z2;
                pathH = path.h("firmware").h(firmwareAssetPathsD.d);
                jvmSystemFileSystem = FileSystem.f;
                if (!jvmSystemFileSystem.i(pathH)) {
                    jvmSystemFileSystem.d(pathH);
                }
                pathH2 = pathH.h("OTA.bin");
                pathH3 = pathH.h("upgrade.json");
                str5 = str4118 + "/OTA.bin";
                str6 = str4118 + "/upgrade.json";
                if (firmwareAssetPathsD.g) {
                    if (jvmSystemFileSystem.i(pathH2)) {
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache directory is empty");
                        str7 = "checkUpdateFromCache: source=";
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        str9 = "checkUpdateFromCache: asset metadata version=";
                    } else {
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache found!!");
                        strA = androidResourceReader.a(str6);
                        if (strA == null) {
                            strA = "";
                        }
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        firmwareUpgradeDataG2 = FirmwareUtils.g(pathH3);
                        str9 = "checkUpdateFromCache: asset metadata version=";
                        Json json13 = FirmwareUtils.a;
                        json13.getClass();
                        str7 = "checkUpdateFromCache: source=";
                        firmwareUpgradeData = (FirmwareUpgradeData) json13.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
                        if (firmwareUpgradeDataG2 != null) {
                            fFloatValue2 = jLongValue;
                        } else {
                            fFloatValue2 = jLongValue;
                        }
                        if (z3) {
                            fC1 = StringsKt.c0(firmwareUpgradeData.a);
                            if (fC1 != null) {
                                fFloatValue3 = fC1.floatValue();
                            } else {
                                fFloatValue3 = 0.0f;
                            }
                            if (fFloatValue3 > fFloatValue2) {
                            }
                        }
                    }
                    BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: copying assets to cache");
                    sourceB = androidResourceReader.b(str5);
                    if (sourceB != null) {
                        realBufferedSinkB2 = Okio.b(jvmSystemFileSystem.M(pathH2, false));
                        realBufferedSinkB2.Y0(sourceB);
                        realBufferedSinkB2.close();
                        sourceB.close();
                    }
                    sourceB2 = androidResourceReader.b(str6);
                    if (sourceB2 != null) {
                        realBufferedSinkB = Okio.b(jvmSystemFileSystem.M(pathH3, false));
                        realBufferedSinkB.Y0(sourceB2);
                        realBufferedSinkB.close();
                        sourceB2.close();
                    }
                } else {
                    str7 = "checkUpdateFromCache: source=";
                    str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                    str9 = "checkUpdateFromCache: asset metadata version=";
                }
                strU = pathH2.f.u();
                strU2 = pathH3.f.u();
                firmwareCache = new FirmwareCache(strU, strU2);
                Log.i("FirmwareController", "checkUpdateFromCache: resolved cache paths bin=" + strU + ", upgradeJson=" + strU2);
                objectRef = new Ref.ObjectRef();
                zF = FirmwareUtils.f(androidResourceReader, firmwareDevice2, path);
                if (zF) {
                    str10 = "assets";
                } else {
                    str10 = "downloaded-cache";
                }
                Log.i("FirmwareController", str7.concat(str10));
                if (zF) {
                    str18 = str4;
                    str19 = ", current=";
                    final String str4119 = firmwareDevice2.c;
                    str4119.getClass();
                    preferenceDataStore = preferenceDataStore4;
                    final Flow data21 = preferenceDataStore.a.getD();
                    Flow<Long> flow21 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data21.b(new AnonymousClass2(flowCollector, str4119), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1 = firmwareController$checkUpdateFromCache$2;
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    z8 = z3;
                    firmwareController$checkUpdateFromCache$1.n = z8;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = 0;
                    firmwareController$checkUpdateFromCache$1.t = 0;
                    firmwareController$checkUpdateFromCache$1.o = zF;
                    firmwareController$checkUpdateFromCache$1.w = 2;
                    objO2 = FlowKt.o(flow21, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons2 = coroutineSingletons;
                    if (objO2 == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    obj = objO2;
                    i3 = 0;
                    i4 = 0;
                    z9 = zF;
                    str4 = str18;
                    jLongValue2 = ((Number) obj).longValue();
                    final String str4120 = firmwareDevice2.c;
                    str4120.getClass();
                    str21 = str19;
                    final Flow data112 = preferenceDataStore.a.getD();
                    str22 = "FirmwareController";
                    Flow<String> flow112 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data112.b(new AnonymousClass2(flowCollector, str4120), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    firmwareController$checkUpdateFromCache$1.n = z8;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z9;
                    firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                    firmwareController$checkUpdateFromCache$1.w = 3;
                    objO3 = FlowKt.o(flow112, firmwareController$checkUpdateFromCache$1);
                    if (objO3 == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    z10 = z8;
                    j = jLongValue2;
                    obj2 = objO3;
                    z11 = z9;
                    i6 = i4;
                    firmwareDevice4 = firmwareDevice2;
                    j2 = j;
                    str23 = (String) obj2;
                    final String str41110 = firmwareDevice4.c;
                    str41110.getClass();
                    CoroutineSingletons coroutineSingletons15 = coroutineSingletons2;
                    final Flow data113 = preferenceDataStore.a.getD();
                    preferenceDataStore2 = preferenceDataStore;
                    Flow<String> flow113 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data113.b(new AnonymousClass2(flowCollector, str41110), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    firmwareController$checkUpdateFromCache$1.l = str23;
                    firmwareController$checkUpdateFromCache$1.n = z10;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z11;
                    firmwareController$checkUpdateFromCache$1.q = j2;
                    firmwareController$checkUpdateFromCache$1.w = 4;
                    objO4 = FlowKt.o(flow113, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons3 = coroutineSingletons15;
                    if (objO4 == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    objectRef2 = objectRef;
                    str24 = str23;
                    firmwareDevice5 = firmwareDevice4;
                    obj3 = objO4;
                    j3 = j2;
                    i8 = i6;
                    j4 = jLongValue;
                    str25 = (String) obj3;
                    final String str41111 = firmwareDevice5.c;
                    str41111.getClass();
                    j5 = j3;
                    CoroutineSingletons coroutineSingletons16 = coroutineSingletons3;
                    preferenceDataStore3 = preferenceDataStore2;
                    final Flow data114 = preferenceDataStore3.a.getD();
                    Flow<Long> flow114 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data114.b(new AnonymousClass2(flowCollector, str41111), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef2;
                    firmwareController$checkUpdateFromCache$1.l = str24;
                    firmwareController$checkUpdateFromCache$1.m = str25;
                    firmwareController$checkUpdateFromCache$1.n = z10;
                    firmwareController$checkUpdateFromCache$1.p = j4;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z11;
                    z12 = z11;
                    str26 = str24;
                    firmwareController$checkUpdateFromCache$1.q = j5;
                    firmwareController$checkUpdateFromCache$1.w = 5;
                    objO5 = FlowKt.o(flow114, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons4 = coroutineSingletons16;
                    if (objO5 == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    boolean z113 = i8 == true ? 1 : 0;
                    str27 = str25;
                    i9 = z113 ? 1 : 0;
                    z13 = z10;
                    firmwareCache3 = firmwareCache;
                    j6 = j4;
                    str28 = str26;
                    obj4 = objO5;
                    z14 = z12;
                    j7 = j5;
                    j8 = j7;
                    jLongValue3 = ((Number) obj4).longValue();
                    coroutineSingletons5 = coroutineSingletons4;
                    final String str41112 = firmwareDevice5.c;
                    str41112.getClass();
                    final Flow data115 = preferenceDataStore3.a.getD();
                    Flow<Boolean> flow115 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data115.b(new AnonymousClass2(flowCollector, str41112), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                    firmwareController$checkUpdateFromCache$1.k = objectRef2;
                    firmwareController$checkUpdateFromCache$1.l = str28;
                    firmwareController$checkUpdateFromCache$1.m = str27;
                    firmwareController$checkUpdateFromCache$1.n = z13;
                    firmwareController$checkUpdateFromCache$1.p = j6;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i9;
                    firmwareController$checkUpdateFromCache$1.o = z14;
                    firmwareController$checkUpdateFromCache$1.q = j8;
                    firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                    firmwareController$checkUpdateFromCache$1.w = 6;
                    objO6 = FlowKt.o(flow115, firmwareController$checkUpdateFromCache$1);
                    if (objO6 == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                    i11 = i3;
                    j9 = j8;
                    firmwareDevice2 = firmwareDevice5;
                    i12 = i9;
                    obj5 = objO6;
                    j10 = jLongValue3;
                    objectRef = objectRef2;
                    firmwareCache = firmwareCache3;
                    zBooleanValue = ((Boolean) obj5).booleanValue();
                    Json json14 = FirmwareUtils.a;
                    String str516 = Path.g;
                    firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                    if (str28 != null) {
                        boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        boolValueOf = null;
                    }
                    if (str27 != null) {
                        boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                    } else {
                        boolValueOf2 = null;
                    }
                    if (firmwareUpgradeDataG3 != null) {
                        str31 = firmwareUpgradeDataG3.a;
                    } else {
                        str31 = null;
                    }
                    if (firmwareUpgradeDataG3 != null) {
                        str32 = firmwareUpgradeDataG3.h;
                    } else {
                        str32 = null;
                    }
                    i14 = i12;
                    str33 = str27;
                    str3 = str22;
                    Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                    zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                    Log.i(str3, str + zB);
                    if (zB) {
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb16 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb16.append(j9);
                        sb16.append(str21);
                        sb16.append(f3);
                        str34 = str4;
                        sb16.append(str34);
                        sb16.append(z15);
                        Log.i(str3, sb16.toString());
                        String strH8 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d9 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH8, d9, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                    } else {
                        str30 = str4;
                        String str517 = firmwareDevice2.c;
                        if (str28 != null) {
                            i = 1;
                            boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            i = 1;
                            boolValueOf3 = null;
                        }
                        BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str517 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                        r7 = i14 == true ? 1 : 0;
                        str2 = str30;
                        firmwareDevice2 = firmwareDevice2;
                        i2 = i;
                        r6 = r7;
                    }
                    break;
                } else {
                    String str518 = Path.g;
                    firmwareUpgradeDataG = FirmwareUtils.g(Path.Companion.a(strU2, false));
                    if (firmwareUpgradeDataG != null) {
                        str12 = firmwareUpgradeDataG.d;
                    } else {
                        str12 = null;
                    }
                    if (firmwareUpgradeDataG != null) {
                        str13 = firmwareUpgradeDataG.a;
                    } else {
                        str13 = null;
                    }
                    if (firmwareUpgradeDataG != null) {
                        str14 = firmwareUpgradeDataG.h;
                    } else {
                        str14 = null;
                    }
                    if (str12 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    boolean z114 = !z4;
                    if (firmwareUpgradeDataG != null) {
                        d = new Double(firmwareUpgradeDataG.b);
                    } else {
                        d = null;
                    }
                    Log.i("FirmwareController", str9 + str13 + ", versionName=" + str14 + ", sha256Present=" + z114 + ", size=" + d);
                    zC = FirmwareUtils.c(Path.Companion.a(strU, false), str12);
                    StringBuilder sb17 = new StringBuilder(str8);
                    sb17.append(zC);
                    Log.i("FirmwareController", sb17.toString());
                    if (zC) {
                        objectRef.f = firmwareUpgradeDataG;
                        if (firmwareUpgradeDataG != null) {
                            fFloatValue = 0.0f;
                        } else {
                            fFloatValue = 0.0f;
                        }
                        if (fFloatValue > f) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (firmwareUpgradeDataG != null) {
                            str15 = firmwareUpgradeDataG.a;
                        } else {
                            str15 = null;
                        }
                        StringBuilder sb18 = new StringBuilder("checkUpdateFromCache: asset versionCompare target=");
                        sb18.append(str15);
                        sb18.append(", current=");
                        sb18.append(f);
                        str16 = str4;
                        sb18.append(str16);
                        sb18.append(z7);
                        Log.i("FirmwareController", sb18.toString());
                        str3 = "FirmwareController";
                        i2 = 0;
                        i = 1;
                        r6 = z7;
                        str2 = str16;
                        break;
                    } else {
                        str11 = str4;
                        if (str12 != null) {
                            if (StringsKt.B(str12)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            StringBuilder sb19 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                            sb19.append(strU);
                            sb19.append(", checksumPresent=");
                            sb19.append(!z5);
                            Log.e("FirmwareController", sb19.toString(), null);
                            str2 = str11;
                            str3 = "FirmwareController";
                            i2 = 1;
                            z6 = false;
                            i = 1;
                            r6 = z6;
                        } else {
                            z5 = true;
                            StringBuilder sb110 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                            sb110.append(strU);
                            sb110.append(", checksumPresent=");
                            sb110.append(!z5);
                            Log.e("FirmwareController", sb110.toString(), null);
                            str2 = str11;
                            str3 = "FirmwareController";
                            i2 = 1;
                            z6 = false;
                            i = 1;
                            r6 = z6;
                        }
                    }
                }
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 1:
                z2 = firmwareController$checkUpdateFromCache$1.n;
                firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                objO = obj;
                jLongValue = ((Number) objO).longValue();
                String str41113 = firmwareDevice2.c;
                f = firmwareDevice2.g;
                firmwareController$checkUpdateFromCache$2 = firmwareController$checkUpdateFromCache$1;
                str4 = ", isAvailable=";
                Log.i("FirmwareController", "checkUpdateFromCache: model=" + str41113 + ", currentVersion=" + f + ", lastDownloadedVersion=" + jLongValue + ", checkAssets=" + z2);
                Json json15 = FirmwareUtils.a;
                firmwareAssetPathsD = FirmwareUtils.d(androidResourceReader, firmwareDevice2);
                String str41114 = firmwareAssetPathsD.c;
                z3 = z2;
                pathH = path.h("firmware").h(firmwareAssetPathsD.d);
                jvmSystemFileSystem = FileSystem.f;
                if (!jvmSystemFileSystem.i(pathH)) {
                    jvmSystemFileSystem.d(pathH);
                }
                pathH2 = pathH.h("OTA.bin");
                pathH3 = pathH.h("upgrade.json");
                str5 = str41114 + "/OTA.bin";
                str6 = str41114 + "/upgrade.json";
                if (firmwareAssetPathsD.g) {
                    if (jvmSystemFileSystem.i(pathH2)) {
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache directory is empty");
                        str7 = "checkUpdateFromCache: source=";
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        str9 = "checkUpdateFromCache: asset metadata version=";
                    } else {
                        BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: cache found!!");
                        strA = androidResourceReader.a(str6);
                        if (strA == null) {
                            strA = "";
                        }
                        str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                        firmwareUpgradeDataG2 = FirmwareUtils.g(pathH3);
                        str9 = "checkUpdateFromCache: asset metadata version=";
                        Json json16 = FirmwareUtils.a;
                        json16.getClass();
                        str7 = "checkUpdateFromCache: source=";
                        firmwareUpgradeData = (FirmwareUpgradeData) json16.a(FirmwareUpgradeData.INSTANCE.serializer(), strA);
                        if (firmwareUpgradeDataG2 != null) {
                            fFloatValue2 = jLongValue;
                        } else {
                            fFloatValue2 = jLongValue;
                        }
                        if (z3) {
                            fC1 = StringsKt.c0(firmwareUpgradeData.a);
                            if (fC1 != null) {
                                fFloatValue3 = fC1.floatValue();
                            } else {
                                fFloatValue3 = 0.0f;
                            }
                            if (fFloatValue3 > fFloatValue2) {
                            }
                        }
                    }
                    BudsLogger.a("FirmwareUtils", "getCachedFirmwareDetails: copying assets to cache");
                    sourceB = androidResourceReader.b(str5);
                    if (sourceB != null) {
                        realBufferedSinkB2 = Okio.b(jvmSystemFileSystem.M(pathH2, false));
                        realBufferedSinkB2.Y0(sourceB);
                        realBufferedSinkB2.close();
                        sourceB.close();
                    }
                    sourceB2 = androidResourceReader.b(str6);
                    if (sourceB2 != null) {
                        realBufferedSinkB = Okio.b(jvmSystemFileSystem.M(pathH3, false));
                        realBufferedSinkB.Y0(sourceB2);
                        realBufferedSinkB.close();
                        sourceB2.close();
                    }
                } else {
                    str7 = "checkUpdateFromCache: source=";
                    str8 = "checkUpdateFromCache: asset SHA256 integrityOk=";
                    str9 = "checkUpdateFromCache: asset metadata version=";
                }
                strU = pathH2.f.u();
                strU2 = pathH3.f.u();
                firmwareCache = new FirmwareCache(strU, strU2);
                Log.i("FirmwareController", "checkUpdateFromCache: resolved cache paths bin=" + strU + ", upgradeJson=" + strU2);
                objectRef = new Ref.ObjectRef();
                zF = FirmwareUtils.f(androidResourceReader, firmwareDevice2, path);
                if (zF) {
                    str10 = "assets";
                } else {
                    str10 = "downloaded-cache";
                }
                Log.i("FirmwareController", str7.concat(str10));
                if (zF) {
                    str18 = str4;
                    str19 = ", current=";
                    final String str41115 = firmwareDevice2.c;
                    str41115.getClass();
                    preferenceDataStore = preferenceDataStore4;
                    final Flow data22 = preferenceDataStore.a.getD();
                    Flow<Long> flow22 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedVersion$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.f(this.g));
                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data22.b(new AnonymousClass2(flowCollector, str41115), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1 = firmwareController$checkUpdateFromCache$2;
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    z8 = z3;
                    firmwareController$checkUpdateFromCache$1.n = z8;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = 0;
                    firmwareController$checkUpdateFromCache$1.t = 0;
                    firmwareController$checkUpdateFromCache$1.o = zF;
                    firmwareController$checkUpdateFromCache$1.w = 2;
                    objO2 = FlowKt.o(flow22, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons2 = coroutineSingletons;
                    if (objO2 == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    obj = objO2;
                    i3 = 0;
                    i4 = 0;
                    z9 = zF;
                    str4 = str18;
                    jLongValue2 = ((Number) obj).longValue();
                    final String str4121 = firmwareDevice2.c;
                    str4121.getClass();
                    str21 = str19;
                    final Flow data116 = preferenceDataStore.a.getD();
                    str22 = "FirmwareController";
                    Flow<String> flow116 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data116.b(new AnonymousClass2(flowCollector, str4121), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    firmwareController$checkUpdateFromCache$1.n = z8;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z9;
                    firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                    firmwareController$checkUpdateFromCache$1.w = 3;
                    objO3 = FlowKt.o(flow116, firmwareController$checkUpdateFromCache$1);
                    if (objO3 == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    z10 = z8;
                    j = jLongValue2;
                    obj2 = objO3;
                    z11 = z9;
                    i6 = i4;
                    firmwareDevice4 = firmwareDevice2;
                    j2 = j;
                    str23 = (String) obj2;
                    final String str41116 = firmwareDevice4.c;
                    str41116.getClass();
                    CoroutineSingletons coroutineSingletons17 = coroutineSingletons2;
                    final Flow data117 = preferenceDataStore.a.getD();
                    preferenceDataStore2 = preferenceDataStore;
                    Flow<String> flow117 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data117.b(new AnonymousClass2(flowCollector, str41116), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef;
                    firmwareController$checkUpdateFromCache$1.l = str23;
                    firmwareController$checkUpdateFromCache$1.n = z10;
                    firmwareController$checkUpdateFromCache$1.p = jLongValue;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z11;
                    firmwareController$checkUpdateFromCache$1.q = j2;
                    firmwareController$checkUpdateFromCache$1.w = 4;
                    objO4 = FlowKt.o(flow117, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons3 = coroutineSingletons17;
                    if (objO4 == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    objectRef2 = objectRef;
                    str24 = str23;
                    firmwareDevice5 = firmwareDevice4;
                    obj3 = objO4;
                    j3 = j2;
                    i8 = i6;
                    j4 = jLongValue;
                    str25 = (String) obj3;
                    final String str41117 = firmwareDevice5.c;
                    str41117.getClass();
                    j5 = j3;
                    CoroutineSingletons coroutineSingletons18 = coroutineSingletons3;
                    preferenceDataStore3 = preferenceDataStore2;
                    final Flow data118 = preferenceDataStore3.a.getD();
                    Flow<Long> flow118 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                    Long l2 = new Long(l != null ? l.longValue() : -1L);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data118.b(new AnonymousClass2(flowCollector, str41117), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                    firmwareController$checkUpdateFromCache$1.k = objectRef2;
                    firmwareController$checkUpdateFromCache$1.l = str24;
                    firmwareController$checkUpdateFromCache$1.m = str25;
                    firmwareController$checkUpdateFromCache$1.n = z10;
                    firmwareController$checkUpdateFromCache$1.p = j4;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                    firmwareController$checkUpdateFromCache$1.o = z11;
                    z12 = z11;
                    str26 = str24;
                    firmwareController$checkUpdateFromCache$1.q = j5;
                    firmwareController$checkUpdateFromCache$1.w = 5;
                    objO5 = FlowKt.o(flow118, firmwareController$checkUpdateFromCache$1);
                    coroutineSingletons4 = coroutineSingletons18;
                    if (objO5 == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    boolean z115 = i8 == true ? 1 : 0;
                    str27 = str25;
                    i9 = z115 ? 1 : 0;
                    z13 = z10;
                    firmwareCache3 = firmwareCache;
                    j6 = j4;
                    str28 = str26;
                    obj4 = objO5;
                    z14 = z12;
                    j7 = j5;
                    j8 = j7;
                    jLongValue3 = ((Number) obj4).longValue();
                    coroutineSingletons5 = coroutineSingletons4;
                    final String str41118 = firmwareDevice5.c;
                    str41118.getClass();
                    final Flow data119 = preferenceDataStore3.a.getD();
                    Flow<Boolean> flow119 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @SourceDebugExtension
                        public final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector f;
                            public final /* synthetic */ String g;

                            /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                            public final class AnonymousClass1 extends ContinuationImpl {
                                public /* synthetic */ Object i;
                                public int j;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.i = obj;
                                    this.j |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.f = flowCollector;
                                this.g = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.j;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.j = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.i;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i2 = anonymousClass1.j;
                                if (i2 == 0) {
                                    ResultKt.b(obj2);
                                    Preferences.Key key = FirmwareRepository.b;
                                    Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object b(FlowCollector flowCollector, Continuation continuation) {
                            Object objB = data119.b(new AnonymousClass2(flowCollector, str41118), continuation);
                            return objB == CoroutineSingletons.f ? objB : Unit.a;
                        }
                    };
                    firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                    firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                    firmwareController$checkUpdateFromCache$1.k = objectRef2;
                    firmwareController$checkUpdateFromCache$1.l = str28;
                    firmwareController$checkUpdateFromCache$1.m = str27;
                    firmwareController$checkUpdateFromCache$1.n = z13;
                    firmwareController$checkUpdateFromCache$1.p = j6;
                    firmwareController$checkUpdateFromCache$1.s = i3;
                    firmwareController$checkUpdateFromCache$1.t = i9;
                    firmwareController$checkUpdateFromCache$1.o = z14;
                    firmwareController$checkUpdateFromCache$1.q = j8;
                    firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                    firmwareController$checkUpdateFromCache$1.w = 6;
                    objO6 = FlowKt.o(flow119, firmwareController$checkUpdateFromCache$1);
                    if (objO6 == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                    i11 = i3;
                    j9 = j8;
                    firmwareDevice2 = firmwareDevice5;
                    i12 = i9;
                    obj5 = objO6;
                    j10 = jLongValue3;
                    objectRef = objectRef2;
                    firmwareCache = firmwareCache3;
                    zBooleanValue = ((Boolean) obj5).booleanValue();
                    Json json17 = FirmwareUtils.a;
                    String str519 = Path.g;
                    firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                    if (str28 != null) {
                        boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        boolValueOf = null;
                    }
                    if (str27 != null) {
                        boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                    } else {
                        boolValueOf2 = null;
                    }
                    if (firmwareUpgradeDataG3 != null) {
                        str31 = firmwareUpgradeDataG3.a;
                    } else {
                        str31 = null;
                    }
                    if (firmwareUpgradeDataG3 != null) {
                        str32 = firmwareUpgradeDataG3.h;
                    } else {
                        str32 = null;
                    }
                    i14 = i12;
                    str33 = str27;
                    str3 = str22;
                    Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                    zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                    Log.i(str3, str + zB);
                    if (zB) {
                        f2 = j9;
                        f3 = firmwareDevice2.g;
                        if (f2 > f3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        StringBuilder sb111 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                        sb111.append(j9);
                        sb111.append(str21);
                        sb111.append(f3);
                        str34 = str4;
                        sb111.append(str34);
                        sb111.append(z15);
                        Log.i(str3, sb111.toString());
                        String strH9 = FirmwareUtils.h(String.valueOf(j9));
                        if (j10 <= 0) {
                            dRint = 0.0d;
                        } else {
                            dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                        }
                        double d10 = dRint;
                        if (firmwareUpgradeDataG3 != null) {
                            str35 = str33;
                        } else {
                            str35 = str33;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str36 = firmwareUpgradeDataG3.d;
                        } else {
                            str36 = null;
                        }
                        if (str36 == null) {
                            str37 = "";
                        } else {
                            str37 = str36;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            str38 = firmwareUpgradeDataG3.e;
                        } else {
                            str38 = null;
                        }
                        if (str38 == null) {
                            str39 = "";
                        } else {
                            str39 = str38;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            map = firmwareUpgradeDataG3.g;
                        } else {
                            map = null;
                        }
                        if (firmwareUpgradeDataG3 != null) {
                            strValueOf = String.valueOf(j9);
                        } else {
                            strValueOf = String.valueOf(j9);
                        }
                        objectRef.f = new FirmwareUpgradeData(strH9, d10, str35, str37, str39, zBooleanValue, map, strValueOf);
                        i2 = i11;
                        str2 = str34;
                        firmwareDevice2 = firmwareDevice2;
                        z6 = z15;
                        i = 1;
                        r6 = z6;
                    } else {
                        str30 = str4;
                        String str5110 = firmwareDevice2.c;
                        if (str28 != null) {
                            i = 1;
                            boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                        } else {
                            i = 1;
                            boolValueOf3 = null;
                        }
                        BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str5110 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                        r7 = i14 == true ? 1 : 0;
                        str2 = str30;
                        firmwareDevice2 = firmwareDevice2;
                        i2 = i;
                        r6 = r7;
                    }
                    break;
                } else {
                    String str5111 = Path.g;
                    firmwareUpgradeDataG = FirmwareUtils.g(Path.Companion.a(strU2, false));
                    if (firmwareUpgradeDataG != null) {
                        str12 = firmwareUpgradeDataG.d;
                    } else {
                        str12 = null;
                    }
                    if (firmwareUpgradeDataG != null) {
                        str13 = firmwareUpgradeDataG.a;
                    } else {
                        str13 = null;
                    }
                    if (firmwareUpgradeDataG != null) {
                        str14 = firmwareUpgradeDataG.h;
                    } else {
                        str14 = null;
                    }
                    if (str12 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    boolean z116 = !z4;
                    if (firmwareUpgradeDataG != null) {
                        d = new Double(firmwareUpgradeDataG.b);
                    } else {
                        d = null;
                    }
                    Log.i("FirmwareController", str9 + str13 + ", versionName=" + str14 + ", sha256Present=" + z116 + ", size=" + d);
                    zC = FirmwareUtils.c(Path.Companion.a(strU, false), str12);
                    StringBuilder sb112 = new StringBuilder(str8);
                    sb112.append(zC);
                    Log.i("FirmwareController", sb112.toString());
                    if (zC) {
                        objectRef.f = firmwareUpgradeDataG;
                        if (firmwareUpgradeDataG != null) {
                            fFloatValue = 0.0f;
                        } else {
                            fFloatValue = 0.0f;
                        }
                        if (fFloatValue > f) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (firmwareUpgradeDataG != null) {
                            str15 = firmwareUpgradeDataG.a;
                        } else {
                            str15 = null;
                        }
                        StringBuilder sb113 = new StringBuilder("checkUpdateFromCache: asset versionCompare target=");
                        sb113.append(str15);
                        sb113.append(", current=");
                        sb113.append(f);
                        str16 = str4;
                        sb113.append(str16);
                        sb113.append(z7);
                        Log.i("FirmwareController", sb113.toString());
                        str3 = "FirmwareController";
                        i2 = 0;
                        i = 1;
                        r6 = z7;
                        str2 = str16;
                        break;
                    } else {
                        str11 = str4;
                        if (str12 != null) {
                            if (StringsKt.B(str12)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            StringBuilder sb114 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                            sb114.append(strU);
                            sb114.append(", checksumPresent=");
                            sb114.append(!z5);
                            Log.e("FirmwareController", sb114.toString(), null);
                            str2 = str11;
                            str3 = "FirmwareController";
                            i2 = 1;
                            z6 = false;
                            i = 1;
                            r6 = z6;
                        } else {
                            z5 = true;
                            StringBuilder sb115 = new StringBuilder("checkUpdateFromCache: asset firmware integrity failed. bin=");
                            sb115.append(strU);
                            sb115.append(", checksumPresent=");
                            sb115.append(!z5);
                            Log.e("FirmwareController", sb115.toString(), null);
                            str2 = str11;
                            str3 = "FirmwareController";
                            i2 = 1;
                            z6 = false;
                            i = 1;
                            r6 = z6;
                        }
                    }
                }
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 2:
                boolean z25 = firmwareController$checkUpdateFromCache$1.o;
                i5 = firmwareController$checkUpdateFromCache$1.t;
                int i110 = firmwareController$checkUpdateFromCache$1.s;
                jLongValue = firmwareController$checkUpdateFromCache$1.p;
                boolean z26 = firmwareController$checkUpdateFromCache$1.n;
                objectRef = firmwareController$checkUpdateFromCache$1.k;
                firmwareCache = firmwareController$checkUpdateFromCache$1.j;
                firmwareDevice3 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                zF = z25;
                str19 = ", current=";
                str18 = ", isAvailable=";
                z8 = z26;
                preferenceDataStore = preferenceDataStore4;
                i3 = i110;
                i4 = i5;
                firmwareDevice2 = firmwareDevice3;
                coroutineSingletons2 = coroutineSingletons;
                z9 = zF;
                str4 = str18;
                jLongValue2 = ((Number) obj).longValue();
                final String str4122 = firmwareDevice2.c;
                str4122.getClass();
                str21 = str19;
                final Flow data1110 = preferenceDataStore.a.getD();
                str22 = "FirmwareController";
                Flow<String> flow1110 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedMD5$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.b(this.g));
                                anonymousClass1.j = 1;
                                if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1110.b(new AnonymousClass2(flowCollector, str4122), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice2;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef;
                firmwareController$checkUpdateFromCache$1.n = z8;
                firmwareController$checkUpdateFromCache$1.p = jLongValue;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i4 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z9;
                firmwareController$checkUpdateFromCache$1.q = jLongValue2;
                firmwareController$checkUpdateFromCache$1.w = 3;
                objO3 = FlowKt.o(flow1110, firmwareController$checkUpdateFromCache$1);
                if (objO3 == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                z10 = z8;
                j = jLongValue2;
                obj2 = objO3;
                z11 = z9;
                i6 = i4;
                firmwareDevice4 = firmwareDevice2;
                j2 = j;
                str23 = (String) obj2;
                final String str41119 = firmwareDevice4.c;
                str41119.getClass();
                CoroutineSingletons coroutineSingletons19 = coroutineSingletons2;
                final Flow data1111 = preferenceDataStore.a.getD();
                preferenceDataStore2 = preferenceDataStore;
                Flow<String> flow1111 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                anonymousClass1.j = 1;
                                if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1111.b(new AnonymousClass2(flowCollector, str41119), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef;
                firmwareController$checkUpdateFromCache$1.l = str23;
                firmwareController$checkUpdateFromCache$1.n = z10;
                firmwareController$checkUpdateFromCache$1.p = jLongValue;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z11;
                firmwareController$checkUpdateFromCache$1.q = j2;
                firmwareController$checkUpdateFromCache$1.w = 4;
                objO4 = FlowKt.o(flow1111, firmwareController$checkUpdateFromCache$1);
                coroutineSingletons3 = coroutineSingletons19;
                if (objO4 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                objectRef2 = objectRef;
                str24 = str23;
                firmwareDevice5 = firmwareDevice4;
                obj3 = objO4;
                j3 = j2;
                i8 = i6;
                j4 = jLongValue;
                str25 = (String) obj3;
                final String str411110 = firmwareDevice5.c;
                str411110.getClass();
                j5 = j3;
                CoroutineSingletons coroutineSingletons110 = coroutineSingletons3;
                preferenceDataStore3 = preferenceDataStore2;
                final Flow data1112 = preferenceDataStore3.a.getD();
                Flow<Long> flow1112 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                Long l2 = new Long(l != null ? l.longValue() : -1L);
                                anonymousClass1.j = 1;
                                if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1112.b(new AnonymousClass2(flowCollector, str411110), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str24;
                firmwareController$checkUpdateFromCache$1.m = str25;
                firmwareController$checkUpdateFromCache$1.n = z10;
                firmwareController$checkUpdateFromCache$1.p = j4;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z11;
                z12 = z11;
                str26 = str24;
                firmwareController$checkUpdateFromCache$1.q = j5;
                firmwareController$checkUpdateFromCache$1.w = 5;
                objO5 = FlowKt.o(flow1112, firmwareController$checkUpdateFromCache$1);
                coroutineSingletons4 = coroutineSingletons110;
                if (objO5 == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                boolean z117 = i8 == true ? 1 : 0;
                str27 = str25;
                i9 = z117 ? 1 : 0;
                z13 = z10;
                firmwareCache3 = firmwareCache;
                j6 = j4;
                str28 = str26;
                obj4 = objO5;
                z14 = z12;
                j7 = j5;
                j8 = j7;
                jLongValue3 = ((Number) obj4).longValue();
                coroutineSingletons5 = coroutineSingletons4;
                final String str411111 = firmwareDevice5.c;
                str411111.getClass();
                final Flow data1113 = preferenceDataStore3.a.getD();
                Flow<Boolean> flow1113 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                anonymousClass1.j = 1;
                                if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1113.b(new AnonymousClass2(flowCollector, str411111), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str28;
                firmwareController$checkUpdateFromCache$1.m = str27;
                firmwareController$checkUpdateFromCache$1.n = z13;
                firmwareController$checkUpdateFromCache$1.p = j6;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i9;
                firmwareController$checkUpdateFromCache$1.o = z14;
                firmwareController$checkUpdateFromCache$1.q = j8;
                firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                firmwareController$checkUpdateFromCache$1.w = 6;
                objO6 = FlowKt.o(flow1113, firmwareController$checkUpdateFromCache$1);
                if (objO6 == coroutineSingletons5) {
                    return coroutineSingletons5;
                }
                i11 = i3;
                j9 = j8;
                firmwareDevice2 = firmwareDevice5;
                i12 = i9;
                obj5 = objO6;
                j10 = jLongValue3;
                objectRef = objectRef2;
                firmwareCache = firmwareCache3;
                zBooleanValue = ((Boolean) obj5).booleanValue();
                Json json18 = FirmwareUtils.a;
                String str5112 = Path.g;
                firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                if (str28 != null) {
                    boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                } else {
                    boolValueOf = null;
                }
                if (str27 != null) {
                    boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                } else {
                    boolValueOf2 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str31 = firmwareUpgradeDataG3.a;
                } else {
                    str31 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str32 = firmwareUpgradeDataG3.h;
                    break;
                } else {
                    str32 = null;
                }
                i14 = i12;
                str33 = str27;
                str3 = str22;
                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                Log.i(str3, str + zB);
                if (zB) {
                    str30 = str4;
                    String str5113 = firmwareDevice2.c;
                    if (str28 != null) {
                        i = 1;
                        boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        i = 1;
                        boolValueOf3 = null;
                    }
                    BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str5113 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                    r7 = i14 == true ? 1 : 0;
                    str2 = str30;
                    firmwareDevice2 = firmwareDevice2;
                    i2 = i;
                    r6 = r7;
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                }
                f2 = j9;
                f3 = firmwareDevice2.g;
                if (f2 > f3) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                StringBuilder sb116 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                sb116.append(j9);
                sb116.append(str21);
                sb116.append(f3);
                str34 = str4;
                sb116.append(str34);
                sb116.append(z15);
                Log.i(str3, sb116.toString());
                String strH10 = FirmwareUtils.h(String.valueOf(j9));
                if (j10 <= 0) {
                    dRint = 0.0d;
                } else {
                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                }
                double d11 = dRint;
                if (firmwareUpgradeDataG3 != null) {
                    str35 = str33;
                } else {
                    str35 = str33;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str36 = firmwareUpgradeDataG3.d;
                } else {
                    str36 = null;
                }
                if (str36 == null) {
                    str37 = "";
                } else {
                    str37 = str36;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str38 = firmwareUpgradeDataG3.e;
                } else {
                    str38 = null;
                }
                if (str38 == null) {
                    str39 = "";
                } else {
                    str39 = str38;
                }
                if (firmwareUpgradeDataG3 != null) {
                    map = firmwareUpgradeDataG3.g;
                } else {
                    map = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    strValueOf = String.valueOf(j9);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                objectRef.f = new FirmwareUpgradeData(strH10, d11, str35, str37, str39, zBooleanValue, map, strValueOf);
                i2 = i11;
                str2 = str34;
                firmwareDevice2 = firmwareDevice2;
                z6 = z15;
                i = 1;
                r6 = z6;
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 3:
                long j13 = firmwareController$checkUpdateFromCache$1.q;
                z11 = firmwareController$checkUpdateFromCache$1.o;
                int i111 = firmwareController$checkUpdateFromCache$1.t;
                int i112 = firmwareController$checkUpdateFromCache$1.s;
                jLongValue = firmwareController$checkUpdateFromCache$1.p;
                boolean z27 = firmwareController$checkUpdateFromCache$1.n;
                objectRef3 = firmwareController$checkUpdateFromCache$1.k;
                firmwareCache2 = firmwareController$checkUpdateFromCache$1.j;
                i7 = i111;
                firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                str4 = ", isAvailable=";
                str21 = ", current=";
                obj2 = obj;
                str22 = "FirmwareController";
                z10 = z27;
                objectRef = objectRef3;
                firmwareCache = firmwareCache2;
                j = j13;
                preferenceDataStore = preferenceDataStore4;
                i3 = i112;
                coroutineSingletons2 = coroutineSingletons;
                i6 = i7;
                firmwareDevice4 = firmwareDevice2;
                j2 = j;
                str23 = (String) obj2;
                final String str411112 = firmwareDevice4.c;
                str411112.getClass();
                CoroutineSingletons coroutineSingletons111 = coroutineSingletons2;
                final Flow data1114 = preferenceDataStore.a.getD();
                preferenceDataStore2 = preferenceDataStore;
                Flow<String> flow1114 = new Flow<String>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedNotes$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Object objB = ((Preferences) obj).b(FirmwareRepository.Companion.c(this.g));
                                anonymousClass1.j = 1;
                                if (this.f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1114.b(new AnonymousClass2(flowCollector, str411112), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice4;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef;
                firmwareController$checkUpdateFromCache$1.l = str23;
                firmwareController$checkUpdateFromCache$1.n = z10;
                firmwareController$checkUpdateFromCache$1.p = jLongValue;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i6 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z11;
                firmwareController$checkUpdateFromCache$1.q = j2;
                firmwareController$checkUpdateFromCache$1.w = 4;
                objO4 = FlowKt.o(flow1114, firmwareController$checkUpdateFromCache$1);
                coroutineSingletons3 = coroutineSingletons111;
                if (objO4 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                objectRef2 = objectRef;
                str24 = str23;
                firmwareDevice5 = firmwareDevice4;
                obj3 = objO4;
                j3 = j2;
                i8 = i6;
                j4 = jLongValue;
                str25 = (String) obj3;
                final String str411113 = firmwareDevice5.c;
                str411113.getClass();
                j5 = j3;
                CoroutineSingletons coroutineSingletons112 = coroutineSingletons3;
                preferenceDataStore3 = preferenceDataStore2;
                final Flow data1115 = preferenceDataStore3.a.getD();
                Flow<Long> flow1115 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                Long l2 = new Long(l != null ? l.longValue() : -1L);
                                anonymousClass1.j = 1;
                                if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1115.b(new AnonymousClass2(flowCollector, str411113), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str24;
                firmwareController$checkUpdateFromCache$1.m = str25;
                firmwareController$checkUpdateFromCache$1.n = z10;
                firmwareController$checkUpdateFromCache$1.p = j4;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z11;
                z12 = z11;
                str26 = str24;
                firmwareController$checkUpdateFromCache$1.q = j5;
                firmwareController$checkUpdateFromCache$1.w = 5;
                objO5 = FlowKt.o(flow1115, firmwareController$checkUpdateFromCache$1);
                coroutineSingletons4 = coroutineSingletons112;
                if (objO5 == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                boolean z118 = i8 == true ? 1 : 0;
                str27 = str25;
                i9 = z118 ? 1 : 0;
                z13 = z10;
                firmwareCache3 = firmwareCache;
                j6 = j4;
                str28 = str26;
                obj4 = objO5;
                z14 = z12;
                j7 = j5;
                j8 = j7;
                jLongValue3 = ((Number) obj4).longValue();
                coroutineSingletons5 = coroutineSingletons4;
                final String str411114 = firmwareDevice5.c;
                str411114.getClass();
                final Flow data1116 = preferenceDataStore3.a.getD();
                Flow<Boolean> flow1116 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                anonymousClass1.j = 1;
                                if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1116.b(new AnonymousClass2(flowCollector, str411114), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str28;
                firmwareController$checkUpdateFromCache$1.m = str27;
                firmwareController$checkUpdateFromCache$1.n = z13;
                firmwareController$checkUpdateFromCache$1.p = j6;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i9;
                firmwareController$checkUpdateFromCache$1.o = z14;
                firmwareController$checkUpdateFromCache$1.q = j8;
                firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                firmwareController$checkUpdateFromCache$1.w = 6;
                objO6 = FlowKt.o(flow1116, firmwareController$checkUpdateFromCache$1);
                if (objO6 == coroutineSingletons5) {
                    return coroutineSingletons5;
                }
                i11 = i3;
                j9 = j8;
                firmwareDevice2 = firmwareDevice5;
                i12 = i9;
                obj5 = objO6;
                j10 = jLongValue3;
                objectRef = objectRef2;
                firmwareCache = firmwareCache3;
                zBooleanValue = ((Boolean) obj5).booleanValue();
                Json json19 = FirmwareUtils.a;
                String str5114 = Path.g;
                firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                if (str28 != null) {
                    boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                } else {
                    boolValueOf = null;
                }
                if (str27 != null) {
                    boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                } else {
                    boolValueOf2 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str31 = firmwareUpgradeDataG3.a;
                } else {
                    str31 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str32 = firmwareUpgradeDataG3.h;
                    break;
                } else {
                    str32 = null;
                }
                i14 = i12;
                str33 = str27;
                str3 = str22;
                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                Log.i(str3, str + zB);
                if (zB) {
                    str30 = str4;
                    String str5115 = firmwareDevice2.c;
                    if (str28 != null) {
                        i = 1;
                        boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        i = 1;
                        boolValueOf3 = null;
                    }
                    BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str5115 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                    r7 = i14 == true ? 1 : 0;
                    str2 = str30;
                    firmwareDevice2 = firmwareDevice2;
                    i2 = i;
                    r6 = r7;
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                }
                f2 = j9;
                f3 = firmwareDevice2.g;
                if (f2 > f3) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                StringBuilder sb117 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                sb117.append(j9);
                sb117.append(str21);
                sb117.append(f3);
                str34 = str4;
                sb117.append(str34);
                sb117.append(z15);
                Log.i(str3, sb117.toString());
                String strH11 = FirmwareUtils.h(String.valueOf(j9));
                if (j10 <= 0) {
                    dRint = 0.0d;
                } else {
                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                }
                double d12 = dRint;
                if (firmwareUpgradeDataG3 != null) {
                    str35 = str33;
                } else {
                    str35 = str33;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str36 = firmwareUpgradeDataG3.d;
                } else {
                    str36 = null;
                }
                if (str36 == null) {
                    str37 = "";
                } else {
                    str37 = str36;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str38 = firmwareUpgradeDataG3.e;
                } else {
                    str38 = null;
                }
                if (str38 == null) {
                    str39 = "";
                } else {
                    str39 = str38;
                }
                if (firmwareUpgradeDataG3 != null) {
                    map = firmwareUpgradeDataG3.g;
                } else {
                    map = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    strValueOf = String.valueOf(j9);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                objectRef.f = new FirmwareUpgradeData(strH11, d12, str35, str37, str39, zBooleanValue, map, strValueOf);
                i2 = i11;
                str2 = str34;
                firmwareDevice2 = firmwareDevice2;
                z6 = z15;
                i = 1;
                r6 = z6;
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 4:
                j3 = firmwareController$checkUpdateFromCache$1.q;
                z11 = firmwareController$checkUpdateFromCache$1.o;
                int i113 = firmwareController$checkUpdateFromCache$1.t;
                int i22 = firmwareController$checkUpdateFromCache$1.s;
                jLongValue = firmwareController$checkUpdateFromCache$1.p;
                boolean z28 = firmwareController$checkUpdateFromCache$1.n;
                String str63 = firmwareController$checkUpdateFromCache$1.l;
                objectRef2 = firmwareController$checkUpdateFromCache$1.k;
                i7 = i113;
                firmwareCache4 = firmwareController$checkUpdateFromCache$1.j;
                firmwareDevice5 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                preferenceDataStore2 = preferenceDataStore4;
                i3 = i22;
                coroutineSingletons3 = coroutineSingletons;
                i8 = i7;
                str4 = ", isAvailable=";
                str21 = ", current=";
                str24 = str63;
                obj3 = obj;
                firmwareCache = firmwareCache4;
                str22 = "FirmwareController";
                z10 = z28;
                j4 = jLongValue;
                str25 = (String) obj3;
                final String str411115 = firmwareDevice5.c;
                str411115.getClass();
                j5 = j3;
                CoroutineSingletons coroutineSingletons113 = coroutineSingletons3;
                preferenceDataStore3 = preferenceDataStore2;
                final Flow data1117 = preferenceDataStore3.a.getD();
                Flow<Long> flow1117 = new Flow<Long>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedSize$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Long l = (Long) ((Preferences) obj).b(FirmwareRepository.Companion.e(this.g));
                                Long l2 = new Long(l != null ? l.longValue() : -1L);
                                anonymousClass1.j = 1;
                                if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1117.b(new AnonymousClass2(flowCollector, str411115), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str24;
                firmwareController$checkUpdateFromCache$1.m = str25;
                firmwareController$checkUpdateFromCache$1.n = z10;
                firmwareController$checkUpdateFromCache$1.p = j4;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i8 == true ? 1 : 0;
                firmwareController$checkUpdateFromCache$1.o = z11;
                z12 = z11;
                str26 = str24;
                firmwareController$checkUpdateFromCache$1.q = j5;
                firmwareController$checkUpdateFromCache$1.w = 5;
                objO5 = FlowKt.o(flow1117, firmwareController$checkUpdateFromCache$1);
                coroutineSingletons4 = coroutineSingletons113;
                if (objO5 == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                boolean z119 = i8 == true ? 1 : 0;
                str27 = str25;
                i9 = z119 ? 1 : 0;
                z13 = z10;
                firmwareCache3 = firmwareCache;
                j6 = j4;
                str28 = str26;
                obj4 = objO5;
                z14 = z12;
                j7 = j5;
                j8 = j7;
                jLongValue3 = ((Number) obj4).longValue();
                coroutineSingletons5 = coroutineSingletons4;
                final String str411116 = firmwareDevice5.c;
                str411116.getClass();
                final Flow data1118 = preferenceDataStore3.a.getD();
                Flow<Boolean> flow1118 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                anonymousClass1.j = 1;
                                if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1118.b(new AnonymousClass2(flowCollector, str411116), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str28;
                firmwareController$checkUpdateFromCache$1.m = str27;
                firmwareController$checkUpdateFromCache$1.n = z13;
                firmwareController$checkUpdateFromCache$1.p = j6;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i9;
                firmwareController$checkUpdateFromCache$1.o = z14;
                firmwareController$checkUpdateFromCache$1.q = j8;
                firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                firmwareController$checkUpdateFromCache$1.w = 6;
                objO6 = FlowKt.o(flow1118, firmwareController$checkUpdateFromCache$1);
                if (objO6 == coroutineSingletons5) {
                    return coroutineSingletons5;
                }
                i11 = i3;
                j9 = j8;
                firmwareDevice2 = firmwareDevice5;
                i12 = i9;
                obj5 = objO6;
                j10 = jLongValue3;
                objectRef = objectRef2;
                firmwareCache = firmwareCache3;
                zBooleanValue = ((Boolean) obj5).booleanValue();
                Json json110 = FirmwareUtils.a;
                String str5116 = Path.g;
                firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                if (str28 != null) {
                    boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                } else {
                    boolValueOf = null;
                }
                if (str27 != null) {
                    boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                } else {
                    boolValueOf2 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str31 = firmwareUpgradeDataG3.a;
                } else {
                    str31 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str32 = firmwareUpgradeDataG3.h;
                    break;
                } else {
                    str32 = null;
                }
                i14 = i12;
                str33 = str27;
                str3 = str22;
                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                Log.i(str3, str + zB);
                if (zB) {
                    str30 = str4;
                    String str5117 = firmwareDevice2.c;
                    if (str28 != null) {
                        i = 1;
                        boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        i = 1;
                        boolValueOf3 = null;
                    }
                    BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str5117 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                    r7 = i14 == true ? 1 : 0;
                    str2 = str30;
                    firmwareDevice2 = firmwareDevice2;
                    i2 = i;
                    r6 = r7;
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                }
                f2 = j9;
                f3 = firmwareDevice2.g;
                if (f2 > f3) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                StringBuilder sb118 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                sb118.append(j9);
                sb118.append(str21);
                sb118.append(f3);
                str34 = str4;
                sb118.append(str34);
                sb118.append(z15);
                Log.i(str3, sb118.toString());
                String strH12 = FirmwareUtils.h(String.valueOf(j9));
                if (j10 <= 0) {
                    dRint = 0.0d;
                } else {
                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                }
                double d13 = dRint;
                if (firmwareUpgradeDataG3 != null) {
                    str35 = str33;
                } else {
                    str35 = str33;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str36 = firmwareUpgradeDataG3.d;
                } else {
                    str36 = null;
                }
                if (str36 == null) {
                    str37 = "";
                } else {
                    str37 = str36;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str38 = firmwareUpgradeDataG3.e;
                } else {
                    str38 = null;
                }
                if (str38 == null) {
                    str39 = "";
                } else {
                    str39 = str38;
                }
                if (firmwareUpgradeDataG3 != null) {
                    map = firmwareUpgradeDataG3.g;
                } else {
                    map = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    strValueOf = String.valueOf(j9);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                objectRef.f = new FirmwareUpgradeData(strH12, d13, str35, str37, str39, zBooleanValue, map, strValueOf);
                i2 = i11;
                str2 = str34;
                firmwareDevice2 = firmwareDevice2;
                z6 = z15;
                i = 1;
                r6 = z6;
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 5:
                j7 = firmwareController$checkUpdateFromCache$1.q;
                z14 = firmwareController$checkUpdateFromCache$1.o;
                i13 = firmwareController$checkUpdateFromCache$1.t;
                int i23 = firmwareController$checkUpdateFromCache$1.s;
                long j14 = firmwareController$checkUpdateFromCache$1.p;
                boolean z29 = firmwareController$checkUpdateFromCache$1.n;
                String str64 = firmwareController$checkUpdateFromCache$1.m;
                String str65 = firmwareController$checkUpdateFromCache$1.l;
                objectRef4 = firmwareController$checkUpdateFromCache$1.k;
                firmwareCache5 = firmwareController$checkUpdateFromCache$1.j;
                firmwareDevice5 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                preferenceDataStore3 = preferenceDataStore4;
                i3 = i23;
                str28 = str65;
                z13 = z29;
                j6 = j14;
                str4 = ", isAvailable=";
                str21 = ", current=";
                coroutineSingletons4 = coroutineSingletons;
                str27 = str64;
                i9 = i13;
                objectRef2 = objectRef4;
                obj4 = obj;
                str22 = "FirmwareController";
                firmwareCache3 = firmwareCache5;
                j8 = j7;
                jLongValue3 = ((Number) obj4).longValue();
                coroutineSingletons5 = coroutineSingletons4;
                final String str411117 = firmwareDevice5.c;
                str411117.getClass();
                final Flow data1119 = preferenceDataStore3.a.getD();
                Flow<Boolean> flow1119 = new Flow<Boolean>() { // from class: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1

                    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ String g;

                        /* JADX INFO: renamed from: com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$getLastDownloadedIsCritical$$inlined$map$1$2", f = "FirmwareRepository.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.f = flowCollector;
                            this.g = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                Preferences.Key key = FirmwareRepository.b;
                                Boolean bool = (Boolean) ((Preferences) obj).b(FirmwareRepository.Companion.a(this.g));
                                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                                anonymousClass1.j = 1;
                                if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = data1119.b(new AnonymousClass2(flowCollector, str411117), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                firmwareController$checkUpdateFromCache$1.i = firmwareDevice5;
                firmwareController$checkUpdateFromCache$1.j = firmwareCache3;
                firmwareController$checkUpdateFromCache$1.k = objectRef2;
                firmwareController$checkUpdateFromCache$1.l = str28;
                firmwareController$checkUpdateFromCache$1.m = str27;
                firmwareController$checkUpdateFromCache$1.n = z13;
                firmwareController$checkUpdateFromCache$1.p = j6;
                firmwareController$checkUpdateFromCache$1.s = i3;
                firmwareController$checkUpdateFromCache$1.t = i9;
                firmwareController$checkUpdateFromCache$1.o = z14;
                firmwareController$checkUpdateFromCache$1.q = j8;
                firmwareController$checkUpdateFromCache$1.r = jLongValue3;
                firmwareController$checkUpdateFromCache$1.w = 6;
                objO6 = FlowKt.o(flow1119, firmwareController$checkUpdateFromCache$1);
                if (objO6 == coroutineSingletons5) {
                    return coroutineSingletons5;
                }
                i11 = i3;
                j9 = j8;
                firmwareDevice2 = firmwareDevice5;
                i12 = i9;
                obj5 = objO6;
                j10 = jLongValue3;
                objectRef = objectRef2;
                firmwareCache = firmwareCache3;
                zBooleanValue = ((Boolean) obj5).booleanValue();
                Json json111 = FirmwareUtils.a;
                String str5118 = Path.g;
                firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                if (str28 != null) {
                    boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                } else {
                    boolValueOf = null;
                }
                if (str27 != null) {
                    boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                } else {
                    boolValueOf2 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str31 = firmwareUpgradeDataG3.a;
                } else {
                    str31 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str32 = firmwareUpgradeDataG3.h;
                    break;
                } else {
                    str32 = null;
                }
                i14 = i12;
                str33 = str27;
                str3 = str22;
                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                Log.i(str3, str + zB);
                if (zB) {
                    str30 = str4;
                    String str5119 = firmwareDevice2.c;
                    if (str28 != null) {
                        i = 1;
                        boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        i = 1;
                        boolValueOf3 = null;
                    }
                    BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str5119 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                    r7 = i14 == true ? 1 : 0;
                    str2 = str30;
                    firmwareDevice2 = firmwareDevice2;
                    i2 = i;
                    r6 = r7;
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                }
                f2 = j9;
                f3 = firmwareDevice2.g;
                if (f2 > f3) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                StringBuilder sb119 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                sb119.append(j9);
                sb119.append(str21);
                sb119.append(f3);
                str34 = str4;
                sb119.append(str34);
                sb119.append(z15);
                Log.i(str3, sb119.toString());
                String strH13 = FirmwareUtils.h(String.valueOf(j9));
                if (j10 <= 0) {
                    dRint = 0.0d;
                } else {
                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                }
                double d14 = dRint;
                if (firmwareUpgradeDataG3 != null) {
                    str35 = str33;
                } else {
                    str35 = str33;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str36 = firmwareUpgradeDataG3.d;
                } else {
                    str36 = null;
                }
                if (str36 == null) {
                    str37 = "";
                } else {
                    str37 = str36;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str38 = firmwareUpgradeDataG3.e;
                } else {
                    str38 = null;
                }
                if (str38 == null) {
                    str39 = "";
                } else {
                    str39 = str38;
                }
                if (firmwareUpgradeDataG3 != null) {
                    map = firmwareUpgradeDataG3.g;
                } else {
                    map = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    strValueOf = String.valueOf(j9);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                objectRef.f = new FirmwareUpgradeData(strH13, d14, str35, str37, str39, zBooleanValue, map, strValueOf);
                i2 = i11;
                str2 = str34;
                firmwareDevice2 = firmwareDevice2;
                z6 = z15;
                i = 1;
                r6 = z6;
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            case 6:
                j10 = firmwareController$checkUpdateFromCache$1.r;
                j9 = firmwareController$checkUpdateFromCache$1.q;
                i12 = firmwareController$checkUpdateFromCache$1.t;
                i11 = firmwareController$checkUpdateFromCache$1.s;
                str27 = firmwareController$checkUpdateFromCache$1.m;
                str28 = firmwareController$checkUpdateFromCache$1.l;
                objectRef = firmwareController$checkUpdateFromCache$1.k;
                firmwareCache = firmwareController$checkUpdateFromCache$1.j;
                firmwareDevice2 = firmwareController$checkUpdateFromCache$1.i;
                ResultKt.b(obj);
                str4 = ", isAvailable=";
                str21 = ", current=";
                obj5 = obj;
                str22 = "FirmwareController";
                zBooleanValue = ((Boolean) obj5).booleanValue();
                Json json112 = FirmwareUtils.a;
                String str51110 = Path.g;
                firmwareUpgradeDataG3 = FirmwareUtils.g(Path.Companion.a(firmwareCache.b, false));
                if (str28 != null) {
                    boolValueOf = Boolean.valueOf(!StringsKt.B(str28));
                } else {
                    boolValueOf = null;
                }
                if (str27 != null) {
                    boolValueOf2 = Boolean.valueOf(!StringsKt.B(str27));
                } else {
                    boolValueOf2 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str31 = firmwareUpgradeDataG3.a;
                } else {
                    str31 = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str32 = firmwareUpgradeDataG3.h;
                    break;
                } else {
                    str32 = null;
                }
                i14 = i12;
                str33 = str27;
                str3 = str22;
                Log.i(str3, "checkUpdateFromCache: downloaded metadata version=" + j9 + ", md5Present=" + boolValueOf + ", notesPresent=" + boolValueOf2 + ", sizeBytes=" + j10 + ", isCritical=" + zBooleanValue + ", jsonVersion=" + str31 + ", jsonVersionName=" + str32);
                zB = FirmwareUtils.b(j9, firmwareDevice2.d, str28);
                Log.i(str3, str + zB);
                if (zB) {
                    str30 = str4;
                    String str51111 = firmwareDevice2.c;
                    if (str28 != null) {
                        i = 1;
                        boolValueOf3 = Boolean.valueOf(!StringsKt.B(str28));
                    } else {
                        i = 1;
                        boolValueOf3 = null;
                    }
                    BudsLogger.b(str3, "checkUpdateFromCache: downloaded firmware integrity failed. model=" + str51111 + ", version=" + j9 + ", md5Present=" + boolValueOf3, null);
                    r7 = i14 == true ? 1 : 0;
                    str2 = str30;
                    firmwareDevice2 = firmwareDevice2;
                    i2 = i;
                    r6 = r7;
                    if (i2 != 0) {
                        r3 = i;
                    } else {
                        r3 = 0;
                    }
                    if (r6 != 0) {
                        r4 = i;
                    } else {
                        r4 = 0;
                    }
                    firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                    if (firmwareUpgradeData2 != null) {
                        str29 = firmwareUpgradeData2.a;
                    } else {
                        str29 = null;
                    }
                    Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                    if (i2 != 0) {
                        BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                        firmwareController.m(new h6(firmwareDevice2, 0));
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                        firmwareController.m(new h6(firmwareDevice2, 6));
                    } else if (r6 != 0) {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    } else {
                        Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                        firmwareController.h(firmwareDevice2);
                        firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                        firmwareController.m(new h6(firmwareDevice2, 8));
                        firmwareController.m(new h6(firmwareDevice2, 9));
                        firmwareController.u(firmwareDevice2, null, false);
                    }
                    return Unit.a;
                }
                f2 = j9;
                f3 = firmwareDevice2.g;
                if (f2 > f3) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                StringBuilder sb1110 = new StringBuilder("checkUpdateFromCache: downloaded versionCompare target=");
                sb1110.append(j9);
                sb1110.append(str21);
                sb1110.append(f3);
                str34 = str4;
                sb1110.append(str34);
                sb1110.append(z15);
                Log.i(str3, sb1110.toString());
                String strH14 = FirmwareUtils.h(String.valueOf(j9));
                if (j10 <= 0) {
                    dRint = 0.0d;
                } else {
                    dRint = Math.rint((j10 / 1048576.0d) * 100.0d) / 100.0d;
                }
                double d15 = dRint;
                if (firmwareUpgradeDataG3 != null) {
                    str35 = str33;
                } else {
                    str35 = str33;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str36 = firmwareUpgradeDataG3.d;
                } else {
                    str36 = null;
                }
                if (str36 == null) {
                    str37 = "";
                } else {
                    str37 = str36;
                }
                if (firmwareUpgradeDataG3 != null) {
                    str38 = firmwareUpgradeDataG3.e;
                } else {
                    str38 = null;
                }
                if (str38 == null) {
                    str39 = "";
                } else {
                    str39 = str38;
                }
                if (firmwareUpgradeDataG3 != null) {
                    map = firmwareUpgradeDataG3.g;
                } else {
                    map = null;
                }
                if (firmwareUpgradeDataG3 != null) {
                    strValueOf = String.valueOf(j9);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                objectRef.f = new FirmwareUpgradeData(strH14, d15, str35, str37, str39, zBooleanValue, map, strValueOf);
                i2 = i11;
                str2 = str34;
                firmwareDevice2 = firmwareDevice2;
                z6 = z15;
                i = 1;
                r6 = z6;
                if (i2 != 0) {
                    r3 = i;
                } else {
                    r3 = 0;
                }
                if (r6 != 0) {
                    r4 = i;
                } else {
                    r4 = 0;
                }
                firmwareUpgradeData2 = (FirmwareUpgradeData) objectRef.f;
                if (firmwareUpgradeData2 != null) {
                    str29 = firmwareUpgradeData2.a;
                } else {
                    str29 = null;
                }
                Log.i(str3, "checkUpdateFromCache: decision isCheckFailed=" + r3 + str2 + r4 + ", cachedDataVersion=" + str29);
                if (i2 != 0) {
                    BudsLogger.b(str3, "checkUpdateFromCache: notifying check/download failure", null);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.i);
                    firmwareController.m(new h6(firmwareDevice2, 0));
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.l);
                    firmwareController.m(new h6(firmwareDevice2, 6));
                } else if (r6 != 0) {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                } else {
                    Log.i(str3, "checkUpdateFromCache: no update available from cache/assets");
                    firmwareController.h(firmwareDevice2);
                    firmwareController.v(firmwareDevice2.a.a, OTAFirmwareState.f);
                    firmwareController.m(new h6(firmwareDevice2, 8));
                    firmwareController.m(new h6(firmwareDevice2, 9));
                    firmwareController.u(firmwareDevice2, null, false);
                }
                return Unit.a;
            default:
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public static String e(FirmwareDevice firmwareDevice) {
        String strA = PublicUtilityMethods.a(firmwareDevice.b);
        BudsLogger.a("FirmwareController", "Generated context key for modelId=" + firmwareDevice.b + ": " + strA);
        return strA;
    }

    public final void d(FirmwareStateCallback firmwareStateCallback) {
        firmwareStateCallback.getClass();
        synchronized (this.l) {
            this.m.add(firmwareStateCallback);
        }
    }

    public final void f(FirmwareDevice firmwareDevice, boolean z) {
        firmwareDevice.getClass();
        CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
        String str = commonBluetoothDevice.a;
        LinkedHashMap linkedHashMap = this.s;
        linkedHashMap.put(str, firmwareDevice);
        linkedHashMap.put(firmwareDevice.a(), firmwareDevice);
        String str2 = commonBluetoothDevice.a;
        if (!this.n.containsKey(str2)) {
            BuildersKt.c(this.j, null, null, new FirmwareController$checkAndDownloadOTA$1(this, firmwareDevice, z, null), 3);
        } else {
            Log.i("FirmwareController", "checkAndDownloadOTA: Skipping check, active task already exists for " + str2);
        }
    }

    public final void g(FirmwareDevice firmwareDevice, boolean z) {
        Log.i("FirmwareController", "cleanupOtaTransfer: device: " + firmwareDevice + ", clearProgress: " + z);
        CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
        OTATask oTATask = (OTATask) this.n.remove(commonBluetoothDevice.a);
        if (oTATask != null) {
            oTATask.b();
        }
        this.q.remove(commonBluetoothDevice.a);
        this.r.remove(commonBluetoothDevice.a);
        if (z) {
            BuildersKt.c(this.j, null, null, new FirmwareController$cleanupOtaTransfer$1(this, firmwareDevice, null), 3);
        }
    }

    public final void h(FirmwareDevice firmwareDevice) {
        this.p.remove(firmwareDevice.a.a);
        this.o.remove(firmwareDevice.a.a);
    }

    public final OTAFirmwareState i(String str) {
        str.getClass();
        OTAFirmwareState oTAFirmwareState = (OTAFirmwareState) ((Map) this.k.getValue()).get(str);
        return oTAFirmwareState == null ? OTAFirmwareState.f : oTAFirmwareState;
    }

    public final OtaLibService j() {
        OtaLibService otaLibService = this.t;
        if (otaLibService != null) {
            BudsLogger.a("FirmwareController", "Reusing existing OtaLibService instance");
            return otaLibService;
        }
        Log.i("FirmwareController", "Creating OtaLibService instance");
        OtaLibService otaLibServiceA = OtaLibService.Companion.a();
        FirmwareController$otaDelegate$1 firmwareController$otaDelegate$1 = this.u;
        firmwareController$otaDelegate$1.getClass();
        OTALibrary oTALibrary = otaLibServiceA.a;
        if (oTALibrary != null) {
            oTALibrary.f.h = firmwareController$otaDelegate$1;
        }
        this.t = otaLibServiceA;
        Log.i("FirmwareController", "OtaLibService created and delegate registered");
        return otaLibServiceA;
    }

    public final String k(FirmwareDevice firmwareDevice) {
        String str;
        String str2;
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) this.p.get(firmwareDevice.a.a);
        String str3 = null;
        if (firmwareUpgradeData != null && (str2 = firmwareUpgradeData.h) != null) {
            if (StringsKt.B(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        if (firmwareUpgradeData != null && (str = firmwareUpgradeData.a) != null && !StringsKt.B(str)) {
            str3 = str;
        }
        return str3 == null ? String.valueOf(firmwareDevice.g) : str3;
    }

    public final void l(FirmwareDevice firmwareDevice, String str) {
        boolean zF;
        Path path = this.c;
        AndroidResourceReader androidResourceReader = this.b;
        firmwareDevice.getClass();
        CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
        String str2 = commonBluetoothDevice.a;
        String str3 = commonBluetoothDevice.a;
        LinkedHashMap linkedHashMap = this.s;
        linkedHashMap.put(str2, firmwareDevice);
        linkedHashMap.put(firmwareDevice.a(), firmwareDevice);
        Log.i("FirmwareController", "installOTA: Starting installation for " + str2);
        BuildersKt.c(this.j, null, null, new FirmwareController$installOTA$1(this, str2, null), 3);
        m(new h6(firmwareDevice, 4));
        this.e.a("MotoBuds_OTA_" + str2);
        LinkedHashSet linkedHashSet = this.q;
        LinkedHashMap linkedHashMap2 = this.o;
        if (str == null || StringsKt.B(str)) {
            try {
                zF = FirmwareUtils.f(androidResourceReader, firmwareDevice, path);
            } catch (Exception e) {
                Log.e("FirmwareController", "isOtaFromAssets: unable to resolve asset state for " + str3, e);
                zF = false;
            }
            if (zF) {
                u(firmwareDevice, (FirmwareUpgradeData) this.p.get(str3), true);
                String strU = (String) linkedHashMap2.get(str2);
                if (strU == null) {
                    try {
                        Path pathH = path.h("firmware").h(FirmwareUtils.d(androidResourceReader, firmwareDevice).d).h("OTA.bin");
                        strU = FileSystem.f.i(pathH) ? pathH.f.u() : null;
                    } catch (Exception unused) {
                    }
                }
                if (strU == null) {
                    Log.e("FirmwareController", "installOTA: No cached asset firmware path found. Failing installation.", null);
                    n(firmwareDevice, InstallError.BAD_STATE);
                    return;
                } else {
                    linkedHashSet.add(str2);
                    linkedHashMap2.put(str2, strU);
                    if (!s(firmwareDevice, strU, false)) {
                        return;
                    } else {
                        Log.i("FirmwareController", "installOTA: OTA from assets");
                    }
                }
            } else {
                o(firmwareDevice);
                Log.i("FirmwareController", "installOTA: OTA from otalib");
            }
        } else {
            linkedHashSet.add(str2);
            linkedHashMap2.put(str2, str);
            if (!s(firmwareDevice, str, false)) {
                return;
            } else {
                Log.i("FirmwareController", "installOTA: OTA from assets/path");
            }
        }
        v(str2, OTAFirmwareState.m);
        m(new h6(firmwareDevice, 5));
    }

    public final void m(Function1 function1) {
        List listK0;
        synchronized (this.l) {
            listK0 = CollectionsKt.k0(this.m);
        }
        ContextScope contextScope = this.j;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(contextScope, MainDispatcherLoader.a, null, new FirmwareController$notifyCallbacks$1(listK0, function1, null), 2);
    }

    public final void n(FirmwareDevice firmwareDevice, InstallError installError) {
        Log.i("FirmwareController", "notifyInstallFailed: device=" + firmwareDevice.a.a + ", reason=" + installError);
        CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
        if (this.q.contains(commonBluetoothDevice.a)) {
            p(firmwareDevice, false, installError);
        }
        v(commonBluetoothDevice.a, OTAFirmwareState.o);
        m(new h6(firmwareDevice, 10));
        g(firmwareDevice, true);
        String strK = k(firmwareDevice);
        NotificationProvider notificationProvider = this.f;
        notificationProvider.a("fw_alert_update_failed_title", strK);
        notificationProvider.c("fw_alert_update_failed_title", "fw_alert_update_failed_msg");
        this.e.c();
    }

    public final void o(FirmwareDevice firmwareDevice) {
        String str;
        Long lE0;
        firmwareDevice.getClass();
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) this.p.get(firmwareDevice.a.a);
        long jLongValue = (firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null || (lE0 = StringsKt.e0(str)) == null) ? -1L : lE0.longValue();
        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
        installStatusInfo.x((long) firmwareDevice.g);
        installStatusInfo.C(jLongValue);
        installStatusInfo.s(firmwareDevice.a());
        installStatusInfo.u();
        installStatusInfo.A("Notifying OTA lib, user initiated install");
        installStatusInfo.z(200);
        installStatusInfo.y(PublicUtilityMethods.OtaState.Installing);
        r(firmwareDevice, installStatusInfo.D(), true);
    }

    public final void p(FirmwareDevice firmwareDevice, boolean z, InstallError installError) {
        String string;
        PublicUtilityMethods.STATUS_CODE status_code;
        String str;
        Long lE0;
        firmwareDevice.getClass();
        Log.i("FirmwareController", "notifyInstallOtaLib: device: " + firmwareDevice + " success: " + z + " reason: " + installError);
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) this.p.get(firmwareDevice.a.a);
        long jLongValue = (firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null || (lE0 = StringsKt.e0(str)) == null) ? -1L : lE0.longValue();
        long j = z ? jLongValue : (long) firmwareDevice.g;
        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
        installStatusInfo.x(j);
        installStatusInfo.C(jLongValue);
        installStatusInfo.t((installError == InstallError.BAD_STATE || installError == InstallError.FLASHING_FAILED) ? false : true);
        installStatusInfo.s(firmwareDevice.a());
        installStatusInfo.u();
        if (z) {
            string = "200 - Firmware installed successfully";
        } else {
            string = installError != null ? installError.toString() : "internal error";
        }
        installStatusInfo.A(string);
        installStatusInfo.z(z ? 200 : 601);
        installStatusInfo.y(PublicUtilityMethods.OtaState.Result);
        if (!z) {
            switch (installError == null ? -1 : WhenMappings.b[installError.ordinal()]) {
                case -1:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_OTHER_FIRMWARE_FAILURE;
                    break;
                case 0:
                default:
                    y5.d();
                    return;
                case 1:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_CASE_CLOSED;
                    break;
                case 2:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_DEVICE_DISCONNECTED;
                    break;
                case 3:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_CORRUPT_FIRMWARE;
                    break;
                case 4:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_OTHER_FIRMWARE_FAILURE;
                    break;
                case 5:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_INSTALL_TIME_OUT;
                    break;
                case 6:
                    status_code = PublicUtilityMethods.STATUS_CODE.ERROR_OTHER_FIRMWARE_FAILURE;
                    break;
            }
        } else {
            status_code = PublicUtilityMethods.STATUS_CODE.SUCCESS;
        }
        installStatusInfo.v(status_code);
        r(firmwareDevice, installStatusInfo.D(), z);
    }

    public final void q(FirmwareStateCallback firmwareStateCallback) {
        firmwareStateCallback.getClass();
        synchronized (this.l) {
            this.m.remove(firmwareStateCallback);
        }
    }

    public final void r(FirmwareDevice firmwareDevice, String str, boolean z) {
        try {
            String strE = e(firmwareDevice);
            Log.i("FirmwareController", "onStatusUpdateBackToLib: device=" + firmwareDevice.a.a + ", contextKey=" + strE + ", success=" + z + ", info=" + str);
            OTALibrary oTALibrary = j().a;
            if (oTALibrary != null) {
                oTALibrary.f.t(strE, str, z);
            }
            BudsLogger.a("FirmwareController", "reportStatus delivered to OtaLibService");
        } catch (Exception e) {
            Log.e("FirmwareController", "Failed to report status", e);
        }
    }

    public final boolean s(FirmwareDevice firmwareDevice, String str, boolean z) {
        OtaDfuManager otaDfuManagerM;
        firmwareDevice.getClass();
        str.getClass();
        String str2 = Path.g;
        Path pathC = Path.Companion.a(str, false).c();
        String strU = this.c.c().f.u();
        String str3 = Path.g;
        if (!StringsKt.S(pathC.f.u(), StringsKt.h0(strU, str3.charAt(0)) + str3, false)) {
            Log.e("FirmwareController", "startFirmwareInstall: Security error - path traversal or outside base directory: ".concat(str), null);
            n(firmwareDevice, InstallError.BAD_STATE);
            return false;
        }
        String str4 = firmwareDevice.a.a;
        if (!z && this.e.b(firmwareDevice, pathC.f.u())) {
            Log.i("FirmwareController", "installOTA: Platform intercepted and is handling OTA install directly.");
            this.r.add(str4);
            return true;
        }
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        FileMetadata fileMetadataG = jvmSystemFileSystem.G(pathC);
        Long l = fileMetadataG != null ? fileMetadataG.d : null;
        Log.i("FirmwareController", "installOTA: configuring DFU path=" + pathC + ", exists=" + jvmSystemFileSystem.i(pathC) + ", size=" + l);
        OTAServiceConfig oTAServiceConfig = new OTAServiceConfig();
        oTAServiceConfig.c = 1;
        oTAServiceConfig.d = 1;
        oTAServiceConfig.e = 2;
        oTAServiceConfig.f = true;
        oTAServiceConfig.b = str4;
        oTAServiceConfig.a = DeviceProtocol.f;
        oTAServiceConfig.c = 1;
        oTAServiceConfig.d = 1;
        oTAServiceConfig.e = 2;
        oTAServiceConfig.f = true;
        BudsKitImpl budsKitImpl = BudsKitImpl.e;
        if (budsKitImpl == null) {
            j.m("BudsKit not initialized");
            return false;
        }
        FirmwareController$createInstallServiceListener$1 firmwareController$createInstallServiceListener$1 = new FirmwareController$createInstallServiceListener$1(this, firmwareDevice, firmwareDevice.a.a);
        str4.getClass();
        synchronized (budsKitImpl.b) {
            BudsSession budsSession = (BudsSession) budsKitImpl.c.get(str4);
            otaDfuManagerM = budsSession != null ? budsSession.m(oTAServiceConfig, firmwareController$createInstallServiceListener$1) : null;
        }
        if (otaDfuManagerM == null) {
            Log.e("FirmwareController", "installOTA: Failed to create OTA task (no active session).", null);
            n(firmwareDevice, InstallError.BAD_STATE);
            return false;
        }
        this.n.put(str4, otaDfuManagerM);
        String strU2 = pathC.f.u();
        if (!jvmSystemFileSystem.i(Path.Companion.a(strU2, false))) {
            otaDfuManagerM.d(2368);
            OTAStatus oTAStatus = OTAStatus.m;
            otaDfuManagerM.k = oTAStatus;
            otaDfuManagerM.k(oTAStatus);
            Log.e("FirmwareController", "installOTA: Failed to configure OTA task for ".concat(str4), null);
            n(firmwareDevice, InstallError.BAD_STATE);
            return false;
        }
        otaDfuManagerM.G = strU2;
        otaDfuManagerM.t._value = 0;
        BudsLogger.a(otaDfuManagerM.h, "setOtaConfig path: " + otaDfuManagerM.G);
        FirmwareController$createInstallStatusListener$1 firmwareController$createInstallStatusListener$1 = new FirmwareController$createInstallStatusListener$1(this, firmwareDevice);
        String str5 = otaDfuManagerM.h;
        BudsLogger.a(str5, "startDataTransfer");
        if (otaDfuManagerM.n == 2312) {
            OtaCMD otaCMD = otaDfuManagerM.H;
            otaCMD.getClass();
            otaDfuManagerM.p(otaCMD.f(otaDfuManagerM.G), true);
            otaDfuManagerM.c(3000L, 2400);
            return true;
        }
        otaDfuManagerM.m = firmwareController$createInstallStatusListener$1;
        if (!otaDfuManagerM.l()) {
            otaDfuManagerM.d(2368);
            OTAStatus oTAStatus2 = OTAStatus.m;
            otaDfuManagerM.k = oTAStatus2;
            otaDfuManagerM.k(oTAStatus2);
        } else if (otaDfuManagerM.n != 2324 || otaDfuManagerM.k == OTAStatus.i) {
            BudsLogger.a(str5, "start OTA begin ------------");
            otaDfuManagerM.w();
            return true;
        }
        Log.e("FirmwareController", "installOTA: Failed to start OTA data transfer for ".concat(str4), null);
        n(firmwareDevice, InstallError.BAD_STATE);
        return false;
    }

    public final void t(String str, InstallError installError) {
        str.getClass();
        OTAFirmwareState oTAFirmwareStateI = i(str);
        OTAFirmwareState oTAFirmwareState = OTAFirmwareState.p;
        if (oTAFirmwareStateI == oTAFirmwareState || oTAFirmwareStateI == OTAFirmwareState.o || oTAFirmwareStateI == OTAFirmwareState.f) {
            BudsLogger.a("FirmwareController", "stopOTA: Already stopped, failed, or idle (state=" + oTAFirmwareStateI + ") for " + str + ". Ignoring redundant call.");
            return;
        }
        Log.e("FirmwareController", "stopOTA: identifier: " + str + " reason: " + installError, null);
        FirmwareDevice firmwareDevice = (FirmwareDevice) this.s.get(str);
        OTATask oTATask = (OTATask) this.n.get(str);
        if (oTATask != null) {
            oTATask.a(false);
        }
        v(str, oTAFirmwareState);
        if (firmwareDevice != null) {
            m(new h6(firmwareDevice, 11));
            n(firmwareDevice, installError);
            u(firmwareDevice, (FirmwareUpgradeData) this.p.get(firmwareDevice.a.a), true);
        }
        this.e.c();
    }

    public final void u(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
        BudsLogger.a("FirmwareController", "updateLastCheckedTime: device: " + firmwareDevice + " data: " + firmwareUpgradeData + " reset: " + z);
        BuildersKt.c(this.j, null, null, new FirmwareController$updateLastCheckedTime$1(this, firmwareDevice, z, firmwareUpgradeData, null), 3);
    }

    public final void v(String str, OTAFirmwareState oTAFirmwareState) {
        MutableStateFlow mutableStateFlow;
        Object value;
        BudsLogger.a("FirmwareController", "updateState: identifier: " + str + " state: " + oTAFirmwareState);
        do {
            mutableStateFlow = this.k;
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.c(value, MapsKt.j((Map) value, new Pair(str, oTAFirmwareState))));
    }
}
