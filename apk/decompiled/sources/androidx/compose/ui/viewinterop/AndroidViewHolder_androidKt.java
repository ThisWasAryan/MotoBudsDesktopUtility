package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidViewHolder_androidKt {
    public static final AndroidViewHolder_androidKt$NoOpScrollConnection$1 a = new AndroidViewHolder_androidKt$NoOpScrollConnection$1();

    public static final void a(View view, LayoutNode layoutNode) {
        long jE = LayoutCoordinatesKt.e(layoutNode.F.b);
        int iB = MathKt.b(Offset.d(jE));
        int iB2 = MathKt.b(Offset.e(jE));
        view.layout(iB, iB2, view.getMeasuredWidth() + iB, view.getMeasuredHeight() + iB2);
    }
}
