package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "distance", "invoke", "(F)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DrawerState$anchoredDraggableState$1 extends Lambda implements Function1<Float, Float> {
    public static final DrawerState$anchoredDraggableState$1 g = new DrawerState$anchoredDraggableState$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        TweenSpec tweenSpec = NavigationDrawerKt.a;
        return Float.valueOf(fFloatValue * 0.5f);
    }
}
