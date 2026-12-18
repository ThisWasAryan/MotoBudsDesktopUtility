package com.motorola.motobuds.ui.activity;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.databinding.ActivityAboutBinding;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/ui/activity/AboutSliceActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AboutSliceActivity extends Hilt_AboutSliceActivity {
    public ActivityAboutBinding K;
    public final ViewModelLazy L = new ViewModelLazy(Reflection.a(AboutActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.AboutSliceActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.AboutSliceActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.AboutSliceActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public MotoBudsPreferencesManager M;

    @Override // com.motorola.motobuds.ui.activity.Hilt_AboutSliceActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_about);
        viewDataBindingC.getClass();
        ActivityAboutBinding activityAboutBinding = (ActivityAboutBinding) viewDataBindingC;
        this.K = activityAboutBinding;
        ViewModelLazy viewModelLazy = this.L;
        activityAboutBinding.z((AboutActivityViewModel) viewModelLazy.getValue());
        ActivityAboutBinding activityAboutBinding2 = this.K;
        if (activityAboutBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityAboutBinding2.w(this);
        getWindow().setStatusBarColor(getColor(R.color.black));
        ActivityAboutBinding activityAboutBinding3 = this.K;
        if (activityAboutBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        D(activityAboutBinding3.E);
        ActionBar actionBarB = B();
        if (actionBarB != null) {
            actionBarB.q(true);
        }
        ActivityAboutBinding activityAboutBinding4 = this.K;
        if (activityAboutBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityAboutBinding4.G.setExpanded(false);
        ActionBar actionBarB2 = B();
        if (actionBarB2 != null) {
            actionBarB2.t();
        }
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.M;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String strD = motoBudsPreferencesManager.d();
        if (strD == null || StringsKt.B(strD)) {
            ActivityAboutBinding activityAboutBinding5 = this.K;
            if (activityAboutBinding5 != null) {
                activityAboutBinding5.z.setVisibility(8);
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        ((AboutActivityViewModel) viewModelLazy.getValue()).o(strD);
        ActivityAboutBinding activityAboutBinding6 = this.K;
        if (activityAboutBinding6 != null) {
            activityAboutBinding6.z.setVisibility(0);
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
