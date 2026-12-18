package coil3.size;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcoil3/size/ViewSizeResolver;", "Landroid/view/View;", "T", "Lcoil3/size/SizeResolver;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface ViewSizeResolver<T extends View> extends SizeResolver {
    static Dimension f(int i, int i2, int i3) {
        if (i == -2) {
            return Dimension.Undefined.a;
        }
        int i4 = i - i3;
        if (i4 > 0) {
            if (i4 > 0) {
                return new Dimension.Pixels(i4);
            }
            j.x("px must be > 0.");
            return null;
        }
        int i5 = i2 - i3;
        if (i5 > 0) {
            if (i5 > 0) {
                return new Dimension.Pixels(i5);
            }
            j.x("px must be > 0.");
        }
        return null;
    }

    default Size a() {
        Dimension dimensionB;
        Dimension dimensionC = c();
        if (dimensionC == null || (dimensionB = b()) == null) {
            return null;
        }
        return new Size(dimensionC, dimensionB);
    }

    default Dimension b() {
        int paddingBottom;
        ViewGroup.LayoutParams layoutParams = d().getLayoutParams();
        int i = layoutParams != null ? layoutParams.height : -1;
        int height = d().getHeight();
        if (h()) {
            paddingBottom = d().getPaddingBottom() + d().getPaddingTop();
        } else {
            paddingBottom = 0;
        }
        return f(i, height, paddingBottom);
    }

    default Dimension c() {
        int paddingRight;
        ViewGroup.LayoutParams layoutParams = d().getLayoutParams();
        int i = layoutParams != null ? layoutParams.width : -1;
        int width = d().getWidth();
        if (h()) {
            paddingRight = d().getPaddingRight() + d().getPaddingLeft();
        } else {
            paddingRight = 0;
        }
        return f(i, width, paddingRight);
    }

    View d();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewTreeObserver$OnPreDrawListener, coil3.size.ViewSizeResolver$size$3$preDrawListener$1] */
    @Override // coil3.size.SizeResolver
    default Object e(Continuation continuation) {
        Size sizeA = a();
        if (sizeA != null) {
            return sizeA;
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        final ViewTreeObserver viewTreeObserver = d().getViewTreeObserver();
        final ?? r1 = new ViewTreeObserver.OnPreDrawListener() { // from class: coil3.size.ViewSizeResolver$size$3$preDrawListener$1
            public boolean f;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                ViewSizeResolver viewSizeResolver = this.g;
                Size sizeA2 = viewSizeResolver.a();
                if (sizeA2 != null) {
                    viewSizeResolver.g(viewTreeObserver, this);
                    if (!this.f) {
                        this.f = true;
                        cancellableContinuationImpl.resumeWith(sizeA2);
                    }
                }
                return true;
            }
        };
        viewTreeObserver.addOnPreDrawListener(r1);
        cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: coil3.size.ViewSizeResolver$size$3$1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                this.f.g(viewTreeObserver, r1);
                return Unit.a;
            }
        });
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }

    default void g(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            d().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    default boolean h() {
        return true;
    }
}
