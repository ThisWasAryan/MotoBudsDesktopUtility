package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.arch.core.util.Function;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.loader.app.LoaderManager;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryController;
import androidx.os.SavedStateRegistryOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.fragment.BaseFragment;
import defpackage.e3;
import defpackage.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ActivityResultCaller {
    public static final Object g0 = new Object();
    public FragmentHostCallback A;
    public Fragment C;
    public int D;
    public int E;
    public String F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean M;
    public ViewGroup N;
    public View O;
    public boolean P;
    public AnimationInfo R;
    public final Runnable S;
    public boolean T;
    public LayoutInflater U;
    public boolean V;
    public String W;
    public Lifecycle.State X;
    public LifecycleRegistry Y;
    public FragmentViewLifecycleOwner Z;
    public final MutableLiveData a0;
    public SavedStateViewModelFactory b0;
    public SavedStateRegistryController c0;
    public final AtomicInteger d0;
    public final ArrayList e0;
    public final AnonymousClass2 f0;
    public Bundle g;
    public SparseArray h;
    public Bundle i;
    public Boolean j;
    public Bundle l;
    public Fragment m;
    public int o;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public FragmentManager z;
    public int f = -1;
    public String k = UUID.randomUUID().toString();
    public String n = null;
    public Boolean p = null;
    public FragmentManager B = new FragmentManagerImpl();
    public boolean L = true;
    public boolean Q = true;

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends OnPreAttachedListener {
        public AnonymousClass2() {
        }

        @Override // androidx.fragment.app.Fragment.OnPreAttachedListener
        public final void a() {
            Fragment fragment = Fragment.this;
            fragment.c0.a.a();
            SavedStateHandleSupport.b(fragment);
            Bundle bundle = fragment.g;
            fragment.c0.a(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 extends FragmentContainer {
        public AnonymousClass5() {
        }

        @Override // androidx.fragment.app.FragmentContainer
        public final View e(int i) {
            Fragment fragment = Fragment.this;
            View view = fragment.O;
            if (view != null) {
                return view.findViewById(i);
            }
            j.m(e3.k("Fragment ", fragment, " does not have a view"));
            return null;
        }

        @Override // androidx.fragment.app.FragmentContainer
        public final boolean i() {
            return Fragment.this.O != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass7 implements Function<Void, ActivityResultRegistry> {
        public final /* synthetic */ BaseFragment f;

        public AnonymousClass7(BaseFragment baseFragment) {
            this.f = baseFragment;
        }

        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            BaseFragment baseFragment = this.f;
            Object obj2 = baseFragment.A;
            return obj2 instanceof ActivityResultRegistryOwner ? ((ActivityResultRegistryOwner) obj2).l() : baseFragment.b0().n;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass8 implements Function<Void, ActivityResultRegistry> {
        @Override // androidx.arch.core.util.Function
        public final /* bridge */ /* synthetic */ Object apply(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnimationInfo {
        public boolean a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public Object g;
        public Object h;
        public Object i;
        public float j;
        public View k;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InstantiationException extends RuntimeException {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class OnPreAttachedListener {
        public abstract void a();
    }

    public Fragment() {
        new Runnable() { // from class: androidx.fragment.app.Fragment.1
            @Override // java.lang.Runnable
            public final void run() {
                Fragment fragment = Fragment.this;
                if (fragment.R != null) {
                    fragment.m().getClass();
                }
            }
        };
        this.X = Lifecycle.State.j;
        this.a0 = new MutableLiveData();
        this.d0 = new AtomicInteger();
        this.e0 = new ArrayList();
        this.f0 = new AnonymousClass2();
        B();
    }

    public final LifecycleOwner A() {
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner = this.Z;
        if (fragmentViewLifecycleOwner != null) {
            return fragmentViewLifecycleOwner;
        }
        j.m(e3.k("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
        return null;
    }

    public final void B() {
        this.Y = new LifecycleRegistry(this);
        this.c0 = SavedStateRegistryController.Companion.a(this);
        this.b0 = null;
        ArrayList arrayList = this.e0;
        AnonymousClass2 anonymousClass2 = this.f0;
        if (arrayList.contains(anonymousClass2)) {
            return;
        }
        if (this.f >= 0) {
            anonymousClass2.a();
        } else {
            arrayList.add(anonymousClass2);
        }
    }

    public final void C() {
        B();
        this.W = this.k;
        this.k = UUID.randomUUID().toString();
        this.q = false;
        this.r = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.y = 0;
        this.z = null;
        this.B = new FragmentManagerImpl();
        this.A = null;
        this.D = 0;
        this.E = 0;
        this.F = null;
        this.G = false;
        this.H = false;
    }

    public final boolean D() {
        return this.A != null && this.q;
    }

    public final boolean E() {
        if (this.G) {
            return true;
        }
        FragmentManager fragmentManager = this.z;
        if (fragmentManager != null) {
            Fragment fragment = this.C;
            fragmentManager.getClass();
            if (fragment == null ? false : fragment.E()) {
                return true;
            }
        }
        return false;
    }

    public final boolean F() {
        return this.y > 0;
    }

    public void G() {
        this.M = true;
    }

    public void H(int i, int i2, Intent intent) {
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void I(Activity activity) {
        this.M = true;
    }

    public void J(Context context) {
        this.M = true;
        FragmentHostCallback fragmentHostCallback = this.A;
        AppCompatActivity appCompatActivity = fragmentHostCallback == null ? null : fragmentHostCallback.f;
        if (appCompatActivity != null) {
            this.M = false;
            I(appCompatActivity);
        }
    }

    public void K(Bundle bundle) {
        Bundle bundle2;
        this.M = true;
        Bundle bundle3 = this.g;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.B.g0(bundle2);
            this.B.l();
        }
        FragmentManager fragmentManager = this.B;
        if (fragmentManager.v >= 1) {
            return;
        }
        fragmentManager.l();
    }

    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void M() {
        this.M = true;
    }

    public void N() {
        this.M = true;
    }

    public void O() {
        this.M = true;
    }

    public LayoutInflater P(Bundle bundle) {
        FragmentHostCallback fragmentHostCallback = this.A;
        if (fragmentHostCallback == null) {
            j.m("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        LayoutInflater layoutInflaterV = fragmentHostCallback.v();
        layoutInflaterV.setFactory2(this.B.f);
        return layoutInflaterV;
    }

    public void Q(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.M = true;
        FragmentHostCallback fragmentHostCallback = this.A;
        if ((fragmentHostCallback == null ? null : fragmentHostCallback.f) != null) {
            this.M = true;
        }
    }

    public void S() {
        this.M = true;
    }

    public void T() {
        this.M = true;
    }

    public void V() {
        this.M = true;
    }

    public void W() {
        this.M = true;
    }

    public void Y(Bundle bundle) {
        this.M = true;
    }

    public void Z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.B.W();
        this.x = true;
        this.Z = new FragmentViewLifecycleOwner(this, n(), new b(this));
        View viewL = L(layoutInflater, viewGroup, bundle);
        this.O = viewL;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner = this.Z;
        if (viewL == null) {
            if (fragmentViewLifecycleOwner.j == null) {
                this.Z = null;
                return;
            } else {
                j.m("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        fragmentViewLifecycleOwner.d();
        if (FragmentManager.P(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.O + " for Fragment " + this);
        }
        View view = this.O;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner2 = this.Z;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, fragmentViewLifecycleOwner2);
        View view2 = this.O;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner3 = this.Z;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, fragmentViewLifecycleOwner3);
        View view3 = this.O;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner4 = this.Z;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, fragmentViewLifecycleOwner4);
        this.a0.k(this.Z);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: a */
    public final LifecycleRegistry getF() {
        return this.Y;
    }

    public final ActivityResultLauncher a0(final ActivityResultCallback activityResultCallback, final ActivityResultContract activityResultContract) {
        final BaseFragment baseFragment = (BaseFragment) this;
        final AnonymousClass7 anonymousClass7 = new AnonymousClass7(baseFragment);
        if (this.f > 1) {
            j.m(e3.k("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
            return null;
        }
        final AtomicReference atomicReference = new AtomicReference();
        OnPreAttachedListener onPreAttachedListener = new OnPreAttachedListener() { // from class: androidx.fragment.app.Fragment.9
            @Override // androidx.fragment.app.Fragment.OnPreAttachedListener
            public final void a() {
                StringBuilder sb = new StringBuilder("fragment_");
                BaseFragment baseFragment2 = baseFragment;
                sb.append(baseFragment2.k);
                sb.append("_rq#");
                sb.append(baseFragment2.d0.getAndIncrement());
                atomicReference.set(((ActivityResultRegistry) ((AnonymousClass7) anonymousClass7).apply(null)).d(sb.toString(), baseFragment2, activityResultContract, activityResultCallback));
            }
        };
        if (this.f >= 0) {
            onPreAttachedListener.a();
        } else {
            this.e0.add(onPreAttachedListener);
        }
        return new ActivityResultLauncher<Object>() { // from class: androidx.fragment.app.Fragment.10
            @Override // androidx.activity.result.ActivityResultLauncher
            public final void a(Object obj) {
                ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) atomicReference.get();
                if (activityResultLauncher != null) {
                    activityResultLauncher.a(obj);
                } else {
                    j.m("Operation cannot be started before fragment is in created state");
                }
            }
        };
    }

    public final FragmentActivity b0() {
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null) {
            return fragmentActivityE;
        }
        j.m(e3.k("Fragment ", this, " not attached to an activity."));
        return null;
    }

    public final Bundle c0() {
        Bundle bundle = this.l;
        if (bundle != null) {
            return bundle;
        }
        j.m(e3.k("Fragment ", this, " does not have any arguments."));
        return null;
    }

    public final Context d0() {
        Context contextS = s();
        if (contextS != null) {
            return contextS;
        }
        j.m(e3.k("Fragment ", this, " not attached to a context."));
        return null;
    }

    public final Fragment e0() {
        Fragment fragment = this.C;
        if (fragment != null) {
            return fragment;
        }
        if (s() == null) {
            j.m(e3.k("Fragment ", this, " is not attached to any Fragment or host"));
            return null;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this);
        Context contextS = s();
        sb.append(" is not a child Fragment, it is directly attached to ");
        sb.append(contextS);
        throw new IllegalStateException(sb.toString());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final View f0() {
        View view = this.O;
        if (view != null) {
            return view;
        }
        j.m(e3.k("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public final void g0(int i, int i2, int i3, int i4) {
        if (this.R == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m().b = i;
        m().c = i2;
        m().d = i3;
        m().e = i4;
    }

    public final void h0(Bundle bundle) {
        FragmentManager fragmentManager = this.z;
        if (fragmentManager != null) {
            if (fragmentManager == null ? false : fragmentManager.U()) {
                j.m("Fragment already added and state has been saved");
                return;
            }
        }
        this.l = bundle;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory i() {
        Application application = null;
        if (this.z == null) {
            j.m("Can't access ViewModels from detached fragment");
            return null;
        }
        if (this.b0 == null) {
            for (Context applicationContext = d0().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
            }
            if (application == null && FragmentManager.P(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + d0().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.b0 = new SavedStateViewModelFactory(application, this, this.l);
        }
        return this.b0;
    }

    public final void i0(boolean z) {
        if (this.L != z) {
            this.L = z;
            if (this.K && D() && !E()) {
                this.A.w();
            }
        }
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final CreationExtras j() {
        Application application;
        Context applicationContext = d0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.P(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + d0().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(0);
        LinkedHashMap linkedHashMap = mutableCreationExtras.a;
        if (application != null) {
            linkedHashMap.put(ViewModelProvider.AndroidViewModelFactory.d, application);
        }
        linkedHashMap.put(SavedStateHandleSupport.a, this);
        linkedHashMap.put(SavedStateHandleSupport.b, this);
        Bundle bundle = this.l;
        if (bundle != null) {
            linkedHashMap.put(SavedStateHandleSupport.c, bundle);
        }
        return mutableCreationExtras;
    }

    public final void j0(boolean z) {
        FragmentStrictMode.Policy policy = FragmentStrictMode.a;
        FragmentStrictMode.b(new SetRetainInstanceUsageViolation(this, "Attempting to set retain instance for fragment " + this));
        FragmentStrictMode.a(this).getClass();
        this.I = z;
        FragmentManager fragmentManager = this.z;
        if (fragmentManager == null) {
            this.J = true;
            return;
        }
        FragmentManagerViewModel fragmentManagerViewModel = fragmentManager.O;
        if (z) {
            fragmentManagerViewModel.o(this);
        } else {
            fragmentManagerViewModel.s(this);
        }
    }

    public FragmentContainer k() {
        return new AnonymousClass5();
    }

    public final void k0(boolean z) {
        FragmentStrictMode.Policy policy = FragmentStrictMode.a;
        FragmentStrictMode.b(new SetUserVisibleHintViolation(this, "Attempting to set user visible hint to " + z + " for fragment " + this));
        FragmentStrictMode.a(this).getClass();
        boolean z2 = false;
        if (!this.Q && z && this.f < 5 && this.z != null && D() && this.V) {
            FragmentManager fragmentManager = this.z;
            FragmentStateManager fragmentStateManagerH = fragmentManager.h(this);
            Fragment fragment = fragmentStateManagerH.c;
            if (fragment.P) {
                if (fragmentManager.b) {
                    fragmentManager.K = true;
                } else {
                    fragment.P = false;
                    fragmentStateManagerH.k();
                }
            }
        }
        this.Q = z;
        if (this.f < 5 && !z) {
            z2 = true;
        }
        this.P = z2;
        if (this.g != null) {
            this.j = Boolean.valueOf(z);
        }
    }

    public void l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.D));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.E));
        printWriter.print(" mTag=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f);
        printWriter.print(" mWho=");
        printWriter.print(this.k);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.y);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.q);
        printWriter.print(" mRemoving=");
        printWriter.print(this.r);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.u);
        printWriter.print(" mInLayout=");
        printWriter.println(this.v);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.G);
        printWriter.print(" mDetached=");
        printWriter.print(this.H);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.L);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.K);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.I);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Q);
        if (this.z != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.z);
        }
        if (this.A != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.A);
        }
        if (this.C != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.C);
        }
        if (this.l != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.l);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.g);
        }
        if (this.h != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.h);
        }
        if (this.i != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.i);
        }
        Fragment fragmentZ = z(false);
        if (fragmentZ != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentZ);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.o);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        AnimationInfo animationInfo = this.R;
        printWriter.println(animationInfo == null ? false : animationInfo.a);
        AnimationInfo animationInfo2 = this.R;
        if ((animationInfo2 == null ? 0 : animationInfo2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            AnimationInfo animationInfo3 = this.R;
            printWriter.println(animationInfo3 == null ? 0 : animationInfo3.b);
        }
        AnimationInfo animationInfo4 = this.R;
        if ((animationInfo4 == null ? 0 : animationInfo4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            AnimationInfo animationInfo5 = this.R;
            printWriter.println(animationInfo5 == null ? 0 : animationInfo5.c);
        }
        AnimationInfo animationInfo6 = this.R;
        if ((animationInfo6 == null ? 0 : animationInfo6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            AnimationInfo animationInfo7 = this.R;
            printWriter.println(animationInfo7 == null ? 0 : animationInfo7.d);
        }
        AnimationInfo animationInfo8 = this.R;
        if ((animationInfo8 == null ? 0 : animationInfo8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            AnimationInfo animationInfo9 = this.R;
            printWriter.println(animationInfo9 != null ? animationInfo9.e : 0);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.O);
        }
        if (s() != null) {
            LoaderManager.b(this).a(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.B + ":");
        this.B.y(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final void l0(Intent intent) {
        FragmentHostCallback fragmentHostCallback = this.A;
        if (fragmentHostCallback == null) {
            j.m(e3.k("Fragment ", this, " not attached to Activity"));
        } else {
            intent.getClass();
            fragmentHostCallback.g.startActivity(intent, null);
        }
    }

    public final AnimationInfo m() {
        if (this.R == null) {
            AnimationInfo animationInfo = new AnimationInfo();
            Object obj = g0;
            animationInfo.g = obj;
            animationInfo.h = obj;
            animationInfo.i = obj;
            animationInfo.j = 1.0f;
            animationInfo.k = null;
            this.R = animationInfo;
        }
        return this.R;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore n() {
        if (this.z == null) {
            j.m("Can't access ViewModels from detached fragment");
            return null;
        }
        int iU = u();
        Lifecycle.State state = Lifecycle.State.f;
        if (iU == 1) {
            j.m("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.z.O.i;
        ViewModelStore viewModelStore = (ViewModelStore) map.get(this.k);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        map.put(this.k, viewModelStore2);
        return viewModelStore2;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final FragmentActivity e() {
        FragmentHostCallback fragmentHostCallback = this.A;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.f;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.M = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        b0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.M = true;
    }

    @Override // androidx.os.SavedStateRegistryOwner
    public final SavedStateRegistry p() {
        return this.c0.b;
    }

    public final FragmentManager r() {
        if (this.A != null) {
            return this.B;
        }
        j.m(e3.k("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public Context s() {
        FragmentHostCallback fragmentHostCallback = this.A;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.g;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.A == null) {
            j.m(e3.k("Fragment ", this, " not attached to Activity"));
            return;
        }
        FragmentManager fragmentManagerV = v();
        if (fragmentManagerV.C != null) {
            String str = this.k;
            FragmentManager.LaunchedFragmentInfo launchedFragmentInfo = new FragmentManager.LaunchedFragmentInfo();
            launchedFragmentInfo.f = str;
            launchedFragmentInfo.g = i;
            fragmentManagerV.F.addLast(launchedFragmentInfo);
            fragmentManagerV.C.a(intent);
            return;
        }
        FragmentHostCallback fragmentHostCallback = fragmentManagerV.w;
        fragmentHostCallback.getClass();
        intent.getClass();
        if (i == -1) {
            fragmentHostCallback.g.startActivity(intent, null);
        } else {
            j.m("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final LayoutInflater t() {
        LayoutInflater layoutInflater = this.U;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterP = P(null);
        this.U = layoutInflaterP;
        return layoutInflaterP;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.k);
        if (this.D != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.D));
        }
        if (this.F != null) {
            sb.append(" tag=");
            sb.append(this.F);
        }
        sb.append(")");
        return sb.toString();
    }

    public final int u() {
        Lifecycle.State state = this.X;
        return (state == Lifecycle.State.g || this.C == null) ? state.ordinal() : Math.min(state.ordinal(), this.C.u());
    }

    public final FragmentManager v() {
        FragmentManager fragmentManager = this.z;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        j.m(e3.k("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public final Resources w() {
        return d0().getResources();
    }

    public final String x(int i) {
        return w().getString(i);
    }

    public final String y(int i, Object... objArr) {
        return w().getString(i, objArr);
    }

    public final Fragment z(boolean z) {
        String str;
        if (z) {
            FragmentStrictMode.Policy policy = FragmentStrictMode.a;
            FragmentStrictMode.b(new GetTargetFragmentUsageViolation(this, "Attempting to get target fragment from fragment " + this));
            FragmentStrictMode.a(this).getClass();
        }
        Fragment fragment = this.m;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.z;
        if (fragmentManager == null || (str = this.n) == null) {
            return null;
        }
        return fragmentManager.c.b(str);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public final Bundle f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f);
        }

        /* JADX INFO: renamed from: androidx.fragment.app.Fragment$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        public SavedState(Bundle bundle) {
            this.f = bundle;
        }
    }

    public void R(boolean z) {
    }

    public void U(Bundle bundle) {
    }

    public void X(View view, Bundle bundle) {
    }
}
