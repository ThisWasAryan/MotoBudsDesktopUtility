package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyListMeasureResult implements LazyListLayoutInfo, MeasureResult {
    public final LazyListMeasuredItem a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final List g;
    public final int h;
    public final int i;
    public final int j;
    public final Orientation k;
    public final int l;
    public final int m;
    public final /* synthetic */ MeasureResult n;

    public LazyListMeasureResult(LazyListMeasuredItem lazyListMeasuredItem, int i, boolean z, float f, MeasureResult measureResult, float f2, boolean z2, List list, int i2, int i3, int i4, Orientation orientation, int i5, int i6) {
        this.a = lazyListMeasuredItem;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = z2;
        this.g = list;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = orientation;
        this.l = i5;
        this.m = i6;
        this.n = measureResult;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: b */
    public final int getB() {
        return this.n.getB();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: c */
    public final int getA() {
        return this.n.getA();
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Orientation getK() {
        return this.k;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getG() {
        return this.g;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public final long f() {
        MeasureResult measureResult = this.n;
        return IntSizeKt.a(measureResult.getA(), measureResult.getB());
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: g */
    public final Map getC() {
        return this.n.getC();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void h() {
        this.n.h();
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getL() {
        return this.l;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    public final int j() {
        return -this.h;
    }

    @Override // androidx.compose.foundation.lazy.LazyListLayoutInfo
    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getM() {
        return this.m;
    }

    public final boolean l(int i, boolean z) {
        LazyListMeasuredItem lazyListMeasuredItem;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        if (!this.f) {
            List list = this.g;
            if (!list.isEmpty() && (lazyListMeasuredItem = this.a) != null) {
                int i2 = lazyListMeasuredItem.q;
                int i3 = this.b - i;
                if (i3 >= 0 && i3 < i2) {
                    LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) CollectionsKt.w(list);
                    LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) CollectionsKt.E(list);
                    if (!lazyListMeasuredItem2.s && !lazyListMeasuredItem3.s) {
                        int i4 = lazyListMeasuredItem2.o;
                        int i5 = this.i;
                        int i6 = this.h;
                        if (i >= 0 ? Math.min(i6 - i4, i5 - lazyListMeasuredItem3.o) > i : Math.min((i4 + lazyListMeasuredItem2.q) - i6, (lazyListMeasuredItem3.o + lazyListMeasuredItem3.q) - i5) > (-i)) {
                            this.b -= i;
                            int size = list.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                LazyListMeasuredItem lazyListMeasuredItem4 = (LazyListMeasuredItem) list.get(i7);
                                int[] iArr = lazyListMeasuredItem4.w;
                                boolean z2 = lazyListMeasuredItem4.c;
                                if (!lazyListMeasuredItem4.s) {
                                    lazyListMeasuredItem4.o += i;
                                    int length = iArr.length;
                                    for (int i8 = 0; i8 < length; i8++) {
                                        if ((z2 && i8 % 2 == 1) || (!z2 && i8 % 2 == 0)) {
                                            iArr[i8] = iArr[i8] + i;
                                        }
                                    }
                                    if (z) {
                                        int size2 = lazyListMeasuredItem4.b.size();
                                        for (int i9 = 0; i9 < size2; i9++) {
                                            LazyListItemAnimator.ItemInfo itemInfo = (LazyListItemAnimator.ItemInfo) lazyListMeasuredItem4.n.a.get(lazyListMeasuredItem4.l);
                                            LazyLayoutAnimation lazyLayoutAnimation = (itemInfo == null || (lazyLayoutAnimationArr = itemInfo.a) == null) ? null : lazyLayoutAnimationArr[i9];
                                            if (lazyLayoutAnimation != null) {
                                                long j = lazyLayoutAnimation.d;
                                                int i10 = IntOffset.c;
                                                lazyLayoutAnimation.d = IntOffsetKt.a(z2 ? (int) (j >> 32) : ((int) (j >> 32)) + i, z2 ? ((int) (j & 4294967295L)) + i : (int) (j & 4294967295L));
                                            }
                                        }
                                    }
                                }
                            }
                            this.d = i;
                            if (!this.c && i > 0) {
                                this.c = true;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
