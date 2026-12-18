package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentTutorialContainerBindingImpl extends FragmentTutorialContainerBinding {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.nestedScrollView, 1);
        sparseIntArray.put(R.id.tutorial_content_header, 2);
        sparseIntArray.put(R.id.media_icon, 3);
        sparseIntArray.put(R.id.call_icon, 4);
        sparseIntArray.put(R.id.cv_anc, 5);
        sparseIntArray.put(R.id.noise_icon, 6);
        sparseIntArray.put(R.id.voice_icon, 7);
        sparseIntArray.put(R.id.bottom_buttons, 8);
        sparseIntArray.put(R.id.next_button, 9);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.C = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
