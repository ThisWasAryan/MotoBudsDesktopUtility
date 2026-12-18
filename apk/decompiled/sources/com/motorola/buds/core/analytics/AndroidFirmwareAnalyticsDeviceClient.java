package com.motorola.buds.core.analytics;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.models.CheckpointConfigResult;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.utils.CommonFlow;
import defpackage.j;
import defpackage.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/analytics/AndroidFirmwareAnalyticsDeviceClient;", "Lcom/motorola/buds/core/analytics/FirmwareAnalyticsDeviceClient;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AndroidFirmwareAnalyticsDeviceClient implements FirmwareAnalyticsDeviceClient {
    public final Context a;
    public final Lazy b = LazyKt.b(new o(3, this));

    public AndroidFirmwareAnalyticsDeviceClient(Context context) {
        this.a = context;
    }

    @Override // com.motorola.buds.core.analytics.FirmwareAnalyticsDeviceClient
    public final void a(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.g;
        if (str == null) {
            return;
        }
        Log.d("AndroidFirmwareAnalyticsDeviceClient", "getCheckpointData for ".concat(str));
        AndroidBudsClient androidBudsClient = (AndroidBudsClient) this.b.getValue();
        androidBudsClient.getClass();
        Log.i("AndroidBudsClient", "getCheckpointData proxy called for device: " + commonBluetoothDevice.a);
        synchronized (androidBudsClient.b) {
            BudsSession budsSessionA = androidBudsClient.a.a(commonBluetoothDevice);
            BudsLogger.a(budsSessionA.b, "getCheckpointData requested");
            budsSessionA.d.h(35, true);
        }
    }

    @Override // com.motorola.buds.core.analytics.FirmwareAnalyticsDeviceClient
    public final CommonFlow b(CommonBluetoothDevice commonBluetoothDevice) {
        CommonFlow commonFlow;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.g;
        if (str == null) {
            return new CommonFlow(FlowKt.n());
        }
        Log.d("AndroidFirmwareAnalyticsDeviceClient", "Starting to observe checkpoint events for ".concat(str));
        AndroidBudsClient androidBudsClient = (AndroidBudsClient) this.b.getValue();
        androidBudsClient.getClass();
        Log.i("AndroidBudsClient", "observeCheckpointEvents proxy called for device: " + commonBluetoothDevice.a);
        synchronized (androidBudsClient.b) {
            final CommonFlow commonFlow2 = androidBudsClient.a.a(commonBluetoothDevice).k;
            commonFlow = new CommonFlow(new Flow<Object>() { // from class: com.motorola.budslib.kmp.api.AndroidBudsClient$observeCheckpointEvents$lambda$0$$inlined$filterIsInstance$1

                /* JADX INFO: renamed from: com.motorola.budslib.kmp.api.AndroidBudsClient$observeCheckpointEvents$lambda$0$$inlined$filterIsInstance$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @SourceDebugExtension
                public final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector f;

                    /* JADX INFO: renamed from: com.motorola.budslib.kmp.api.AndroidBudsClient$observeCheckpointEvents$lambda$0$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "com.motorola.budslib.kmp.api.AndroidBudsClient$observeCheckpointEvents$lambda$0$$inlined$filterIsInstance$1$2", f = "AndroidBudsClient.kt", l = {50}, m = "emit", v = 2)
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

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.f = flowCollector;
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
                            if (obj instanceof CheckpointConfigResult) {
                                anonymousClass1.j = 1;
                                if (this.f.emit(obj, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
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
                    Object objB = commonFlow2.b(new AnonymousClass2(flowCollector), continuation);
                    return objB == CoroutineSingletons.f ? objB : Unit.a;
                }
            });
        }
        return commonFlow;
    }

    @Override // com.motorola.buds.core.analytics.FirmwareAnalyticsDeviceClient
    public final void c(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.g;
        if (str == null) {
            return;
        }
        Log.d("AndroidFirmwareAnalyticsDeviceClient", "setCheckpointCurrentTime for ".concat(str));
        AndroidBudsClient androidBudsClient = (AndroidBudsClient) this.b.getValue();
        androidBudsClient.getClass();
        Log.i("AndroidBudsClient", "setCheckpointCurrentTime proxy called for device: " + commonBluetoothDevice.a);
        synchronized (androidBudsClient.b) {
            BudsSession budsSessionA = androidBudsClient.a.a(commonBluetoothDevice);
            BudsLogger.a(budsSessionA.b, "setCheckpointCurrentTime requested");
            budsSessionA.d.t();
        }
    }

    @Override // com.motorola.buds.core.analytics.FirmwareAnalyticsDeviceClient
    public final void d(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.g;
        if (str == null) {
            return;
        }
        Log.d("AndroidFirmwareAnalyticsDeviceClient", "getCheckpointStatus for ".concat(str));
        AndroidBudsClient androidBudsClient = (AndroidBudsClient) this.b.getValue();
        androidBudsClient.getClass();
        Log.i("AndroidBudsClient", "getCheckpointStatus proxy called for device: " + commonBluetoothDevice.a);
        synchronized (androidBudsClient.b) {
            BudsSession budsSessionA = androidBudsClient.a.a(commonBluetoothDevice);
            BudsLogger.a(budsSessionA.b, "getCheckpointStatus requested");
            budsSessionA.d.h(34, true);
        }
    }
}
