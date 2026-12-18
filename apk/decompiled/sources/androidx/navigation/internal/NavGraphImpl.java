package androidx.navigation.internal;

import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt$valueIterator$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/internal/NavGraphImpl;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavGraphImpl {
    public final NavGraph a;
    public final SparseArrayCompat b = new SparseArrayCompat(0);
    public int c;
    public String d;

    public NavGraphImpl(NavGraph navGraph) {
        this.a = navGraph;
    }

    public final NavDestination a(int i, NavDestination navDestination, NavDestination navDestination2, boolean z) {
        SparseArrayCompat sparseArrayCompat = this.b;
        NavDestination navDestinationA = (NavDestination) sparseArrayCompat.b(i);
        if (navDestination2 != null) {
            if (Intrinsics.a(navDestinationA, navDestination2) && Intrinsics.a(navDestinationA.h, navDestination2.h)) {
                return navDestinationA;
            }
            navDestinationA = null;
        } else if (navDestinationA != null) {
            return navDestinationA;
        }
        NavGraph navGraph = this.a;
        if (z) {
            Iterator it = SequencesKt.a(new SparseArrayKt$valueIterator$1(sparseArrayCompat)).getA();
            do {
                if (!it.hasNext()) {
                    navDestinationA = null;
                    break;
                }
                NavDestination navDestination3 = (NavDestination) it.next();
                navDestinationA = (!(navDestination3 instanceof NavGraph) || navDestination3.equals(navDestination)) ? null : ((NavGraph) navDestination3).l.a(i, navGraph, navDestination2, true);
            } while (navDestinationA == null);
        }
        if (navDestinationA != null) {
            return navDestinationA;
        }
        NavGraph navGraph2 = navGraph.h;
        if (navGraph2 == null || navGraph2.equals(navDestination)) {
            return null;
        }
        NavGraph navGraph3 = navGraph.h;
        navGraph3.getClass();
        return navGraph3.l.a(i, navGraph, navDestination2, z);
    }

    public final NavDestination.DeepLinkMatch b(NavDestination.DeepLinkMatch deepLinkMatch, NavDeepLinkRequest navDeepLinkRequest, boolean z, NavDestination navDestination) throws Throwable {
        NavDestination.DeepLinkMatch deepLinkMatchM;
        ArrayList arrayList = new ArrayList();
        NavGraph navGraph = this.a;
        Iterator<NavDestination> it = navGraph.iterator();
        while (true) {
            deepLinkMatchM = null;
            if (!it.hasNext()) {
                break;
            }
            NavDestination next = it.next();
            deepLinkMatchM = Intrinsics.a(next, navDestination) ? null : next.h(navDeepLinkRequest);
            if (deepLinkMatchM != null) {
                arrayList.add(deepLinkMatchM);
            }
        }
        NavDestination.DeepLinkMatch deepLinkMatch2 = (NavDestination.DeepLinkMatch) CollectionsKt.I(arrayList);
        NavGraph navGraph2 = navGraph.h;
        if (navGraph2 != null && z && !navGraph2.equals(navDestination)) {
            deepLinkMatchM = navGraph2.m(navDeepLinkRequest, navGraph);
        }
        return (NavDestination.DeepLinkMatch) CollectionsKt.I(ArraysKt.x(new NavDestination.DeepLinkMatch[]{deepLinkMatch, deepLinkMatch2, deepLinkMatchM}));
    }
}
