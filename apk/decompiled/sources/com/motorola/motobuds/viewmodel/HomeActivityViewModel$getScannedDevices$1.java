package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.HomeActivityViewModel$getScannedDevices$1", f = "HomeActivityViewModel.kt", l = {69}, m = "invokeSuspend", v = 2)
final class HomeActivityViewModel$getScannedDevices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ HomeActivityViewModel k;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.HomeActivityViewModel$getScannedDevices$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ HomeActivityViewModel f;

        /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.HomeActivityViewModel$getScannedDevices$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.viewmodel.HomeActivityViewModel$getScannedDevices$1$1$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
        final class C01431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            public final /* synthetic */ HomeActivityViewModel j;
            public final /* synthetic */ ArrayList k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01431(HomeActivityViewModel homeActivityViewModel, ArrayList arrayList, Continuation continuation) {
                super(2, continuation);
                this.j = homeActivityViewModel;
                this.k = arrayList;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01431(this.j, this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                HashSet hashSet = this.j.n;
                hashSet.clear();
                return Boolean.valueOf(hashSet.addAll(this.k));
            }
        }

        public AnonymousClass1(HomeActivityViewModel homeActivityViewModel) {
            this.f = homeActivityViewModel;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(List list, Continuation continuation) {
            HomeActivityViewModel$getScannedDevices$1$1$emit$1 homeActivityViewModel$getScannedDevices$1$1$emit$1;
            ArrayList arrayList;
            if (continuation instanceof HomeActivityViewModel$getScannedDevices$1$1$emit$1) {
                homeActivityViewModel$getScannedDevices$1$1$emit$1 = (HomeActivityViewModel$getScannedDevices$1$1$emit$1) continuation;
                int i = homeActivityViewModel$getScannedDevices$1$1$emit$1.l;
                if ((i & Integer.MIN_VALUE) != 0) {
                    homeActivityViewModel$getScannedDevices$1$1$emit$1.l = i - Integer.MIN_VALUE;
                } else {
                    homeActivityViewModel$getScannedDevices$1$1$emit$1 = new HomeActivityViewModel$getScannedDevices$1$1$emit$1(this, continuation);
                }
            } else {
                homeActivityViewModel$getScannedDevices$1$1$emit$1 = new HomeActivityViewModel$getScannedDevices$1$1$emit$1(this, continuation);
            }
            Object obj = homeActivityViewModel$getScannedDevices$1$1$emit$1.j;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i2 = homeActivityViewModel$getScannedDevices$1$1$emit$1.l;
            HomeActivityViewModel homeActivityViewModel = this.f;
            if (i2 == 0) {
                ResultKt.b(obj);
                ArrayList arrayList2 = new ArrayList();
                for (T t : list) {
                    ScanBudsEntity scanBudsEntity = (ScanBudsEntity) t;
                    if (Intrinsics.a(scanBudsEntity.getAdvertisementAddress(), scanBudsEntity.getPublicAddress())) {
                        arrayList2.add(t);
                    }
                }
                DefaultScheduler defaultScheduler = Dispatchers.a;
                MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
                C01431 c01431 = new C01431(homeActivityViewModel, arrayList2, null);
                homeActivityViewModel$getScannedDevices$1$1$emit$1.i = arrayList2;
                homeActivityViewModel$getScannedDevices$1$1$emit$1.l = 1;
                if (BuildersKt.f(mainCoroutineDispatcher, c01431, homeActivityViewModel$getScannedDevices$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                arrayList = arrayList2;
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = homeActivityViewModel$getScannedDevices$1$1$emit$1.i;
                ResultKt.b(obj);
            }
            homeActivityViewModel.l.i(arrayList);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$getScannedDevices$1(HomeActivityViewModel homeActivityViewModel, Continuation continuation) {
        super(2, continuation);
        this.k = homeActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeActivityViewModel$getScannedDevices$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$getScannedDevices$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            HomeActivityViewModel homeActivityViewModel = this.k;
            BudsDatabaseManager budsDatabaseManager = homeActivityViewModel.g;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            FlowUtil$createFlow$$inlined$map$1 flowUtil$createFlow$$inlined$map$1K = budsDatabaseManager.a.a.k();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(homeActivityViewModel);
            this.j = 1;
            if (flowUtil$createFlow$$inlined$map$1K.b(anonymousClass1, this) == coroutineSingletons) {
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
