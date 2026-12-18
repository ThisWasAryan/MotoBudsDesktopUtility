package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.navigation.NavArgsLazy;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.FragmentGestureMenuBinding;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import defpackage.e2;
import defpackage.h9;
import defpackage.r;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureMenuFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentGestureMenuBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureMenuFragment extends BaseFragment<FragmentGestureMenuBinding> {
    public final NavArgsLazy m0 = new NavArgsLazy(Reflection.a(GestureMenuFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.GestureMenuFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            GestureMenuFragment gestureMenuFragment = this.f;
            Bundle bundle = gestureMenuFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(gestureMenuFragment, " has null arguments", "Fragment ");
            return null;
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_gesture_menu, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.gestures_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureMenuBinding) viewDataBinding).w(A());
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        View view = ((FragmentGestureMenuBinding) viewDataBinding2).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        view.post(new r(12, this));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureMenuBinding) viewDataBinding).A.setOnClickListener(new e2(10, this));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentGestureMenuBinding) viewDataBinding2).z.setOnClickListener(new g(2, this));
    }
}
