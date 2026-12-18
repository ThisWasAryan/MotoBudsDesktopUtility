package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LandingPageLayoutBindingSw600dpLandImpl extends LandingPageLayoutBinding {
    public static final SparseIntArray M;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.landing_page_background, 1);
        sparseIntArray.put(R.id.landing_page_left_gradient, 2);
        sparseIntArray.put(R.id.landing_page_bottom_gradient, 3);
        sparseIntArray.put(R.id.content_container, 4);
        sparseIntArray.put(R.id.welcome_content_container, 5);
        sparseIntArray.put(R.id.landinig_page_moto_icon, 6);
        sparseIntArray.put(R.id.landing_page_header, 7);
        sparseIntArray.put(R.id.landing_page_content, 8);
        sparseIntArray.put(R.id.lets_enjoy_button_card, 9);
        sparseIntArray.put(R.id.acrylic_out, 10);
        sparseIntArray.put(R.id.button_content_container, 11);
        sparseIntArray.put(R.id.lets_enjoy_text, 12);
        sparseIntArray.put(R.id.lets_enjoy_icon, 13);
        sparseIntArray.put(R.id.guideline, 14);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.L = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
