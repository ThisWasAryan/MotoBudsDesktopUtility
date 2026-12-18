package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {241, 242, 242}, m = "invokeSuspend", v = 1)
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements Function2 {
    public ChannelIterator j;
    public Object k;
    public int l;
    public int m;
    public /* synthetic */ Object n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r9 == r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.n
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r8.m
            r3 = 0
            if (r2 == 0) goto L6b
            r4 = 1
            if (r2 == r4) goto L57
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L22
            if (r2 != r5) goto L1c
            int r2 = r8.l
            kotlinx.coroutines.channels.ChannelIterator r5 = r8.j
            kotlin.ResultKt.b(r9)
            goto L45
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r3
        L22:
            int r2 = r8.l
            java.lang.Object r6 = r8.k
            kotlinx.coroutines.channels.ChannelIterator r7 = r8.j
            kotlin.ResultKt.b(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L46
            r8.n = r0
            r8.j = r7
            r8.k = r3
            r8.l = r2
            r8.m = r5
            java.lang.Object r9 = r0.u(r6, r8)
            if (r9 != r1) goto L44
            goto L56
        L44:
            r5 = r7
        L45:
            r7 = r5
        L46:
            r8.n = r0
            r8.j = r7
            r8.k = r3
            r8.l = r2
            r8.m = r4
            java.lang.Object r9 = r7.a(r8)
            if (r9 != r1) goto L5c
        L56:
            return r1
        L57:
            kotlinx.coroutines.channels.ChannelIterator r7 = r8.j
            kotlin.ResultKt.b(r9)
        L5c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            if (r8 != 0) goto L67
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L67:
            r7.next()
            throw r3
        L6b:
            kotlin.ResultKt.b(r9)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
