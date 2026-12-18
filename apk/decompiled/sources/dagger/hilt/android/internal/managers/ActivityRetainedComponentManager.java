package dagger.hilt.android.internal.managers;

import android.content.Context;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.lifecycle.RetainedLifecycleImpl;
import dagger.hilt.android.lifecycle.RetainedLifecycle;
import dagger.hilt.internal.GeneratedComponentManager;
import defpackage.j;
import java.util.Iterator;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
final class ActivityRetainedComponentManager implements GeneratedComponentManager<ActivityRetainedComponent> {
    public final ComponentActivity f;
    public final ComponentActivity g;
    public volatile ActivityRetainedComponent h;
    public final Object i = new Object();

    /* JADX INFO: renamed from: dagger.hilt.android.internal.managers.ActivityRetainedComponentManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements ViewModelProvider.Factory {
        public final /* synthetic */ Context a;

        public AnonymousClass1(Context context) {
            this.a = context;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel b(Class cls, MutableCreationExtras mutableCreationExtras) {
            SavedStateHandleHolder savedStateHandleHolder = new SavedStateHandleHolder(mutableCreationExtras);
            ActivityRetainedComponentBuilder activityRetainedComponentBuilderP = ((ActivityRetainedComponentBuilderEntryPoint) EntryPointAccessors.a(this.a, ActivityRetainedComponentBuilderEntryPoint.class)).p();
            activityRetainedComponentBuilderP.a(savedStateHandleHolder);
            return new ActivityRetainedComponentViewModel(activityRetainedComponentBuilderP.build(), savedStateHandleHolder);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ActivityRetainedComponentBuilderEntryPoint {
        ActivityRetainedComponentBuilder p();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActivityRetainedComponentViewModel extends ViewModel {
        public final ActivityRetainedComponent g;
        public final SavedStateHandleHolder h;

        public ActivityRetainedComponentViewModel(ActivityRetainedComponent activityRetainedComponent, SavedStateHandleHolder savedStateHandleHolder) {
            this.g = activityRetainedComponent;
            this.h = savedStateHandleHolder;
        }

        @Override // androidx.lifecycle.ViewModel
        public final void n() {
            RetainedLifecycleImpl retainedLifecycleImpl = (RetainedLifecycleImpl) ((ActivityRetainedLifecycleEntryPoint) EntryPoints.a(this.g, ActivityRetainedLifecycleEntryPoint.class)).a();
            retainedLifecycleImpl.getClass();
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
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ActivityRetainedLifecycleEntryPoint {
        ActivityRetainedLifecycle a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Module
    @InstallIn
    public static abstract class LifecycleModule {
    }

    public ActivityRetainedComponentManager(ComponentActivity componentActivity) {
        this.f = componentActivity;
        this.g = componentActivity;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.h == null) {
            synchronized (this.i) {
                try {
                    if (this.h == null) {
                        ComponentActivity componentActivity = this.f;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.g);
                        componentActivity.getClass();
                        this.h = ((ActivityRetainedComponentViewModel) new ViewModelProvider(componentActivity.n(), anonymousClass1, componentActivity.j()).a(Reflection.a(ActivityRetainedComponentViewModel.class))).g;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.h;
    }
}
