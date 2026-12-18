package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$updateGestureSettings$1", f = "GestureControlsFragment.kt", l = {692, 694}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class GestureControlsFragment$updateGestureSettings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public GestureControlsFragment j;
    public Iterator k;
    public int l;
    public int m;
    public final /* synthetic */ List n;
    public final /* synthetic */ GestureControlsFragment o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$updateGestureSettings$1(List list, GestureControlsFragment gestureControlsFragment, Continuation continuation) {
        super(2, continuation);
        this.n = list;
        this.o = gestureControlsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$updateGestureSettings$1(this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureControlsFragment$updateGestureSettings$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x003a->B:24:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(200, r8) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.m
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L17
            int r1 = r8.l
            java.util.Iterator r3 = r8.k
            com.motorola.motobuds.ui.fragment.GestureControlsFragment r5 = r8.j
            kotlin.ResultKt.b(r9)
            goto L3a
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r4
        L1d:
            kotlin.ResultKt.b(r9)
            goto L2f
        L21:
            kotlin.ResultKt.b(r9)
            r8.m = r3
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r5, r8)
            if (r9 != r0) goto L2f
            goto L61
        L2f:
            java.util.List r9 = r8.n
            java.util.Iterator r9 = r9.iterator()
            r1 = 0
            com.motorola.motobuds.ui.fragment.GestureControlsFragment r3 = r8.o
            r5 = r3
            r3 = r9
        L3a:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L62
            java.lang.Object r9 = r3.next()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            kotlinx.coroutines.scheduling.DefaultScheduler r6 = kotlinx.coroutines.Dispatchers.a
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.internal.MainDispatcherLoader.a
            com.motorola.motobuds.ui.fragment.GestureControlsFragment$updateGestureSettings$1$1$1 r7 = new com.motorola.motobuds.ui.fragment.GestureControlsFragment$updateGestureSettings$1$1$1
            r7.<init>(r5, r9, r4)
            r8.j = r5
            r8.k = r3
            r8.l = r1
            r8.m = r2
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.f(r6, r7, r8)
            if (r9 != r0) goto L3a
        L61:
            return r0
        L62:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.ui.fragment.GestureControlsFragment$updateGestureSettings$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
