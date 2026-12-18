package androidx.window;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.reflection.ReflectionUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/SafeWindowExtensionsProvider;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SafeWindowExtensionsProvider {
    public final ClassLoader a;

    public SafeWindowExtensionsProvider(ClassLoader classLoader) {
        this.a = classLoader;
    }

    public final boolean a() {
        try {
            new Function0<Class<?>>() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsPresent$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Class<?> clsLoadClass = this.g.a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                    clsLoadClass.getClass();
                    return clsLoadClass;
                }
            }.invoke();
            return ReflectionUtils.a("WindowExtensionsProvider#getWindowExtensions is not valid", new Function0<Boolean>() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                    ClassLoader classLoader = this.g.a;
                    Class<?> clsLoadClass = classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                    clsLoadClass.getClass();
                    Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                    Class<?> clsLoadClass2 = classLoader.loadClass("androidx.window.extensions.WindowExtensions");
                    clsLoadClass2.getClass();
                    declaredMethod.getClass();
                    return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
                }
            });
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }
}
