package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class NpsSurveyLayoutBindingSw600dpImpl extends NpsSurveyLayoutBinding {
    public static final ViewDataBinding.IncludedLayouts Q;
    public static final SparseIntArray R;
    public long P;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(17);
        Q = includedLayouts;
        includedLayouts.a(1, new String[]{"common_layout_toolbar"}, new int[]{2}, new int[]{R.layout.common_layout_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.nps_smartphone_icon, 3);
        sparseIntArray.put(R.id.header_text_layout, 4);
        sparseIntArray.put(R.id.nps_title, 5);
        sparseIntArray.put(R.id.nps_subtitle, 6);
        sparseIntArray.put(R.id.nestedScrollView, 7);
        sparseIntArray.put(R.id.ll_nps_content, 8);
        sparseIntArray.put(R.id.borderView, 9);
        sparseIntArray.put(R.id.fakeHint, 10);
        sparseIntArray.put(R.id.editText, 11);
        sparseIntArray.put(R.id.errorLayout, 12);
        sparseIntArray.put(R.id.errorText, 13);
        sparseIntArray.put(R.id.bottomButtonsLayout, 14);
        sparseIntArray.put(R.id.skipBtn, 15);
        sparseIntArray.put(R.id.nextBtn, 16);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.P = 0L;
        }
        this.K.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.K.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.P = 2L;
        }
        this.K.n();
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
            this.P |= 1;
        }
        return true;
    }
}
