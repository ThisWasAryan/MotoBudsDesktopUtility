package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutAppPermissionBindingSw600dpImpl extends LayoutAppPermissionBinding {
    public static final ViewDataBinding.IncludedLayouts R;
    public static final SparseIntArray S;
    public long Q;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(17);
        R = includedLayouts;
        includedLayouts.a(1, new String[]{"common_layout_toolbar"}, new int[]{2}, new int[]{R.layout.common_layout_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.permissions_smartphone_icon, 3);
        sparseIntArray.put(R.id.header_text_layout, 4);
        sparseIntArray.put(R.id.permission_title, 5);
        sparseIntArray.put(R.id.permission_subtitle, 6);
        sparseIntArray.put(R.id.nestedScrollView, 7);
        sparseIntArray.put(R.id.ll_permission_content, 8);
        sparseIntArray.put(R.id.bleCheck, 9);
        sparseIntArray.put(R.id.clBt, 10);
        sparseIntArray.put(R.id.ble_icon, 11);
        sparseIntArray.put(R.id.notificationCheck, 12);
        sparseIntArray.put(R.id.clNotification, 13);
        sparseIntArray.put(R.id.notify_icon, 14);
        sparseIntArray.put(R.id.bottom_buttons_layout, 15);
        sparseIntArray.put(R.id.agreeBtn, 16);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.Q = 0L;
        }
        this.O.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.O.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.Q = 2L;
        }
        this.O.n();
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }
}
