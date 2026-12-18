package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager$updateUserConsent$1", f = "MetricsManager.kt", l = {123, 128}, m = "invokeSuspend", v = 2)
final class MetricsManager$updateUserConsent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MetricsManager k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$updateUserConsent$1(MetricsManager metricsManager, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = metricsManager;
        this.l = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsManager$updateUserConsent$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsManager$updateUserConsent$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r0.e(r7, r8) == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            com.motorola.buds.core.metrics.MetricsManager r0 = r8.k
            com.motorola.buds.core.prefs.MetricsPreferences r0 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r8.j
            kotlin.Unit r3 = kotlin.Unit.a
            java.lang.String r4 = "MetricsManager"
            r5 = 2
            r6 = 1
            boolean r7 = r8.l
            if (r2 == 0) goto L25
            if (r2 == r6) goto L21
            if (r2 != r5) goto L1a
            kotlin.ResultKt.b(r9)
            goto L5b
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            r8 = 0
            return r8
        L21:
            kotlin.ResultKt.b(r9)
            goto L33
        L25:
            kotlin.ResultKt.b(r9)
            r8.j = r6
            com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1 r9 = r0.b
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.o(r9, r8)
            if (r9 != r1) goto L33
            goto L5a
        L33:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != r7) goto L52
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "updateUserConsent: State is already "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r9 = ". Skipping redundant write."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.motorola.budslib.kmp.BudsLogger.a(r4, r8)
            return r3
        L52:
            r8.j = r5
            java.lang.Object r8 = r0.e(r7, r8)
            if (r8 != r1) goto L5b
        L5a:
            return r1
        L5b:
            com.motorola.metrics.MetricsApi$Companion r8 = com.motorola.metrics.MetricsApi.INSTANCE
            com.motorola.metrics.MetricsApi r8 = r8.getInstance()
            android.content.Context r9 = com.motorola.buds.core.utils.PlatformContextHolder.a()
            r8.changeUserConsent(r9, r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Successfully updated User Consent to: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            com.motorola.budslib.kmp.BudsLogger.a(r4, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.metrics.MetricsManager$updateUserConsent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
