package defpackage;

import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.internal.NavBackStackEntryImpl;
import androidx.navigation.internal.NavControllerImpl;
import androidx.os.internal.SavedStateRegistryImpl;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h4 implements LifecycleEventObserver {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h4(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Window window;
        View viewPeekDecorView;
        int i = this.f;
        int i2 = 0;
        Object obj = this.g;
        switch (i) {
            case 0:
                ComponentActivity componentActivity = (ComponentActivity) obj;
                int i3 = ComponentActivity.y;
                if (event == Lifecycle.Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                FragmentNavigator fragmentNavigator = (FragmentNavigator) obj;
                if (event == Lifecycle.Event.ON_DESTROY) {
                    Fragment fragment = (Fragment) lifecycleOwner;
                    Object obj2 = null;
                    for (Object obj3 : (Iterable) fragmentNavigator.b().f.getValue()) {
                        if (Intrinsics.a(((NavBackStackEntry) obj3).k, fragment.F)) {
                            obj2 = obj3;
                        }
                    }
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj2;
                    if (navBackStackEntry != null) {
                        if (FragmentNavigator.n()) {
                            Log.v("FragmentNavigator", "Marking transition complete for entry " + navBackStackEntry + " due to fragment " + lifecycleOwner + " lifecycle reaching DESTROYED");
                        }
                        fragmentNavigator.b().b(navBackStackEntry);
                    }
                }
                break;
            case 2:
                NavControllerImpl navControllerImpl = (NavControllerImpl) obj;
                navControllerImpl.r = event.a();
                if (navControllerImpl.c != null) {
                    ArrayList arrayListM0 = CollectionsKt.m0(navControllerImpl.f);
                    int size = arrayListM0.size();
                    while (i2 < size) {
                        Object obj4 = arrayListM0.get(i2);
                        i2++;
                        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj4;
                        navBackStackEntry2.getClass();
                        NavBackStackEntryImpl navBackStackEntryImpl = navBackStackEntry2.m;
                        navBackStackEntryImpl.getClass();
                        navBackStackEntryImpl.a.i = event.a();
                        navBackStackEntryImpl.d = event.a();
                        navBackStackEntryImpl.c();
                    }
                }
                break;
            case 3:
                SavedStateRegistryImpl savedStateRegistryImpl = (SavedStateRegistryImpl) obj;
                if (event == Lifecycle.Event.ON_START) {
                    savedStateRegistryImpl.h = true;
                } else if (event == Lifecycle.Event.ON_STOP) {
                    savedStateRegistryImpl.h = false;
                }
                break;
            case 4:
                ((Function1) obj).i(event);
                break;
            default:
                AbstractComposeView abstractComposeView = (AbstractComposeView) obj;
                if (event == Lifecycle.Event.ON_DESTROY) {
                    abstractComposeView.c();
                }
                break;
        }
    }
}
