package androidx.compose.ui.graphics.drawscope;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/graphics/drawscope/CanvasDrawScope$drawContext$1", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CanvasDrawScope$drawContext$1 implements DrawContext {
    public final CanvasDrawScopeKt$asDrawTransform$1 a = new CanvasDrawScopeKt$asDrawTransform$1(this);
    public final /* synthetic */ CanvasDrawScope b;

    public CanvasDrawScope$drawContext$1(CanvasDrawScope canvasDrawScope) {
        this.b = canvasDrawScope;
    }

    public final Canvas a() {
        return this.b.f.c;
    }

    public final long b() {
        return this.b.f.d;
    }

    public final void c(Canvas canvas) {
        this.b.f.c = canvas;
    }

    public final void d(Density density) {
        this.b.f.a = density;
    }

    public final void e(LayoutDirection layoutDirection) {
        this.b.f.b = layoutDirection;
    }

    public final void f(long j) {
        this.b.f.d = j;
    }
}
