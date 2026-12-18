package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.util.Utils_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/DrawableImage;", "Lcoil3/Image;", "SizeProvider", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class DrawableImage implements Image {
    public final Drawable a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcoil3/DrawableImage$SizeProvider;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface SizeProvider {
        long a();
    }

    public DrawableImage(Drawable drawable) {
        this.a = drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // coil3.Image
    public final long a() {
        Drawable drawable = this.a;
        long jA = drawable instanceof SizeProvider ? ((SizeProvider) drawable).a() : ((long) Utils_androidKt.b(drawable)) * 4 * ((long) Utils_androidKt.a(drawable));
        if (jA < 0) {
            return 0L;
        }
        return jA;
    }

    @Override // coil3.Image
    public final int b() {
        return Utils_androidKt.a(this.a);
    }

    @Override // coil3.Image
    public final int c() {
        return Utils_androidKt.b(this.a);
    }

    @Override // coil3.Image
    public final boolean d() {
        return false;
    }

    @Override // coil3.Image
    public final void e(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawableImage) && Intrinsics.a(this.a, ((DrawableImage) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}
