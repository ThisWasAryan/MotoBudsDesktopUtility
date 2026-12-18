package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import defpackage.j;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.OobOtaFragment$onViewCreated$1", f = "OobOtaFragment.kt", l = {72}, m = "invokeSuspend", v = 2)
final class OobOtaFragment$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ OobOtaFragment k;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.OobOtaFragment$onViewCreated$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.OobOtaFragment$onViewCreated$1$1", f = "OobOtaFragment.kt", l = {73}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ OobOtaFragment k;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.OobOtaFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        final class C01131<T> implements FlowCollector {
            public final /* synthetic */ OobOtaFragment f;

            public C01131(OobOtaFragment oobOtaFragment) {
                this.f = oobOtaFragment;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(BudsDetailedInfoViewModel.FirmwareCheckState firmwareCheckState, Continuation continuation) throws Throwable {
                OobOtaFragment$onViewCreated$1$1$1$emit$1 oobOtaFragment$onViewCreated$1$1$1$emit$1;
                OobOtaFragment oobOtaFragment = this.f;
                ViewModelLazy viewModelLazy = oobOtaFragment.r0;
                if (continuation instanceof OobOtaFragment$onViewCreated$1$1$1$emit$1) {
                    oobOtaFragment$onViewCreated$1$1$1$emit$1 = (OobOtaFragment$onViewCreated$1$1$1$emit$1) continuation;
                    int i = oobOtaFragment$onViewCreated$1$1$1$emit$1.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        oobOtaFragment$onViewCreated$1$1$1$emit$1.l = i - Integer.MIN_VALUE;
                    } else {
                        oobOtaFragment$onViewCreated$1$1$1$emit$1 = new OobOtaFragment$onViewCreated$1$1$1$emit$1(this, continuation);
                    }
                } else {
                    oobOtaFragment$onViewCreated$1$1$1$emit$1 = new OobOtaFragment$onViewCreated$1$1$1$emit$1(this, continuation);
                }
                Object obj = oobOtaFragment$onViewCreated$1$1$1$emit$1.j;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i2 = oobOtaFragment$onViewCreated$1$1$1$emit$1.l;
                if (i2 == 0) {
                    ResultKt.b(obj);
                    Log.d(OobOtaFragment.u0, "otaState changed: " + firmwareCheckState);
                    if (firmwareCheckState instanceof BudsDetailedInfoViewModel.FirmwareCheckState.Finished) {
                        oobOtaFragment$onViewCreated$1$1$1$emit$1.i = (BudsDetailedInfoViewModel.FirmwareCheckState.Finished) firmwareCheckState;
                        oobOtaFragment$onViewCreated$1$1$1$emit$1.l = 1;
                        if (DelayKt.b(2500L, oobOtaFragment$onViewCreated$1$1$1$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (firmwareCheckState instanceof BudsDetailedInfoViewModel.FirmwareCheckState.Idle) {
                        ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).u();
                    }
                    return Unit.a;
                }
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                firmwareCheckState = oobOtaFragment$onViewCreated$1$1$1$emit$1.i;
                ResultKt.b(obj);
                BudsDetailedInfoViewModel.FirmwareCheckState.Finished finished = (BudsDetailedInfoViewModel.FirmwareCheckState.Finished) firmwareCheckState;
                boolean z = finished.a;
                String str = finished.b;
                Log.d(OobOtaFragment.u0, "moveToNext: isUpdateAvailable: " + z + " address: " + str);
                if (oobOtaFragment.D() && oobOtaFragment.Y.d.compareTo(Lifecycle.State.i) >= 0) {
                    ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).q1.setValue(BudsDetailedInfoViewModel.FirmwareCheckState.Idle.a);
                    MotoBudsPreferencesManager motoBudsPreferencesManager = oobOtaFragment.s0;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    motoBudsPreferencesManager.s(str);
                    BudsCore.Companion.a().a().l(str, Attributes.S0, 3);
                    if (z) {
                        FragmentKt.a(oobOtaFragment).d(new OobOtaFragmentDirections.ActionFragmentOobOtaToFragmentFirmwareUpdate(((OobOtaFragmentArgs) oobOtaFragment.t0.getValue()).a));
                    } else {
                        FragmentKt.a(oobOtaFragment).e();
                    }
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OobOtaFragment oobOtaFragment, Continuation continuation) {
            super(2, continuation);
            this.k = oobOtaFragment;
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
            if (i == 0) {
                ResultKt.b(obj);
                String str = OobOtaFragment.u0;
                OobOtaFragment oobOtaFragment = this.k;
                StateFlow stateFlow = ((BudsDetailedInfoViewModel) oobOtaFragment.r0.getValue()).r1;
                C01131 c01131 = new C01131(oobOtaFragment);
                this.j = 1;
                if (stateFlow.b(c01131, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            j.t();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OobOtaFragment$onViewCreated$1(OobOtaFragment oobOtaFragment, Continuation continuation) {
        super(2, continuation);
        this.k = oobOtaFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OobOtaFragment$onViewCreated$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OobOtaFragment$onViewCreated$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            OobOtaFragment oobOtaFragment = this.k;
            LifecycleOwner lifecycleOwnerA = oobOtaFragment.A();
            lifecycleOwnerA.getClass();
            Lifecycle.State state = Lifecycle.State.f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(oobOtaFragment, null);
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
