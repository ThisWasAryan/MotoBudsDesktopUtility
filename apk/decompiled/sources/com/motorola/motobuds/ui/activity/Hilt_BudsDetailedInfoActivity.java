package com.motorola.motobuds.ui.activity;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.internal.GeneratedComponentManagerHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_BudsDetailedInfoActivity extends BaseActivity implements GeneratedComponentManagerHolder {
    public SavedStateHandleHolder O;
    public volatile ActivityComponentManager P;
    public final Object Q = new Object();
    public boolean R = false;

    public Hilt_BudsDetailedInfoActivity() {
        final BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this;
        v(new OnContextAvailableListener() { // from class: com.motorola.motobuds.ui.activity.Hilt_BudsDetailedInfoActivity.1
            @Override // androidx.activity.contextaware.OnContextAvailableListener
            public final void a(ComponentActivity componentActivity) {
                BudsDetailedInfoActivity budsDetailedInfoActivity2 = budsDetailedInfoActivity;
                if (budsDetailedInfoActivity2.R) {
                    return;
                }
                budsDetailedInfoActivity2.R = true;
                ((BudsDetailedInfoActivity_GeneratedInjector) budsDetailedInfoActivity2.d()).k(budsDetailedInfoActivity2);
            }
        });
    }

    public final ActivityComponentManager L() {
        if (this.P == null) {
            synchronized (this.Q) {
                try {
                    if (this.P == null) {
                        this.P = new ActivityComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.P;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        return L().d();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.a(this, super.i());
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SavedStateHandleHolder savedStateHandleHolderB = L().b();
        this.O = savedStateHandleHolderB;
        if (savedStateHandleHolderB.a()) {
            this.O.b((MutableCreationExtras) j());
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.O;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.a = null;
        }
    }
}
