package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.MeasurePolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ColumnKt {
    public static final RowColumnMeasurePolicy a = new RowColumnMeasurePolicy(LayoutOrientation.g, null, Arrangement.c, 0.0f, new CrossAxisAlignment.HorizontalCrossAxisAlignment(Alignment.Companion.k));

    public static final MeasurePolicy a(Arrangement.Vertical vertical, BiasAlignment.Horizontal horizontal, Composer composer) {
        MeasurePolicy measurePolicy;
        composer.e(1089876336);
        if (vertical.equals(Arrangement.c) && horizontal.equals(Alignment.Companion.k)) {
            measurePolicy = a;
        } else {
            composer.e(511388516);
            boolean zI = composer.I(vertical) | composer.I(horizontal);
            Object objF = composer.f();
            if (zI || objF == Composer.Companion.a) {
                RowColumnMeasurePolicy rowColumnMeasurePolicy = new RowColumnMeasurePolicy(LayoutOrientation.g, null, vertical, vertical.getD(), new CrossAxisAlignment.HorizontalCrossAxisAlignment(horizontal));
                composer.C(rowColumnMeasurePolicy);
                objF = rowColumnMeasurePolicy;
            }
            composer.G();
            measurePolicy = (MeasurePolicy) objF;
        }
        composer.G();
        return measurePolicy;
    }
}
