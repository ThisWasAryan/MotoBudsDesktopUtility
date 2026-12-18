package androidx.compose.foundation.lazy.layout;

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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1", f = "LazyLayoutAnimation.kt", l = {155, 156}, m = "invokeSuspend")
final class LazyLayoutAnimation$animateAppearance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ LazyLayoutAnimation k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutAnimation$animateAppearance$1(LazyLayoutAnimation lazyLayoutAnimation, Continuation continuation) {
        super(2, continuation);
        this.k = lazyLayoutAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutAnimation$animateAppearance$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutAnimation$animateAppearance$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (androidx.compose.animation.core.Animatable.b(r6, r7, null, null, r10, r13, 4) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r13.j
            r2 = 0
            r3 = 2
            r4 = 1
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r5 = r13.k
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L16
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L13
            goto L50
        L13:
            r0 = move-exception
            r13 = r0
            goto L58
        L16:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r13)
            r13 = 0
            return r13
        L1d:
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L13
            goto L35
        L21:
            kotlin.ResultKt.b(r14)
            androidx.compose.animation.core.Animatable r14 = r5.f     // Catch: java.lang.Throwable -> L13
            java.lang.Float r1 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
            r6 = 0
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L13
            r13.j = r4     // Catch: java.lang.Throwable -> L13
            java.lang.Object r14 = r14.e(r1, r13)     // Catch: java.lang.Throwable -> L13
            if (r14 != r0) goto L35
            goto L4f
        L35:
            androidx.compose.animation.core.Animatable r6 = r5.f     // Catch: java.lang.Throwable -> L13
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L13
            r14 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r14)     // Catch: java.lang.Throwable -> L13
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1$1 r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1$1     // Catch: java.lang.Throwable -> L13
            r10.<init>()     // Catch: java.lang.Throwable -> L13
            r13.j = r3     // Catch: java.lang.Throwable -> L13
            r8 = 0
            r9 = 0
            r12 = 4
            r11 = r13
            java.lang.Object r13 = androidx.compose.animation.core.Animatable.b(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L13
            if (r13 != r0) goto L50
        L4f:
            return r0
        L50:
            int r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.l
            r5.c(r2)
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L58:
            int r14 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.l
            r5.c(r2)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
