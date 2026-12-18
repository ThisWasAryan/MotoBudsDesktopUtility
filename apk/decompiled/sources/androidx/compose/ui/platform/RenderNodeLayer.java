package androidx.compose.ui.platform;

import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.GraphicLayerInfo;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Companion", "UniqueDrawingIdApi29", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RequiresApi
@SourceDebugExtension
public final class RenderNodeLayer implements OwnedLayer, GraphicLayerInfo {
    public static final Function2 s = null;
    public final AndroidComposeView f;
    public Function1 g;
    public Function0 h;
    public boolean i;
    public final OutlineResolver j;
    public boolean k;
    public boolean l;
    public AndroidPaint m;
    public final LayerMatrixCache n = new LayerMatrixCache(RenderNodeLayer$Companion$getMatrix$1.g);
    public final CanvasHolder o = new CanvasHolder();
    public long p = TransformOrigin.b;
    public final RenderNodeApi29 q;
    public int r;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$Companion;", "", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroid/graphics/Matrix;", "", "getMatrix", "Lkotlin/jvm/functions/Function2;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$UniqueDrawingIdApi29;", "", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class UniqueDrawingIdApi29 {
        @JvmStatic
        @DoNotInline
        public static final long a(@NotNull View view) {
            return view.getUniqueDrawingId();
        }
    }

