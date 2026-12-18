package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentDashboardBindingImpl extends FragmentDashboardBinding {
    public static final SparseIntArray V;
    public long U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R.id.btn_back, 1);
        sparseIntArray.put(R.id.nested_scroll_view, 2);
        sparseIntArray.put(R.id.ll_dashboard_content, 3);
        sparseIntArray.put(R.id.layout_hero, 4);
        sparseIntArray.put(R.id.tv_hero_title, 5);
        sparseIntArray.put(R.id.tv_hero_desc, 6);
        sparseIntArray.put(R.id.layout_middle, 7);
        sparseIntArray.put(R.id.layout_hero_buds, 8);
        sparseIntArray.put(R.id.iv_hero_buds, 9);
        sparseIntArray.put(R.id.btn_explore, 10);
        sparseIntArray.put(R.id.layout_product_cards, 11);
        sparseIntArray.put(R.id.card_product_1, 12);
        sparseIntArray.put(R.id.iv_card_product_1, 13);
        sparseIntArray.put(R.id.card_product_2, 14);
        sparseIntArray.put(R.id.iv_card_product_2, 15);
        sparseIntArray.put(R.id.card_product_3, 16);
        sparseIntArray.put(R.id.iv_card_product_3, 17);
        sparseIntArray.put(R.id.view_spacer, 18);
        sparseIntArray.put(R.id.ll_add_device, 19);
        sparseIntArray.put(R.id.tv_title, 20);
        sparseIntArray.put(R.id.tv_description, 21);
        sparseIntArray.put(R.id.add_device_button, 22);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.U = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.U != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.U = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
