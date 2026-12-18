package com.motorola.motobuds;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.event.CompanionDeviceEventBus;
import com.motorola.motobuds.moto.ai.MotoAiEventController;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2", f = "MotoBudBindCompanionService.kt", l = {691}, m = "invokeSuspend", v = 2)
final class MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudBindCompanionService k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2(MotoBudBindCompanionService motoBudBindCompanionService, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudBindCompanionService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        SharedFlowImpl sharedFlowImpl = CompanionDeviceEventBus.b;
        final MotoBudBindCompanionService motoBudBindCompanionService = this.k;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                String str = (String) obj2;
                if (str != null && !StringsKt.B(str)) {
                    boolean z = Logger.a;
                    Log.i(Logger.Companion.a(), "Received the register from moto ai gesture settings: ");
                    MotoBudBindCompanionService motoBudBindCompanionService2 = motoBudBindCompanionService;
                    MotoAiEventController motoAiEventController = motoBudBindCompanionService2.t;
                    if (motoAiEventController == null) {
                        Intrinsics.f("motoAiEventController");
                        throw null;
                    }
                    Context applicationContext = motoBudBindCompanionService2.getApplicationContext();
                    applicationContext.getClass();
                    motoAiEventController.e(applicationContext);
                }
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlowImpl.b(flowCollector, this);
        return coroutineSingletons;
    }
}
