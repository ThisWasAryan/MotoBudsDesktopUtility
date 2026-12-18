package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassDividerAttributesBuilderValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassDividerAttributesBuilderValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassDividerAttributesBuilderValid$1(0);

    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchMethodException {
        boolean z;
        Class cls = Integer.TYPE;
        Constructor declaredConstructor = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getDeclaredConstructor(cls);
        Constructor declaredConstructor2 = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getDeclaredConstructor(androidx.window.extensions.embedding.DividerAttributes.class);
        Method method = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getMethod("setWidthDp", cls);
        Class cls2 = Float.TYPE;
        Method method2 = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getMethod("setPrimaryMinRatio", cls2);
        Method method3 = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getMethod("setPrimaryMaxRatio", cls2);
        Method method4 = androidx.window.extensions.embedding.DividerAttributes.Builder.class.getMethod("setDividerColor", cls);
        declaredConstructor.getClass();
        if (Modifier.isPublic(declaredConstructor.getModifiers())) {
            declaredConstructor2.getClass();
            if (Modifier.isPublic(declaredConstructor2.getModifiers()) && wa.q(method) && method.getReturnType().equals(androidx.window.extensions.embedding.DividerAttributes.Builder.class) && wa.q(method2) && method2.getReturnType().equals(androidx.window.extensions.embedding.DividerAttributes.Builder.class) && wa.q(method3) && method3.getReturnType().equals(androidx.window.extensions.embedding.DividerAttributes.Builder.class) && wa.q(method4) && method4.getReturnType().equals(androidx.window.extensions.embedding.DividerAttributes.Builder.class)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
