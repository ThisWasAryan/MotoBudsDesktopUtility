package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.app.TaskStackBuilder;
import androidx.navigation.internal.NavContext;
import androidx.navigation.internal.NavGraphImpl$iterator$1;
import defpackage.aa;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder;", "", "DeepLinkDestination", "PermissiveNavigatorProvider", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavDeepLinkBuilder {
    public final Context a;
    public final NavContext b;
    public final Intent c;
    public final NavGraph d;
    public final ArrayList e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder$DeepLinkDestination;", "", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class DeepLinkDestination {
        public final int a;
        public final Bundle b;

        public DeepLinkDestination(int i, Bundle bundle) {
            this.a = i;
            this.b = bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDeepLinkBuilder$PermissiveNavigatorProvider;", "Landroidx/navigation/NavigatorProvider;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class PermissiveNavigatorProvider extends NavigatorProvider {
        @Override // androidx.navigation.NavigatorProvider
        public final Navigator b(String str) {
            str.getClass();
            try {
                return super.b(str);
            } catch (IllegalStateException unused) {
                throw null;
            }
        }
    }

    public NavDeepLinkBuilder(NavController navController) {
        Intent launchIntentForPackage;
        navController.getClass();
        Context context = navController.a;
        this.a = context;
        this.b = new NavContext(context);
        Activity activity = (Activity) SequencesKt.d(SequencesKt.c(new TransformingSequence(SequencesKt.f(context, new aa(6)), new aa(7))));
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.c = launchIntentForPackage;
        this.e = new ArrayList();
        this.d = navController.b.g();
    }

    public final TaskStackBuilder a() {
        NavGraph navGraph = this.d;
        if (navGraph == null) {
            j.m("You must call setGraph() before constructing the deep link");
            return null;
        }
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            j.m("You must call setDestination() or addDestination() before constructing the deep link");
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        int size = arrayList.size();
        NavDestination navDestination = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            DeepLinkDestination deepLinkDestination = (DeepLinkDestination) obj;
            int i2 = deepLinkDestination.a;
            Bundle bundle = deepLinkDestination.b;
            NavDestination navDestinationB = b(i2);
            if (navDestinationB == null) {
                int i3 = NavDestination.k;
                j.p("Navigation destination ", NavDestination.Companion.a(this.b, i2), " cannot be found in the navigation graph ", navGraph);
                return null;
            }
            for (int i4 : navDestinationB.c(navDestination)) {
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(bundle);
            }
            navDestination = navDestinationB;
        }
        int[] iArrJ0 = CollectionsKt.j0(arrayList2);
        Intent intent = this.c;
        intent.putExtra("android-support-nav:controller:deepLinkIds", iArrJ0);
        intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList3);
        TaskStackBuilder taskStackBuilder = new TaskStackBuilder(this.a);
        Intent intent2 = new Intent(intent);
        ComponentName component = intent2.getComponent();
        if (component == null) {
            component = intent2.resolveActivity(taskStackBuilder.g.getPackageManager());
        }
        if (component != null) {
            taskStackBuilder.b(component);
        }
        ArrayList arrayList4 = taskStackBuilder.f;
        arrayList4.add(intent2);
        int size2 = arrayList4.size();
        for (int i5 = 0; i5 < size2; i5++) {
            Intent intent3 = (Intent) arrayList4.get(i5);
            if (intent3 != null) {
                intent3.putExtra("android-support-nav:controller:deepLinkIntent", intent);
            }
        }
        return taskStackBuilder;
    }

    public final NavDestination b(int i) {
        ArrayDeque arrayDeque = new ArrayDeque();
        NavGraph navGraph = this.d;
        navGraph.getClass();
        arrayDeque.addLast(navGraph);
        while (!arrayDeque.isEmpty()) {
            NavDestination navDestination = (NavDestination) arrayDeque.removeFirst();
            if (navDestination.g.e == i) {
                return navDestination;
            }
            if (navDestination instanceof NavGraph) {
                Iterator<NavDestination> it = ((NavGraph) navDestination).iterator();
                while (true) {
                    NavGraphImpl$iterator$1 navGraphImpl$iterator$1 = (NavGraphImpl$iterator$1) it;
                    if (navGraphImpl$iterator$1.hasNext()) {
                        arrayDeque.addLast((NavDestination) navGraphImpl$iterator$1.next());
                    }
                }
            }
        }
        return null;
    }

    public final void c() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int i2 = ((DeepLinkDestination) obj).a;
            if (b(i2) == null) {
                int i3 = NavDestination.k;
                j.l(this.d, l.s("Navigation destination ", NavDestination.Companion.a(this.b, i2), " cannot be found in the navigation graph "));
                return;
            }
        }
    }
}
