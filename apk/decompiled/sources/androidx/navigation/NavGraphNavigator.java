package androidx.navigation;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.internal.NavDestinationImpl;
import androidx.navigation.internal.NavGraphImpl;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Navigator.Name("navigation")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/NavGraphNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class NavGraphNavigator extends Navigator<NavGraph> {
    public final NavigatorProvider c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/NavGraphNavigator$Companion;", "", "", "NAME", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public NavGraphNavigator(NavigatorProvider navigatorProvider) {
        navigatorProvider.getClass();
        this.c = navigatorProvider;
    }

    @Override // androidx.navigation.Navigator
    public final NavDestination a() {
        return new NavGraph(this);
    }

    @Override // androidx.navigation.Navigator
    public final void d(List list, NavOptions navOptions) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) it.next();
            NavDestination navDestination = navBackStackEntry.g;
            navDestination.getClass();
            NavGraph navGraph = (NavGraph) navDestination;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f = navBackStackEntry.m.a();
            NavGraphImpl navGraphImpl = navGraph.l;
            int i = navGraphImpl.c;
            if (i == 0) {
                NavDestinationImpl navDestinationImpl = navGraph.g;
                String strValueOf = navDestinationImpl.b;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(navDestinationImpl.e);
                }
                strValueOf.getClass();
                if (navGraphImpl.a.g.e == 0) {
                    strValueOf = "the root navigation";
                }
                h9.g("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            NavDestination navDestination2 = (NavDestination) navGraphImpl.b.b(i);
            if (navDestination2 == null) {
                if (navGraphImpl.d == null) {
                    navGraphImpl.d = String.valueOf(navGraphImpl.c);
                }
                String str = navGraphImpl.d;
                str.getClass();
                j.x(l.k("navigation destination ", str, " is not a direct child of this NavGraph"));
                return;
            }
            this.c.b(navDestination2.f).d(CollectionsKt.G(b().a(navDestination2, navDestination2.b((Bundle) objectRef.f))), navOptions);
        }
    }
}
