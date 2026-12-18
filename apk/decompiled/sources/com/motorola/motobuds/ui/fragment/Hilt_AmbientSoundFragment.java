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
public abstract class Hilt_AmbientSoundFragment extends BaseComposeFragment implements GeneratedComponentManagerHolder {
    public ViewComponentManager.FragmentContextWrapper l0;
    public volatile FragmentComponentManager n0;
    public boolean m0 = false;
    public final Object o0 = new Object();
    public boolean p0 = false;

    @Override // androidx.fragment.app.Fragment
    public final void I(Activity activity) {
        this.M = true;
        ViewComponentManager.FragmentContextWrapper fragmentContextWrapper = this.l0;
        Preconditions.a(fragmentContextWrapper == null || FragmentComponentManager.b(fragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        t0();
        if (this.p0) {
            return;
        }
        this.p0 = true;
        ((AmbientSoundFragment_GeneratedInjector) d()).r((AmbientSoundFragment) this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(Context context) {
        super.J(context);
        t0();
        if (this.p0) {
            return;
        }
        this.p0 = true;
        ((AmbientSoundFragment_GeneratedInjector) d()).r((AmbientSoundFragment) this);
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater P(Bundle bundle) {
        LayoutInflater layoutInflaterP = super.P(bundle);
        return layoutInflaterP.cloneInContext(new ViewComponentManager.FragmentContextWrapper(layoutInflaterP, this));
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.n0 == null) {
            synchronized (this.o0) {
                try {
                    if (this.n0 == null) {
                        this.n0 = new FragmentComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.n0.d();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.b(this, super.i());
    }

    @Override // androidx.fragment.app.Fragment
    public final Context s() {
        if (super.s() == null && !this.m0) {
            return null;
        }
        t0();
        return this.l0;
    }

    public final void t0() {
        if (this.l0 == null) {
            this.l0 = new ViewComponentManager.FragmentContextWrapper(super.s(), this);
            this.m0 = FragmentGetContextFix.a(super.s());
        }
    }
}
