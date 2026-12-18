package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/pager/PagerMeasureResult;", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PagerMeasureResult implements PagerLayoutInfo, MeasureResult {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final Orientation e;
    public final int f;
    public final int g;
    public final int h;
    public final MeasuredPage i;
    public final MeasuredPage j;
    public float k;
    public int l;
    public boolean m;
    public final boolean n;
    public final /* synthetic */ MeasureResult o;

    public PagerMeasureResult(List list, int i, int i2, int i3, Orientation orientation, int i4, int i5, int i6, MeasuredPage measuredPage, MeasuredPage measuredPage2, float f, int i7, boolean z, MeasureResult measureResult, boolean z2) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = orientation;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = measuredPage;
        this.j = measuredPage2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = z2;
        this.o = measureResult;
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getA() {
        return this.a;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: b */
    public final int getB() {
        return this.o.getB();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: c */
    public final int getA() {
        return this.o.getA();
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Orientation getE() {
        return this.e;
    }

    public final long e() {
        MeasureResult measureResult = this.o;
        return IntSizeKt.a(measureResult.getA(), measureResult.getB());
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: g */
    public final Map getA() {
        return this.o.getA();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void h() {
        this.o.h();
    }
}
