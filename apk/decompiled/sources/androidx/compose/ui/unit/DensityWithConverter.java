package androidx.compose.ui.unit;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/unit/DensityWithConverter;", "Landroidx/compose/ui/unit/Density;", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final /* data */ class DensityWithConverter implements Density {
    public final float f;
    public final float g;
    public final FontScaleConverter h;

    public DensityWithConverter(float f, float f2, FontScaleConverter fontScaleConverter) {
        this.f = f;
        this.g = f2;
        this.h = fontScaleConverter;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0, reason: from getter */
    public final float getG() {
        return this.g;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long d(float f) {
        return TextUnitKt.d(this.h.a(f), 4294967296L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DensityWithConverter)) {
            return false;
        }
        DensityWithConverter densityWithConverter = (DensityWithConverter) obj;
        return Float.compare(this.f, densityWithConverter.f) == 0 && Float.compare(this.g, densityWithConverter.g) == 0 && this.h.equals(densityWithConverter.h);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity, reason: from getter */
    public final float getF() {
        return this.f;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float h(long j) {
        if (TextUnitType.a(TextUnit.b(j), 4294967296L)) {
            return this.h.b(TextUnit.c(j));
        }
        j.m("Only Sp can convert to Px");
        return 0.0f;
    }

    public final int hashCode() {
        return this.h.hashCode() + e3.b(this.g, Float.hashCode(this.f) * 31, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f + ", fontScale=" + this.g + ", converter=" + this.h + ')';
    }
}
