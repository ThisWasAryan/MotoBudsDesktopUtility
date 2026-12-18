package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1", f = "LazyLayoutAnimation.kt", l = {127, 133}, m = "invokeSuspend")
@SourceDebugExtension
final class LazyLayoutAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public FiniteAnimationSpec j;
    public int k;
    public final /* synthetic */ LazyLayoutAnimation l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutAnimation$animatePlacementDelta$1(LazyLayoutAnimation lazyLayoutAnimation, long j, Continuation continuation) {
        super(2, continuation);
        this.l = lazyLayoutAnimation;
        this.m = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutAnimation$animatePlacementDelta$1(this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutAnimation$animatePlacementDelta$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (androidx.compose.animation.core.Animatable.b(r0, r1, r9, null, r10, r14, 4) == r8) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r7 = r14.l
            androidx.compose.animation.core.Animatable r0 = r7.e
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r14.k
            r2 = 0
            long r3 = r14.m
            r6 = 2
            r9 = 1
            if (r1 == 0) goto L24
            if (r1 == r9) goto L1e
            if (r1 != r6) goto L18
            kotlin.ResultKt.b(r15)     // Catch: java.util.concurrent.CancellationException -> L99
            goto L93
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r2
        L1e:
            androidx.compose.animation.core.FiniteAnimationSpec r1 = r14.j
            kotlin.ResultKt.b(r15)     // Catch: java.util.concurrent.CancellationException -> L99
            goto L57
        L24:
            kotlin.ResultKt.b(r15)
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r0.d     // Catch: java.util.concurrent.CancellationException -> L99
            java.lang.Object r1 = r1.getF()     // Catch: java.util.concurrent.CancellationException -> L99
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.util.concurrent.CancellationException -> L99
            boolean r1 = r1.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L99
            if (r1 == 0) goto L38
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt.a     // Catch: java.util.concurrent.CancellationException -> L99
            goto L39
        L38:
            r1 = r2
        L39:
            androidx.compose.runtime.ParcelableSnapshotMutableState r10 = r0.d     // Catch: java.util.concurrent.CancellationException -> L99
            java.lang.Object r10 = r10.getF()     // Catch: java.util.concurrent.CancellationException -> L99
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.util.concurrent.CancellationException -> L99
            boolean r10 = r10.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L99
            if (r10 != 0) goto L57
            androidx.compose.ui.unit.IntOffset r10 = new androidx.compose.ui.unit.IntOffset     // Catch: java.util.concurrent.CancellationException -> L99
            r10.<init>(r3)     // Catch: java.util.concurrent.CancellationException -> L99
            r14.j = r1     // Catch: java.util.concurrent.CancellationException -> L99
            r14.k = r9     // Catch: java.util.concurrent.CancellationException -> L99
            java.lang.Object r9 = r0.e(r10, r14)     // Catch: java.util.concurrent.CancellationException -> L99
            if (r9 != r8) goto L57
            goto L92
        L57:
            java.lang.Object r0 = r0.d()     // Catch: java.util.concurrent.CancellationException -> L99
            androidx.compose.ui.unit.IntOffset r0 = (androidx.compose.ui.unit.IntOffset) r0     // Catch: java.util.concurrent.CancellationException -> L99
            long r9 = r0.a     // Catch: java.util.concurrent.CancellationException -> L99
            r0 = 32
            long r11 = r9 >> r0
            int r11 = (int) r11     // Catch: java.util.concurrent.CancellationException -> L99
            long r12 = r3 >> r0
            int r0 = (int) r12     // Catch: java.util.concurrent.CancellationException -> L99
            int r11 = r11 - r0
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r12
            int r0 = (int) r9     // Catch: java.util.concurrent.CancellationException -> L99
            long r3 = r3 & r12
            int r3 = (int) r3     // Catch: java.util.concurrent.CancellationException -> L99
            int r0 = r0 - r3
            long r3 = androidx.compose.ui.unit.IntOffsetKt.a(r11, r0)     // Catch: java.util.concurrent.CancellationException -> L99
            androidx.compose.animation.core.Animatable r0 = r7.e     // Catch: java.util.concurrent.CancellationException -> L99
            r9 = r1
            androidx.compose.ui.unit.IntOffset r1 = new androidx.compose.ui.unit.IntOffset     // Catch: java.util.concurrent.CancellationException -> L99
            r1.<init>(r3)     // Catch: java.util.concurrent.CancellationException -> L99
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1$1 r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1$1     // Catch: java.util.concurrent.CancellationException -> L99
            r10.<init>()     // Catch: java.util.concurrent.CancellationException -> L99
            r14.j = r2     // Catch: java.util.concurrent.CancellationException -> L99
            r14.k = r6     // Catch: java.util.concurrent.CancellationException -> L99
            r3 = 0
            r6 = 4
            r5 = r14
            r2 = r9
            r4 = r10
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.b(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.util.concurrent.CancellationException -> L99
            if (r0 != r8) goto L93
        L92:
            return r8
        L93:
            int r0 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.l     // Catch: java.util.concurrent.CancellationException -> L99
            r0 = 0
            r7.d(r0)     // Catch: java.util.concurrent.CancellationException -> L99
        L99:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
