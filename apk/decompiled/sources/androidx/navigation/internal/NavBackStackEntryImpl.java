package androidx.navigation.internal;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavViewModelStoreProvider;
import androidx.os.SavedStateRegistryController;
import defpackage.j;
import defpackage.p9;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/internal/NavBackStackEntryImpl;", "", "SavedStateViewModel", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavBackStackEntryImpl {
    public final NavBackStackEntry a;
    public final NavDestination b;
    public final Bundle c;
    public Lifecycle.State d;
    public final NavViewModelStoreProvider e;
    public final String f;
    public final Bundle g;
    public final SavedStateRegistryController h;
    public boolean i;
    public final Lazy j;
    public final LifecycleRegistry k;
    public Lifecycle.State l;
    public final SavedStateViewModelFactory m;
    public final Lazy n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/internal/NavBackStackEntryImpl$SavedStateViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "handle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class SavedStateViewModel extends ViewModel {
        public final SavedStateHandle g;

        public SavedStateViewModel(@NotNull SavedStateHandle savedStateHandle) {
            savedStateHandle.getClass();
            this.g = savedStateHandle;
        }
    }

    public NavBackStackEntryImpl(NavBackStackEntry navBackStackEntry) {
        this.a = navBackStackEntry;
        this.b = navBackStackEntry.g;
        this.c = navBackStackEntry.h;
        this.d = navBackStackEntry.i;
        this.e = navBackStackEntry.j;
        this.f = navBackStackEntry.k;
        this.g = navBackStackEntry.l;
        this.h = SavedStateRegistryController.Companion.a(navBackStackEntry);
        Lazy lazyB = LazyKt.b(new p9(4));
        this.j = lazyB;
        this.k = new LifecycleRegistry(navBackStackEntry);
        this.l = Lifecycle.State.g;
        this.m = (SavedStateViewModelFactory) lazyB.getValue();
        this.n = LazyKt.b(new a());
    }

    public final Bundle a() {
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        bundleA.putAll(bundle);
        return bundleA;
    }

    public final SavedStateHandle b() {
        if (!this.i) {
            j.m("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (this.k.d != Lifecycle.State.f) {
            return ((SavedStateViewModel) ViewModelProvider.Companion.a(this.a, (ViewModelProvider.Factory) this.n.getValue()).a(Reflection.a(SavedStateViewModel.class))).g;
        }
        j.m("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
        return null;
    }

    public final void c() {
        if (!this.i) {
            SavedStateRegistryController savedStateRegistryController = this.h;
            savedStateRegistryController.a.a();
            this.i = true;
            if (this.e != null) {
                SavedStateHandleSupport.b(this.a);
            }
            savedStateRegistryController.a(this.g);
        }
        int iOrdinal = this.d.ordinal();
        int iOrdinal2 = this.l.ordinal();
        LifecycleRegistry lifecycleRegistry = this.k;
        if (iOrdinal < iOrdinal2) {
            lifecycleRegistry.h(this.d);
        } else {
            lifecycleRegistry.h(this.l);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Reflection.a(NavBackStackEntry.class).j());
        sb.append("(" + this.f + ')');
        sb.append(" destination=");
        sb.append(this.b);
        return sb.toString();
    }
}
