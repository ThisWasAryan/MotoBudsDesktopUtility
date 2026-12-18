package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.widget.TextViewCompat;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0003¸\u0006\u0002"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1", "core-ktx_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsDetailFragment$setupANCSetting$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        view.removeOnLayoutChangeListener(this);
        if (view instanceof LinearLayoutCompat) {
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
            int childCount = linearLayoutCompat.getChildCount();
            float fMin = Float.MAX_VALUE;
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = linearLayoutCompat.getChildAt(i9);
                childAt.getClass();
                fMin = Math.min(((AutoScaleTextView) childAt).getTextSize(), fMin);
            }
            Log.d(BudsDetailFragment.Q0, "setupANCSetting: min " + fMin);
            int childCount2 = linearLayoutCompat.getChildCount();
            for (int i10 = 0; i10 < childCount2; i10++) {
                View childAt2 = linearLayoutCompat.getChildAt(i10);
                childAt2.getClass();
                int i11 = (int) fMin;
                TextViewCompat.b((AutoScaleTextView) childAt2, i11, i11 + 1, 0);
            }
        }
    }
}
