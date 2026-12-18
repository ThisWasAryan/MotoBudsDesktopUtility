package com.google.android.material.divider;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialDividerItemDecoration extends RecyclerView.ItemDecoration {
    public static boolean i(View view, RecyclerView recyclerView) {
        RecyclerView recyclerView2;
        RecyclerView.ViewHolder viewHolderJ = RecyclerView.J(view);
        int iG = (viewHolderJ == null || (recyclerView2 = viewHolderJ.r) == null) ? -1 : recyclerView2.G(viewHolderJ);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        return (iG == -1 || (adapter != null && iG == adapter.e() - 1)) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
        if (i(view, recyclerView)) {
            if (ViewUtils.e(recyclerView)) {
                rect.left = 0;
            } else {
                rect.right = 0;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            canvas.clipRect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getWidth() - recyclerView.getPaddingRight(), recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            recyclerView.getHeight();
        }
        boolean zE = ViewUtils.e(recyclerView);
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (i(childAt, recyclerView)) {
                recyclerView.getLayoutManager().z(null, childAt);
                Math.round(childAt.getTranslationX());
                if (!zE) {
                    throw null;
                }
                throw null;
            }
        }
        canvas.restore();
    }
}
