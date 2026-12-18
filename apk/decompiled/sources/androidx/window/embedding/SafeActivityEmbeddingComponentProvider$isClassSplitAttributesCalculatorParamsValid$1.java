package androidx.window.embedding;

import android.content.res.Configuration;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.extensions.layout.WindowLayoutInfo;
import defpackage.wa;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassSplitAttributesCalculatorParamsValid$1 extends Lambda implements Function0<Boolean> {
    public static final SafeActivityEmbeddingComponentProvider$isClassSplitAttributesCalculatorParamsValid$1 g = new SafeActivityEmbeddingComponentProvider$isClassSplitAttributesCalculatorParamsValid$1(0);

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchMethodException {
        boolean z;
        Method method = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("getParentWindowMetrics", null);
        Method method2 = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("getParentConfiguration", null);
        Method method3 = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("getDefaultSplitAttributes", null);
        Method method4 = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("areDefaultConstraintsSatisfied", null);
        Method method5 = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("getParentWindowLayoutInfo", null);
        Method method6 = androidx.window.extensions.embedding.SplitAttributesCalculatorParams.class.getMethod("getSplitRuleTag", null);
        if (wa.q(method) && method.getReturnType().equals(WindowMetrics.class) && wa.q(method2) && method2.getReturnType().equals(Configuration.class) && wa.q(method3) && method3.getReturnType().equals(androidx.window.extensions.embedding.SplitAttributes.class) && wa.q(method4)) {
            Class cls = Boolean.TYPE;
            if (wa.p(cls, method4, cls) && wa.q(method5) && method5.getReturnType().equals(WindowLayoutInfo.class) && wa.q(method6) && method6.getReturnType().equals(String.class)) {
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
