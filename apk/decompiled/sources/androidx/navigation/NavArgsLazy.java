package androidx.navigation;

import android.os.Bundle;
import androidx.collection.ArrayMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.NavArgs;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/NavArgsLazy;", "Landroidx/navigation/NavArgs;", "Args", "Lkotlin/Lazy;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class NavArgsLazy<Args extends NavArgs> implements Lazy<Args> {
    public final ClassReference f;
    public final Function0 g;
    public NavArgs h;

    public NavArgsLazy(ClassReference classReference, Function0 function0) {
        this.f = classReference;
        this.g = function0;
    }

    @Override // kotlin.Lazy
    public final boolean d() {
        return this.h != null;
    }

    @Override // kotlin.Lazy
    public final Object getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        NavArgs navArgs = this.h;
        if (navArgs != null) {
            return navArgs;
        }
        Bundle bundle = (Bundle) this.g.invoke();
        ArrayMap arrayMap = NavArgsLazy_androidKt.b;
        ClassReference classReference = this.f;
        Method method = (Method) arrayMap.get(classReference);
        if (method == null) {
            method = JvmClassMappingKt.a(classReference).getMethod("fromBundle", (Class[]) Arrays.copyOf(NavArgsLazy_androidKt.a, 1));
            arrayMap.put(classReference, method);
            method.getClass();
        }
        Object objInvoke = method.invoke(null, bundle);
        objInvoke.getClass();
        NavArgs navArgs2 = (NavArgs) objInvoke;
        this.h = navArgs2;
        return navArgs2;
    }
}
