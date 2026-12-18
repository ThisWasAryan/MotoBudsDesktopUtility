package androidx.compose.ui.unit;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface Density extends FontScaling {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    default float G0(float f) {
        return getDensity() * f;
    }

    default int U0(long j) {
        return MathKt.b(p1(j));
    }

    default int b1(float f) {
        float fG0 = G0(f);
        if (Float.isInfinite(fG0)) {
            return Integer.MAX_VALUE;
        }
        return MathKt.b(fG0);
    }

    default long f(long j) {
        return j != Size.c ? DpKt.b(o(Size.d(j)), o(Size.b(j))) : DpSize.c;
    }

    float getDensity();

    default long l(float f) {
        return d(o(f));
    }

    default float n(int i) {
        return i / getDensity();
    }

    default float o(float f) {
        return f / getDensity();
    }

    default float p1(long j) {
        if (TextUnitType.a(TextUnit.b(j), 4294967296L)) {
            return G0(h(j));
        }
        j.m("Only Sp can convert to Px");
        return 0.0f;
    }

    default long w(long j) {
        return j != DpSize.c ? SizeKt.a(G0(DpSize.b(j)), G0(DpSize.a(j))) : Size.c;
    }
}
