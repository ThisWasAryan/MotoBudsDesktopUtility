package com.motorola.motobuds.ui.activity;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.internal.GeneratedComponentManagerHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_AboutSliceActivity extends AppCompatActivity implements GeneratedComponentManagerHolder {
    public SavedStateHandleHolder G;
    public volatile ActivityComponentManager H;
    public final Object I = new Object();
    public boolean J = false;

    public Hilt_AboutSliceActivity() {
        final AboutSliceActivity aboutSliceActivity = (AboutSliceActivity) this;
        v(new OnContextAvailableListener() { // from class: com.motorola.motobuds.ui.activity.Hilt_AboutSliceActivity.1
            @Override // androidx.activity.contextaware.OnContextAvailableListener
            public final void a(ComponentActivity componentActivity) {
                AboutSliceActivity aboutSliceActivity2 = aboutSliceActivity;
                if (aboutSliceActivity2.J) {
                    return;
                }
                aboutSliceActivity2.J = true;
                ((AboutSliceActivity_GeneratedInjector) aboutSliceActivity2.d()).b(aboutSliceActivity2);
            }
        });
    }

    public final ActivityComponentManager E() {
        if (this.H == null) {
            synchronized (this.I) {
                try {
                    if (this.H == null) {
                        this.H = new ActivityComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.H;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        return E().d();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.a(this, super.i());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SavedStateHandleHolder savedStateHandleHolderB = E().b();
        this.G = savedStateHandleHolderB;
        if (savedStateHandleHolderB.a()) {
            this.G.b((MutableCreationExtras) j());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.G;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.a = null;
        }
    }
}
