package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u00032\u0006\u0010\u0007\u001a\u0002H\u0004H\u000b¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "", "P1", "P2", "P3", "p1", "p2", "p3", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class MovableContentKt$movableContentOf$4 extends Lambda implements Function5<Object, Object, Object, Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function5
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        int i;
        Composer composer = (Composer) obj4;
        int iIntValue = ((Number) serializable).intValue();
        if ((iIntValue & 14) == 0) {
            i = (composer.I(obj) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 112) == 0) {
            i |= composer.I(obj2) ? 32 : 16;
        }
        if ((iIntValue & 896) == 0) {
            i |= composer.I(obj3) ? 256 : 128;
        }
        if ((i & 5851) == 1170 && composer.r()) {
            composer.v();
        } else {
            composer.x(new Pair(new Pair(obj, obj2), obj3));
        }
        return Unit.a;
    }
}
