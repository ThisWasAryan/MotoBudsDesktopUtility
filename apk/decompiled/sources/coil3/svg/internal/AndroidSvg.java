package coil3.svg.internal;

import android.graphics.RectF;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.ExtrasKt;
import coil3.request.Options;
import coil3.svg.ImageRequests_androidKt;
import coil3.svg.SvgImage;
import com.caverock.androidsvg.RenderOptions;
import com.caverock.androidsvg.SVG;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/svg/internal/AndroidSvg;", "Lcoil3/svg/internal/Svg;", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AndroidSvg implements Svg {
    public final SVG a;
    public RenderOptions b;

    public AndroidSvg(SVG svg) {
        this.a = svg;
    }

    @Override // coil3.svg.internal.Svg
    public final void a(Options options) {
        String str = (String) ExtrasKt.b(options, ImageRequests_androidKt.a);
        if (str != null) {
            RenderOptions renderOptions = new RenderOptions();
            renderOptions.a(str);
            this.b = renderOptions;
        }
    }

    @Override // coil3.svg.internal.Svg
    public final float b() {
        return this.a.b();
    }

    @Override // coil3.svg.internal.Svg
    public final float c() {
        return this.a.d();
    }

    @Override // coil3.svg.internal.Svg
    public final void d(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        this.a.k(f, f2, fArr[2] - f, fArr[3] - f2);
    }

    @Override // coil3.svg.internal.Svg
    public final float[] e() {
        RectF rectFC = this.a.c();
        if (rectFC != null) {
            return new float[]{rectFC.left, rectFC.top, rectFC.right, rectFC.bottom};
        }
        return null;
    }

    @Override // coil3.svg.internal.Svg
    public final void f() {
        this.a.j();
    }

    @Override // coil3.svg.internal.Svg
    public final void g() {
        this.a.l();
    }

    @Override // coil3.svg.internal.Svg
    public final SvgImage h(int i, int i2) {
        return new SvgImage(this.a, this.b, i, i2);
    }
}
