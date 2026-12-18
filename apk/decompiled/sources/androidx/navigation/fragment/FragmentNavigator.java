package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import defpackage.c;
import defpackage.e3;
import defpackage.h4;
import defpackage.j;
import defpackage.n3;
import defpackage.u0;
import defpackage.u4;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Navigator.Name("fragment")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Destination", "Extras", "Companion", "ClearEntryStateViewModel", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class FragmentNavigator extends Navigator<Destination> {
    public final Context c;
    public final FragmentManager d;
    public final int e;
    public final LinkedHashSet f = new LinkedHashSet();
    public final ArrayList g = new ArrayList();
    public final h4 h = new h4(1, this);
    public final c i = new c(22, this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class ClearEntryStateViewModel extends ViewModel {
        public WeakReference g;

        @Override // androidx.lifecycle.ViewModel
        public final void n() {
            WeakReference weakReference = this.g;
            if (weakReference == null) {
                Intrinsics.f("completeTransition");
                throw null;
            }
            Function0 function0 = (Function0) weakReference.get();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Companion;", "", "", "TAG", "Ljava/lang/String;", "KEY_SAVED_IDS", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Destination;", "Landroidx/navigation/NavDestination;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @NavDestination.ClassType
    @SourceDebugExtension
    public static class Destination extends NavDestination {
        public String l;

        @Override // androidx.navigation.NavDestination
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof Destination) && super.equals(obj) && Intrinsics.a(this.l, ((Destination) obj).l);
        }

        @Override // androidx.navigation.NavDestination
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.l;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        public final void j(Context context, AttributeSet attributeSet) {
            super.j(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R.styleable.b);
            typedArrayObtainAttributes.getClass();
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.l = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.NavDestination
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.l;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras;", "Landroidx/navigation/Navigator$Extras;", "Builder", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Extras implements Navigator.Extras {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$Extras$Builder;", "", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public static final class Builder {
        }
    }

    public FragmentNavigator(Context context, FragmentManager fragmentManager, int i) {
        this.c = context;
        this.d = fragmentManager;
        this.e = i;
    }

    public static void k(FragmentNavigator fragmentNavigator, String str, int i) {
        boolean z = (i & 2) == 0;
        boolean z2 = (i & 4) != 0;
        ArrayList arrayList = fragmentNavigator.g;
        if (z2) {
            CollectionsKt.R(arrayList, new v2(str, 8));
        }
        arrayList.add(new Pair(str, Boolean.valueOf(z)));
    }

    public static boolean n() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // androidx.navigation.Navigator
    public final NavDestination a() {
        return new Destination(this);
    }

    @Override // androidx.navigation.Navigator
    public final void d(List list, NavOptions navOptions) {
        FragmentManager fragmentManager = this.d;
        if (fragmentManager.U()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) it.next();
            boolean zIsEmpty = ((List) b().e.getValue()).isEmpty();
            if (navOptions == null || zIsEmpty || !navOptions.b || !this.f.remove(navBackStackEntry.k)) {
                FragmentTransaction fragmentTransactionM = m(navBackStackEntry, navOptions);
                String str = navBackStackEntry.k;
                if (!zIsEmpty) {
                    NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt.F((List) b().e.getValue());
                    if (navBackStackEntry2 != null) {
                        k(this, navBackStackEntry2.k, 6);
                    }
                    k(this, str, 6);
                    fragmentTransactionM.c(str);
                }
                fragmentTransactionM.d();
                if (n()) {
                    Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + navBackStackEntry);
                }
                b().h(navBackStackEntry);
            } else {
                fragmentManager.f0(navBackStackEntry.k);
                b().h(navBackStackEntry);
            }
        }
    }

    @Override // androidx.navigation.Navigator
    public final void e(final NavController.NavControllerNavigatorState navControllerNavigatorState) {
        this.a = navControllerNavigatorState;
        this.b = true;
        if (n()) {
            Log.v("FragmentNavigator", "onAttach");
        }
        FragmentOnAttachListener fragmentOnAttachListener = new FragmentOnAttachListener() { // from class: androidx.navigation.fragment.a
            @Override // androidx.fragment.app.FragmentOnAttachListener
            public final void d(FragmentManager fragmentManager, Fragment fragment) {
                Object objPrevious;
                fragmentManager.getClass();
                fragment.getClass();
                NavController.NavControllerNavigatorState navControllerNavigatorState2 = navControllerNavigatorState;
                List list = (List) navControllerNavigatorState2.e.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.a(((NavBackStackEntry) objPrevious).k, fragment.F));
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                boolean zN = FragmentNavigator.n();
                FragmentNavigator fragmentNavigator = this;
                if (zN) {
                    Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + navBackStackEntry + " to FragmentManager " + fragmentNavigator.d);
                }
                if (navBackStackEntry != null) {
                    fragment.a0.e(fragment, new FragmentNavigator$sam$androidx_lifecycle_Observer$0(new n3(3, fragmentNavigator, fragment, navBackStackEntry)));
                    fragment.Y.a(fragmentNavigator.h);
                    fragmentNavigator.l(fragment, navBackStackEntry, navControllerNavigatorState2);
                }
            }
        };
        FragmentManager fragmentManager = this.d;
        fragmentManager.p.add(fragmentOnAttachListener);
        fragmentManager.n.add(new FragmentManager.OnBackStackChangedListener() { // from class: androidx.navigation.fragment.FragmentNavigator$onAttach$2
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void a(Fragment fragment, boolean z) {
                Object obj;
                Object objPrevious;
                FragmentNavigator fragmentNavigator = this;
                ArrayList arrayList = fragmentNavigator.g;
                fragment.getClass();
                NavController.NavControllerNavigatorState navControllerNavigatorState2 = navControllerNavigatorState;
                ArrayList arrayListP = CollectionsKt.P((Collection) navControllerNavigatorState2.e.getValue(), (Iterable) navControllerNavigatorState2.f.getValue());
                ListIterator listIterator = arrayListP.listIterator(arrayListP.size());
                do {
                    obj = null;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.a(((NavBackStackEntry) objPrevious).k, fragment.F));
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                boolean z2 = z && arrayList.isEmpty() && fragment.r;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (Intrinsics.a(((Pair) obj2).f, fragment.F)) {
                        obj = obj2;
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null) {
                    arrayList.remove(pair);
                }
                if (!z2 && FragmentNavigator.n()) {
                    Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + navBackStackEntry);
                }
                boolean z3 = pair != null && ((Boolean) pair.g).booleanValue();
                if (!z && !z3 && navBackStackEntry == null) {
                    j.v(e3.k("The fragment ", fragment, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."));
                    return;
                }
                if (navBackStackEntry != null) {
                    fragmentNavigator.l(fragment, navBackStackEntry, navControllerNavigatorState2);
                    if (z2) {
                        if (FragmentNavigator.n()) {
                            Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + navBackStackEntry + " via system back");
                        }
                        navControllerNavigatorState2.e(navBackStackEntry, false);
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void b(Fragment fragment, boolean z) {
                Object objPrevious;
                fragment.getClass();
                if (z) {
                    NavController.NavControllerNavigatorState navControllerNavigatorState2 = navControllerNavigatorState;
                    List list = (List) navControllerNavigatorState2.e.getValue();
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!Intrinsics.a(((NavBackStackEntry) objPrevious).k, fragment.F));
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
                    if (FragmentNavigator.n()) {
                        Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + navBackStackEntry);
                    }
                    if (navBackStackEntry != null) {
                        navControllerNavigatorState2.f(navBackStackEntry);
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
            }
        });
    }

    @Override // androidx.navigation.Navigator
    public final void f(NavBackStackEntry navBackStackEntry) {
        String str = navBackStackEntry.k;
        FragmentManager fragmentManager = this.d;
        if (fragmentManager.U()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        FragmentTransaction fragmentTransactionM = m(navBackStackEntry, null);
        List list = (List) b().e.getValue();
        if (list.size() > 1) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt.B(list.size() - 2, list);
            if (navBackStackEntry2 != null) {
                k(this, navBackStackEntry2.k, 6);
            }
            k(this, str, 4);
            fragmentManager.Y(str);
            k(this, str, 2);
            fragmentTransactionM.c(str);
        }
        fragmentTransactionM.d();
        b().c(navBackStackEntry);
    }

    @Override // androidx.navigation.Navigator
    public final void g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            LinkedHashSet linkedHashSet = this.f;
            linkedHashSet.clear();
            CollectionsKt.i(linkedHashSet, stringArrayList);
        }
    }

    @Override // androidx.navigation.Navigator
    public final Bundle h() {
        LinkedHashSet linkedHashSet = this.f;
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return BundleKt.a(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(linkedHashSet)));
    }

    @Override // androidx.navigation.Navigator
    public final void i(NavBackStackEntry navBackStackEntry, boolean z) {
        FragmentManager fragmentManager = this.d;
        if (fragmentManager.U()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().e.getValue();
        int iIndexOf = list.indexOf(navBackStackEntry);
        List listSubList = list.subList(iIndexOf, list.size());
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt.w(list);
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) CollectionsKt.B(iIndexOf - 1, list);
        if (navBackStackEntry3 != null) {
            k(this, navBackStackEntry3.k, 6);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSubList.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k(this, ((NavBackStackEntry) obj).k, 4);
                }
                if (z) {
                    for (NavBackStackEntry navBackStackEntry4 : CollectionsKt.V(listSubList)) {
                        if (Intrinsics.a(navBackStackEntry4, navBackStackEntry2)) {
                            Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + navBackStackEntry4);
                        } else {
                            fragmentManager.i0(navBackStackEntry4.k);
                            this.f.add(navBackStackEntry4.k);
                        }
                    }
                } else {
                    fragmentManager.Y(navBackStackEntry.k);
                }
                if (n()) {
                    Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + navBackStackEntry + " with savedState " + z);
                }
                b().e(navBackStackEntry, z);
                return;
            }
            Object next = it.next();
            NavBackStackEntry navBackStackEntry5 = (NavBackStackEntry) next;
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            TransformingSequence transformingSequence = new TransformingSequence(new CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1(arrayList2), new u4(17));
            String str = navBackStackEntry5.k;
            TransformingSequence.AnonymousClass1 anonymousClass1 = new TransformingSequence.AnonymousClass1();
            int i2 = 0;
            while (true) {
                if (!anonymousClass1.f.hasNext()) {
                    i2 = -1;
                    break;
                }
                Object next2 = anonymousClass1.next();
                if (i2 < 0) {
                    CollectionsKt.e0();
                    throw null;
                }
                if (Intrinsics.a(str, next2)) {
                    break;
                } else {
                    i2++;
                }
            }
            if ((((i2 >= 0) || !Intrinsics.a(navBackStackEntry5.k, navBackStackEntry2.k)) ? 1 : 0) != 0) {
                arrayList.add(next);
            }
        }
    }

    public final void l(Fragment fragment, NavBackStackEntry navBackStackEntry, NavController.NavControllerNavigatorState navControllerNavigatorState) {
        fragment.getClass();
        ViewModelStore viewModelStoreN = fragment.n();
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        initializerViewModelFactoryBuilder.a(Reflection.a(ClearEntryStateViewModel.class), new u4(16));
        ((ClearEntryStateViewModel) new ViewModelProvider(viewModelStoreN, initializerViewModelFactoryBuilder.b(), CreationExtras.Empty.b).a(Reflection.a(ClearEntryStateViewModel.class))).g = new WeakReference(new u0(navBackStackEntry, navControllerNavigatorState, this, fragment));
    }

    public final FragmentTransaction m(NavBackStackEntry navBackStackEntry, NavOptions navOptions) {
        NavDestination navDestination = navBackStackEntry.g;
        navDestination.getClass();
        Bundle bundleA = navBackStackEntry.m.a();
        String str = ((Destination) navDestination).l;
        if (str == null) {
            j.m("Fragment class was not set");
            return null;
        }
        char cCharAt = str.charAt(0);
        Context context = this.c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        FragmentManager fragmentManager = this.d;
        Fragment fragmentA = fragmentManager.M().a(context.getClassLoader(), str);
        fragmentA.getClass();
        fragmentA.h0(bundleA);
        FragmentTransaction fragmentTransactionD = fragmentManager.d();
        int i = navOptions != null ? navOptions.f : -1;
        int i2 = navOptions != null ? navOptions.g : -1;
        int i3 = navOptions != null ? navOptions.h : -1;
        int i4 = navOptions != null ? navOptions.i : -1;
        if (i != -1 || i2 != -1 || i3 != -1 || i4 != -1) {
            if (i == -1) {
                i = 0;
            }
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 == -1) {
                i3 = 0;
            }
            int i5 = i4 != -1 ? i4 : 0;
            fragmentTransactionD.b = i;
            fragmentTransactionD.c = i2;
            fragmentTransactionD.d = i3;
            fragmentTransactionD.e = i5;
        }
        fragmentTransactionD.i(this.e, fragmentA, navBackStackEntry.k);
        fragmentTransactionD.k(fragmentA);
        fragmentTransactionD.p = true;
        return fragmentTransactionD;
    }
}
