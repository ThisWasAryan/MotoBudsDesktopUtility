package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CheckpointConfigResult;
import com.motorola.budslib.kmp.utils.CommonFlow;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController$observeCheckpointEvents$1", f = "FirmwareAnalyticsController.kt", l = {92}, m = "invokeSuspend", v = 2)
final class FirmwareAnalyticsController$observeCheckpointEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareAnalyticsController.CheckpointSession k;
    public final /* synthetic */ FirmwareAnalyticsController l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$observeCheckpointEvents$1(FirmwareAnalyticsController.CheckpointSession checkpointSession, FirmwareAnalyticsController firmwareAnalyticsController, String str, Continuation continuation) {
        super(2, continuation);
        this.k = checkpointSession;
        this.l = firmwareAnalyticsController;
        this.m = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareAnalyticsController$observeCheckpointEvents$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareAnalyticsController$observeCheckpointEvents$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final FirmwareAnalyticsController.CheckpointSession checkpointSession = this.k;
            CommonFlow commonFlowB = checkpointSession.b.b(checkpointSession.a);
            final FirmwareAnalyticsController firmwareAnalyticsController = this.l;
            final String str = this.m;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.buds.core.analytics.FirmwareAnalyticsController$observeCheckpointEvents$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objC = FirmwareAnalyticsController.c(firmwareAnalyticsController, str, checkpointSession, (CheckpointConfigResult) obj2, continuation);
                    return objC == CoroutineSingletons.f ? objC : Unit.a;
                }
            };
            this.j = 1;
            if (commonFlowB.f.b(flowCollector, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
