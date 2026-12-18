package com.motorola.motobuds.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentFitTestBindingImpl extends FragmentFitTestBinding {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.nestedScrollView, 5);
        sparseIntArray.put(R.id.header_text, 6);
        sparseIntArray.put(R.id.content_layout, 7);
        sparseIntArray.put(R.id.fit_test_text, 8);
        sparseIntArray.put(R.id.ll_btn_container, 9);
        sparseIntArray.put(R.id.try_fit_test_again, 10);
        sparseIntArray.put(R.id.start_test, 11);
        sparseIntArray.put(R.id.done_button, 12);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        long j2;
        int iU;
        boolean z;
        int iU2;
        boolean z2;
        String str;
        String str2;
        Drawable drawableA;
        Drawable drawableA2;
        Context context;
        int i;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.H;
        if ((63 & j) != 0) {
            long j3 = j & 49;
            j2 = 64;
            if (j3 != 0) {
                MutableLiveData mutableLiveData = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.q0 : null;
                x(0, mutableLiveData);
                iU2 = ViewDataBinding.u(mutableLiveData != null ? (Integer) mutableLiveData.d() : null);
                z2 = iU2 == 2;
                if (j3 != 0) {
                    j = z2 ? j | 512 : j | 256;
                }
            } else {
                iU2 = 0;
                z2 = false;
            }
            if ((j & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.n1 : null;
                y(1, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.g;
                } else {
                    str2 = null;
                }
            }
            long j4 = j & 52;
            if (j4 != 0) {
                MutableLiveData mutableLiveData2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.p0 : null;
                x(2, mutableLiveData2);
                iU = ViewDataBinding.u(mutableLiveData2 != null ? (Integer) mutableLiveData2.d() : null);
                z = iU == 2;
                if (j4 != 0) {
                    j = z ? j | 128 : j | 64;
                }
            } else {
                iU = 0;
                z = false;
            }
            if ((j & 56) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.p1 : null;
                y(3, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.g;
                } else {
                    str = null;
                }
            }
        } else {
            j2 = 64;
            iU = 0;
            z = false;
            iU2 = 0;
            z2 = false;
            str = null;
            str2 = null;
        }
        long j5 = j & j2;
        if (j5 != 0) {
            boolean z3 = iU == 3;
            if (j5 != 0) {
                j |= z3 ? 2048L : 1024L;
            }
            ImageView imageView = this.E;
            if (z3) {
                context = imageView.getContext();
                i = R.drawable.right_bud_base_error;
            } else {
                context = imageView.getContext();
                i = R.drawable.right_bud_base;
            }
            drawableA = AppCompatResources.a(context, i);
        } else {
            drawableA = null;
        }
        long j6 = 256 & j;
        if (j6 != 0) {
            boolean z4 = iU2 == 3;
            if (j6 != 0) {
                j |= z4 ? 8192L : 4096L;
            }
            drawableA2 = AppCompatResources.a(this.C.getContext(), z4 ? R.drawable.left_bud_base_error : R.drawable.left_bud_base);
        } else {
            drawableA2 = null;
        }
        long j7 = 52 & j;
        if (j7 == 0) {
            drawableA = null;
        } else if (z) {
            drawableA = AppCompatResources.a(this.E.getContext(), R.drawable.right_bud_base_active);
        }
        long j8 = j & 49;
        if (j8 == 0) {
            drawableA2 = null;
        } else if (z2) {
            drawableA2 = AppCompatResources.a(this.C.getContext(), R.drawable.left_bud_base_active);
        }
        if ((j & 56) != 0) {
            this.B.setColorId(str);
            this.D.setColorId(str);
        }
        if ((j & 50) != 0) {
            this.B.setModelId(str2);
            this.D.setModelId(str2);
        }
        if (j8 != 0) {
            this.C.setImageDrawable(drawableA2);
        }
        if (j7 != 0) {
            this.E.setImageDrawable(drawableA);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.I = 32L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 8;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentFitTestBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.H = budsDetailedInfoViewModel;
        synchronized (this) {
            this.I |= 16;
        }
        c(5);
        t();
    }
}
