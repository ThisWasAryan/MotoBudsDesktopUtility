package androidx.navigation;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.internal.NavBackStackEntryStateImpl;
import androidx.navigation.internal.NavContext;
import androidx.os.SavedStateWriter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavBackStackEntryState;", "", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavBackStackEntryState {
    public final NavBackStackEntryStateImpl a;

    public NavBackStackEntryState(Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(NavBackStackEntryState.class.getClassLoader());
        this.a = new NavBackStackEntryStateImpl(bundle);
    }

    public final NavBackStackEntry a(NavContext navContext, NavDestination navDestination, Lifecycle.State state, NavControllerViewModel navControllerViewModel) {
        navContext.getClass();
        state.getClass();
        NavBackStackEntryStateImpl navBackStackEntryStateImpl = this.a;
        Bundle bundle = navBackStackEntryStateImpl.c;
        if (bundle != null) {
            bundle.setClassLoader(navContext.a.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = navBackStackEntryStateImpl.a;
        Bundle bundle3 = navBackStackEntryStateImpl.d;
        str.getClass();
        return new NavBackStackEntry(navContext, navDestination, bundle2, state, navControllerViewModel, str, bundle3);
    }

    public final Bundle b() {
        NavBackStackEntryStateImpl navBackStackEntryStateImpl = this.a;
        navBackStackEntryStateImpl.getClass();
        Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        String str = navBackStackEntryStateImpl.a;
        str.getClass();
        bundleA.putString("nav-entry-state:id", str);
        bundleA.putInt("nav-entry-state:destination-id", navBackStackEntryStateImpl.b);
        Bundle bundleA2 = navBackStackEntryStateImpl.c;
        if (bundleA2 == null) {
            bundleA2 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        bundleA.putBundle("nav-entry-state:args", bundleA2);
        SavedStateWriter.b(bundleA, "nav-entry-state:saved-state", navBackStackEntryStateImpl.d);
        return bundleA;
    }

    public NavBackStackEntryState(NavBackStackEntry navBackStackEntry) {
        navBackStackEntry.getClass();
        this.a = new NavBackStackEntryStateImpl(navBackStackEntry, navBackStackEntry.g.g.e);
    }
}
