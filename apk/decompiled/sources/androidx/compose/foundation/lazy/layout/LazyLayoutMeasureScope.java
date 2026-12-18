package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@ExperimentalFoundationApi
@SourceDebugExtension
public interface LazyLayoutMeasureScope extends MeasureScope {
    @Override // androidx.compose.ui.unit.FontScaling
    default long d(float f) {
        return TextUnitKt.d(f / getG(), 4294967296L);
    }

    @Override // androidx.compose.ui.unit.Density
    default long f(long j) {
        return j != Size.c ? DpKt.b(o(Size.d(j)), o(Size.b(j))) : DpSize.c;
    }

    List g0(long j, int i);

    @Override // androidx.compose.ui.unit.FontScaling
    default float h(long j) {
        if (TextUnitType.a(TextUnit.b(j), 4294967296L)) {
            return getG() * TextUnit.c(j);
        }
        j.m("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // androidx.compose.ui.unit.Density
    default long l(float f) {
        return TextUnitKt.d(f / (getF() * getG()), 4294967296L);
    }

    @Override // androidx.compose.ui.unit.Density
    default float n(int i) {
        return i / getF();
    }

    @Override // androidx.compose.ui.unit.Density
    default float o(float f) {
        return f / getF();
    }

    @Override // androidx.compose.ui.unit.Density
    default long w(long j) {
        return j != DpSize.c ? SizeKt.a(G0(DpSize.b(j)), G0(DpSize.a(j))) : Size.c;
    }
}
