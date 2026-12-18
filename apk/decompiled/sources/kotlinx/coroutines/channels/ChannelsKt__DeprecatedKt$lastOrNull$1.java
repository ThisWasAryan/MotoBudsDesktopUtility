package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {153, 156}, m = "lastOrNull", v = 1)
final class ChannelsKt__DeprecatedKt$lastOrNull$1<E> extends ContinuationImpl {
    public ReceiveChannel i;
    public ChannelIterator j;
    public Object k;
    public int l;
    public int m;
    public /* synthetic */ Object n;
    public int o;

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0065 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {all -> 0x0023, blocks: (B:8:0x001f, B:24:0x005d, B:26:0x0065, B:21:0x004a), top: B:39:0x001f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005a -> B:24:0x005d). Please report as a decompilation issue!!! */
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
            r8.n = r9
            int r0 = r8.o
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r8.o = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            if (r0 == 0) goto L71
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L2c
            if (r0 != r3) goto L26
            int r0 = r8.m
            int r4 = r8.l
            java.lang.Object r5 = r8.k
            kotlinx.coroutines.channels.ChannelIterator r6 = r8.j
            kotlinx.coroutines.channels.ReceiveChannel r7 = r8.i
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L23
            goto L5d
        L23:
            r8 = move-exception
            r2 = r7
            goto L76
        L26:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L2c:
            int r0 = r8.m
            int r4 = r8.l
            kotlinx.coroutines.channels.ChannelIterator r5 = r8.j
            kotlinx.coroutines.channels.ReceiveChannel r6 = r8.i
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L6e
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L6e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L6e
            if (r9 != 0) goto L43
            r6.i(r2)
            return r2
        L43:
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L6e
            r7 = r6
            r6 = r5
            r5 = r9
        L4a:
            r8.i = r7     // Catch: java.lang.Throwable -> L23
            r8.j = r6     // Catch: java.lang.Throwable -> L23
            r8.k = r5     // Catch: java.lang.Throwable -> L23
            r8.l = r4     // Catch: java.lang.Throwable -> L23
            r8.m = r0     // Catch: java.lang.Throwable -> L23
            r8.o = r3     // Catch: java.lang.Throwable -> L23
            java.lang.Object r9 = r6.a(r8)     // Catch: java.lang.Throwable -> L23
            if (r9 != r1) goto L5d
            return r1
        L5d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L23
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L23
            if (r9 == 0) goto L6a
            java.lang.Object r5 = r6.next()     // Catch: java.lang.Throwable -> L23
            goto L4a
        L6a:
            r7.i(r2)
            return r5
        L6e:
            r8 = move-exception
            r2 = r6
            goto L76
        L71:
            kotlin.ResultKt.b(r9)
            throw r2     // Catch: java.lang.Throwable -> L75
        L75:
            r8 = move-exception
        L76:
            throw r8     // Catch: java.lang.Throwable -> L77
        L77:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.a(r2, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
