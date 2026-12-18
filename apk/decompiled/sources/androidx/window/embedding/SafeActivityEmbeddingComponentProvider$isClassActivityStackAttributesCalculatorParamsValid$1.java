package androidx.window.embedding;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import defpackage.wa;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SafeActivityEmbeddingComponentProvider$isClassActivityStackAttributesCalculatorParamsValid$1 extends Lambda implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() throws NoSuchMethodException {
        Method method = ActivityStackAttributesCalculatorParams.class.getMethod("getParentContainerInfo", null);
        Method method2 = ActivityStackAttributesCalculatorParams.class.getMethod("getActivityStackTag", null);
        Method method3 = ActivityStackAttributesCalculatorParams.class.getMethod("getLaunchOptions", null);
        return Boolean.valueOf(wa.q(method) && method.getReturnType().equals(androidx.window.extensions.embedding.ParentContainerInfo.class) && wa.q(method2) && method2.getReturnType().equals(String.class) && wa.q(method3) && method3.getReturnType().equals(Bundle.class));
    }
}
