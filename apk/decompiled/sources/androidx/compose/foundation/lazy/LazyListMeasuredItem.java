package androidx.compose.foundation.lazy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyListMeasuredItem implements LazyListItemInfo {
    public final int a;
    public final List b;
    public final boolean c;
    public final Alignment.Horizontal d;
    public final Alignment.Vertical e;
    public final LayoutDirection f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public final Object l;
    public final Object m;
    public final LazyListItemAnimator n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public boolean s;
    public int t = Integer.MIN_VALUE;
    public int u;
    public int v;
    public final int[] w;

    public LazyListMeasuredItem(int i, List list, boolean z, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyListItemAnimator lazyListItemAnimator) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = horizontal;
        this.e = vertical;
        this.f = layoutDirection;
        this.g = z2;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = j;
        this.l = obj;
        this.m = obj2;
        this.n = lazyListItemAnimator;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Placeable placeable = (Placeable) list.get(i6);
            boolean z3 = this.c;
            i5 += z3 ? placeable.g : placeable.f;
            iMax = Math.max(iMax, !z3 ? placeable.g : placeable.f);
        }
        this.p = i5;
        int i7 = i5 + this.j;
        this.q = i7 >= 0 ? i7 : 0;
        this.r = iMax;
        this.w = new int[this.b.size() * 2];
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getP() {
        return this.p;
    }

    public final int b(long j) {
        long j2;
        if (this.c) {
            int i = IntOffset.c;
            j2 = j & 4294967295L;
        } else {
            int i2 = IntOffset.c;
            j2 = j >> 32;
        }
        return (int) j2;
    }

    public final long c(int i) {
        int i2 = i * 2;
        int[] iArr = this.w;
        return IntOffsetKt.a(iArr[i2], iArr[i2 + 1]);
    }

    public final void d(Placeable.PlacementScope placementScope, boolean z) {
        char c;
        long j;
        Function1 function1;
        int i;
        int i2;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        if (this.t == Integer.MIN_VALUE) {
            j.x("position() should be called first");
            return;
        }
        List list = this.b;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            Placeable placeable = (Placeable) list.get(i3);
            int i4 = this.u;
            boolean z2 = this.c;
            int i5 = i4 - (z2 ? placeable.g : placeable.f);
            int i6 = this.v;
            long jC = c(i3);
            LazyListItemAnimator.ItemInfo itemInfo = (LazyListItemAnimator.ItemInfo) this.n.a.get(this.l);
            LazyLayoutAnimation lazyLayoutAnimation = (itemInfo == null || (lazyLayoutAnimationArr = itemInfo.a) == null) ? null : lazyLayoutAnimationArr[i3];
            if (lazyLayoutAnimation != null) {
                if (z) {
                    lazyLayoutAnimation.j = jC;
                    c = ' ';
                    j = 4294967295L;
                } else {
                    j = 4294967295L;
                    if (!IntOffset.b(lazyLayoutAnimation.j, LazyLayoutAnimation.k)) {
                        jC = lazyLayoutAnimation.j;
                    }
                    long j2 = ((IntOffset) lazyLayoutAnimation.g.getF()).a;
                    c = ' ';
                    long jA = IntOffsetKt.a(((int) (jC >> 32)) + ((int) (j2 >> 32)), ((int) (jC & 4294967295L)) + ((int) (j2 & 4294967295L)));
                    if ((b(jC) <= i5 && b(jA) <= i5) || (b(jC) >= i6 && b(jA) >= i6)) {
                        lazyLayoutAnimation.a();
                    }
                    jC = jA;
                }
                function1 = lazyLayoutAnimation.i;
            } else {
                size = size;
                c = ' ';
                j = 4294967295L;
                list = list;
                function1 = LazyLayoutAnimationKt.b;
            }
            Function1 function2 = function1;
            long jA2 = jC;
            if (this.g) {
                int i7 = IntOffset.c;
                if (z2) {
                    i = (int) (jA2 >> c);
                } else {
                    i = (this.t - ((int) (jA2 >> c))) - (z2 ? placeable.g : placeable.f);
                }
                if (z2) {
                    i2 = (this.t - ((int) (jA2 & j))) - (z2 ? placeable.g : placeable.f);
                } else {
                    i2 = (int) (jA2 & j);
                }
                jA2 = IntOffsetKt.a(i, i2);
            }
            int i8 = IntOffset.c;
            long j3 = this.k;
            long jA3 = IntOffsetKt.a(((int) (jA2 >> c)) + ((int) (j3 >> c)), ((int) (jA2 & j)) + ((int) (j3 & j)));
            if (z2) {
                Placeable.PlacementScope.m(placementScope, placeable, jA3, function2, 2);
            } else {
                Placeable.PlacementScope.i(placementScope, placeable, jA3, function2, 2);
            }
            i3++;
            list = list;
            size = size;
        }
    }

    public final void e(int i, int i2, int i3) {
        int i4;
        this.o = i;
        boolean z = this.c;
        this.t = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Placeable placeable = (Placeable) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.w;
            if (z) {
                Alignment.Horizontal horizontal = this.d;
                if (horizontal == null) {
                    j.x("null horizontalAlignment when isVertical == true");
                    return;
                } else {
                    iArr[i6] = horizontal.a(placeable.f, i2, this.f);
                    iArr[i6 + 1] = i;
                    i4 = placeable.g;
                }
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                Alignment.Vertical vertical = this.e;
                if (vertical == null) {
                    j.x("null verticalAlignment when isVertical == false");
                    return;
                } else {
                    iArr[i7] = vertical.a(placeable.g, i3);
                    i4 = placeable.f;
                }
            }
            i += i4;
        }
        this.u = -this.h;
        this.v = this.t + this.i;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: getIndex, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final int getO() {
        return this.o;
    }
}
