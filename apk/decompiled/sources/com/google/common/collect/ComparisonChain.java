package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ComparisonChain {
    public static final ComparisonChain a = new AnonymousClass1();
    public static final ComparisonChain b = new InactiveComparisonChain(-1);
    public static final ComparisonChain c = new InactiveComparisonChain(1);

    /* JADX INFO: renamed from: com.google.common.collect.ComparisonChain$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends ComparisonChain {
        @Override // com.google.common.collect.ComparisonChain
        public final ComparisonChain a(Comparable comparable, Comparable comparable2) {
            int iCompareTo = comparable.compareTo(comparable2);
            if (iCompareTo < 0) {
                return ComparisonChain.b;
            }
            return iCompareTo > 0 ? ComparisonChain.c : ComparisonChain.a;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final int b() {
            return 0;
        }
    }

    public abstract ComparisonChain a(Comparable comparable, Comparable comparable2);

    public abstract int b();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class InactiveComparisonChain extends ComparisonChain {
        public final int d;

        public InactiveComparisonChain(int i) {
            this.d = i;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final int b() {
            return this.d;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final ComparisonChain a(Comparable comparable, Comparable comparable2) {
            return this;
        }
    }
}
