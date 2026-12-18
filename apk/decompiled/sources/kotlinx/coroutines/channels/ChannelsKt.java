package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.ExceptionsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt", "kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt"}, k = 4, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ChannelsKt {
    public static final void a(ReceiveChannel receiveChannel, Throwable th) {
        CancellationException cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionA == null) {
            cancellationExceptionA = ExceptionsKt.a("Channel was consumed, consumer had failed", th);
        }
        receiveChannel.i(cancellationExceptionA);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #2 {all -> 0x009e, blocks: (B:25:0x0063, B:29:0x007d, B:31:0x0085, B:24:0x005c), top: B:45:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(kotlinx.coroutines.channels.ReceiveChannel r10, kotlinx.coroutines.channels.SendChannel r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            boolean r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            if (r0 == 0) goto L13
            r0 = r12
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.o
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.p
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L59
            if (r2 == r4) goto L46
            if (r2 != r3) goto L40
            int r10 = r0.n
            int r11 = r0.m
            int r2 = r0.l
            kotlinx.coroutines.channels.ChannelIterator r6 = r0.k
            kotlinx.coroutines.channels.ReceiveChannel r7 = r0.j
            kotlinx.coroutines.channels.SendChannel r8 = r0.i
            kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L3d
            r12 = r7
            r7 = r10
            r10 = r12
        L39:
            r12 = r6
            r6 = r11
            r11 = r8
            goto L63
        L3d:
            r10 = move-exception
            goto La6
        L40:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r5
        L46:
            int r10 = r0.n
            int r11 = r0.m
            int r2 = r0.l
            kotlinx.coroutines.channels.ChannelIterator r6 = r0.k
            kotlinx.coroutines.channels.ReceiveChannel r7 = r0.j
            kotlinx.coroutines.channels.SendChannel r8 = r0.i
            kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L3d
            r9 = r7
            r7 = r10
            r10 = r9
            goto L7d
        L59:
            kotlin.ResultKt.b(r12)
            kotlinx.coroutines.channels.ChannelIterator r12 = r10.iterator()     // Catch: java.lang.Throwable -> L9e
            r2 = 0
            r6 = r2
            r7 = r6
        L63:
            r0.i = r11     // Catch: java.lang.Throwable -> L9e
            r0.j = r10     // Catch: java.lang.Throwable -> L9e
            r0.k = r12     // Catch: java.lang.Throwable -> L9e
            r0.l = r2     // Catch: java.lang.Throwable -> L9e
            r0.m = r6     // Catch: java.lang.Throwable -> L9e
            r0.n = r7     // Catch: java.lang.Throwable -> L9e
            r0.p = r4     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r8 = r12.a(r0)     // Catch: java.lang.Throwable -> L9e
            if (r8 != r1) goto L78
            goto L9d
        L78:
            r9 = r8
            r8 = r11
            r11 = r6
            r6 = r12
            r12 = r9
        L7d:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L9e
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L9e
            if (r12 == 0) goto La2
            java.lang.Object r12 = r6.next()     // Catch: java.lang.Throwable -> L9e
            r0.i = r8     // Catch: java.lang.Throwable -> L9e
            r0.j = r10     // Catch: java.lang.Throwable -> L9e
            r0.k = r6     // Catch: java.lang.Throwable -> L9e
            r0.l = r2     // Catch: java.lang.Throwable -> L9e
            r0.m = r11     // Catch: java.lang.Throwable -> L9e
            r0.n = r7     // Catch: java.lang.Throwable -> L9e
            r0.p = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r12 = r8.u(r12, r0)     // Catch: java.lang.Throwable -> L9e
            if (r12 != r1) goto L39
        L9d:
            return r1
        L9e:
            r11 = move-exception
            r7 = r10
            r10 = r11
            goto La6
        La2:
            r10.i(r5)
            return r8
        La6:
            throw r10     // Catch: java.lang.Throwable -> La7
        La7:
            r11 = move-exception
            a(r7, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt.b(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
