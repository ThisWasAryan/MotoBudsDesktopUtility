package androidx.compose.ui.unit;

import androidx.collection.SparseArrayCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/FontScaling;", "", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface FontScaling {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: B0 */
    float getG();

    default long d(float f) {
        SparseArrayCompat sparseArrayCompat = FontScaleConverterFactory.a;
        if (getG() < FontScaleConverterFactory.c || ((Boolean) FontScalingKt.a.getF()).booleanValue()) {
            return TextUnitKt.d(f / getG(), 4294967296L);
        }
        FontScaleConverter fontScaleConverterA = FontScaleConverterFactory.a(getG());
        return TextUnitKt.d(fontScaleConverterA != null ? fontScaleConverterA.a(f) : f / getG(), 4294967296L);
    }

    default float h(long j) {
        if (!TextUnitType.a(TextUnit.b(j), 4294967296L)) {
            j.m("Only Sp can convert to Px");
            return 0.0f;
        }
        SparseArrayCompat sparseArrayCompat = FontScaleConverterFactory.a;
        if (getG() < FontScaleConverterFactory.c || ((Boolean) FontScalingKt.a.getF()).booleanValue()) {
            return getG() * TextUnit.c(j);
        }
        FontScaleConverter fontScaleConverterA = FontScaleConverterFactory.a(getG());
        if (fontScaleConverterA != null) {
            return fontScaleConverterA.b(TextUnit.c(j));
        }
        return getG() * TextUnit.c(j);
    }
}
