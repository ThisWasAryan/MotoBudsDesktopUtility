package com.motorola.motobuds.databinding;

import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.GestureDialogUiState;
import com.motorola.motobuds.generated.callback.OnClickListener;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogGestureSettingsBindingImpl extends DialogGestureSettingsBinding implements OnClickListener.Listener {
    public static final SparseIntArray G0;
    public final OnClickListener A0;
    public final OnClickListener B0;
    public final OnClickListener C0;
    public final OnClickListener D0;
    public final OnClickListener E0;
    public long F0;
    public final OnClickListener h0;
    public final OnClickListener i0;
    public final OnClickListener j0;
    public final OnClickListener k0;
    public final OnClickListener l0;
    public final OnClickListener m0;
    public final OnClickListener n0;
    public final OnClickListener o0;
    public final OnClickListener p0;
    public final OnClickListener q0;
    public final OnClickListener r0;
    public final OnClickListener s0;
    public final OnClickListener t0;
    public final OnClickListener u0;
    public final OnClickListener v0;
    public final OnClickListener w0;
    public final OnClickListener x0;
    public final OnClickListener y0;
    public final OnClickListener z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G0 = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 28);
        sparseIntArray.put(R.id.tvSubTitle, 29);
        sparseIntArray.put(R.id.tvPlayPause, 30);
        sparseIntArray.put(R.id.tvNext, 31);
        sparseIntArray.put(R.id.tvPrevious, 32);
        sparseIntArray.put(R.id.tvVolumeUp, 33);
        sparseIntArray.put(R.id.tvVolumeDown, 34);
        sparseIntArray.put(R.id.tvNoiseControl, 35);
        sparseIntArray.put(R.id.tvVoiceAssistance, 36);
        sparseIntArray.put(R.id.tvAudioShare, 37);
        sparseIntArray.put(R.id.tvLiveTranslation, 38);
        sparseIntArray.put(R.id.tvNone, 39);
        sparseIntArray.put(R.id.btnCancel, 40);
        sparseIntArray.put(R.id.btnDone, 41);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogGestureSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 42, null, G0);
        MotoBudsButton motoBudsButton = (MotoBudsButton) objArrP[40];
        MotoBudsButton motoBudsButton2 = (MotoBudsButton) objArrP[41];
        CheckBox checkBox = (CheckBox) objArrP[14];
        CheckBox checkBox2 = (CheckBox) objArrP[16];
        CheckBox checkBox3 = (CheckBox) objArrP[15];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[17];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP[22];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrP[24];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrP[11];
        ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrP[3];
        ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrP[13];
        ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrP[26];
        ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrP[1];
        ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrP[5];
        ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrP[20];
        ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrP[9];
        ConstraintLayout constraintLayout12 = (ConstraintLayout) objArrP[7];
        RadioButton radioButton = (RadioButton) objArrP[18];
        RadioButton radioButton2 = (RadioButton) objArrP[23];
        RadioButton radioButton3 = (RadioButton) objArrP[25];
        RadioButton radioButton4 = (RadioButton) objArrP[4];
        RadioButton radioButton5 = (RadioButton) objArrP[12];
        RadioButton radioButton6 = (RadioButton) objArrP[27];
        RadioButton radioButton7 = (RadioButton) objArrP[2];
        RadioButton radioButton8 = (RadioButton) objArrP[6];
        RadioButton radioButton9 = (RadioButton) objArrP[21];
        RadioButton radioButton10 = (RadioButton) objArrP[10];
        RadioButton radioButton11 = (RadioButton) objArrP[8];
        TextView textView = (TextView) objArrP[19];
        TextView textView2 = (TextView) objArrP[29];
        TextView textView3 = (TextView) objArrP[28];
        super(dataBindingComponent, view, motoBudsButton, motoBudsButton2, checkBox, checkBox2, checkBox3, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, constraintLayout9, constraintLayout10, constraintLayout11, constraintLayout12, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6, radioButton7, radioButton8, radioButton9, radioButton10, radioButton11, textView, textView2, textView3);
        this.F0 = -1L;
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        ((LinearLayout) objArrP[0]).setTag(null);
        this.Q.setTag(null);
        this.R.setTag(null);
        this.S.setTag(null);
        this.T.setTag(null);
        this.U.setTag(null);
        this.V.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        this.Z.setTag(null);
        this.a0.setTag(null);
        this.b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.h0 = new OnClickListener(this, 19);
        this.i0 = new OnClickListener(this, 7);
        this.j0 = new OnClickListener(this, 22);
        this.k0 = new OnClickListener(this, 8);
        this.l0 = new OnClickListener(this, 20);
        this.m0 = new OnClickListener(this, 24);
        this.n0 = new OnClickListener(this, 1);
        this.o0 = new OnClickListener(this, 23);
        this.p0 = new OnClickListener(this, 17);
        this.q0 = new OnClickListener(this, 5);
        this.r0 = new OnClickListener(this, 6);
        this.s0 = new OnClickListener(this, 18);
        this.t0 = new OnClickListener(this, 15);
        this.u0 = new OnClickListener(this, 3);
        this.v0 = new OnClickListener(this, 11);
        this.w0 = new OnClickListener(this, 4);
        this.x0 = new OnClickListener(this, 16);
        this.y0 = new OnClickListener(this, 9);
        this.z0 = new OnClickListener(this, 13);
        this.A0 = new OnClickListener(this, 21);
        this.B0 = new OnClickListener(this, 12);
        this.C0 = new OnClickListener(this, 2);
        this.D0 = new OnClickListener(this, 14);
        this.E0 = new OnClickListener(this, 10);
        n();
    }

    @Override // com.motorola.motobuds.databinding.DialogGestureSettingsBinding
    public final void A(GestureDialogUiState gestureDialogUiState) throws Throwable {
        this.f0 = gestureDialogUiState;
        synchronized (this) {
            this.F0 |= 2;
        }
        c(28);
        t();
    }

    @Override // com.motorola.motobuds.generated.callback.OnClickListener.Listener
    public final void b(int i) {
        switch (i) {
            case 1:
                GestureControlsViewModel gestureControlsViewModel = this.e0;
                if (gestureControlsViewModel != null) {
                    gestureControlsViewModel.w(1);
                }
                break;
            case 2:
                GestureControlsViewModel gestureControlsViewModel2 = this.e0;
                if (gestureControlsViewModel2 != null) {
                    gestureControlsViewModel2.w(1);
                }
                break;
            case 3:
                GestureControlsViewModel gestureControlsViewModel3 = this.e0;
                if (gestureControlsViewModel3 != null) {
                    gestureControlsViewModel3.w(3);
                }
                break;
            case 4:
                GestureControlsViewModel gestureControlsViewModel4 = this.e0;
                if (gestureControlsViewModel4 != null) {
                    gestureControlsViewModel4.w(3);
                }
                break;
            case 5:
                GestureControlsViewModel gestureControlsViewModel5 = this.e0;
                if (gestureControlsViewModel5 != null) {
                    gestureControlsViewModel5.w(2);
                }
                break;
            case 6:
                GestureControlsViewModel gestureControlsViewModel6 = this.e0;
                if (gestureControlsViewModel6 != null) {
                    gestureControlsViewModel6.w(2);
                }
                break;
            case 7:
                GestureControlsViewModel gestureControlsViewModel7 = this.e0;
                if (gestureControlsViewModel7 != null) {
                    gestureControlsViewModel7.w(11);
                }
                break;
            case 8:
                GestureControlsViewModel gestureControlsViewModel8 = this.e0;
                if (gestureControlsViewModel8 != null) {
                    gestureControlsViewModel8.w(11);
                }
                break;
            case 9:
                GestureControlsViewModel gestureControlsViewModel9 = this.e0;
                if (gestureControlsViewModel9 != null) {
                    gestureControlsViewModel9.w(12);
                }
                break;
            case 10:
                GestureControlsViewModel gestureControlsViewModel10 = this.e0;
                if (gestureControlsViewModel10 != null) {
                    gestureControlsViewModel10.w(12);
                }
                break;
            case 11:
                GestureControlsViewModel gestureControlsViewModel11 = this.e0;
                if (gestureControlsViewModel11 != null) {
                    Log.d(gestureControlsViewModel11.j, "onSelectAllNoiseControl");
                    gestureControlsViewModel11.o.k(10);
                    MutableStateFlow mutableStateFlow = gestureControlsViewModel11.k;
                    mutableStateFlow.setValue(GestureDialogUiState.a((GestureDialogUiState) mutableStateFlow.getValue(), false, false, false, false, false, false, false, false, false, false, false, 10, false, true, true, true, false, false, false, 464895));
                }
                break;
            case 12:
                GestureControlsViewModel gestureControlsViewModel12 = this.e0;
                if (gestureControlsViewModel12 != null) {
                    gestureControlsViewModel12.v(7);
                }
                break;
            case 13:
                GestureControlsViewModel gestureControlsViewModel13 = this.e0;
                if (gestureControlsViewModel13 != null) {
                    gestureControlsViewModel13.v(8);
                }
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                GestureControlsViewModel gestureControlsViewModel14 = this.e0;
                if (gestureControlsViewModel14 != null) {
                    gestureControlsViewModel14.v(9);
                }
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                GestureControlsViewModel gestureControlsViewModel15 = this.e0;
                if (gestureControlsViewModel15 != null) {
                    gestureControlsViewModel15.w(15);
                }
                break;
            case 16:
                GestureControlsViewModel gestureControlsViewModel16 = this.e0;
                if (gestureControlsViewModel16 != null) {
                    gestureControlsViewModel16.w(15);
                }
                break;
            case 17:
                GestureControlsViewModel gestureControlsViewModel17 = this.e0;
                if (gestureControlsViewModel17 != null) {
                    gestureControlsViewModel17.w(4);
                }
                break;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                GestureControlsViewModel gestureControlsViewModel18 = this.e0;
                if (gestureControlsViewModel18 != null) {
                    gestureControlsViewModel18.w(4);
                }
                break;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                GestureControlsViewModel gestureControlsViewModel19 = this.e0;
                if (gestureControlsViewModel19 != null) {
                    gestureControlsViewModel19.w(17);
                }
                break;
            case 20:
                GestureControlsViewModel gestureControlsViewModel20 = this.e0;
                if (gestureControlsViewModel20 != null) {
                    gestureControlsViewModel20.w(17);
                }
                break;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                GestureControlsViewModel gestureControlsViewModel21 = this.e0;
                if (gestureControlsViewModel21 != null) {
                    gestureControlsViewModel21.w(18);
                }
                break;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                GestureControlsViewModel gestureControlsViewModel22 = this.e0;
                if (gestureControlsViewModel22 != null) {
                    gestureControlsViewModel22.w(18);
                }
                break;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                GestureControlsViewModel gestureControlsViewModel23 = this.e0;
                if (gestureControlsViewModel23 != null) {
                    gestureControlsViewModel23.w(5);
                }
                break;
            case 24:
                GestureControlsViewModel gestureControlsViewModel24 = this.e0;
                if (gestureControlsViewModel24 != null) {
                    gestureControlsViewModel24.w(5);
                }
                break;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        long j2;
        boolean z;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        boolean z5;
        boolean z6;
        int i7;
        int i8;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z15;
        boolean z16;
        boolean z17;
        int iU;
        MutableLiveData mutableLiveData;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        Integer num;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        synchronized (this) {
            j = this.F0;
            j2 = 0;
            this.F0 = 0L;
        }
        GestureDialogUiState gestureDialogUiState = this.f0;
        GestureControlsViewModel gestureControlsViewModel = this.e0;
        long j3 = 18;
        long j4 = j & 18;
        if (j4 != 0) {
            if (gestureDialogUiState != null) {
                boolean z36 = gestureDialogUiState.p;
                boolean z37 = gestureDialogUiState.n;
                boolean z38 = gestureDialogUiState.a;
                boolean z39 = gestureDialogUiState.j;
                boolean z40 = gestureDialogUiState.r;
                boolean z41 = gestureDialogUiState.s;
                Integer num2 = gestureDialogUiState.l;
                boolean z42 = gestureDialogUiState.k;
                boolean z43 = gestureDialogUiState.g;
                boolean z44 = gestureDialogUiState.m;
                boolean z45 = gestureDialogUiState.o;
                boolean z46 = gestureDialogUiState.h;
                z30 = z45;
                boolean z47 = gestureDialogUiState.f;
                z32 = gestureDialogUiState.d;
                z33 = gestureDialogUiState.e;
                z34 = gestureDialogUiState.c;
                z35 = gestureDialogUiState.q;
                boolean z48 = gestureDialogUiState.b;
                z18 = gestureDialogUiState.i;
                z20 = z48;
                z19 = z47;
                z31 = z39;
                z29 = z38;
                z28 = z37;
                z27 = z36;
                z26 = z44;
                z25 = z43;
                z24 = z42;
                num = num2;
                z23 = z41;
                z22 = z40;
                z21 = z46;
            } else {
                z18 = false;
                z19 = false;
                z20 = false;
                z21 = false;
                z22 = false;
                z23 = false;
                num = null;
                z24 = false;
                z25 = false;
                z26 = false;
                z27 = false;
                z28 = false;
                z29 = false;
                z30 = false;
                z31 = false;
                z32 = false;
                z33 = false;
                z34 = false;
                z35 = false;
            }
            if (j4 != 0) {
                j |= z29 ? 65536L : 32768L;
            }
            if ((j & j3) != j2) {
                j |= z31 ? 4096L : 2048L;
            }
            if ((j & j3) != j2) {
                j |= z24 ? 1024L : 512L;
            }
            if ((j & j3) != j2) {
                j |= z25 ? 268435456L : 134217728L;
            }
            if ((j & j3) != j2) {
                j |= z26 ? 16384L : 8192L;
            }
            if ((j & j3) != j2) {
                j |= z21 ? 4194304L : 2097152L;
            }
            if ((j & j3) != j2) {
                j |= z19 ? 64L : 32L;
            }
            if ((j & j3) != j2) {
                j |= z32 ? 1048576L : 524288L;
            }
            if ((j & j3) != j2) {
                j |= z33 ? 67108864L : 33554432L;
            }
            if ((j & j3) != j2) {
                j |= z34 ? 262144L : 131072L;
            }
            if ((j & j3) != j2) {
                j |= z20 ? 16777216L : 8388608L;
            }
            if ((j & j3) != j2) {
                j |= z18 ? 256L : 128L;
            }
            int i13 = z29 ? 0 : 8;
            int i14 = z31 ? 0 : 8;
            int iU2 = ViewDataBinding.u(num);
            int i15 = z24 ? 0 : 8;
            int i16 = z25 ? 0 : 8;
            int i17 = z26 ? 0 : 8;
            int i18 = z21 ? 0 : 8;
            int i19 = z19 ? 0 : 8;
            int i20 = z32 ? 0 : 8;
            int i21 = z33 ? 0 : 8;
            int i22 = z34 ? 0 : 8;
            int i23 = z20 ? 0 : 8;
            int i24 = z18 ? 0 : 8;
            int i25 = i19;
            boolean z49 = iU2 == 2;
            boolean z50 = iU2 == 4;
            boolean z51 = iU2 == 1;
            boolean z52 = iU2 == 12;
            boolean z53 = z49;
            boolean z54 = iU2 == 15;
            boolean z55 = iU2 == 18;
            boolean z56 = iU2 == 3;
            boolean z57 = iU2 == 5;
            boolean z58 = iU2 == 11;
            boolean z59 = iU2 == 17;
            z = z27;
            i4 = i25;
            z15 = z50;
            z16 = z51;
            z17 = z59;
            z14 = z54;
            i11 = i18;
            z6 = z23;
            i3 = i16;
            z2 = z30;
            i9 = i20;
            i10 = i21;
            z4 = z35;
            z9 = z53;
            z12 = z56;
            z10 = z57;
            z7 = z58;
            i12 = i22;
            z11 = z26;
            z5 = z22;
            z3 = z28;
            i7 = i24;
            i5 = i13;
            i8 = i15;
            i6 = i23;
            i2 = i14;
            z8 = z52;
            i = i17;
            z13 = z55;
        } else {
            j = j;
            j2 = 0;
            j3 = 18;
            z = false;
            i = 0;
            i2 = 0;
            z2 = false;
            z3 = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            i7 = 0;
            i8 = 0;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z15 = false;
            z16 = false;
            z17 = false;
        }
        long j5 = j & 21;
        int i26 = i5;
        if (j5 != j2) {
            if (gestureControlsViewModel != null) {
                mutableLiveData = gestureControlsViewModel.z;
                if (mutableLiveData.d() == null) {
                    mutableLiveData.i(Integer.valueOf(gestureControlsViewModel.g.b()));
                }
            } else {
                mutableLiveData = null;
            }
            x(0, mutableLiveData);
            iU = ViewDataBinding.u(mutableLiveData != null ? (Integer) mutableLiveData.d() : null);
        } else {
            iU = 0;
        }
        if ((j & j3) != j2) {
            CompoundButtonBindingAdapter.a(this.B, z3);
            CheckBox checkBox = this.B;
            checkBox.setOnClickListener(this.B0);
            checkBox.setClickable(z4);
            CompoundButtonBindingAdapter.a(this.C, z);
            CheckBox checkBox2 = this.C;
            checkBox2.setOnClickListener(this.D0);
            checkBox2.setClickable(z6);
            CompoundButtonBindingAdapter.a(this.D, z2);
            CheckBox checkBox3 = this.D;
            checkBox3.setOnClickListener(this.z0);
            checkBox3.setClickable(z5);
            this.E.setVisibility(i3);
            this.F.setVisibility(i2);
            this.G.setVisibility(i8);
            this.H.setVisibility(i4);
            this.I.setVisibility(i6);
            this.J.setVisibility(i);
            this.K.setVisibility(i7);
            this.L.setVisibility(i26);
            this.M.setVisibility(i12);
            this.N.setVisibility(i11);
            this.O.setVisibility(i10);
            this.P.setVisibility(i9);
            CompoundButtonBindingAdapter.a(this.Q, z14);
            CompoundButtonBindingAdapter.a(this.R, z17);
            CompoundButtonBindingAdapter.a(this.S, z13);
            CompoundButtonBindingAdapter.a(this.T, z12);
            CompoundButtonBindingAdapter.a(this.U, z11);
            CompoundButtonBindingAdapter.a(this.V, z10);
            CompoundButtonBindingAdapter.a(this.W, z16);
            CompoundButtonBindingAdapter.a(this.X, z9);
            CompoundButtonBindingAdapter.a(this.Y, z15);
            CompoundButtonBindingAdapter.a(this.Z, z8);
            CompoundButtonBindingAdapter.a(this.a0, z7);
        }
        if ((j & 16) != j2) {
            this.E.setOnClickListener(this.t0);
            this.F.setOnClickListener(this.h0);
            this.G.setOnClickListener(this.A0);
            this.H.setOnClickListener(this.v0);
            this.I.setOnClickListener(this.u0);
            this.K.setOnClickListener(this.o0);
            this.L.setOnClickListener(this.n0);
            this.M.setOnClickListener(this.q0);
            this.N.setOnClickListener(this.p0);
            this.O.setOnClickListener(this.y0);
            this.P.setOnClickListener(this.i0);
            this.Q.setOnClickListener(this.x0);
            this.R.setOnClickListener(this.l0);
            this.S.setOnClickListener(this.j0);
            this.T.setOnClickListener(this.w0);
            this.V.setOnClickListener(this.m0);
            this.W.setOnClickListener(this.C0);
            this.X.setOnClickListener(this.r0);
            this.Y.setOnClickListener(this.s0);
            this.Z.setOnClickListener(this.E0);
            this.a0.setOnClickListener(this.k0);
        }
        if (j5 != j2) {
            this.b0.setText(iU);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.F0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.F0 = 16L;
        }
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
            this.F0 |= 1;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.DialogGestureSettingsBinding
    public final void z(GestureControlsViewModel gestureControlsViewModel) throws Throwable {
        this.e0 = gestureControlsViewModel;
        synchronized (this) {
            this.F0 |= 4;
        }
        c(7);
        t();
    }
}
