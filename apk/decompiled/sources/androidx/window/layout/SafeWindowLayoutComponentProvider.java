package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.reflection.ReflectionUtils;
import defpackage.wa;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/SafeWindowLayoutComponentProvider;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SafeWindowLayoutComponentProvider {
    public final ClassLoader a;
    public final ConsumerAdapter b;
    public final SafeWindowExtensionsProvider c;

    public SafeWindowLayoutComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter) {
        this.a = classLoader;
        this.b = consumerAdapter;
        this.c = new SafeWindowExtensionsProvider(classLoader);
    }

    public final WindowLayoutComponent a() {
        int iA;
        boolean zC = false;
        if (this.c.a() && ReflectionUtils.a("WindowExtensions#getWindowLayoutComponent is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = this.g;
                Class<?> clsLoadClass = safeWindowLayoutComponentProvider.c.a.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass2 = safeWindowLayoutComponentProvider.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass2.getClass();
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(clsLoadClass2));
            }
        }) && ReflectionUtils.a("FoldingFeature class is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0083  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                boolean z;
                Class<?> clsLoadClass = this.g.a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                method.getClass();
                if (method.getReturnType().equals(JvmClassMappingKt.a(Reflection.a(Rect.class))) && Modifier.isPublic(method.getModifiers())) {
                    method2.getClass();
                    Class cls = Integer.TYPE;
                    if (method2.getReturnType().equals(JvmClassMappingKt.a(Reflection.a(cls))) && Modifier.isPublic(method2.getModifiers())) {
                        method3.getClass();
                        if (method3.getReturnType().equals(JvmClassMappingKt.a(Reflection.a(cls))) && Modifier.isPublic(method3.getModifiers())) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && (iA = ExtensionsUtil.a()) >= 1) {
            if (iA == 1) {
                zC = b();
            } else if (iA < 5) {
                zC = c();
            } else if (c() && ReflectionUtils.a("DisplayFoldFeature is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isDisplayFoldFeatureValid$1
                {
                    super(0);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x0058  */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                    boolean z;
                    Class<?> clsLoadClass = this.g.a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                    clsLoadClass.getClass();
                    Method method = clsLoadClass.getMethod("getType", null);
                    Class cls = Integer.TYPE;
                    Method method2 = clsLoadClass.getMethod("hasProperty", cls);
                    Method method3 = clsLoadClass.getMethod("hasProperties", int[].class);
                    if (wa.q(method) && wa.p(cls, method, cls) && wa.q(method2)) {
                        Class cls2 = Boolean.TYPE;
                        if (wa.p(cls2, method2, cls2) && wa.q(method3) && method3.getReturnType().equals(cls2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }) && ReflectionUtils.a("SupportedWindowFeatures is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isSupportedWindowFeaturesValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                    ClassLoader classLoader = this.g.a;
                    Class<?> clsLoadClass = classLoader.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                    clsLoadClass.getClass();
                    Method method = clsLoadClass.getMethod("getDisplayFoldFeatures", null);
                    Type genericReturnType = method.getGenericReturnType();
                    genericReturnType.getClass();
                    boolean z = false;
                    Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
                    type.getClass();
                    Class cls = (Class) type;
                    if (Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(List.class)) {
                        Class<?> clsLoadClass2 = classLoader.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                        clsLoadClass2.getClass();
                        if (cls.equals(clsLoadClass2)) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }) && ReflectionUtils.a("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isGetSupportedWindowFeaturesValid$1
                {
                    super(0);
                }

                /* JADX WARN: Code duplicated, block: B:7:0x002f  */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                    boolean z;
                    ClassLoader classLoader = this.g.a;
                    Class<?> clsLoadClass = classLoader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                    clsLoadClass.getClass();
                    Method method = clsLoadClass.getMethod("getSupportedWindowFeatures", null);
                    method.getClass();
                    if (Modifier.isPublic(method.getModifiers())) {
                        Class<?> clsLoadClass2 = classLoader.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                        if (wa.p(clsLoadClass2, method, clsLoadClass2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })) {
                zC = true;
            }
        }
        if (!zC) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean b() {
        return ReflectionUtils.a("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerJavaConsumerValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws ClassNotFoundException {
                Class clsC;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = this.g;
                try {
                    clsC = safeWindowLayoutComponentProvider.b.c();
                } catch (ClassNotFoundException unused) {
                    clsC = null;
                }
                if (clsC == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass = safeWindowLayoutComponentProvider.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass.getClass();
                return Boolean.valueOf(wa.q(clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsC)) && wa.q(clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsC)));
            }
        });
    }

    public final boolean c() {
        if (!b()) {
            return false;
        }
        StringBuilder sb = new StringBuilder("WindowLayoutComponent#addWindowLayoutInfoListener(");
        sb.append(Context.class.getName());
        sb.append(", androidx.window.extensions.core.util.function.Consumer) is not valid");
        return ReflectionUtils.a(sb.toString(), new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerWindowConsumerValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws ClassNotFoundException {
                Class<?> clsLoadClass = this.g.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass.getClass();
                return Boolean.valueOf(wa.q(clsLoadClass.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class)) && wa.q(clsLoadClass.getMethod("removeWindowLayoutInfoListener", Consumer.class)));
            }
        });
    }
}
