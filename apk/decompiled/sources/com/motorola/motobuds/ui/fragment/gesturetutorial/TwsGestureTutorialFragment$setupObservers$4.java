package com.motorola.motobuds.ui.fragment.gesturetutorial;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import com.motorola.motobuds.viewmodel.UserAction;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$setupObservers$4", f = "TwsGestureTutorialFragment.kt", l = {246}, m = "invokeSuspend", v = 2)
final class TwsGestureTutorialFragment$setupObservers$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ TwsGestureTutorialFragment k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwsGestureTutorialFragment$setupObservers$4(TwsGestureTutorialFragment twsGestureTutorialFragment, String str, Continuation continuation) {
        super(2, continuation);
        this.k = twsGestureTutorialFragment;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TwsGestureTutorialFragment$setupObservers$4(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((TwsGestureTutorialFragment$setupObservers$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        String str = TwsGestureTutorialFragment.v0;
        final TwsGestureTutorialFragment twsGestureTutorialFragment = this.k;
        SharedFlowImpl sharedFlowImpl = twsGestureTutorialFragment.u0().k1;
        final String str2 = this.l;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$setupObservers$4.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                UserAction userAction;
                int iIntValue = ((Number) obj2).intValue();
                if (iIntValue == -1) {
                    userAction = UserAction.GestureFailed.a;
                } else if (iIntValue == 0) {
                    userAction = UserAction.SingleTapGesture.a;
                } else if (iIntValue != 1) {
                    userAction = iIntValue != 3 ? null : UserAction.LongPressGesture.a;
                } else {
                    userAction = UserAction.DoubleTapGesture.a;
                }
                if (userAction != null) {
                    TwsGestureTutorialFragment twsGestureTutorialFragment2 = twsGestureTutorialFragment;
                    GestureTutorialsViewModel gestureTutorialsViewModel = twsGestureTutorialFragment2.r0;
                    if (gestureTutorialsViewModel == null) {
                        Intrinsics.f("mViewModel");
                        throw null;
                    }
                    String address = twsGestureTutorialFragment2.u0().B().getAddress();
                    address.getClass();
                    gestureTutorialsViewModel.p(userAction, address, str2);
                }
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlowImpl.getClass();
        SharedFlowImpl.n(sharedFlowImpl, flowCollector, this);
        return coroutineSingletons;
    }
}
