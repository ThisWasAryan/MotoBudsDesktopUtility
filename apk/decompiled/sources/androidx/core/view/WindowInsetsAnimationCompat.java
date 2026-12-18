package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.Insets;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.motorola.motobuds.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {
    public Impl30 a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl21 extends Impl {
        public static final PathInterpolator a = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final FastOutLinearInInterpolator b = new FastOutLinearInInterpolator();
        public static final DecelerateInterpolator c = new DecelerateInterpolator();

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @RequiresApi
        public static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            public WindowInsetsCompat a;

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.a = WindowInsetsCompat.r(windowInsets, view);
                    PathInterpolator pathInterpolator = Impl21.a;
                    return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompatR = WindowInsetsCompat.r(windowInsets, view);
                WindowInsetsCompat.Impl impl = windowInsetsCompatR.a;
                if (this.a == null) {
                    WeakHashMap weakHashMap = ViewCompat.a;
                    this.a = ViewCompat.Api23Impl.a(view);
                }
                if (this.a == null) {
                    this.a = windowInsetsCompatR;
                    PathInterpolator pathInterpolator2 = Impl21.a;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    PathInterpolator pathInterpolator3 = Impl21.a;
                    view.getTag(R.id.tag_window_insets_animation_callback);
                    WindowInsetsCompat windowInsetsCompat = this.a;
                    int i = 0;
                    for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                        if (!impl.f(i2).equals(windowInsetsCompat.a.f(i2))) {
                            i |= i2;
                        }
                    }
                    if (i != 0) {
                        final WindowInsetsCompat windowInsetsCompat2 = this.a;
                        final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i, (i & 8) != 0 ? impl.f(8).d > windowInsetsCompat2.a.f(8).d ? Impl21.a : Impl21.b : Impl21.c, 160L);
                        windowInsetsAnimationCompat.a.a.setFraction(0.0f);
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.a.a.getDurationMillis());
                        Insets insetsF = impl.f(i);
                        Insets insetsF2 = windowInsetsCompat2.a.f(i);
                        int iMin = Math.min(insetsF.a, insetsF2.a);
                        int i3 = insetsF.b;
                        int i4 = insetsF2.b;
                        int iMin2 = Math.min(i3, i4);
                        int i5 = insetsF.c;
                        int i6 = insetsF2.c;
                        int iMin3 = Math.min(i5, i6);
                        int i7 = insetsF.d;
                        final int i8 = i;
                        int i9 = insetsF2.d;
                        BoundsCompat boundsCompat = new BoundsCompat(Insets.a(iMin, iMin2, iMin3, Math.min(i7, i9)), Insets.a(Math.max(insetsF.a, insetsF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
                        Impl21.b(view);
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = windowInsetsAnimationCompat;
                                Impl30 impl30 = windowInsetsAnimationCompat2.a;
                                impl30.a.setFraction(animatedFraction);
                                float interpolatedFraction = impl30.a.getInterpolatedFraction();
                                PathInterpolator pathInterpolator4 = Impl21.a;
                                WindowInsetsCompat windowInsetsCompat3 = windowInsetsCompatR;
                                WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat3);
                                int i10 = 1;
                                while (true) {
                                    WindowInsetsCompat.BuilderImpl30 builderImpl30 = builder.a;
                                    if (i10 > 256) {
                                        builderImpl30.f();
                                        Collections.singletonList(windowInsetsAnimationCompat2);
                                        Impl21.c(view);
                                        return;
                                    }
                                    int i11 = i8 & i10;
                                    WindowInsetsCompat.Impl impl2 = windowInsetsCompat3.a;
                                    if (i11 == 0) {
                                        builderImpl30.h(i10, impl2.f(i10));
                                    } else {
                                        Insets insetsF3 = impl2.f(i10);
                                        Insets insetsF4 = windowInsetsCompat2.a.f(i10);
                                        float f = 1.0f - interpolatedFraction;
                                        builderImpl30.h(i10, WindowInsetsCompat.m(insetsF3, (int) (((double) ((insetsF3.a - insetsF4.a) * f)) + 0.5d), (int) (((double) ((insetsF3.b - insetsF4.b) * f)) + 0.5d), (int) (((double) ((insetsF3.c - insetsF4.c) * f)) + 0.5d), (int) (((double) ((insetsF3.d - insetsF4.d) * f)) + 0.5d)));
                                    }
                                    i10 <<= 1;
                                }
                            }
                        });
                        duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                windowInsetsAnimationCompat.a.a.setFraction(1.0f);
                                Impl21.a(view);
                            }
                        });
                        OneShotPreDrawListener.a(view, new Runnable(view, windowInsetsAnimationCompat, boundsCompat, duration) { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                            public final /* synthetic */ View f;
                            public final /* synthetic */ ValueAnimator g;

                            {
                                this.g = duration;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                Impl21.d(this.f);
                                this.g.start();
                            }
                        });
                        this.a = windowInsetsCompatR;
                        if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                            return view.onApplyWindowInsets(windowInsets);
                        }
                    } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
                return windowInsets;
            }
        }

        public static void a(View view) {
            view.getTag(R.id.tag_window_insets_animation_callback);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    a(viewGroup.getChildAt(i));
                }
            }
        }

        public static void b(View view) {
            view.getTag(R.id.tag_window_insets_animation_callback);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    b(viewGroup.getChildAt(i));
                }
            }
        }

        public static void c(View view) {
            view.getTag(R.id.tag_window_insets_animation_callback);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    c(viewGroup.getChildAt(i));
                }
            }
        }

        public static void d(View view) {
            view.getTag(R.id.tag_window_insets_animation_callback);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    d(viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl30 extends Impl {
        public final WindowInsetsAnimation a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @RequiresApi
        public static class ProxyCallback extends WindowInsetsAnimation.Callback {
            public final Callback a;
            public List b;
            public ArrayList c;
            public final HashMap d;

            public ProxyCallback(Callback callback) {
                super(callback.f);
                this.d = new HashMap();
                this.a = callback;
            }

            public final WindowInsetsAnimationCompat a(WindowInsetsAnimation windowInsetsAnimation) {
                HashMap map = this.d;
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) map.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = new WindowInsetsAnimationCompat(0, null, 0L);
                windowInsetsAnimationCompat2.a = new Impl30(windowInsetsAnimation);
                map.put(windowInsetsAnimation, windowInsetsAnimationCompat2);
                return windowInsetsAnimationCompat2;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.a.a(a(windowInsetsAnimation));
                this.d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                a(windowInsetsAnimation);
                this.a.b();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.c = arrayList2;
                    this.b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
                    WindowInsetsAnimationCompat windowInsetsAnimationCompatA = a(windowInsetsAnimation);
                    windowInsetsAnimationCompatA.a.a.setFraction(windowInsetsAnimation.getFraction());
                    this.c.add(windowInsetsAnimationCompatA);
                }
                return this.a.c(WindowInsetsCompat.r(windowInsets, null), this.b).q();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                a(windowInsetsAnimation);
                BoundsCompat boundsCompatD = this.a.d(new BoundsCompat(bounds));
                boundsCompatD.getClass();
                return new WindowInsetsAnimation.Bounds(boundsCompatD.a.c(), boundsCompatD.b.c());
            }
        }

        public Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            this.a = windowInsetsAnimation;
        }
    }

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        this.a = new Impl30(new WindowInsetsAnimation(i, interpolator, j));
    }

    public final long a() {
        return this.a.a.getDurationMillis();
    }

    public final float b() {
        return this.a.a.getInterpolatedFraction();
    }

    public final int c() {
        return this.a.a.getTypeMask();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Callback {
        public final int f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DispatchMode {
        }

        public Callback(int i) {
            this.f = i;
        }

        public abstract WindowInsetsCompat c(WindowInsetsCompat windowInsetsCompat, List list);

        public void b() {
        }

        public void a(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public BoundsCompat d(BoundsCompat boundsCompat) {
            return boundsCompat;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BoundsCompat {
        public final Insets a;
        public final Insets b;

        public BoundsCompat(WindowInsetsAnimation.Bounds bounds) {
            this.a = Insets.b(bounds.getLowerBound());
            this.b = Insets.b(bounds.getUpperBound());
        }

        public final String toString() {
            return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
        }

        public BoundsCompat(Insets insets, Insets insets2) {
            this.a = insets;
            this.b = insets2;
        }
    }
}
