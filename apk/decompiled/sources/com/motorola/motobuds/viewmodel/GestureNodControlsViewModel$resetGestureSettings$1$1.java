package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureNodControlsViewModel$resetGestureSettings$1$1", f = "GestureNodControlsViewModel.kt", l = {228, 236}, m = "invokeSuspend", v = 2)
final class GestureNodControlsViewModel$resetGestureSettings$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureNodControlsViewModel k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodControlsViewModel$resetGestureSettings$1$1(GestureNodControlsViewModel gestureNodControlsViewModel, String str, Continuation continuation) {
        super(2, continuation);
        this.k = gestureNodControlsViewModel;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureNodControlsViewModel$resetGestureSettings$1$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureNodControlsViewModel$resetGestureSettings$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r1.f(r8, r7) == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            com.motorola.motobuds.viewmodel.GestureNodControlsViewModel r0 = r7.k
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r7.j
            java.lang.String r4 = r7.l
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L21
            if (r3 == r6) goto L1d
            if (r3 != r5) goto L16
            kotlin.ResultKt.b(r8)
            goto L4b
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            r7 = 0
            return r7
        L1d:
            kotlin.ResultKt.b(r8)
            goto L2d
        L21:
            kotlin.ResultKt.b(r8)
            r7.j = r6
            java.lang.Object r8 = r1.a(r4, r7)
            if (r8 != r2) goto L2d
            goto L4a
        L2d:
            com.motorola.buds.core.database.entities.BudsEntity r8 = (com.motorola.buds.core.database.entities.BudsEntity) r8
            if (r8 == 0) goto L40
            r3 = 5
            r8.setUpAndDown(r3)
            r3 = 6
            r8.setSideToSide(r3)
            r3 = 0
            r8.setUpAndDownToggle(r3)
            r8.setSideToSideToggle(r3)
        L40:
            if (r8 == 0) goto L4b
            r7.j = r5
            java.lang.Object r7 = r1.f(r8, r7)
            if (r7 != r2) goto L4b
        L4a:
            return r2
        L4b:
            com.motorola.budslib.kmp.sdk.constant.ToggleUnit r7 = new com.motorola.budslib.kmp.sdk.constant.ToggleUnit
            r8 = 4
            r1 = 253(0xfd, float:3.55E-43)
            r7.<init>(r1, r8, r1)
            com.motorola.motobuds.DeviceClientImpl r8 = r0.h
            r8.H(r4, r7)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.GestureNodControlsViewModel$resetGestureSettings$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
