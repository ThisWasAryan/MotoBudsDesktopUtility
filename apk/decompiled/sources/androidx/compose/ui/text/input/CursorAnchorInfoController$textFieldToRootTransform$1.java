package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/graphics/Matrix;", "invoke-58bKbWc", "([F)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class CursorAnchorInfoController$textFieldToRootTransform$1 extends Lambda implements Function1<Matrix, Unit> {
    public static final CursorAnchorInfoController$textFieldToRootTransform$1 g = new CursorAnchorInfoController$textFieldToRootTransform$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object i(Object obj) {
        float[] fArr = ((Matrix) obj).a;
        return Unit.a;
    }
}
