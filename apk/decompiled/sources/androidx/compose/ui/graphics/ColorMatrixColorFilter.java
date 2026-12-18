package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.j;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrixColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ColorMatrixColorFilter extends ColorFilter {
    public float[] b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ColorMatrixColorFilter) {
            float[] fArrA = this.b;
            ColorMatrixFilterHelper colorMatrixFilterHelper = ColorMatrixFilterHelper.a;
            if (fArrA == null) {
                android.graphics.ColorFilter colorFilter = this.a;
                if (!(colorFilter instanceof android.graphics.ColorMatrixColorFilter)) {
                    j.x("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
                    return false;
                }
                fArrA = colorMatrixFilterHelper.a((android.graphics.ColorMatrixColorFilter) colorFilter);
                this.b = fArrA;
            }
            ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) obj;
            float[] fArrA2 = colorMatrixColorFilter.b;
            if (fArrA2 == null) {
                android.graphics.ColorFilter colorFilter2 = colorMatrixColorFilter.a;
                if (!(colorFilter2 instanceof android.graphics.ColorMatrixColorFilter)) {
                    j.x("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
                    return false;
                }
                fArrA2 = colorMatrixFilterHelper.a((android.graphics.ColorMatrixColorFilter) colorFilter2);
                colorMatrixColorFilter.b = fArrA2;
            }
            if (Arrays.equals(fArrA, fArrA2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float[] fArr = this.b;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.b;
        if (fArr == null) {
            str = "null";
        } else {
            str = "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
