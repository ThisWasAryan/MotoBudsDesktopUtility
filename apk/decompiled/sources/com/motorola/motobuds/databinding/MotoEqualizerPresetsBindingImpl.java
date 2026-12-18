package com.motorola.motobuds.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.generated.callback.OnClickListener;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel$_graphicEqualizerPreset$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class MotoEqualizerPresetsBindingImpl extends MotoEqualizerPresetsBinding implements OnClickListener.Listener {
    public static final SparseIntArray S;
    public final FrameLayout F;
    public final AppCompatTextView G;
    public final FrameLayout H;
    public final FrameLayout I;
    public final FrameLayout J;
    public final ConstraintLayout K;
    public final OnClickListener L;
    public final OnClickListener M;
    public final OnClickListener N;
    public final OnClickListener O;
    public final OnClickListener P;
    public final OnClickListener Q;
    public long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.textView, 8);
        sparseIntArray.put(R.id.brilliant_treble, 9);
        sparseIntArray.put(R.id.bass_boost, 10);
        sparseIntArray.put(R.id.vocal_boost, 11);
        sparseIntArray.put(R.id.flat, 12);
        sparseIntArray.put(R.id.textView2, 13);
        sparseIntArray.put(R.id.manualLabel, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MotoEqualizerPresetsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 15, null, S);
        CardView cardView = (CardView) objArrP[10];
        CardView cardView2 = (CardView) objArrP[9];
        CardView cardView3 = (CardView) objArrP[12];
        RadioButton radioButton = (RadioButton) objArrP[7];
        super(dataBindingComponent, view, cardView, cardView2, cardView3, radioButton, (CardView) objArrP[11]);
        this.R = -1L;
        this.C.setTag(null);
        ((LinearLayout) objArrP[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrP[1];
        this.F = frameLayout;
        frameLayout.setTag(null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP[2];
        this.G = appCompatTextView;
        appCompatTextView.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrP[3];
        this.H = frameLayout2;
        frameLayout2.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrP[4];
        this.I = frameLayout3;
        frameLayout3.setTag(null);
        FrameLayout frameLayout4 = (FrameLayout) objArrP[5];
        this.J = frameLayout4;
        frameLayout4.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[6];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new OnClickListener(this, 6);
        this.M = new OnClickListener(this, 4);
        this.N = new OnClickListener(this, 2);
        this.O = new OnClickListener(this, 5);
        this.P = new OnClickListener(this, 3);
        this.Q = new OnClickListener(this, 1);
        n();
    }

    @Override // com.motorola.motobuds.generated.callback.OnClickListener.Listener
    public final void b(int i) {
        switch (i) {
            case 1:
                EqualizerViewModel equalizerViewModel = this.E;
                if (equalizerViewModel != null) {
                    equalizerViewModel.r(equalizerViewModel.k);
                }
                break;
            case 2:
                EqualizerViewModel equalizerViewModel2 = this.E;
                if (equalizerViewModel2 != null) {
                    equalizerViewModel2.r(equalizerViewModel2.l);
                }
                break;
            case 3:
                EqualizerViewModel equalizerViewModel3 = this.E;
                if (equalizerViewModel3 != null) {
                    equalizerViewModel3.r(equalizerViewModel3.m);
                }
                break;
            case 4:
                EqualizerViewModel equalizerViewModel4 = this.E;
                if (equalizerViewModel4 != null) {
                    equalizerViewModel4.r(equalizerViewModel4.n);
                }
                break;
            case 5:
                EqualizerViewModel equalizerViewModel5 = this.E;
                if (equalizerViewModel5 != null) {
                    equalizerViewModel5.r(equalizerViewModel5.o);
                }
                break;
            case 6:
                EqualizerViewModel equalizerViewModel6 = this.E;
                if (equalizerViewModel6 != null) {
                    equalizerViewModel6.r(equalizerViewModel6.o);
                }
                break;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Resources resources;
        int i;
        EqualizerViewModel$_graphicEqualizerPreset$1 equalizerViewModel$_graphicEqualizerPreset$1;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        synchronized (this) {
            j = this.R;
            j2 = 0;
            this.R = 0L;
        }
        EqualizerViewModel equalizerViewModel = this.E;
        String string = null;
        string = null;
        boolean z6 = false;
        if ((15 & j) != 0) {
            if ((j & 14) != 0) {
                if (equalizerViewModel != null) {
                    i3 = equalizerViewModel.o;
                    i4 = equalizerViewModel.l;
                    i5 = equalizerViewModel.k;
                    i6 = equalizerViewModel.n;
                    equalizerViewModel$_graphicEqualizerPreset$1 = equalizerViewModel.v;
                    i2 = equalizerViewModel.m;
                } else {
                    equalizerViewModel$_graphicEqualizerPreset$1 = null;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                }
                j3 = 13;
                z2 = true;
                x(1, equalizerViewModel$_graphicEqualizerPreset$1);
                int iU = ViewDataBinding.u(equalizerViewModel$_graphicEqualizerPreset$1 != null ? (Integer) equalizerViewModel$_graphicEqualizerPreset$1.d() : null);
                z3 = iU == i4;
                z = iU == i2;
                z5 = iU == i3;
                z4 = iU == i5;
                if (iU != i6) {
                    z2 = false;
                }
            } else {
                j2 = 0;
                j3 = 13;
                z = false;
                z5 = false;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            long j4 = j & j3;
            if (j4 != j2) {
                MutableLiveData mutableLiveData = equalizerViewModel != null ? equalizerViewModel.q : null;
                x(0, mutableLiveData);
                boolean zV = ViewDataBinding.v(mutableLiveData != null ? (Boolean) mutableLiveData.d() : null);
                if (j4 != j2) {
                    j |= zV ? 32L : 16L;
                }
                AppCompatTextView appCompatTextView = this.G;
                if (zV) {
                    resources = appCompatTextView.getResources();
                    i = R.string.warm_bass;
                } else {
                    resources = appCompatTextView.getResources();
                    i = R.string.brilliant_treble;
                }
                string = resources.getString(i);
            }
            z6 = z5;
        } else {
            j2 = 0;
            j3 = 13;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((14 & j) != j2) {
            CompoundButtonBindingAdapter.a(this.C, z6);
            FrameLayout frameLayout = this.F;
            frameLayout.getClass();
            frameLayout.setSelected(z4);
            FrameLayout frameLayout2 = this.H;
            frameLayout2.getClass();
            frameLayout2.setSelected(z3);
            FrameLayout frameLayout3 = this.I;
            frameLayout3.getClass();
            frameLayout3.setSelected(z);
            FrameLayout frameLayout4 = this.J;
            frameLayout4.getClass();
            frameLayout4.setSelected(z2);
        }
        if ((8 & j) != j2) {
            this.C.setOnClickListener(this.L);
            this.F.setOnClickListener(this.Q);
            this.H.setOnClickListener(this.N);
            this.I.setOnClickListener(this.P);
            this.J.setOnClickListener(this.M);
            this.K.setOnClickListener(this.O);
        }
        if ((j & j3) != j2) {
            TextViewBindingAdapter.a(this.G, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.R = 8L;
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
                this.R |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.R |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.R |= 4;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.MotoEqualizerPresetsBinding
    public final void z(EqualizerViewModel equalizerViewModel) throws Throwable {
        y(2, equalizerViewModel);
        this.E = equalizerViewModel;
        synchronized (this) {
            this.R |= 4;
        }
        c(13);
        t();
    }
}
