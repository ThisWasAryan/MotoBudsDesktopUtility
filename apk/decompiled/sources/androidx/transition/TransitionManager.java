package androidx.transition;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class TransitionManager {
    public static final AutoTransition a;
    public static final ThreadLocal b;
    public static final ArrayList c;

    static {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.J = new ArrayList();
        autoTransition.K = true;
        autoTransition.M = false;
        autoTransition.N = 0;
        autoTransition.K = false;
        autoTransition.O(new Fade(2));
        autoTransition.O(new ChangeBounds());
        autoTransition.O(new Fade(1));
        a = autoTransition;
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (transition == null) {
            transition = a;
        }
        Transition transitionClone = transition.clone();
        ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((Transition) obj).y(viewGroup);
            }
        }
        if (transitionClone != null) {
            transitionClone.i(viewGroup, true);
        }
        if (((Scene) viewGroup.getTag(com.motorola.motobuds.R.id.transition_current_scene)) != null) {
            throw null;
        }
        viewGroup.setTag(com.motorola.motobuds.R.id.transition_current_scene, null);
        MultiListener multiListener = new MultiListener();
        multiListener.f = transitionClone;
        multiListener.g = viewGroup;
        viewGroup.addOnAttachStateChangeListener(multiListener);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
    }

    public static ArrayMap b() {
        ArrayMap arrayMap;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (arrayMap = (ArrayMap) weakReference.get()) != null) {
            return arrayMap;
        }
        ArrayMap arrayMap2 = new ArrayMap(0);
        threadLocal.set(new WeakReference(arrayMap2));
        return arrayMap2;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public Transition f;
        public ViewGroup g;

        /* JADX WARN: Code duplicated, block: B:101:0x0208  */
        /* JADX WARN: Code duplicated, block: B:105:0x0224  */
        /* JADX WARN: Code duplicated, block: B:128:0x0293  */
        /* JADX WARN: Code duplicated, block: B:139:0x02c5  */
        /* JADX WARN: Code duplicated, block: B:141:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:144:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:147:0x01d2 A[EDGE_INSN: B:147:0x01d2->B:89:0x01d2 BREAK  A[LOOP:1: B:18:0x0082->B:88:0x01cb], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004e  */
        /* JADX WARN: Code duplicated, block: B:16:0x0055 A[LOOP:0: B:15:0x0053->B:16:0x0055, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:179:0x01f2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:182:0x0213 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:20:0x0087  */
        /* JADX WARN: Code duplicated, block: B:22:0x008b  */
        /* JADX WARN: Code duplicated, block: B:24:0x008e  */
        /* JADX WARN: Code duplicated, block: B:26:0x0091  */
        /* JADX WARN: Code duplicated, block: B:29:0x0098  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:48:0x0101  */
        /* JADX WARN: Code duplicated, block: B:61:0x0144  */
        /* JADX WARN: Code duplicated, block: B:63:0x014f  */
        /* JADX WARN: Code duplicated, block: B:76:0x0192  */
        /* JADX WARN: Code duplicated, block: B:78:0x019a  */
        /* JADX WARN: Code duplicated, block: B:92:0x01d9  */
        /* JADX WARN: Code duplicated, block: B:94:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:99:0x01fa  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            int i;
            TransitionValuesMaps transitionValuesMaps;
            TransitionValuesMaps transitionValuesMaps2;
            ArrayMap arrayMap;
            ArrayMap arrayMap2;
            int i2;
            int[] iArr;
            boolean z;
            int i3;
            int i4;
            ArrayMap arrayMapQ;
            int i5;
            Animator animator;
            Transition.AnimationInfo animationInfo;
            TransitionValues transitionValues;
            TransitionValues transitionValues2;
            int i6;
            boolean z2;
            int i7;
            View view;
            TransitionValues transitionValues3;
            ArrayMap arrayMap3;
            int i8;
            int i9;
            View view2;
            View view3;
            SparseArray sparseArray;
            int size;
            int i10;
            View view4;
            View view5;
            LongSparseArray longSparseArray;
            int iL;
            int i11;
            View view6;
            boolean z3;
            int size2;
            int i12;
            Transition transition = this.f;
            ViewGroup viewGroup = this.g;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            boolean z4 = true;
            if (!TransitionManager.c.remove(viewGroup)) {
                return true;
            }
            final ArrayMap arrayMapB = TransitionManager.b();
            ArrayList arrayList2 = (ArrayList) arrayMapB.get(viewGroup);
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                arrayList2.add(transition);
                transition.a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void d(Transition transition2) {
                        ((ArrayList) arrayMapB.get(MultiListener.this.g)).remove(transition2);
                        transition2.A(this);
                    }
                });
                i = 0;
                transition.i(viewGroup, false);
                if (arrayList != null) {
                    size2 = arrayList.size();
                    i12 = 0;
                    while (i12 < size2) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((Transition) obj).C(viewGroup);
                    }
                }
                transition.p = new ArrayList();
                transition.q = new ArrayList();
                transitionValuesMaps = transition.l;
                transitionValuesMaps2 = transition.m;
                arrayMap = new ArrayMap(transitionValuesMaps.a);
                arrayMap2 = new ArrayMap(transitionValuesMaps2.a);
                i2 = 0;
                while (true) {
                    iArr = transition.o;
                    if (i2 < iArr.length) {
                        break;
                    }
                    i6 = iArr[i2];
                    if (i6 != z4) {
                        z2 = z4;
                        for (i7 = arrayMap.h - 1; i7 >= 0; i7--) {
                            view = (View) arrayMap.f(i7);
                            if (view == null && transition.v(view) && (transitionValues3 = (TransitionValues) arrayMap2.remove(view)) != null && transition.v(transitionValues3.b)) {
                                transition.p.add((TransitionValues) arrayMap.g(i7));
                                transition.q.add(transitionValues3);
                            }
                        }
                    } else if (i6 != 2) {
                        z2 = z4;
                        arrayMap3 = transitionValuesMaps.d;
                        ArrayMap arrayMap4 = transitionValuesMaps2.d;
                        i8 = arrayMap3.h;
                        for (i9 = 0; i9 < i8; i9++) {
                            view2 = (View) arrayMap3.i(i9);
                            if (view2 == null && transition.v(view2) && (view3 = (View) arrayMap4.get(arrayMap3.f(i9))) != null && transition.v(view3)) {
                                TransitionValues transitionValues4 = (TransitionValues) arrayMap.get(view2);
                                TransitionValues transitionValues5 = (TransitionValues) arrayMap2.get(view3);
                                if (transitionValues4 != null && transitionValues5 != null) {
                                    transition.p.add(transitionValues4);
                                    transition.q.add(transitionValues5);
                                    arrayMap.remove(view2);
                                    arrayMap2.remove(view3);
                                }
                            }
                        }
                    } else if (i6 != 3) {
                        if (i6 == 4) {
                            longSparseArray = transitionValuesMaps.c;
                            LongSparseArray longSparseArray2 = transitionValuesMaps2.c;
                            iL = longSparseArray.l();
                            i11 = i;
                            while (i11 < iL) {
                                view6 = (View) longSparseArray.m(i11);
                                if (view6 == null && transition.v(view6)) {
                                    boolean z5 = z4;
                                    View view7 = (View) longSparseArray2.c(longSparseArray.i(i11));
                                    if (view7 == null || !transition.v(view7)) {
                                        z3 = z5;
                                    } else {
                                        TransitionValues transitionValues6 = (TransitionValues) arrayMap.get(view6);
                                        z3 = z5;
                                        TransitionValues transitionValues7 = (TransitionValues) arrayMap2.get(view7);
                                        if (transitionValues6 != null && transitionValues7 != null) {
                                            transition.p.add(transitionValues6);
                                            transition.q.add(transitionValues7);
                                            arrayMap.remove(view6);
                                            arrayMap2.remove(view7);
                                        }
                                    }
                                } else {
                                    z3 = z4;
                                }
                                i11++;
                                z4 = z3;
                            }
                        }
                        z2 = z4;
                    } else {
                        z2 = z4;
                        sparseArray = transitionValuesMaps.b;
                        SparseArray sparseArray2 = transitionValuesMaps2.b;
                        size = sparseArray.size();
                        for (i10 = 0; i10 < size; i10++) {
                            view4 = (View) sparseArray.valueAt(i10);
                            if (view4 == null && transition.v(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && transition.v(view5)) {
                                TransitionValues transitionValues8 = (TransitionValues) arrayMap.get(view4);
                                TransitionValues transitionValues9 = (TransitionValues) arrayMap2.get(view5);
                                if (transitionValues8 != null && transitionValues9 != null) {
                                    transition.p.add(transitionValues8);
                                    transition.q.add(transitionValues9);
                                    arrayMap.remove(view4);
                                    arrayMap2.remove(view5);
                                }
                            }
                        }
                    }
                    i2++;
                    i = 0;
                    z4 = z2;
                }
                z = z4;
                for (i3 = 0; i3 < arrayMap.h; i3++) {
                    transitionValues2 = (TransitionValues) arrayMap.i(i3);
                    if (transition.v(transitionValues2.b)) {
                        transition.p.add(transitionValues2);
                        transition.q.add(null);
                    }
                }
                for (i4 = 0; i4 < arrayMap2.h; i4++) {
                    transitionValues = (TransitionValues) arrayMap2.i(i4);
                    if (transition.v(transitionValues.b)) {
                        transition.q.add(transitionValues);
                        transition.p.add(null);
                    }
                }
                arrayMapQ = Transition.q();
                int i13 = arrayMapQ.h;
                WindowId windowId = viewGroup.getWindowId();
                i5 = i13 - 1;
                while (i5 >= 0) {
                    animator = (Animator) arrayMapQ.f(i5);
                    if (animator == null && (animationInfo = (Transition.AnimationInfo) arrayMapQ.get(animator)) != null) {
                        Transition transition2 = animationInfo.e;
                        View view8 = animationInfo.a;
                        if (view8 != null && windowId.equals(animationInfo.d)) {
                            TransitionValues transitionValues10 = animationInfo.c;
                            boolean z6 = z;
                            TransitionValues transitionValuesS = transition.s(view8, z6);
                            TransitionValues transitionValuesO = transition.o(view8, z6);
                            if (transitionValuesS == null && transitionValuesO == null) {
                                transitionValuesO = (TransitionValues) transition.m.a.get(view8);
                            }
                            if ((transitionValuesS != null || transitionValuesO != null) && transition2.u(transitionValues10, transitionValuesO)) {
                                Transition transitionP = transition2.p();
                                ArrayList arrayList3 = transition2.s;
                                if (transitionP.D != null) {
                                    animator.cancel();
                                    arrayList3.remove(animator);
                                    arrayMapQ.remove(animator);
                                    if (arrayList3.size() == 0) {
                                        transition2.x(transition2, Transition.TransitionNotification.c, false);
                                        if (!transition2.w) {
                                            transition2.w = true;
                                            transition2.x(transition2, Transition.TransitionNotification.b, false);
                                        }
                                    }
                                } else if (animator.isRunning() || animator.isStarted()) {
                                    animator.cancel();
                                } else {
                                    arrayMapQ.remove(animator);
                                }
                            }
                        }
                    }
                    i5--;
                    z = true;
                }
                transition.m(viewGroup, transition.l, transition.m, transition.p, transition.q);
                if (transition.D == null) {
                    transition.D();
                    return true;
                }
                if (Build.VERSION.SDK_INT < 34) {
                    return true;
                }
                transition.z();
                transition.D.getClass();
                throw null;
            }
            arrayList2 = new ArrayList();
            arrayMapB.put(viewGroup, arrayList2);
            arrayList2.add(transition);
            transition.a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                public final void d(Transition transition3) {
                    ((ArrayList) arrayMapB.get(MultiListener.this.g)).remove(transition3);
                    transition3.A(this);
                }
            });
            i = 0;
            transition.i(viewGroup, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    ((Transition) obj2).C(viewGroup);
                }
            }
            transition.p = new ArrayList();
            transition.q = new ArrayList();
            transitionValuesMaps = transition.l;
            transitionValuesMaps2 = transition.m;
            arrayMap = new ArrayMap(transitionValuesMaps.a);
            arrayMap2 = new ArrayMap(transitionValuesMaps2.a);
            i2 = 0;
            while (true) {
                iArr = transition.o;
                if (i2 < iArr.length) {
                    break;
                    break;
                }
                i6 = iArr[i2];
                if (i6 != z4) {
                    z2 = z4;
                    while (i7 >= 0) {
                        view = (View) arrayMap.f(i7);
                        if (view == null) {
                        }
                    }
                } else if (i6 != 2) {
                    z2 = z4;
                    arrayMap3 = transitionValuesMaps.d;
                    ArrayMap arrayMap5 = transitionValuesMaps2.d;
                    i8 = arrayMap3.h;
                    while (i9 < i8) {
                        view2 = (View) arrayMap3.i(i9);
                        if (view2 == null) {
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        longSparseArray = transitionValuesMaps.c;
                        LongSparseArray longSparseArray3 = transitionValuesMaps2.c;
                        iL = longSparseArray.l();
                        i11 = i;
                        while (i11 < iL) {
                            view6 = (View) longSparseArray.m(i11);
                            if (view6 == null) {
                                z3 = z4;
                            } else {
                                z3 = z4;
                            }
                            i11++;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                } else {
                    z2 = z4;
                    sparseArray = transitionValuesMaps.b;
                    SparseArray sparseArray3 = transitionValuesMaps2.b;
                    size = sparseArray.size();
                    while (i10 < size) {
                        view4 = (View) sparseArray.valueAt(i10);
                        if (view4 == null) {
                        }
                    }
                }
                i2++;
                i = 0;
                z4 = z2;
            }
            z = z4;
            while (i3 < arrayMap.h) {
                transitionValues2 = (TransitionValues) arrayMap.i(i3);
                if (transition.v(transitionValues2.b)) {
                    transition.p.add(transitionValues2);
                    transition.q.add(null);
                }
            }
            while (i4 < arrayMap2.h) {
                transitionValues = (TransitionValues) arrayMap2.i(i4);
                if (transition.v(transitionValues.b)) {
                    transition.q.add(transitionValues);
                    transition.p.add(null);
                }
            }
            arrayMapQ = Transition.q();
            int i14 = arrayMapQ.h;
            WindowId windowId2 = viewGroup.getWindowId();
            i5 = i14 - 1;
            while (i5 >= 0) {
                animator = (Animator) arrayMapQ.f(i5);
                if (animator == null) {
                }
                i5--;
                z = true;
            }
            transition.m(viewGroup, transition.l, transition.m, transition.p, transition.q);
            if (transition.D == null) {
                transition.D();
                return true;
            }
            if (Build.VERSION.SDK_INT < 34) {
                return true;
            }
            transition.z();
            transition.D.getClass();
            throw null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.g;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            TransitionManager.c.remove(viewGroup);
            ArrayList arrayList = (ArrayList) TransitionManager.b().get(viewGroup);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Transition) obj).C(viewGroup);
                }
            }
            this.f.j(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
