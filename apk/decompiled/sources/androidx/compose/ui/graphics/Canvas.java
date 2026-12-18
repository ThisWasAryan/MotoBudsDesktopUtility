package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Canvas;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface Canvas {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    void a(float f, float f2);

    void b(Rect rect, Paint paint);

    void c(long j, long j2, Paint paint);

    void d(float f);

    void e(float f, float f2, float f3, float f4, Paint paint);

    void f(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, Paint paint);

    void g(ImageBitmap imageBitmap, long j, Paint paint);

    void h(float f, float f2, float f3, float f4, float f5, float f6, Paint paint);

    void i();

    void j();

    void k(Path path);

    void l(float[] fArr);

    void m(Path path, Paint paint);

    default void n(Rect rect, Paint paint) {
        e(rect.a, rect.b, rect.c, rect.d, paint);
    }

    void o(float f, float f2, float f3, float f4, int i);

    void p(float f, float f2);

    default void q(Rect rect) {
        o(rect.a, rect.b, rect.c, rect.d, 1);
    }

    void r();

    void s(float f, long j, Paint paint);

    void t();

    void u(float f, float f2, float f3, float f4, float f5, float f6, Paint paint);
}
