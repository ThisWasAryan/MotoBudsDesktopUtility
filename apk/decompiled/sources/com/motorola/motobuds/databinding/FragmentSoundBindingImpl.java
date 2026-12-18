package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentSoundBindingImpl extends FragmentSoundBinding {
    public static final SparseIntArray M;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.cvSoundGrouped, 2);
        sparseIntArray.put(R.id.llSoundGrouped, 3);
        sparseIntArray.put(R.id.slSpatialAudio, 4);
        sparseIntArray.put(R.id.equalizer_layoutDivider, 5);
        sparseIntArray.put(R.id.equalizer_layout, 6);
        sparseIntArray.put(R.id.slAutoVolumeDivider, 7);
        sparseIntArray.put(R.id.slAutoVolume, 8);
        sparseIntArray.put(R.id.slHiResDivider, 9);
        sparseIntArray.put(R.id.slHiRes, 10);
        sparseIntArray.put(R.id.slLowLatencyDivider, 11);
        sparseIntArray.put(R.id.slLowLatency, 12);
        sparseIntArray.put(R.id.slVolumeBoostDivider, 13);
        sparseIntArray.put(R.id.slVolumeBoost, 14);
        sparseIntArray.put(R.id.slBassEnhancementDivider, 15);
        sparseIntArray.put(R.id.slBassEnhancement, 16);
        sparseIntArray.put(R.id.slLeakageCompensationDivider, 17);
        sparseIntArray.put(R.id.slLeakageCompensation, 18);
        sparseIntArray.put(R.id.progress_card, 19);
        sparseIntArray.put(R.id.progress_bar, 20);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentSoundBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 21, null, M);
        View view2 = (View) objArrP[1];
        CustomPreference customPreference = (CustomPreference) objArrP[6];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrP[3];
        CardView cardView = (CardView) objArrP[19];
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) objArrP[8];
        CustomSwitchPreference customSwitchPreference2 = (CustomSwitchPreference) objArrP[16];
        CustomSwitchPreference customSwitchPreference3 = (CustomSwitchPreference) objArrP[10];
        CustomSwitchPreference customSwitchPreference4 = (CustomSwitchPreference) objArrP[18];
        CustomSwitchPreference customSwitchPreference5 = (CustomSwitchPreference) objArrP[12];
        CustomPreference customPreference2 = (CustomPreference) objArrP[4];
        CustomSwitchPreference customSwitchPreference6 = (CustomSwitchPreference) objArrP[14];
        super(dataBindingComponent, view, view2, customPreference, linearLayoutCompat, cardView, customSwitchPreference, customSwitchPreference2, customSwitchPreference3, customSwitchPreference4, customSwitchPreference5, customPreference2, customSwitchPreference6);
        this.L = -1L;
        this.z.setTag(null);
        ((ConstraintLayout) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        Boolean bool = this.K;
        long j2 = j & 5;
        int i = 0;
        if (j2 != 0) {
            boolean zV = ViewDataBinding.v(bool);
            if (j2 != 0) {
                j |= zV ? 16L : 8L;
            }
            if (zV) {
                i = 8;
            }
        }
        if ((j & 5) != 0) {
            this.z.setVisibility(i);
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
            this.L = 4L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.FragmentSoundBinding
    public final void z(Boolean bool) throws Throwable {
        this.K = bool;
        synchronized (this) {
            this.L |= 1;
        }
        c(24);
        t();
    }
}
