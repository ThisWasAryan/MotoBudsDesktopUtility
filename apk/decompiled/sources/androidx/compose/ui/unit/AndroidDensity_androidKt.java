package androidx.compose.ui.unit;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidDensity_androidKt {
    public static final Density a(Context context) {
        FontScaleConverter fontScaleConverterA;
        float f = context.getResources().getConfiguration().fontScale;
        if (((Boolean) FontScalingKt.a.getF()).booleanValue() || (fontScaleConverterA = FontScaleConverterFactory.a(f)) == null) {
            fontScaleConverterA = new LinearFontScaleConverter(f);
        }
        return new DensityWithConverter(context.getResources().getDisplayMetrics().density, f, fontScaleConverterA);
    }
}
