package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/SharingCommand;", "count", ""}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {175, 177, 179, 180, 182}, m = "invokeSuspend", v = 1)
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ FlowCollector k;
    public /* synthetic */ int l;
    public final /* synthetic */ StartedWhileSubscribed m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(StartedWhileSubscribed startedWhileSubscribed, Continuation continuation) {
        super(3, continuation);
        this.m = startedWhileSubscribed;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.m, (Continuation) obj3);
        startedWhileSubscribed$command$1.k = (FlowCollector) obj;
        startedWhileSubscribed$command$1.l = iIntValue;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlinx.coroutines.flow.FlowCollector r0 = r10.k
            int r1 = r10.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r10.j
            r4 = 0
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r3 == 0) goto L31
            if (r3 == r9) goto L2d
            if (r3 == r8) goto L29
            if (r3 == r7) goto L25
            if (r3 == r6) goto L21
            if (r3 != r5) goto L1b
            goto L2d
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r4
        L21:
            kotlin.ResultKt.b(r11)
            goto L75
        L25:
            kotlin.ResultKt.b(r11)
            goto L63
        L29:
            kotlin.ResultKt.b(r11)
            goto L54
        L2d:
            kotlin.ResultKt.b(r11)
            goto L84
        L31:
            kotlin.ResultKt.b(r11)
            if (r1 <= 0) goto L45
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.f
            r10.k = r4
            r10.l = r1
            r10.j = r9
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L84
            goto L83
        L45:
            r10.k = r0
            r10.l = r1
            r10.j = r8
            r8 = 0
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.b(r8, r10)
            if (r11 != r2) goto L54
            goto L83
        L54:
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.g
            r10.k = r0
            r10.l = r1
            r10.j = r7
            java.lang.Object r11 = r0.emit(r11, r10)
            if (r11 != r2) goto L63
            goto L83
        L63:
            r10.k = r0
            r10.l = r1
            r10.j = r6
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.b(r6, r10)
            if (r11 != r2) goto L75
            goto L83
        L75:
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.h
            r10.k = r4
            r10.l = r1
            r10.j = r5
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L84
        L83:
            return r2
        L84:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
