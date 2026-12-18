package androidx.compose.animation;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.TransformOrigin;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/Scale;", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class Scale {
    public final float a;
    public final long b;
    public final TweenSpec c;

    public Scale(float f, long j, TweenSpec tweenSpec) {
        this.a = f;
        this.b = j;
        this.c = tweenSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scale) {
            Scale scale = (Scale) obj;
            if (Float.compare(this.a, scale.a) == 0) {
                long j = scale.b;
                int i = TransformOrigin.c;
                if (this.b == j && this.c.equals(scale.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = TransformOrigin.c;
        return this.c.hashCode() + l.b(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) TransformOrigin.a(this.b)) + ", animationSpec=" + this.c + ')';
    }
}
