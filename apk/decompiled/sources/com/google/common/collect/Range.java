package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.errorprone.annotations.Immutable;
import defpackage.h9;
import defpackage.j;
import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Range<C extends Comparable> extends RangeGwtSerializationDependencies implements Predicate<C>, Serializable {
    public static final Range h = new Range(Cut.BelowAll.g, Cut.AboveAll.g);
    public final Cut f;
    public final Cut g;

    /* JADX INFO: renamed from: com.google.common.collect.Range$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LowerBoundFn implements Function<Range, Cut> {
        public static final LowerBoundFn f = new LowerBoundFn();

        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return ((Range) obj).f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RangeLexOrdering extends Ordering<Range<?>> implements Serializable {
        public static final Ordering f = new RangeLexOrdering();

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Range range = (Range) obj;
            Range range2 = (Range) obj2;
            return ComparisonChain.a.a(range.f, range2.f).a(range.g, range2.g).b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class UpperBoundFn implements Function<Range, Cut> {
        public static final UpperBoundFn f = new UpperBoundFn();

        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return ((Range) obj).g;
        }
    }

    public Range(Cut cut, Cut cut2) {
        cut.getClass();
        this.f = cut;
        cut2.getClass();
        this.g = cut2;
        if (cut.compareTo(cut2) > 0 || cut == Cut.AboveAll.g || cut2 == Cut.BelowAll.g) {
            StringBuilder sb = new StringBuilder(16);
            cut.c(sb);
            sb.append("..");
            cut2.d(sb);
            j.x("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static Range b(Comparable comparable, BoundType boundType) {
        int iOrdinal = boundType.ordinal();
        Cut.AboveAll aboveAll = Cut.AboveAll.g;
        if (iOrdinal == 0) {
            return new Range(new Cut.AboveValue(comparable), aboveAll);
        }
        if (iOrdinal == 1) {
            return new Range(Cut.a(comparable), aboveAll);
        }
        h9.q();
        return null;
    }

    public static Range f(Comparable comparable, BoundType boundType, Comparable comparable2, BoundType boundType2) {
        BoundType boundType3 = BoundType.f;
        return new Range(boundType == boundType3 ? new Cut.AboveValue(comparable) : Cut.a(comparable), boundType2 == boundType3 ? Cut.a(comparable2) : new Cut.AboveValue(comparable2));
    }

    public static Range g(Comparable comparable, BoundType boundType) {
        int iOrdinal = boundType.ordinal();
        Cut.BelowAll belowAll = Cut.BelowAll.g;
        if (iOrdinal == 0) {
            return new Range(belowAll, Cut.a(comparable));
        }
        if (iOrdinal == 1) {
            return new Range(belowAll, new Cut.AboveValue(comparable));
        }
        h9.q();
        return null;
    }

    public final boolean a(Comparable comparable) {
        comparable.getClass();
        return this.f.i(comparable) && !this.g.i(comparable);
    }

    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        return a((Comparable) obj);
    }

    public final boolean c() {
        return this.g != Cut.AboveAll.g;
    }

    public final Range d(Range range) {
        Cut cut = range.f;
        Cut cut2 = this.f;
        int iCompareTo = cut2.compareTo(cut);
        Cut cut3 = range.g;
        Cut cut4 = this.g;
        int iCompareTo2 = cut4.compareTo(cut3);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return range;
        }
        if (iCompareTo < 0) {
            cut2 = range.f;
        }
        if (iCompareTo2 <= 0) {
            cut3 = cut4;
        }
        Preconditions.f(cut2.compareTo(cut3) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, range);
        return new Range(cut2, cut3);
    }

    public final boolean e(Range range) {
        return this.f.compareTo(range.g) <= 0 && range.f.compareTo(this.g) <= 0;
    }

    @Override // com.google.common.base.Predicate
    public final boolean equals(Object obj) {
        if (obj instanceof Range) {
            Range range = (Range) obj;
            if (this.f.equals(range.f) && this.g.equals(range.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() * 31) + this.g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.f.c(sb);
        sb.append("..");
        this.g.d(sb);
        return sb.toString();
    }
}
