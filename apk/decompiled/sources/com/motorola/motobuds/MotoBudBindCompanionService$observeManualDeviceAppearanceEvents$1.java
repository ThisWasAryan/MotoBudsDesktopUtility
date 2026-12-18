package com.motorola.motobuds;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.event.CompanionDeviceEventBus;
import defpackage.e3;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1", f = "MotoBudBindCompanionService.kt", l = {682}, m = "invokeSuspend", v = 2)
final class MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudBindCompanionService k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1(MotoBudBindCompanionService motoBudBindCompanionService, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudBindCompanionService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        MutableStateFlow mutableStateFlow = CompanionDeviceEventBus.a;
        final MotoBudBindCompanionService motoBudBindCompanionService = this.k;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                String str = (String) obj2;
                boolean z = Logger.a;
                e3.z("Manual device appearance received: ", str, Logger.Companion.a());
                if (str != null && !StringsKt.B(str)) {
                    MotoBudBindCompanionService motoBudBindCompanionService2 = motoBudBindCompanionService;
                    motoBudBindCompanionService2.b(motoBudBindCompanionService2.e().b(str));
                }
                return Unit.a;
            }
        };
        this.j = 1;
        mutableStateFlow.b(flowCollector, this);
        return coroutineSingletons;
    }
}
