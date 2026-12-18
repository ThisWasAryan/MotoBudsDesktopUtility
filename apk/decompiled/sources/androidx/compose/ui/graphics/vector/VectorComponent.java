package androidx.compose.ui.graphics.vector;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VectorComponent extends VNode {
    public final GroupComponent b;
    public String c;
    public boolean d;
    public final DrawCache e;
    public Function0 f;
    public final ParcelableSnapshotMutableState g;
    public BlendModeColorFilter h;
    public final ParcelableSnapshotMutableState i;
    public long j;
    public float k;
    public float l;
    public final Function1 m;

    public VectorComponent(GroupComponent groupComponent) {
        this.b = groupComponent;
        groupComponent.i = new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent.1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                VectorComponent vectorComponent = VectorComponent.this;
                vectorComponent.d = true;
                vectorComponent.f.invoke();
                return Unit.a;
            }
        };
        this.c = "";
        this.d = true;
        this.e = new DrawCache();
        this.f = VectorComponent$invalidateCallback$1.g;
        this.g = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.i = SnapshotStateKt.e(new Size(Size.b), StructuralEqualityPolicy.a);
        this.j = Size.c;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new VectorComponent$drawVectorBlock$1(this);
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void a(DrawScope drawScope) {
        e(drawScope, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    public final void e(DrawScope drawScope, float f, ColorFilter colorFilter) {
        int i;
        BlendModeColorFilter blendModeColorFilterA;
        long jA;
        AndroidImageBitmap androidImageBitmapA;
        AndroidCanvas androidCanvasA;
        long j;
        Bitmap bitmap;
        ColorFilter colorFilter2;
        int i2;
        int i3;
        GroupComponent groupComponent = this.b;
        boolean z = groupComponent.d;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.g;
        if (!z || groupComponent.e == Color.g) {
            i = 0;
        } else {
            ColorFilter colorFilter3 = (ColorFilter) parcelableSnapshotMutableState.getF();
            int i4 = VectorKt.a;
            if (!(colorFilter3 instanceof BlendModeColorFilter) ? colorFilter3 == null : (i3 = ((BlendModeColorFilter) colorFilter3).c) == 5 || i3 == 3) {
                i = 0;
            } else if (!(colorFilter instanceof BlendModeColorFilter) ? colorFilter == null : (i2 = ((BlendModeColorFilter) colorFilter).c) == 5 || i2 == 3) {
                i = 0;
            } else {
                i = 1;
            }
        }
        boolean z2 = this.d;
        DrawCache drawCache = this.e;
        if (z2 || !Size.a(this.j, drawScope.t())) {
            if (i == 1) {
                blendModeColorFilterA = ColorFilter.Companion.a(groupComponent.e, 5);
            } else {
                blendModeColorFilterA = null;
            }
            this.h = blendModeColorFilterA;
            float fD = Size.d(drawScope.t());
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.i;
            this.k = fD / Size.d(((Size) parcelableSnapshotMutableState2.getF()).a);
            this.l = Size.b(drawScope.t()) / Size.b(((Size) parcelableSnapshotMutableState2.getF()).a);
            jA = IntSizeKt.a((int) Math.ceil(Size.d(drawScope.t())), (int) Math.ceil(Size.b(drawScope.t())));
            LayoutDirection layoutDirection = drawScope.getLayoutDirection();
            drawCache.c = drawScope;
            androidImageBitmapA = drawCache.a;
            androidCanvasA = drawCache.b;
            if (androidImageBitmapA != null) {
                bitmap = androidImageBitmapA.a;
                if (androidCanvasA != null) {
                    j = 4294967295L;
                    if (((int) (jA >> 32)) <= bitmap.getWidth() || ((int) (jA & 4294967295L)) > bitmap.getHeight() || drawCache.e != i) {
                    }
                } else {
                    j = 4294967295L;
                }
                androidImageBitmapA = ImageBitmapKt.a((int) (jA >> 32), (int) (jA & j), i);
                androidCanvasA = CanvasKt.a(androidImageBitmapA);
                drawCache.a = androidImageBitmapA;
                drawCache.b = androidCanvasA;
                drawCache.e = i;
            } else {
                j = 4294967295L;
                androidImageBitmapA = ImageBitmapKt.a((int) (jA >> 32), (int) (jA & j), i);
                androidCanvasA = CanvasKt.a(androidImageBitmapA);
                drawCache.a = androidImageBitmapA;
                drawCache.b = androidCanvasA;
                drawCache.e = i;
            }
            drawCache.d = jA;
            CanvasDrawScope canvasDrawScope = drawCache.f;
            long jC = IntSizeKt.c(jA);
            CanvasDrawScope.DrawParams drawParams = canvasDrawScope.f;
            Density density = drawParams.a;
            LayoutDirection layoutDirection2 = drawParams.b;
            Canvas canvas = drawParams.c;
            long j2 = drawParams.d;
            drawParams.a = drawScope;
            drawParams.b = layoutDirection;
            drawParams.c = androidCanvasA;
            drawParams.d = jC;
            androidCanvasA.i();
            DrawScope.H(canvasDrawScope, Color.b, 0L, 0L, 0.0f, null, 62);
            ((VectorComponent$drawVectorBlock$1) this.m).i(canvasDrawScope);
            androidCanvasA.r();
            CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.f;
            drawParams2.a = density;
            drawParams2.b = layoutDirection2;
            drawParams2.c = canvas;
            drawParams2.d = j2;
            androidImageBitmapA.d();
            this.d = false;
            this.j = drawScope.t();
        } else {
            AndroidImageBitmap androidImageBitmap = drawCache.a;
            if (i != (androidImageBitmap != null ? androidImageBitmap.a() : 0)) {
                if (i == 1) {
                    blendModeColorFilterA = ColorFilter.Companion.a(groupComponent.e, 5);
                } else {
                    blendModeColorFilterA = null;
                }
                this.h = blendModeColorFilterA;
                float fD2 = Size.d(drawScope.t());
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.i;
                this.k = fD2 / Size.d(((Size) parcelableSnapshotMutableState3.getF()).a);
                this.l = Size.b(drawScope.t()) / Size.b(((Size) parcelableSnapshotMutableState3.getF()).a);
                jA = IntSizeKt.a((int) Math.ceil(Size.d(drawScope.t())), (int) Math.ceil(Size.b(drawScope.t())));
                LayoutDirection layoutDirection3 = drawScope.getLayoutDirection();
                drawCache.c = drawScope;
                androidImageBitmapA = drawCache.a;
                androidCanvasA = drawCache.b;
                if (androidImageBitmapA != null) {
                    bitmap = androidImageBitmapA.a;
                    if (androidCanvasA != null) {
                        j = 4294967295L;
                        if (((int) (jA >> 32)) <= bitmap.getWidth()) {
                        }
                    } else {
                        j = 4294967295L;
                    }
                    androidImageBitmapA = ImageBitmapKt.a((int) (jA >> 32), (int) (jA & j), i);
                    androidCanvasA = CanvasKt.a(androidImageBitmapA);
                    drawCache.a = androidImageBitmapA;
                    drawCache.b = androidCanvasA;
                    drawCache.e = i;
                } else {
                    j = 4294967295L;
                    androidImageBitmapA = ImageBitmapKt.a((int) (jA >> 32), (int) (jA & j), i);
                    androidCanvasA = CanvasKt.a(androidImageBitmapA);
                    drawCache.a = androidImageBitmapA;
                    drawCache.b = androidCanvasA;
                    drawCache.e = i;
                }
                drawCache.d = jA;
                CanvasDrawScope canvasDrawScope2 = drawCache.f;
                long jC2 = IntSizeKt.c(jA);
                CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope2.f;
                Density density2 = drawParams3.a;
                LayoutDirection layoutDirection4 = drawParams3.b;
                Canvas canvas2 = drawParams3.c;
                long j3 = drawParams3.d;
                drawParams3.a = drawScope;
                drawParams3.b = layoutDirection3;
                drawParams3.c = androidCanvasA;
                drawParams3.d = jC2;
                androidCanvasA.i();
                DrawScope.H(canvasDrawScope2, Color.b, 0L, 0L, 0.0f, null, 62);
                ((VectorComponent$drawVectorBlock$1) this.m).i(canvasDrawScope2);
                androidCanvasA.r();
                CanvasDrawScope.DrawParams drawParams4 = canvasDrawScope2.f;
                drawParams4.a = density2;
                drawParams4.b = layoutDirection4;
                drawParams4.c = canvas2;
                drawParams4.d = j3;
                androidImageBitmapA.d();
                this.d = false;
                this.j = drawScope.t();
            }
        }
        if (colorFilter != null) {
            colorFilter2 = colorFilter;
        } else {
            colorFilter2 = ((ColorFilter) parcelableSnapshotMutableState.getF()) != null ? (ColorFilter) parcelableSnapshotMutableState.getF() : this.h;
        }
        AndroidImageBitmap androidImageBitmap2 = drawCache.a;
        if (androidImageBitmap2 != null) {
            DrawScope.Z(drawScope, androidImageBitmap2, 0L, drawCache.d, 0L, 0L, f, null, colorFilter2, 0, 0, 858);
        } else {
            j.m("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.i;
        sb.append(Size.d(((Size) parcelableSnapshotMutableState.getF()).a));
        sb.append("\n\tviewportHeight: ");
        sb.append(Size.b(((Size) parcelableSnapshotMutableState.getF()).a));
        sb.append("\n");
        return sb.toString();
    }
}
