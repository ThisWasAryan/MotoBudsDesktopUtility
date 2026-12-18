package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentTutorialBottomSheetBindingImpl extends FragmentTutorialBottomSheetBinding {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 3);
        sparseIntArray.put(R.id.ivDismiss, 4);
        sparseIntArray.put(R.id.tvSubtitle, 5);
        sparseIntArray.put(R.id.llimage, 6);
        sparseIntArray.put(R.id.llLeftBud, 7);
        sparseIntArray.put(R.id.clLeftBud, 8);
        sparseIntArray.put(R.id.bgLeft, 9);
        sparseIntArray.put(R.id.tvLeftBud, 10);
        sparseIntArray.put(R.id.clRightBud, 11);
        sparseIntArray.put(R.id.bgRight, 12);
        sparseIntArray.put(R.id.tvRightBud, 13);
        sparseIntArray.put(R.id.tvInEar, 14);
        sparseIntArray.put(R.id.btStart, 15);
        sparseIntArray.put(R.id.pbStart, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentTutorialBottomSheetBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 17, null, J);
        View view2 = (View) objArrP[9];
        View view3 = (View) objArrP[12];
        MaterialButton materialButton = (MaterialButton) objArrP[15];
        MotoBudsImageView motoBudsImageView = (MotoBudsImageView) objArrP[1];
        ImageView imageView = (ImageView) objArrP[4];
        MotoBudsImageView motoBudsImageView2 = (MotoBudsImageView) objArrP[2];
        ProgressBar progressBar = (ProgressBar) objArrP[16];
        TextView textView = (TextView) objArrP[14];
        super(dataBindingComponent, view, view2, view3, materialButton, motoBudsImageView, imageView, motoBudsImageView2, progressBar, textView);
        this.I = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        ((ConstraintLayout) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        String str;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.H;
        String str2 = null;
        if ((27 & j) != 0) {
            if ((j & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.n1 : null;
                y(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.g;
                } else {
                    str = null;
                }
            }
            if ((j & 26) != 0) {
                ObservableField observableField2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.p1 : null;
                y(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.g;
                }
            }
        } else {
            str = null;
        }
        if ((26 & j) != 0) {
            this.C.setColorId(str2);
            this.E.setColorId(str2);
        }
        if ((j & 25) != 0) {
            this.C.setModelId(str);
            this.E.setModelId(str);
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
            this.I = 16L;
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
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentTutorialBottomSheetBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.H = budsDetailedInfoViewModel;
        synchronized (this) {
            this.I |= 8;
        }
        c(5);
        t();
    }
}
