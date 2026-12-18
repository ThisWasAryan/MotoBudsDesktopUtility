package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import defpackage.e3;
import defpackage.f7;
import defpackage.j;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1", f = "GestureControlsFragment.kt", l = {615}, m = "invokeSuspend", v = 2)
final class GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureControlsFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1(GestureControlsFragment gestureControlsFragment, f7 f7Var, Continuation continuation) {
        super(2, continuation);
        this.k = gestureControlsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1(this.k, null, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        f7 f7Var = null;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        GestureControlsFragment gestureControlsFragment = this.k;
        SharedFlowImpl sharedFlowImpl = gestureControlsFragment.w0().D0;
        FlowCollector flowCollector = new FlowCollector(f7Var) { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$handleMotoAIFeatureWithCDMPermission$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                GestureControlsFragment gestureControlsFragment2 = this.f;
                e3.A("BudsDetailsInfoActivity: CDM permission granted=", gestureControlsFragment2.B0, zBooleanValue);
                if (!zBooleanValue) {
                    gestureControlsFragment2.y0().p();
                    throw null;
                }
                List listH = CollectionsKt.H(0, 1);
                Integer num = gestureControlsFragment2.x0;
                if (num != null && num.intValue() == 15) {
                    LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(gestureControlsFragment2);
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new GestureControlsFragment$registerMotoAiTriggerBroadCast$1(2, null), 2);
                }
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA2 = LifecycleOwnerKt.a(gestureControlsFragment2);
                DefaultScheduler defaultScheduler2 = Dispatchers.a;
                BuildersKt.c(lifecycleCoroutineScopeImplA2, DefaultIoScheduler.h, null, new GestureControlsFragment$updateGestureSettings$1(listH, gestureControlsFragment2, null), 2);
                throw null;
            }
        };
        this.j = 1;
        sharedFlowImpl.getClass();
        SharedFlowImpl.n(sharedFlowImpl, flowCollector, this);
        return coroutineSingletons;
    }
}
