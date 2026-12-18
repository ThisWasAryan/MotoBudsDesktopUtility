package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryController;
import androidx.os.SavedStateRegistryOwner;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class FragmentViewLifecycleOwner implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {
    public final Fragment f;
    public final ViewModelStore g;
    public final b h;
    public ViewModelProvider.Factory i;
    public LifecycleRegistry j = null;
    public SavedStateRegistryController k = null;

    public FragmentViewLifecycleOwner(Fragment fragment, ViewModelStore viewModelStore, b bVar) {
        this.f = fragment;
        this.g = viewModelStore;
        this.h = bVar;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: a */
    public final LifecycleRegistry getF() {
        d();
        return this.j;
    }

    public final void c(Lifecycle.Event event) {
        this.j.f(event);
    }

    public final void d() {
        if (this.j == null) {
            this.j = new LifecycleRegistry(this);
            SavedStateRegistryController savedStateRegistryControllerA = SavedStateRegistryController.Companion.a(this);
            this.k = savedStateRegistryControllerA;
            savedStateRegistryControllerA.a.a();
            this.h.run();
        }
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory i() {
        Application application;
        Fragment fragment = this.f;
        ViewModelProvider.Factory factoryI = fragment.i();
        if (!factoryI.equals(fragment.b0)) {
            this.i = factoryI;
            return factoryI;
        }
        if (this.i == null) {
            Context applicationContext = fragment.d0().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.i = new SavedStateViewModelFactory(application, fragment, fragment.l);
        }
        return this.i;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final CreationExtras j() {
        Application application;
        Fragment fragment = this.f;
        Context applicationContext = fragment.d0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(0);
        LinkedHashMap linkedHashMap = mutableCreationExtras.a;
        if (application != null) {
            linkedHashMap.put(ViewModelProvider.AndroidViewModelFactory.d, application);
        }
        linkedHashMap.put(SavedStateHandleSupport.a, fragment);
        linkedHashMap.put(SavedStateHandleSupport.b, this);
        Bundle bundle = fragment.l;
        if (bundle != null) {
            linkedHashMap.put(SavedStateHandleSupport.c, bundle);
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore n() {
        d();
        return this.g;
    }

    @Override // androidx.os.SavedStateRegistryOwner
    public final SavedStateRegistry p() {
        d();
        return this.k.b;
    }
}
