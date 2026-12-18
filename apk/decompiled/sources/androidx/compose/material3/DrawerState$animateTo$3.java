package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/material3/AnchoredDragScope;", "anchors", "Landroidx/compose/material3/DraggableAnchors;", "Landroidx/compose/material3/DrawerValue;", "latestTarget"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.DrawerState$animateTo$3", f = "NavigationDrawer.kt", l = {246}, m = "invokeSuspend")
final class DrawerState$animateTo$3 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<DrawerValue>, DrawerValue, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ AnchoredDragScope k;
    public /* synthetic */ DraggableAnchors l;
    public /* synthetic */ DrawerValue m;
    public final /* synthetic */ DrawerState n;
    public final /* synthetic */ float o;
    public final /* synthetic */ AnimationSpec p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerState$animateTo$3(DrawerState drawerState, float f, AnimationSpec animationSpec, Continuation continuation) {
        super(4, continuation);
        this.n = drawerState;
        this.o = f;
        this.p = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnchoredDraggableState anchoredDraggableState = this.n.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final AnchoredDragScope anchoredDragScope = this.k;
            float fE = this.l.e(this.m);
            if (!Float.isNaN(fE)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                float fD = Float.isNaN(anchoredDraggableState.j.d()) ? 0.0f : anchoredDraggableState.j.d();
                floatRef.f = fD;
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.material3.DrawerState$animateTo$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Number) obj2).floatValue();
                        anchoredDragScope.a(fFloatValue, ((Number) obj3).floatValue());
                        floatRef.f = fFloatValue;
                        return Unit.a;
                    }
                };
                this.k = null;
                this.l = null;
                this.j = 1;
                if (SuspendAnimationKt.a(fD, fE, this.o, this.p, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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

    @Override // kotlin.jvm.functions.Function4
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
        float f = this.o;
        AnimationSpec animationSpec = this.p;
        DrawerState$animateTo$3 drawerState$animateTo$3 = new DrawerState$animateTo$3(this.n, f, animationSpec, (Continuation) obj4);
        drawerState$animateTo$3.k = (AnchoredDragScope) obj;
        drawerState$animateTo$3.l = (DraggableAnchors) obj2;
        drawerState$animateTo$3.m = (DrawerValue) obj3;
        return drawerState$animateTo$3.invokeSuspend(Unit.a);
    }
}
