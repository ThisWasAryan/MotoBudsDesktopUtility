package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.databinding.FragmentGestureControlsBinding;
import com.motorola.motobuds.layouts.CustomSwitchCardView;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$onCreateView$5", f = "GestureControlsFragment.kt", l = {443}, m = "invokeSuspend", v = 2)
final class GestureControlsFragment$onCreateView$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureControlsFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$onCreateView$5(GestureControlsFragment gestureControlsFragment, Continuation continuation) {
        super(2, continuation);
        this.k = gestureControlsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$onCreateView$5(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((GestureControlsFragment$onCreateView$5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        final GestureControlsFragment gestureControlsFragment = this.k;
        SharedFlowImpl sharedFlowImpl = gestureControlsFragment.w0().D0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$onCreateView$5.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                GestureControlsFragment gestureControlsFragment2 = gestureControlsFragment;
                e3.A("GestureControlsFragment: CDM permission granted=", gestureControlsFragment2.B0, zBooleanValue);
                ViewDataBinding viewDataBinding = gestureControlsFragment2.l0;
                viewDataBinding.getClass();
                CustomSwitchCardView customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding).C;
                customSwitchCardView.getClass();
                if (zBooleanValue) {
                    customSwitchCardView.setWarningTextVisibility(false);
                    customSwitchCardView.setAlpha(1.0f);
                    customSwitchCardView.getBinding().z.setClickable(true);
                    customSwitchCardView.getBinding().z.setFocusable(true);
                    gestureControlsFragment2.z0();
                } else if (gestureControlsFragment2.w0().J() || gestureControlsFragment2.w0 == 0) {
                    customSwitchCardView.setWarningTextVisibility(true);
                    customSwitchCardView.setAlpha(0.5f);
                    customSwitchCardView.getBinding().z.setClickable(false);
                    customSwitchCardView.getBinding().z.setFocusable(false);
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
