package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyStaggeredGridMeasuredItem implements LazyStaggeredGridItemInfo {
    public final int a;
    public final Object b;
    public final List c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final Object i;
    public final LazyStaggeredGridItemPlacementAnimator j;
    public boolean k = true;
    public final int l;
    public final int m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;

    public LazyStaggeredGridMeasuredItem(int i, Object obj, List list, boolean z, int i2, int i3, int i4, int i5, int i6, Object obj2, LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator) {
        Integer numValueOf;
        this.a = i;
        this.b = obj;
        this.c = list;
        this.d = z;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = obj2;
        this.j = lazyStaggeredGridItemPlacementAnimator;
        int i7 = 1;
        Integer num = null;
        if (!list.isEmpty()) {
            Placeable placeable = (Placeable) list.get(0);
            numValueOf = Integer.valueOf(z ? placeable.g : placeable.f);
            int size = list.size() - 1;
            if (1 <= size) {
                int i8 = 1;
                while (true) {
                    Placeable placeable2 = (Placeable) list.get(i8);
                    Integer numValueOf2 = Integer.valueOf(this.d ? placeable2.g : placeable2.f);
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i8 == size) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.l = iIntValue;
        int i9 = iIntValue + i2;
        this.m = i9 < 0 ? 0 : i9;
        List list2 = this.c;
        if (!list2.isEmpty()) {
            Placeable placeable3 = (Placeable) list2.get(0);
            Integer numValueOf3 = Integer.valueOf(this.d ? placeable3.f : placeable3.g);
            int size2 = list2.size() - 1;
            if (1 <= size2) {
                while (true) {
                    Placeable placeable4 = (Placeable) list2.get(i7);
                    Integer numValueOf4 = Integer.valueOf(this.d ? placeable4.f : placeable4.g);
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i7 == size2) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            num = numValueOf3;
        }
        if (num != null) {
            num.intValue();
        }
        this.n = -1;
        this.r = IntOffset.b;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getR() {
        return this.r;
    }

    public final int b(long j) {
        long j2;
        if (this.d) {
            int i = IntOffset.c;
            j2 = j & 4294967295L;
        } else {
            int i2 = IntOffset.c;
            j2 = j >> 32;
        }
        return (int) j2;
    }

    public final int c() {
        long j;
        long j2 = this.r;
        if (this.d) {
            int i = IntOffset.c;
            j = j2 & 4294967295L;
        } else {
            int i2 = IntOffset.c;
            j = j2 >> 32;
        }
        return (int) j;
    }

    public final void d(int i, int i2, int i3) {
        this.n = i3;
        this.o = -this.g;
        this.p = i3 + this.h;
        this.r = this.d ? IntOffsetKt.a(i2, i) : IntOffsetKt.a(i, i2);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: getIndex, reason: from getter */
    public final int getA() {
        return this.a;
    }
}
