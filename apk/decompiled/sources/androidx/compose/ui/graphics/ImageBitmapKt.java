package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ImageBitmapKt {
    public static AndroidImageBitmap a(int i, int i2, int i3) {
        Rgb rgb = ColorSpaces.c;
        AndroidImageBitmap_androidKt.b(i3);
        return new AndroidImageBitmap(Api26Bitmap.b(i, i2, i3, true, rgb));
    }
}
