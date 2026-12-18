package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentFindMyEarbudsBindingImpl extends FragmentFindMyEarbudsBinding {
    public static final SparseIntArray P;
    public final AppCompatTextView N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.active_device, 8);
        sparseIntArray.put(R.id.buds_left, 9);
        sparseIntArray.put(R.id.buds_right, 10);
        sparseIntArray.put(R.id.content_layout, 11);
        sparseIntArray.put(R.id.left_bud_base, 12);
        sparseIntArray.put(R.id.left_bud_icon, 13);
        sparseIntArray.put(R.id.appCompatTextView, 14);
        sparseIntArray.put(R.id.right_bud_base, 15);
        sparseIntArray.put(R.id.right_bud_icon, 16);
        sparseIntArray.put(R.id.find_info, 17);
        sparseIntArray.put(R.id.find_icon, 18);
        sparseIntArray.put(R.id.find_text, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentFindMyEarbudsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 20, null, P);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrP[5];
        super(dataBindingComponent, view, appCompatTextView, appCompatTextView2, (MotoBudsImageView) objArrP[6], (ImageView) objArrP[12], (ImageView) objArrP[13], (LinearLayoutCompat) objArrP[2], (MotoBudsImageView) objArrP[7], (ImageView) objArrP[15], (ImageView) objArrP[16], (LinearLayoutCompat) objArrP[4]);
        this.O = -1L;
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.E.setTag(null);
        ((NestedScrollView) objArrP[0]).setTag(null);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrP[1];
        this.N = appCompatTextView3;
        appCompatTextView3.setTag(null);
        this.F.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding
    public final void A(Boolean bool) throws Throwable {
        this.K = bool;
        synchronized (this) {
            this.O |= 256;
        }
        c(18);
        t();
    }

    @Override // com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding
    public final void B(Boolean bool) throws Throwable {
        this.L = bool;
        synchronized (this) {
            this.O |= 32;
        }
        c(21);
        t();
    }

    @Override // com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding
    public final void C(Boolean bool) throws Throwable {
        this.M = bool;
        synchronized (this) {
            this.O |= 64;
        }
        c(23);
        t();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a A[PHI: r2
  0x010a: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:70:0x00f2, B:77:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0128 A[PHI: r2
  0x0128: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:82:0x010f, B:89:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        long j2;
        Integer num;
        Integer num2;
        String str;
        String str2;
        String str3;
        boolean zV;
        int i;
        int i2;
        Integer num3;
        String str4;
        ObservableField observableField;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            j = this.O;
            this.O = 0L;
        }
        Boolean bool = this.L;
        Boolean bool2 = this.M;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.J;
        Boolean bool3 = this.K;
        if ((671 & j) != 0) {
            if ((j & 641) == 0) {
                num3 = null;
            } else {
                MutableLiveData mutableLiveData2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.H : null;
                x(0, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    num3 = (Integer) mutableLiveData2.d();
                } else {
                    num3 = null;
                }
            }
            if ((j & 642) == 0) {
                num = null;
            } else {
                MutableLiveData mutableLiveData3 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.G : null;
                x(1, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    num = (Integer) mutableLiveData3.d();
                } else {
                    num = null;
                }
            }
            if ((j & 644) != 0) {
                ObservableField observableField2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.n1 : null;
                j2 = 656;
                y(2, observableField2);
                str4 = observableField2 != null ? (String) observableField2.g : null;
                if ((j & 648) == 0) {
                    str3 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData = budsDetailedInfoViewModel.u;
                    } else {
                        mutableLiveData = null;
                    }
                    x(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        str3 = (String) mutableLiveData.d();
                    } else {
                        str3 = null;
                    }
                }
                if ((j & j2) == 0) {
                    Integer num4 = num3;
                    str2 = str4;
                    num2 = num4;
                    str = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        observableField = budsDetailedInfoViewModel.p1;
                    } else {
                        observableField = null;
                    }
                    y(4, observableField);
                    if (observableField != null) {
                        str = (String) observableField.g;
                        Integer num5 = num3;
                        str2 = str4;
                        num2 = num5;
                    } else {
                        Integer num6 = num3;
                        str2 = str4;
                        num2 = num6;
                        str = null;
                    }
                }
            } else {
                j2 = 656;
            }
            if ((j & 648) == 0) {
                str3 = null;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData = budsDetailedInfoViewModel.u;
                } else {
                    mutableLiveData = null;
                }
                x(3, mutableLiveData);
                if (mutableLiveData != null) {
                    str3 = (String) mutableLiveData.d();
                } else {
                    str3 = null;
                }
            }
            if ((j & j2) == 0) {
                Integer num7 = num3;
                str2 = str4;
                num2 = num7;
                str = null;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    observableField = budsDetailedInfoViewModel.p1;
                } else {
                    observableField = null;
                }
                y(4, observableField);
                if (observableField != null) {
                    str = (String) observableField.g;
                    Integer num8 = num3;
                    str2 = str4;
                    num2 = num8;
                } else {
                    Integer num9 = num3;
                    str2 = str4;
                    num2 = num9;
                    str = null;
                }
            }
        } else {
            j2 = 656;
            num = null;
            num2 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j & 864) != 0) {
            zV = ViewDataBinding.v(bool3);
            if ((j & 800) != 0) {
                j = zV ? j | 2048 : j | 1024;
            }
            if ((j & 832) != 0) {
                j = zV ? j | 131072 : j | 65536;
            }
        } else {
            zV = false;
        }
        long j3 = j & 2048;
        if (j3 != 0) {
            boolean zV2 = ViewDataBinding.v(bool);
            if (j3 != 0) {
                j |= zV2 ? 8192L : 4096L;
            }
            if (zV2) {
                i = 0;
            } else {
                i = 8;
            }
        } else {
            i = 0;
        }
        long j4 = j & 131072;
        if (j4 != 0) {
            boolean zV3 = ViewDataBinding.v(bool2);
            if (j4 != 0) {
                j |= zV3 ? 32768L : 16384L;
            }
            if (zV3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j5 = j & 800;
        if (j5 == 0) {
            i = 0;
        } else if (!zV) {
            i = 8;
        }
        long j6 = j & 832;
        if (j6 == 0) {
            i2 = 0;
        } else if (!zV) {
            i2 = 8;
        }
        if ((j & 642) != 0) {
            Utils.E(this.z, num);
        }
        if ((j & 641) != 0) {
            Utils.E(this.A, num2);
        }
        if ((j & j2) != 0) {
            this.B.setColorId(str);
            this.F.setColorId(str);
        }
        if ((j & 644) != 0) {
            this.B.setModelId(str2);
            this.F.setModelId(str2);
        }
        if (j5 != 0) {
            this.E.setVisibility(i);
        }
        if ((j & 648) != 0) {
            TextViewBindingAdapter.a(this.N, str3);
        }
        if (j6 != 0) {
            this.I.setVisibility(i2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.O = 512L;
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
                this.O |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 8;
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
            this.O |= 16;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.J = budsDetailedInfoViewModel;
        synchronized (this) {
            this.O |= 128;
        }
        c(5);
        t();
    }
}
