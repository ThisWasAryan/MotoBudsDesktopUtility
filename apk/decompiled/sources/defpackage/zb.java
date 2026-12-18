package defpackage;

import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zb implements DoubleFunction {
    public final /* synthetic */ int f;
    public final /* synthetic */ Rgb g;

    public /* synthetic */ zb(Rgb rgb, int i) {
        this.f = i;
        this.g = rgb;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double d(double d) {
        int i = this.f;
        Rgb rgb = this.g;
        switch (i) {
            case 0:
                return RangesKt.a(rgb.k.d(d), rgb.e, rgb.f);
            default:
                return rgb.n.d(RangesKt.a(d, rgb.e, rgb.f));
        }
    }
}
