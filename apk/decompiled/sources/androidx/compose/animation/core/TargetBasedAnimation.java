package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/TargetBasedAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/Animation;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TargetBasedAnimation<T, V extends AnimationVector> implements Animation<T, V> {
    public final VectorizedAnimationSpec a;
    public final TwoWayConverter b;
    public final Object c;
    public final Object d;
    public final AnimationVector e;
    public final AnimationVector f;
    public final AnimationVector g;
    public final long h;
    public final AnimationVector i;

    public TargetBasedAnimation(AnimationSpec animationSpec, TwoWayConverter twoWayConverter, Object obj, Object obj2, AnimationVector animationVector) {
        VectorizedAnimationSpec vectorizedAnimationSpecA = animationSpec.a(twoWayConverter);
        this.a = vectorizedAnimationSpecA;
        this.b = twoWayConverter;
        this.c = obj;
        this.d = obj2;
        AnimationVector animationVector2 = (AnimationVector) twoWayConverter.getA().i(obj);
        this.e = animationVector2;
        AnimationVector animationVector3 = (AnimationVector) twoWayConverter.getA().i(obj2);
        this.f = animationVector3;
        AnimationVector animationVectorA = animationVector != null ? AnimationVectorsKt.a(animationVector) : ((AnimationVector) twoWayConverter.getA().i(obj)).c();
        this.g = animationVectorA;
        this.h = vectorizedAnimationSpecA.b(animationVector2, animationVector3, animationVectorA);
        this.i = vectorizedAnimationSpecA.e(animationVector2, animationVector3, animationVectorA);
    }

    @Override // androidx.compose.animation.core.Animation
    public final boolean a() {
        return this.a.a();
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getH() {
        return this.h;
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TwoWayConverter getB() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.Animation
    public final AnimationVector d(long j) {
        if (e(j)) {
            return this.i;
        }
        return this.a.c(j, this.e, this.f, this.g);
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object f(long j) {
        if (e(j)) {
            return this.d;
        }
        AnimationVector animationVectorF = this.a.f(j, this.e, this.f, this.g);
        int iB = animationVectorF.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(animationVectorF.a(i))) {
                throw new IllegalStateException(("AnimationVector cannot contain a NaN. " + animationVectorF + ". Animation: " + this + ", playTimeNanos: " + j).toString());
            }
        }
        return this.b.getB().i(animationVectorF);
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getD() {
        return this.d;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.c + " -> " + this.d + ",initial velocity: " + this.g + ", duration: " + (this.h / 1000000) + " ms,animationSpec: " + this.a;
    }
}
