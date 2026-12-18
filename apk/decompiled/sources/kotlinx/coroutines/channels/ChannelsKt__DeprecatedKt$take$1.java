package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", l = {284, 285}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$take$1 extends SuspendLambda implements Function2 {
    public ChannelIterator j;
    public int k;
    public int l;
    public /* synthetic */ Object m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__DeprecatedKt$take$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 A[PHI: r2 r3 r7
  0x0026: PHI (r2v2 int) = (r2v1 int), (r2v4 int) binds: [B:10:0x001f, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0026: PHI (r3v2 kotlinx.coroutines.channels.ChannelIterator) = (r3v1 kotlinx.coroutines.channels.ChannelIterator), (r3v3 kotlinx.coroutines.channels.ChannelIterator) binds: [B:10:0x001f, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0026: PHI (r7v1 java.lang.Object) = (r7v0 java.lang.Object), (r7v6 java.lang.Object) binds: [B:10:0x001f, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041 A[PHI: r2 r3
  0x0041: PHI (r2v3 int) = (r2v2 int), (r2v5 int) binds: [B:14:0x003e, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r3v3 kotlinx.coroutines.channels.ChannelIterator) = (r3v2 kotlinx.coroutines.channels.ChannelIterator), (r3v4 kotlinx.coroutines.channels.ChannelIterator) binds: [B:14:0x003e, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003e -> B:16:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.m
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r6.l
            r3 = 0
            if (r2 == 0) goto L58
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L1f
            if (r2 != r4) goto L19
            int r2 = r6.k
            kotlinx.coroutines.channels.ChannelIterator r3 = r6.j
            kotlin.ResultKt.b(r7)
            goto L41
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L1f:
            int r2 = r6.k
            kotlinx.coroutines.channels.ChannelIterator r3 = r6.j
            kotlin.ResultKt.b(r7)
        L26:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L55
            java.lang.Object r7 = r3.next()
            r6.m = r0
            r6.j = r3
            r6.k = r2
            r6.l = r4
            java.lang.Object r7 = r0.u(r7, r6)
            if (r7 != r1) goto L41
            goto L54
        L41:
            int r2 = r2 + (-1)
            if (r2 != 0) goto L46
            goto L55
        L46:
            r6.m = r0
            r6.j = r3
            r6.k = r2
            r6.l = r5
            java.lang.Object r7 = r3.a(r6)
            if (r7 != r1) goto L26
        L54:
            return r1
        L55:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L58:
            kotlin.ResultKt.b(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
