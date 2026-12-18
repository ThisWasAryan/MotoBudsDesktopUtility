package androidx.compose.ui.graphics.drawscope;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@DrawScopeMarker
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/unit/Density;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface DrawScope extends Density {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope$Companion;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    static void H(DrawScope drawScope, long j, long j2, long j3, float f, ColorFilter colorFilter, int i) {
        long j4 = (i & 2) != 0 ? Offset.b : j2;
        drawScope.a0(j, j4, (i & 4) != 0 ? v0(drawScope.t(), j4) : j3, (i & 8) != 0 ? 1.0f : f, Fill.a, (i & 32) != 0 ? null : colorFilter, (i & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void I0(DrawScope drawScope, long j, float f, long j2, DrawStyle drawStyle, int i, int i2) {
        if ((i2 & 4) != 0) {
            j2 = drawScope.h1();
        }
        drawScope.R(j, f, j2, (i2 & 16) != 0 ? Fill.a : drawStyle, (i2 & 64) != 0 ? 3 : i);
    }

    static void U(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        if ((i & 2) != 0) {
            j = Offset.b;
        }
        long j3 = j;
        drawScope.g1(brush, j3, (i & 4) != 0 ? v0(drawScope.t(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? Fill.a : drawStyle, (i & 32) != 0 ? null : colorFilter);
    }

    static void X0(ContentDrawScope contentDrawScope, Brush brush, long j, long j2, long j3, DrawStyle drawStyle, int i) {
        if ((i & 2) != 0) {
            j = Offset.b;
        }
        long j4 = j;
        contentDrawScope.x1(brush, j4, (i & 4) != 0 ? v0(contentDrawScope.t(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? Fill.a : drawStyle);
    }

    static void Z(DrawScope drawScope, ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2, int i3) {
        drawScope.k1(imageBitmap, (i3 & 2) != 0 ? IntOffset.b : j, j2, (i3 & 8) != 0 ? IntOffset.b : j3, (i3 & 16) != 0 ? j2 : j4, (i3 & 32) != 0 ? 1.0f : f, (i3 & 64) != 0 ? Fill.a : drawStyle, colorFilter, (i3 & 256) != 0 ? 3 : i, (i3 & 512) != 0 ? 1 : i2);
    }

    static /* synthetic */ void c0(DrawScope drawScope, Path path, Brush brush, float f, Stroke stroke, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i & 8) != 0) {
            drawStyle = Fill.a;
        }
        drawScope.a1(path, brush, f2, drawStyle, (i & 32) != 0 ? 3 : 0);
    }

    static void j1(ContentDrawScope contentDrawScope, ImageBitmap imageBitmap, BlendModeColorFilter blendModeColorFilter) {
        contentDrawScope.C1(imageBitmap, Offset.b, blendModeColorFilter);
    }

    static void l1(DrawScope drawScope, long j, long j2, long j3, long j4, DrawStyle drawStyle, int i) {
        drawScope.Y(j, (i & 2) != 0 ? Offset.b : j2, j3, j4, drawStyle);
    }

    static void u0(DrawScope drawScope, long j, float f, float f2, long j2, long j3, float f3, Stroke stroke, int i) {
        drawScope.O0(j, f, f2, j2, j3, (i & 64) != 0 ? 1.0f : f3, stroke);
    }

    static long v0(long j, long j2) {
        return SizeKt.a(Size.d(j) - Offset.d(j2), Size.b(j) - Offset.e(j2));
    }

    static /* synthetic */ void y(DrawScope drawScope, Path path, long j, float f, Stroke stroke, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i & 8) != 0) {
            drawStyle = Fill.a;
        }
        drawScope.P0(path, j, f2, drawStyle);
    }

    void C1(ImageBitmap imageBitmap, long j, BlendModeColorFilter blendModeColorFilter);

    /* JADX INFO: renamed from: N0 */
    CanvasDrawScope$drawContext$1 getG();

    void O0(long j, float f, float f2, long j2, long j3, float f3, Stroke stroke);

    void P0(Path path, long j, float f, DrawStyle drawStyle);

    void R(long j, float f, long j2, DrawStyle drawStyle, int i);

    void Y(long j, long j2, long j3, long j4, DrawStyle drawStyle);

    void a0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void a1(Path path, Brush brush, float f, DrawStyle drawStyle, int i);

    void g1(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter);

    LayoutDirection getLayoutDirection();

    default long h1() {
        return SizeKt.b(getG().b());
    }

    default void k1(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        Z(this, imageBitmap, j, j2, j3, j4, f, drawStyle, colorFilter, i, 0, 512);
    }

    void r1(Brush brush, long j, long j2, float f, float f2);

    default long t() {
        return getG().b();
    }

    void t1(long j, long j2, long j3, float f, int i, int i2);

    void x1(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle);
}
