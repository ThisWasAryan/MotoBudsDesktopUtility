package com.motorola.motobuds.ui.fragment.gesturetutorial;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import com.motorola.motobuds.viewmodel.TutorialState;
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
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$setupObservers$3", f = "TwsGestureTutorialFragment.kt", l = {191}, m = "invokeSuspend", v = 2)
final class TwsGestureTutorialFragment$setupObservers$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ TwsGestureTutorialFragment k;
    public final /* synthetic */ String l;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$setupObservers$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$setupObservers$3$1", f = "TwsGestureTutorialFragment.kt", l = {192}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TwsGestureTutorialFragment k;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TwsGestureTutorialFragment twsGestureTutorialFragment, String str, Continuation continuation) {
            super(2, continuation);
            this.k = twsGestureTutorialFragment;
            this.l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, continuation);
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
            String str = TwsGestureTutorialFragment.v0;
            final TwsGestureTutorialFragment twsGestureTutorialFragment = this.k;
            SharedFlow sharedFlow = twsGestureTutorialFragment.u0().g1;
            final String str2 = this.l;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment.setupObservers.3.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    TwsGestureTutorialFragment twsGestureTutorialFragment2 = twsGestureTutorialFragment;
                    GestureTutorialsViewModel gestureTutorialsViewModel = twsGestureTutorialFragment2.r0;
                    if (zBooleanValue) {
                        if (gestureTutorialsViewModel == null) {
                            Intrinsics.f("mViewModel");
                            throw null;
                        }
                        TutorialState tutorialState = (TutorialState) gestureTutorialsViewModel.l.d();
                        if (tutorialState instanceof TutorialState.SingleTapStep) {
                            GestureTutorialsViewModel gestureTutorialsViewModel2 = twsGestureTutorialFragment2.r0;
                            if (gestureTutorialsViewModel2 == null) {
                                Intrinsics.f("mViewModel");
                                throw null;
                            }
                            String address = twsGestureTutorialFragment2.u0().B().getAddress();
                            address.getClass();
                            gestureTutorialsViewModel2.r(address, 0, 1);
                        } else if (tutorialState instanceof TutorialState.DoubleTapStep) {
                            GestureTutorialsViewModel gestureTutorialsViewModel3 = twsGestureTutorialFragment2.r0;
                            if (gestureTutorialsViewModel3 == null) {
                                Intrinsics.f("mViewModel");
                                throw null;
                            }
                            String address2 = twsGestureTutorialFragment2.u0().B().getAddress();
                            address2.getClass();
                            gestureTutorialsViewModel3.r(address2, 1, 1);
                        } else if (tutorialState instanceof TutorialState.LongPressStep) {
                            GestureTutorialsViewModel gestureTutorialsViewModel4 = twsGestureTutorialFragment2.r0;
                            if (gestureTutorialsViewModel4 == null) {
                                Intrinsics.f("mViewModel");
                                throw null;
                            }
                            String address3 = twsGestureTutorialFragment2.u0().B().getAddress();
                            address3.getClass();
                            gestureTutorialsViewModel4.r(address3, 3, 7);
                        } else if (Intrinsics.a(tutorialState, TutorialState.Initial.a) || tutorialState == null) {
                            BudsFeatureManager budsFeatureManager = twsGestureTutorialFragment2.u0;
                            if (budsFeatureManager == null) {
                                Intrinsics.f("budsFeatureManager");
                                throw null;
                            }
                            boolean zH = budsFeatureManager.h(str2, GestureType.SingleTap.b);
                            GestureTutorialsViewModel gestureTutorialsViewModel5 = twsGestureTutorialFragment2.r0;
                            if (zH) {
                                if (gestureTutorialsViewModel5 == null) {
                                    Intrinsics.f("mViewModel");
                                    throw null;
                                }
                                gestureTutorialsViewModel5.q(new TutorialState.SingleTapStep(false));
                                GestureTutorialsViewModel gestureTutorialsViewModel6 = twsGestureTutorialFragment2.r0;
                                if (gestureTutorialsViewModel6 == null) {
                                    Intrinsics.f("mViewModel");
                                    throw null;
                                }
                                String address4 = twsGestureTutorialFragment2.u0().B().getAddress();
                                address4.getClass();
                                gestureTutorialsViewModel6.r(address4, 0, 1);
                            } else {
                                if (gestureTutorialsViewModel5 == null) {
                                    Intrinsics.f("mViewModel");
                                    throw null;
                                }
                                gestureTutorialsViewModel5.q(new TutorialState.DoubleTapStep(false));
                                GestureTutorialsViewModel gestureTutorialsViewModel7 = twsGestureTutorialFragment2.r0;
                                if (gestureTutorialsViewModel7 == null) {
                                    Intrinsics.f("mViewModel");
                                    throw null;
                                }
                                String address5 = twsGestureTutorialFragment2.u0().B().getAddress();
                                address5.getClass();
                                gestureTutorialsViewModel7.r(address5, 1, 1);
                            }
                        }
                    } else {
                        if (gestureTutorialsViewModel == null) {
                            Intrinsics.f("mViewModel");
                            throw null;
                        }
                        if (!(gestureTutorialsViewModel.l.d() instanceof TutorialState.TutorialComplete) && twsGestureTutorialFragment2.D()) {
                            twsGestureTutorialFragment2.s0(BudsActivityViewModel.DialogType.p);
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
    public TwsGestureTutorialFragment$setupObservers$3(TwsGestureTutorialFragment twsGestureTutorialFragment, String str, Continuation continuation) {
        super(2, continuation);
        this.k = twsGestureTutorialFragment;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TwsGestureTutorialFragment$setupObservers$3(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TwsGestureTutorialFragment$setupObservers$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            TwsGestureTutorialFragment twsGestureTutorialFragment = this.k;
            LifecycleOwner lifecycleOwnerA = twsGestureTutorialFragment.A();
            lifecycleOwnerA.getClass();
            Lifecycle.State state = Lifecycle.State.f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(twsGestureTutorialFragment, this.l, null);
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
