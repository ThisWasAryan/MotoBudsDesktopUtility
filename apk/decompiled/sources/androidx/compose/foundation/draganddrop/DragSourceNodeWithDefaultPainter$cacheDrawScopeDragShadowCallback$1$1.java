package androidx.compose.foundation.draganddrop;

import android.graphics.Canvas;
import android.graphics.Picture;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class DragSourceNodeWithDefaultPainter$cacheDrawScopeDragShadowCallback$1$1 extends FunctionReferenceImpl implements Function1<CacheDrawScope, DrawResult> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        CacheDrawScopeDragShadowCallback cacheDrawScopeDragShadowCallback = (CacheDrawScopeDragShadowCallback) this.g;
        cacheDrawScopeDragShadowCallback.getClass();
        final Picture picture = new Picture();
        cacheDrawScopeDragShadowCallback.a = picture;
        final int iD = (int) Size.d(cacheDrawScope.f.t());
        final int iB = (int) Size.b(cacheDrawScope.f.t());
        return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                int i = iD;
                int i2 = iB;
                Picture picture2 = picture;
                Canvas canvasBeginRecording = picture2.beginRecording(i, i2);
                Canvas canvas = AndroidCanvas_androidKt.a;
                AndroidCanvas androidCanvas = new AndroidCanvas();
                androidCanvas.a = canvasBeginRecording;
                LayoutDirection layoutDirection = contentDrawScope.getLayoutDirection();
                long jT = contentDrawScope.t();
                Density density = contentDrawScope.getG().b.f.a;
                LayoutDirection layoutDirection2 = contentDrawScope.getG().b.f.b;
                androidx.compose.ui.graphics.Canvas canvasA = contentDrawScope.getG().a();
                long jB = contentDrawScope.getG().b();
                CanvasDrawScope$drawContext$1 g = contentDrawScope.getG();
                g.d(contentDrawScope);
                g.e(layoutDirection);
                g.c(androidCanvas);
                g.f(jT);
                androidCanvas.i();
                contentDrawScope.v1();
                androidCanvas.r();
                CanvasDrawScope$drawContext$1 g2 = contentDrawScope.getG();
                g2.d(density);
                g2.e(layoutDirection2);
                g2.c(canvasA);
                g2.f(jB);
                picture2.endRecording();
                AndroidCanvas_androidKt.a(contentDrawScope.getG().a()).drawPicture(picture2);
                return Unit.a;
            }
        });
    }
}
