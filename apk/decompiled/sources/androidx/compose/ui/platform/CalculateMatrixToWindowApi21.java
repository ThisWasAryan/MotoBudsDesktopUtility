package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/CalculateMatrixToWindowApi21;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class CalculateMatrixToWindowApi21 implements CalculateMatrixToWindow {
    public static void b(View view, float[] fArr) {
        Object parent = view.getParent();
        if (!(parent instanceof View)) {
            view.getLocationInWindow(null);
            AndroidComposeView_androidKt.a(fArr, -view.getScrollX(), -view.getScrollY(), null);
            throw null;
        }
        b((View) parent, fArr);
        AndroidComposeView_androidKt.a(fArr, -view.getScrollX(), -view.getScrollY(), null);
        AndroidComposeView_androidKt.a(fArr, view.getLeft(), view.getTop(), null);
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AndroidMatrixConversions_androidKt.b(matrix, null);
        AndroidComposeView_androidKt.c(fArr, null);
        throw null;
    }

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    public final void a(View view, float[] fArr) {
        androidx.compose.ui.graphics.Matrix.d(fArr);
        b(view, fArr);
    }
}
