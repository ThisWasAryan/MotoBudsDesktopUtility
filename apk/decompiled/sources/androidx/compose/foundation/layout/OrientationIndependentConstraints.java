package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "", "value", "Landroidx/compose/ui/unit/Constraints;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@JvmInline
@SourceDebugExtension
public final class OrientationIndependentConstraints {
    public static long a(long j, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.f;
        return ConstraintsKt.a(layoutOrientation == layoutOrientation2 ? Constraints.k(j) : Constraints.j(j), layoutOrientation == layoutOrientation2 ? Constraints.i(j) : Constraints.h(j), layoutOrientation == layoutOrientation2 ? Constraints.j(j) : Constraints.k(j), layoutOrientation == layoutOrientation2 ? Constraints.h(j) : Constraints.i(j));
    }

    public static long b(int i, int i2, int i3, long j) {
        if ((i3 & 2) != 0) {
            i2 = Constraints.i(j);
        }
        return ConstraintsKt.a(i, i2, (i3 & 4) != 0 ? Constraints.j(j) : 0, Constraints.h(j));
    }

    public static final long c(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.f ? ConstraintsKt.a(Constraints.k(j), Constraints.i(j), Constraints.j(j), Constraints.h(j)) : ConstraintsKt.a(Constraints.j(j), Constraints.h(j), Constraints.k(j), Constraints.i(j));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OrientationIndependentConstraints) && Constraints.c(0L, 0L);
    }

    public final int hashCode() {
        return Long.hashCode(0L);
    }

    public final String toString() {
        return "OrientationIndependentConstraints(value=" + ((Object) Constraints.l(0L)) + ')';
    }
}
