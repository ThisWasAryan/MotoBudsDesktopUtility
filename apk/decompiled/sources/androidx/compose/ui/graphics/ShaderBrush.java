package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/graphics/Brush;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class ShaderBrush extends Brush {
    public Shader a;
    public long b;

    @Override // androidx.compose.ui.graphics.Brush
    public final void a(float f, long j, Paint paint) {
        Shader shaderB = this.a;
        if (shaderB == null || !Size.a(this.b, j)) {
            if (Size.e(j)) {
                shaderB = null;
                this.a = null;
                this.b = Size.c;
            } else {
                shaderB = b(j);
                this.a = shaderB;
                this.b = j;
            }
        }
        long jA = paint.a();
        long j2 = Color.b;
        if (!Color.c(jA, j2)) {
            paint.f(j2);
        }
        if (!Intrinsics.a(paint.getC(), shaderB)) {
            paint.d(shaderB);
        }
        if (paint.b() == f) {
            return;
        }
        paint.q(f);
    }

    public abstract Shader b(long j);
}