    public RenderNodeLayer(AndroidComposeView androidComposeView, Function1 function1, Function0 function0) {
        this.f = androidComposeView;
        this.g = function1;
        this.h = function0;
        this.j = new OutlineResolver(androidComposeView.getDensity());
        RenderNodeApi29 renderNodeApi29 = new RenderNodeApi29();
        RenderNode renderNode = renderNodeApi29.a;
        renderNode.setHasOverlappingRendering(true);
        renderNode.setClipToBounds(false);
        this.q = renderNodeApi29;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void a(float[] fArr) {
        Matrix.e(fArr, this.n.b(this.q));
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void b(Canvas canvas) {
        android.graphics.Canvas canvasA = AndroidCanvas_androidKt.a(canvas);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        RenderNodeApi29 renderNodeApi29 = this.q;
        if (zIsHardwareAccelerated) {
            k();
            boolean z = renderNodeApi29.a.getElevation() > 0.0f;
            this.l = z;
            if (z) {
                canvas.t();
            }
            canvasA.drawRenderNode(renderNodeApi29.a);
            if (this.l) {
                canvas.j();
                return;
            }
            return;
        }
        float left = renderNodeApi29.a.getLeft();
        float top = renderNodeApi29.a.getTop();
        float right = renderNodeApi29.a.getRight();
        float bottom = renderNodeApi29.a.getBottom();
        if (renderNodeApi29.a.getAlpha() < 1.0f) {
            AndroidPaint androidPaintA = this.m;
            if (androidPaintA == null) {
                androidPaintA = AndroidPaint_androidKt.a();
                this.m = androidPaintA;
            }
            androidPaintA.q(renderNodeApi29.a.getAlpha());
            canvasA.saveLayer(left, top, right, bottom, androidPaintA.a);
        } else {
            canvas.i();
        }
        canvas.p(left, top);
        canvas.l(this.n.b(renderNodeApi29));
        if (renderNodeApi29.a.getClipToOutline() || renderNodeApi29.a.getClipToBounds()) {
            this.j.a(canvas);
        }
        Function1 function1 = this.g;
        if (function1 != null) {
            function1.i(canvas);
        }
        canvas.r();
        l(false);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void c(ReusableGraphicsLayerScope reusableGraphicsLayerScope, LayoutDirection layoutDirection, Density density) {
        Function0 function0;
        int i = reusableGraphicsLayerScope.f | this.r;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.p = reusableGraphicsLayerScope.p;
        }
        RenderNodeApi29 renderNodeApi29 = this.q;
        boolean clipToOutline = renderNodeApi29.a.getClipToOutline();
        OutlineResolver outlineResolver = this.j;
        boolean z = false;
        boolean z2 = clipToOutline && outlineResolver.h;
        if ((i & 1) != 0) {
            renderNodeApi29.a.setScaleX(reusableGraphicsLayerScope.g);
        }
        if ((i & 2) != 0) {
            renderNodeApi29.a.setScaleY(reusableGraphicsLayerScope.h);
        }
        if ((i & 4) != 0) {
            renderNodeApi29.a.setAlpha(reusableGraphicsLayerScope.i);
        }
        if ((i & 8) != 0) {
            renderNodeApi29.a.setTranslationX(0.0f);
        }
        if ((i & 16) != 0) {
            renderNodeApi29.a.setTranslationY(reusableGraphicsLayerScope.j);
        }
        if ((i & 32) != 0) {
            renderNodeApi29.a.setElevation(reusableGraphicsLayerScope.k);
        }
        if ((i & 64) != 0) {
            renderNodeApi29.a.setAmbientShadowColor(ColorKt.h(reusableGraphicsLayerScope.l));
        }
        if ((i & 128) != 0) {
            renderNodeApi29.a.setSpotShadowColor(ColorKt.h(reusableGraphicsLayerScope.m));
        }
        if ((i & 1024) != 0) {
            renderNodeApi29.a.setRotationZ(reusableGraphicsLayerScope.n);
        }
        if ((i & 256) != 0) {
            renderNodeApi29.a.setRotationX(0.0f);
        }
        if ((i & 512) != 0) {
            renderNodeApi29.a.setRotationY(0.0f);
        }
        if ((i & 2048) != 0) {
            renderNodeApi29.a.setCameraDistance(reusableGraphicsLayerScope.o);
        }
        if (i2 != 0) {
            long j = this.p;
            int i3 = TransformOrigin.c;
            renderNodeApi29.a.setPivotX(Float.intBitsToFloat((int) (j >> 32)) * renderNodeApi29.a.getWidth());
            renderNodeApi29.a.setPivotY(Float.intBitsToFloat((int) (this.p & 4294967295L)) * renderNodeApi29.a.getHeight());
        }
        boolean z3 = reusableGraphicsLayerScope.r;
        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1 = RectangleShapeKt.a;
        boolean z4 = z3 && reusableGraphicsLayerScope.q != rectangleShapeKt$RectangleShape$1;
        if ((i & 24576) != 0) {
            renderNodeApi29.a.setClipToOutline(z4);
            renderNodeApi29.a.setClipToBounds(reusableGraphicsLayerScope.r && reusableGraphicsLayerScope.q == rectangleShapeKt$RectangleShape$1);
        }
        if ((131072 & i) != 0) {
            RenderNodeApi29VerificationHelper.a.a(renderNodeApi29.a, reusableGraphicsLayerScope.t);
        }
        if ((32768 & i) != 0) {
            RenderNode renderNode = renderNodeApi29.a;
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        boolean zD = this.j.d(reusableGraphicsLayerScope.q, reusableGraphicsLayerScope.i, z4, reusableGraphicsLayerScope.k, layoutDirection, density);
        if (outlineResolver.g) {
            renderNodeApi29.a.setOutline(outlineResolver.b());
        }
        if (z4 && outlineResolver.h) {
            z = true;
        }
        AndroidComposeView androidComposeView = this.f;
        if (z2 == z && (!z || !zD)) {
            WrapperRenderNodeLayerHelperMethods.a.a(androidComposeView);
        } else if (!this.i && !this.k) {
            androidComposeView.invalidate();
            l(true);
        }
        if (!this.l && renderNodeApi29.a.getElevation() > 0.0f && (function0 = this.h) != null) {
            function0.invoke();
        }
        if ((i & 7963) != 0) {
            this.n.c();
        }
        this.r = reusableGraphicsLayerScope.f;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final boolean d(long j) {
        float fD = Offset.d(j);
        float fE = Offset.e(j);
        RenderNodeApi29 renderNodeApi29 = this.q;
        if (renderNodeApi29.a.getClipToBounds()) {
            return 0.0f <= fD && fD < ((float) renderNodeApi29.a.getWidth()) && 0.0f <= fE && fE < ((float) renderNodeApi29.a.getHeight());
        }
        if (renderNodeApi29.a.getClipToOutline()) {
            return this.j.c(j);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void destroy() {
        MutableVector mutableVector;
        Reference referencePoll;
        RenderNodeApi29 renderNodeApi29 = this.q;
        if (renderNodeApi29.a.hasDisplayList()) {
            renderNodeApi29.a.discardDisplayList();
        }
        this.g = null;
        this.h = null;
        this.k = true;
        l(false);
        AndroidComposeView androidComposeView = this.f;
        androidComposeView.C = true;
        if (androidComposeView.I != null) {
            Function2 function2 = ViewLayer.u;
        }
        WeakCache weakCache = androidComposeView.t0;
        do {
            ReferenceQueue referenceQueue = weakCache.b;
            mutableVector = weakCache.a;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                mutableVector.o(referencePoll);
            }
        } while (referencePoll != null);
        mutableVector.c(new WeakReference(this, weakCache.b));
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final long e(long j, boolean z) {
        RenderNodeApi29 renderNodeApi29 = this.q;
        LayerMatrixCache layerMatrixCache = this.n;
        if (!z) {
            return Matrix.b(j, layerMatrixCache.b(renderNodeApi29));
        }
        float[] fArrA = layerMatrixCache.a(renderNodeApi29);
        return fArrA != null ? Matrix.b(j, fArrA) : Offset.c;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void f(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        long j2 = this.p;
        int i3 = TransformOrigin.c;
        float f = i;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        RenderNodeApi29 renderNodeApi29 = this.q;
        renderNodeApi29.a.setPivotX(fIntBitsToFloat);
        float f2 = i2;
        renderNodeApi29.a.setPivotY(Float.intBitsToFloat((int) (4294967295L & this.p)) * f2);
        if (renderNodeApi29.a.setPosition(renderNodeApi29.a.getLeft(), renderNodeApi29.a.getTop(), renderNodeApi29.a.getLeft() + i, renderNodeApi29.a.getTop() + i2)) {
            long jA = SizeKt.a(f, f2);
            OutlineResolver outlineResolver = this.j;
            if (!Size.a(outlineResolver.c, jA)) {
                outlineResolver.c = jA;
                outlineResolver.g = true;
            }
            renderNodeApi29.a.setOutline(outlineResolver.b());
            if (!this.i && !this.k) {
                this.f.invalidate();
                l(true);
            }
            this.n.c();
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void g(Function0 function0, Function1 function1) {
        l(false);
        this.k = false;
        this.l = false;
        int i = TransformOrigin.c;
        this.p = TransformOrigin.b;
        this.g = function1;
        this.h = function0;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void h(float[] fArr) {
        float[] fArrA = this.n.a(this.q);
        if (fArrA != null) {
            Matrix.e(fArr, fArrA);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void i(MutableRect mutableRect, boolean z) {
        RenderNodeApi29 renderNodeApi29 = this.q;
        LayerMatrixCache layerMatrixCache = this.n;
        if (!z) {
            Matrix.c(layerMatrixCache.b(renderNodeApi29), mutableRect);
            return;
        }
        float[] fArrA = layerMatrixCache.a(renderNodeApi29);
        if (fArrA != null) {
            Matrix.c(fArrA, mutableRect);
            return;
        }
        mutableRect.a = 0.0f;
        mutableRect.b = 0.0f;
        mutableRect.c = 0.0f;
        mutableRect.d = 0.0f;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.i || this.k) {
            return;
        }
        this.f.invalidate();
        l(true);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void j(long j) {
        RenderNodeApi29 renderNodeApi29 = this.q;
        int left = renderNodeApi29.a.getLeft();
        int top = renderNodeApi29.a.getTop();
        int i = IntOffset.c;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        if (left == i2 && top == i3) {
            return;
        }
        if (left != i2) {
            renderNodeApi29.a.offsetLeftAndRight(i2 - left);
        }
        if (top != i3) {
            renderNodeApi29.a.offsetTopAndBottom(i3 - top);
        }
        WrapperRenderNodeLayerHelperMethods.a.a(this.f);
        this.n.c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // androidx.compose.ui.node.OwnedLayer
    public final void k() {
        AndroidPath androidPath;
        boolean z = this.i;
        RenderNodeApi29 renderNodeApi29 = this.q;
        if (z || !renderNodeApi29.a.hasDisplayList()) {
            if (renderNodeApi29.a.getClipToOutline()) {
                OutlineResolver outlineResolver = this.j;
                if (outlineResolver.h) {
                    outlineResolver.e();
                    androidPath = outlineResolver.f;
                } else {
                    androidPath = null;
                }
            } else {
                androidPath = null;
            }
            Function1 function1 = this.g;
            if (function1 != null) {
                RenderNode renderNode = renderNodeApi29.a;
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                CanvasHolder canvasHolder = this.o;
                AndroidCanvas androidCanvas = canvasHolder.a;
                android.graphics.Canvas canvas = androidCanvas.a;
                androidCanvas.a = recordingCanvasBeginRecording;
                if (androidPath != null) {
                    androidCanvas.i();
                    androidCanvas.k(androidPath);
                }
                function1.i(androidCanvas);
                if (androidPath != null) {
                    androidCanvas.r();
                }
                canvasHolder.a.a = canvas;
                renderNode.endRecording();
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        if (z != this.i) {
            this.i = z;
            this.f.E(this, z);
        }
    }
}
