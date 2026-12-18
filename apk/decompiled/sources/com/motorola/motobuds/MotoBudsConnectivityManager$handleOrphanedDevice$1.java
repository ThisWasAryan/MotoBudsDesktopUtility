package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.j;
import defpackage.l;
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
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$handleOrphanedDevice$1", f = "MotoBudsConnectivityManager.kt", l = {844}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$handleOrphanedDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudsConnectivityManager k;
    public final /* synthetic */ BluetoothDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$handleOrphanedDevice$1(MotoBudsConnectivityManager motoBudsConnectivityManager, BluetoothDevice bluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudsConnectivityManager;
        this.l = bluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$handleOrphanedDevice$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudsConnectivityManager$handleOrphanedDevice$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        BluetoothDevice bluetoothDevice = this.l;
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            BudsDatabaseManager budsDatabaseManager = motoBudsConnectivityManager.i().f;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            String address = bluetoothDevice.getAddress();
            address.getClass();
            this.j = 1;
            obj = budsDatabaseManager.a(address, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        BudsEntity budsEntity = (BudsEntity) obj;
        String str = MotoBudsConnectivityManager.z;
        String address2 = bluetoothDevice.getAddress();
        String modelId = budsEntity != null ? budsEntity.getModelId() : null;
        motoBudsConnectivityManager.i();
        boolean zI = BluetoothUtils.i(bluetoothDevice);
        StringBuilder sbT = l.t("buds ", address2, " ", modelId, " bonded ");
        sbT.append(zI);
        sbT.append(" ");
        Log.d(str, sbT.toString());
        if (budsEntity != null) {
            BudsFeatureManager budsFeatureManager = motoBudsConnectivityManager.g;
            if (budsFeatureManager == null) {
                Intrinsics.f("mBudsFeatureManager");
                throw null;
            }
            if (budsFeatureManager.f(budsEntity.getModelId(), BudsFeature.AUDIO_SHARING, null)) {
                MotoBudsConnectivityManager.q(motoBudsConnectivityManager.a);
            }
        }
        return Unit.a;
    }
}
