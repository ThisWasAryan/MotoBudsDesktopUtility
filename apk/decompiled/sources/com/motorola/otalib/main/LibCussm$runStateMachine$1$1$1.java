package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.LibCussm$runStateMachine$1$1$1", f = "LibCussm.kt", l = {133, 135}, m = "invokeSuspend", v = 1)
final class LibCussm$runStateMachine$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ LibCussm k;
    public final /* synthetic */ String l;
    public final /* synthetic */ CheckRequestObj m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibCussm$runStateMachine$1$1$1(LibCussm libCussm, String str, CheckRequestObj checkRequestObj, Continuation continuation) {
        super(2, continuation);
        this.k = libCussm;
        this.l = str;
        this.m = checkRequestObj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibCussm$runStateMachine$1$1$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibCussm$runStateMachine$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r6.b(r5.m, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r5.j
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            kotlin.ResultKt.b(r6)
            goto L52
        L10:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            r5 = 0
            return r5
        L17:
            kotlin.ResultKt.b(r6)
            goto L2a
        L1b:
            kotlin.ResultKt.b(r6)
            r5.j = r3
            r3 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.b(r3, r5)
            if (r6 != r0) goto L2a
            goto L51
        L2a:
            kotlinx.serialization.json.Json r6 = com.motorola.otalib.main.LibCussm.q
            java.lang.String r6 = r5.l
            java.lang.String r1 = "Service control cancel triggered chained check for "
            java.lang.String r6 = r1.concat(r6)
            java.lang.String r1 = "LibCusSM"
            java.lang.String r1 = com.motorola.otalib.cdsservice.utils.OTALogger.b(r1)
            com.motorola.otalib.platform.OTALogger.d(r1, r6)
            com.motorola.otalib.main.LibCussm r6 = r5.k
            kotlin.Lazy r6 = r6.p
            java.lang.Object r6 = r6.getValue()
            com.motorola.otalib.main.checkUpdate.CheckUpdateHandler r6 = (com.motorola.otalib.main.checkUpdate.CheckUpdateHandler) r6
            r5.j = r2
            com.motorola.otalib.main.checkUpdate.CheckRequestObj r1 = r5.m
            java.lang.Object r5 = r6.b(r1, r5)
            if (r5 != r0) goto L52
        L51:
            return r0
        L52:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.main.LibCussm$runStateMachine$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
