package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/ViewModelLazy;", "Landroidx/lifecycle/ViewModel;", "VM", "Lkotlin/Lazy;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ViewModelLazy<VM extends ViewModel> implements Lazy<VM> {
    public final ClassReference f;
    public final Function0 g;
    public final Function0 h;
    public final Function0 i;
    public ViewModel j;

    public ViewModelLazy(ClassReference classReference, Function0 function0, Function0 function1, Function0 function2) {
        this.f = classReference;
        this.g = function0;
        this.h = function1;
        this.i = function2;
    }

    @Override // kotlin.Lazy
    public final boolean d() {
        return this.j != null;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        ViewModel viewModel = this.j;
        if (viewModel != null) {
            return viewModel;
        }
        ViewModelStore viewModelStore = (ViewModelStore) this.g.invoke();
        ViewModelProvider.Factory factory = (ViewModelProvider.Factory) this.h.invoke();
        CreationExtras creationExtras = (CreationExtras) this.i.invoke();
        viewModelStore.getClass();
        factory.getClass();
        creationExtras.getClass();
        ViewModel viewModelA = new ViewModelProvider(viewModelStore, factory, creationExtras).a(this.f);
        this.j = viewModelA;
        return viewModelA;
    }
}
