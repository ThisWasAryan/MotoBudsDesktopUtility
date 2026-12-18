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
public final class RowKt {
    public static final RowColumnMeasurePolicy a = new RowColumnMeasurePolicy(LayoutOrientation.f, Arrangement.a, null, 0.0f, new CrossAxisAlignment.VerticalCrossAxisAlignment(Alignment.Companion.h));

    public static final MeasurePolicy a(Arrangement.Horizontal horizontal, BiasAlignment.Vertical vertical, Composer composer) {
        MeasurePolicy measurePolicy;
        composer.e(-837807694);
        if (horizontal.equals(Arrangement.a) && vertical.equals(Alignment.Companion.h)) {
            measurePolicy = a;
        } else {
            composer.e(511388516);
            boolean zI = composer.I(horizontal) | composer.I(vertical);
            Object objF = composer.f();
            if (zI || objF == Composer.Companion.a) {
                RowColumnMeasurePolicy rowColumnMeasurePolicy = new RowColumnMeasurePolicy(LayoutOrientation.f, horizontal, null, horizontal.getD(), new CrossAxisAlignment.VerticalCrossAxisAlignment(vertical));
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
