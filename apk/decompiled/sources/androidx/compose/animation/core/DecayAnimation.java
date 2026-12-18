package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/DecayAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/Animation;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DecayAnimation<T, V extends AnimationVector> implements Animation<T, V> {
    public final VectorizedDecayAnimationSpec a;
    public final TwoWayConverter b;
    public final Object c;
    public final AnimationVector d;
    public final AnimationVector e;
    public final AnimationVector f;
    public final Object g;
    public final long h;

    public DecayAnimation(DecayAnimationSpec decayAnimationSpec, TwoWayConverter twoWayConverter, Object obj, AnimationVector animationVector) {
        VectorizedDecayAnimationSpec vectorizedDecayAnimationSpecB = decayAnimationSpec.b();
        this.a = vectorizedDecayAnimationSpecB;
        this.b = twoWayConverter;
        this.c = obj;
        AnimationVector animationVector2 = (AnimationVector) twoWayConverter.getA().i(obj);
        this.d = animationVector2;
        this.e = AnimationVectorsKt.a(animationVector);
        VectorizedFloatDecaySpec vectorizedFloatDecaySpec = (VectorizedFloatDecaySpec) vectorizedDecayAnimationSpecB;
        this.g = twoWayConverter.getB().i(vectorizedFloatDecaySpec.d(animationVector2, animationVector));
        if (vectorizedFloatDecaySpec.c == null) {
            vectorizedFloatDecaySpec.c = animationVector2.c();
        }
        AnimationVector animationVector3 = vectorizedFloatDecaySpec.c;
        if (animationVector3 == null) {
            Intrinsics.f("velocityVector");
            throw null;
        }
        int iB = animationVector3.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            FloatDecayAnimationSpec floatDecayAnimationSpec = vectorizedFloatDecaySpec.a;
            animationVector2.getClass();
            jMax = Math.max(jMax, floatDecayAnimationSpec.d(animationVector.a(i)));
        }
        this.h = jMax;
        AnimationVector animationVectorA = AnimationVectorsKt.a(vectorizedFloatDecaySpec.b(jMax, animationVector2, animationVector));
        this.f = animationVectorA;
        int iB2 = animationVectorA.b();
        for (int i2 = 0; i2 < iB2; i2++) {
            AnimationVector animationVector4 = this.f;
            animationVector4.e(i2, RangesKt.b(animationVector4.a(i2), -this.a.getE(), this.a.getE()));
        }
    }

    @Override // androidx.compose.animation.core.Animation
    public final boolean a() {
        return false;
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
            return this.f;
        }
        return this.a.b(j, this.d, this.e);
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object f(long j) {
        if (e(j)) {
            return this.g;
        }
        return this.b.getB().i(this.a.c(j, this.d, this.e));
    }

    @Override // androidx.compose.animation.core.Animation
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getG() {
        return this.g;
    }
}
