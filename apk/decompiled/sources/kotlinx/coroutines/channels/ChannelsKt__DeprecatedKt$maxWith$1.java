package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {450, 452}, m = "maxWith", v = 1)
final class ChannelsKt__DeprecatedKt$maxWith$1<E> extends ContinuationImpl {
    public Comparator i;
    public ReceiveChannel j;
    public ChannelIterator k;
    public Object l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public int p;

    /* JADX WARN: Code duplicated, block: B:21:0x004e A[PHI: r0 r4 r6 r7 r8 r11
  0x004e: PHI (r0v4 int) = (r0v3 int), (r0v6 int) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r6v2 kotlinx.coroutines.channels.ChannelIterator) = (r6v1 kotlinx.coroutines.channels.ChannelIterator), (r6v4 kotlinx.coroutines.channels.ChannelIterator) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r7v3 kotlinx.coroutines.channels.ReceiveChannel) = (r7v1 kotlinx.coroutines.channels.ReceiveChannel), (r7v5 kotlinx.coroutines.channels.ReceiveChannel) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r8v1 java.util.Comparator) = (r8v0 java.util.Comparator), (r8v3 java.util.Comparator) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r11v5 java.lang.Object) = (r11v4 java.lang.Object), (r11v10 java.lang.Object) binds: [B:20:0x004b, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #2 {all -> 0x0025, blocks: (B:8:0x0021, B:25:0x0064, B:27:0x006c, B:22:0x004f), top: B:45:0x0021 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0061 -> B:25:0x0064). Please report as a decompilation issue!!! */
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
            if (r0 == 0) goto L7e
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L2e
            if (r0 != r3) goto L28
            int r0 = r10.n
            int r4 = r10.m
            java.lang.Object r5 = r10.l
            kotlinx.coroutines.channels.ChannelIterator r6 = r10.k
            kotlinx.coroutines.channels.ReceiveChannel r7 = r10.j
            java.util.Comparator r8 = r10.i
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L25
            goto L64
        L25:
            r10 = move-exception
            r2 = r7
            goto L83
        L28:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r2
        L2e:
            int r0 = r10.n
            int r4 = r10.m
            kotlinx.coroutines.channels.ChannelIterator r5 = r10.k
            kotlinx.coroutines.channels.ReceiveChannel r6 = r10.j
            java.util.Comparator r7 = r10.i
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L7b
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L7b
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L7b
            if (r11 != 0) goto L47
            r6.i(r2)
            return r2
        L47:
            java.lang.Object r11 = r5.next()     // Catch: java.lang.Throwable -> L7b
            r8 = r7
            r7 = r6
            r6 = r5
        L4e:
            r5 = r11
        L4f:
            r10.i = r8     // Catch: java.lang.Throwable -> L25
            r10.j = r7     // Catch: java.lang.Throwable -> L25
            r10.k = r6     // Catch: java.lang.Throwable -> L25
            r10.l = r5     // Catch: java.lang.Throwable -> L25
            r10.m = r4     // Catch: java.lang.Throwable -> L25
            r10.n = r0     // Catch: java.lang.Throwable -> L25
            r10.p = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Object r11 = r6.a(r10)     // Catch: java.lang.Throwable -> L25
            if (r11 != r1) goto L64
            return r1
        L64:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L25
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L25
            if (r11 == 0) goto L77
            java.lang.Object r11 = r6.next()     // Catch: java.lang.Throwable -> L25
            int r9 = r8.compare(r5, r11)     // Catch: java.lang.Throwable -> L25
            if (r9 >= 0) goto L4f
            goto L4e
        L77:
            r7.i(r2)
            return r5
        L7b:
            r10 = move-exception
            r2 = r6
            goto L83
        L7e:
            kotlin.ResultKt.b(r11)
            throw r2     // Catch: java.lang.Throwable -> L82
        L82:
            r10 = move-exception
        L83:
            throw r10     // Catch: java.lang.Throwable -> L84
        L84:
            r11 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.a(r2, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
