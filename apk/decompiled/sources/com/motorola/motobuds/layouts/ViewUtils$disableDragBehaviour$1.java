package com.motorola.motobuds.layouts;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/layouts/ViewUtils$disableDragBehaviour$1", "Lcom/google/android/material/appbar/AppBarLayout$Behavior$DragCallback;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ViewUtils$disableDragBehaviour$1 extends AppBarLayout.Behavior.DragCallback {
    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
    public final boolean a(AppBarLayout appBarLayout) {
        return false;
    }
}
