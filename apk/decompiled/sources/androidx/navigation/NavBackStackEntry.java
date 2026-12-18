package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.navigation.internal.NavBackStackEntryImpl;
import androidx.navigation.internal.NavContext;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import defpackage.j;
import defpackage.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/HasDefaultViewModelProviderFactory;", "Landroidx/savedstate/SavedStateRegistryOwner;", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavBackStackEntry implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner {
    public final NavContext f;
    public NavDestination g;
    public final Bundle h;
    public Lifecycle.State i;
    public final NavViewModelStoreProvider j;
    public final String k;
    public final Bundle l;
    public final NavBackStackEntryImpl m = new NavBackStackEntryImpl(this);
    public final Lazy n = LazyKt.b(new o(26, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavBackStackEntry$Companion;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static NavBackStackEntry a(NavContext navContext, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider) {
            String string = UUID.randomUUID().toString();
            string.getClass();
            navDestination.getClass();
            state.getClass();
            return new NavBackStackEntry(navContext, navDestination, bundle, state, navViewModelStoreProvider, string, null);
        }
    }

    public NavBackStackEntry(NavContext navContext, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider, String str, Bundle bundle2) {
        this.f = navContext;
        this.g = navDestination;
        this.h = bundle;
        this.i = state;
        this.j = navViewModelStoreProvider;
        this.k = str;
        this.l = bundle2;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: a */
    public final LifecycleRegistry getK() {
        return this.m.k;
    }

    public final void c(Lifecycle.State state) {
        NavBackStackEntryImpl navBackStackEntryImpl = this.m;
        navBackStackEntryImpl.getClass();
        navBackStackEntryImpl.l = state;
        navBackStackEntryImpl.c();
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof NavBackStackEntry)) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
            Bundle bundle = navBackStackEntry.h;
            if (Intrinsics.a(this.k, navBackStackEntry.k) && Intrinsics.a(this.g, navBackStackEntry.g) && Intrinsics.a(this.m.k, navBackStackEntry.m.k) && Intrinsics.a(p(), navBackStackEntry.p())) {
                Bundle bundle2 = this.h;
                if (Intrinsics.a(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!Intrinsics.a(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.g.hashCode() + (this.k.hashCode() * 31);
        Bundle bundle = this.h;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return p().hashCode() + ((this.m.k.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return this.m.m;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final CreationExtras j() {
        Application application;
        NavBackStackEntryImpl navBackStackEntryImpl = this.m;
        navBackStackEntryImpl.getClass();
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(0);
        NavBackStackEntry navBackStackEntry = navBackStackEntryImpl.a;
        LinkedHashMap linkedHashMap = mutableCreationExtras.a;
        linkedHashMap.put(SavedStateHandleSupport.a, navBackStackEntry);
        linkedHashMap.put(SavedStateHandleSupport.b, navBackStackEntry);
        Bundle bundleA = navBackStackEntryImpl.a();
        if (bundleA != null) {
            linkedHashMap.put(SavedStateHandleSupport.c, bundleA);
        }
        NavContext navContext = this.f;
        if (navContext != null) {
            Context applicationContext = navContext.a.getApplicationContext();
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        } else {
            application = null;
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            linkedHashMap.put(ViewModelProvider.AndroidViewModelFactory.d, application2);
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore n() {
        NavBackStackEntryImpl navBackStackEntryImpl = this.m;
        if (!navBackStackEntryImpl.i) {
            j.m("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (navBackStackEntryImpl.k.d == Lifecycle.State.f) {
            j.m("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        NavViewModelStoreProvider navViewModelStoreProvider = navBackStackEntryImpl.e;
        if (navViewModelStoreProvider != null) {
            return navViewModelStoreProvider.d(navBackStackEntryImpl.f);
        }
        j.m("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        return null;
    }

    @Override // androidx.os.SavedStateRegistryOwner
    public final SavedStateRegistry p() {
        return this.m.h.b;
    }

    public final String toString() {
        return this.m.toString();
    }
}
