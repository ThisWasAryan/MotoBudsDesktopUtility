package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {
    public final Ordering f;

    public NullsFirstOrdering(Ordering ordering) {
        this.f = ordering;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return this.f.compare(obj, obj2);
    }

    @Override // com.google.common.collect.Ordering
    public final Ordering d() {
        return this.f.d();
    }

    @Override // com.google.common.collect.Ordering
    public final Ordering e() {
        return this.f.e().d();
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.f.equals(((NullsFirstOrdering) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ 957692532;
    }

    public final String toString() {
        return this.f + ".nullsFirst()";
    }

    @Override // com.google.common.collect.Ordering
    public final Ordering c() {
        return this;
    }
}
