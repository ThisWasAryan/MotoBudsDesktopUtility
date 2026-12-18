package androidx.compose.ui.text;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt$ShaderBrush$1;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.platform.AndroidMultiParagraphDraw_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MultiParagraph {
    public final MultiParagraphIntrinsics a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, boolean z) {
        boolean z2;
        int i2;
        int iH;
        this.a = multiParagraphIntrinsics;
        this.b = i;
        if (Constraints.k(j) != 0 || Constraints.j(j) != 0) {
            j.x("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = multiParagraphIntrinsics.e;
        int size = arrayList2.size();
        float f = 0.0f;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = false;
                break;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) arrayList2.get(i3);
            AndroidParagraphIntrinsics androidParagraphIntrinsics = paragraphIntrinsicInfo.a;
            int i5 = Constraints.i(j);
            if (Constraints.d(j)) {
                i2 = size;
                iH = Constraints.h(j) - ((int) Math.ceil(f));
                if (iH < 0) {
                    iH = 0;
                }
            } else {
                i2 = size;
                iH = Constraints.h(j);
            }
            AndroidParagraph androidParagraph = new AndroidParagraph(androidParagraphIntrinsics, this.b - i4, z, ConstraintsKt.b(i5, iH, 5));
            float fD = androidParagraph.d() + f;
            TextLayout textLayout = androidParagraph.d;
            int i6 = i4 + textLayout.d;
            arrayList.add(new ParagraphInfo(androidParagraph, paragraphIntrinsicInfo.b, paragraphIntrinsicInfo.c, i4, i6, f, fD));
            if (textLayout.b || (i6 == this.b && i3 != CollectionsKt.A(this.a.e))) {
                z2 = true;
                i4 = i6;
                f = fD;
                break;
            } else {
                i3++;
                size = i2;
                i4 = i6;
                f = fD;
            }
        }
        this.e = f;
        this.f = i4;
        this.c = z2;
        this.h = arrayList;
        this.d = Constraints.i(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i7);
            List list = paragraphInfo.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i8 = 0; i8 < size3; i8++) {
                Rect rect = (Rect) list.get(i8);
                arrayList4.add(rect != null ? rect.k(OffsetKt.a(0.0f, paragraphInfo.f)) : null);
            }
            CollectionsKt.i(arrayList3, arrayList4);
        }
        if (arrayList3.size() < this.a.b.size()) {
            int size4 = this.a.b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i9 = 0; i9 < size4; i9++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt.P(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public static void c(MultiParagraph multiParagraph, Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        canvas.i();
        ArrayList arrayList = multiParagraph.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
            paragraphInfo.a.i(canvas, j, shadow, textDecoration, drawStyle);
            canvas.p(0.0f, paragraphInfo.a.d());
        }
        canvas.r();
    }

    public static void d(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        canvas.i();
        ArrayList arrayList = multiParagraph.h;
        if (arrayList.size() <= 1 || (brush instanceof SolidColor)) {
            AndroidMultiParagraphDraw_androidKt.a(multiParagraph, canvas, brush, f, shadow, textDecoration, drawStyle);
        } else if (brush instanceof ShaderBrush) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fD = 0.0f;
            for (int i = 0; i < size; i++) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i);
                fD += paragraphInfo.a.d();
                fMax = Math.max(fMax, paragraphInfo.a.g());
            }
            Shader shaderB = ((ShaderBrush) brush).b(SizeKt.a(fMax, fD));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                AndroidParagraph androidParagraph = ((ParagraphInfo) arrayList.get(i2)).a;
                androidParagraph.j(canvas, new BrushKt$ShaderBrush$1(shaderB), f, shadow, textDecoration, drawStyle);
                canvas.p(0.0f, androidParagraph.d());
                matrix.setTranslate(0.0f, -androidParagraph.d());
                shaderB.setLocalMatrix(matrix);
            }
        }
        canvas.r();
    }

    public final void a(final long j, final float[] fArr) {
        e(TextRange.f(j));
        f(TextRange.e(j));
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f = 0;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        MultiParagraphKt.d(this.h, j, new Function1<ParagraphInfo, Unit>() { // from class: androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
                int i = paragraphInfo.b;
                AndroidParagraph androidParagraph = paragraphInfo.a;
                int iE = paragraphInfo.c;
                long j2 = j;
                int iF = i > TextRange.f(j2) ? paragraphInfo.b : TextRange.f(j2);
                if (iE >= TextRange.e(j2)) {
                    iE = TextRange.e(j2);
                }
                long jA = TextRangeKt.a(paragraphInfo.a(iF), paragraphInfo.a(iE));
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.f;
                TextLayout textLayout = androidParagraph.d;
                int iF2 = TextRange.f(jA);
                int iE2 = TextRange.e(jA);
                float[] fArr2 = fArr;
                textLayout.a(iF2, iE2, fArr2, i2);
                int iD = (TextRange.d(jA) * 4) + intRef2.f;
                int i3 = intRef2.f;
                while (true) {
                    Ref.FloatRef floatRef2 = floatRef;
                    if (i3 >= iD) {
                        intRef2.f = iD;
                        floatRef2.f = androidParagraph.d() + floatRef2.f;
                        return Unit.a;
                    }
                    int i4 = i3 + 1;
                    float f = fArr2[i4];
                    float f2 = floatRef2.f;
                    fArr2[i4] = f + f2;
                    int i5 = i3 + 3;
                    fArr2[i5] = fArr2[i5] + f2;
                    i3 += 4;
                }
            }
        });
    }

    public final int b(long j) {
        int iA;
        float fE = Offset.e(j);
        ArrayList arrayList = this.h;
        if (fE <= 0.0f) {
            iA = 0;
        } else {
            iA = Offset.e(j) >= this.e ? CollectionsKt.A(arrayList) : MultiParagraphKt.c(arrayList, Offset.e(j));
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(iA);
        int i = paragraphInfo.c;
        int i2 = paragraphInfo.b;
        if (i - i2 == 0) {
            return i2;
        }
        AndroidParagraph androidParagraph = paragraphInfo.a;
        long jA = OffsetKt.a(Offset.d(j), Offset.e(j) - paragraphInfo.f);
        TextLayout textLayout = androidParagraph.d;
        int lineForVertical = textLayout.c.getLineForVertical(((int) Offset.e(jA)) - textLayout.e);
        return textLayout.c.getOffsetForHorizontal(lineForVertical, (textLayout.c(lineForVertical) * (-1.0f)) + Offset.d(jA)) + i2;
    }

    public final void e(int i) {
        AnnotatedString annotatedString = this.a.a;
        if (i < 0 || i >= annotatedString.f.length()) {
            yb.p(e3.p("offset(", i, ") is out of bounds [0, "), annotatedString.f.length(), 41);
        }
    }

    public final void f(int i) {
        AnnotatedString annotatedString = this.a.a;
        if (i < 0 || i > annotatedString.f.length()) {
            yb.p(e3.p("offset(", i, ") is out of bounds [0, "), annotatedString.f.length(), 93);
        }
    }

    public final void g(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            yb.m("lineIndex(", i, ") is out of bounds [0, ", i2, 41);
        }
    }
}
