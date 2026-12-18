package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class VectorizedKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {
    public final LinkedHashMap a;
    public final int b;
    public AnimationVector c;
    public AnimationVector d;

    public VectorizedKeyframesSpec(LinkedHashMap linkedHashMap, int i) {
        this.a = linkedHashMap;
        this.b = i;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector c(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        long jA = VectorizedAnimationSpecKt.a(this, j / 1000000);
        if (jA <= 0) {
            return animationVector3;
        }
        AnimationVector animationVectorF = f((jA - 1) * 1000000, animationVector, animationVector2, animationVector3);
        AnimationVector animationVectorF2 = f(jA * 1000000, animationVector, animationVector2, animationVector3);
        if (this.c == null) {
            this.c = animationVector.c();
            this.d = animationVector.c();
        }
        int iB = animationVectorF.b();
        int i = 0;
        while (true) {
            AnimationVector animationVector4 = this.d;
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
            animationVector4.e(i, (animationVectorF.a(i) - animationVectorF2.a(i)) * 1000.0f);
            i++;
        }
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: d */
    public final int getA() {
        return 0;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector f(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int iA = (int) VectorizedAnimationSpecKt.a(this, j / 1000000);
        Integer numValueOf = Integer.valueOf(iA);
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(numValueOf)) {
            return (AnimationVector) ((Pair) MapsKt.c(Integer.valueOf(iA), linkedHashMap)).f;
        }
        int i = this.b;
        if (iA >= i) {
            return animationVector2;
        }
        if (iA <= 0) {
            return animationVector;
        }
        Easing easing = EasingKt.c;
        int i2 = 0;
        AnimationVector animationVector4 = animationVector;
        int i3 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Pair pair = (Pair) entry.getValue();
            if (iA > iIntValue && iIntValue >= i3) {
                animationVector4 = (AnimationVector) pair.f;
                easing = (Easing) pair.g;
                i3 = iIntValue;
            } else if (iA < iIntValue && iIntValue <= i) {
                animationVector2 = (AnimationVector) pair.f;
                i = iIntValue;
            }
        }
        float fA = easing.a((iA - i3) / (i - i3));
        if (this.c == null) {
            this.c = animationVector.c();
            this.d = animationVector.c();
        }
        int iB = animationVector4.b();
        while (true) {
            AnimationVector animationVector5 = this.c;
            if (i2 >= iB) {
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
            float fA2 = animationVector4.a(i2);
            float fA3 = animationVector2.a(i2);
            TwoWayConverter twoWayConverter = VectorConvertersKt.a;
            animationVector5.e(i2, (fA3 * fA) + ((1.0f - fA) * fA2));
            i2++;
        }
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getB() {
        return this.b;
    }
}
