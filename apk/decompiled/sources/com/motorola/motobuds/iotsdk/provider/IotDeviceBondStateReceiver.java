package com.motorola.motobuds.iotsdk.provider;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.iotsdk.database.IotDeviceDao;
import com.motorola.motobuds.iotsdk.database.IotDeviceDbManager;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/iotsdk/provider/IotDeviceBondStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class IotDeviceBondStateReceiver extends BroadcastReceiver {
    public final ContextScope a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/iotsdk/provider/IotDeviceBondStateReceiver$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.iotsdk.provider.IotDeviceBondStateReceiver$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.iotsdk.provider.IotDeviceBondStateReceiver$onReceive$1", f = "IotDeviceBondStateReceiver.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context j;
        public final /* synthetic */ BluetoothDevice k;
        public final /* synthetic */ BroadcastReceiver.PendingResult l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, BluetoothDevice bluetoothDevice, BroadcastReceiver.PendingResult pendingResult, Continuation continuation) {
            super(2, continuation);
            this.j = context;
            this.k = bluetoothDevice;
            this.l = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, this.k, this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context context = this.j;
            BroadcastReceiver.PendingResult pendingResult = this.l;
            BluetoothDevice bluetoothDevice = this.k;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            try {
                try {
                    IotDeviceDbManager iotDeviceDbManagerA = IotDeviceDbManager.Companion.a(context);
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    iotDeviceDbManagerA.getClass();
                    IotDeviceDao iotDeviceDao = iotDeviceDbManagerA.a;
                    if ((iotDeviceDao != null ? iotDeviceDao.getIotDeviceWithAddress(address) : null) != null) {
                        Log.d("IotDeviceBondStateReceiver", "Device unbonded: " + bluetoothDevice.getAddress() + ", removing bud from IoT database");
                        String address2 = bluetoothDevice.getAddress();
                        address2.getClass();
                        Integer numValueOf = iotDeviceDao != null ? Integer.valueOf(iotDeviceDao.delete(address2)) : null;
                        if (numValueOf != null && numValueOf.intValue() > 0) {
                            Log.d("IotDeviceBondStateReceiver", "Successfully removed " + bluetoothDevice.getAddress() + " from IotDeviceDbManager");
                            context.getContentResolver().notifyChange(IotDeviceProvider.h, null);
                        }
                    }
                } catch (Exception e) {
                    Log.e("IotDeviceBondStateReceiver", "Error handling unbond state for " + bluetoothDevice.getAddress(), e);
                }
                return Unit.a;
            } finally {
                pendingResult.finish();
            }
        }
    }

    public IotDeviceBondStateReceiver() {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.a = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (Intrinsics.a(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
            Set set = Utils.a;
            BluetoothDevice bluetoothDeviceE = Utils.e(intent, "android.bluetooth.device.extra.DEVICE");
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Integer.MIN_VALUE);
            Log.d("IotDeviceBondStateReceiver", "Device unbonded: " + (bluetoothDeviceE != null ? bluetoothDeviceE.getAddress() : null) + ", removing bud from IoT database");
            if (intExtra != 10 || bluetoothDeviceE == null) {
                return;
            }
            BuildersKt.c(this.a, null, null, new AnonymousClass1(context, bluetoothDeviceE, goAsync(), null), 3);
        }
    }
}
