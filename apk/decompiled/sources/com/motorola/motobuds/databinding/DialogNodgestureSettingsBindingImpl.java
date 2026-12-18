package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import com.motorola.motobuds.R;
import com.motorola.motobuds.generated.callback.OnClickListener;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.viewmodel.GestureNodControlsViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogNodgestureSettingsBindingImpl extends DialogNodgestureSettingsBinding implements OnClickListener.Listener {
    public static final SparseIntArray J;
    public final OnClickListener G;
    public final OnClickListener H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.dialog_title, 3);
        sparseIntArray.put(R.id.btnCancel, 4);
        sparseIntArray.put(R.id.btnDone, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogNodgestureSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 6, null, J);
        super(dataBindingComponent, view, (RadioButton) objArrP[1], (MotoBudsButton) objArrP[4], (MotoBudsButton) objArrP[5], (RadioButton) objArrP[2], (TextView) objArrP[3]);
        this.I = -1L;
        this.z.setTag(null);
        this.C.setTag(null);
        ((LinearLayout) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new OnClickListener(this, 1);
        this.H = new OnClickListener(this, 2);
        n();
    }

    @Override // com.motorola.motobuds.databinding.DialogNodgestureSettingsBinding
    public final void A(Integer num) throws Throwable {
        this.E = num;
        synchronized (this) {
            this.I |= 2;
        }
        c(27);
        t();
    }

    @Override // com.motorola.motobuds.generated.callback.OnClickListener.Listener
    public final void b(int i) {
        GestureNodControlsViewModel gestureNodControlsViewModel;
        if (i != 1) {
            if (i == 2 && (gestureNodControlsViewModel = this.F) != null) {
                gestureNodControlsViewModel.p.i(6);
                return;
            }
            return;
        }
        GestureNodControlsViewModel gestureNodControlsViewModel2 = this.F;
        if (gestureNodControlsViewModel2 != null) {
            gestureNodControlsViewModel2.p.i(5);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        boolean z;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        Integer num = this.E;
        long j2 = 10 & j;
        boolean z2 = false;
        if (j2 != 0) {
            int iU = ViewDataBinding.u(num);
            z = iU == 6;
            if (iU == 5) {
                z2 = true;
            }
        } else {
            z = false;
        }
        if (j2 != 0) {
            CompoundButtonBindingAdapter.a(this.z, z2);
            CompoundButtonBindingAdapter.a(this.C, z);
        }
        if ((j & 8) != 0) {
            this.z.setOnClickListener(this.G);
            this.C.setOnClickListener(this.H);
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
            this.I = 8L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.DialogNodgestureSettingsBinding
    public final void z(GestureNodControlsViewModel gestureNodControlsViewModel) throws Throwable {
        this.F = gestureNodControlsViewModel;
        synchronized (this) {
            this.I |= 4;
        }
        c(9);
        t();
    }
}
