package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Schlick extends Easing {
    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public final double a(double d) {
        if (d < 0.0d) {
            return (0.0d * d) / (((0.0d - d) * 0.0d) + d);
        }
        return ((d - 1.0d) * (1.0d - 0.0d)) / ((1.0d - d) - ((0.0d - d) * 0.0d));
    }
}
