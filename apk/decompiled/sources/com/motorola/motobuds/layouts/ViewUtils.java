package com.motorola.motobuds.layouts;

import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/layouts/ViewUtils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ViewUtils {
    public static void a(AppBarLayout appBarLayout) {
        appBarLayout.getClass();
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        layoutParams.getClass();
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        behavior.t = new ViewUtils$disableDragBehaviour$1();
        ((CoordinatorLayout.LayoutParams) layoutParams).b(behavior);
    }

    public static void b(AppBarLayout appBarLayout) {
        appBarLayout.getClass();
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        layoutParams.getClass();
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        behavior.t = new ViewUtils$enableDragBehaviour$1();
        ((CoordinatorLayout.LayoutParams) layoutParams).b(behavior);
    }

    public static final void c(CustomPreference customPreference, String str) {
        customPreference.getClass();
        if (str != null) {
            customPreference.setSummary(str);
        }
    }
}
