package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/draganddrop/ComposeDragShadowBuilder;", "Landroid/view/View$DragShadowBuilder;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposeDragShadowBuilder extends View.DragShadowBuilder {
    public final Density a;
    public final long b;
    public final Function1 c;

    public ComposeDragShadowBuilder(Density density, long j, Function1 function1) {
        this.a = density;
        this.b = j;
        this.c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        CanvasDrawScope canvasDrawScope = new CanvasDrawScope();
        Canvas canvas2 = AndroidCanvas_androidKt.a;
        AndroidCanvas androidCanvas = new AndroidCanvas();
        androidCanvas.a = canvas;
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.f;
        Density density = drawParams.a;
        LayoutDirection layoutDirection = drawParams.b;
        androidx.compose.ui.graphics.Canvas canvas3 = drawParams.c;
        long j = drawParams.d;
        drawParams.a = this.a;
        drawParams.b = LayoutDirection.f;
        drawParams.c = androidCanvas;
        drawParams.d = this.b;
        androidCanvas.i();
        this.c.i(canvasDrawScope);
        androidCanvas.r();
        drawParams.a = density;
        drawParams.b = layoutDirection;
        drawParams.c = canvas3;
        drawParams.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fD = Size.d(j);
        Density density = this.a;
        point.set(density.b1(fD / density.getF()), density.b1(Size.b(j) / density.getF()));
        point2.set(point.x / 2, point.y / 2);
    }
}
