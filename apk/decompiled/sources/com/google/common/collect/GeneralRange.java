package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {
    public final Comparator f;
    public final boolean g;
    public final Object h;
    public final BoundType i;
    public final boolean j;
    public final Object k;
    public final BoundType l;

    public GeneralRange(Comparator comparator, boolean z, Object obj, BoundType boundType, boolean z2, Object obj2, BoundType boundType2) {
        comparator.getClass();
        this.f = comparator;
        this.g = z;
        this.j = z2;
        this.h = obj;
        boundType.getClass();
        this.i = boundType;
        this.k = obj2;
        boundType2.getClass();
        this.l = boundType2;
        if (z) {
            comparator.compare(obj, obj);
        }
        if (z2) {
            comparator.compare(obj2, obj2);
        }
        if (z && z2) {
            int iCompare = comparator.compare(obj, obj2);
            Preconditions.f(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", obj, obj2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.f;
                Preconditions.d((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    public final boolean a(Object obj) {
        return (d(obj) || c(obj)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GeneralRange b(GeneralRange generalRange) {
        boolean z;
        int iCompare;
        boolean z2;
        Object obj;
        int iCompare2;
        BoundType boundType;
        Object obj2;
        int iCompare3;
        BoundType boundType2 = generalRange.l;
        Object obj3 = generalRange.k;
        BoundType boundType3 = generalRange.i;
        Object obj4 = generalRange.h;
        Comparator comparator = generalRange.f;
        Comparator comparator2 = this.f;
        Preconditions.d(comparator2.equals(comparator));
        boolean z3 = generalRange.g;
        BoundType boundType4 = BoundType.f;
        boolean z4 = this.g;
        if (z4) {
            Object obj5 = this.h;
            if (!z3 || ((iCompare = comparator2.compare(obj5, obj4)) >= 0 && !(iCompare == 0 && boundType3 == boundType4))) {
                boundType3 = this.i;
                z = z4;
                obj4 = obj5;
            } else {
                z = z4;
            }
        } else {
            z = z3;
        }
        boolean z5 = generalRange.j;
        boolean z6 = this.j;
        if (z6) {
            Object obj6 = this.k;
            if (!z5 || ((iCompare2 = comparator2.compare(obj6, obj3)) <= 0 && !(iCompare2 == 0 && boundType2 == boundType4))) {
                boundType2 = this.l;
                z2 = z6;
                obj = obj6;
            } else {
                obj = obj3;
                z2 = z6;
            }
        } else {
            z2 = z5;
            obj = obj3;
        }
        if (z && z2 && ((iCompare3 = comparator2.compare(obj4, obj)) > 0 || (iCompare3 == 0 && boundType3 == boundType4 && boundType2 == boundType4))) {
            boundType2 = BoundType.g;
            boundType = boundType4;
            obj2 = obj;
        } else {
            boundType = boundType3;
            obj2 = obj4;
        }
        return new GeneralRange(this.f, z, obj2, boundType, z2, obj, boundType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Object obj) {
        if (!this.j) {
            return false;
        }
        int iCompare = this.f.compare(obj, this.k);
        return ((iCompare == 0) & (this.l == BoundType.f)) | (iCompare > 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(Object obj) {
        if (!this.g) {
            return false;
        }
        int iCompare = this.f.compare(obj, this.h);
        return ((iCompare == 0) & (this.i == BoundType.f)) | (iCompare < 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GeneralRange) {
            GeneralRange generalRange = (GeneralRange) obj;
            if (this.f.equals(generalRange.f) && this.g == generalRange.g && this.j == generalRange.j && this.i.equals(generalRange.i) && this.l.equals(generalRange.l) && Objects.a(this.h, generalRange.h) && Objects.a(this.k, generalRange.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, this.h, this.i, this.k, this.l});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        sb.append(":");
        BoundType boundType = this.i;
        BoundType boundType2 = BoundType.g;
        sb.append(boundType == boundType2 ? '[' : '(');
        sb.append(this.g ? this.h : "-∞");
        sb.append(',');
        sb.append(this.j ? this.k : "∞");
        sb.append(this.l == boundType2 ? ']' : ')');
        return sb.toString();
    }
}
