package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt$valueIterator$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.internal.NavContext;
import androidx.navigation.internal.NavDestinationImpl;
import androidx.navigation.internal.NavGraphImpl;
import androidx.navigation.internal.NavGraphImpl$iterator$1;
import defpackage.h9;
import defpackage.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class NavGraph extends NavDestination implements Iterable<NavDestination>, KMappedMarker {
    public static final /* synthetic */ int m = 0;
    public final NavGraphImpl l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavGraph$Companion;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public NavGraph(NavGraphNavigator navGraphNavigator) {
        super(navGraphNavigator);
        this.l = new NavGraphImpl(this);
    }

    @Override // androidx.navigation.NavDestination
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NavGraph) || !super.equals(obj)) {
            return false;
        }
        NavGraphImpl navGraphImpl = this.l;
        int iF = navGraphImpl.b.f();
        NavGraphImpl navGraphImpl2 = ((NavGraph) obj).l;
        if (iF != navGraphImpl2.b.f() || navGraphImpl.c != navGraphImpl2.c) {
            return false;
        }
        SparseArrayCompat sparseArrayCompat = navGraphImpl.b;
        sparseArrayCompat.getClass();
        for (NavDestination navDestination : SequencesKt.a(new SparseArrayKt$valueIterator$1(sparseArrayCompat))) {
            if (!navDestination.equals(navGraphImpl2.b.b(navDestination.g.e))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.navigation.NavDestination
    public final NavDestination.DeepLinkMatch h(NavDeepLinkRequest navDeepLinkRequest) throws Throwable {
        NavDestination.DeepLinkMatch deepLinkMatchH = super.h(navDeepLinkRequest);
        NavGraphImpl navGraphImpl = this.l;
        navGraphImpl.getClass();
        return navGraphImpl.b(deepLinkMatchH, navDeepLinkRequest, false, navGraphImpl.a);
    }

    @Override // androidx.navigation.NavDestination
    public final int hashCode() {
        NavGraphImpl navGraphImpl = this.l;
        int iC = navGraphImpl.c;
        SparseArrayCompat sparseArrayCompat = navGraphImpl.b;
        int iF = sparseArrayCompat.f();
        for (int i = 0; i < iF; i++) {
            iC = (((iC * 31) + sparseArrayCompat.c(i)) * 31) + ((NavDestination) sparseArrayCompat.h(i)).hashCode();
        }
        return iC;
    }

    @Override // java.lang.Iterable
    public final Iterator<NavDestination> iterator() {
        NavGraphImpl navGraphImpl = this.l;
        navGraphImpl.getClass();
        return new NavGraphImpl$iterator$1(navGraphImpl);
    }

    @Override // androidx.navigation.NavDestination
    public final void j(Context context, AttributeSet attributeSet) {
        super.j(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.R.styleable.d);
        typedArrayObtainAttributes.getClass();
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        NavGraphImpl navGraphImpl = this.l;
        NavGraph navGraph = navGraphImpl.a;
        if (resourceId != navGraph.g.e) {
            navGraphImpl.c = resourceId;
            navGraphImpl.d = null;
            navGraphImpl.d = NavDestination.Companion.a(new NavContext(context), resourceId);
            typedArrayObtainAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException(("Start destination " + resourceId + " cannot use the same id as the graph " + navGraph).toString());
    }

    public final void k(NavDestination navDestination) {
        navDestination.getClass();
        NavGraphImpl navGraphImpl = this.l;
        SparseArrayCompat sparseArrayCompat = navGraphImpl.b;
        NavGraph navGraph = navGraphImpl.a;
        NavDestinationImpl navDestinationImpl = navGraph.g;
        NavDestinationImpl navDestinationImpl2 = navDestination.g;
        int i = navDestinationImpl2.e;
        String str = navDestinationImpl2.f;
        if (i == 0 && str == null) {
            j.x("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
            return;
        }
        String str2 = navDestinationImpl.f;
        if (str2 != null && Intrinsics.a(str, str2)) {
            h9.x("Destination ", navDestination, " cannot have the same route as graph ", navGraph);
            return;
        }
        if (i == navDestinationImpl.e) {
            h9.x("Destination ", navDestination, " cannot have the same id as graph ", navGraph);
            return;
        }
        NavDestination navDestination2 = (NavDestination) sparseArrayCompat.b(i);
        if (navDestination2 == navDestination) {
            return;
        }
        if (navDestination.h != null) {
            j.m("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            return;
        }
        if (navDestination2 != null) {
            navDestination2.h = null;
        }
        navDestination.h = navGraph;
        sparseArrayCompat.d(navDestinationImpl2.e, navDestination);
    }

    public final NavDestination l(int i) {
        NavGraphImpl navGraphImpl = this.l;
        return navGraphImpl.a(i, navGraphImpl.a, null, false);
    }

    public final NavDestination.DeepLinkMatch m(NavDeepLinkRequest navDeepLinkRequest, NavDestination navDestination) throws Throwable {
        return this.l.b(super.h(navDeepLinkRequest), navDeepLinkRequest, true, navDestination);
    }

    @Override // androidx.navigation.NavDestination
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        NavGraphImpl navGraphImpl = this.l;
        navGraphImpl.getClass();
        navGraphImpl.getClass();
        NavDestination navDestinationL = l(navGraphImpl.c);
        sb.append(" startDestination=");
        if (navDestinationL == null) {
            String str = navGraphImpl.d;
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("0x" + Integer.toHexString(navGraphImpl.c));
            }
        } else {
            sb.append("{");
            sb.append(navDestinationL.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
