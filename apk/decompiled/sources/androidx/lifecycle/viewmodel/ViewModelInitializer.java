package androidx.lifecycle.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "Landroidx/lifecycle/ViewModel;", "T", "", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ViewModelInitializer<T extends ViewModel> {
    public final ClassReference a;
    public final Function1 b;

    public ViewModelInitializer(ClassReference classReference, Function1 function1) {
        this.a = classReference;
        this.b = function1;
    }
}
