package com.motorola.buds.core.firmware;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.BudsCore;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.otalib.main.OtaLibService;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.d8;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/motorola/buds/core/firmware/MotoBudsFirmwareService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "OTANotificationState", "FirmwareBinder", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoBudsFirmwareService extends Service {
    public static final /* synthetic */ int m = 0;
    public FirmwareBinder f;
    public final ContextScope g;
    public final HashMap h;
    public final HashMap i;
    public boolean j;
    public OtaLibService k;
    public final MotoBudsFirmwareService$mFirmwareStateCallback$1 l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/motorola/buds/core/firmware/MotoBudsFirmwareService$Companion;", "", "", "TAG", "Ljava/lang/String;", "PRODUCT_MANUFACTURER", "PRODUCT_TYPE", "EXTRA_MAC_ADDRESS", "ACTION_LAUNCH_FROM_NOTIFICATION", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/MotoBudsFirmwareService$FirmwareBinder;", "Landroid/os/Binder;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FirmwareBinder extends Binder {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/MotoBudsFirmwareService$OTANotificationState;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class OTANotificationState {
        public static final OTANotificationState f;
        public static final OTANotificationState g;
        public static final OTANotificationState h;
        public static final /* synthetic */ OTANotificationState[] i;
        public static final /* synthetic */ EnumEntries j;

        static {
            OTANotificationState oTANotificationState = new OTANotificationState("PROGRESS", 0);
            f = oTANotificationState;
            OTANotificationState oTANotificationState2 = new OTANotificationState("FAILED", 1);
            g = oTANotificationState2;
            OTANotificationState oTANotificationState3 = new OTANotificationState("COMPLETED", 2);
            h = oTANotificationState3;
            OTANotificationState[] oTANotificationStateArr = {oTANotificationState, oTANotificationState2, oTANotificationState3};
            i = oTANotificationStateArr;
            j = EnumEntriesKt.a(oTANotificationStateArr);
        }

        public static OTANotificationState valueOf(String str) {
            return (OTANotificationState) Enum.valueOf(OTANotificationState.class, str);
        }

        public static OTANotificationState[] values() {
            return (OTANotificationState[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[OTANotificationState.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OTANotificationState oTANotificationState = OTANotificationState.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OTANotificationState oTANotificationState2 = OTANotificationState.f;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.firmware.MotoBudsFirmwareService$onDestroy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.buds.core.firmware.MotoBudsFirmwareService$onDestroy$1", f = "MotoBudsFirmwareService.kt", l = {160}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ Job k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, Continuation continuation) {
            super(2, continuation);
            this.k = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (((JobSupport) this.k).M(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.motorola.buds.core.firmware.MotoBudsFirmwareService$mFirmwareStateCallback$1] */
    public MotoBudsFirmwareService() {
        new Handler(Looper.getMainLooper());
        MotoBudsFirmwareService$special$$inlined$CoroutineExceptionHandler$1 motoBudsFirmwareService$special$$inlined$CoroutineExceptionHandler$1 = new MotoBudsFirmwareService$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.g = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA).G(motoBudsFirmwareService$special$$inlined$CoroutineExceptionHandler$1));
        this.h = new HashMap();
        this.i = new HashMap();
        this.l = new FirmwareStateCallback() { // from class: com.motorola.buds.core.firmware.MotoBudsFirmwareService$mFirmwareStateCallback$1
            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void d(FirmwareDevice firmwareDevice) {
                firmwareDevice.getClass();
                MotoBudsFirmwareService.OTANotificationState oTANotificationState = MotoBudsFirmwareService.OTANotificationState.g;
                int i = MotoBudsFirmwareService.m;
                MotoBudsFirmwareService motoBudsFirmwareService = this.a;
                motoBudsFirmwareService.b(firmwareDevice, oTANotificationState, null);
                MotoBudsFirmwareService.a(motoBudsFirmwareService, firmwareDevice.a.a);
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void h(FirmwareDevice firmwareDevice, int i) {
                firmwareDevice.getClass();
                MotoBudsFirmwareService.OTANotificationState oTANotificationState = MotoBudsFirmwareService.OTANotificationState.f;
                Integer numValueOf = Integer.valueOf(i);
                int i2 = MotoBudsFirmwareService.m;
                this.a.b(firmwareDevice, oTANotificationState, numValueOf);
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void i(FirmwareDevice firmwareDevice) {
                firmwareDevice.getClass();
                MotoBudsFirmwareService.OTANotificationState oTANotificationState = MotoBudsFirmwareService.OTANotificationState.h;
                int i = MotoBudsFirmwareService.m;
                MotoBudsFirmwareService motoBudsFirmwareService = this.a;
                motoBudsFirmwareService.b(firmwareDevice, oTANotificationState, null);
                MotoBudsFirmwareService.a(motoBudsFirmwareService, firmwareDevice.a.a);
            }
        };
    }

    public static final void a(MotoBudsFirmwareService motoBudsFirmwareService, String str) {
        Log.d("MotoBudsFirmwareService", "cleanupOTATransfer: address: " + str);
        Log.d("MotoBudsFirmwareService", "checkAndStopSelf: ");
        if (BudsCore.Companion.a().a.q.isEmpty()) {
            Log.d("MotoBudsFirmwareService", "checkAndStopSelf: stopping service since no pending task present");
            Log.d("MotoBudsFirmwareService", "stopForegroundService: ");
            motoBudsFirmwareService.stopForeground(1);
            Object systemService = motoBudsFirmwareService.getSystemService("notification");
            systemService.getClass();
            ((NotificationManager) systemService).cancel(100);
            motoBudsFirmwareService.stopSelf();
        }
    }

    public final void b(FirmwareDevice firmwareDevice, OTANotificationState oTANotificationState, Integer num) {
        String str;
        int iOrdinal = oTANotificationState.ordinal();
        if (iOrdinal == 0) {
            str = "firmware_notification_notification_text";
        } else if (iOrdinal == 1) {
            str = "firmware_notification_updating_failed";
        } else {
            if (iOrdinal != 2) {
                y5.d();
                return;
            }
            str = "firmware_notification_updating_completed";
        }
        int identifier = getResources().getIdentifier(str, "string", getPackageName());
        String string = identifier != 0 ? getString(identifier) : "Updating Earbuds...";
        string.getClass();
        Object systemService = getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        HashMap map = this.i;
        if (map.get(firmwareDevice) != null) {
            Object obj = map.get(firmwareDevice);
            obj.getClass();
            int iIntValue = ((Number) obj).intValue();
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getPackageName(), "com.motorola.motobuds.ui.activity.HomeActivity"));
            intent.putExtra("macAddress", firmwareDevice.a.a);
            intent.setAction("action_launch_from_notification");
            intent.setIdentifier("Identifier_" + iIntValue);
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
            int identifier2 = getResources().getIdentifier("download_icon", "drawable", getPackageName());
            int identifier3 = getResources().getIdentifier("button_dialog_outlined_normal_state_text_colour", "color", getPackageName());
            CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
            String str2 = commonBluetoothDevice.a;
            String str3 = commonBluetoothDevice.b;
            if (str3 == null) {
                str3 = "";
            }
            if (identifier2 == 0) {
                identifier2 = R.drawable.stat_sys_download;
            }
            int i = identifier2;
            int i2 = identifier3 != 0 ? identifier3 : 17170450;
            activity.getClass();
            notificationManager.notify(iIntValue, AndroidFirmwareUtils.a(this, str2, str3, string, num, i, i2, activity));
            Log.d("MotoBudsFirmwareService", "updateNotification: Id: " + iIntValue + " device: " + firmwareDevice + " state:" + oTANotificationState.name() + " progress: " + num);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("MotoBudsFirmwareService", "onBind: ");
        Log.d("MotoBudsFirmwareService", "bindOTALib");
        if (!this.j) {
            try {
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                OTALogger.d("OtaLibService", ">>> KMP ENGINE INITIALIZING Heartbeat >>>");
                PlatformActualsKt.a = applicationContext.getApplicationContext();
                this.k = OtaLibService.Companion.a();
                this.j = true;
                Log.d("MotoBudsFirmwareService", "bindOTALib: Bound successfully to OtaLibService");
            } catch (Exception e) {
                Log.e("MotoBudsFirmwareService", "Failed to bind to local OtaLibService", e);
            }
        }
        return this.f;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.d("MotoBudsFirmwareService", "MotoBudsFirmwareService.onCreate");
        this.f = new FirmwareBinder();
        try {
            BudsCore.Companion.a().a.d(this.l);
        } catch (Exception e) {
            Log.e("MotoBudsFirmwareService", "Failed to add KMP callback", e);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.d("MotoBudsFirmwareService", "onDestroy: ");
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        MotoBudsFirmwareService$unbindOTALib$1 motoBudsFirmwareService$unbindOTALib$1 = new MotoBudsFirmwareService$unbindOTALib$1(this, null);
        ContextScope contextScope = this.g;
        ((JobSupport) BuildersKt.c(contextScope, null, null, new AnonymousClass1(BuildersKt.c(contextScope, mainCoroutineDispatcher, null, motoBudsFirmwareService$unbindOTALib$1, 2), null), 3)).L0(new d8(9, this));
        super.onDestroy();
        this.f = null;
        try {
            BudsCore.Companion.a().a.q(this.l);
        } catch (Exception e) {
            Log.e("MotoBudsFirmwareService", "Failed to remove KMP callback", e);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            String action = intent.getAction();
            e3.z("onStartCommand: action = ", action, "MotoBudsFirmwareService");
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1398591502) {
                    if (iHashCode == -964807507) {
                        action.equals("ACTION_START_BACKGROUND_EXECUTION");
                    } else if (iHashCode == -565307269 && action.equals("ACTION_STOP_BACKGROUND_EXECUTION")) {
                        Log.d("MotoBudsFirmwareService", "stopForegroundService: ");
                        stopForeground(1);
                        Object systemService = getSystemService("notification");
                        systemService.getClass();
                        ((NotificationManager) systemService).cancel(100);
                        stopSelf();
                    }
                } else if (action.equals("ACTION_START_INSTALL_OTA")) {
                    String stringExtra = intent.getStringExtra("EXTRA_DEVICE_ADDRESS");
                    String str = stringExtra == null ? "" : stringExtra;
                    String stringExtra2 = intent.getStringExtra("EXTRA_FIRMWARE_PATH");
                    String stringExtra3 = intent.getStringExtra("EXTRA_MODEL_ID");
                    if (stringExtra3 == null) {
                        stringExtra3 = "";
                    }
                    String stringExtra4 = intent.getStringExtra("EXTRA_MODEL_NAME");
                    if (stringExtra4 == null) {
                        stringExtra4 = "";
                    }
                    String stringExtra5 = intent.getStringExtra("EXTRA_INTERNAL_NAME");
                    if (stringExtra5 == null) {
                        stringExtra5 = "";
                    }
                    String stringExtra6 = intent.getStringExtra("EXTRA_COLOR_ID");
                    String str2 = stringExtra6 == null ? "" : stringExtra6;
                    int intExtra = intent.getIntExtra("EXTRA_CHANNEL_ID", -1);
                    float floatExtra = intent.getFloatExtra("EXTRA_CURRENT_VERSION", 0.0f);
                    if (!StringsKt.B(str)) {
                        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
                        String name = remoteDevice.getName();
                        String str3 = name == null ? "" : name;
                        CommonBluetoothDevice commonBluetoothDevice = new CommonBluetoothDevice(str, str3, 0, (List) null, str, 56);
                        String str4 = str3;
                        FirmwareDevice firmwareDevice = new FirmwareDevice(commonBluetoothDevice, stringExtra3, stringExtra4, stringExtra5, str2, intExtra, floatExtra);
                        this.h.put(remoteDevice, firmwareDevice);
                        String str5 = commonBluetoothDevice.g;
                        int iHashCode2 = str5 != null ? str5.hashCode() : 0;
                        if (iHashCode2 < 0) {
                            iHashCode2 = -iHashCode2;
                        }
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        HashMap map = this.i;
                        map.put(firmwareDevice, numValueOf);
                        Log.d("MotoBudsFirmwareService", "makeServiceForeground: ");
                        int identifier = getResources().getIdentifier("firmware_notification_notification_text", "string", getPackageName());
                        String string = identifier != 0 ? getString(identifier) : "Updating Earbuds...";
                        string.getClass();
                        Integer num = (Integer) map.get(firmwareDevice);
                        int iIntValue = num != null ? num.intValue() : 100;
                        Intent intent2 = new Intent();
                        intent2.setComponent(new ComponentName(getPackageName(), "com.motorola.motobuds.ui.activity.HomeActivity"));
                        intent2.putExtra("macAddress", str);
                        intent2.setAction("action_launch_from_notification");
                        intent2.setIdentifier("Identifier_" + iIntValue);
                        PendingIntent activity = PendingIntent.getActivity(this, 0, intent2, 201326592);
                        int identifier2 = getResources().getIdentifier("download_icon", "drawable", getPackageName());
                        int identifier3 = getResources().getIdentifier("button_dialog_outlined_normal_state_text_colour", "color", getPackageName());
                        if (identifier2 == 0) {
                            identifier2 = R.drawable.stat_sys_download;
                        }
                        if (identifier3 == 0) {
                            identifier3 = R.color.holo_blue_light;
                        }
                        int i3 = identifier3;
                        activity.getClass();
                        startForeground(iIntValue, AndroidFirmwareUtils.a(this, str, str4, string, null, identifier2, i3, activity), 16);
                        startService(new Intent(this, (Class<?>) MotoBudsFirmwareService.class));
                        if (stringExtra2 == null) {
                            try {
                                BudsCore.Companion.a().a.o(firmwareDevice);
                            } catch (Exception e) {
                                Log.e("MotoBudsFirmwareService", "Failed to call notifyInstallFirmwareFromUser", e);
                            }
                        } else if (!StringsKt.B(stringExtra2)) {
                            try {
                                BudsCore.Companion.a().a.s(firmwareDevice, stringExtra2, true);
                            } catch (Exception e2) {
                                Log.e("MotoBudsFirmwareService", "Failed to call startFirmwareInstall on KMP", e2);
                            }
                        }
                    }
                }
            }
        }
        return 1;
    }
}
