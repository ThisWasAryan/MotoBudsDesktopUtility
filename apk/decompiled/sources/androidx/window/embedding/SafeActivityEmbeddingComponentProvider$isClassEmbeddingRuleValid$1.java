package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassEmbeddingRuleValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassEmbeddingRuleValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassEmbeddingRuleValid$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException {
        Method method = EmbeddingRule.class.getMethod("a", null);
        return Boolean.valueOf(wa.q(method) && method.getReturnType().equals(String.class));
    }
}
