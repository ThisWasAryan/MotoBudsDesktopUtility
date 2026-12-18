package coil3.svg;

import android.graphics.Canvas;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import com.caverock.androidsvg.RenderOptions;
import com.caverock.androidsvg.SVG;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/svg/SvgImage;", "Lcoil3/Image;", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SvgImage implements Image {
    public final SVG a;
    public final RenderOptions b;
    public final int c;
    public final int d;

    public SvgImage(SVG svg, RenderOptions renderOptions, int i, int i2) {
        this.a = svg;
        this.b = renderOptions;
        this.c = i;
        this.d = i2;
    }

    @Override // coil3.Image
    public final long a() {
        return 2048L;
    }

    @Override // coil3.Image
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getD() {
        return this.d;
    }

    @Override // coil3.Image
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Override // coil3.Image
    public final boolean d() {
        return true;
    }

    @Override // coil3.Image
    public final void e(Canvas canvas) {
        this.a.g(canvas, this.b);
    }
}
