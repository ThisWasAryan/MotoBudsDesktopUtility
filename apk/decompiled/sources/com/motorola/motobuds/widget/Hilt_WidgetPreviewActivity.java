package com.motorola.motobuds.widget;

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
public abstract class Hilt_WidgetPreviewActivity extends ComponentActivity implements GeneratedComponentManagerHolder {
    public volatile ActivityComponentManager A;
    public final Object B = new Object();
    public boolean C = false;
    public SavedStateHandleHolder z;

    public Hilt_WidgetPreviewActivity() {
        final WidgetPreviewActivity widgetPreviewActivity = (WidgetPreviewActivity) this;
        v(new OnContextAvailableListener() { // from class: com.motorola.motobuds.widget.Hilt_WidgetPreviewActivity.1
            @Override // androidx.activity.contextaware.OnContextAvailableListener
            public final void a(ComponentActivity componentActivity) {
                WidgetPreviewActivity widgetPreviewActivity2 = widgetPreviewActivity;
                if (widgetPreviewActivity2.C) {
                    return;
                }
                widgetPreviewActivity2.C = true;
                ((WidgetPreviewActivity_GeneratedInjector) widgetPreviewActivity2.d()).d(widgetPreviewActivity2);
            }
        });
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        return y().d();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        return DefaultViewModelFactories.a(this, super.i());
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SavedStateHandleHolder savedStateHandleHolderB = y().b();
        this.z = savedStateHandleHolderB;
        if (savedStateHandleHolderB.a()) {
            this.z.b((MutableCreationExtras) j());
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.z;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.a = null;
        }
    }

    public final ActivityComponentManager y() {
        if (this.A == null) {
            synchronized (this.B) {
                try {
                    if (this.A == null) {
                        this.A = new ActivityComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.A;
    }
}
