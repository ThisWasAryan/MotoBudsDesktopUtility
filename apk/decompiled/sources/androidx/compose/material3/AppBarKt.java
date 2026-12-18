package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "appBarContainerColor", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppBarKt {
    public static final float a;

    static {
        new CubicBezierEasing(0.8f, 0.0f, 0.8f, 0.15f);
        a = 12.0f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object a(final TopAppBarState topAppBarState, float f, DecayAnimationSpec decayAnimationSpec, AnimationSpec animationSpec, ContinuationImpl continuationImpl) {
        AppBarKt$settleAppBar$1 appBarKt$settleAppBar$1;
        final Ref.FloatRef floatRef;
        Ref.FloatRef floatRef2;
        if (continuationImpl instanceof AppBarKt$settleAppBar$1) {
            appBarKt$settleAppBar$1 = (AppBarKt$settleAppBar$1) continuationImpl;
            int i = appBarKt$settleAppBar$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                appBarKt$settleAppBar$1.m = i - Integer.MIN_VALUE;
            } else {
                appBarKt$settleAppBar$1 = new AppBarKt$settleAppBar$1(continuationImpl);
            }
        } else {
            appBarKt$settleAppBar$1 = new AppBarKt$settleAppBar$1(continuationImpl);
        }
        AppBarKt$settleAppBar$1 appBarKt$settleAppBar$2 = appBarKt$settleAppBar$1;
        Object obj = appBarKt$settleAppBar$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = appBarKt$settleAppBar$2.m;
        if (i2 != 0) {
            if (i2 == 1) {
                Ref.FloatRef floatRef3 = appBarKt$settleAppBar$2.k;
                animationSpec = appBarKt$settleAppBar$2.j;
                TopAppBarState topAppBarState2 = (TopAppBarState) appBarKt$settleAppBar$2.i;
                ResultKt.b(obj);
                floatRef = floatRef3;
                topAppBarState = topAppBarState2;
            } else {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                floatRef2 = (Ref.FloatRef) appBarKt$settleAppBar$2.i;
                ResultKt.b(obj);
            }
            floatRef = floatRef2;
            return new Velocity(VelocityKt.a(0.0f, floatRef.f));
        }
        ResultKt.b(obj);
        if (topAppBarState.a() < 0.01f || topAppBarState.a() == 1.0f) {
            return new Velocity(Velocity.b);
        }
        floatRef = new Ref.FloatRef();
        floatRef.f = f;
        if (decayAnimationSpec != null && Math.abs(f) > 1.0f) {
            final Ref.FloatRef floatRef4 = new Ref.FloatRef();
            AnimationState animationStateA = AnimationStateKt.a(0.0f, f, 28);
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material3.AppBarKt$settleAppBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    float fFloatValue = ((Number) animationScope.e.getF()).floatValue();
                    Ref.FloatRef floatRef5 = floatRef4;
                    float f2 = fFloatValue - floatRef5.f;
                    TopAppBarState topAppBarState3 = topAppBarState;
                    float fD = topAppBarState3.c.d();
                    topAppBarState3.b(fD + f2);
                    float fAbs = Math.abs(fD - topAppBarState3.c.d());
                    floatRef5.f = ((Number) animationScope.e.getF()).floatValue();
                    floatRef.f = ((Number) animationScope.a.getB().i(animationScope.f)).floatValue();
                    if (Math.abs(f2 - fAbs) > 0.5f) {
                        animationScope.a();
                    }
                    return Unit.a;
                }
            };
            appBarKt$settleAppBar$2.i = topAppBarState;
            appBarKt$settleAppBar$2.j = animationSpec;
            appBarKt$settleAppBar$2.k = floatRef;
            appBarKt$settleAppBar$2.m = 1;
            if (SuspendAnimationKt.e(animationStateA, decayAnimationSpec, false, function1, appBarKt$settleAppBar$2) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        return new Velocity(VelocityKt.a(0.0f, floatRef.f));
        if (animationSpec != null) {
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = topAppBarState.c;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = topAppBarState.c;
            float fD = parcelableSnapshotMutableFloatState.d();
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = topAppBarState.a;
            if (fD < 0.0f && parcelableSnapshotMutableFloatState2.d() > parcelableSnapshotMutableFloatState3.d()) {
                AnimationState animationStateA2 = AnimationStateKt.a(parcelableSnapshotMutableFloatState2.d(), 0.0f, 30);
                Float f2 = new Float(topAppBarState.a() < 0.5f ? 0.0f : parcelableSnapshotMutableFloatState3.d());
                Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material3.AppBarKt$settleAppBar$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        topAppBarState.b(((Number) ((AnimationScope) obj2).e.getF()).floatValue());
                        return Unit.a;
                    }
                };
                appBarKt$settleAppBar$2.i = floatRef;
                appBarKt$settleAppBar$2.j = null;
                appBarKt$settleAppBar$2.k = null;
                appBarKt$settleAppBar$2.m = 2;
                if (SuspendAnimationKt.g(animationStateA2, f2, animationSpec, false, function2, appBarKt$settleAppBar$2, 4) != coroutineSingletons) {
                    floatRef2 = floatRef;
                    floatRef = floatRef2;
                }
                return coroutineSingletons;
            }
        }
        return new Velocity(VelocityKt.a(0.0f, floatRef.f));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(final BottomAppBarState bottomAppBarState, float f, DecayAnimationSpec decayAnimationSpec, AnimationSpec animationSpec, ContinuationImpl continuationImpl) {
        AppBarKt$settleAppBarBottom$1 appBarKt$settleAppBarBottom$1;
        final Ref.FloatRef floatRef;
        Ref.FloatRef floatRef2;
        if (continuationImpl instanceof AppBarKt$settleAppBarBottom$1) {
            appBarKt$settleAppBarBottom$1 = (AppBarKt$settleAppBarBottom$1) continuationImpl;
            int i = appBarKt$settleAppBarBottom$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                appBarKt$settleAppBarBottom$1.m = i - Integer.MIN_VALUE;
            } else {
                appBarKt$settleAppBarBottom$1 = new AppBarKt$settleAppBarBottom$1(continuationImpl);
            }
        } else {
            appBarKt$settleAppBarBottom$1 = new AppBarKt$settleAppBarBottom$1(continuationImpl);
        }
        AppBarKt$settleAppBarBottom$1 appBarKt$settleAppBarBottom$2 = appBarKt$settleAppBarBottom$1;
        Object obj = appBarKt$settleAppBarBottom$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = appBarKt$settleAppBarBottom$2.m;
        if (i2 != 0) {
            if (i2 == 1) {
                Ref.FloatRef floatRef3 = appBarKt$settleAppBarBottom$2.k;
                animationSpec = appBarKt$settleAppBarBottom$2.j;
                BottomAppBarState bottomAppBarState2 = (BottomAppBarState) appBarKt$settleAppBarBottom$2.i;
                ResultKt.b(obj);
                floatRef = floatRef3;
                bottomAppBarState = bottomAppBarState2;
            } else {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                floatRef2 = (Ref.FloatRef) appBarKt$settleAppBarBottom$2.i;
                ResultKt.b(obj);
            }
            floatRef = floatRef2;
            return new Velocity(VelocityKt.a(0.0f, floatRef.f));
        }
        ResultKt.b(obj);
        if (bottomAppBarState.a() < 0.01f || bottomAppBarState.a() == 1.0f) {
            return new Velocity(Velocity.b);
        }
        floatRef = new Ref.FloatRef();
        floatRef.f = f;
        if (decayAnimationSpec != null && Math.abs(f) > 1.0f) {
            final Ref.FloatRef floatRef4 = new Ref.FloatRef();
            AnimationState animationStateA = AnimationStateKt.a(0.0f, f, 28);
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material3.AppBarKt$settleAppBarBottom$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    float fFloatValue = ((Number) animationScope.e.getF()).floatValue();
                    Ref.FloatRef floatRef5 = floatRef4;
                    float f2 = fFloatValue - floatRef5.f;
                    BottomAppBarState bottomAppBarState3 = bottomAppBarState;
                    float fB = bottomAppBarState3.b();
                    bottomAppBarState3.d(fB + f2);
                    float fAbs = Math.abs(fB - bottomAppBarState3.b());
                    floatRef5.f = ((Number) animationScope.e.getF()).floatValue();
                    floatRef.f = ((Number) animationScope.a.getB().i(animationScope.f)).floatValue();
                    if (Math.abs(f2 - fAbs) > 0.5f) {
                        animationScope.a();
                    }
                    return Unit.a;
                }
            };
            appBarKt$settleAppBarBottom$2.i = bottomAppBarState;
            appBarKt$settleAppBarBottom$2.j = animationSpec;
            appBarKt$settleAppBarBottom$2.k = floatRef;
            appBarKt$settleAppBarBottom$2.m = 1;
            if (SuspendAnimationKt.e(animationStateA, decayAnimationSpec, false, function1, appBarKt$settleAppBarBottom$2) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        return new Velocity(VelocityKt.a(0.0f, floatRef.f));
        if (animationSpec != null && bottomAppBarState.b() < 0.0f && bottomAppBarState.b() > bottomAppBarState.e()) {
            AnimationState animationStateA2 = AnimationStateKt.a(bottomAppBarState.b(), 0.0f, 30);
            Float f2 = new Float(bottomAppBarState.a() < 0.5f ? 0.0f : bottomAppBarState.e());
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material3.AppBarKt$settleAppBarBottom$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    bottomAppBarState.d(((Number) ((AnimationScope) obj2).e.getF()).floatValue());
                    return Unit.a;
                }
            };
            appBarKt$settleAppBarBottom$2.i = floatRef;
            appBarKt$settleAppBarBottom$2.j = null;
            appBarKt$settleAppBarBottom$2.k = null;
            appBarKt$settleAppBarBottom$2.m = 2;
            if (SuspendAnimationKt.g(animationStateA2, f2, animationSpec, false, function2, appBarKt$settleAppBarBottom$2, 4) != coroutineSingletons) {
                floatRef2 = floatRef;
                floatRef = floatRef2;
            }
            return coroutineSingletons;
        }
        return new Velocity(VelocityKt.a(0.0f, floatRef.f));
    }
}
