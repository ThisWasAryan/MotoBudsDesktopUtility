package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class LazyLayoutMeasureScopeImpl implements LazyLayoutMeasureScope, MeasureScope {
    public final LazyLayoutItemContentFactory f;
    public final SubcomposeMeasureScope g;
    public final LazyLayoutItemProvider h;
    public final HashMap i = new HashMap();

    public LazyLayoutMeasureScopeImpl(LazyLayoutItemContentFactory lazyLayoutItemContentFactory, SubcomposeMeasureScope subcomposeMeasureScope) {
        this.f = lazyLayoutItemContentFactory;
        this.g = subcomposeMeasureScope;
        this.h = (LazyLayoutItemProvider) ((LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1) lazyLayoutItemContentFactory.b).invoke();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getH() {
        return this.g.getH();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean D0() {
        return this.g.D0();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float G0(float f) {
        return this.g.G0(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int U0(long j) {
        return this.g.U0(j);
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult V(int i, int i2, Map map, Function1 function1) {
        return this.g.V(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int b1(float f) {
        return this.g.b1(f);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.FontScaling
    public final long d(float f) {
        return this.g.d(f);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final long f(long j) {
        return this.g.f(j);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope
    public final List g0(long j, int i) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.i;
        List list = (List) map.get(numValueOf);
        if (list != null) {
            return list;
        }
        LazyLayoutItemProvider lazyLayoutItemProvider = this.h;
        Object objD = lazyLayoutItemProvider.d(i);
        List listF = this.g.F(objD, this.f.a(objD, i, lazyLayoutItemProvider.e(i)));
        int size = listF.size();
        ArrayList arrayList = new ArrayList(size);
        int iD = 0;
        while (iD < size) {
            iD = l.d((Measurable) listF.get(iD), j, arrayList, iD, 1);
        }
        map.put(Integer.valueOf(i), arrayList);
        return arrayList;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getG() {
        return this.g.getG();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: getLayoutDirection */
    public final LayoutDirection getF() {
        return this.g.getF();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.FontScaling
    public final float h(long j) {
        return this.g.h(j);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final long l(float f) {
        return this.g.l(f);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final float n(int i) {
        return this.g.n(i);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final float o(float f) {
        return this.g.o(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float p1(long j) {
        return this.g.p1(j);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final long w(long j) {
        return this.g.w(j);
    }
}
