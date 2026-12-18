package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$checkUUIDS$5", f = "MotoBudsConnectivityManager.kt", l = {}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$checkUUIDS$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ MotoBudsConnectivityManager k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$checkUUIDS$5(ArrayList arrayList, MotoBudsConnectivityManager motoBudsConnectivityManager, Continuation continuation) {
        super(2, continuation);
        this.j = arrayList;
        this.k = motoBudsConnectivityManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$checkUUIDS$5(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MotoBudsConnectivityManager$checkUUIDS$5 motoBudsConnectivityManager$checkUUIDS$5 = (MotoBudsConnectivityManager$checkUUIDS$5) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        motoBudsConnectivityManager$checkUUIDS$5.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.k;
        HashSet hashSet = motoBudsConnectivityManager.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            BluetoothDevice bluetoothDevice = (BluetoothDevice) ((Pair) obj2).f;
            if (!hashSet.contains(bluetoothDevice)) {
                hashSet.add(bluetoothDevice);
            }
        }
        MotoBudsConnectivityManager.b(motoBudsConnectivityManager);
        return Unit.a;
    }
}
