package androidx.navigation.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.customview.widget.Openable;
import androidx.navigation.FloatingWindow;
import androidx.navigation.NavArgument;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavType;
import androidx.navigation.NavType$Companion$ReferenceType$1;
import androidx.navigation.internal.NavControllerImpl;
import androidx.os.SavedStateReader;
import defpackage.aa;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/ui/AbstractAppBarOnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "navigation-ui_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class AbstractAppBarOnDestinationChangedListener implements NavController.OnDestinationChangedListener {
    public final Context a;
    public final AppBarConfiguration b;
    public final WeakReference c;
    public DrawerArrowDrawable d;
    public ObjectAnimator e;

    public AbstractAppBarOnDestinationChangedListener(Context context, AppBarConfiguration appBarConfiguration) {
        appBarConfiguration.getClass();
        this.a = context;
        this.b = appBarConfiguration;
        this.c = null;
    }

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public void a(NavController navController, NavDestination navDestination, Bundle bundle) {
        String string;
        String strValueOf;
        boolean z;
        Pair pair;
        navDestination.getClass();
        if (navDestination instanceof FloatingWindow) {
            return;
        }
        WeakReference weakReference = this.c;
        Openable openable = weakReference != null ? (Openable) weakReference.get() : null;
        if (weakReference != null && openable == null) {
            NavControllerImpl navControllerImpl = navController.b;
            navControllerImpl.getClass();
            navControllerImpl.q.remove(this);
            return;
        }
        CharSequence charSequence = navDestination.i;
        Context context = this.a;
        if (charSequence == null) {
            string = null;
        } else {
            Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
            StringBuffer stringBuffer = new StringBuffer();
            Map mapN = bundle != null ? SavedStateReader.n(bundle) : EmptyMap.f;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup == null || !mapN.containsKey(strGroup)) {
                    throw new IllegalArgumentException(("Could not find \"" + strGroup + "\" in " + bundle + " to fill label \"" + ((Object) charSequence) + '\"').toString());
                }
                matcher.appendReplacement(stringBuffer, "");
                NavArgument navArgument = (NavArgument) navDestination.g().get(strGroup);
                NavType navType = navArgument != null ? navArgument.a : null;
                NavType$Companion$ReferenceType$1 navType$Companion$ReferenceType$1 = NavType.c;
                if (Intrinsics.a(navType, navType$Companion$ReferenceType$1)) {
                    bundle.getClass();
                    strValueOf = context.getString(((Integer) navType$Companion$ReferenceType$1.a(strGroup, bundle)).intValue());
                } else {
                    navType.getClass();
                    bundle.getClass();
                    strValueOf = String.valueOf(navType.a(strGroup, bundle));
                }
                strValueOf.getClass();
                stringBuffer.append(strValueOf);
            }
            matcher.appendTail(stringBuffer);
            string = stringBuffer.toString();
        }
        if (string != null) {
            c(string);
        }
        AppBarConfiguration appBarConfiguration = this.b;
        appBarConfiguration.getClass();
        int i = NavDestination.k;
        Iterator a = SequencesKt.f(navDestination, new aa(8)).getA();
        while (true) {
            if (!a.hasNext()) {
                z = false;
                break;
            }
            NavDestination navDestination2 = (NavDestination) a.next();
            if (appBarConfiguration.a.contains(Integer.valueOf(navDestination2.g.e))) {
                if (navDestination2 instanceof NavGraph) {
                    int i2 = navDestination.g.e;
                    int i3 = NavGraph.m;
                    if (i2 == ((NavDestination) SequencesKt.j(SequencesKt.f((NavGraph) navDestination2, new aa(9)))).g.e) {
                    }
                }
                z = true;
                break;
            }
        }
        if (openable == null && z) {
            b(null, 0);
            return;
        }
        boolean z2 = openable != null && z;
        DrawerArrowDrawable drawerArrowDrawable = this.d;
        if (drawerArrowDrawable != null) {
            pair = new Pair(drawerArrowDrawable, Boolean.TRUE);
        } else {
            DrawerArrowDrawable drawerArrowDrawable2 = new DrawerArrowDrawable(context);
            this.d = drawerArrowDrawable2;
            pair = new Pair(drawerArrowDrawable2, Boolean.FALSE);
        }
        DrawerArrowDrawable drawerArrowDrawable3 = (DrawerArrowDrawable) pair.f;
        boolean zBooleanValue = ((Boolean) pair.g).booleanValue();
        b(drawerArrowDrawable3, z2 ? com.motorola.motobuds.R.string.nav_app_bar_open_drawer_description : com.motorola.motobuds.R.string.nav_app_bar_navigate_up_description);
        float f = z2 ? 0.0f : 1.0f;
        if (!zBooleanValue) {
            drawerArrowDrawable3.setProgress(f);
            return;
        }
        float f2 = drawerArrowDrawable3.i;
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(drawerArrowDrawable3, "progress", f2, f);
        this.e = objectAnimatorOfFloat;
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.start();
    }

    public abstract void b(DrawerArrowDrawable drawerArrowDrawable, int i);

    public abstract void c(String str);
}
