package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/Animatable;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Animatable<T, V extends AnimationVector> {
    public final TwoWayConverter a;
    public final Object b;
    public final AnimationState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public Object f;
    public Object g;
    public final MutatorMutex h;
    public final SpringSpec i;
    public final AnimationVector j;
    public final AnimationVector k;
    public AnimationVector l;
    public AnimationVector m;

    public Animatable(Object obj, TwoWayConverter twoWayConverter, Object obj2) {
        this.a = twoWayConverter;
        this.b = obj2;
        AnimationState animationState = new AnimationState(twoWayConverter, obj, null, 60);
        this.c = animationState;
        this.d = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
        this.e = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
        this.h = new MutatorMutex();
        this.i = new SpringSpec(3, obj2);
        AnimationVector animationVector = animationState.h;
        boolean z = animationVector instanceof AnimationVector1D;
        AnimationVector animationVector2 = z ? AnimatableKt.e : animationVector instanceof AnimationVector2D ? AnimatableKt.f : animationVector instanceof AnimationVector3D ? AnimatableKt.g : AnimatableKt.h;
        this.j = animationVector2;
        AnimationVector animationVector3 = z ? AnimatableKt.a : animationVector instanceof AnimationVector2D ? AnimatableKt.b : animationVector instanceof AnimationVector3D ? AnimatableKt.c : AnimatableKt.d;
        this.k = animationVector3;
        this.l = animationVector2;
        this.m = animationVector3;
    }

    public static final void a(Animatable animatable) {
        AnimationState animationState = animatable.c;
        animationState.h.d();
        animationState.lastFrameTimeNanos = Long.MIN_VALUE;
        animatable.d.setValue(Boolean.FALSE);
    }

    public static Object b(Animatable animatable, Object obj, AnimationSpec animationSpec, Float f, Function1 function1, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            animationSpec = animatable.i;
        }
        AnimationSpec animationSpec2 = animationSpec;
        Object objI = f;
        if ((i & 4) != 0) {
            objI = animatable.a.getB().i(animatable.c.h);
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        Object objD = animatable.d();
        TwoWayConverter twoWayConverter = animatable.a;
        return MutatorMutex.a(animatable.h, new Animatable$runAnimation$2(animatable, objI, new TargetBasedAnimation(animationSpec2, twoWayConverter, objD, obj, (AnimationVector) twoWayConverter.getA().i(objI)), animatable.c.lastFrameTimeNanos, function1, null), continuation);
    }

    public final Object c(Object obj) {
        if (!Intrinsics.a(this.l, this.j) || !Intrinsics.a(this.m, this.k)) {
            TwoWayConverter twoWayConverter = this.a;
            AnimationVector animationVector = (AnimationVector) twoWayConverter.getA().i(obj);
            int iB = animationVector.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (animationVector.a(i) < this.l.a(i) || animationVector.a(i) > this.m.a(i)) {
                    animationVector.e(i, RangesKt.b(animationVector.a(i), this.l.a(i), this.m.a(i)));
                    z = true;
                }
            }
            if (z) {
                return twoWayConverter.getB().i(animationVector);
            }
        }
        return obj;
    }

    public final Object d() {
        return this.c.g.getF();
    }

    public final Object e(Object obj, Continuation continuation) {
        Object objA = MutatorMutex.a(this.h, new Animatable$snapTo$2(this, obj, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object f(SuspendLambda suspendLambda) {
        Object objA = MutatorMutex.a(this.h, new Animatable$stop$2(this, null), suspendLambda);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public /* synthetic */ Animatable(Object obj, TwoWayConverter twoWayConverter, Object obj2, int i) {
        this(obj, twoWayConverter, (i & 4) != 0 ? null : obj2);
    }
}
