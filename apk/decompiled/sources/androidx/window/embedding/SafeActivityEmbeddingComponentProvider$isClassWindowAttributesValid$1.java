package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.extensions.embedding.WindowAttributes;
import defpackage.wa;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassWindowAttributesValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassWindowAttributesValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassWindowAttributesValid$1(0);

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchMethodException {
        boolean z;
        Method method = WindowAttributes.class.getMethod("getDimAreaBehavior", null);
        Method method2 = androidx.window.extensions.embedding.SplitAttributes.class.getMethod("getWindowAttributes", null);
        Method method3 = androidx.window.extensions.embedding.SplitAttributes.Builder.class.getMethod("setWindowAttributes", WindowAttributes.class);
        if (wa.q(method)) {
            Class cls = Integer.TYPE;
            if (wa.p(cls, method, cls) && wa.q(method2) && method2.getReturnType().equals(WindowAttributes.class) && wa.q(method3) && method3.getReturnType().equals(androidx.window.extensions.embedding.SplitAttributes.Builder.class)) {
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
