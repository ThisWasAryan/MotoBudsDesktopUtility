package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.GeqView;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel$_equalizerGainsLiveData$1;
import com.motorola.motobuds.viewmodel.EqualizerViewModel$_graphicEqualizerPreset$1;
import com.motorola.motobuds.viewmodel.EqualizerViewModel$internalInteractionListener$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentEqualizerBindingImpl extends FragmentEqualizerBinding {
    public static final ViewDataBinding.IncludedLayouts E;
    public static final SparseIntArray F;
    public final InverseBindingListener C;
    public long D;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        E = includedLayouts;
        includedLayouts.a(1, new String[]{"moto_equalizer_presets"}, new int[]{3}, new int[]{R.layout.moto_equalizer_presets});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.nestedScrollView, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentEqualizerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 5, E, F);
        MotoEqualizerPresetsBinding motoEqualizerPresetsBinding = (MotoEqualizerPresetsBinding) objArrP[3];
        GeqView geqView = (GeqView) objArrP[2];
        super(dataBindingComponent, view, motoEqualizerPresetsBinding, geqView);
        this.C = new InverseBindingListener() { // from class: com.motorola.motobuds.databinding.FragmentEqualizerBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public final void a() {
                EqualizerViewModel$_equalizerGainsLiveData$1 equalizerViewModel$_equalizerGainsLiveData$1;
                FragmentEqualizerBindingImpl fragmentEqualizerBindingImpl = FragmentEqualizerBindingImpl.this;
                GeqView geqView2 = fragmentEqualizerBindingImpl.A;
                geqView2.getClass();
                Float[] values = geqView2.getValues();
                EqualizerViewModel equalizerViewModel = fragmentEqualizerBindingImpl.B;
                if (equalizerViewModel == null || (equalizerViewModel$_equalizerGainsLiveData$1 = equalizerViewModel.w) == null) {
                    return;
                }
                equalizerViewModel$_equalizerGainsLiveData$1.k(values);
            }
        };
        this.D = -1L;
        MotoEqualizerPresetsBinding motoEqualizerPresetsBinding2 = this.z;
        if (motoEqualizerPresetsBinding2 != null) {
            motoEqualizerPresetsBinding2.p = this;
        }
        this.A.setTag(null);
        ((FrameLayout) objArrP[0]).setTag(null);
        ((ConstraintLayout) objArrP[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        long j2;
        Float[] fArr;
        synchronized (this) {
            j = this.D;
            j2 = 0;
            this.D = 0L;
        }
        EqualizerViewModel equalizerViewModel = this.B;
        int iU = 0;
        EqualizerViewModel$internalInteractionListener$1 equalizerViewModel$internalInteractionListener$1 = null;
        if ((61 & j) != 0) {
            EqualizerViewModel$internalInteractionListener$1 equalizerViewModel$internalInteractionListener$2 = ((j & 52) == 0 || equalizerViewModel == null) ? null : equalizerViewModel.u;
            if ((j & 37) == 0) {
                fArr = null;
            } else {
                EqualizerViewModel$_equalizerGainsLiveData$1 equalizerViewModel$_equalizerGainsLiveData$1 = equalizerViewModel != null ? equalizerViewModel.w : null;
                x(0, equalizerViewModel$_equalizerGainsLiveData$1);
                if (equalizerViewModel$_equalizerGainsLiveData$1 != null) {
                    fArr = (Float[]) equalizerViewModel$_equalizerGainsLiveData$1.d();
                } else {
                    fArr = null;
                }
            }
            if ((j & 44) != 0) {
                EqualizerViewModel$_graphicEqualizerPreset$1 equalizerViewModel$_graphicEqualizerPreset$1 = equalizerViewModel != null ? equalizerViewModel.v : null;
                x(3, equalizerViewModel$_graphicEqualizerPreset$1);
                iU = ViewDataBinding.u(equalizerViewModel$_graphicEqualizerPreset$1 != null ? (Integer) equalizerViewModel$_graphicEqualizerPreset$1.d() : null);
            }
            equalizerViewModel$internalInteractionListener$1 = equalizerViewModel$internalInteractionListener$2;
        } else {
            j2 = 0;
            fArr = null;
        }
        if ((36 & j) != j2) {
            this.z.z(equalizerViewModel);
        }
        if ((j & 52) != j2) {
            GeqView geqView = this.A;
            geqView.getClass();
            equalizerViewModel$internalInteractionListener$1.getClass();
            geqView.setInteractionListener(equalizerViewModel$internalInteractionListener$1);
        }
        if ((j & 44) != j2) {
            this.A.setPreset(iU);
        }
        if ((j & 37) != j2) {
            GeqView geqView2 = this.A;
            geqView2.getClass();
            geqView2.r(fArr, !geqView2.isPressed());
        }
        if ((j & 32) != j2) {
            GeqView geqView3 = this.A;
            final InverseBindingListener inverseBindingListener = this.C;
            geqView3.getClass();
            inverseBindingListener.getClass();
            geqView3.setValuesChangedListener(new GeqView.ValuesChangedListener() { // from class: com.motorola.motobuds.binding.GeqViewDataBindingKt$setListener$1$1
                @Override // com.motorola.motobuds.layouts.GeqView.ValuesChangedListener
                public final void a() {
                    inverseBindingListener.a();
                }
            });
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
            this.D = 32L;
        }
        this.z.n();
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 == 0) {
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 != 17) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.z.w(lifecycleOwner);
    }

    @Override // com.motorola.motobuds.databinding.FragmentEqualizerBinding
    public final void z(EqualizerViewModel equalizerViewModel) throws Throwable {
        y(2, equalizerViewModel);
        this.B = equalizerViewModel;
        synchronized (this) {
            this.D |= 4;
        }
        c(13);
        t();
    }
}
