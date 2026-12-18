package androidx.compose.material3;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/material3/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {97, 99}, m = "invokeSuspend")
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {
    public int j;
    public final /* synthetic */ float k;
    public final /* synthetic */ SnapFlingBehavior l;
    public final /* synthetic */ ScrollScope m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1(float f, SnapFlingBehavior snapFlingBehavior, ScrollScope scrollScope, Continuation continuation) {
        super(2, continuation);
        this.k = f;
        this.l = snapFlingBehavior;
        this.m = scrollScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SnapFlingBehavior$fling$result$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapFlingBehavior$fling$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r12 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r12 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r11.j
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            kotlin.ResultKt.b(r12)
            goto L59
        L10:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L17:
            kotlin.ResultKt.b(r12)
            goto L4c
        L1b:
            kotlin.ResultKt.b(r12)
            float r12 = r11.k
            float r1 = java.lang.Math.abs(r12)
            androidx.compose.material3.SnapFlingBehavior r4 = r11.l
            float r5 = r4.e
            float r5 = java.lang.Math.abs(r5)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            androidx.compose.foundation.gestures.ScrollScope r5 = r11.m
            if (r1 > 0) goto L4f
            r11.j = r3
            androidx.compose.foundation.lazy.LazyListState r1 = r4.a
            r2 = 0
            float r6 = androidx.compose.material3.SnapFlingBehavior.f(r2, r1)
            r1 = 28
            androidx.compose.animation.core.AnimationState r8 = androidx.compose.animation.core.AnimationStateKt.a(r2, r12, r1)
            androidx.compose.animation.core.SpringSpec r9 = r4.c
            r7 = r6
            r10 = r11
            java.lang.Object r12 = r4.d(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L4c
            goto L58
        L4c:
            androidx.compose.material3.AnimationResult r12 = (androidx.compose.material3.AnimationResult) r12
            return r12
        L4f:
            r10 = r11
            r10.j = r2
            java.lang.Object r12 = androidx.compose.material3.SnapFlingBehavior.b(r4, r5, r12, r10)
            if (r12 != r0) goto L59
        L58:
            return r0
        L59:
            androidx.compose.material3.AnimationResult r12 = (androidx.compose.material3.AnimationResult) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior$fling$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
