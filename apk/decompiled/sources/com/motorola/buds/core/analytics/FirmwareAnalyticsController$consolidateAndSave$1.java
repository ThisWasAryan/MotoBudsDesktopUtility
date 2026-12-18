package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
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
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController$consolidateAndSave$1", f = "FirmwareAnalyticsController.kt", l = {205, 213, 215, 216}, m = "invokeSuspend", v = 2)
final class FirmwareAnalyticsController$consolidateAndSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public List j;
    public int k;
    public final /* synthetic */ FirmwareAnalyticsController l;
    public final /* synthetic */ String m;
    public final /* synthetic */ FirmwareAnalyticsController.CheckpointSession n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$consolidateAndSave$1(FirmwareAnalyticsController.CheckpointSession checkpointSession, FirmwareAnalyticsController firmwareAnalyticsController, String str, Continuation continuation) {
        super(2, continuation);
        this.l = firmwareAnalyticsController;
        this.m = str;
        this.n = checkpointSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareAnalyticsController$consolidateAndSave$1(this.n, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareAnalyticsController$consolidateAndSave$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0 A[Catch: all -> 0x002a, CancellationException -> 0x0102, TryCatch #2 {CancellationException -> 0x0102, all -> 0x002a, blocks: (B:8:0x0025, B:39:0x00e0, B:14:0x0033, B:33:0x00c0, B:17:0x003a, B:30:0x00a4, B:26:0x005a), top: B:45:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
    
        if (r0 == r6) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.analytics.FirmwareAnalyticsController$consolidateAndSave$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
