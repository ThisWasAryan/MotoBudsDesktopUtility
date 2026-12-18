package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {667, 272}, m = "filterNotNullTo", v = 1)
final class ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends SendChannel<? super E>> extends ContinuationImpl {
    public SendChannel i;
    public ReceiveChannel j;
    public ChannelIterator k;
    public int l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public int p;

    /* JADX WARN: Code duplicated, block: B:16:0x003d A[Catch: all -> 0x0025, PHI: r0 r5 r6 r7 r8 r9 r11
  0x003d: PHI (r0v4 int) = (r0v3 int), (r0v5 int) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r5v1 int) = (r5v0 int), (r5v2 int) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r7v1 kotlinx.coroutines.channels.ChannelIterator) = (r7v0 kotlinx.coroutines.channels.ChannelIterator), (r7v2 kotlinx.coroutines.channels.ChannelIterator) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r8v2 kotlinx.coroutines.channels.ReceiveChannel) = (r8v1 kotlinx.coroutines.channels.ReceiveChannel), (r8v3 kotlinx.coroutines.channels.ReceiveChannel) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r9v1 kotlinx.coroutines.channels.SendChannel) = (r9v0 kotlinx.coroutines.channels.SendChannel), (r9v2 kotlinx.coroutines.channels.SendChannel) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r11v2 java.lang.Object) = (r11v0 java.lang.Object), (r11v7 java.lang.Object) binds: [B:15:0x003a, B:24:0x0072] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x0060, B:16:0x003d, B:18:0x0045, B:20:0x004b, B:15:0x003a), top: B:35:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x0060, B:16:0x003d, B:18:0x0045, B:20:0x004b, B:15:0x003a), top: B:35:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x0060, B:16:0x003d, B:18:0x0045, B:20:0x004b, B:15:0x003a), top: B:35:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060 A[Catch: all -> 0x0025, PHI: r0 r5 r6 r7 r8 r9
  0x0060: PHI (r0v5 int) = (r0v4 int), (r0v4 int), (r0v6 int) binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r5v2 int) = (r5v1 int), (r5v1 int), (r5v3 int) binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v3 int) binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r7v2 kotlinx.coroutines.channels.ChannelIterator) = 
  (r7v1 kotlinx.coroutines.channels.ChannelIterator)
  (r7v1 kotlinx.coroutines.channels.ChannelIterator)
  (r7v3 kotlinx.coroutines.channels.ChannelIterator)
 binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r8v3 kotlinx.coroutines.channels.ReceiveChannel) = 
  (r8v2 kotlinx.coroutines.channels.ReceiveChannel)
  (r8v2 kotlinx.coroutines.channels.ReceiveChannel)
  (r8v4 kotlinx.coroutines.channels.ReceiveChannel)
 binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r9v2 kotlinx.coroutines.channels.SendChannel) = 
  (r9v1 kotlinx.coroutines.channels.SendChannel)
  (r9v1 kotlinx.coroutines.channels.SendChannel)
  (r9v3 kotlinx.coroutines.channels.SendChannel)
 binds: [B:19:0x0049, B:21:0x005d, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x0060, B:16:0x003d, B:18:0x0045, B:20:0x004b, B:15:0x003a), top: B:35:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0049 -> B:23:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005d -> B:23:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            r10.o = r11
            int r0 = r10.p
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r10.p = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            if (r0 == 0) goto L79
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L2e
            if (r0 != r3) goto L28
            int r0 = r10.n
            int r5 = r10.m
            int r6 = r10.l
            kotlinx.coroutines.channels.ChannelIterator r7 = r10.k
            kotlinx.coroutines.channels.ReceiveChannel r8 = r10.j
            kotlinx.coroutines.channels.SendChannel r9 = r10.i
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L25
            goto L60
        L25:
            r10 = move-exception
            r2 = r8
            goto L7e
        L28:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r2
        L2e:
            int r0 = r10.n
            int r5 = r10.m
            int r6 = r10.l
            kotlinx.coroutines.channels.ChannelIterator r7 = r10.k
            kotlinx.coroutines.channels.ReceiveChannel r8 = r10.j
            kotlinx.coroutines.channels.SendChannel r9 = r10.i
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L25
        L3d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L25
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L25
            if (r11 == 0) goto L75
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L25
            if (r11 == 0) goto L60
            r10.i = r9     // Catch: java.lang.Throwable -> L25
            r10.j = r8     // Catch: java.lang.Throwable -> L25
            r10.k = r7     // Catch: java.lang.Throwable -> L25
            r10.l = r6     // Catch: java.lang.Throwable -> L25
            r10.m = r5     // Catch: java.lang.Throwable -> L25
            r10.n = r0     // Catch: java.lang.Throwable -> L25
            r10.p = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Object r11 = r9.u(r11, r10)     // Catch: java.lang.Throwable -> L25
            if (r11 != r1) goto L60
            goto L74
        L60:
            r10.i = r9     // Catch: java.lang.Throwable -> L25
            r10.j = r8     // Catch: java.lang.Throwable -> L25
            r10.k = r7     // Catch: java.lang.Throwable -> L25
            r10.l = r6     // Catch: java.lang.Throwable -> L25
            r10.m = r5     // Catch: java.lang.Throwable -> L25
            r10.n = r0     // Catch: java.lang.Throwable -> L25
            r10.p = r4     // Catch: java.lang.Throwable -> L25
            java.lang.Object r11 = r7.a(r10)     // Catch: java.lang.Throwable -> L25
            if (r11 != r1) goto L3d
        L74:
            return r1
        L75:
            r8.i(r2)
            return r9
        L79:
            kotlin.ResultKt.b(r11)
            throw r2     // Catch: java.lang.Throwable -> L7d
        L7d:
            r10 = move-exception
        L7e:
            throw r10     // Catch: java.lang.Throwable -> L7f
        L7f:
            r11 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.a(r2, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
