package androidx.compose.ui.graphics.drawscope;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CanvasDrawScopeKt$asDrawTransform$1 implements DrawTransform {
    public final /* synthetic */ CanvasDrawScope$drawContext$1 a;

    public CanvasDrawScopeKt$asDrawTransform$1(CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1) {
        this.a = canvasDrawScope$drawContext$1;
    }

    public final void a(float f, float f2, float f3, float f4, int i) {
        this.a.a().o(f, f2, f3, f4, i);
    }

    public final void b(float f, float f2, float f3, float f4) {
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = this.a;
        Canvas canvasA = canvasDrawScope$drawContext$1.a();
        long jA = SizeKt.a(Size.d(canvasDrawScope$drawContext$1.b()) - (f3 + f), Size.b(canvasDrawScope$drawContext$1.b()) - (f4 + f2));
        if (Size.d(jA) < 0.0f || Size.b(jA) < 0.0f) {
            j.x("Width and height must be greater than or equal to zero");
        } else {
            canvasDrawScope$drawContext$1.f(jA);
            canvasA.p(f, f2);
        }
    }

    public final void c(float f, long j) {
        Canvas canvasA = this.a.a();
        canvasA.p(Offset.d(j), Offset.e(j));
        canvasA.d(f);
        canvasA.p(-Offset.d(j), -Offset.e(j));
    }

    public final void d(float f, float f2, long j) {
        Canvas canvasA = this.a.a();
        canvasA.p(Offset.d(j), Offset.e(j));
        canvasA.a(f, f2);
        canvasA.p(-Offset.d(j), -Offset.e(j));
    }

    public final void e(float f, float f2) {
        this.a.a().p(f, f2);
    }
}
