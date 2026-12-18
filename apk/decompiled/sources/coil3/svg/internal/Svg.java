package coil3.svg.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.request.Options;
import coil3.svg.SvgImage;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcoil3/svg/internal/Svg;", "", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public interface Svg {
    void a(Options options);

    float b();

    float c();

    void d(float[] fArr);

    float[] e();

    void f();

    void g();

    SvgImage h(int i, int i2);
}
