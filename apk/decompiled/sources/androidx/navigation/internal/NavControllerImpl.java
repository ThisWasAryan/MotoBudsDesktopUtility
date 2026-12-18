package androidx.navigation.internal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayCompatKt;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.app.TaskStackBuilder;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.FloatingWindow;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryState;
import androidx.navigation.NavController;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.NavigatorProvider;
import androidx.navigation.SupportingPane;
import androidx.os.SavedStateReader;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.aa;
import defpackage.e3;
import defpackage.h0;
import defpackage.h4;
import defpackage.h9;
import defpackage.j;
import defpackage.ja;
import defpackage.ka;
import defpackage.l;
import defpackage.o3;
import defpackage.q1;
import defpackage.v2;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TakeWhileSequence;
import kotlin.sequences.TransformingSequence;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/internal/NavControllerImpl;", "", "Companion", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavControllerImpl {
    public final SharedFlowImpl A;
    public final NavController a;
    public final ja b;
    public NavGraph c;
    public Bundle d;
    public Bundle[] e;
    public final ArrayDeque f = new ArrayDeque();
    public final MutableStateFlow g;
    public final StateFlow h;
    public final MutableStateFlow i;
    public final StateFlow j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public LifecycleOwner o;
    public NavControllerViewModel p;
    public final ArrayList q;
    public Lifecycle.State r;
    public final h4 s;
    public final NavigatorProvider t;
    public final LinkedHashMap u;
    public Function1 v;
    public ka w;
    public final LinkedHashMap x;
    public int y;
    public final ArrayList z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\f"}, d2 = {"Landroidx/navigation/internal/NavControllerImpl$Companion;", "", "", "TAG", "Ljava/lang/String;", "KEY_NAVIGATOR_STATE", "KEY_NAVIGATOR_STATE_NAMES", "KEY_BACK_STACK", "KEY_BACK_STACK_DEST_IDS", "KEY_BACK_STACK_IDS", "KEY_BACK_STACK_STATES_IDS", "KEY_BACK_STACK_STATES_PREFIX", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public NavControllerImpl(NavController navController, ja jaVar) {
        this.a = navController;
        this.b = jaVar;
        EmptyList emptyList = EmptyList.f;
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(emptyList);
        this.g = mutableStateFlowA;
        this.h = FlowKt.c(mutableStateFlowA);
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(emptyList);
        this.i = mutableStateFlowA2;
        this.j = FlowKt.c(mutableStateFlowA2);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new ArrayList();
        this.r = Lifecycle.State.g;
        this.s = new h4(2, this);
        this.t = new NavigatorProvider();
        this.u = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.z = new ArrayList();
        BufferOverflow bufferOverflow = BufferOverflow.f;
        this.A = SharedFlowKt.b(0, 2);
    }

    public static NavDestination d(int i, NavDestination navDestination, NavDestination navDestination2, boolean z) {
        if (navDestination.g.e == i && (navDestination2 == null || (navDestination.equals(navDestination2) && Intrinsics.a(navDestination.h, navDestination2.h)))) {
            return navDestination;
        }
        NavGraph navGraph = navDestination instanceof NavGraph ? (NavGraph) navDestination : null;
        if (navGraph == null) {
            navGraph = navDestination.h;
            navGraph.getClass();
        }
        return navGraph.l.a(i, navGraph, navDestination2, z);
    }

    public static /* synthetic */ void o(NavControllerImpl navControllerImpl, NavBackStackEntry navBackStackEntry) {
        navControllerImpl.n(navBackStackEntry, false, new ArrayDeque());
    }

    public final void a(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list) {
        Object objPrevious;
        Object objPrevious2;
        NavContext navContext = this.a.c;
        NavDestination navDestination2 = navBackStackEntry.g;
        boolean z = navDestination2 instanceof FloatingWindow;
        ArrayDeque arrayDeque = this.f;
        if (!z) {
            while (!arrayDeque.isEmpty() && (((NavBackStackEntry) arrayDeque.last()).g instanceof FloatingWindow) && m(((NavBackStackEntry) arrayDeque.last()).g.g.e, true, false)) {
            }
        }
        ArrayDeque<NavBackStackEntry> arrayDeque2 = new ArrayDeque();
        Object obj = null;
        if (navDestination instanceof NavGraph) {
            NavDestination navDestination3 = navDestination2;
            do {
                navDestination3.getClass();
                navDestination3 = navDestination3.h;
                if (navDestination3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!Intrinsics.a(((NavBackStackEntry) objPrevious2).g, navDestination3));
                    NavBackStackEntry navBackStackEntryA = (NavBackStackEntry) objPrevious2;
                    if (navBackStackEntryA == null) {
                        navBackStackEntryA = NavBackStackEntry.Companion.a(navContext, navDestination3, bundle, h(), this.p);
                    }
                    arrayDeque2.addFirst(navBackStackEntryA);
                    if (!arrayDeque.isEmpty() && ((NavBackStackEntry) arrayDeque.last()).g == navDestination3) {
                        o(this, (NavBackStackEntry) arrayDeque.last());
                    }
                }
                if (navDestination3 == null) {
                    break;
                }
            } while (navDestination3 != navDestination);
        }
        NavDestination navDestination4 = arrayDeque2.isEmpty() ? navDestination2 : ((NavBackStackEntry) arrayDeque2.first()).g;
        while (navDestination4 != null && c(navDestination4.g.e, navDestination4) != navDestination4) {
            navDestination4 = navDestination4.h;
            if (navDestination4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!Intrinsics.a(((NavBackStackEntry) objPrevious).g, navDestination4));
                NavBackStackEntry navBackStackEntryA2 = (NavBackStackEntry) objPrevious;
                if (navBackStackEntryA2 == null) {
                    navBackStackEntryA2 = NavBackStackEntry.Companion.a(navContext, navDestination4, navDestination4.b(bundle2), h(), this.p);
                }
                arrayDeque2.addFirst(navBackStackEntryA2);
            }
        }
        if (!arrayDeque2.isEmpty()) {
            navDestination2 = ((NavBackStackEntry) arrayDeque2.first()).g;
        }
        while (!arrayDeque.isEmpty() && (((NavBackStackEntry) arrayDeque.last()).g instanceof NavGraph)) {
            NavDestination navDestination5 = ((NavBackStackEntry) arrayDeque.last()).g;
            navDestination5.getClass();
            if (((NavGraph) navDestination5).l.b.b(navDestination2.g.e) != null) {
                break;
            } else {
                o(this, (NavBackStackEntry) arrayDeque.last());
            }
        }
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) arrayDeque.h();
        if (navBackStackEntry2 == null) {
            navBackStackEntry2 = (NavBackStackEntry) arrayDeque2.h();
        }
        if (!Intrinsics.a(navBackStackEntry2 != null ? navBackStackEntry2.g : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                NavDestination navDestination6 = ((NavBackStackEntry) objPrevious3).g;
                NavGraph navGraph = this.c;
                navGraph.getClass();
                if (Intrinsics.a(navDestination6, navGraph)) {
                    obj = objPrevious3;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntryA3 = (NavBackStackEntry) obj;
            if (navBackStackEntryA3 == null) {
                NavGraph navGraph2 = this.c;
                navGraph2.getClass();
                NavGraph navGraph3 = this.c;
                navGraph3.getClass();
                navBackStackEntryA3 = NavBackStackEntry.Companion.a(navContext, navGraph2, navGraph3.b(bundle), h(), this.p);
            }
            arrayDeque2.addFirst(navBackStackEntryA3);
        }
        for (NavBackStackEntry navBackStackEntry3 : arrayDeque2) {
            Object obj2 = this.u.get(this.t.b(navBackStackEntry3.g.f));
            if (obj2 == null) {
                h9.g(l.p(new StringBuilder("NavigatorBackStack for "), navDestination.f, " should already be created"));
                return;
            }
            ((NavController.NavControllerNavigatorState) obj2).i(navBackStackEntry3);
        }
        arrayDeque.addAll(arrayDeque2);
        arrayDeque.addLast(navBackStackEntry);
        ArrayList arrayListO = CollectionsKt.O(navBackStackEntry, arrayDeque2);
        int size = arrayListO.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListO.get(i);
            i++;
            NavBackStackEntry navBackStackEntry4 = (NavBackStackEntry) obj3;
            NavGraph navGraph4 = navBackStackEntry4.g.h;
            if (navGraph4 != null) {
                j(navBackStackEntry4, e(navGraph4.g.e));
            }
        }
    }

    public final boolean b() {
        ArrayDeque arrayDeque;
        while (true) {
            arrayDeque = this.f;
            if (arrayDeque.isEmpty() || !(((NavBackStackEntry) arrayDeque.last()).g instanceof NavGraph)) {
                break;
            }
            o(this, (NavBackStackEntry) arrayDeque.last());
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) arrayDeque.k();
        ArrayList arrayList = this.z;
        if (navBackStackEntry != null) {
            arrayList.add(navBackStackEntry);
        }
        this.y++;
        t();
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            ArrayList arrayListM0 = CollectionsKt.m0(arrayList);
            arrayList.clear();
            int size = arrayListM0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM0.get(i2);
                i2++;
                NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
                Iterator it = CollectionsKt.k0(this.q).iterator();
                while (it.hasNext()) {
                    ((NavController.OnDestinationChangedListener) it.next()).a(this.a, navBackStackEntry2.g, navBackStackEntry2.m.a());
                }
                this.A.f(navBackStackEntry2);
            }
            this.g.f(new ArrayList(arrayDeque));
            this.i.f(p());
        }
        return navBackStackEntry != null;
    }

    public final NavDestination c(int i, NavDestination navDestination) {
        NavDestination navDestination2;
        NavGraph navGraph = this.c;
        if (navGraph == null) {
            return null;
        }
        if (navGraph.g.e == i) {
            if (navDestination == null) {
                return navGraph;
            }
            if (Intrinsics.a(navGraph, navDestination) && navDestination.h == null) {
                return this.c;
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f.k();
        if (navBackStackEntry == null || (navDestination2 = navBackStackEntry.g) == null) {
            navDestination2 = this.c;
            navDestination2.getClass();
        }
        return d(i, navDestination2, navDestination, false);
    }

    public final NavBackStackEntry e(int i) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.f;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((NavBackStackEntry) objPrevious).g.g.e != i);
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        StringBuilder sbP = e3.p("No destination with ID ", i, " is on the NavController's back stack. The current destination is ");
        sbP.append(f());
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    public final NavDestination f() {
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f.k();
        if (navBackStackEntry != null) {
            return navBackStackEntry.g;
        }
        return null;
    }

    public final NavGraph g() {
        NavGraph navGraph = this.c;
        if (navGraph != null) {
            navGraph.getClass();
            return navGraph;
        }
        j.m("You must call setGraph() before calling getGraph()");
        return null;
    }

    public final Lifecycle.State h() {
        return this.o == null ? Lifecycle.State.h : this.r;
    }

    public final NavGraph i() {
        NavDestination navDestination;
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.f.k();
        if (navBackStackEntry == null || (navDestination = navBackStackEntry.g) == null) {
            navDestination = this.c;
            navDestination.getClass();
        }
        NavGraph navGraph = navDestination instanceof NavGraph ? (NavGraph) navDestination : null;
        if (navGraph != null) {
            return navGraph;
        }
        NavGraph navGraph2 = navDestination.h;
        navGraph2.getClass();
        return navGraph2;
    }

    public final void j(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.k.put(navBackStackEntry, navBackStackEntry2);
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap.get(navBackStackEntry2) == null) {
            linkedHashMap.put(navBackStackEntry2, new AtomicInt());
        }
        Object obj = linkedHashMap.get(navBackStackEntry2);
        obj.getClass();
        ((AtomicInt) obj).a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[LOOP:4: B:50:0x010b->B:52:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192 A[LOOP:6: B:61:0x018c->B:63:0x0192, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0184 A[SYNTHETIC] */
    public final void k(NavDestination navDestination, Bundle bundle, NavOptions navOptions) {
        int i;
        boolean zM;
        NavigatorProvider navigatorProvider;
        Ref.BooleanRef booleanRef;
        boolean z;
        int iNextIndex;
        NavDestination navDestination2;
        ArrayDeque<NavBackStackEntry> arrayDeque;
        NavGraph navGraph;
        navDestination.getClass();
        NavDestinationImpl navDestinationImpl = navDestination.g;
        LinkedHashMap linkedHashMap = this.u;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else {
                ((NavController.NavControllerNavigatorState) it.next()).d = true;
            }
        }
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        if (navOptions != null) {
            boolean z2 = navOptions.e;
            boolean z3 = navOptions.d;
            int i2 = navOptions.c;
            if (i2 != -1) {
                zM = m(i2, z3, z2);
            } else {
                zM = false;
            }
        } else {
            zM = false;
        }
        Bundle bundleB = navDestination.b(bundle);
        if (navOptions == null || !navOptions.b) {
            navigatorProvider = this.t;
            if (navOptions == null && navOptions.a) {
                ArrayDeque arrayDeque2 = this.f;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) arrayDeque2.k();
                ListIterator<E> listIterator = arrayDeque2.listIterator(arrayDeque2.getH());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((NavBackStackEntry) listIterator.previous()).g == navDestination) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    booleanRef = booleanRef2;
                    z = false;
                } else if (navDestination instanceof NavGraph) {
                    int i3 = NavGraph.m;
                    List listL = SequencesKt.l(new TransformingSequence(SequencesKt.f((NavGraph) navDestination, new aa(9)), new aa(4)));
                    if (arrayDeque2.h - iNextIndex == listL.size()) {
                        Collection collectionSubList = arrayDeque2.subList(iNextIndex, arrayDeque2.h);
                        ArrayList arrayList = new ArrayList(CollectionsKt.o(collectionSubList, 10));
                        Iterator it2 = collectionSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((NavBackStackEntry) it2.next()).g.g.e));
                        }
                        if (arrayList.equals(listL)) {
                            arrayDeque = new ArrayDeque();
                            for (i = 1; arrayDeque2.size() - i >= iNextIndex; i = 1) {
                                NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt.U(arrayDeque2);
                                s(navBackStackEntry2);
                                Ref.BooleanRef booleanRef3 = booleanRef2;
                                NavBackStackEntry navBackStackEntry3 = new NavBackStackEntry(navBackStackEntry2.f, navBackStackEntry2.g, navBackStackEntry2.g.b(bundle), navBackStackEntry2.i, navBackStackEntry2.j, navBackStackEntry2.k, navBackStackEntry2.l);
                                Lifecycle.State state = navBackStackEntry2.i;
                                NavBackStackEntryImpl navBackStackEntryImpl = navBackStackEntry3.m;
                                navBackStackEntryImpl.getClass();
                                state.getClass();
                                navBackStackEntryImpl.d = state;
                                Lifecycle.State state2 = navBackStackEntry2.m.l;
                                state2.getClass();
                                navBackStackEntryImpl.l = state2;
                                navBackStackEntryImpl.c();
                                arrayDeque.addFirst(navBackStackEntry3);
                                booleanRef2 = booleanRef3;
                            }
                            booleanRef = booleanRef2;
                            for (NavBackStackEntry navBackStackEntry4 : arrayDeque) {
                                navGraph = navBackStackEntry4.g.h;
                                if (navGraph != null) {
                                    j(navBackStackEntry4, e(navGraph.g.e));
                                }
                                arrayDeque2.addLast(navBackStackEntry4);
                            }
                            for (NavBackStackEntry navBackStackEntry5 : arrayDeque) {
                                navigatorProvider.b(navBackStackEntry5.g.f).f(navBackStackEntry5);
                            }
                            z = true;
                        }
                    }
                    booleanRef = booleanRef2;
                    z = false;
                } else if (navBackStackEntry == null || (navDestination2 = navBackStackEntry.g) == null || navDestinationImpl.e != navDestination2.g.e) {
                    booleanRef = booleanRef2;
                    z = false;
                } else {
                    arrayDeque = new ArrayDeque();
                    while (arrayDeque2.size() - i >= iNextIndex) {
                        NavBackStackEntry navBackStackEntry6 = (NavBackStackEntry) CollectionsKt.U(arrayDeque2);
                        s(navBackStackEntry6);
                        Ref.BooleanRef booleanRef4 = booleanRef2;
                        NavBackStackEntry navBackStackEntry7 = new NavBackStackEntry(navBackStackEntry6.f, navBackStackEntry6.g, navBackStackEntry6.g.b(bundle), navBackStackEntry6.i, navBackStackEntry6.j, navBackStackEntry6.k, navBackStackEntry6.l);
                        Lifecycle.State state3 = navBackStackEntry6.i;
                        NavBackStackEntryImpl navBackStackEntryImpl2 = navBackStackEntry7.m;
                        navBackStackEntryImpl2.getClass();
                        state3.getClass();
                        navBackStackEntryImpl2.d = state3;
                        Lifecycle.State state4 = navBackStackEntry6.m.l;
                        state4.getClass();
                        navBackStackEntryImpl2.l = state4;
                        navBackStackEntryImpl2.c();
                        arrayDeque.addFirst(navBackStackEntry7);
                        booleanRef2 = booleanRef4;
                    }
                    booleanRef = booleanRef2;
                    while (r1.hasNext()) {
                        navGraph = navBackStackEntry4.g.h;
                        if (navGraph != null) {
                            j(navBackStackEntry4, e(navGraph.g.e));
                        }
                        arrayDeque2.addLast(navBackStackEntry4);
                    }
                    while (r0.hasNext()) {
                        navigatorProvider.b(navBackStackEntry5.g.f).f(navBackStackEntry5);
                    }
                    z = true;
                }
            } else {
                booleanRef = booleanRef2;
                z = false;
            }
            if (z) {
                booleanRef2 = booleanRef;
            } else {
                NavBackStackEntry navBackStackEntryA = NavBackStackEntry.Companion.a(this.a.c, navDestination, bundleB, h(), this.p);
                Navigator navigatorB = navigatorProvider.b(navDestination.f);
                List listG = CollectionsKt.G(navBackStackEntryA);
                booleanRef2 = booleanRef;
                this.v = new o3(booleanRef2, this, navDestination, bundleB, 2);
                navigatorB.d(listG, navOptions);
                this.v = null;
            }
        } else if (this.m.containsKey(Integer.valueOf(navDestinationImpl.e))) {
            booleanRef2.f = q(navDestinationImpl.e, bundleB, navOptions);
            z = false;
        } else {
            navigatorProvider = this.t;
            if (navOptions == null) {
                booleanRef = booleanRef2;
                z = false;
            } else {
                booleanRef = booleanRef2;
                z = false;
            }
            if (z) {
                NavBackStackEntry navBackStackEntryA2 = NavBackStackEntry.Companion.a(this.a.c, navDestination, bundleB, h(), this.p);
                Navigator navigatorB2 = navigatorProvider.b(navDestination.f);
                List listG2 = CollectionsKt.G(navBackStackEntryA2);
                booleanRef2 = booleanRef;
                this.v = new o3(booleanRef2, this, navDestination, bundleB, 2);
                navigatorB2.d(listG2, navOptions);
                this.v = null;
            } else {
                booleanRef2 = booleanRef;
            }
        }
        this.b.invoke();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((NavController.NavControllerNavigatorState) it3.next()).d = false;
        }
        if (zM || booleanRef2.f || z) {
            b();
        } else {
            t();
        }
    }

    public final boolean l(int i, boolean z) {
        return m(i, z, false) && b();
    }

    public final boolean m(int i, boolean z, boolean z2) {
        NavDestination navDestination;
        boolean z3;
        ArrayDeque arrayDeque = this.f;
        final int i2 = 0;
        if (arrayDeque.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.V(arrayDeque).iterator();
        while (true) {
            if (!it.hasNext()) {
                navDestination = null;
                break;
            }
            NavDestination navDestination2 = ((NavBackStackEntry) it.next()).g;
            String str = navDestination2.f;
            NavDestinationImpl navDestinationImpl = navDestination2.g;
            Navigator navigatorB = this.t.b(str);
            if (z || navDestinationImpl.e != i) {
                arrayList.add(navigatorB);
            }
            if (navDestinationImpl.e == i) {
                navDestination = navDestination2;
                break;
            }
        }
        if (navDestination == null) {
            int i3 = NavDestination.k;
            android.util.Log.i("NavController", "Ignoring popBackStack to destination " + NavDestination.Companion.a(this.a.c, i) + " as it was not found on the current back stack");
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z3 = z2;
                break;
            }
            int i5 = i4 + 1;
            Navigator navigator = (Navigator) arrayList.get(i4);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) arrayDeque.last();
            z3 = z2;
            ka kaVar = new ka(booleanRef2, booleanRef, this, z3, arrayDeque2);
            navigator.getClass();
            navBackStackEntry.getClass();
            this.w = kaVar;
            navigator.i(navBackStackEntry, z3);
            this.w = null;
            if (!booleanRef2.f) {
                break;
            }
            i4 = i5;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = this.m;
            if (!z) {
                TakeWhileSequence.AnonymousClass1 anonymousClass1 = new TakeWhileSequence.AnonymousClass1();
                while (anonymousClass1.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((NavDestination) anonymousClass1.next()).g.e);
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) arrayDeque2.h();
                    linkedHashMap.put(numValueOf, navBackStackEntryState != null ? navBackStackEntryState.a.a : null);
                }
            }
            if (!arrayDeque2.isEmpty()) {
                NavBackStackEntryStateImpl navBackStackEntryStateImpl = ((NavBackStackEntryState) arrayDeque2.first()).a;
                final int i6 = 1;
                TakeWhileSequence.AnonymousClass1 anonymousClass2 = new TakeWhileSequence.AnonymousClass1();
                while (anonymousClass2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((NavDestination) anonymousClass2.next()).g.e), navBackStackEntryStateImpl.a);
                }
                if (linkedHashMap.values().contains(navBackStackEntryStateImpl.a)) {
                    this.n.put(navBackStackEntryStateImpl.a, arrayDeque2);
                }
            }
        }
        this.b.invoke();
        return booleanRef.f;
    }

    public final void n(NavBackStackEntry navBackStackEntry, boolean z, ArrayDeque arrayDeque) {
        NavControllerViewModel navControllerViewModel;
        StateFlow stateFlow;
        Set set;
        navBackStackEntry.getClass();
        ArrayDeque arrayDeque2 = this.f;
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) arrayDeque2.last();
        if (!Intrinsics.a(navBackStackEntry2, navBackStackEntry)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(navBackStackEntry.g);
            NavDestination navDestination = navBackStackEntry2.g;
            sb.append(", which is not the top of the back stack (");
            sb.append(navDestination);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        CollectionsKt.U(arrayDeque2);
        NavController.NavControllerNavigatorState navControllerNavigatorState = (NavController.NavControllerNavigatorState) this.u.get(this.t.b(navBackStackEntry2.g.f));
        boolean z2 = true;
        if ((navControllerNavigatorState == null || (stateFlow = navControllerNavigatorState.f) == null || (set = (Set) stateFlow.getValue()) == null || !set.contains(navBackStackEntry2)) && !this.l.containsKey(navBackStackEntry2)) {
            z2 = false;
        }
        Lifecycle.State state = navBackStackEntry2.m.k.d;
        Lifecycle.State state2 = Lifecycle.State.h;
        if (state.compareTo(state2) >= 0) {
            if (z) {
                navBackStackEntry2.c(state2);
                arrayDeque.addFirst(new NavBackStackEntryState(navBackStackEntry2));
            }
            if (z2) {
                navBackStackEntry2.c(state2);
            } else {
                navBackStackEntry2.c(Lifecycle.State.f);
                s(navBackStackEntry2);
            }
        }
        if (z || z2 || (navControllerViewModel = this.p) == null) {
            return;
        }
        String str = navBackStackEntry2.k;
        str.getClass();
        ViewModelStore viewModelStore = (ViewModelStore) navControllerViewModel.g.remove(str);
        if (viewModelStore != null) {
            viewModelStore.a();
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((NavController.NavControllerNavigatorState) it.next()).f.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if (!arrayList.contains(navBackStackEntry) && navBackStackEntry.m.l.compareTo(Lifecycle.State.i) < 0) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.i(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj2;
            if (!arrayList.contains(navBackStackEntry2) && navBackStackEntry2.m.l.compareTo(Lifecycle.State.i) >= 0) {
                arrayList3.add(obj2);
            }
        }
        CollectionsKt.i(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((NavBackStackEntry) obj3).g instanceof NavGraph)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean q(int i, Bundle bundle, NavOptions navOptions) {
        NavDestination navDestinationG;
        NavBackStackEntry navBackStackEntry;
        NavDestination navDestination;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.m;
        int i2 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        CollectionsKt.S(linkedHashMap.values(), new v2(str, 15));
        ArrayDeque<NavBackStackEntryState> arrayDeque = (ArrayDeque) TypeIntrinsics.b(this.n).remove(str);
        NavContext navContext = this.a.c;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) this.f.k();
        if (navBackStackEntry2 == null || (navDestinationG = navBackStackEntry2.g) == null) {
            navDestinationG = g();
        }
        if (arrayDeque != null) {
            for (NavBackStackEntryState navBackStackEntryState : arrayDeque) {
                NavDestination navDestinationD = d(navBackStackEntryState.a.b, navDestinationG, null, true);
                if (navDestinationD == null) {
                    int i3 = NavDestination.k;
                    h9.u("Restore State failed: destination ", NavDestination.Companion.a(navContext, navBackStackEntryState.a.b), " cannot be found from the current destination ", navDestinationG);
                    return false;
                }
                arrayList.add(navBackStackEntryState.a(navContext, navDestinationD, h(), this.p));
                navDestinationG = navDestinationD;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (!(((NavBackStackEntry) obj).g instanceof NavGraph)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) obj2;
            List list = (List) CollectionsKt.F(arrayList2);
            if (Intrinsics.a((list == null || (navBackStackEntry = (NavBackStackEntry) CollectionsKt.E(list)) == null || (navDestination = navBackStackEntry.g) == null) ? null : navDestination.f, navBackStackEntry3.g.f)) {
                list.add(navBackStackEntry3);
            } else {
                arrayList2.add(CollectionsKt.N(navBackStackEntry3));
            }
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            List list2 = (List) obj3;
            Navigator navigatorB = this.t.b(((NavBackStackEntry) CollectionsKt.w(list2)).g.f);
            this.v = new h0(booleanRef, arrayList, new Ref.IntRef(), this, bundle, 1);
            navigatorB.d(list2, navOptions);
            this.v = null;
        }
        return booleanRef.f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r(NavGraph navGraph, Bundle bundle) {
        boolean z;
        Intent intent;
        int[] intArray;
        NavGraph navGraphI;
        NavDestination.DeepLinkMatch deepLinkMatchM;
        String strA;
        NavDestination navDestinationL;
        NavGraph navGraph2;
        Bundle bundle2;
        NavDestination navDestinationL2;
        NavGraph navGraph3;
        NavGraphImpl navGraphImpl = navGraph.l;
        ArrayDeque<NavBackStackEntry> arrayDeque = this.f;
        if (!arrayDeque.isEmpty() && h() == Lifecycle.State.f) {
            j.m("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
            return;
        }
        if (Intrinsics.a(this.c, navGraph)) {
            int iF = navGraphImpl.b.f();
            for (int i = 0; i < iF; i++) {
                NavDestination navDestination = (NavDestination) navGraphImpl.b.h(i);
                NavGraph navGraph4 = this.c;
                navGraph4.getClass();
                int iC = navGraph4.l.b.c(i);
                NavGraph navGraph5 = this.c;
                navGraph5.getClass();
                SparseArrayCompat sparseArrayCompat = navGraph5.l.b;
                if (sparseArrayCompat.f) {
                    SparseArrayCompatKt.a(sparseArrayCompat);
                }
                int iA = ContainerHelpersKt.a(sparseArrayCompat.i, iC, sparseArrayCompat.g);
                if (iA >= 0) {
                    Object[] objArr = sparseArrayCompat.h;
                    Object obj = objArr[iA];
                    objArr[iA] = navDestination;
                }
            }
            for (NavBackStackEntry navBackStackEntry : arrayDeque) {
                int i2 = NavDestination.k;
                NavDestination navDestination2 = navBackStackEntry.g;
                navDestination2.getClass();
                List<NavDestination> listK = CollectionsKt.k(SequencesKt.l(SequencesKt.f(navDestination2, new aa(8))));
                NavDestination navDestinationL3 = this.c;
                navDestinationL3.getClass();
                for (NavDestination navDestination3 : listK) {
                    if (!Intrinsics.a(navDestination3, this.c) || !navDestinationL3.equals(navGraph)) {
                        if (navDestinationL3 instanceof NavGraph) {
                            navDestinationL3 = ((NavGraph) navDestinationL3).l(navDestination3.g.e);
                            navDestinationL3.getClass();
                        }
                    }
                }
                navBackStackEntry.g = navDestinationL3;
            }
            return;
        }
        NavGraph navGraph6 = this.c;
        LinkedHashMap linkedHashMap = this.u;
        boolean z2 = true;
        if (navGraph6 != null) {
            ArrayList arrayList = new ArrayList(this.m.keySet());
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj2;
                num.getClass();
                int iIntValue = num.intValue();
                Iterator it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    ((NavController.NavControllerNavigatorState) it.next()).d = true;
                }
                NavOptionsBuilder navOptionsBuilder = new NavOptionsBuilder();
                navOptionsBuilder.c = true;
                boolean z3 = navOptionsBuilder.b;
                NavOptions.Builder builder = navOptionsBuilder.a;
                builder.a = z3;
                builder.b = true;
                builder.b(-1, false, navOptionsBuilder.e);
                boolean zQ = q(iIntValue, null, builder.a());
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((NavController.NavControllerNavigatorState) it2.next()).d = false;
                }
                if (zQ) {
                    m(iIntValue, true, false);
                }
            }
            m(navGraph6.g.e, true, false);
        }
        this.c = navGraph;
        NavController navController = this.a;
        NavControllerImpl navControllerImpl = navController.b;
        NavContext navContext = navController.c;
        Bundle bundle3 = this.d;
        NavigatorProvider navigatorProvider = this.t;
        if (bundle3 != null && bundle3.containsKey("android-support-nav:controller:navigatorState:names")) {
            ArrayList arrayListL = SavedStateReader.l("android-support-nav:controller:navigatorState:names", bundle3);
            int size2 = arrayListL.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayListL.get(i4);
                i4++;
                String str = (String) obj3;
                Navigator navigatorB = navigatorProvider.b(str);
                if (bundle3.containsKey(str)) {
                    navigatorB.g(SavedStateReader.i(str, bundle3));
                }
            }
        }
        Bundle[] bundleArr = this.e;
        if (bundleArr != null) {
            int length = bundleArr.length;
            int i5 = 0;
            while (i5 < length) {
                NavBackStackEntryState navBackStackEntryState = new NavBackStackEntryState(bundleArr[i5]);
                NavBackStackEntryStateImpl navBackStackEntryStateImpl = navBackStackEntryState.a;
                boolean z4 = z2;
                NavDestination navDestinationC = c(navBackStackEntryStateImpl.b, null);
                if (navDestinationC == null) {
                    int i6 = NavDestination.k;
                    y5.i(f(), l.s("Restoring the Navigation back stack failed: destination ", NavDestination.Companion.a(navContext, navBackStackEntryStateImpl.b), " cannot be found from the current destination "));
                    return;
                }
                NavBackStackEntry navBackStackEntryA = navBackStackEntryState.a(navContext, navDestinationC, h(), this.p);
                Navigator navigatorB2 = navigatorProvider.b(navDestinationC.f);
                Object navControllerNavigatorState = linkedHashMap.get(navigatorB2);
                if (navControllerNavigatorState == null) {
                    navControllerNavigatorState = new NavController.NavControllerNavigatorState(navController, navigatorB2);
                    linkedHashMap.put(navigatorB2, navControllerNavigatorState);
                }
                arrayDeque.addLast(navBackStackEntryA);
                ((NavController.NavControllerNavigatorState) navControllerNavigatorState).i(navBackStackEntryA);
                NavGraph navGraph7 = navBackStackEntryA.g.h;
                if (navGraph7 != null) {
                    j(navBackStackEntryA, e(navGraph7.g.e));
                }
                i5++;
                z2 = z4;
            }
            z = z2;
            this.b.invoke();
            this.e = null;
        } else {
            z = true;
        }
        Collection collectionValues = MapsKt.m(navigatorProvider.a).values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : collectionValues) {
            if (!((Navigator) obj4).b) {
                arrayList2.add(obj4);
            }
        }
        int size3 = arrayList2.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj5 = arrayList2.get(i7);
            i7++;
            Navigator navigator = (Navigator) obj5;
            Object navControllerNavigatorState2 = linkedHashMap.get(navigator);
            if (navControllerNavigatorState2 == null) {
                navigator.getClass();
                navControllerNavigatorState2 = new NavController.NavControllerNavigatorState(navController, navigator);
                linkedHashMap.put(navigator, navControllerNavigatorState2);
            }
            navigator.e((NavController.NavControllerNavigatorState) navControllerNavigatorState2);
        }
        if (this.c == null || !arrayDeque.isEmpty()) {
            b();
            return;
        }
        Activity activity = navController.d;
        if (!navController.e && activity != null && (intent = activity.getIntent()) != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                try {
                    intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                } catch (Exception e) {
                    android.util.Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e);
                    intArray = null;
                }
            } else {
                intArray = null;
            }
            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
            Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Bundle bundle4 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle4 != null) {
                bundleA.putAll(bundle4);
            }
            if ((intArray == null || intArray.length == 0) && (deepLinkMatchM = (navGraphI = navControllerImpl.i()).m(new NavDeepLinkRequest(intent.getData(), intent.getAction(), intent.getType()), navGraphI)) != null) {
                NavDestination navDestination4 = deepLinkMatchM.f;
                int[] iArrC = navDestination4.c(null);
                Bundle bundleB = navDestination4.b(deepLinkMatchM.g);
                if (bundleB != null) {
                    bundleA.putAll(bundleB);
                }
                intArray = iArrC;
                parcelableArrayList = null;
            }
            if (intArray != null && intArray.length != 0) {
                navControllerImpl.getClass();
                NavGraph navGraph8 = navControllerImpl.c;
                int length2 = intArray.length;
                int i8 = 0;
                while (true) {
                    if (i8 >= length2) {
                        strA = null;
                        break;
                    }
                    int i9 = intArray[i8];
                    if (i8 == 0) {
                        NavGraph navGraph9 = navControllerImpl.c;
                        navGraph9.getClass();
                        navDestinationL2 = navGraph9.g.e == i9 ? navControllerImpl.c : null;
                    } else {
                        navGraph8.getClass();
                        navDestinationL2 = navGraph8.l(i9);
                    }
                    if (navDestinationL2 == null) {
                        int i10 = NavDestination.k;
                        strA = NavDestination.Companion.a(navControllerImpl.a.c, i9);
                        break;
                    }
                    if (i8 != intArray.length - 1 && (navDestinationL2 instanceof NavGraph)) {
                        while (true) {
                            navGraph3 = (NavGraph) navDestinationL2;
                            navGraph3.getClass();
                            NavGraphImpl navGraphImpl2 = navGraph3.l;
                            if (!(navGraph3.l(navGraphImpl2.c) instanceof NavGraph)) {
                                break;
                            } else {
                                navDestinationL2 = navGraph3.l(navGraphImpl2.c);
                            }
                        }
                        navGraph8 = navGraph3;
                    }
                    i8++;
                }
                if (strA == null) {
                    bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length3 = intArray.length;
                    Bundle[] bundleArr2 = new Bundle[length3];
                    for (int i11 = 0; i11 < length3; i11++) {
                        Bundle bundleA2 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        bundleA2.putAll(bundleA);
                        if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i11)) != null) {
                            bundleA2.putAll(bundle2);
                        }
                        bundleArr2[i11] = bundleA2;
                    }
                    int flags = intent.getFlags();
                    int i12 = 268435456 & flags;
                    if (i12 != 0 && (flags & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
                        intent.addFlags(LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                        TaskStackBuilder taskStackBuilder = new TaskStackBuilder(navController.a);
                        ComponentName component = intent.getComponent();
                        if (component == null) {
                            component = intent.resolveActivity(taskStackBuilder.g.getPackageManager());
                        }
                        if (component != null) {
                            taskStackBuilder.b(component);
                        }
                        taskStackBuilder.f.add(intent);
                        taskStackBuilder.c();
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                        return;
                    }
                    if (i12 != 0 ? z : false) {
                        if (!navControllerImpl.f.isEmpty()) {
                            NavGraph navGraph10 = navControllerImpl.c;
                            navGraph10.getClass();
                            navControllerImpl.m(navGraph10.g.e, z, false);
                        }
                        int i13 = 0;
                        while (i13 < intArray.length) {
                            int i14 = intArray[i13];
                            int i15 = i13 + 1;
                            Bundle bundle5 = bundleArr2[i13];
                            NavDestination navDestinationC2 = navControllerImpl.c(i14, null);
                            if (navDestinationC2 == null) {
                                int i16 = NavDestination.k;
                                y5.i(navControllerImpl.f(), l.s("Deep Linking failed: destination ", NavDestination.Companion.a(navContext, i14), " cannot be found from the current destination "));
                                return;
                            }
                            q1 q1Var = new q1(navDestinationC2, 25, navController);
                            NavOptionsBuilder navOptionsBuilder2 = new NavOptionsBuilder();
                            q1Var.i(navOptionsBuilder2);
                            boolean z5 = navOptionsBuilder2.b;
                            NavOptions.Builder builder2 = navOptionsBuilder2.a;
                            builder2.a = z5;
                            builder2.b = navOptionsBuilder2.c;
                            builder2.b(navOptionsBuilder2.d, false, navOptionsBuilder2.e);
                            navControllerImpl.k(navDestinationC2, bundle5, builder2.a());
                            i13 = i15;
                        }
                        navController.e = true;
                        return;
                    }
                    NavGraph navGraph11 = navControllerImpl.c;
                    int length4 = intArray.length;
                    for (int i17 = 0; i17 < length4; i17++) {
                        int i18 = intArray[i17];
                        Bundle bundle6 = bundleArr2[i17];
                        if (i17 == 0) {
                            navDestinationL = navControllerImpl.c;
                        } else {
                            navGraph11.getClass();
                            navDestinationL = navGraph11.l(i18);
                        }
                        if (navDestinationL == null) {
                            int i19 = NavDestination.k;
                            h9.m("Deep Linking failed: destination ", NavDestination.Companion.a(navContext, i18), " cannot be found in graph ", navGraph11);
                            return;
                        }
                        if (i17 == intArray.length - 1) {
                            NavOptions.Builder builder3 = new NavOptions.Builder();
                            NavGraph navGraph12 = navControllerImpl.c;
                            navGraph12.getClass();
                            builder3.b(navGraph12.g.e, true, false);
                            builder3.f = 0;
                            builder3.g = 0;
                            navControllerImpl.k(navDestinationL, bundle6, builder3.a());
                        } else if (navDestinationL instanceof NavGraph) {
                            while (true) {
                                navGraph2 = (NavGraph) navDestinationL;
                                navGraph2.getClass();
                                NavGraphImpl navGraphImpl3 = navGraph2.l;
                                if (!(navGraph2.l(navGraphImpl3.c) instanceof NavGraph)) {
                                    break;
                                } else {
                                    navDestinationL = navGraph2.l(navGraphImpl3.c);
                                }
                            }
                            navGraph11 = navGraph2;
                        }
                    }
                    navController.e = true;
                    return;
                }
                android.util.Log.i("NavController", "Could not find destination " + strA + " in the navigation graph, ignoring the deep link from " + intent);
            }
        }
        NavGraph navGraph13 = this.c;
        navGraph13.getClass();
        k(navGraph13, bundle, null);
    }

    public final void s(NavBackStackEntry navBackStackEntry) {
        navBackStackEntry.getClass();
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) this.k.remove(navBackStackEntry);
        if (navBackStackEntry2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.l;
        AtomicInt atomicInt = (AtomicInt) linkedHashMap.get(navBackStackEntry2);
        Integer numValueOf = atomicInt != null ? Integer.valueOf(atomicInt.a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            NavController.NavControllerNavigatorState navControllerNavigatorState = (NavController.NavControllerNavigatorState) this.u.get(this.t.b(navBackStackEntry2.g.f));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.b(navBackStackEntry2);
            }
            linkedHashMap.remove(navBackStackEntry2);
        }
    }

    public final void t() {
        AtomicInt atomicInt;
        StateFlow stateFlow;
        Set set;
        ArrayList arrayListM0 = CollectionsKt.m0(this.f);
        if (arrayListM0.isEmpty()) {
            return;
        }
        NavDestination navDestination = ((NavBackStackEntry) CollectionsKt.E(arrayListM0)).g;
        ArrayList arrayListN = CollectionsKt.N(navDestination);
        if (navDestination instanceof SupportingPane) {
            boolean z = navDestination instanceof FloatingWindow;
            Iterator it = CollectionsKt.s(CollectionsKt.V(arrayListM0)).iterator();
            while (it.hasNext()) {
                NavDestination navDestination2 = ((NavBackStackEntry) it.next()).g;
                if (z && !(navDestination2 instanceof FloatingWindow) && !(navDestination2 instanceof NavGraph)) {
                    break;
                }
                arrayListN.add(navDestination2);
                if (!(navDestination2 instanceof SupportingPane) && !(navDestination2 instanceof NavGraph)) {
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt.E(arrayListN) instanceof FloatingWindow) {
            Iterator it2 = CollectionsKt.V(arrayListM0).iterator();
            while (it2.hasNext()) {
                NavDestination navDestination3 = ((NavBackStackEntry) it2.next()).g;
                arrayList.add(navDestination3);
                if (!(navDestination3 instanceof FloatingWindow) && !(navDestination3 instanceof SupportingPane) && !(navDestination3 instanceof NavGraph)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (NavBackStackEntry navBackStackEntry : CollectionsKt.V(arrayListM0)) {
            Lifecycle.State state = navBackStackEntry.m.l;
            NavDestination navDestination4 = navBackStackEntry.g;
            NavDestination navDestination5 = (NavDestination) CollectionsKt.y(arrayListN);
            if (navDestination5 != null && navDestination5.g.e == navDestination4.g.e) {
                Lifecycle.State state2 = Lifecycle.State.j;
                if (state != state2) {
                    NavController.NavControllerNavigatorState navControllerNavigatorState = (NavController.NavControllerNavigatorState) this.u.get(this.t.b(navBackStackEntry.g.f));
                    if (Intrinsics.a((navControllerNavigatorState == null || (stateFlow = navControllerNavigatorState.f) == null || (set = (Set) stateFlow.getValue()) == null) ? null : Boolean.valueOf(set.contains(navBackStackEntry)), Boolean.TRUE) || ((atomicInt = (AtomicInt) this.l.get(navBackStackEntry)) != null && atomicInt.a.get() == 0)) {
                        map.put(navBackStackEntry, Lifecycle.State.i);
                    } else {
                        map.put(navBackStackEntry, state2);
                    }
                }
                NavDestination navDestination6 = (NavDestination) CollectionsKt.y(arrayList);
                if (navDestination6 != null && navDestination6.g.e == navDestination4.g.e) {
                    CollectionsKt.T(arrayList);
                }
                CollectionsKt.T(arrayListN);
                NavGraph navGraph = navDestination4.h;
                if (navGraph != null) {
                    arrayListN.add(navGraph);
                }
            } else if (arrayList.isEmpty() || navDestination4.g.e != ((NavDestination) CollectionsKt.w(arrayList)).g.e) {
                navBackStackEntry.c(Lifecycle.State.h);
            } else {
                NavDestination navDestination7 = (NavDestination) CollectionsKt.T(arrayList);
                if (state == Lifecycle.State.j) {
                    navBackStackEntry.c(Lifecycle.State.i);
                } else {
                    Lifecycle.State state3 = Lifecycle.State.i;
                    if (state != state3) {
                        map.put(navBackStackEntry, state3);
                    }
                }
                NavGraph navGraph2 = navDestination7.h;
                if (navGraph2 != null && !arrayList.contains(navGraph2)) {
                    arrayList.add(navGraph2);
                }
            }
        }
        int size = arrayListM0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM0.get(i);
            i++;
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
            Lifecycle.State state4 = (Lifecycle.State) map.get(navBackStackEntry2);
            if (state4 != null) {
                navBackStackEntry2.c(state4);
            } else {
                navBackStackEntry2.m.c();
            }
        }
    }
}
