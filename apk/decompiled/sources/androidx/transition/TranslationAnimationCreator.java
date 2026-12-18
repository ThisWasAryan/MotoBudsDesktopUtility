package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class TranslationAnimationCreator {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        public int[] a;
        public boolean b;

        @Override // androidx.transition.Transition.TransitionListener
        public final void a() {
            if (this.a == null) {
                this.a = new int[2];
            }
            throw null;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void d(Transition transition) {
            e(transition);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void e(Transition transition) {
            if (!this.b) {
                throw null;
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void f(Transition transition) {
            this.b = true;
            throw null;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void g() {
            throw null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.b = true;
            throw null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            if (!z) {
                throw null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            throw null;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void b(Transition transition) {
        }
    }
}
