package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.s6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 415}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<Object>, Continuation<? super Unit>, Object> {
    public ReceiveChannel j;
    public Ref.ObjectRef k;
    public Ref.LongRef l;
    public int m;
    public /* synthetic */ CoroutineScope n;
    public /* synthetic */ FlowCollector o;
    public final /* synthetic */ s6 p;
    public final /* synthetic */ Flow q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(s6 s6Var, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.p = s6Var;
        this.q = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.p, this.q, (Continuation) obj3);
        flowKt__DelayKt$debounceInternal$1.n = (CoroutineScope) obj;
        flowKt__DelayKt$debounceInternal$1.o = (FlowCollector) obj2;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080 A[PHI: r0 r3 r7
  0x0080: PHI (r0v2 kotlin.jvm.internal.Ref$LongRef) = (r0v4 kotlin.jvm.internal.Ref$LongRef), (r0v7 kotlin.jvm.internal.Ref$LongRef), (r0v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:25:0x007e, B:15:0x004c, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r3v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r3v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r3v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r3v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:25:0x007e, B:15:0x004c, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r7v2 kotlinx.coroutines.channels.ReceiveChannel) = 
  (r7v4 kotlinx.coroutines.channels.ReceiveChannel)
  (r7v5 kotlinx.coroutines.channels.ReceiveChannel)
  (r7v5 kotlinx.coroutines.channels.ReceiveChannel)
 binds: [B:25:0x007e, B:15:0x004c, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (r1.emit(r13, r12) == r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        if (r7.g(r12) == r2) goto L34;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00bd -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlinx.coroutines.CoroutineScope r0 = r12.n
            kotlinx.coroutines.flow.FlowCollector r1 = r12.o
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r12.m
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L2a
            if (r3 == r5) goto L20
            if (r3 != r4) goto L1a
            kotlin.jvm.internal.Ref$ObjectRef r0 = r12.k
            kotlinx.coroutines.channels.ReceiveChannel r3 = r12.j
            kotlin.ResultKt.b(r13)
        L18:
            r7 = r3
            goto L40
        L1a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            return r6
        L20:
            kotlin.jvm.internal.Ref$LongRef r0 = r12.l
            kotlin.jvm.internal.Ref$ObjectRef r3 = r12.k
            kotlinx.coroutines.channels.ReceiveChannel r7 = r12.j
            kotlin.ResultKt.b(r13)
            goto L7e
        L2a:
            kotlin.ResultKt.b(r13)
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1 r13 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1
            kotlinx.coroutines.flow.Flow r3 = r12.q
            r13.<init>(r3, r6)
            r3 = 3
            r7 = 0
            kotlinx.coroutines.channels.ReceiveChannel r13 = kotlinx.coroutines.channels.ProduceKt.c(r0, r7, r13, r3)
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r7 = r13
        L40:
            r3 = r0
            java.lang.Object r13 = r3.f
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.flow.internal.NullSurrogateKt.c
            if (r13 == r0) goto Lc0
            kotlin.jvm.internal.Ref$LongRef r0 = new kotlin.jvm.internal.Ref$LongRef
            r0.<init>()
            if (r13 == 0) goto L80
            s6 r13 = r12.p
            long r8 = r13.g
            java.lang.Long r13 = java.lang.Long.valueOf(r8)
            long r8 = r13.longValue()
            r0.f = r8
            r10 = 0
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 < 0) goto L84
            if (r13 != 0) goto L80
            java.lang.Object r13 = r3.f
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.flow.internal.NullSurrogateKt.a
            if (r13 != r8) goto L6b
            r13 = r6
        L6b:
            r12.n = r6
            r12.o = r1
            r12.j = r7
            r12.k = r3
            r12.l = r0
            r12.m = r5
            java.lang.Object r13 = r1.emit(r13, r12)
            if (r13 != r2) goto L7e
            goto Lbf
        L7e:
            r3.f = r6
        L80:
            r13 = r0
            r0 = r3
            r3 = r7
            goto L8a
        L84:
            java.lang.String r12 = "Debounce timeout should not be negative"
            defpackage.j.x(r12)
            return r6
        L8a:
            kotlinx.coroutines.selects.SelectImplementation r7 = new kotlinx.coroutines.selects.SelectImplementation
            kotlin.coroutines.CoroutineContext r8 = r12.getJ()
            r7.<init>(r8)
            java.lang.Object r8 = r0.f
            if (r8 == 0) goto La1
            long r8 = r13.f
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1 r13 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1
            r13.<init>(r6, r0, r1)
            kotlinx.coroutines.selects.OnTimeoutKt.a(r7, r8, r13)
        La1:
            kotlinx.coroutines.selects.SelectClause1 r13 = r3.j()
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2 r8 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2
            r8.<init>(r6, r0, r1)
            r7.j(r13, r8)
            r12.n = r6
            r12.o = r1
            r12.j = r3
            r12.k = r0
            r12.l = r6
            r12.m = r4
            java.lang.Object r13 = r7.g(r12)
            if (r13 != r2) goto L18
        Lbf:
            return r2
        Lc0:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
