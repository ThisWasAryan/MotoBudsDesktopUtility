package dagger.hilt.android.internal.lifecycle;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.internal.LazyClassKeyMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultViewModelFactories {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ActivityEntryPoint {
        InternalFactoryFactory a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Module
    @InstallIn
    public interface ActivityModule {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface FragmentEntryPoint {
        InternalFactoryFactory a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class InternalFactoryFactory {
        public final LazyClassKeyMap a;
        public final ViewModelComponentBuilder b;

        public InternalFactoryFactory(LazyClassKeyMap lazyClassKeyMap, ViewModelComponentBuilder viewModelComponentBuilder) {
            this.a = lazyClassKeyMap;
            this.b = viewModelComponentBuilder;
        }
    }

    public static HiltViewModelFactory a(ComponentActivity componentActivity, ViewModelProvider.Factory factory) {
        InternalFactoryFactory internalFactoryFactoryA = ((ActivityEntryPoint) EntryPoints.a(componentActivity, ActivityEntryPoint.class)).a();
        LazyClassKeyMap lazyClassKeyMap = internalFactoryFactoryA.a;
        factory.getClass();
        return new HiltViewModelFactory(lazyClassKeyMap, factory, internalFactoryFactoryA.b);
    }

    public static HiltViewModelFactory b(Fragment fragment, ViewModelProvider.Factory factory) {
        InternalFactoryFactory internalFactoryFactoryA = ((FragmentEntryPoint) EntryPoints.a(fragment, FragmentEntryPoint.class)).a();
        LazyClassKeyMap lazyClassKeyMap = internalFactoryFactoryA.a;
        factory.getClass();
        return new HiltViewModelFactory(lazyClassKeyMap, factory, internalFactoryFactoryA.b);
    }
}
