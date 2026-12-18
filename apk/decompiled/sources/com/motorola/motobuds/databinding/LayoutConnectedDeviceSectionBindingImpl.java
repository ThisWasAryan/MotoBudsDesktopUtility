package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutConnectedDeviceSectionBindingImpl extends LayoutConnectedDeviceSectionBinding {
    public static final SparseIntArray a0;
    public final CardView Q;
    public final View R;
    public final View S;
    public final LinearLayout T;
    public final View U;
    public final LinearLayout V;
    public final View W;
    public final View X;
    public final View Y;
    public long Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        a0 = sparseIntArray;
        sparseIntArray.put(R.id.tv_own_voice_desc, 22);
        sparseIntArray.put(R.id.sb_own_voice, 23);
        sparseIntArray.put(R.id.tv_own_voice_value, 24);
        sparseIntArray.put(R.id.crystalTalkDivider, 25);
        sparseIntArray.put(R.id.case_recoding_value, 26);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LayoutConnectedDeviceSectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 27, null, a0);
        CustomPreference customPreference = (CustomPreference) objArrP[4];
        RelativeLayout relativeLayout = (RelativeLayout) objArrP[3];
        CustomPreference customPreference2 = (CustomPreference) objArrP[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP[5];
        LinearLayout linearLayout = (LinearLayout) objArrP[19];
        View view2 = (View) objArrP[25];
        LinearLayout linearLayout2 = (LinearLayout) objArrP[15];
        SeekBar seekBar = (SeekBar) objArrP[23];
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) objArrP[18];
        CustomSwitchPreference customSwitchPreference2 = (CustomSwitchPreference) objArrP[14];
        CustomSwitchPreference customSwitchPreference3 = (CustomSwitchPreference) objArrP[17];
        CustomSwitchPreference customSwitchPreference4 = (CustomSwitchPreference) objArrP[11];
        CustomSwitchPreference customSwitchPreference5 = (CustomSwitchPreference) objArrP[9];
        super(dataBindingComponent, view, customPreference, relativeLayout, customPreference2, appCompatImageView, linearLayout, view2, linearLayout2, seekBar, customSwitchPreference, customSwitchPreference2, customSwitchPreference3, customSwitchPreference4, customSwitchPreference5, (TextView) objArrP[24], (CustomPreference) objArrP[21]);
        this.Z = -1L;
        this.z.setTag((String) null);
        this.A.setTag(null);
        this.B.setTag((String) null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        ((LinearLayout) objArrP[0]).setTag(null);
        CardView cardView = (CardView) objArrP[1];
        this.Q = cardView;
        cardView.setTag(null);
        View view3 = (View) objArrP[10];
        this.R = view3;
        view3.setTag(null);
        View view4 = (View) objArrP[12];
        this.S = view4;
        view4.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrP[13];
        this.T = linearLayout3;
        linearLayout3.setTag(null);
        View view5 = (View) objArrP[16];
        this.U = view5;
        view5.setTag(null);
        LinearLayout linearLayout4 = (LinearLayout) objArrP[2];
        this.V = linearLayout4;
        linearLayout4.setTag(null);
        View view6 = (View) objArrP[20];
        this.W = view6;
        view6.setTag(null);
        View view7 = (View) objArrP[6];
        this.X = view7;
        view7.setTag(null);
        View view8 = (View) objArrP[8];
        this.Y = view8;
        view8.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.N.setTag((String) null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // com.motorola.motobuds.databinding.LayoutConnectedDeviceSectionBinding
    public final void A(Boolean bool) throws Throwable {
        this.O = bool;
        synchronized (this) {
            this.Z |= 32;
        }
        c(24);
        t();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:104:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0166  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0172  */
    /* JADX WARN: Code duplicated, block: B:114:0x0175 A[PHI: r2
  0x0175: PHI (r2v12 long) = (r2v11 long), (r2v32 long) binds: [B:97:0x0146, B:111:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0183  */
    /* JADX WARN: Code duplicated, block: B:123:0x018c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0193  */
    /* JADX WARN: Code duplicated, block: B:127:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x019d  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x01dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x0137  */
    /* JADX WARN: Code duplicated, block: B:94:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141 A[PHI: r2
  0x0141: PHI (r2v10 long) = (r2v9 long), (r2v34 long) binds: [B:78:0x0112, B:92:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x014a  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        float f;
        boolean zV;
        long j2;
        long j3;
        int i;
        int i2;
        int i3;
        boolean zI;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iU;
        long j4;
        long j5;
        int i11;
        long j6;
        long j7;
        MediatorLiveData mediatorLiveData;
        long j8;
        boolean zV2;
        int i12;
        long j9;
        MutableLiveData mutableLiveData;
        long j10;
        Boolean bool;
        boolean zV3;
        long j11;
        int i13;
        long j12;
        MutableLiveData mutableLiveData2;
        Boolean bool2;
        boolean zV4;
        long j13;
        MediatorLiveData mediatorLiveData2;
        Boolean bool3;
        boolean zV5;
        long j14;
        boolean zI2;
        boolean zI3;
        boolean zI4;
        boolean zI5;
        MutableLiveData mutableLiveData3;
        synchronized (this) {
            j = this.Z;
            this.Z = 0L;
        }
        Boolean bool4 = this.O;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.P;
        long j15 = 160;
        long j16 = j & 160;
        if (j16 != 0) {
            zV = ViewDataBinding.v(bool4);
            if (j16 != 0) {
                j |= zV ? 33554432L : 16777216L;
            }
            f = zV ? 1.0f : 0.42f;
        } else {
            f = 0.0f;
            zV = false;
        }
        if ((223 & j) != 0) {
            long j17 = j & 193;
            if (j17 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData3 = budsDetailedInfoViewModel.u0;
                    zI = budsDetailedInfoViewModel.I(BudsFeature.CASE_RECORDING);
                } else {
                    zI = false;
                    mutableLiveData3 = null;
                }
                x(0, mutableLiveData3);
                if (j17 != 0) {
                    j = zI ? j | 134217728 : j | 67108864;
                }
                iU = ViewDataBinding.u(mutableLiveData3 != null ? (Integer) mutableLiveData3.d() : null);
            } else {
                j15 = 160;
                iU = 0;
                zI = false;
            }
            long j18 = j & 192;
            if (j18 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    zI3 = budsDetailedInfoViewModel.I(BudsFeature.DUAL_CONNECTION);
                    zI2 = budsDetailedInfoViewModel.I(BudsFeature.AMBIENT_SOUND);
                    j2 = 208;
                    zI4 = budsDetailedInfoViewModel.I(BudsFeature.CRYSTAL_TALK);
                    zI5 = budsDetailedInfoViewModel.I(BudsFeature.CONVERSATION_AWARENESS);
                } else {
                    j2 = 208;
                    zI2 = false;
                    zI3 = false;
                    zI4 = false;
                    zI5 = false;
                }
                if (j18 != 0) {
                    j |= zI3 ? 2048L : 1024L;
                }
                if ((j & 192) != 0) {
                    j |= zI2 ? 536870912L : 268435456L;
                }
                if ((j & 192) != 0) {
                    j |= zI4 ? 512L : 256L;
                }
                if ((j & 192) != 0) {
                    j |= zI5 ? 2097152L : 1048576L;
                }
                i4 = zI3 ? 0 : 8;
                i5 = zI2 ? 0 : 8;
                i6 = zI4 ? 0 : 8;
                if (!zI5) {
                    i7 = 8;
                }
                j4 = j & 194;
                j3 = 200;
                if (j4 == 0) {
                    i8 = 0;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        mediatorLiveData2 = budsDetailedInfoViewModel.t1;
                    } else {
                        mediatorLiveData2 = null;
                    }
                    x(1, mediatorLiveData2);
                    if (mediatorLiveData2 != null) {
                        bool3 = (Boolean) mediatorLiveData2.d();
                    } else {
                        bool3 = null;
                    }
                    zV5 = ViewDataBinding.v(bool3);
                    if (j4 != 0) {
                        if (zV5) {
                            j14 = 131072;
                        } else {
                            j14 = 65536;
                        }
                        j |= j14;
                    }
                    if (zV5) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                }
                j5 = j & 196;
                if (j5 == 0) {
                    i11 = 0;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData2 = budsDetailedInfoViewModel.J0;
                    } else {
                        mutableLiveData2 = null;
                    }
                    x(2, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool2 = (Boolean) mutableLiveData2.d();
                    } else {
                        bool2 = null;
                    }
                    zV4 = ViewDataBinding.v(bool2);
                    if (j5 != 0) {
                        if (zV4) {
                            j13 = 8388608;
                        } else {
                            j13 = 4194304;
                        }
                        j |= j13;
                    }
                    if (zV4) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                }
                j6 = j & 200;
                if (j6 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData = budsDetailedInfoViewModel.y0;
                    } else {
                        mutableLiveData = null;
                    }
                    j10 = j;
                    x(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        bool = (Boolean) mutableLiveData.d();
                    } else {
                        bool = null;
                    }
                    zV3 = ViewDataBinding.v(bool);
                    if (j6 != 0) {
                        if (zV3) {
                            j12 = 524288;
                        } else {
                            j12 = 262144;
                        }
                        j11 = j10 | j12;
                    } else {
                        j11 = j10;
                    }
                    if (zV3) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    long j19 = j11;
                    i9 = i13;
                    j = j19;
                } else {
                    i9 = 0;
                }
                j7 = j & j2;
                if (j7 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mediatorLiveData = budsDetailedInfoViewModel.l1;
                    } else {
                        mediatorLiveData = null;
                    }
                    j8 = j;
                    x(4, mediatorLiveData);
                    zV2 = ViewDataBinding.v(mediatorLiveData != null ? (Boolean) mediatorLiveData.d() : null);
                    if (j7 != 0) {
                        if (zV2) {
                            j9 = 8192;
                        } else {
                            j9 = 4096;
                        }
                        j8 |= j9;
                    }
                    if (zV2) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    i3 = iU;
                    i2 = i11;
                    i = i12;
                    j = j8;
                } else {
                    i3 = iU;
                    i2 = i11;
                    i = 0;
                }
            } else {
                j2 = 208;
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            i7 = 0;
            j4 = j & 194;
            j3 = 200;
            if (j4 == 0) {
                i8 = 0;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    mediatorLiveData2 = budsDetailedInfoViewModel.t1;
                } else {
                    mediatorLiveData2 = null;
                }
                x(1, mediatorLiveData2);
                if (mediatorLiveData2 != null) {
                    bool3 = (Boolean) mediatorLiveData2.d();
                } else {
                    bool3 = null;
                }
                zV5 = ViewDataBinding.v(bool3);
                if (j4 != 0) {
                    if (zV5) {
                        j14 = 131072;
                    } else {
                        j14 = 65536;
                    }
                    j |= j14;
                }
                if (zV5) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
            }
            j5 = j & 196;
            if (j5 == 0) {
                i11 = 0;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData2 = budsDetailedInfoViewModel.J0;
                } else {
                    mutableLiveData2 = null;
                }
                x(2, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    bool2 = (Boolean) mutableLiveData2.d();
                } else {
                    bool2 = null;
                }
                zV4 = ViewDataBinding.v(bool2);
                if (j5 != 0) {
                    if (zV4) {
                        j13 = 8388608;
                    } else {
                        j13 = 4194304;
                    }
                    j |= j13;
                }
                if (zV4) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            }
            j6 = j & 200;
            if (j6 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData = budsDetailedInfoViewModel.y0;
                } else {
                    mutableLiveData = null;
                }
                j10 = j;
                x(3, mutableLiveData);
                if (mutableLiveData != null) {
                    bool = (Boolean) mutableLiveData.d();
                } else {
                    bool = null;
                }
                zV3 = ViewDataBinding.v(bool);
                if (j6 != 0) {
                    if (zV3) {
                        j12 = 524288;
                    } else {
                        j12 = 262144;
                    }
                    j11 = j10 | j12;
                } else {
                    j11 = j10;
                }
                if (zV3) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                long j110 = j11;
                i9 = i13;
                j = j110;
            } else {
                i9 = 0;
            }
            j7 = j & j2;
            if (j7 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mediatorLiveData = budsDetailedInfoViewModel.l1;
                } else {
                    mediatorLiveData = null;
                }
                j8 = j;
                x(4, mediatorLiveData);
                zV2 = ViewDataBinding.v(mediatorLiveData != null ? (Boolean) mediatorLiveData.d() : null);
                if (j7 != 0) {
                    if (zV2) {
                        j9 = 8192;
                    } else {
                        j9 = 4096;
                    }
                    j8 |= j9;
                }
                if (zV2) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                i3 = iU;
                i2 = i11;
                i = i12;
                j = j8;
            } else {
                i3 = iU;
                i2 = i11;
                i = 0;
            }
        } else {
            j15 = 160;
            j2 = 208;
            j3 = 200;
            i = 0;
            i2 = 0;
            i3 = 0;
            zI = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        boolean z = (j & 134217728) != 0 && i3 == 0;
        long j20 = j & 193;
        if (j20 != 0) {
            if (!zI) {
                z = false;
            }
            if (j20 != 0) {
                j |= z ? 32768L : 16384L;
            }
            i10 = z ? 0 : 8;
        } else {
            i10 = 0;
        }
        if ((j & j15) != 0) {
            this.z.setEnabled(zV);
            this.z.setClickable(zV);
            this.A.setEnabled(zV);
            this.A.setClickable(zV);
            this.B.setEnabled(zV);
            this.B.setClickable(zV);
            this.C.setEnabled(zV);
            this.D.setEnabled(zV);
            this.D.setClickable(zV);
            this.Q.setEnabled(zV);
            this.T.setEnabled(zV);
            this.V.setEnabled(zV);
            this.H.setEnabled(zV);
            this.H.setClickable(zV);
            this.I.setEnabled(zV);
            this.I.setClickable(zV);
            this.J.setEnabled(zV);
            this.J.setClickable(zV);
            this.K.setEnabled(zV);
            this.K.setClickable(zV);
            this.L.setEnabled(zV);
            this.L.setClickable(zV);
            this.N.setEnabled(zV);
            this.N.setClickable(zV);
            if (ViewDataBinding.t >= 11) {
                this.Q.setAlpha(f);
            }
        }
        if ((j & 192) != 0) {
            this.A.setVisibility(i5);
            this.R.setVisibility(i4);
            this.T.setVisibility(i7);
            this.U.setVisibility(i7);
            this.X.setVisibility(i5);
            this.J.setVisibility(i6);
            this.L.setVisibility(i4);
        }
        if ((j & 194) != 0) {
            this.B.setVisibility(i8);
            this.Y.setVisibility(i8);
        }
        if ((j & j3) != 0) {
            this.D.setVisibility(i9);
        }
        if ((j & 196) != 0) {
            this.F.setVisibility(i2);
        }
        if ((j & j2) != 0) {
            this.S.setVisibility(i);
            this.K.setVisibility(i);
        }
        if ((j & 193) != 0) {
            this.W.setVisibility(i10);
            this.H.setVisibility(i10);
            this.N.setVisibility(i3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.Z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.Z = 128L;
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
                this.Z |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.Z |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.Z |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.Z |= 8;
            }
            return true;
        }
        if (i != 4) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 16;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.LayoutConnectedDeviceSectionBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.P = budsDetailedInfoViewModel;
        synchronized (this) {
            this.Z |= 64;
        }
        c(5);
        t();
    }
}
