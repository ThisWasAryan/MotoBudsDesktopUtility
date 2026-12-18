package dagger.hilt.android.internal.lifecycle;

import android.os.Looper;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.lifecycle.viewmodel.internal.ViewModelImpl;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.lifecycle.RetainedLifecycle;
import dagger.internal.LazyClassKeyMap;
import defpackage.y5;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Provider;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class HiltViewModelFactory implements ViewModelProvider.Factory {
    public static final CreationExtras.Key d = new AnonymousClass1();
    public final LazyClassKeyMap a;
    public final ViewModelProvider.Factory b;
    public final ViewModelProvider.Factory c;

    /* JADX INFO: renamed from: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements CreationExtras.Key<Function1<Object, ViewModel>> {
    }

    /* JADX INFO: renamed from: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements ViewModelProvider.Factory {
        public final /* synthetic */ ViewModelComponentBuilder a;

        public AnonymousClass2(ViewModelComponentBuilder viewModelComponentBuilder) {
            this.a = viewModelComponentBuilder;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel b(Class cls, MutableCreationExtras mutableCreationExtras) {
            ViewModel viewModel;
            final RetainedLifecycleImpl retainedLifecycleImpl = new RetainedLifecycleImpl();
            ViewModelComponentBuilder viewModelComponentBuilder = this.a;
            viewModelComponentBuilder.b(SavedStateHandleSupport.a(mutableCreationExtras));
            viewModelComponentBuilder.a(retainedLifecycleImpl);
            ViewModelComponent viewModelComponentBuild = viewModelComponentBuilder.build();
            Provider provider = (Provider) ((ViewModelFactoriesEntryPoint) EntryPoints.a(viewModelComponentBuild, ViewModelFactoriesEntryPoint.class)).a().get(cls);
            Function1 function1 = (Function1) mutableCreationExtras.a.get(HiltViewModelFactory.d);
            Object obj = ((ViewModelFactoriesEntryPoint) EntryPoints.a(viewModelComponentBuild, ViewModelFactoriesEntryPoint.class)).b().get(cls);
            if (obj == null) {
                if (function1 != null) {
                    y5.g(cls.getName(), " does not have an assisted factory specified in @HiltViewModel.", "Found creation callback but class ");
                    return null;
                }
                if (provider == null) {
                    y5.g(cls.getName(), " to be available in the multi-binding of @HiltViewModelMap but none was found.", "Expected the @HiltViewModel-annotated class ");
                    return null;
                }
                viewModel = (ViewModel) provider.get();
            } else {
                if (provider != null) {
                    throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                }
                if (function1 == null) {
                    y5.g(cls.getName(), " using @AssistedInject but no creation callback was provided in CreationExtras.", "Found @HiltViewModel-annotated class ");
                    return null;
                }
                viewModel = (ViewModel) function1.i(obj);
            }
            Closeable closeable = new Closeable() { // from class: t7
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    if (ThreadUtil.a == null) {
                        ThreadUtil.a = Looper.getMainLooper().getThread();
                    }
                    if (Thread.currentThread() != ThreadUtil.a) {
                        j.m("Must be called on the Main thread.");
                        return;
                    }
                    Iterator it = retainedLifecycleImpl.a.iterator();
                    while (it.hasNext()) {
                        ((RetainedLifecycle.OnClearedListener) it.next()).a();
                    }
                }
            };
            viewModel.getClass();
            ViewModelImpl viewModelImpl = viewModel.f;
            if (viewModelImpl == null) {
                return viewModel;
            }
            if (viewModelImpl.d) {
                ViewModelImpl.a(closeable);
                return viewModel;
            }
            synchronized (viewModelImpl.a) {
                viewModelImpl.c.add(closeable);
            }
            return viewModel;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ActivityCreatorEntryPoint {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ViewModelFactoriesEntryPoint {
        LazyClassKeyMap a();

        Map b();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Module
    @InstallIn
    public interface ViewModelModule {
    }

    public HiltViewModelFactory(LazyClassKeyMap lazyClassKeyMap, ViewModelProvider.Factory factory, ViewModelComponentBuilder viewModelComponentBuilder) {
        this.a = lazyClassKeyMap;
        this.b = factory;
        this.c = new AnonymousClass2(viewModelComponentBuilder);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel a(Class cls) {
        if (!this.a.containsKey(cls)) {
            return this.b.a(cls);
        }
        y5.s("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        return null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel b(Class cls, MutableCreationExtras mutableCreationExtras) {
        return this.a.containsKey(cls) ? ((AnonymousClass2) this.c).b(cls, mutableCreationExtras) : this.b.b(cls, mutableCreationExtras);
    }
}
