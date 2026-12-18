package androidx.transition;

import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentTransitionImpl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class FragmentTransitionSupport extends FragmentTransitionImpl {

    /* JADX INFO: renamed from: androidx.transition.FragmentTransitionSupport$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends Transition.EpicenterCallback {
    }

    /* JADX INFO: renamed from: androidx.transition.FragmentTransitionSupport$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 extends TransitionListenerAdapter {
        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void b(Transition transition) {
            throw null;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void d(Transition transition) {
            transition.A(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.FragmentTransitionSupport$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 extends Transition.EpicenterCallback {
    }

    public final void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.J.size();
            int i = 0;
            while (i < size) {
                b((i < 0 || i >= transitionSet.J.size()) ? null : (Transition) transitionSet.J.get(i), arrayList);
                i++;
            }
            return;
        }
        if (FragmentTransitionImpl.a(transition.j)) {
            ArrayList arrayList2 = transition.k;
            if (arrayList2.size() == arrayList.size() && arrayList2.containsAll(arrayList)) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.B((View) arrayList.get(size2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.transition.FragmentTransitionSupport$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements Transition.TransitionListener {
        @Override // androidx.transition.Transition.TransitionListener
        public final void b(Transition transition) {
            transition.A(this);
            transition.a(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void d(Transition transition) {
            transition.A(this);
            throw null;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void a() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void g() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void f(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.FragmentTransitionSupport$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements Transition.TransitionListener {
        @Override // androidx.transition.Transition.TransitionListener
        public final void d(Transition transition) {
            throw null;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void a() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void g() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void f(Transition transition) {
        }
    }
}
