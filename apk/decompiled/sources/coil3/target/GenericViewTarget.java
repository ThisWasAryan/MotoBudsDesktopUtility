package coil3.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import coil3.Image;
import coil3.Image_androidKt;
import coil3.transition.TransitionTarget;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcoil3/target/GenericViewTarget;", "Landroid/view/View;", "T", "Lcoil3/target/ViewTarget;", "Lcoil3/transition/TransitionTarget;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public abstract class GenericViewTarget<T extends View> implements ViewTarget<T>, TransitionTarget, DefaultLifecycleObserver {
    public boolean f;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void G(LifecycleOwner lifecycleOwner) {
        this.f = true;
        h();
    }

    @Override // coil3.target.Target
    public final void a(Image image) {
        j(image);
    }

    @Override // coil3.target.Target
    public final void b(Image image) {
        j(image);
    }

    @Override // coil3.transition.TransitionTarget
    public abstract Drawable c();

    @Override // coil3.target.Target
    public final void e(Image image) {
        j(image);
    }

    public abstract void g(Drawable drawable);

    public final void h() {
        Object objC = c();
        Animatable animatable = objC instanceof Animatable ? (Animatable) objC : null;
        if (animatable == null) {
            return;
        }
        if (this.f) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void j(Image image) {
        Drawable drawableA = image != null ? Image_androidKt.a(image, ((ImageViewTarget) this).g.getResources()) : null;
        Object objC = c();
        Animatable animatable = objC instanceof Animatable ? (Animatable) objC : null;
        if (animatable != null) {
            animatable.stop();
        }
        g(drawableA);
        h();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void s(LifecycleOwner lifecycleOwner) {
        this.f = false;
        h();
    }
}
