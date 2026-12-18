package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VectorizedFloatAnimationSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {
    public final Animations a;
    public AnimationVector b;
    public AnimationVector c;
    public AnimationVector d;

    public VectorizedFloatAnimationSpec(final FloatAnimationSpec floatAnimationSpec) {
        this(new Animations() { // from class: androidx.compose.animation.core.VectorizedFloatAnimationSpec.1
            @Override // androidx.compose.animation.core.Animations
            public final FloatAnimationSpec get(int i) {
                return floatAnimationSpec;
            }
        });
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long b(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        IntProgressionIterator it = RangesKt.i(0, animationVector.b()).iterator();
        long jMax = 0;
        while (it.h) {
            int iNextInt = it.nextInt();
            jMax = Math.max(jMax, this.a.get(iNextInt).d(animationVector.a(iNextInt), animationVector2.a(iNextInt), animationVector3.a(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector c(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.c == null) {
            this.c = animationVector3.c();
        }
        AnimationVector animationVector4 = this.c;
        if (animationVector4 == null) {
            Intrinsics.f("velocityVector");
            throw null;
        }
        int iB = animationVector4.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector5 = this.c;
            if (i >= iB) {
                if (animationVector5 != null) {
                    return animationVector5;
                }
                Intrinsics.f("velocityVector");
                throw null;
            }
            if (animationVector5 == null) {
                Intrinsics.f("velocityVector");
                throw null;
            }
            animationVector5.e(i, this.a.get(i).c(j, animationVector.a(i), animationVector2.a(i), animationVector3.a(i)));
            i++;
        }
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector e(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.d == null) {
            this.d = animationVector3.c();
        }
        AnimationVector animationVector4 = this.d;
        if (animationVector4 == null) {
            Intrinsics.f("endVelocityVector");
            throw null;
        }
        int iB = animationVector4.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector5 = this.d;
            if (i >= iB) {
                if (animationVector5 != null) {
                    return animationVector5;
                }
                Intrinsics.f("endVelocityVector");
                throw null;
            }
            if (animationVector5 == null) {
                Intrinsics.f("endVelocityVector");
                throw null;
            }
            animationVector5.e(i, this.a.get(i).e(animationVector.a(i), animationVector2.a(i), animationVector3.a(i)));
            i++;
        }
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector f(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.b == null) {
            this.b = animationVector.c();
        }
        AnimationVector animationVector4 = this.b;
        if (animationVector4 == null) {
            Intrinsics.f("valueVector");
            throw null;
        }
        int iB = animationVector4.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector5 = this.b;
            if (i >= iB) {
                if (animationVector5 != null) {
                    return animationVector5;
                }
                Intrinsics.f("valueVector");
                throw null;
            }
            if (animationVector5 == null) {
                Intrinsics.f("valueVector");
                throw null;
            }
            animationVector5.e(i, this.a.get(i).f(j, animationVector.a(i), animationVector2.a(i), animationVector3.a(i)));
            i++;
        }
    }

    public VectorizedFloatAnimationSpec(Animations animations) {
        this.a = animations;
    }
}
