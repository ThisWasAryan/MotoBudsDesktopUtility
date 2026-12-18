package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", l = {102, 104, 105}, m = "fixedDelayTicker", v = 1)
final class TickerChannelsKt$fixedDelayTicker$1 extends ContinuationImpl {
    public SendChannel i;
    public /* synthetic */ Object j;
    public int k;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(0, r8) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0068 -> B:12:0x0030). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            r8.j = r9
            int r9 = r8.k
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r9 | r0
            r8.k = r9
            r1 = r9 & r0
            if (r1 == 0) goto L11
            int r9 = r9 - r0
            r8.k = r9
            goto L17
        L11:
            kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1 r9 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1
            r9.<init>(r8)
            r8 = r9
        L17:
            java.lang.Object r9 = r8.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.k
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L44
            if (r1 == r7) goto L3e
            if (r1 == r6) goto L38
            if (r1 != r5) goto L32
            kotlinx.coroutines.channels.SendChannel r1 = r8.i
            kotlin.ResultKt.b(r9)
        L30:
            r2 = r1
            goto L52
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L38:
            kotlinx.coroutines.channels.SendChannel r1 = r8.i
            kotlin.ResultKt.b(r9)
            goto L60
        L3e:
            kotlinx.coroutines.channels.SendChannel r2 = r8.i
            kotlin.ResultKt.b(r9)
            goto L52
        L44:
            kotlin.ResultKt.b(r9)
            r8.i = r2
            r8.k = r7
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r3, r8)
            if (r9 != r0) goto L52
            goto L6a
        L52:
            r8.i = r2
            r8.k = r6
            kotlin.Unit r9 = kotlin.Unit.a
            java.lang.Object r9 = r2.u(r9, r8)
            if (r9 != r0) goto L5f
            goto L6a
        L5f:
            r1 = r2
        L60:
            r8.i = r1
            r8.k = r5
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r3, r8)
            if (r9 != r0) goto L30
        L6a:
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
