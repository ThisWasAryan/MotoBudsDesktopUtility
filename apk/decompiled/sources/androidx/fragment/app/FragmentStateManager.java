package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import com.motorola.motobuds.R;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class FragmentStateManager {
    public final FragmentLifecycleCallbacksDispatcher a;
    public final FragmentStore b;
    public final Fragment c;
    public boolean d = false;
    public int e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                Lifecycle.State state = Lifecycle.State.f;
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = a;
                Lifecycle.State state2 = Lifecycle.State.f;
                iArr2[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = a;
                Lifecycle.State state3 = Lifecycle.State.f;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = a;
                Lifecycle.State state4 = Lifecycle.State.f;
                iArr4[1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, ClassLoader classLoader, FragmentFactory fragmentFactory, Bundle bundle) {
        this.a = fragmentLifecycleCallbacksDispatcher;
        this.b = fragmentStore;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable("state")).a(fragmentFactory, classLoader);
        this.c = fragmentA;
        fragmentA.g = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.h0(bundle2);
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    public final void a() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.g;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        fragment.B.W();
        fragment.f = 3;
        fragment.M = false;
        fragment.G();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onActivityCreated()"));
        }
        if (FragmentManager.P(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
        }
        if (fragment.O != null) {
            Bundle bundle2 = fragment.g;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = fragment.h;
            if (sparseArray != null) {
                fragment.O.restoreHierarchyState(sparseArray);
                fragment.h = null;
            }
            fragment.M = false;
            fragment.Y(bundle3);
            if (!fragment.M) {
                throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onViewStateRestored()"));
            }
            if (fragment.O != null) {
                fragment.Z.c(Lifecycle.Event.ON_CREATE);
            }
        }
        fragment.g = null;
        FragmentManager fragmentManager = fragment.B;
        fragmentManager.H = false;
        fragmentManager.I = false;
        fragmentManager.O.l = false;
        fragmentManager.w(4);
        this.a.a(fragment, false);
    }

    public final void b() {
        Fragment fragment;
        View view;
        View view2;
        Fragment fragment2 = this.c;
        View view3 = fragment2.N;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            Fragment fragment3 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment3 != null) {
                fragment = fragment3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment fragment4 = fragment2.C;
        if (fragment != null && fragment != fragment4) {
            int i = fragment2.E;
            FragmentStrictMode.Policy policy = FragmentStrictMode.a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(fragment2);
            sb.append(" within the view of parent fragment ");
            sb.append(fragment);
            sb.append(" via container with ID ");
            FragmentStrictMode.b(new WrongNestedHierarchyViolation(fragment2, wa.g(sb, i, " without using parent's childFragmentManager")));
            FragmentStrictMode.a(fragment2).getClass();
        }
        ArrayList arrayList = this.b.a;
        ViewGroup viewGroup = fragment2.N;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(fragment2);
            for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                Fragment fragment5 = (Fragment) arrayList.get(i2);
                if (fragment5.N == viewGroup && (view2 = fragment5.O) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment6 = (Fragment) arrayList.get(iIndexOf);
                if (fragment6.N == viewGroup && (view = fragment6.O) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment2.N.addView(fragment2.O, iIndexOfChild);
    }

    public final void c() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.m;
        FragmentStateManager fragmentStateManager = null;
        FragmentStore fragmentStore = this.b;
        if (fragment2 != null) {
            FragmentStateManager fragmentStateManager2 = (FragmentStateManager) fragmentStore.b.get(fragment2.k);
            if (fragmentStateManager2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                Fragment fragment3 = fragment.m;
                sb.append(" declared target fragment ");
                sb.append(fragment3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            fragment.n = fragment.m.k;
            fragment.m = null;
            fragmentStateManager = fragmentStateManager2;
        } else {
            String str = fragment.n;
            if (str != null && (fragmentStateManager = (FragmentStateManager) fragmentStore.b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                j.m(l.p(sb2, fragment.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (fragmentStateManager != null) {
            fragmentStateManager.k();
        }
        FragmentManager fragmentManager = fragment.z;
        fragment.A = fragmentManager.w;
        fragment.C = fragmentManager.y;
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.a;
        fragmentLifecycleCallbacksDispatcher.g(fragment, false);
        ArrayList arrayList = fragment.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Fragment.OnPreAttachedListener) obj).a();
        }
        arrayList.clear();
        fragment.B.b(fragment.A, fragment.k(), fragment);
        fragment.f = 0;
        fragment.M = false;
        fragment.J(fragment.A.g);
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onAttach()"));
        }
        FragmentManager fragmentManager2 = fragment.z;
        Iterator it = fragmentManager2.p.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).d(fragmentManager2, fragment);
        }
        FragmentManager fragmentManager3 = fragment.B;
        fragmentManager3.H = false;
        fragmentManager3.I = false;
        fragmentManager3.O.l = false;
        fragmentManager3.w(0);
        fragmentLifecycleCallbacksDispatcher.b(fragment, false);
    }

    public final int d() {
        Fragment fragment = this.c;
        if (fragment.z == null) {
            return fragment.f;
        }
        int iMin = this.e;
        int iOrdinal = fragment.X.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.u) {
            boolean z = fragment.v;
            int i = this.e;
            if (z) {
                iMin = Math.max(i, 2);
                View view = fragment.O;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i < 4 ? Math.min(iMin, fragment.f) : Math.min(iMin, 1);
            }
        }
        if (!fragment.q) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.N;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = null;
        if (viewGroup != null) {
            SpecialEffectsController specialEffectsControllerI = SpecialEffectsController.i(viewGroup, fragment.v());
            SpecialEffectsController.Operation operationF = specialEffectsControllerI.f(fragment);
            SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact2 = operationF != null ? operationF.b : null;
            SpecialEffectsController.Operation operationG = specialEffectsControllerI.g(fragment);
            lifecycleImpact = operationG != null ? operationG.b : null;
            int i2 = lifecycleImpact2 == null ? -1 : SpecialEffectsController.WhenMappings.a[lifecycleImpact2.ordinal()];
            if (i2 != -1 && i2 != 1) {
                lifecycleImpact = lifecycleImpact2;
            }
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.g) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.h) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.r) {
            iMin = fragment.F() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.P && fragment.f < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (fragment.s && fragment.N != null) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void e() {
        Bundle bundle;
        boolean zP = FragmentManager.P(3);
        final Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        Bundle bundle2 = fragment.g;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (fragment.V) {
            fragment.f = 1;
            Bundle bundle4 = fragment.g;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            fragment.B.g0(bundle);
            fragment.B.l();
            return;
        }
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.a;
        fragmentLifecycleCallbacksDispatcher.h(fragment, false);
        fragment.B.W();
        fragment.f = 1;
        fragment.M = false;
        fragment.Y.a(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment.6
            public AnonymousClass6() {
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.O) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        fragment.K(bundle3);
        fragment.V = true;
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onCreate()"));
        }
        fragment.Y.f(Lifecycle.Event.ON_CREATE);
        fragmentLifecycleCallbacksDispatcher.c(fragment, false);
    }

    public final void f() {
        String resourceName;
        Fragment fragment = this.c;
        if (fragment.u) {
            return;
        }
        if (FragmentManager.P(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle = fragment.g;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterP = fragment.P(bundle2);
        fragment.U = layoutInflaterP;
        ViewGroup viewGroup = fragment.N;
        if (viewGroup == null) {
            int i = fragment.E;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    j.x(e3.k("Cannot create fragment ", fragment, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) fragment.z.x.e(i);
                if (viewGroup == null) {
                    if (!fragment.w) {
                        try {
                            resourceName = fragment.w().getResourceName(fragment.E);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.E) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.Policy policy = FragmentStrictMode.a;
                    FragmentStrictMode.b(new WrongFragmentContainerViolation(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    FragmentStrictMode.a(fragment).getClass();
                }
            }
        }
        fragment.N = viewGroup;
        fragment.Z(layoutInflaterP, viewGroup, bundle2);
        if (fragment.O != null) {
            if (FragmentManager.P(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            fragment.O.setSaveFromParentEnabled(false);
            fragment.O.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                b();
            }
            if (fragment.G) {
                fragment.O.setVisibility(8);
            }
            boolean zIsAttachedToWindow = fragment.O.isAttachedToWindow();
            final View view = fragment.O;
            if (zIsAttachedToWindow) {
                ViewCompat.v(view);
            } else {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentStateManager.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                        View view3 = view;
                        view3.removeOnAttachStateChangeListener(this);
                        ViewCompat.v(view3);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                    }
                });
            }
            Bundle bundle3 = fragment.g;
            fragment.X(fragment.O, bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
            fragment.B.w(2);
            this.a.m(fragment, fragment.O, bundle2, false);
            int visibility = fragment.O.getVisibility();
            fragment.m().j = fragment.O.getAlpha();
            if (fragment.N != null && visibility == 0) {
                View viewFindFocus = fragment.O.findFocus();
                if (viewFindFocus != null) {
                    fragment.m().k = viewFindFocus;
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.O.setAlpha(0.0f);
            }
        }
        fragment.f = 2;
    }

    public final void g() {
        Fragment fragmentB;
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        int i = 0;
        boolean z = fragment.r && !fragment.F();
        FragmentStore fragmentStore = this.b;
        if (z && !fragment.t) {
            fragmentStore.i(fragment.k, null);
        }
        if (!z) {
            FragmentManagerViewModel fragmentManagerViewModel = fragmentStore.d;
            if (!((fragmentManagerViewModel.g.containsKey(fragment.k) && fragmentManagerViewModel.j) ? fragmentManagerViewModel.k : true)) {
                String str = fragment.n;
                if (str != null && (fragmentB = fragmentStore.b(str)) != null && fragmentB.I) {
                    fragment.m = fragmentB;
                }
                fragment.f = 0;
                return;
            }
        }
        FragmentHostCallback fragmentHostCallback = fragment.A;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = fragmentStore.d.k;
        } else {
            AppCompatActivity appCompatActivity = fragmentHostCallback.g;
            if (appCompatActivity != null) {
                zIsChangingConfigurations = true ^ appCompatActivity.isChangingConfigurations();
            }
        }
        if ((z && !fragment.t) || zIsChangingConfigurations) {
            fragmentStore.d.p(fragment, false);
        }
        fragment.B.n();
        fragment.Y.f(Lifecycle.Event.ON_DESTROY);
        fragment.f = 0;
        fragment.M = false;
        fragment.V = false;
        fragment.M();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onDestroy()"));
        }
        this.a.d(fragment, false);
        ArrayList arrayListD = fragmentStore.d();
        int size = arrayListD.size();
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            FragmentStateManager fragmentStateManager = (FragmentStateManager) obj;
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.c;
                if (fragment.k.equals(fragment2.n)) {
                    fragment2.m = fragment;
                    fragment2.n = null;
                }
            }
        }
        String str2 = fragment.n;
        if (str2 != null) {
            fragment.m = fragmentStore.b(str2);
        }
        fragmentStore.h(this);
    }

    public final void h() {
        View view;
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.N;
        if (viewGroup != null && (view = fragment.O) != null) {
            viewGroup.removeView(view);
        }
        fragment.B.w(1);
        if (fragment.O != null) {
            FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.Z;
            fragmentViewLifecycleOwner.d();
            if (fragmentViewLifecycleOwner.j.d.compareTo(Lifecycle.State.h) >= 0) {
                fragment.Z.c(Lifecycle.Event.ON_DESTROY);
            }
        }
        fragment.f = 1;
        fragment.M = false;
        fragment.N();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onDestroyView()"));
        }
        LoaderManager.b(fragment).c();
        fragment.x = false;
        this.a.n(fragment, false);
        fragment.N = null;
        fragment.O = null;
        fragment.Z = null;
        fragment.a0.k(null);
        fragment.v = false;
    }

    public final void i() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.f = -1;
        fragment.M = false;
        fragment.O();
        fragment.U = null;
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onDetach()"));
        }
        FragmentManager fragmentManager = fragment.B;
        if (!fragmentManager.J) {
            fragmentManager.n();
            fragment.B = new FragmentManagerImpl();
        }
        this.a.e(fragment, false);
        fragment.f = -1;
        fragment.A = null;
        fragment.C = null;
        fragment.z = null;
        if (!fragment.r || fragment.F()) {
            FragmentManagerViewModel fragmentManagerViewModel = this.b.d;
            if (!((fragmentManagerViewModel.g.containsKey(fragment.k) && fragmentManagerViewModel.j) ? fragmentManagerViewModel.k : true)) {
                return;
            }
        }
        if (FragmentManager.P(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.C();
    }

    public final void j() {
        Fragment fragment = this.c;
        if (fragment.u && fragment.v && !fragment.x) {
            if (FragmentManager.P(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            Bundle bundle = fragment.g;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            LayoutInflater layoutInflaterP = fragment.P(bundle2);
            fragment.U = layoutInflaterP;
            fragment.Z(layoutInflaterP, null, bundle2);
            View view = fragment.O;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.O.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.G) {
                    fragment.O.setVisibility(8);
                }
                Bundle bundle3 = fragment.g;
                fragment.X(fragment.O, bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
                fragment.B.w(2);
                this.a.m(fragment, fragment.O, bundle2, false);
                fragment.f = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.d;
        Fragment fragment = this.c;
        if (z) {
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = fragment.f;
                FragmentStore fragmentStore = this.b;
                if (iD == i) {
                    if (!z2 && i == -1 && fragment.r && !fragment.F() && !fragment.t) {
                        if (FragmentManager.P(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        fragmentStore.d.p(fragment, true);
                        fragmentStore.h(this);
                        if (FragmentManager.P(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.C();
                    }
                    if (fragment.T) {
                        if (fragment.O != null && (viewGroup = fragment.N) != null) {
                            SpecialEffectsController specialEffectsControllerI = SpecialEffectsController.i(viewGroup, fragment.v());
                            boolean z3 = fragment.G;
                            SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = SpecialEffectsController.Operation.LifecycleImpact.f;
                            if (z3) {
                                if (FragmentManager.P(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                specialEffectsControllerI.d(SpecialEffectsController.Operation.State.h, lifecycleImpact, this);
                            } else {
                                if (FragmentManager.P(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                specialEffectsControllerI.d(SpecialEffectsController.Operation.State.g, lifecycleImpact, this);
                            }
                        }
                        FragmentManager fragmentManager = fragment.z;
                        if (fragmentManager != null && fragment.q && FragmentManager.Q(fragment)) {
                            fragmentManager.G = true;
                        }
                        fragment.T = false;
                        fragment.B.q();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.t) {
                                if (((Bundle) fragmentStore.c.get(fragment.k)) == null) {
                                    fragmentStore.i(fragment.k, o());
                                }
                            }
                            g();
                            break;
                        case 1:
                            h();
                            fragment.f = 1;
                            break;
                        case 2:
                            fragment.v = false;
                            fragment.f = 2;
                            break;
                        case 3:
                            if (FragmentManager.P(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.t) {
                                fragmentStore.i(fragment.k, o());
                            } else if (fragment.O != null && fragment.h == null) {
                                p();
                            }
                            if (fragment.O != null && (viewGroup2 = fragment.N) != null) {
                                SpecialEffectsController specialEffectsControllerI2 = SpecialEffectsController.i(viewGroup2, fragment.v());
                                if (FragmentManager.P(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                specialEffectsControllerI2.d(SpecialEffectsController.Operation.State.f, SpecialEffectsController.Operation.LifecycleImpact.h, this);
                            }
                            fragment.f = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case 5:
                            fragment.f = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.O != null && (viewGroup3 = fragment.N) != null) {
                                SpecialEffectsController specialEffectsControllerI3 = SpecialEffectsController.i(viewGroup3, fragment.v());
                                SpecialEffectsController.Operation.State stateB = SpecialEffectsController.Operation.State.Companion.b(fragment.O.getVisibility());
                                if (FragmentManager.P(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                specialEffectsControllerI3.d(stateB, SpecialEffectsController.Operation.LifecycleImpact.g, this);
                            }
                            fragment.f = 4;
                            break;
                        case 5:
                            q();
                            break;
                        case 6:
                            fragment.f = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.B.w(5);
        if (fragment.O != null) {
            fragment.Z.c(Lifecycle.Event.ON_PAUSE);
        }
        fragment.Y.f(Lifecycle.Event.ON_PAUSE);
        fragment.f = 6;
        fragment.M = false;
        fragment.S();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onPause()"));
        }
        this.a.f(fragment, false);
    }

    public final void m(ClassLoader classLoader) {
        Fragment fragment = this.c;
        Bundle bundle = fragment.g;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.g.getBundle("savedInstanceState") == null) {
            fragment.g.putBundle("savedInstanceState", new Bundle());
        }
        try {
            fragment.h = fragment.g.getSparseParcelableArray("viewState");
            fragment.i = fragment.g.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) fragment.g.getParcelable("state");
            if (fragmentState != null) {
                fragment.n = fragmentState.q;
                fragment.o = fragmentState.r;
                Boolean bool = fragment.j;
                if (bool != null) {
                    fragment.Q = bool.booleanValue();
                    fragment.j = null;
                } else {
                    fragment.Q = fragmentState.s;
                }
            }
            if (fragment.Q) {
                return;
            }
            fragment.P = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fragment, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        Fragment.AnimationInfo animationInfo = fragment.R;
        View view = animationInfo == null ? null : animationInfo.k;
        if (view != null) {
            if (view == fragment.O) {
                zRequestFocus = view.requestFocus();
                if (FragmentManager.P(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(fragment);
                    sb.append(" resulting in focused view ");
                    sb.append(fragment.O.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.O) {
                            zRequestFocus = view.requestFocus();
                            if (FragmentManager.P(2)) {
                                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb2.append(view);
                                sb2.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb2.append(str);
                                sb2.append(" on Fragment ");
                                sb2.append(fragment);
                                sb2.append(" resulting in focused view ");
                                sb2.append(fragment.O.findFocus());
                                Log.v("FragmentManager", sb2.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        fragment.m().k = null;
        fragment.B.W();
        fragment.B.C(true);
        fragment.f = 7;
        fragment.M = false;
        fragment.T();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onResume()"));
        }
        LifecycleRegistry lifecycleRegistry = fragment.Y;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        lifecycleRegistry.f(event);
        if (fragment.O != null) {
            fragment.Z.j.f(event);
        }
        FragmentManager fragmentManager = fragment.B;
        fragmentManager.H = false;
        fragmentManager.I = false;
        fragmentManager.O.l = false;
        fragmentManager.w(7);
        this.a.i(fragment, false);
        this.b.i(fragment.k, null);
        fragment.g = null;
        fragment.h = null;
        fragment.i = null;
    }

    public final Bundle o() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.c;
        if (fragment.f == -1 && (bundle = fragment.g) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(fragment));
        if (fragment.f > -1) {
            Bundle bundle3 = new Bundle();
            fragment.U(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.j(fragment, bundle3, false);
            Bundle bundle4 = new Bundle();
            fragment.c0.b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleH0 = fragment.B.h0();
            if (!bundleH0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleH0);
            }
            if (fragment.O != null) {
                p();
            }
            SparseArray<? extends Parcelable> sparseArray = fragment.h;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.i;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.l;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void p() {
        Fragment fragment = this.c;
        if (fragment.O == null) {
            return;
        }
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.O);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.O.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.h = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.Z.k.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.i = bundle;
    }

    public final void q() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.B.W();
        fragment.B.C(true);
        fragment.f = 5;
        fragment.M = false;
        fragment.V();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onStart()"));
        }
        LifecycleRegistry lifecycleRegistry = fragment.Y;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        lifecycleRegistry.f(event);
        if (fragment.O != null) {
            fragment.Z.j.f(event);
        }
        FragmentManager fragmentManager = fragment.B;
        fragmentManager.H = false;
        fragmentManager.I = false;
        fragmentManager.O.l = false;
        fragmentManager.w(5);
        this.a.k(fragment, false);
    }

    public final void r() {
        boolean zP = FragmentManager.P(3);
        Fragment fragment = this.c;
        if (zP) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        FragmentManager fragmentManager = fragment.B;
        fragmentManager.I = true;
        fragmentManager.O.l = true;
        fragmentManager.w(4);
        if (fragment.O != null) {
            fragment.Z.c(Lifecycle.Event.ON_STOP);
        }
        fragment.Y.f(Lifecycle.Event.ON_STOP);
        fragment.f = 4;
        fragment.M = false;
        fragment.W();
        if (!fragment.M) {
            throw new SuperNotCalledException(e3.k("Fragment ", fragment, " did not call through to super.onStop()"));
        }
        this.a.l(fragment, false);
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment) {
        this.a = fragmentLifecycleCallbacksDispatcher;
        this.b = fragmentStore;
        this.c = fragment;
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment, Bundle bundle) {
        this.a = fragmentLifecycleCallbacksDispatcher;
        this.b = fragmentStore;
        this.c = fragment;
        fragment.h = null;
        fragment.i = null;
        fragment.y = 0;
        fragment.v = false;
        fragment.q = false;
        Fragment fragment2 = fragment.m;
        fragment.n = fragment2 != null ? fragment2.k : null;
        fragment.m = null;
        fragment.g = bundle;
        fragment.l = bundle.getBundle("arguments");
    }
}
