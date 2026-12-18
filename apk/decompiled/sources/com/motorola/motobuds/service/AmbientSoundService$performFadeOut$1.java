package com.motorola.motobuds.service;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.service.AmbientSoundService$performFadeOut$1", f = "AmbientSoundService.kt", l = {371}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class AmbientSoundService$performFadeOut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public long l;
    public int m;
    public final /* synthetic */ AmbientSoundService n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmbientSoundService$performFadeOut$1(AmbientSoundService ambientSoundService, Continuation continuation) {
        super(2, continuation);
        this.n = ambientSoundService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AmbientSoundService$performFadeOut$1(this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AmbientSoundService$performFadeOut$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b A[LOOP:0: B:11:0x0035->B:13:0x003b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x006c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006a -> B:17:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r11.m
            r2 = -1
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L14
            int r1 = r11.k
            long r4 = r11.l
            int r6 = r11.j
            kotlin.ResultKt.b(r12)
            goto L6d
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L1b:
            kotlin.ResultKt.b(r12)
            r12 = 60
            r4 = 500(0x1f4, double:2.47E-321)
            r1 = r12
            r6 = r1
        L24:
            if (r2 >= r1) goto L6f
            float r12 = (float) r1
            float r7 = (float) r6
            float r12 = r12 / r7
            com.motorola.motobuds.service.AmbientSoundService r7 = r11.n
            java.util.concurrent.ConcurrentHashMap r8 = r7.u
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L35:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L5e
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r9.getValue()
            com.motorola.motobuds.service.AmbientSoundService$LoopingMediaPlayer r9 = (com.motorola.motobuds.service.AmbientSoundService.LoopingMediaPlayer) r9
            kotlinx.coroutines.flow.MutableStateFlow r10 = r7.z
            java.lang.Object r10 = r10.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r10 = r10 * r12
            r9.b(r10, r10)
            goto L35
        L5e:
            r11.j = r6
            r11.l = r4
            r11.k = r1
            r11.m = r3
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.b(r4, r11)
            if (r12 != r0) goto L6d
            return r0
        L6d:
            int r1 = r1 + r2
            goto L24
        L6f:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.service.AmbientSoundService$performFadeOut$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
