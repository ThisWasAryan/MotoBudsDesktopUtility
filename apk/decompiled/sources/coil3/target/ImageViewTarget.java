package coil3.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcoil3/target/ImageViewTarget;", "Lcoil3/target/GenericViewTarget;", "Landroid/widget/ImageView;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public class ImageViewTarget extends GenericViewTarget<ImageView> {
    public final MotoBudsImageView g;

    public ImageViewTarget(MotoBudsImageView motoBudsImageView) {
        this.g = motoBudsImageView;
    }

    @Override // coil3.target.GenericViewTarget, coil3.transition.TransitionTarget
    public final Drawable c() {
        return this.g.getDrawable();
    }

    @Override // coil3.target.ViewTarget, coil3.transition.TransitionTarget
    public final View d() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageViewTarget) && this.g == ((ImageViewTarget) obj).g;
    }

    @Override // coil3.target.GenericViewTarget
    public final void g(Drawable drawable) {
        this.g.setImageDrawable(drawable);
    }

    public final int hashCode() {
        return this.g.hashCode();
    }

    public final String toString() {
        return "ImageViewTarget(view=" + this.g + ')';
    }
}
