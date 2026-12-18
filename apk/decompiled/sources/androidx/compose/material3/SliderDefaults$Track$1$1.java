package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SliderDefaults$Track$1$1 extends Lambda implements Function1<DrawScope, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.g;
        long jA = OffsetKt.a(0.0f, Offset.e(drawScope.h1()));
        long jA2 = OffsetKt.a(Size.d(drawScope.t()), Offset.e(drawScope.h1()));
        long j = jA2;
        if (!z) {
            jA2 = jA;
        }
        if (z) {
            j = jA;
        }
        drawScope.G0(SliderKt.d);
        drawScope.t1(0L, jA2, j, drawScope.G0(SliderKt.e), (496 & 16) != 0 ? 0 : 1, 3);
        Offset.d(jA2);
        Offset.d(j);
        Offset.d(jA2);
        throw null;
    }
}
