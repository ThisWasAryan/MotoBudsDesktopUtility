package com.motorola.motobuds.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_DangerDetectionFragment<T> extends BaseFragment<T> implements GeneratedComponentManagerHolder {
    public ViewComponentManager.FragmentContextWrapper m0;
    public volatile FragmentComponentManager o0;
    public boolean n0 = false;
    public final Object p0 = new Object();
    public boolean q0 = false;

    @Override // androidx.fragment.app.Fragment
    public final void I(Activity activity) {
        this.M = true;
        ViewComponentManager.FragmentContextWrapper fragmentContextWrapper = this.m0;
        Preconditions.a(fragmentContextWrapper == null || FragmentComponentManager.b(fragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        t0();
        if (this.q0) {
            return;
        }
        this.q0 = true;
        DangerDetectionFragment_GeneratedInjector dangerDetectionFragment_GeneratedInjector = (DangerDetectionFragment_GeneratedInjector) d();
        dangerDetectionFragment_GeneratedInjector.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(Context context) {
        super.J(context);
        t0();
        if (this.q0) {
            return;
        }
        this.q0 = true;
        DangerDetectionFragment_GeneratedInjector dangerDetectionFragment_GeneratedInjector = (DangerDetectionFragment_GeneratedInjector) d();
        dangerDetectionFragment_GeneratedInjector.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater P(Bundle bundle) {
        LayoutInflater layoutInflaterP = super.P(bundle);
        return layoutInflaterP.cloneInContext(new ViewComponentManager.FragmentContextWrapper(layoutInflaterP, this));
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.o0 == null) {
            synchronized (this.p0) {
                try {
                    if (this.o0 == null) {
                        this.o0 = new FragmentComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.o0.d();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.b(this, super.i());
    }

    @Override // androidx.fragment.app.Fragment
    public final Context s() {
        if (super.s() == null && !this.n0) {
            return null;
        }
        t0();
        return this.m0;
    }

    public final void t0() {
        if (this.m0 == null) {
            this.m0 = new ViewComponentManager.FragmentContextWrapper(super.s(), this);
            this.n0 = FragmentGetContextFix.a(super.s());
        }
    }
}
