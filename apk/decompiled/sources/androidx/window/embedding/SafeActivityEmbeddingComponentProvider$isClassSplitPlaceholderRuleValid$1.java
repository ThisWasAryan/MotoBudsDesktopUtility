package androidx.window.embedding;

import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleValid$1(0);

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchMethodException {
        boolean z;
        Method method = androidx.window.extensions.embedding.SplitPlaceholderRule.class.getMethod("getPlaceholderIntent", null);
        Method method2 = androidx.window.extensions.embedding.SplitPlaceholderRule.class.getMethod("isSticky", null);
        Method method3 = androidx.window.extensions.embedding.SplitPlaceholderRule.class.getMethod("getFinishPrimaryWithSecondary", null);
        if (wa.q(method) && method.getReturnType().equals(Intent.class) && wa.q(method2)) {
            Class cls = Boolean.TYPE;
            if (wa.p(cls, method2, cls) && wa.q(method3)) {
                Class cls2 = Integer.TYPE;
                if (wa.p(cls2, method3, cls2)) {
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
}
