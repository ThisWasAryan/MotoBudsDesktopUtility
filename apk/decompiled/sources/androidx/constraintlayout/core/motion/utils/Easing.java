package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Easing {
    public static final String[] b = {"standard", "accelerate", "decelerate", "linear"};
    public final String a = "identity";

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class CubicEasing extends Easing {
        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public final double a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > 0.01d) {
                d2 *= 0.5d;
                d3 = b(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double dB = b(d4);
            double d5 = d3 + d2;
            double dB2 = b(d5);
            double dC = c(d4);
            return (((d - dB) * (c(d5) - dC)) / (dB2 - dB)) + dC;
        }

        public final double b(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (0.0d * d3 * d * d) + (0.0d * d2 * d3 * d) + (d * d * d);
        }

        public final double c(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (0.0d * d3 * d * d) + (0.0d * d2 * d3 * d) + (d * d * d);
        }
    }

    public final String toString() {
        return this.a;
    }

    public double a(double d) {
        return d;
    }
}
