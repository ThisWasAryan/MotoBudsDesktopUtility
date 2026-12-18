package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.extensions.embedding.AnimationBackground;
import defpackage.wa;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassAnimationBackgroundValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassAnimationBackgroundValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassAnimationBackgroundValid$1(0);

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchFieldException, NoSuchMethodException {
        boolean z;
        Class cls = Integer.TYPE;
        Method method = AnimationBackground.class.getMethod("createColorBackground", cls);
        Field declaredField = AnimationBackground.class.getDeclaredField("ANIMATION_BACKGROUND_DEFAULT");
        Method method2 = AnimationBackground.ColorBackground.class.getMethod("getColor", null);
        Method method3 = androidx.window.extensions.embedding.SplitAttributes.class.getMethod("getAnimationBackground", null);
        Method method4 = androidx.window.extensions.embedding.SplitAttributes.Builder.class.getMethod("setAnimationBackground", AnimationBackground.class);
        if (wa.q(method) && method.getReturnType().equals(AnimationBackground.ColorBackground.class)) {
            declaredField.getClass();
            if (Modifier.isPublic(declaredField.getModifiers()) && wa.q(method2) && wa.p(cls, method2, cls) && wa.q(method3) && method3.getReturnType().equals(AnimationBackground.class) && wa.q(method4) && method4.getReturnType().equals(androidx.window.extensions.embedding.SplitAttributes.Builder.class)) {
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
