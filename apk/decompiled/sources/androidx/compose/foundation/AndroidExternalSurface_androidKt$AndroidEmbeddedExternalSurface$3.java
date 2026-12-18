package androidx.compose.foundation;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "view", "Landroid/view/TextureView;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3 extends Lambda implements Function1<TextureView, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        SurfaceTexture surfaceTexture;
        TextureView textureView = (TextureView) obj;
        if (!IntSize.a(0L, 0L) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
            surfaceTexture.setDefaultBufferSize((int) (0 >> 32), (int) (0 & 4294967295L));
        }
        throw null;
    }
}
