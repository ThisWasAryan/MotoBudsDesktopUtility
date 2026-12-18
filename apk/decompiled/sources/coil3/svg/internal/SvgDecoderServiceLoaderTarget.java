package coil3.svg.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.svg.SvgDecoder;
import coil3.util.DecoderServiceLoaderTarget;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/svg/internal/SvgDecoderServiceLoaderTarget;", "Lcoil3/util/DecoderServiceLoaderTarget;", "<init>", "()V", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SvgDecoderServiceLoaderTarget implements DecoderServiceLoaderTarget {
    @Override // coil3.util.DecoderServiceLoaderTarget
    public final SvgDecoder.Factory a() {
        return new SvgDecoder.Factory();
    }
}
