package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class WidgetNameIconLevelOrStatusOboeLargeBindingImpl extends WidgetNameIconLevelOrStatusOboeLargeBinding {
    public static final SparseIntArray A;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.name, 1);
        sparseIntArray.put(R.id.buds_info, 2);
        sparseIntArray.put(R.id.buds_status_info, 3);
        sparseIntArray.put(R.id.buds_status_icon, 4);
        sparseIntArray.put(R.id.buds_status, 5);
        sparseIntArray.put(R.id.buds_widget_icon_oboe, 6);
        sparseIntArray.put(R.id.widget_large_battery, 7);
        sparseIntArray.put(R.id.widget_large_circular_battery_green, 8);
        sparseIntArray.put(R.id.widget_large_circular_battery_yellow, 9);
        sparseIntArray.put(R.id.widget_large_circular_battery_red, 10);
        sparseIntArray.put(R.id.widget_large_text_battery, 11);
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
