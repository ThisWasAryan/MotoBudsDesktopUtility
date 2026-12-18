package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class UserNoticeScreenLayoutBindingSw600dpImpl extends UserNoticeScreenLayoutBinding {
    public static final ViewDataBinding.IncludedLayouts U;
    public static final SparseIntArray V;
    public long T;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(20);
        U = includedLayouts;
        includedLayouts.a(1, new String[]{"common_layout_toolbar"}, new int[]{3}, new int[]{R.layout.common_layout_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R.id.notice_smartphone_icon, 4);
        sparseIntArray.put(R.id.header_text_layout, 5);
        sparseIntArray.put(R.id.title_tv, 6);
        sparseIntArray.put(R.id.subtitle_tv, 7);
        sparseIntArray.put(R.id.nestedScrollView, 8);
        sparseIntArray.put(R.id.ll_user_notice_scroll_content, 9);
        sparseIntArray.put(R.id.termsUrl, 10);
        sparseIntArray.put(R.id.terms_n_cond_cb, 11);
        sparseIntArray.put(R.id.privacyUrl, 12);
        sparseIntArray.put(R.id.moto_privacy_cb, 13);
        sparseIntArray.put(R.id.dataColUrl, 14);
        sparseIntArray.put(R.id.data_collect_cb, 15);
        sparseIntArray.put(R.id.helpUsTab, 16);
        sparseIntArray.put(R.id.help_us_cb, 17);
        sparseIntArray.put(R.id.bottom_buttons_layout, 18);
        sparseIntArray.put(R.id.quitBtn, 19);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.T;
            this.T = 0L;
        }
        if ((j & 2) != 0) {
            this.z.setSelected(true);
        }
        this.L.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.T != 0) {
                    return true;
                }
                return this.L.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.T = 2L;
        }
        this.L.n();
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
            this.T |= 1;
        }
        return true;
    }
}
