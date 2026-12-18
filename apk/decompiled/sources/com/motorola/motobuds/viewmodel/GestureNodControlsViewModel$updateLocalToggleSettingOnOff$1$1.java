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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1", f = "GestureNodControlsViewModel.kt", l = {147, 170}, m = "invokeSuspend", v = 2)
final class GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureNodControlsViewModel k;
    public final /* synthetic */ String l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1(GestureNodControlsViewModel gestureNodControlsViewModel, String str, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.k = gestureNodControlsViewModel;
        this.l = str;
        this.m = i;
        this.n = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        if (r1.f(r12, r11) == r2) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            com.motorola.motobuds.viewmodel.GestureNodControlsViewModel r0 = r11.k
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r11.j
            int r4 = r11.m
            r5 = 2
            r6 = 5
            r7 = 4
            int r8 = r11.n
            r9 = 0
            r10 = 1
            if (r3 == 0) goto L26
            if (r3 == r10) goto L22
            if (r3 != r5) goto L1b
            kotlin.ResultKt.b(r12)
            goto L66
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L22:
            kotlin.ResultKt.b(r12)
            goto L34
        L26:
            kotlin.ResultKt.b(r12)
            r11.j = r10
            java.lang.String r12 = r11.l
            java.lang.Object r12 = r1.a(r12, r11)
            if (r12 != r2) goto L34
            goto L65
        L34:
            com.motorola.buds.core.database.entities.BudsEntity r12 = (com.motorola.buds.core.database.entities.BudsEntity) r12
            if (r4 == 0) goto L4d
            if (r12 == 0) goto L5b
            if (r8 == r7) goto L46
            if (r8 == r6) goto L3f
            goto L5b
        L3f:
            r12.setSideToSideToggle(r10)
            r12.setSideToSide(r4)
            goto L5b
        L46:
            r12.setUpAndDownToggle(r10)
            r12.setUpAndDown(r4)
            goto L5b
        L4d:
            if (r12 == 0) goto L5b
            if (r8 == r7) goto L58
            if (r8 == r6) goto L54
            goto L5b
        L54:
            r12.setSideToSideToggle(r9)
            goto L5b
        L58:
            r12.setUpAndDownToggle(r9)
        L5b:
            if (r12 == 0) goto L66
            r11.j = r5
            java.lang.Object r11 = r1.f(r12, r11)
            if (r11 != r2) goto L66
        L65:
            return r2
        L66:
            if (r8 == r7) goto L84
            if (r8 == r6) goto L6b
            goto L9c
        L6b:
            androidx.lifecycle.MutableLiveData r11 = r0.j
            if (r4 == 0) goto L7e
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r11.i(r12)
            androidx.lifecycle.MutableLiveData r11 = r0.n
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            r11.i(r12)
            goto L9c
        L7e:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r11.i(r12)
            goto L9c
        L84:
            androidx.lifecycle.MutableLiveData r11 = r0.k
            if (r4 == 0) goto L97
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r11.i(r12)
            androidx.lifecycle.MutableLiveData r11 = r0.o
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            r11.i(r12)
            goto L9c
        L97:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r11.i(r12)
        L9c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.r(r11, r12, r1)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.r(r11, r12, r1)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
