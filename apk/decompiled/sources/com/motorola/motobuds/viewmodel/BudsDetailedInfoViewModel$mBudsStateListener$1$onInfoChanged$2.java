package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2", f = "BudsDetailedInfoViewModel.kt", l = {1850, 1853}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public String j;
    public int k;
    public final /* synthetic */ BudsDetailedInfoViewModel l;
    public final /* synthetic */ CommonBluetoothDevice m;
    public final /* synthetic */ BudsInfo n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo, BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
        super(2, continuation);
        this.l = budsDetailedInfoViewModel;
        this.m = commonBluetoothDevice;
        this.n = budsInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2(this.m, this.n, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r1.f(r8, r7) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r7.k
            r2 = 2
            r3 = 1
            r4 = 0
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r5 = r7.l
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            kotlin.ResultKt.b(r8)
            goto L74
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r4
        L19:
            java.lang.String r1 = r7.j
            kotlin.ResultKt.b(r8)
            goto L54
        L1f:
            kotlin.ResultKt.b(r8)
            android.bluetooth.BluetoothDevice r8 = r5.B()
            java.lang.String r8 = r8.getAlias()
            java.lang.String r1 = ""
            if (r8 != 0) goto L2f
            r8 = r1
        L2f:
            boolean r6 = kotlin.text.StringsKt.B(r8)
            if (r6 == 0) goto L40
            android.bluetooth.BluetoothDevice r8 = r5.B()
            java.lang.String r8 = r8.getName()
            if (r8 != 0) goto L40
            goto L41
        L40:
            r1 = r8
        L41:
            com.motorola.buds.core.database.BudsDatabaseManager r8 = r5.C()
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r6 = r7.m
            java.lang.String r6 = r6.a
            r7.j = r1
            r7.k = r3
            java.lang.Object r8 = r8.a(r6, r7)
            if (r8 != r0) goto L54
            goto L73
        L54:
            com.motorola.buds.core.database.entities.BudsEntity r8 = (com.motorola.buds.core.database.entities.BudsEntity) r8
            if (r8 == 0) goto L7f
            java.lang.String r3 = r8.getPersonalizedName()
            boolean r3 = kotlin.text.StringsKt.B(r3)
            if (r3 == 0) goto L7f
            r8.setPersonalizedName(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r5.C()
            r7.j = r4
            r7.k = r2
            java.lang.Object r8 = r1.f(r8, r7)
            if (r8 != r0) goto L74
        L73:
            return r0
        L74:
            androidx.lifecycle.MutableLiveData r8 = r5.u
            com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo r7 = r7.n
            com.motorola.budslib.kmp.sdk.constant.infos.NameInfo r7 = (com.motorola.budslib.kmp.sdk.constant.infos.NameInfo) r7
            java.lang.String r7 = r7.a
            r8.i(r7)
        L7f:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
