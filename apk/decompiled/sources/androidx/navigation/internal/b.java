package androidx.navigation.internal;

import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        CreationExtras creationExtras = (CreationExtras) obj;
        creationExtras.getClass();
        return new NavBackStackEntryImpl.SavedStateViewModel(SavedStateHandleSupport.a(creationExtras));
    }
}
