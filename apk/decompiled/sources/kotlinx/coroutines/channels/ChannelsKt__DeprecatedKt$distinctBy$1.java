package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", l = {417, 418, 420}, m = "invokeSuspend", v = 1)
final class ChannelsKt__DeprecatedKt$distinctBy$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    public HashSet j;
    public ChannelIterator k;
    public Object l;
    public Object m;
    public int n;
    public /* synthetic */ Object o;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r10 == r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.o
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r9.n
            r3 = 0
            if (r2 == 0) goto L75
            r4 = 1
            if (r2 == r4) goto L61
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L25
            if (r2 != r5) goto L1f
            java.lang.Object r2 = r9.m
            kotlinx.coroutines.channels.ChannelIterator r5 = r9.k
            java.util.HashSet r6 = r9.j
            kotlin.ResultKt.b(r10)
            r10 = r2
            goto L49
        L1f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r3
        L25:
            java.lang.Object r2 = r9.l
            kotlinx.coroutines.channels.ChannelIterator r6 = r9.k
            java.util.HashSet r7 = r9.j
            kotlin.ResultKt.b(r10)
            boolean r8 = r7.contains(r10)
            if (r8 != 0) goto L4e
            r9.o = r0
            r9.j = r7
            r9.k = r6
            r9.l = r3
            r9.m = r10
            r9.n = r5
            java.lang.Object r2 = r0.u(r2, r9)
            if (r2 != r1) goto L47
            goto L60
        L47:
            r5 = r6
            r6 = r7
        L49:
            r6.add(r10)
            r7 = r6
            r6 = r5
        L4e:
            r9.o = r0
            r9.j = r7
            r9.k = r6
            r9.l = r3
            r9.m = r3
            r9.n = r4
            java.lang.Object r10 = r6.a(r9)
            if (r10 != r1) goto L66
        L60:
            return r1
        L61:
            kotlinx.coroutines.channels.ChannelIterator r6 = r9.k
            kotlin.ResultKt.b(r10)
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 != 0) goto L71
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L71:
            r6.next()
            throw r3
        L75:
            kotlin.ResultKt.b(r10)
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
