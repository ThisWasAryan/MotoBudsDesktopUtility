package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.OnBackPressedCallback;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.internal.NavContext;
import androidx.navigation.internal.NavControllerImpl;
import androidx.navigation.internal.NavDestinationImpl;
import defpackage.aa;
import defpackage.h9;
import defpackage.j;
import defpackage.ja;
import defpackage.ka;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/NavController;", "", "OnDestinationChangedListener", "NavControllerNavigatorState", "Companion", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class NavController {
    public final Context a;
    public final NavControllerImpl b = new NavControllerImpl(this, new ja(this, 0));
    public final NavContext c;
    public final Activity d;
    public boolean e;
    public final NavController$onBackPressedCallback$1 f;
    public final boolean g;
    public final Lazy h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/navigation/NavController$Companion;", "", "", "KEY_DEEP_LINK_IDS", "Ljava/lang/String;", "KEY_DEEP_LINK_ARGS", "KEY_DEEP_LINK_HANDLED", "KEY_DEEP_LINK_INTENT", "", "deepLinkSaveState", "Z", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0090\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavController$NavControllerNavigatorState;", "Landroidx/navigation/NavigatorState;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public class NavControllerNavigatorState extends NavigatorState {
        public final Navigator g;
        public final /* synthetic */ NavController h;

        public NavControllerNavigatorState(NavController navController, Navigator navigator) {
            navigator.getClass();
            this.h = navController;
            this.g = navigator;
        }

        @Override // androidx.navigation.NavigatorState
        public final NavBackStackEntry a(NavDestination navDestination, Bundle bundle) {
            NavControllerImpl navControllerImpl = this.h.b;
            navControllerImpl.getClass();
            return NavBackStackEntry.Companion.a(navControllerImpl.a.c, navDestination, bundle, navControllerImpl.h(), navControllerImpl.p);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006e  */
        @Override // androidx.navigation.NavigatorState
        public final void b(NavBackStackEntry navBackStackEntry) {
            NavControllerViewModel navControllerViewModel;
            ViewModelStore viewModelStore;
            navBackStackEntry.getClass();
            NavControllerImpl navControllerImpl = this.h.b;
            MutableStateFlow mutableStateFlow = navControllerImpl.i;
            String str = navBackStackEntry.k;
            LinkedHashMap linkedHashMap = navControllerImpl.x;
            boolean zA = Intrinsics.a(linkedHashMap.get(navBackStackEntry), Boolean.TRUE);
            super.b(navBackStackEntry);
            linkedHashMap.remove(navBackStackEntry);
            ArrayDeque arrayDeque = navControllerImpl.f;
            if (arrayDeque.contains(navBackStackEntry)) {
                if (this.d) {
                    return;
                }
                navControllerImpl.t();
                navControllerImpl.g.f(new ArrayList(arrayDeque));
                mutableStateFlow.f(navControllerImpl.p());
                return;
            }
            navControllerImpl.s(navBackStackEntry);
            if (navBackStackEntry.m.k.d.compareTo(Lifecycle.State.h) >= 0) {
                navBackStackEntry.c(Lifecycle.State.f);
            }
            if (!arrayDeque.isEmpty()) {
                Iterator<E> it = arrayDeque.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.a(((NavBackStackEntry) it.next()).k, str)) {
                    }
                }
                if (!zA) {
                    str.getClass();
                    viewModelStore = (ViewModelStore) navControllerViewModel.g.remove(str);
                    if (viewModelStore != null) {
                        viewModelStore.a();
                    }
                }
            } else if (!zA && (navControllerViewModel = navControllerImpl.p) != null) {
                str.getClass();
                viewModelStore = (ViewModelStore) navControllerViewModel.g.remove(str);
                if (viewModelStore != null) {
                    viewModelStore.a();
                }
            }
            navControllerImpl.t();
            mutableStateFlow.f(navControllerImpl.p());
        }

        @Override // androidx.navigation.NavigatorState
        public final void d(NavBackStackEntry navBackStackEntry, boolean z) {
            NavControllerImpl navControllerImpl = this.h.b;
            navControllerImpl.getClass();
            Navigator navigatorB = navControllerImpl.t.b(navBackStackEntry.g.f);
            navControllerImpl.x.put(navBackStackEntry, Boolean.valueOf(z));
            if (!navigatorB.equals(this.g)) {
                Object obj = navControllerImpl.u.get(navigatorB);
                obj.getClass();
                ((NavControllerNavigatorState) obj).d(navBackStackEntry, z);
                return;
            }
            ka kaVar = navControllerImpl.w;
            if (kaVar != null) {
                kaVar.i(navBackStackEntry);
                super.d(navBackStackEntry, z);
                return;
            }
            ArrayDeque arrayDeque = navControllerImpl.f;
            int iIndexOf = arrayDeque.indexOf(navBackStackEntry);
            if (iIndexOf < 0) {
                Log.i("NavController", "Ignoring pop of " + navBackStackEntry + " as it was not found on the current back stack");
                return;
            }
            int i = iIndexOf + 1;
            if (i != arrayDeque.h) {
                navControllerImpl.m(((NavBackStackEntry) arrayDeque.get(i)).g.g.e, true, false);
            }
            NavControllerImpl.o(navControllerImpl, navBackStackEntry);
            super.d(navBackStackEntry, z);
            navControllerImpl.b.invoke();
            navControllerImpl.b();
        }

        @Override // androidx.navigation.NavigatorState
        public final void f(NavBackStackEntry navBackStackEntry) {
            super.f(navBackStackEntry);
            NavControllerImpl navControllerImpl = this.h.b;
            navControllerImpl.getClass();
            if (navControllerImpl.f.contains(navBackStackEntry)) {
                navBackStackEntry.c(Lifecycle.State.i);
            } else {
                j.m("Cannot transition entry that is not in the back stack");
            }
        }

        @Override // androidx.navigation.NavigatorState
        public final void g(NavBackStackEntry navBackStackEntry) {
            navBackStackEntry.getClass();
            NavControllerImpl navControllerImpl = this.h.b;
            navControllerImpl.getClass();
            Navigator navigatorB = navControllerImpl.t.b(navBackStackEntry.g.f);
            if (!navigatorB.equals(this.g)) {
                Object obj = navControllerImpl.u.get(navigatorB);
                if (obj != null) {
                    ((NavControllerNavigatorState) obj).g(navBackStackEntry);
                    return;
                } else {
                    h9.g(l.p(new StringBuilder("NavigatorBackStack for "), navBackStackEntry.g.f, " should already be created"));
                    return;
                }
            }
            Function1 function1 = navControllerImpl.v;
            if (function1 != null) {
                function1.i(navBackStackEntry);
                super.g(navBackStackEntry);
            } else {
                Log.i("NavController", "Ignoring add of destination " + navBackStackEntry.g + " outside of the call to navigate(). ");
            }
        }

        public final void i(NavBackStackEntry navBackStackEntry) {
            navBackStackEntry.getClass();
            super.g(navBackStackEntry);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/navigation/NavController$OnDestinationChangedListener;", "", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface OnDestinationChangedListener {
        void a(NavController navController, NavDestination navDestination, Bundle bundle);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.navigation.NavController$onBackPressedCallback$1] */
    public NavController(Context context) {
        this.a = context;
        this.c = new NavContext(context);
        int i = 1;
        for (Object obj : SequencesKt.f(context, new aa(1))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
                this.f = new OnBackPressedCallback() { // from class: androidx.navigation.NavController$onBackPressedCallback$1
                    {
                        super(false);
                    }

                    @Override // androidx.activity.OnBackPressedCallback
                    public final void e() {
                        this.d.g();
                    }
                };
                this.g = true;
                NavigatorProvider navigatorProvider = this.b.t;
                navigatorProvider.a(new NavGraphNavigator(navigatorProvider));
                this.b.t.a(new ActivityNavigator(this.a));
                this.h = LazyKt.b(new ja(this, i));
            }
        }
        obj = null;
        this.d = (Activity) obj;
        this.f = new OnBackPressedCallback() { // from class: androidx.navigation.NavController$onBackPressedCallback$1
            {
                super(false);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void e() {
                this.d.g();
            }
        };
        this.g = true;
        NavigatorProvider navigatorProvider2 = this.b.t;
        navigatorProvider2.a(new NavGraphNavigator(navigatorProvider2));
        this.b.t.a(new ActivityNavigator(this.a));
        this.h = LazyKt.b(new ja(this, i));
    }

    public final void a(OnDestinationChangedListener onDestinationChangedListener) {
        onDestinationChangedListener.getClass();
        NavControllerImpl navControllerImpl = this.b;
        navControllerImpl.getClass();
        navControllerImpl.q.add(onDestinationChangedListener);
        ArrayDeque arrayDeque = navControllerImpl.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) arrayDeque.last();
        onDestinationChangedListener.a(navControllerImpl.a, navBackStackEntry.g, navBackStackEntry.m.a());
    }

    public final int b() {
        ArrayDeque arrayDeque = this.b.f;
        int i = 0;
        if (arrayDeque != null && arrayDeque.isEmpty()) {
            return 0;
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            if (!(((NavBackStackEntry) it.next()).g instanceof NavGraph) && (i = i + 1) < 0) {
                CollectionsKt.d0();
                throw null;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public final void c(int i, Bundle bundle, NavOptions navOptions) {
        int i2;
        Bundle bundleA;
        NavDestination navDestinationC;
        NavContext navContext;
        String strA;
        boolean z;
        int i3;
        NavControllerImpl navControllerImpl = this.b;
        NavDestination navDestination = navControllerImpl.f.isEmpty() ? navControllerImpl.c : ((NavBackStackEntry) navControllerImpl.f.last()).g;
        if (navDestination == null) {
            h9.k(this, "No current destination found. Ensure a navigation graph has been set for NavController ");
            return;
        }
        NavAction navActionE = navDestination.e(i);
        if (navActionE != null) {
            if (navOptions == null) {
                navOptions = navActionE.b;
            }
            i2 = navActionE.a;
            Bundle bundle2 = navActionE.c;
            if (bundle2 != null) {
                bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                bundleA.putAll(bundle2);
            }
            if (bundle != null) {
                if (bundleA == null) {
                    bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundleA.putAll(bundle);
            }
            if (i2 == 0 && navOptions != null) {
                z = navOptions.d;
                i3 = navOptions.c;
                if (i3 != -1) {
                    if (i3 != -1) {
                        f(i3, z);
                        return;
                    }
                    return;
                }
            }
            if (i2 != 0) {
                j.x("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
                return;
            }
            navDestinationC = navControllerImpl.c(i2, null);
            if (navDestinationC == null) {
                navControllerImpl.k(navDestinationC, bundleA, navOptions);
                return;
            }
            int i4 = NavDestination.k;
            navContext = this.c;
            strA = NavDestination.Companion.a(navContext, i2);
            if (navActionE == null) {
                j.p("Navigation action/destination ", strA, " cannot be found from the current destination ", navDestination);
                return;
            }
            StringBuilder sbS = l.s("Navigation destination ", strA, " referenced from action ");
            sbS.append(NavDestination.Companion.a(navContext, i));
            sbS.append(" cannot be found from the current destination ");
            sbS.append(navDestination);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        i2 = i;
        bundleA = null;
        if (bundle != null) {
            if (bundleA == null) {
                bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundleA.putAll(bundle);
        }
        if (i2 == 0) {
            z = navOptions.d;
            i3 = navOptions.c;
            if (i3 != -1) {
                if (i3 != -1) {
                    f(i3, z);
                    return;
                }
                return;
            }
        }
        if (i2 != 0) {
            j.x("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            return;
        }
        navDestinationC = navControllerImpl.c(i2, null);
        if (navDestinationC == null) {
            navControllerImpl.k(navDestinationC, bundleA, navOptions);
            return;
        }
        int i5 = NavDestination.k;
        navContext = this.c;
        strA = NavDestination.Companion.a(navContext, i2);
        if (navActionE == null) {
            j.p("Navigation action/destination ", strA, " cannot be found from the current destination ", navDestination);
            return;
        }
        StringBuilder sbS2 = l.s("Navigation destination ", strA, " referenced from action ");
        sbS2.append(NavDestination.Companion.a(navContext, i));
        sbS2.append(" cannot be found from the current destination ");
        sbS2.append(navDestination);
        throw new IllegalArgumentException(sbS2.toString().toString());
    }

    public final void d(NavDirections navDirections) {
        c(navDirections.getA(), navDirections.getB(), null);
    }

    public final boolean e() throws Throwable {
        Bundle bundleB;
        Intent intent;
        if (b() != 1) {
            return g();
        }
        Activity activity = this.d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
        NavControllerImpl navControllerImpl = this.b;
        int i = 0;
        if (intArray == null) {
            NavDestination navDestinationF = navControllerImpl.f();
            navDestinationF.getClass();
            int i2 = navDestinationF.g.e;
            for (NavGraph navGraph = navDestinationF.h; navGraph != null; navGraph = navGraph.h) {
                NavDestinationImpl navDestinationImpl = navGraph.g;
                if (navGraph.l.c != i2) {
                    Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (activity != null && activity.getIntent() != null && activity.getIntent().getData() != null) {
                        Intent intent2 = activity.getIntent();
                        intent2.getClass();
                        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent2);
                        NavGraph navGraphI = navControllerImpl.i();
                        Intent intent3 = activity.getIntent();
                        intent3.getClass();
                        NavDestination.DeepLinkMatch deepLinkMatchM = navGraphI.m(new NavDeepLinkRequest(intent3.getData(), intent3.getAction(), intent3.getType()), navGraphI);
                        if ((deepLinkMatchM != null ? deepLinkMatchM.g : null) != null && (bundleB = deepLinkMatchM.f.b(deepLinkMatchM.g)) != null) {
                            bundleA.putAll(bundleB);
                        }
                    }
                    NavDeepLinkBuilder navDeepLinkBuilder = new NavDeepLinkBuilder(this);
                    int i3 = navDestinationImpl.e;
                    ArrayList arrayList = navDeepLinkBuilder.e;
                    arrayList.clear();
                    arrayList.add(new NavDeepLinkBuilder.DeepLinkDestination(i3, null));
                    if (navDeepLinkBuilder.d != null) {
                        navDeepLinkBuilder.c();
                    }
                    navDeepLinkBuilder.c.putExtra("android-support-nav:controller:deepLinkExtras", bundleA);
                    navDeepLinkBuilder.a().c();
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                i2 = navDestinationImpl.e;
            }
        } else if (this.e) {
            activity.getClass();
            Intent intent4 = activity.getIntent();
            Bundle extras2 = intent4.getExtras();
            extras2.getClass();
            int[] intArray2 = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
            intArray2.getClass();
            ArrayList arrayListX = ArraysKt.X(intArray2);
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            if (arrayListX.size() >= 2) {
                int iIntValue = ((Number) CollectionsKt.U(arrayListX)).intValue();
                if (parcelableArrayList != null) {
                }
                NavDestination navDestinationD = NavControllerImpl.d(iIntValue, navControllerImpl.g(), null, false);
                if (navDestinationD instanceof NavGraph) {
                    int i4 = NavGraph.m;
                    iIntValue = ((NavDestination) SequencesKt.j(SequencesKt.f((NavGraph) navDestinationD, new aa(9)))).g.e;
                }
                NavDestination navDestinationF2 = navControllerImpl.f();
                if (navDestinationF2 != null && iIntValue == navDestinationF2.g.e) {
                    NavDeepLinkBuilder navDeepLinkBuilder2 = new NavDeepLinkBuilder(this);
                    Bundle bundleA2 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    bundleA2.putParcelable("android-support-nav:controller:deepLinkIntent", intent4);
                    Bundle bundle = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (bundle != null) {
                        bundleA2.putAll(bundle);
                    }
                    navDeepLinkBuilder2.c.putExtra("android-support-nav:controller:deepLinkExtras", bundleA2);
                    int size = arrayListX.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayListX.get(i5);
                        i5++;
                        int i6 = i + 1;
                        if (i < 0) {
                            CollectionsKt.e0();
                            throw null;
                        }
                        navDeepLinkBuilder2.e.add(new NavDeepLinkBuilder.DeepLinkDestination(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i) : null));
                        if (navDeepLinkBuilder2.d != null) {
                            navDeepLinkBuilder2.c();
                        }
                        i = i6;
                    }
                    navDeepLinkBuilder2.a().c();
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(int i, boolean z) {
        this.b.l(i, z);
    }

    public final boolean g() {
        NavControllerImpl navControllerImpl = this.b;
        if (navControllerImpl.f.isEmpty()) {
            return false;
        }
        NavDestination navDestinationF = navControllerImpl.f();
        navDestinationF.getClass();
        return navControllerImpl.l(navDestinationF.g.e, true);
    }
}
