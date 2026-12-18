package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", l = {26, DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER}, m = "invokeSuspend", v = 1)
final class BroadcastKt$broadcast$2 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    public ChannelIterator j;
    public int k;
    public /* synthetic */ Object l;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BroadcastKt$broadcast$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[PHI: r2 r7
  0x0022: PHI (r2v2 kotlinx.coroutines.channels.ChannelIterator) = (r2v1 kotlinx.coroutines.channels.ChannelIterator), (r2v3 kotlinx.coroutines.channels.ChannelIterator) binds: [B:10:0x001d, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0022: PHI (r7v1 java.lang.Object) = (r7v0 java.lang.Object), (r7v6 java.lang.Object) binds: [B:10:0x001d, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b A[PHI: r2
  0x003b: PHI (r2v3 kotlinx.coroutines.channels.ChannelIterator) = (r2v2 kotlinx.coroutines.channels.ChannelIterator), (r2v4 kotlinx.coroutines.channels.ChannelIterator) binds: [B:14:0x0038, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0038 -> B:16:0x003b). Please report as a decompilation issue!!! */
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
            java.lang.Object r0 = r6.l
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r6.k
            r3 = 0
            if (r2 == 0) goto L4b
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L17
            kotlinx.coroutines.channels.ChannelIterator r2 = r6.j
            kotlin.ResultKt.b(r7)
            goto L3b
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L1d:
            kotlinx.coroutines.channels.ChannelIterator r2 = r6.j
            kotlin.ResultKt.b(r7)
        L22:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L48
            java.lang.Object r7 = r2.next()
            r6.l = r0
            r6.j = r2
            r6.k = r4
            java.lang.Object r7 = r0.u(r7, r6)
            if (r7 != r1) goto L3b
            goto L47
        L3b:
            r6.l = r0
            r6.j = r2
            r6.k = r5
            java.lang.Object r7 = r2.a(r6)
            if (r7 != r1) goto L22
        L47:
            return r1
        L48:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L4b:
            kotlin.ResultKt.b(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastKt$broadcast$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
