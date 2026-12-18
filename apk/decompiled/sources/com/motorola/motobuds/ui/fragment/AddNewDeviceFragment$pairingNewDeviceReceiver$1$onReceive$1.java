package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.metrics.Attributes;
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
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1", f = "AddNewDeviceFragment.kt", l = {141}, m = "invokeSuspend", v = 2)
final class AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AddNewDeviceFragment k;
    public final /* synthetic */ BluetoothDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1(AddNewDeviceFragment addNewDeviceFragment, BluetoothDevice bluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.k = addNewDeviceFragment;
        this.l = bluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        if (this.k.A0 == null) {
            Intrinsics.f("mBudsStats");
            throw null;
        }
        String address = this.l.getAddress();
        address.getClass();
        Attributes attributes = Attributes.D0;
        this.j = 1;
        BudsStats.b(attributes, address);
        return unit == coroutineSingletons ? coroutineSingletons : unit;
    }
}
