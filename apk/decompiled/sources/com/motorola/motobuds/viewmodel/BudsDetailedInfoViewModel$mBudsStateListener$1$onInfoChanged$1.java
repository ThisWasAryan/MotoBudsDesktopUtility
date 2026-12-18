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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1", f = "BudsDetailedInfoViewModel.kt", l = {1833, 1836}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public String j;
    public int k;
    public final /* synthetic */ BudsDetailedInfoViewModel l;
    public final /* synthetic */ BudsInfo m;
    public final /* synthetic */ CommonBluetoothDevice n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo, BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
        super(2, continuation);
        this.l = budsDetailedInfoViewModel;
        this.m = budsInfo;
        this.n = commonBluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1(this.n, this.m, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (r1.f(r10, r9) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r9.k
            r2 = 2
            r3 = 1
            r4 = 0
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r5 = r9.l
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            kotlin.ResultKt.b(r10)
            goto L63
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r4
        L19:
            java.lang.String r1 = r9.j
            kotlin.ResultKt.b(r10)
            goto L4a
        L1f:
            kotlin.ResultKt.b(r10)
            com.google.gson.Gson r10 = r5.h1
            com.motorola.buds.core.database.entities.BatteryDetails r1 = new com.motorola.buds.core.database.entities.BatteryDetails
            com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo r6 = r9.m
            com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo r6 = (com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo) r6
            int r7 = r6.a
            int r8 = r6.b
            int r6 = r6.c
            r1.<init>(r7, r8, r6)
            java.lang.String r1 = r10.g(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r10 = r5.C()
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r6 = r9.n
            java.lang.String r6 = r6.a
            r9.j = r1
            r9.k = r3
            java.lang.Object r10 = r10.a(r6, r9)
            if (r10 != r0) goto L4a
            goto L62
        L4a:
            com.motorola.buds.core.database.entities.BudsEntity r10 = (com.motorola.buds.core.database.entities.BudsEntity) r10
            if (r10 == 0) goto L63
            r1.getClass()
            r10.setBatteryInfo(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r5.C()
            r9.j = r4
            r9.k = r2
            java.lang.Object r9 = r1.f(r10, r9)
            if (r9 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
