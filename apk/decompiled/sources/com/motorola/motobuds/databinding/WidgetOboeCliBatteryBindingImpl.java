package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class WidgetOboeCliBatteryBindingImpl extends WidgetOboeCliBatteryBinding {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.widget_oboe_layout_battery_left, 1);
        sparseIntArray.put(R.id.oboe_left_bud_icon_widget, 2);
        sparseIntArray.put(R.id.oboe_icon_battery_start, 3);
        sparseIntArray.put(R.id.oboe_text_battery_start, 4);
        sparseIntArray.put(R.id.widget_oboe_layout_battery_case, 5);
        sparseIntArray.put(R.id.oboe_case_icon_widget, 6);
        sparseIntArray.put(R.id.oboe_icon_battery_center, 7);
        sparseIntArray.put(R.id.oboe_text_battery_center, 8);
        sparseIntArray.put(R.id.widget_oboe_layout_battery_right, 9);
        sparseIntArray.put(R.id.oboe_right_bud_icon_widget, 10);
        sparseIntArray.put(R.id.oboe_icon_battery_end, 11);
        sparseIntArray.put(R.id.oboe_text_battery_end, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.A = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
