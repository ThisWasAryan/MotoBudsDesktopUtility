package androidx.compose.ui.graphics.painter;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/painter/BrushPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class BrushPainter extends Painter {
    public float f;
    public ColorFilter g;

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.f = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(ColorFilter colorFilter) {
        this.g = colorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long c() {
        throw null;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope) {
        DrawScope.U(drawScope, null, 0L, 0L, this.f, null, this.g, 86);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof BrushPainter);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "BrushPainter(brush=null)";
    }
}
