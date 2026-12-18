package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/graphics/colorspace/Connector$Companion$identity$1", "Landroidx/compose/ui/graphics/colorspace/Connector;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class Connector$Companion$identity$1 extends Connector {
    @Override // androidx.compose.ui.graphics.colorspace.Connector
    public final long a(float f, float f2, float f3, float f4) {
        return ColorKt.a(f, f2, f3, f4, this.a);
    }
}
