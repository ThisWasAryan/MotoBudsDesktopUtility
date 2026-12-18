package androidx.lifecycle.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder;", "", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@ViewModelFactoryDsl
public final class InitializerViewModelFactoryBuilder {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(ClassReference classReference, Function1 function1) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(classReference)) {
            y5.e(46, "A `initializer` with the same `clazz` has already been added: ", classReference.c());
        } else {
            linkedHashMap.put(classReference, new ViewModelInitializer(classReference, function1));
        }
    }

    public final InitializerViewModelFactory b() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        ViewModelInitializer[] viewModelInitializerArr = (ViewModelInitializer[]) collectionValues.toArray(new ViewModelInitializer[0]);
        return new InitializerViewModelFactory((ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
    }
}
