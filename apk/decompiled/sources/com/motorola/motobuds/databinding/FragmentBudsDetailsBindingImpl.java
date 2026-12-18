package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentBudsDetailsBindingImpl extends FragmentBudsDetailsBinding {
    public static final ViewDataBinding.IncludedLayouts O;
    public static final SparseIntArray P;
    public final ConstraintLayout M;
    public long N;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(12);
        O = includedLayouts;
        includedLayouts.a(2, new String[]{"layout_battery_info"}, new int[]{7}, new int[]{R.layout.layout_battery_info});
        includedLayouts.a(3, new String[]{"layout_anc", "layout_sound_gesture_others", "layout_connected_device_section"}, new int[]{8, 9, 10}, new int[]{R.layout.layout_anc, R.layout.layout_sound_gesture_others, R.layout.layout_connected_device_section});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.disabled_view, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentBudsDetailsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 12, O, P);
        super(dataBindingComponent, view, (LayoutAncBinding) objArrP[8], (DotsIndicator) objArrP[6], (ViewPager2) objArrP[5], (LayoutBatteryInfoBinding) objArrP[7], (LinearLayoutCompat) objArrP[3], (LayoutConnectedDeviceSectionBinding) objArrP[10], (View) objArrP[11], (ConstraintLayout) objArrP[4], (NestedScrollView) objArrP[1], (LayoutSoundGestureOthersBinding) objArrP[9]);
        this.N = -1L;
        LayoutAncBinding layoutAncBinding = this.z;
        if (layoutAncBinding != null) {
            layoutAncBinding.p = this;
        }
        this.A.setTag(null);
        this.B.setTag(null);
        LayoutBatteryInfoBinding layoutBatteryInfoBinding = this.C;
        if (layoutBatteryInfoBinding != null) {
            layoutBatteryInfoBinding.p = this;
        }
        this.D.setTag(null);
        LayoutConnectedDeviceSectionBinding layoutConnectedDeviceSectionBinding = this.E;
        if (layoutConnectedDeviceSectionBinding != null) {
            layoutConnectedDeviceSectionBinding.p = this;
        }
        this.G.setTag(null);
        ((ConstraintLayout) objArrP[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[2];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        this.H.setTag(null);
        LayoutSoundGestureOthersBinding layoutSoundGestureOthersBinding = this.I;
        if (layoutSoundGestureOthersBinding != null) {
            layoutSoundGestureOthersBinding.p = this;
        }
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // com.motorola.motobuds.databinding.FragmentBudsDetailsBinding
    public final void A(Boolean bool) throws Throwable {
        this.K = bool;
        synchronized (this) {
            this.N |= 128;
        }
        c(20);
        t();
    }

    @Override // com.motorola.motobuds.databinding.FragmentBudsDetailsBinding
    public final void B(Boolean bool) throws Throwable {
        this.J = bool;
        synchronized (this) {
            this.N |= 32;
        }
        c(24);
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        boolean zV;
        float f;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        Boolean bool = this.J;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.L;
        Boolean bool2 = this.K;
        long j2 = j & 288;
        if (j2 != 0) {
            zV = ViewDataBinding.v(bool);
            if (j2 != 0) {
                j |= zV ? 1024L : 512L;
            }
            f = zV ? 1.0f : 0.42f;
        } else {
            zV = false;
            f = 0.0f;
        }
        if ((288 & j) != 0) {
            this.z.A(bool);
            this.A.setEnabled(zV);
            this.B.setEnabled(zV);
            this.B.setClickable(zV);
            this.B.setUserInputEnabled(zV);
            this.C.A(bool);
            this.D.setEnabled(zV);
            this.E.A(bool);
            this.G.setEnabled(zV);
            this.M.setEnabled(zV);
            this.H.setEnabled(zV);
            this.I.B(bool);
            if (ViewDataBinding.t >= 11) {
                this.A.setAlpha(f);
                this.B.setAlpha(f);
                this.D.setAlpha(f);
            }
        }
        if ((320 & j) != 0) {
            this.z.z(budsDetailedInfoViewModel);
            this.C.z(budsDetailedInfoViewModel);
            this.E.z(budsDetailedInfoViewModel);
            this.I.getClass();
        }
        if ((384 & j) != 0) {
            this.I.z(bool2);
        }
        if ((j & 272) != 0) {
            this.I.A();
        }
        this.C.f();
        this.z.f();
        this.I.f();
        this.E.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.N != 0) {
                    return true;
                }
                return this.C.l() || this.z.l() || this.I.l() || this.E.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.N = 256L;
        }
        this.C.n();
        this.z.n();
        this.I.n();
        this.E.n();
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 4;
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
            this.N |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.C.w(lifecycleOwner);
        this.z.w(lifecycleOwner);
        this.I.w(lifecycleOwner);
        this.E.w(lifecycleOwner);
    }

    @Override // com.motorola.motobuds.databinding.FragmentBudsDetailsBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.L = budsDetailedInfoViewModel;
        synchronized (this) {
            this.N |= 64;
        }
        c(5);
        t();
    }
}
