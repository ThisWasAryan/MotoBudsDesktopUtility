package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.CommonBluetoothDeviceAndroidKt;
import com.motorola.motobuds.metrics.BudsStats;
import defpackage.j;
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
@DebugMetadata(c = "com.motorola.motobuds.MotoBudBindCompanionService$mBudsStateListener$1$onReady$1", f = "MotoBudBindCompanionService.kt", l = {447}, m = "invokeSuspend", v = 2)
final class MotoBudBindCompanionService$mBudsStateListener$1$onReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudBindCompanionService k;
    public final /* synthetic */ CommonBluetoothDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudBindCompanionService$mBudsStateListener$1$onReady$1(MotoBudBindCompanionService motoBudBindCompanionService, CommonBluetoothDevice commonBluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudBindCompanionService;
        this.l = commonBluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudBindCompanionService$mBudsStateListener$1$onReady$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudBindCompanionService$mBudsStateListener$1$onReady$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            BudsStats budsStats = this.k.n;
            if (budsStats == null) {
                Intrinsics.f("mBudsStats");
                throw null;
            }
            BluetoothDevice bluetoothDeviceA = CommonBluetoothDeviceAndroidKt.a(this.l);
            this.j = 1;
            if (budsStats.d(bluetoothDeviceA, this) == coroutineSingletons) {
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
