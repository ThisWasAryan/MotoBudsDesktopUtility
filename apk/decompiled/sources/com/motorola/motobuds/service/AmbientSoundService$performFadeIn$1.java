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
@DebugMetadata(c = "com.motorola.motobuds.service.AmbientSoundService$performFadeIn$1", f = "AmbientSoundService.kt", l = {355}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class AmbientSoundService$performFadeIn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public long l;
    public int m;
    public final /* synthetic */ AmbientSoundService n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmbientSoundService$performFadeIn$1(AmbientSoundService ambientSoundService, Continuation continuation) {
        super(2, continuation);
        this.n = ambientSoundService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AmbientSoundService$performFadeIn$1(this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AmbientSoundService$performFadeIn$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:10:0x0032->B:12:0x0038, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:15:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0067 -> B:16:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x006c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r10.m
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L13
            int r1 = r10.k
            long r3 = r10.l
            int r5 = r10.j
            kotlin.ResultKt.b(r11)
            goto L6a
        L13:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            r10 = 0
            return r10
        L1a:
            kotlin.ResultKt.b(r11)
            r11 = 10
            r3 = 50
            r5 = r11
            r1 = r2
        L23:
            float r11 = (float) r1
            float r6 = (float) r5
            float r11 = r11 / r6
            com.motorola.motobuds.service.AmbientSoundService r6 = r10.n
            java.util.concurrent.ConcurrentHashMap r7 = r6.u
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L32:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L5b
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getValue()
            com.motorola.motobuds.service.AmbientSoundService$LoopingMediaPlayer r8 = (com.motorola.motobuds.service.AmbientSoundService.LoopingMediaPlayer) r8
            kotlinx.coroutines.flow.MutableStateFlow r9 = r6.z
            java.lang.Object r9 = r9.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r9 = r9 * r11
            r8.b(r9, r9)
            goto L32
        L5b:
            r10.j = r5
            r10.l = r3
            r10.k = r1
            r10.m = r2
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.b(r3, r10)
            if (r11 != r0) goto L6a
            return r0
        L6a:
            if (r1 == r5) goto L6f
            int r1 = r1 + 1
            goto L23
        L6f:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.service.AmbientSoundService$performFadeIn$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
