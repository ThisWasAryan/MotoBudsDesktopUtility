package androidx.transition;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {
    @Override // androidx.transition.PathMotion
    public final Path a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        Math.sqrt((f6 * f6) + (f5 * f5));
        Math.atan2(f6, f5);
        throw null;
    }
}
