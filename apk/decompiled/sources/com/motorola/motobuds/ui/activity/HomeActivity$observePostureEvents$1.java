package com.motorola.motobuds.ui.activity;

import android.os.Looper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1", f = "HomeActivity.kt", l = {142}, m = "invokeSuspend", v = 2)
final class HomeActivity$observePostureEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ HomeActivity k;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object j;
        public final /* synthetic */ HomeActivity k;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$1", f = "HomeActivity.kt", l = {144}, m = "invokeSuspend", v = 2)
        final class C00891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ HomeActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00891(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.k = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00891(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C00891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    StateFlow stateFlow = ParkerPostureRepository.h;
                    final HomeActivity homeActivity = this.k;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.HomeActivity.observePostureEvents.1.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Boolean bool = (Boolean) obj2;
                            bool.getClass();
                            HomeActivityViewModel homeActivityViewModelO = homeActivity.O();
                            boolean zA = Intrinsics.a(Looper.myLooper(), Looper.getMainLooper());
                            MutableLiveData mutableLiveData = homeActivityViewModelO.h;
                            if (zA) {
                                mutableLiveData.k(bool);
                            } else {
                                mutableLiveData.i(bool);
                            }
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$2", f = "HomeActivity.kt", l = {149}, m = "invokeSuspend", v = 2)
        final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ HomeActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.k = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    StateFlow stateFlow = ParkerPostureRepository.j;
                    final HomeActivity homeActivity = this.k;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.HomeActivity.observePostureEvents.1.1.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Pair pair = (Pair) obj2;
                            if (pair != null) {
                                homeActivity.O().q((String) pair.f, (String) pair.g);
                            }
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$observePostureEvents$1$1$3", f = "HomeActivity.kt", l = {156}, m = "invokeSuspend", v = 2)
        final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ HomeActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(HomeActivity homeActivity, Continuation continuation) {
                super(2, continuation);
                this.k = homeActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    StateFlow stateFlow = ParkerPostureRepository.f;
                    final HomeActivity homeActivity = this.k;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.HomeActivity.observePostureEvents.1.1.3.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Set set = Utils.a;
                            HomeActivity homeActivity2 = homeActivity;
                            if (Utils.y(homeActivity2) || Intrinsics.a(homeActivity2.O().i.d(), Boolean.TRUE)) {
                                homeActivity2.R();
                            }
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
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
        public AnonymousClass1(HomeActivity homeActivity, Continuation continuation) {
            super(2, continuation);
            this.k = homeActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.k, continuation);
            anonymousClass1.j = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.j;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            HomeActivity homeActivity = this.k;
            BuildersKt.c(coroutineScope, null, null, new C00891(homeActivity, null), 3);
            BuildersKt.c(coroutineScope, null, null, new AnonymousClass2(homeActivity, null), 3);
            BuildersKt.c(coroutineScope, null, null, new AnonymousClass3(homeActivity, null), 3);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$observePostureEvents$1(HomeActivity homeActivity, Continuation continuation) {
        super(2, continuation);
        this.k = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeActivity$observePostureEvents$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$observePostureEvents$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            Lifecycle.State state = Lifecycle.State.f;
            HomeActivity homeActivity = this.k;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(homeActivity, null);
            this.j = 1;
            if (RepeatOnLifecycleKt.b(homeActivity, anonymousClass1, this) == coroutineSingletons) {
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
