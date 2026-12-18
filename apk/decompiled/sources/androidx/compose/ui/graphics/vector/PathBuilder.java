package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathBuilder;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PathBuilder {
    public final ArrayList a = new ArrayList(32);

    public final void a() {
        this.a.add(PathNode.Close.c);
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new PathNode.RelativeCurveTo(f, f2, f3, f4, f5, f6));
    }

    public final void c(float f) {
        this.a.add(new PathNode.RelativeHorizontalTo(f));
    }

    public final void d(float f, float f2) {
        this.a.add(new PathNode.LineTo(f, f2));
    }

    public final void e(float f, float f2) {
        this.a.add(new PathNode.RelativeLineTo(f, f2));
    }

    public final void f(float f, float f2) {
        this.a.add(new PathNode.MoveTo(f, f2));
    }

    public final void g(float f) {
        this.a.add(new PathNode.RelativeVerticalTo(f));
    }
}
