package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.EQUpdateEvent;
import com.motorola.motobuds.event.EQEventBus;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.FusibleFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3", f = "EqualizerFragment.kt", l = {146}, m = "invokeSuspend", v = 2)
final class EqualizerFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ EqualizerFragment k;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1", f = "EqualizerFragment.kt", l = {152}, m = "invokeSuspend", v = 2)
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ EqualizerFragment k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EqualizerFragment equalizerFragment, Continuation continuation) {
            super(2, continuation);
            this.k = equalizerFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                final EqualizerFragment equalizerFragment = this.k;
                EQEventBus eQEventBus = equalizerFragment.v0;
                if (eQEventBus == null) {
                    Intrinsics.f("eqEventBus");
                    throw null;
                }
                final Flow flowI = FlowKt.i((FusibleFlow) eQEventBus.b, 300L);
                Flow<EQUpdateEvent> flow = new Flow<EQUpdateEvent>() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @SourceDebugExtension
                    public final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector f;
                        public final /* synthetic */ EqualizerFragment g;

                        /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.EqualizerFragment$onViewCreated$3$1$invokeSuspend$$inlined$filter$1$2", f = "EqualizerFragment.kt", l = {50}, m = "emit", v = 2)
                        public final class AnonymousClass1 extends ContinuationImpl {
                            public /* synthetic */ Object i;
                            public int j;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.i = obj;
                                this.j |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, EqualizerFragment equalizerFragment) {
                            this.f = flowCollector;
                            this.g = equalizerFragment;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.j;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.j = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.i;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i2 = anonymousClass1.j;
                            if (i2 == 0) {
                                ResultKt.b(obj2);
                                EQUpdateEvent eQUpdateEvent = (EQUpdateEvent) obj;
                                if (Intrinsics.a(eQUpdateEvent != null ? eQUpdateEvent.a : null, ((EqualizerFragmentArgs) this.g.u0.getValue()).a)) {
                                    anonymousClass1.j = 1;
                                    if (this.f.emit(obj, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object b(FlowCollector flowCollector, Continuation continuation) {
                        Object objB = flowI.b(new AnonymousClass2(flowCollector, equalizerFragment), continuation);
                        return objB == CoroutineSingletons.f ? objB : Unit.a;
                    }
                };
                FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment.onViewCreated.3.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        EQUpdateEvent eQUpdateEvent = (EQUpdateEvent) obj2;
                        if (eQUpdateEvent != null) {
                            int i2 = eQUpdateEvent.b;
                            String str = eQUpdateEvent.a;
                            EqualizerFragment equalizerFragment2 = equalizerFragment;
                            if (equalizerFragment2.r0 != null) {
                                boolean z = Logger.a;
                                Log.d(Logger.Companion.a(), "Collected: " + str + ", " + i2);
                                EqualizerViewModel equalizerViewModel = equalizerFragment2.r0;
                                if (equalizerViewModel == null) {
                                    Intrinsics.f("viewModel");
                                    throw null;
                                }
                                equalizerViewModel.q(i2, str, true);
                            }
                        }
                        return Unit.a;
                    }
                };
                this.j = 1;
                if (flow.b(flowCollector, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EqualizerFragment$onViewCreated$3(EqualizerFragment equalizerFragment, Continuation continuation) {
        super(2, continuation);
        this.k = equalizerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EqualizerFragment$onViewCreated$3(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EqualizerFragment$onViewCreated$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            EqualizerFragment equalizerFragment = this.k;
            LifecycleRegistry f = equalizerFragment.A().getK();
            Lifecycle.State state = Lifecycle.State.f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(equalizerFragment, null);
            this.j = 1;
            if (RepeatOnLifecycleKt.a(f, anonymousClass1, this) == coroutineSingletons) {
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
