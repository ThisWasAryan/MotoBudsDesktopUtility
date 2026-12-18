package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", l = {80, 84, 90, 92}, m = "fixedPeriodTicker", v = 1)
final class TickerChannelsKt$fixedPeriodTicker$1 extends ContinuationImpl {
    public long i;
    public long j;
    public SendChannel k;
    public /* synthetic */ Object l;
    public int m;

    /* JADX WARN: Code duplicated, block: B:23:0x006b A[PHI: r5 r7 r12
  0x006b: PHI (r5v1 long) = (r5v0 long), (r5v2 long), (r5v2 long), (r5v3 long) binds: [B:40:0x006b, B:37:0x00b8, B:22:0x006a, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r7v3 long) = (r7v2 long), (r7v5 long), (r7v10 long), (r7v11 long) binds: [B:40:0x006b, B:37:0x00b8, B:22:0x006a, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r12v2 kotlinx.coroutines.channels.SendChannel) = 
  (r12v1 kotlinx.coroutines.channels.SendChannel)
  (r12v3 kotlinx.coroutines.channels.SendChannel)
  (r12v3 kotlinx.coroutines.channels.SendChannel)
  (r12v4 kotlinx.coroutines.channels.SendChannel)
 binds: [B:40:0x006b, B:37:0x00b8, B:22:0x006a, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[PHI: r5 r7 r12
  0x007d: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:24:0x007a, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r7v5 long) = (r7v4 long), (r7v12 long) binds: [B:24:0x007a, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r12v3 kotlinx.coroutines.channels.SendChannel) = (r12v2 kotlinx.coroutines.channels.SendChannel), (r12v5 kotlinx.coroutines.channels.SendChannel) binds: [B:24:0x007a, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b8 -> B:23:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r0.l = r1
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 | r2
            r0.m = r1
            r3 = 0
            long r5 = kotlinx.coroutines.EventLoop_commonKt.a(r3)
            int r1 = r0.m
            r7 = r1 & r2
            if (r7 == 0) goto L1d
            int r1 = r1 - r2
            r0.m = r1
            goto L23
        L1d:
            kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1 r1 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1
            r1.<init>(r0)
            r0 = r1
        L23:
            java.lang.Object r1 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r7 = r0.m
            r8 = 0
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r7 == 0) goto L54
            if (r7 == r12) goto L4c
            if (r7 == r11) goto L42
            if (r7 == r10) goto L3f
            if (r7 != r9) goto L39
            goto L3f
        L39:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r8
        L3f:
            long r5 = r0.j
            goto L4c
        L42:
            long r5 = r0.j
            long r7 = r0.i
            kotlinx.coroutines.channels.SendChannel r12 = r0.k
            kotlin.ResultKt.b(r1)
            goto L7d
        L4c:
            long r7 = r0.i
            kotlinx.coroutines.channels.SendChannel r12 = r0.k
            kotlin.ResultKt.b(r1)
            goto L6b
        L54:
            kotlin.ResultKt.b(r1)
            long r13 = java.lang.System.nanoTime()
            long r13 = r13 + r5
            r0.k = r8
            r0.i = r13
            r0.m = r12
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.b(r3, r0)
            if (r1 != r2) goto L69
            goto Lba
        L69:
            r12 = r8
        L6a:
            r7 = r13
        L6b:
            long r7 = r7 + r5
            r0.k = r12
            r0.i = r7
            r0.j = r5
            r0.m = r11
            kotlin.Unit r1 = kotlin.Unit.a
            java.lang.Object r1 = r12.u(r1, r0)
            if (r1 != r2) goto L7d
            goto Lba
        L7d:
            long r13 = java.lang.System.nanoTime()
            long r15 = r7 - r13
            int r1 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r1 >= 0) goto L88
            r15 = r3
        L88:
            int r1 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            r17 = 1000000(0xf4240, double:4.940656E-318)
            if (r1 != 0) goto Laa
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto Laa
            long r7 = r13 - r7
            long r7 = r7 % r5
            long r7 = r5 - r7
            long r13 = r13 + r7
            long r7 = r7 / r17
            r0.k = r12
            r0.i = r13
            r0.j = r5
            r0.m = r10
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.b(r7, r0)
            if (r1 != r2) goto L6a
            goto Lba
        Laa:
            long r13 = r15 / r17
            r0.k = r12
            r0.i = r7
            r0.j = r5
            r0.m = r9
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.b(r13, r0)
            if (r1 != r2) goto L6b
        Lba:
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
