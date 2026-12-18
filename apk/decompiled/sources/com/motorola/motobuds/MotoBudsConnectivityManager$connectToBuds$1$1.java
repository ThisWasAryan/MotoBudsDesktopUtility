package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import defpackage.l;
import defpackage.q1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$connectToBuds$1$1", f = "MotoBudsConnectivityManager.kt", l = {}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$connectToBuds$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MotoBudsConnectivityManager j;
    public final /* synthetic */ BluetoothDevice k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$connectToBuds$1$1(MotoBudsConnectivityManager motoBudsConnectivityManager, BluetoothDevice bluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.j = motoBudsConnectivityManager;
        this.k = bluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$connectToBuds$1$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MotoBudsConnectivityManager$connectToBuds$1$1 motoBudsConnectivityManager$connectToBuds$1$1 = (MotoBudsConnectivityManager$connectToBuds$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        motoBudsConnectivityManager$connectToBuds$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        BudsListenManager budsListenManager = this.j.f;
        if (budsListenManager == null) {
            Intrinsics.f("mBudListenManager");
            throw null;
        }
        if (budsListenManager.d == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        BluetoothDevice bluetoothDevice = this.k;
        if (!BluetoothUtils.h(bluetoothDevice)) {
            boolean z = Logger.a;
            Log.e(Logger.Companion.a(), "initTwsLib: " + bluetoothDevice + " disconnected; ignore init");
        } else if (budsListenManager.c().i) {
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "initTwsLib for " + bluetoothDevice.getAddress() + ": service already bound");
            BudsListenManager.e = null;
            budsListenManager.a(bluetoothDevice, false);
        } else if (BudsListenManager.e == null) {
            BudsListenManager.e = bluetoothDevice.getAddress();
            DeviceClientImpl deviceClientImplC = budsListenManager.c();
            q1 q1Var = new q1(bluetoothDevice, 7, budsListenManager);
            boolean z3 = Logger.a;
            Log.d(Logger.Companion.a(), "bindToService (mocked for KMP)");
            deviceClientImplC.i = true;
            q1Var.i(Boolean.TRUE);
        } else {
            boolean z4 = Logger.a;
            String strA = Logger.Companion.a();
            String address = bluetoothDevice.getAddress();
            String str = BudsListenManager.e;
            String address2 = bluetoothDevice.getAddress();
            StringBuilder sbT = l.t("initTwsLib for ", address, ": Binding in progress for ", str, ". Ignore bind request for ");
            sbT.append(address2);
            Log.i(strA, sbT.toString());
        }
        return Unit.a;
    }
}
