package androidx.compose.foundation;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BorderModifierNode extends DelegatingNode {
    public BorderCache u;
    public float v;
    public SolidColor w;
    public Shape x;
    public final CacheDrawModifierNode y;

    /* JADX WARN: Multi-variable type inference failed */
    public BorderModifierNode(float f, SolidColor solidColor, Shape shape) {
        this.v = f;
        this.w = solidColor;
        this.x = shape;
        CacheDrawModifierNode cacheDrawModifierNodeA = DrawModifierKt.a(new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:49:0x0161  */
            /* JADX WARN: Code duplicated, block: B:59:0x0195  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                float fCeil;
                int i;
                final BlendModeColorFilter blendModeColorFilterA;
                ImageBitmapConfig imageBitmapConfig;
                float f2;
                ImageBitmapConfig imageBitmapConfig2;
                boolean z;
                SolidColor solidColor2;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                BorderModifierNode borderModifierNode = this.g;
                if (cacheDrawScope.getF() * borderModifierNode.v < 0.0f || Size.c(cacheDrawScope.f.t()) <= 0.0f) {
                    return cacheDrawScope.b(BorderKt$drawContentWithoutBorder$1.g);
                }
                if (Dp.a(borderModifierNode.v, 0.0f)) {
                    fCeil = 1.0f;
                } else {
                    fCeil = (float) Math.ceil(cacheDrawScope.getF() * borderModifierNode.v);
                }
                final float fMin = Math.min(fCeil, (float) Math.ceil(Size.c(cacheDrawScope.f.t()) / 2.0f));
                final float f3 = fMin / 2.0f;
                final long jA = OffsetKt.a(f3, f3);
                final long jA2 = SizeKt.a(Size.d(cacheDrawScope.f.t()) - fMin, Size.b(cacheDrawScope.f.t()) - fMin);
                float f4 = fMin * 2.0f;
                boolean z2 = f4 > Size.c(cacheDrawScope.f.t());
                Outline outlineA = borderModifierNode.x.a(cacheDrawScope.f.t(), cacheDrawScope.f.getLayoutDirection(), cacheDrawScope);
                if (!(outlineA instanceof Outline.Generic)) {
                    if (!(outlineA instanceof Outline.Rounded)) {
                        boolean z3 = z2;
                        if (!(outlineA instanceof Outline.Rectangle)) {
                            y5.d();
                            return null;
                        }
                        final SolidColor solidColor3 = borderModifierNode.w;
                        if (z3) {
                            jA = Offset.b;
                        }
                        final long j = jA;
                        if (z3) {
                            jA2 = cacheDrawScope.f.t();
                        }
                        final long j2 = jA2;
                        final DrawStyle stroke = z3 ? Fill.a : new Stroke(fMin, 0.0f, 0, 0, 30);
                        return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                                contentDrawScope.v1();
                                DrawScope.U(contentDrawScope, solidColor3, j, j2, 0.0f, stroke, null, 104);
                                return Unit.a;
                            }
                        });
                    }
                    final SolidColor solidColor4 = borderModifierNode.w;
                    RoundRect roundRect = ((Outline.Rounded) outlineA).a;
                    if (RoundRectKt.a(roundRect)) {
                        final long j3 = roundRect.e;
                        final Stroke stroke2 = new Stroke(fMin, 0.0f, 0, 0, 30);
                        final boolean z4 = z2;
                        return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                                contentDrawScope.v1();
                                if (z4) {
                                    DrawScope.X0(contentDrawScope, solidColor4, 0L, 0L, j3, null, 246);
                                } else {
                                    long j4 = j3;
                                    float fB = CornerRadius.b(j4);
                                    float f5 = f3;
                                    if (fB < f5) {
                                        float fD = Size.d(contentDrawScope.t());
                                        float f6 = fMin;
                                        float f7 = fD - f6;
                                        float fB2 = Size.b(contentDrawScope.t()) - f6;
                                        CanvasDrawScope$drawContext$1 g = contentDrawScope.getG();
                                        long jB = g.b();
                                        g.a().i();
                                        CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = g.a;
                                        float f8 = fMin;
                                        canvasDrawScopeKt$asDrawTransform$1.a(f8, f8, f7, fB2, 0);
                                        DrawScope.X0(contentDrawScope, solidColor4, 0L, 0L, j3, null, 246);
                                        g.a().r();
                                        g.f(jB);
                                    } else {
                                        DrawScope.X0(contentDrawScope, solidColor4, jA, jA2, BorderKt.a(f5, j4), stroke2, 208);
                                    }
                                }
                                return Unit.a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    if (borderModifierNode.u == null) {
                        borderModifierNode.u = new BorderCache();
                    }
                    BorderCache borderCache = borderModifierNode.u;
                    borderCache.getClass();
                    AndroidPath androidPath = borderCache.d;
                    final AndroidPath androidPath2 = androidPath;
                    if (androidPath == null) {
                        AndroidPath androidPathA = AndroidPath_androidKt.a();
                        borderCache.d = androidPathA;
                        androidPath2 = androidPathA;
                    }
                    androidPath2.reset();
                    androidPath2.k(roundRect);
                    if (!z5) {
                        Path pathA = AndroidPath_androidKt.a();
                        pathA.k(new RoundRect(fMin, fMin, roundRect.b() - fMin, roundRect.a() - fMin, BorderKt.a(fMin, roundRect.e), BorderKt.a(fMin, roundRect.f), BorderKt.a(fMin, roundRect.g), BorderKt.a(fMin, roundRect.h)));
                        androidPath2.o(androidPath2, pathA, 0);
                    }
                    return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                            contentDrawScope.v1();
                            DrawScope.c0(contentDrawScope, androidPath2, solidColor4, 0.0f, null, 60);
                            return Unit.a;
                        }
                    });
                }
                final SolidColor solidColor5 = borderModifierNode.w;
                final Outline.Generic generic = (Outline.Generic) outlineA;
                AndroidPath androidPath3 = generic.a;
                if (z2) {
                    return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                            contentDrawScope.v1();
                            DrawScope.c0(contentDrawScope, generic.a, solidColor5, 0.0f, null, 60);
                            return Unit.a;
                        }
                    });
                }
                if (solidColor5 != null) {
                    blendModeColorFilterA = ColorFilter.Companion.a(solidColor5.a, 5);
                    i = 1;
                } else {
                    i = 0;
                    blendModeColorFilterA = null;
                }
                if (androidPath3.b == null) {
                    androidPath3.b = new RectF();
                }
                RectF rectF = androidPath3.b;
                rectF.getClass();
                androidPath3.a.computeBounds(rectF, true);
                float f5 = rectF.left;
                float f6 = rectF.top;
                final Rect rect = new Rect(f5, f6, rectF.right, rectF.bottom);
                if (borderModifierNode.u == null) {
                    borderModifierNode.u = new BorderCache();
                }
                BorderCache borderCache2 = borderModifierNode.u;
                borderCache2.getClass();
                AndroidPath androidPath4 = borderCache2.d;
                AndroidPath androidPath5 = androidPath4;
                if (androidPath4 == null) {
                    AndroidPath androidPathA2 = AndroidPath_androidKt.a();
                    borderCache2.d = androidPathA2;
                    androidPath5 = androidPathA2;
                }
                androidPath5.reset();
                androidPath5.n(rect);
                androidPath5.o(androidPath5, androidPath3, 0);
                AndroidPath androidPath6 = androidPath5;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final long jA3 = IntSizeKt.a((int) Math.ceil(rect.g()), (int) Math.ceil(rect.d()));
                BorderCache borderCache3 = borderModifierNode.u;
                borderCache3.getClass();
                AndroidImageBitmap androidImageBitmapA = borderCache3.a;
                AndroidCanvas androidCanvasA = borderCache3.b;
                if (androidImageBitmapA != null) {
                    f2 = 1.0f;
                    imageBitmapConfig = null;
                    imageBitmapConfig2 = new ImageBitmapConfig(androidImageBitmapA.a());
                } else {
                    imageBitmapConfig = null;
                    f2 = 1.0f;
                    imageBitmapConfig2 = null;
                }
                if (imageBitmapConfig2 != null && imageBitmapConfig2.a == 0) {
                    z = true;
                } else {
                    ImageBitmapConfig imageBitmapConfig3 = androidImageBitmapA != null ? new ImageBitmapConfig(androidImageBitmapA.a()) : imageBitmapConfig;
                    if (imageBitmapConfig3 != null && i == imageBitmapConfig3.a) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (androidImageBitmapA != null) {
                    Bitmap bitmap = androidImageBitmapA.a;
                    if (androidCanvasA != null) {
                        solidColor2 = solidColor5;
                        if (Size.d(cacheDrawScope.f.t()) > bitmap.getWidth() || Size.b(cacheDrawScope.f.t()) > bitmap.getHeight() || !z) {
                        }
                    } else {
                        solidColor2 = solidColor5;
                    }
                    androidImageBitmapA = ImageBitmapKt.a((int) (jA3 >> 32), (int) (4294967295L & jA3), i);
                    borderCache3.a = androidImageBitmapA;
                    androidCanvasA = androidx.compose.ui.graphics.CanvasKt.a(androidImageBitmapA);
                    borderCache3.b = androidCanvasA;
                } else {
                    solidColor2 = solidColor5;
                    androidImageBitmapA = ImageBitmapKt.a((int) (jA3 >> 32), (int) (4294967295L & jA3), i);
                    borderCache3.a = androidImageBitmapA;
                    androidCanvasA = androidx.compose.ui.graphics.CanvasKt.a(androidImageBitmapA);
                    borderCache3.b = androidCanvasA;
                }
                CanvasDrawScope canvasDrawScope = borderCache3.c;
                if (canvasDrawScope == null) {
                    canvasDrawScope = new CanvasDrawScope();
                    borderCache3.c = canvasDrawScope;
                }
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.g;
                CanvasDrawScope.DrawParams drawParams = canvasDrawScope.f;
                long jC = IntSizeKt.c(jA3);
                LayoutDirection layoutDirection = cacheDrawScope.f.getLayoutDirection();
                CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
                Density density = drawParams.a;
                LayoutDirection layoutDirection2 = drawParams.b;
                Canvas canvas = drawParams.c;
                long j4 = drawParams.d;
                drawParams.a = cacheDrawScope;
                drawParams.b = layoutDirection;
                drawParams.c = androidCanvasA;
                drawParams.d = jC;
                androidCanvasA.i();
                DrawScope.H(canvasDrawScope2, Color.b, 0L, jC, 0.0f, null, 58);
                float f7 = -f5;
                float f8 = -f6;
                canvasDrawScope$drawContext$1.a.e(f7, f8);
                SolidColor solidColor6 = solidColor2;
                DrawScope.c0(canvasDrawScope2, androidPath3, solidColor6, 0.0f, new Stroke(f4, 0.0f, 0, 0, 30), 52);
                float fD = (Size.d(canvasDrawScope2.t()) + f2) / Size.d(canvasDrawScope2.t());
                float fB = (Size.b(canvasDrawScope2.t()) + f2) / Size.b(canvasDrawScope2.t());
                AndroidImageBitmap androidImageBitmap = androidImageBitmapA;
                long jH1 = canvasDrawScope2.h1();
                long jB = canvasDrawScope$drawContext$1.b();
                canvasDrawScope$drawContext$1.a().i();
                canvasDrawScope$drawContext$1.a.d(fD, fB, jH1);
                DrawScope.c0(canvasDrawScope2, androidPath6, solidColor6, 0.0f, null, 28);
                canvasDrawScope$drawContext$1.a().r();
                canvasDrawScope$drawContext$1.f(jB);
                canvasDrawScope$drawContext$1.a.e(-f7, -f8);
                androidCanvasA.r();
                drawParams.a = density;
                drawParams.b = layoutDirection2;
                drawParams.c = canvas;
                drawParams.d = j4;
                androidImageBitmap.d();
                objectRef.f = androidImageBitmap;
                return cacheDrawScope.b(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        ContentDrawScope contentDrawScope = (ContentDrawScope) obj2;
                        contentDrawScope.v1();
                        Rect rect2 = rect;
                        float f9 = rect2.a;
                        float f10 = rect2.b;
                        contentDrawScope.getG().a.e(f9, f10);
                        DrawScope.Z(contentDrawScope, (ImageBitmap) objectRef.f, 0L, jA3, 0L, 0L, 0.0f, null, blendModeColorFilterA, 0, 0, 890);
                        contentDrawScope.getG().a.e(-f9, -f10);
                        return Unit.a;
                    }
                });
            }
        });
        N1((Modifier.Node) cacheDrawModifierNodeA);
        this.y = cacheDrawModifierNodeA;
    }
}
