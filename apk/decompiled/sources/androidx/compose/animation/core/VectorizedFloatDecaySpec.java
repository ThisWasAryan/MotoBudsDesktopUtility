package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatDecaySpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class VectorizedFloatDecaySpec<V extends AnimationVector> implements VectorizedDecayAnimationSpec<V> {
    public final FloatDecayAnimationSpec a;
    public AnimationVector b;
    public AnimationVector c;
    public AnimationVector d;
    public final float e;

    public VectorizedFloatDecaySpec(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        this.a = floatDecayAnimationSpec;
        this.e = floatDecayAnimationSpec.getA();
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getE() {
        return this.e;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final AnimationVector b(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.c == null) {
            this.c = animationVector.c();
        }
        AnimationVector animationVector3 = this.c;
        if (animationVector3 == null) {
            Intrinsics.f("velocityVector");
            throw null;
        }
        int iB = animationVector3.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector4 = this.c;
            if (i >= iB) {
                if (animationVector4 != null) {
                    return animationVector4;
                }
                Intrinsics.f("velocityVector");
                throw null;
            }
            if (animationVector4 == null) {
                Intrinsics.f("velocityVector");
                throw null;
            }
            animationVector.getClass();
            animationVector4.e(i, this.a.b(animationVector2.a(i), j));
            i++;
        }
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public final AnimationVector c(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.b == null) {
            this.b = animationVector.c();
        }
        AnimationVector animationVector3 = this.b;
        if (animationVector3 == null) {
            Intrinsics.f("valueVector");
            throw null;
        }
        int iB = animationVector3.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector4 = this.b;
            if (i >= iB) {
                if (animationVector4 != null) {
                    return animationVector4;
                }
                Intrinsics.f("valueVector");
                throw null;
            }
            if (animationVector4 == null) {
                Intrinsics.f("valueVector");
                throw null;
            }
            animationVector4.e(i, this.a.c(animationVector.a(i), animationVector2.a(i), j));
            i++;
        }
    }

    public final AnimationVector d(AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.d == null) {
            this.d = animationVector.c();
        }
        AnimationVector animationVector3 = this.d;
        if (animationVector3 == null) {
            Intrinsics.f("targetVector");
            throw null;
        }
        int iB = animationVector3.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector4 = this.d;
            if (i >= iB) {
                if (animationVector4 != null) {
                    return animationVector4;
                }
                Intrinsics.f("targetVector");
                throw null;
            }
            if (animationVector4 == null) {
                Intrinsics.f("targetVector");
                throw null;
            }
            animationVector4.e(i, this.a.e(animationVector.a(i), animationVector2.a(i)));
            i++;
        }
    }
}
