package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
@Deprecated
public class PreferenceRecyclerViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
    public final RecyclerView k;
    public final RecyclerViewAccessibilityDelegate.ItemDelegate l;
    public final AccessibilityDelegateCompat m;

    public PreferenceRecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        super(recyclerView);
        this.l = this.j;
        this.m = new AccessibilityDelegateCompat() { // from class: androidx.preference.PreferenceRecyclerViewAccessibilityDelegate.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                RecyclerView recyclerView2;
                PreferenceRecyclerViewAccessibilityDelegate preferenceRecyclerViewAccessibilityDelegate = PreferenceRecyclerViewAccessibilityDelegate.this;
                preferenceRecyclerViewAccessibilityDelegate.l.d(view, accessibilityNodeInfoCompat);
                RecyclerView recyclerView3 = preferenceRecyclerViewAccessibilityDelegate.k;
                recyclerView3.getClass();
                RecyclerView.ViewHolder viewHolderJ = RecyclerView.J(view);
                int iG = -1;
                if (viewHolderJ != null && (recyclerView2 = viewHolderJ.r) != null) {
                    iG = recyclerView2.G(viewHolderJ);
                }
                RecyclerView.Adapter adapter = recyclerView3.getAdapter();
                if (adapter instanceof PreferenceGroupAdapter) {
                    ((PreferenceGroupAdapter) adapter).x(iG);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean h(View view, int i, Bundle bundle) {
                return PreferenceRecyclerViewAccessibilityDelegate.this.l.h(view, i, bundle);
            }
        };
        this.k = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
    public final AccessibilityDelegateCompat l() {
        return this.m;
    }
}
