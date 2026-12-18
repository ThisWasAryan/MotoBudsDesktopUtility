package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class WidgetNameIconLevelOrStatusPreviewBindingImpl extends WidgetNameIconLevelOrStatusPreviewBinding {
    public static final SparseIntArray A;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.bud_icon_preview, 1);
        sparseIntArray.put(R.id.name, 2);
        sparseIntArray.put(R.id.left_bud_layout, 3);
        sparseIntArray.put(R.id.bud_text_left, 4);
        sparseIntArray.put(R.id.widget_battery_left, 5);
        sparseIntArray.put(R.id.widget_circular_battery_green_left, 6);
        sparseIntArray.put(R.id.widget_text_battery_left, 7);
        sparseIntArray.put(R.id.right_bud_layout, 8);
        sparseIntArray.put(R.id.bud_text_right, 9);
        sparseIntArray.put(R.id.widget_battery_right, 10);
        sparseIntArray.put(R.id.widget_circular_battery_green_right, 11);
        sparseIntArray.put(R.id.widget_text_battery_right, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.z = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
