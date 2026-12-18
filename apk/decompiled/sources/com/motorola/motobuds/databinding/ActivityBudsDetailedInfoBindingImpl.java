package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityBudsDetailedInfoBindingImpl extends ActivityBudsDetailedInfoBinding {
    public static final ViewDataBinding.IncludedLayouts E;
    public static final SparseIntArray F;
    public long D;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        E = includedLayouts;
        includedLayouts.a(1, new String[]{"layout_material_toolbar"}, new int[]{2}, new int[]{R.layout.layout_material_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.nav_host_fragment, 3);
        sparseIntArray.put(R.id.home_header_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityBudsDetailedInfoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 5, E, F);
        super(dataBindingComponent, view, (LayoutMaterialToolbarBinding) objArrP[2], (ImageView) objArrP[4], (CoordinatorLayout) objArrP[1], (FragmentContainerView) objArrP[3]);
        this.D = -1L;
        LayoutMaterialToolbarBinding layoutMaterialToolbarBinding = this.z;
        if (layoutMaterialToolbarBinding != null) {
            layoutMaterialToolbarBinding.p = this;
        }
        this.B.setTag(null);
        ((ConstraintLayout) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        if ((j & 6) != 0) {
            this.z.getClass();
        }
        this.z.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.z.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.D = 4L;
        }
        this.z.n();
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.z.w(lifecycleOwner);
    }

    @Override // com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        synchronized (this) {
            this.D |= 2;
        }
        c(5);
        t();
    }
}
