package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {
    public final Comparable f;

    /* JADX INFO: renamed from: com.google.common.collect.Cut$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AboveAll extends Cut<Comparable<?>> {
        public static final AboveAll g = new AboveAll("");

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: b */
        public final int compareTo(Cut cut) {
            return cut == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public final void c(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public final int compareTo(Object obj) {
            return ((Cut) obj) == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public final void d(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.Cut
        public final Comparable e() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        public final Comparable h() {
            throw null;
        }

        @Override // com.google.common.collect.Cut
        public final int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        public final boolean i(Comparable comparable) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        public final Comparable j() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public final BoundType k() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public final BoundType l() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public final Cut m() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public final Cut n() {
            throw new IllegalStateException();
        }

        public final String toString() {
            return "+∞";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BelowAll extends Cut<Comparable<?>> {
        public static final BelowAll g = new BelowAll("");

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: b */
        public final int compareTo(Cut cut) {
            return cut == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public final void c(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public final int compareTo(Object obj) {
            return ((Cut) obj) == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public final void d(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public final Comparable e() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        public final Comparable h() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public final int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        public final boolean i(Comparable comparable) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        public final Comparable j() {
            throw null;
        }

        @Override // com.google.common.collect.Cut
        public final BoundType k() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public final BoundType l() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public final Cut m() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public final Cut n() {
            throw new AssertionError("this statement should be unreachable");
        }

        public final String toString() {
            return "-∞";
        }
    }

    public Cut(Comparable comparable) {
        this.f = comparable;
    }

    public static BelowValue a(Comparable comparable) {
        comparable.getClass();
        return new BelowValue(comparable);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Cut cut) {
        if (cut == BelowAll.g) {
            return 1;
        }
        if (cut == AboveAll.g) {
            return -1;
        }
        Comparable comparable = cut.f;
        Range range = Range.h;
        int iCompareTo = this.f.compareTo(comparable);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        boolean z = this instanceof AboveValue;
        if (z == (cut instanceof AboveValue)) {
            return 0;
        }
        return z ? 1 : -1;
    }

    public abstract void c(StringBuilder sb);

    public abstract void d(StringBuilder sb);

    public Comparable e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Cut) {
            try {
                if (compareTo((Cut) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract Comparable h();

    public abstract int hashCode();

    public abstract boolean i(Comparable comparable);

    public abstract Comparable j();

    public abstract BoundType k();

    public abstract BoundType l();

    public abstract Cut m();

    public abstract Cut n();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AboveValue<C extends Comparable> extends Cut<C> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AboveValue(Comparable comparable) {
            super(comparable);
            comparable.getClass();
        }

        @Override // com.google.common.collect.Cut
        public final void c(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f);
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public final void d(StringBuilder sb) {
            sb.append(this.f);
            sb.append(']');
        }

        @Override // com.google.common.collect.Cut
        public final Comparable h() {
            return this.f;
        }

        @Override // com.google.common.collect.Cut
        public final int hashCode() {
            return ~this.f.hashCode();
        }

        @Override // com.google.common.collect.Cut
        public final boolean i(Comparable comparable) {
            Range range = Range.h;
            return this.f.compareTo(comparable) < 0;
        }

        @Override // com.google.common.collect.Cut
        public final Comparable j() {
            throw null;
        }

        @Override // com.google.common.collect.Cut
        public final BoundType k() {
            return BoundType.f;
        }

        @Override // com.google.common.collect.Cut
        public final BoundType l() {
            return BoundType.g;
        }

        @Override // com.google.common.collect.Cut
        public final Cut m() {
            throw null;
        }

        public final String toString() {
            return "/" + this.f + "\\";
        }

        @Override // com.google.common.collect.Cut
        public final Cut n() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BelowValue<C extends Comparable> extends Cut<C> {
        @Override // com.google.common.collect.Cut
        public final void c(StringBuilder sb) {
            sb.append('[');
            sb.append(this.f);
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public final void d(StringBuilder sb) {
            sb.append(this.f);
            sb.append(')');
        }

        @Override // com.google.common.collect.Cut
        public final Comparable h() {
            throw null;
        }

        @Override // com.google.common.collect.Cut
        public final int hashCode() {
            return this.f.hashCode();
        }

        @Override // com.google.common.collect.Cut
        public final boolean i(Comparable comparable) {
            Range range = Range.h;
            return this.f.compareTo(comparable) <= 0;
        }

        @Override // com.google.common.collect.Cut
        public final Comparable j() {
            return this.f;
        }

        @Override // com.google.common.collect.Cut
        public final BoundType k() {
            return BoundType.g;
        }

        @Override // com.google.common.collect.Cut
        public final BoundType l() {
            return BoundType.f;
        }

        @Override // com.google.common.collect.Cut
        public final Cut n() {
            throw null;
        }

        public final String toString() {
            return "\\" + this.f + "/";
        }

        @Override // com.google.common.collect.Cut
        public final Cut m() {
            return this;
        }
    }
}
