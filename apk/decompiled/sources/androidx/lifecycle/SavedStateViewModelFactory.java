package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.lifecycle.viewmodel.internal.JvmViewModelProviders;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import defpackage.j;
import defpackage.y5;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/SavedStateViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$OnRequeryFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
    public final Application a;
    public final ViewModelProvider.AndroidViewModelFactory b;
    public final Bundle c;
    public final Lifecycle d;
    public final SavedStateRegistry e;

    public SavedStateViewModelFactory(Application application, SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle) {
        ViewModelProvider.AndroidViewModelFactory androidViewModelFactory;
        this.e = savedStateRegistryOwner.p();
        this.d = savedStateRegistryOwner.getK();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (ViewModelProvider.AndroidViewModelFactory.c == null) {
                ViewModelProvider.AndroidViewModelFactory.c = new ViewModelProvider.AndroidViewModelFactory(application);
            }
            androidViewModelFactory = ViewModelProvider.AndroidViewModelFactory.c;
            androidViewModelFactory.getClass();
        } else {
            androidViewModelFactory = new ViewModelProvider.AndroidViewModelFactory(null);
        }
        this.b = androidViewModelFactory;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(cls, canonicalName);
        }
        j.x("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel b(Class cls, MutableCreationExtras mutableCreationExtras) {
        LinkedHashMap linkedHashMap = mutableCreationExtras.a;
        String str = (String) linkedHashMap.get(ViewModelProvider.b);
        if (str == null) {
            j.m("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(SavedStateHandleSupport.a) == null || linkedHashMap.get(SavedStateHandleSupport.b) == null) {
            if (this.d != null) {
                return e(cls, str);
            }
            j.m("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(ViewModelProvider.AndroidViewModelFactory.d);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactory_androidKt.a(cls, SavedStateViewModelFactory_androidKt.b) : SavedStateViewModelFactory_androidKt.a(cls, SavedStateViewModelFactory_androidKt.a);
        if (constructorA == null) {
            return this.b.b(cls, mutableCreationExtras);
        }
        return (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactory_androidKt.b(cls, constructorA, SavedStateHandleSupport.a(mutableCreationExtras)) : SavedStateViewModelFactory_androidKt.b(cls, constructorA, application, SavedStateHandleSupport.a(mutableCreationExtras));
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel c(ClassReference classReference, MutableCreationExtras mutableCreationExtras) {
        return b(JvmClassMappingKt.a(classReference), mutableCreationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    public final void d(ViewModel viewModel) {
        Lifecycle lifecycle = this.d;
        if (lifecycle != null) {
            SavedStateRegistry savedStateRegistry = this.e;
            savedStateRegistry.getClass();
            LegacySavedStateHandleController.a(viewModel, savedStateRegistry, lifecycle);
        }
    }

    public final ViewModel e(Class cls, String str) {
        Lifecycle lifecycle = this.d;
        if (lifecycle == null) {
            y5.s("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactory_androidKt.a(cls, SavedStateViewModelFactory_androidKt.b) : SavedStateViewModelFactory_androidKt.a(cls, SavedStateViewModelFactory_androidKt.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            if (ViewModelProvider.NewInstanceFactory.a == null) {
                ViewModelProvider.NewInstanceFactory.a = new ViewModelProvider.NewInstanceFactory();
            }
            ViewModelProvider.NewInstanceFactory.a.getClass();
            return JvmViewModelProviders.a(cls);
        }
        SavedStateRegistry savedStateRegistry = this.e;
        savedStateRegistry.getClass();
        SavedStateHandle savedStateHandleA = SavedStateHandle.Companion.a(savedStateRegistry.a(str), this.c);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, savedStateHandleA);
        savedStateHandleController.a(lifecycle, savedStateRegistry);
        LegacySavedStateHandleController.b(lifecycle, savedStateRegistry);
        ViewModel viewModelB = (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactory_androidKt.b(cls, constructorA, savedStateHandleA) : SavedStateViewModelFactory_androidKt.b(cls, constructorA, application, savedStateHandleA);
        viewModelB.k("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
        return viewModelB;
    }

    public SavedStateViewModelFactory() {
        this.b = new ViewModelProvider.AndroidViewModelFactory(null);
    }
}
