package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1", f = "InfiniteTransition.kt", l = {181, 205}, m = "invokeSuspend")
final class InfiniteTransition$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Ref.FloatRef j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ MutableState m;
    public final /* synthetic */ InfiniteTransition n;

    /* JADX INFO: renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$3", f = "InfiniteTransition.kt", l = {}, m = "invokeSuspend")
    final class AnonymousClass3 extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {
        public /* synthetic */ float j;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, continuation);
            anonymousClass3.j = ((Number) obj).floatValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            return Boolean.valueOf(this.j > 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$1(MutableState mutableState, InfiniteTransition infiniteTransition, Continuation continuation) {
        super(2, continuation);
        this.m = mutableState;
        this.n = infiniteTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InfiniteTransition$run$1 infiniteTransition$run$1 = new InfiniteTransition$run$1(this.m, this.n, continuation);
        infiniteTransition$run$1.l = obj;
        return infiniteTransition$run$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((InfiniteTransition$run$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039 A[PHI: r1 r9
  0x0039: PHI (r1v3 kotlin.jvm.internal.Ref$FloatRef) = 
  (r1v1 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v5 kotlin.jvm.internal.Ref$FloatRef)
 binds: [B:10:0x0029, B:15:0x0054, B:17:0x006e, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r9v4 kotlinx.coroutines.CoroutineScope) = 
  (r9v2 kotlinx.coroutines.CoroutineScope)
  (r9v3 kotlinx.coroutines.CoroutineScope)
  (r9v3 kotlinx.coroutines.CoroutineScope)
  (r9v6 kotlinx.coroutines.CoroutineScope)
 binds: [B:10:0x0029, B:15:0x0054, B:17:0x006e, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f A[PHI: r1 r9
  0x004f: PHI (r1v2 kotlin.jvm.internal.Ref$FloatRef) = (r1v3 kotlin.jvm.internal.Ref$FloatRef), (r1v4 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x004c, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x004f: PHI (r9v3 kotlinx.coroutines.CoroutineScope) = (r9v4 kotlinx.coroutines.CoroutineScope), (r9v5 kotlinx.coroutines.CoroutineScope) binds: [B:12:0x004c, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:11:0x0039). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006e -> B:11:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.k
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L29
            if (r1 == r3) goto L1e
            if (r1 != r4) goto L18
            kotlin.jvm.internal.Ref$FloatRef r1 = r8.j
            java.lang.Object r5 = r8.l
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.b(r9)
            r9 = r5
            goto L39
        L18:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L1e:
            kotlin.jvm.internal.Ref$FloatRef r1 = r8.j
            java.lang.Object r5 = r8.l
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.b(r9)
            r9 = r5
            goto L4f
        L29:
            kotlin.ResultKt.b(r9)
            java.lang.Object r9 = r8.l
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r5 = 1065353216(0x3f800000, float:1.0)
            r1.f = r5
        L39:
            androidx.compose.animation.core.InfiniteTransition$run$1$1 r5 = new androidx.compose.animation.core.InfiniteTransition$run$1$1
            androidx.compose.runtime.MutableState r6 = r8.m
            androidx.compose.animation.core.InfiniteTransition r7 = r8.n
            r5.<init>()
            r8.l = r9
            r8.j = r1
            r8.k = r3
            java.lang.Object r5 = androidx.compose.animation.core.InfiniteAnimationPolicyKt.a(r5, r8)
            if (r5 != r0) goto L4f
            goto L70
        L4f:
            float r5 = r1.f
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L39
            androidx.compose.animation.core.InfiniteTransition$run$1$2 r5 = new androidx.compose.animation.core.InfiniteTransition$run$1$2
            r5.<init>()
            kotlinx.coroutines.flow.Flow r5 = androidx.compose.runtime.SnapshotStateKt.k(r5)
            androidx.compose.animation.core.InfiniteTransition$run$1$3 r6 = new androidx.compose.animation.core.InfiniteTransition$run$1$3
            r6.<init>(r4, r2)
            r8.l = r9
            r8.j = r1
            r8.k = r4
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.p(r5, r6, r8)
            if (r5 != r0) goto L39
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransition$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
