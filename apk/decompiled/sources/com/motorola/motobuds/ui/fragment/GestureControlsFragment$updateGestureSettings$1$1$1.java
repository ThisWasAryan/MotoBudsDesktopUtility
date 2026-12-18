package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.GestureControlsFragment$updateGestureSettings$1$1$1", f = "GestureControlsFragment.kt", l = {}, m = "invokeSuspend", v = 2)
final class GestureControlsFragment$updateGestureSettings$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GestureControlsFragment j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsFragment$updateGestureSettings$1$1$1(GestureControlsFragment gestureControlsFragment, int i, Continuation continuation) {
        super(2, continuation);
        this.j = gestureControlsFragment;
        this.k = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsFragment$updateGestureSettings$1$1$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GestureControlsFragment$updateGestureSettings$1$1$1 gestureControlsFragment$updateGestureSettings$1$1$1 = (GestureControlsFragment$updateGestureSettings$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        gestureControlsFragment$updateGestureSettings$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        GestureControlsFragment gestureControlsFragment = this.j;
        String str = gestureControlsFragment.B0;
        StringBuilder sb = new StringBuilder("updateGestureSettings: tagBud : ");
        int i = this.k;
        sb.append(i);
        Log.d(str, sb.toString());
        gestureControlsFragment.y0().y(new Integer(i), new Integer(3), gestureControlsFragment.x0);
        return Unit.a;
    }
}
