package com.motorola.motobuds.ui.fragment.gesturetutorial;

import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$onCreateView$4$2", f = "TutorialBottomSheetFragment.kt", l = {231, 233, 237}, m = "invokeSuspend", v = 2)
final class TutorialBottomSheetFragment$onCreateView$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ String m;
    public final /* synthetic */ TutorialBottomSheetFragment n;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$onCreateView$4$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$onCreateView$4$2$2", f = "TutorialBottomSheetFragment.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ TutorialBottomSheetFragment j;
        public final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TutorialBottomSheetFragment tutorialBottomSheetFragment, boolean z, Continuation continuation) {
            super(2, continuation);
            this.j = tutorialBottomSheetFragment;
            this.k = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.j, this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            TutorialBottomSheetFragment tutorialBottomSheetFragment = this.j;
            boolean zD = tutorialBottomSheetFragment.D();
            Unit unit = Unit.a;
            if (!zD) {
                return unit;
            }
            if (Intrinsics.a(tutorialBottomSheetFragment.K0, tutorialBottomSheetFragment.L0)) {
                i = R.id.fragment_oboe_nod_tutorial_gesture;
            } else {
                AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
                i = AssetManagerUtil.MODEL.Companion.b(tutorialBottomSheetFragment.u0(), 6, null).c == AssetManagerUtil.ProductType.f ? R.id.fragment_oboe_tutorial_main : R.id.fragment_gesture_tutorials;
            }
            SharedFlowImpl sharedFlowImpl = ((BudsDetailedInfoViewModel) tutorialBottomSheetFragment.E0.getValue()).l0;
            boolean z = this.k;
            sharedFlowImpl.f(Boolean.valueOf(z));
            try {
                FragmentKt.a(tutorialBottomSheetFragment).c(i, null, null);
            } catch (Exception unused) {
                Intent intent = new Intent(tutorialBottomSheetFragment.d0(), (Class<?>) BudsDetailedInfoActivity.class);
                intent.setFlags(603979776);
                intent.putExtra("extra_navigate_to", i);
                intent.putExtra("extra_demo_mode_status", z);
                String strV0 = tutorialBottomSheetFragment.v0();
                if (strV0 != null) {
                    intent.putExtra("macAddress", strV0);
                }
                tutorialBottomSheetFragment.l0(intent);
                FragmentActivity fragmentActivityE = tutorialBottomSheetFragment.e();
                if (fragmentActivityE != null) {
                    fragmentActivityE.finish();
                }
            }
            tutorialBottomSheetFragment.m0();
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialBottomSheetFragment$onCreateView$4$2(String str, TutorialBottomSheetFragment tutorialBottomSheetFragment, Continuation continuation) {
        super(2, continuation);
        this.m = str;
        this.n = tutorialBottomSheetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TutorialBottomSheetFragment$onCreateView$4$2 tutorialBottomSheetFragment$onCreateView$4$2 = new TutorialBottomSheetFragment$onCreateView$4$2(this.m, this.n, continuation);
        tutorialBottomSheetFragment$onCreateView$4$2.l = obj;
        return tutorialBottomSheetFragment$onCreateView$4$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TutorialBottomSheetFragment$onCreateView$4$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065 A[PHI: r0
  0x0065: PHI (r0v3 int) = (r0v2 int), (r0v2 int), (r0v4 int) binds: [B:17:0x004b, B:21:0x005c, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        MainCoroutineDispatcher mainCoroutineDispatcher;
        AnonymousClass2 anonymousClass2;
        CoroutineScope coroutineScope = (CoroutineScope) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Unit unit = Unit.a;
        String str = this.m;
        TutorialBottomSheetFragment tutorialBottomSheetFragment = this.n;
        if (i == 0) {
            ResultKt.b(obj);
            Deferred deferredA = BuildersKt.a(coroutineScope, null, new TutorialBottomSheetFragment$onCreateView$4$2$demoState$1(str, tutorialBottomSheetFragment, null), 3);
            this.l = null;
            this.k = 1;
            obj = deferredA.b0(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.b(obj);
        } else {
            if (i != 2) {
                if (i == 3) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iIntValue = this.j;
            ResultKt.b(obj);
        }
        tutorialBottomSheetFragment.I0 = true;
        boolean z = iIntValue == 0;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        mainCoroutineDispatcher = MainDispatcherLoader.a;
        anonymousClass2 = new AnonymousClass2(tutorialBottomSheetFragment, z, null);
        this.l = null;
        this.j = iIntValue;
        this.k = 3;
        if (BuildersKt.f(mainCoroutineDispatcher, anonymousClass2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return unit;
        iIntValue = ((Number) obj).intValue();
        if (str == null) {
            tutorialBottomSheetFragment.I0 = true;
            if (iIntValue == 0) {
            }
            DefaultScheduler defaultScheduler2 = Dispatchers.a;
            mainCoroutineDispatcher = MainDispatcherLoader.a;
            anonymousClass2 = new AnonymousClass2(tutorialBottomSheetFragment, z, null);
            this.l = null;
            this.j = iIntValue;
            this.k = 3;
            if (BuildersKt.f(mainCoroutineDispatcher, anonymousClass2, this) == coroutineSingletons) {
                return unit;
            }
        } else {
            if (tutorialBottomSheetFragment.J0 == null) {
                Intrinsics.f("mBudsStats");
                throw null;
            }
            Attributes attributes = Attributes.E;
            this.l = null;
            this.j = iIntValue;
            this.k = 2;
            BudsStats.b(attributes, str);
            if (unit != coroutineSingletons) {
                tutorialBottomSheetFragment.I0 = true;
                if (iIntValue == 0) {
                }
                DefaultScheduler defaultScheduler3 = Dispatchers.a;
                mainCoroutineDispatcher = MainDispatcherLoader.a;
                anonymousClass2 = new AnonymousClass2(tutorialBottomSheetFragment, z, null);
                this.l = null;
                this.j = iIntValue;
                this.k = 3;
                if (BuildersKt.f(mainCoroutineDispatcher, anonymousClass2, this) == coroutineSingletons) {
                    return unit;
                }
            }
        }
        return coroutineSingletons;
    }
}
