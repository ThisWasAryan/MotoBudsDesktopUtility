package com.motorola.motobuds.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_SupportedBudsBottomSheetFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {
    public ViewComponentManager.FragmentContextWrapper x0;
    public volatile FragmentComponentManager z0;
    public boolean y0 = false;
    public final Object A0 = new Object();
    public boolean B0 = false;

    @Override // androidx.fragment.app.Fragment
    public final void I(Activity activity) {
        this.M = true;
        ViewComponentManager.FragmentContextWrapper fragmentContextWrapper = this.x0;
        Preconditions.a(fragmentContextWrapper == null || FragmentComponentManager.b(fragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        t0();
        if (this.B0) {
            return;
        }
        this.B0 = true;
        SupportedBudsBottomSheetFragment_GeneratedInjector supportedBudsBottomSheetFragment_GeneratedInjector = (SupportedBudsBottomSheetFragment_GeneratedInjector) d();
        supportedBudsBottomSheetFragment_GeneratedInjector.getClass();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void J(Context context) {
        super.J(context);
        t0();
        if (this.B0) {
            return;
        }
        this.B0 = true;
        SupportedBudsBottomSheetFragment_GeneratedInjector supportedBudsBottomSheetFragment_GeneratedInjector = (SupportedBudsBottomSheetFragment_GeneratedInjector) d();
        supportedBudsBottomSheetFragment_GeneratedInjector.getClass();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final LayoutInflater P(Bundle bundle) {
        LayoutInflater layoutInflaterP = super.P(bundle);
        return layoutInflaterP.cloneInContext(new ViewComponentManager.FragmentContextWrapper(layoutInflaterP, this));
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.z0 == null) {
            synchronized (this.A0) {
                try {
                    if (this.z0 == null) {
                        this.z0 = new FragmentComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.z0.d();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.b(this, super.i());
    }

    @Override // androidx.fragment.app.Fragment
    public final Context s() {
        if (super.s() == null && !this.y0) {
            return null;
        }
        t0();
        return this.x0;
    }

    public final void t0() {
        if (this.x0 == null) {
            this.x0 = new ViewComponentManager.FragmentContextWrapper(super.s(), this);
            this.y0 = FragmentGetContextFix.a(super.s());
        }
    }
}
