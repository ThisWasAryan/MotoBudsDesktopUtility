package com.motorola.motobuds.service;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.service.AmbientSoundService$startTimerCountdown$1", f = "AmbientSoundService.kt", l = {381}, m = "invokeSuspend", v = 2)
final class AmbientSoundService$startTimerCountdown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AmbientSoundService k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmbientSoundService$startTimerCountdown$1(AmbientSoundService ambientSoundService, Continuation continuation) {
        super(2, continuation);
        this.k = ambientSoundService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AmbientSoundService$startTimerCountdown$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AmbientSoundService$startTimerCountdown$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x005d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            com.motorola.motobuds.service.AmbientSoundService r0 = r11.k
            kotlinx.coroutines.flow.MutableStateFlow r1 = r0.H
            kotlinx.coroutines.flow.MutableStateFlow r2 = r0.D
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r4 = r11.j
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L1a
            if (r4 != r6) goto L14
            kotlin.ResultKt.b(r12)
            goto L38
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r5
        L1a:
            kotlin.ResultKt.b(r12)
        L1d:
            java.lang.Object r12 = r2.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            r9 = 0
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 <= 0) goto Lb6
            r11.j = r6
            r7 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.b(r7, r11)
            if (r12 != r3) goto L38
            return r3
        L38:
            java.lang.Object r12 = r2.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            r9 = -1
            long r7 = r7 + r9
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r7)
            r2.setValue(r12)
            java.lang.Object r12 = r2.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            r9 = 30
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 > 0) goto L85
            java.lang.Object r12 = r1.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L85
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r1.setValue(r12)
            kotlinx.coroutines.Job r12 = r0.l
            if (r12 == 0) goto L77
            kotlinx.coroutines.JobSupport r12 = (kotlinx.coroutines.JobSupport) r12
            r12.i(r5)
        L77:
            kotlinx.coroutines.internal.ContextScope r12 = r0.j
            com.motorola.motobuds.service.AmbientSoundService$performFadeOut$1 r4 = new com.motorola.motobuds.service.AmbientSoundService$performFadeOut$1
            r4.<init>(r0, r5)
            r7 = 3
            kotlinx.coroutines.Job r12 = kotlinx.coroutines.BuildersKt.c(r12, r5, r5, r4, r7)
            r0.l = r12
        L85:
            kotlinx.coroutines.flow.MutableStateFlow r12 = r0.B
            java.lang.Object r4 = r2.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            double r7 = r4.doubleValue()
            r9 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r7 = r7 / r9
            int r4 = kotlin.math.MathKt.a(r7)
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r4)
            r12.setValue(r7)
            java.lang.String r12 = "notification"
            java.lang.Object r12 = r0.getSystemService(r12)
            r12.getClass()
            android.app.NotificationManager r12 = (android.app.NotificationManager) r12
            r4 = 2026(0x7ea, float:2.839E-42)
            android.app.Notification r7 = r0.b()
            r12.notify(r4, r7)
            goto L1d
        Lb6:
            r0.f()
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.service.AmbientSoundService$startTimerCountdown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
