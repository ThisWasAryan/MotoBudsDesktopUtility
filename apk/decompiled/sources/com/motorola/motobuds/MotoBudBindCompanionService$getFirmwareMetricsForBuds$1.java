package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.analytics.AndroidFirmwareAnalyticsDeviceClient;
import com.motorola.buds.core.analytics.FirmwareAnalyticsController;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudBindCompanionService$getFirmwareMetricsForBuds$1", f = "MotoBudBindCompanionService.kt", l = {}, m = "invokeSuspend", v = 2)
final class MotoBudBindCompanionService$getFirmwareMetricsForBuds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MotoBudBindCompanionService j;
    public final /* synthetic */ BluetoothDevice k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudBindCompanionService$getFirmwareMetricsForBuds$1(MotoBudBindCompanionService motoBudBindCompanionService, BluetoothDevice bluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.j = motoBudBindCompanionService;
        this.k = bluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudBindCompanionService$getFirmwareMetricsForBuds$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MotoBudBindCompanionService$getFirmwareMetricsForBuds$1 motoBudBindCompanionService$getFirmwareMetricsForBuds$1 = (MotoBudBindCompanionService$getFirmwareMetricsForBuds$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        motoBudBindCompanionService$getFirmwareMetricsForBuds$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        MotoBudBindCompanionService motoBudBindCompanionService = this.j;
        boolean zA = Intrinsics.a(motoBudBindCompanionService.g().h(), "user_stats_granted");
        Unit unit = Unit.a;
        if (!zA) {
            Log.i(MotoBudBindCompanionService.B, "getFirmwareMetricsForBuds: userConsent not available ");
            return unit;
        }
        BluetoothUtils bluetoothUtilsE = motoBudBindCompanionService.e();
        BluetoothDevice bluetoothDevice = this.k;
        ScanBudsEntity scanBudsEntityF = bluetoothUtilsE.f(bluetoothDevice);
        if (scanBudsEntityF != null) {
            BudsFeatureManager budsFeatureManager = motoBudBindCompanionService.o;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            if (budsFeatureManager.f(scanBudsEntityF.getModelId(), BudsFeature.FW_ANALYTICS, null)) {
                String address = bluetoothDevice.getAddress();
                address.getClass();
                String address2 = bluetoothDevice.getAddress();
                address2.getClass();
                String name = bluetoothDevice.getName();
                if (name == null) {
                    name = "Unknown";
                }
                CommonBluetoothDevice commonBluetoothDevice = new CommonBluetoothDevice(address2, name, 0, EmptyList.f, (String) null, address);
                FirmwareAnalyticsController firmwareAnalyticsController = BudsCore.Companion.a().c;
                AndroidFirmwareAnalyticsDeviceClient androidFirmwareAnalyticsDeviceClient = motoBudBindCompanionService.p;
                if (androidFirmwareAnalyticsDeviceClient != null) {
                    firmwareAnalyticsController.f(commonBluetoothDevice, zA, androidFirmwareAnalyticsDeviceClient);
                    return unit;
                }
                Intrinsics.f("androidFirmwareAnalyticsDeviceClient");
                throw null;
            }
        }
        return unit;
    }
}
