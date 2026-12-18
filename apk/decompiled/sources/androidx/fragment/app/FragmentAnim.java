package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class FragmentAnim {
    public static int a(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnimationOrAnimator {
        public final Animation a;
        public final AnimatorSet b;

        public AnimationOrAnimator(Animator animator) {
            this.a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.play(animator);
        }

        public AnimationOrAnimator(Animation animation) {
            this.a = animation;
            this.b = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class EndViewTransitionAnimation extends AnimationSet implements Runnable {
        public final ViewGroup f;
        public final View g;
        public boolean h;
        public boolean i;
        public boolean j;

        public EndViewTransitionAnimation(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.j = true;
            this.f = viewGroup;
            this.g = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j, Transformation transformation) {
            this.j = true;
            if (this.h) {
                return !this.i;
            }
            if (!super.getTransformation(j, transformation)) {
                this.h = true;
                OneShotPreDrawListener.a(this.f, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.h;
            ViewGroup viewGroup = this.f;
            if (z || !this.j) {
                viewGroup.endViewTransition(this.g);
                this.i = true;
            } else {
                this.j = false;
                viewGroup.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j, Transformation transformation, float f) {
            this.j = true;
            if (this.h) {
                return !this.i;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.h = true;
                OneShotPreDrawListener.a(this.f, this);
            }
            return true;
        }
    }
}
