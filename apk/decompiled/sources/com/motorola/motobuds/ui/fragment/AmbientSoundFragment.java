package com.motorola.motobuds.ui.fragment;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/AmbientSoundFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseComposeFragment;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AmbientSoundFragment extends Hilt_AmbientSoundFragment {
    public boolean r0;
    public MotoBudsPreferencesManager t0;
    public final ViewModelLazy q0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.AmbientSoundFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.AmbientSoundFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.AmbientSoundFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ParcelableSnapshotMutableState s0 = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    public final AmbientSoundFragment$mConnection$1 u0 = new ServiceConnection() { // from class: com.motorola.motobuds.ui.fragment.AmbientSoundFragment$mConnection$1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            componentName.getClass();
            iBinder.getClass();
            AmbientSoundService ambientSoundService = (AmbientSoundService) ((AmbientSoundService.LocalBinder) iBinder).k.get();
            if (ambientSoundService != null) {
                AmbientSoundFragment ambientSoundFragment = this.a;
                ambientSoundFragment.s0.setValue(ambientSoundService);
                ambientSoundFragment.r0 = true;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            componentName.getClass();
            AmbientSoundFragment ambientSoundFragment = this.a;
            ambientSoundFragment.s0.setValue(null);
            ambientSoundFragment.r0 = false;
        }
    };

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(d0(), R.style.Theme_MotoBuds_Compose);
        d0().bindService(new Intent(d0(), (Class<?>) AmbientSoundService.class), this.u0, 1);
        ComposeView composeView = new ComposeView(contextThemeWrapper);
        composeView.setContent(new ComposableLambdaImpl(2013206713, new u(composeView, 0, this), true));
        return composeView;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        if (this.r0) {
            d0().unbindService(this.u0);
            this.r0 = false;
            this.s0.setValue(null);
        }
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = ((BudsDetailedInfoViewModel) this.q0.getValue()).B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "AmbientSound");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.ambient_sound_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        o0().t(false);
    }
}
