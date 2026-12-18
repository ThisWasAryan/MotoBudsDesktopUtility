package androidx.lifecycle.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.internal.SynchronizedObject;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/viewmodel/ViewModelProviderImpl;", "", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ViewModelProviderImpl {
    public final ViewModelStore a;
    public final ViewModelProvider.Factory b;
    public final CreationExtras c;
    public final SynchronizedObject d;

    public ViewModelProviderImpl(ViewModelStore viewModelStore, ViewModelProvider.Factory factory, CreationExtras creationExtras) {
        viewModelStore.getClass();
        factory.getClass();
        creationExtras.getClass();
        this.a = viewModelStore;
        this.b = factory;
        this.c = creationExtras;
        this.d = new SynchronizedObject();
    }

    public final ViewModel a(ClassReference classReference, String str) {
        ViewModel viewModel;
        ViewModel viewModelA;
        synchronized (this.d) {
            try {
                ViewModelStore viewModelStore = this.a;
                viewModelStore.getClass();
                viewModel = (ViewModel) viewModelStore.a.get(str);
                if (classReference.p(viewModel)) {
                    Object obj = this.b;
                    if (obj instanceof ViewModelProvider.OnRequeryFactory) {
                        viewModel.getClass();
                        ((ViewModelProvider.OnRequeryFactory) obj).d(viewModel);
                    }
                    viewModel.getClass();
                } else {
                    MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.c);
                    mutableCreationExtras.a.put(ViewModelProvider.b, str);
                    ViewModelProvider.Factory factory = this.b;
                    factory.getClass();
                    try {
                        try {
                            viewModelA = factory.c(classReference, mutableCreationExtras);
                        } catch (AbstractMethodError unused) {
                            viewModelA = factory.a(JvmClassMappingKt.a(classReference));
                        }
                    } catch (AbstractMethodError unused2) {
                        viewModelA = factory.b(JvmClassMappingKt.a(classReference), mutableCreationExtras);
                    }
                    viewModel = viewModelA;
                    ViewModelStore viewModelStore2 = this.a;
                    viewModelStore2.getClass();
                    viewModel.getClass();
                    ViewModel viewModel2 = (ViewModel) viewModelStore2.a.put(str, viewModel);
                    if (viewModel2 != null) {
                        viewModel2.l();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return viewModel;
    }
}
