package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentNodGestureTutorialBindingImpl extends FragmentNodGestureTutorialBinding {
    public static final SparseIntArray N;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.contentScrollView, 1);
        sparseIntArray.put(R.id.fl_anim_container, 2);
        sparseIntArray.put(R.id.nod_placeholder, 3);
        sparseIntArray.put(R.id.lottie_nod_placeholder, 4);
        sparseIntArray.put(R.id.title_tutorial, 5);
        sparseIntArray.put(R.id.title_subtitle, 6);
        sparseIntArray.put(R.id.gesture_tutorial_content, 7);
        sparseIntArray.put(R.id.demo_title, 8);
        sparseIntArray.put(R.id.call_icon_holder, 9);
        sparseIntArray.put(R.id.cdlBottomButton, 10);
        sparseIntArray.put(R.id.btNext, 11);
        sparseIntArray.put(R.id.bt_continue, 12);
        sparseIntArray.put(R.id.doneBt, 13);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.M = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
