package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.RenderNode;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi29;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RequiresApi
@SourceDebugExtension
public final class RenderNodeApi29 implements DeviceRenderNode {
    public final RenderNode a = new RenderNode("Compose");

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void a(Matrix matrix) {
        this.a.getMatrix(matrix);
    }
}
