package coil3.transition;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import coil3.Image_androidKt;
import coil3.decode.DataSource;
import coil3.request.ErrorResult;
import coil3.request.ImageResult;
import coil3.request.SuccessResult;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/transition/CrossfadeTransition;", "Lcoil3/transition/Transition;", "Factory", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CrossfadeTransition implements Transition {
    public final TransitionTarget a;
    public final ImageResult b;
    public final int c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/transition/CrossfadeTransition$Factory;", "Lcoil3/transition/Transition$Factory;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Factory implements Transition.Factory {
        @Override // coil3.transition.Transition.Factory
        public final Transition a(TransitionTarget transitionTarget, ImageResult imageResult) {
            if (imageResult instanceof SuccessResult) {
                return ((SuccessResult) imageResult).c == DataSource.f ? new NoneTransition(transitionTarget, imageResult) : new CrossfadeTransition(transitionTarget, imageResult, 0);
            }
            return new NoneTransition(transitionTarget, imageResult);
        }
    }

    public CrossfadeTransition(TransitionTarget transitionTarget, ImageResult imageResult, int i) {
        this.a = transitionTarget;
        this.b = imageResult;
        this.c = i;
        if (i > 0) {
            return;
        }
        j.x("durationMillis must be > 0.");
        throw null;
    }

    @Override // coil3.transition.Transition
    public final void a() {
        TransitionTarget transitionTarget = this.a;
        Drawable drawableC = transitionTarget.c();
        ImageResult imageResult = this.b;
        Image a = imageResult.getA();
        boolean z = imageResult instanceof SuccessResult;
        CrossfadeDrawable crossfadeDrawable = new CrossfadeDrawable(drawableC, a != null ? Image_androidKt.a(a, transitionTarget.d().getResources()) : null, imageResult.getB().q, this.c, (z && ((SuccessResult) imageResult).g) ? false : true);
        if (z) {
            transitionTarget.e(Image_androidKt.b(crossfadeDrawable));
        } else if (imageResult instanceof ErrorResult) {
            transitionTarget.a(Image_androidKt.b(crossfadeDrawable));
        } else {
            y5.d();
        }
    }
}
