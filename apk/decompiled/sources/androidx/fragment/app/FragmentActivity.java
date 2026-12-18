package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import defpackage.i4;
import defpackage.j4;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements ActivityCompat.OnRequestPermissionsResultCallback, ActivityCompat.RequestPermissionsRequestCodeValidator {
    public static final /* synthetic */ int E = 0;
    public boolean B;
    public boolean C;
    public final FragmentController z;
    public final LifecycleRegistry A = new LifecycleRegistry(this);
    public boolean D = true;

    public FragmentActivity() {
        final AppCompatActivity appCompatActivity = (AppCompatActivity) this;
        this.z = new FragmentController(new HostCallbacks(appCompatActivity));
        this.i.b.c("android:support:lifecycle", new i4(2, appCompatActivity));
        final int i = 0;
        this.o.add(new Consumer() { // from class: u6
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i2 = i;
                AppCompatActivity appCompatActivity2 = appCompatActivity;
                switch (i2) {
                    case 0:
                        appCompatActivity2.z.a();
                        break;
                    default:
                        appCompatActivity2.z.a();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.q.add(new Consumer() { // from class: u6
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i3 = i2;
                AppCompatActivity appCompatActivity2 = appCompatActivity;
                switch (i3) {
                    case 0:
                        appCompatActivity2.z.a();
                        break;
                    default:
                        appCompatActivity2.z.a();
                        break;
                }
            }
        });
        v(new j4(appCompatActivity, 1));
    }

    public static boolean z(FragmentManager fragmentManager) {
        Lifecycle.State state = Lifecycle.State.h;
        boolean z = false;
        for (Fragment fragment : fragmentManager.c.f()) {
            if (fragment != null) {
                FragmentHostCallback fragmentHostCallback = fragment.A;
                if ((fragmentHostCallback == null ? null : fragmentHostCallback.u()) != null) {
                    z |= z(fragment.r());
                }
                FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.Z;
                if (fragmentViewLifecycleOwner != null) {
                    fragmentViewLifecycleOwner.d();
                    if (fragmentViewLifecycleOwner.j.d.compareTo(Lifecycle.State.i) >= 0) {
                        fragment.Z.j.h(state);
                        z = true;
                    }
                }
                if (fragment.Y.d.compareTo(Lifecycle.State.i) >= 0) {
                    fragment.Y.h(state);
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.B);
        printWriter.print(" mResumed=");
        printWriter.print(this.C);
        printWriter.print(" mStopped=");
        printWriter.print(this.D);
        if (getApplication() != null) {
            LoaderManager.b(this).a(str3, printWriter);
        }
        this.z.a.i.y(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.z.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.A.f(Lifecycle.Event.ON_CREATE);
        this.z.a.i.l();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.z.a.i.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.z.a.i.n();
        this.A.f(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.z.a.i.k();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.C = false;
        this.z.a.i.w(5);
        this.A.f(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.A.f(Lifecycle.Event.ON_RESUME);
        FragmentManager fragmentManager = this.z.a.i;
        fragmentManager.H = false;
        fragmentManager.I = false;
        fragmentManager.O.l = false;
        fragmentManager.w(7);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.z.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        FragmentController fragmentController = this.z;
        fragmentController.a();
        super.onResume();
        this.C = true;
        fragmentController.a.i.C(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        FragmentController fragmentController = this.z;
        fragmentController.a();
        FragmentHostCallback fragmentHostCallback = fragmentController.a;
        super.onStart();
        this.D = false;
        if (!this.B) {
            this.B = true;
            FragmentManager fragmentManager = fragmentHostCallback.i;
            fragmentManager.H = false;
            fragmentManager.I = false;
            fragmentManager.O.l = false;
            fragmentManager.w(4);
        }
        fragmentHostCallback.i.C(true);
        this.A.f(Lifecycle.Event.ON_START);
        FragmentManager fragmentManager2 = fragmentHostCallback.i;
        fragmentManager2.H = false;
        fragmentManager2.I = false;
        fragmentManager2.O.l = false;
        fragmentManager2.w(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.z.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        FragmentManager fragmentManagerY;
        super.onStop();
        this.D = true;
        do {
            fragmentManagerY = y();
            Lifecycle.State state = Lifecycle.State.f;
        } while (z(fragmentManagerY));
        FragmentManager fragmentManager = this.z.a.i;
        fragmentManager.I = true;
        fragmentManager.O.l = true;
        fragmentManager.w(4);
        this.A.f(Lifecycle.Event.ON_STOP);
    }

    public final FragmentManager y() {
        return this.z.a.i;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.z.a.i.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class HostCallbacks extends FragmentHostCallback<FragmentActivity> implements OnConfigurationChangedProvider, OnTrimMemoryProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, ViewModelStoreOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, SavedStateRegistryOwner, FragmentOnAttachListener, MenuHost {
        public final /* synthetic */ AppCompatActivity j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HostCallbacks(AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
            this.j = appCompatActivity;
        }

        @Override // androidx.lifecycle.LifecycleOwner
        /* JADX INFO: renamed from: a */
        public final LifecycleRegistry getF() {
            return this.j.A;
        }

        @Override // androidx.activity.OnBackPressedDispatcherOwner
        /* JADX INFO: renamed from: b */
        public final OnBackPressedDispatcher getH() {
            return this.j.getH();
        }

        @Override // androidx.core.view.MenuHost
        public final void c(MenuProvider menuProvider) {
            this.j.c(menuProvider);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        public final View e(int i) {
            return this.j.findViewById(i);
        }

        @Override // androidx.core.content.OnConfigurationChangedProvider
        public final void f(Consumer consumer) {
            this.j.f(consumer);
        }

        @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
        public final void g(Consumer consumer) {
            this.j.g(consumer);
        }

        @Override // androidx.core.content.OnTrimMemoryProvider
        public final void h(Consumer consumer) {
            this.j.h(consumer);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        public final boolean i() {
            Window window = this.j.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        public final void j(PrintWriter printWriter, String[] strArr) {
            this.j.dump("  ", null, printWriter, strArr);
        }

        @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
        public final void k(Consumer consumer) {
            this.j.k(consumer);
        }

        @Override // androidx.activity.result.ActivityResultRegistryOwner
        public final ActivityResultRegistry l() {
            return this.j.n;
        }

        @Override // androidx.core.app.OnMultiWindowModeChangedProvider
        public final void m(Consumer consumer) {
            this.j.m(consumer);
        }

        @Override // androidx.lifecycle.ViewModelStoreOwner
        public final ViewModelStore n() {
            return this.j.n();
        }

        @Override // androidx.core.content.OnConfigurationChangedProvider
        public final void o(Consumer consumer) {
            this.j.o(consumer);
        }

        @Override // androidx.os.SavedStateRegistryOwner
        public final SavedStateRegistry p() {
            return this.j.i.b;
        }

        @Override // androidx.core.content.OnTrimMemoryProvider
        public final void r(Consumer consumer) {
            this.j.r(consumer);
        }

        @Override // androidx.core.view.MenuHost
        public final void s(MenuProvider menuProvider) {
            this.j.s(menuProvider);
        }

        @Override // androidx.core.app.OnMultiWindowModeChangedProvider
        public final void t(Consumer consumer) {
            this.j.t(consumer);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        public final FragmentActivity u() {
            return this.j;
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        public final LayoutInflater v() {
            AppCompatActivity appCompatActivity = this.j;
            return appCompatActivity.getLayoutInflater().cloneInContext(appCompatActivity);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        public final void w() {
            this.j.invalidateOptionsMenu();
        }

        @Override // androidx.fragment.app.FragmentOnAttachListener
        public final void d(FragmentManager fragmentManager, Fragment fragment) {
        }
    }
}
