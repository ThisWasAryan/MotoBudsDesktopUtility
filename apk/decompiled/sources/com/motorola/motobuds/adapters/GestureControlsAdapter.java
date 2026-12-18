package com.motorola.motobuds.adapters;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/GestureControlsAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureControlsAdapter extends FragmentStateAdapter {
    public final boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, boolean z) {
        super(fragmentManager, lifecycle);
        lifecycle.getClass();
        this.k = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int e() {
        return this.k ? 3 : 2;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final GestureControlsFragment y(int i) {
        if (i == 0) {
            GestureControlsFragment gestureControlsFragment = new GestureControlsFragment();
            gestureControlsFragment.h0(BundleKt.a(new Pair("bud_tag", 0)));
            return gestureControlsFragment;
        }
        if (i == 1) {
            GestureControlsFragment gestureControlsFragment2 = new GestureControlsFragment();
            gestureControlsFragment2.h0(BundleKt.a(new Pair("bud_tag", 1)));
            return gestureControlsFragment2;
        }
        if (i != 2) {
            j.m(wa.e(i, "Invalid position for GestureControlsAdapter: "));
            return null;
        }
        GestureControlsFragment gestureControlsFragment3 = new GestureControlsFragment();
        BudSide.Companion companion = BudSide.g;
        gestureControlsFragment3.h0(BundleKt.a(new Pair("bud_tag", 2)));
        return gestureControlsFragment3;
    }
}
