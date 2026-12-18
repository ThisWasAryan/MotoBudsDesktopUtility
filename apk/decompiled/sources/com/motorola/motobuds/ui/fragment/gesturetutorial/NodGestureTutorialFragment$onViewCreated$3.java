package com.motorola.motobuds.ui.fragment.gesturetutorial;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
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
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$onViewCreated$3", f = "NodGestureTutorialFragment.kt", l = {101}, m = "invokeSuspend", v = 2)
final class NodGestureTutorialFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ NodGestureTutorialFragment k;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$onViewCreated$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$onViewCreated$3$1", f = "NodGestureTutorialFragment.kt", l = {102}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ NodGestureTutorialFragment k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NodGestureTutorialFragment nodGestureTutorialFragment, Continuation continuation) {
            super(2, continuation);
            this.k = nodGestureTutorialFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
            final NodGestureTutorialFragment nodGestureTutorialFragment = this.k;
            SharedFlow sharedFlow = nodGestureTutorialFragment.t0().g1;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment.onViewCreated.3.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    NodGestureTutorialFragment nodGestureTutorialFragment2 = nodGestureTutorialFragment;
                    ViewModelLazy viewModelLazy = nodGestureTutorialFragment2.m0;
                    if (zBooleanValue) {
                        GestureTutorialsViewModel gestureTutorialsViewModel = (GestureTutorialsViewModel) viewModelLazy.getValue();
                        String address = nodGestureTutorialFragment2.t0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.r(address, 4, 5);
                    } else {
                        MutableLiveData mutableLiveData = ((GestureTutorialsViewModel) viewModelLazy.getValue()).o;
                        if (mutableLiveData != null) {
                            Intrinsics.a(mutableLiveData.d(), Boolean.FALSE);
                        }
                    }
                    return Unit.a;
                }
            };
            this.j = 1;
            sharedFlow.b(flowCollector, this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodGestureTutorialFragment$onViewCreated$3(NodGestureTutorialFragment nodGestureTutorialFragment, Continuation continuation) {
        super(2, continuation);
        this.k = nodGestureTutorialFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NodGestureTutorialFragment$onViewCreated$3(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NodGestureTutorialFragment$onViewCreated$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            NodGestureTutorialFragment nodGestureTutorialFragment = this.k;
            LifecycleOwner lifecycleOwnerA = nodGestureTutorialFragment.A();
            lifecycleOwnerA.getClass();
            Lifecycle.State state = Lifecycle.State.f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(nodGestureTutorialFragment, null);
            this.j = 1;
            if (RepeatOnLifecycleKt.b(lifecycleOwnerA, anonymousClass1, this) == coroutineSingletons) {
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
