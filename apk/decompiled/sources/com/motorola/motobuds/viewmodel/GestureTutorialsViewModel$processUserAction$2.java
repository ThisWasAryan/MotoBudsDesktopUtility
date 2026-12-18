package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureTutorialsViewModel$processUserAction$2", f = "GestureTutorialsViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
final class GestureTutorialsViewModel$processUserAction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GestureTutorialsViewModel j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureTutorialsViewModel$processUserAction$2(GestureTutorialsViewModel gestureTutorialsViewModel, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.j = gestureTutorialsViewModel;
        this.k = str;
        this.l = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureTutorialsViewModel$processUserAction$2(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GestureTutorialsViewModel$processUserAction$2 gestureTutorialsViewModel$processUserAction$2 = (GestureTutorialsViewModel$processUserAction$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        gestureTutorialsViewModel$processUserAction$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        GestureTutorialsViewModel gestureTutorialsViewModel = this.j;
        MutableLiveData mutableLiveData = gestureTutorialsViewModel.k;
        if (GestureTutorialsViewModel.o(gestureTutorialsViewModel, this.k)) {
            gestureTutorialsViewModel.r(this.l, 3, 7);
            gestureTutorialsViewModel.m.k(new Integer(1));
            mutableLiveData.k(new TutorialState.LongPressStep(false, false));
        } else {
            mutableLiveData.k(TutorialState.TutorialComplete.a);
            gestureTutorialsViewModel.o.i(Boolean.TRUE);
        }
        return Unit.a;
    }
}
