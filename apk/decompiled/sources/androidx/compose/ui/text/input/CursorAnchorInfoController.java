package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CursorAnchorInfoController {
    public final AndroidComposeView a;
    public final InputMethodManagerImpl b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public TextFieldValue i;
    public TextLayoutResult j;
    public OffsetMapping k;
    public Rect m;
    public Rect n;
    public Function1 l = CursorAnchorInfoController$textFieldToRootTransform$1.g;
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = Matrix.a();
    public final android.graphics.Matrix q = new android.graphics.Matrix();

    public CursorAnchorInfoController(AndroidComposeView androidComposeView, InputMethodManagerImpl inputMethodManagerImpl) {
        this.a = androidComposeView;
        this.b = inputMethodManagerImpl;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x014c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r21v2 */
    public final void a() {
        ?? r13;
        InputMethodManagerImpl inputMethodManagerImpl = this.b;
        Lazy lazy = inputMethodManagerImpl.b;
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) lazy.getValue();
        View view = inputMethodManagerImpl.a;
        if (inputMethodManager.isActive(view)) {
            Function1 function1 = this.l;
            float[] fArr = this.p;
            function1.i(new Matrix(fArr));
            AndroidComposeView androidComposeView = this.a;
            androidComposeView.H();
            Matrix.e(fArr, androidComposeView.Q);
            AndroidComposeView_androidKt.a(fArr, Offset.d(androidComposeView.U), Offset.e(androidComposeView.U), androidComposeView.P);
            android.graphics.Matrix matrix = this.q;
            AndroidMatrixConversions_androidKt.a(matrix, fArr);
            TextFieldValue textFieldValue = this.i;
            textFieldValue.getClass();
            long j = textFieldValue.b;
            OffsetMapping offsetMapping = this.k;
            offsetMapping.getClass();
            TextLayoutResult textLayoutResult = this.j;
            textLayoutResult.getClass();
            Rect rect = this.m;
            rect.getClass();
            Rect rect2 = this.n;
            rect2.getClass();
            boolean z = this.e;
            boolean z2 = this.f;
            boolean z3 = this.g;
            boolean z4 = this.h;
            CursorAnchorInfo.Builder builder = this.o;
            builder.reset();
            builder.setMatrix(matrix);
            TextRange textRange = textFieldValue.c;
            int iF = TextRange.f(j);
            builder.setSelectionRange(iF, TextRange.e(j));
            ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.g;
            if (z && iF >= 0) {
                int iB = offsetMapping.b(iF);
                Rect rectC = textLayoutResult.c(iB);
                float fB = RangesKt.b(rectC.a, 0.0f, (int) (textLayoutResult.c >> 32));
                boolean zA = CursorAnchorInfoBuilder_androidKt.a(rect, fB, rectC.b);
                boolean zA2 = CursorAnchorInfoBuilder_androidKt.a(rect, fB, rectC.d);
                int i = 1;
                boolean z5 = textLayoutResult.a(iB) == resolvedTextDirection;
                if (!zA && !zA2) {
                    i = 0;
                }
                if (!zA || !zA2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f = rectC.b;
                float f2 = rectC.d;
                builder.setInsertionMarkerLocation(fB, f, f2, f2, i);
            }
            if (z2) {
                int iF2 = textRange != null ? TextRange.f(textRange.a) : -1;
                int iE = textRange != null ? TextRange.e(textRange.a) : -1;
                if (iF2 >= 0 && iF2 < iE) {
                    builder.setComposingText(iF2, textFieldValue.a.f.subSequence(iF2, iE));
                    int iB2 = offsetMapping.b(iF2);
                    int iB3 = offsetMapping.b(iE);
                    float[] fArr2 = new float[(iB3 - iB2) * 4];
                    textLayoutResult.b.a(TextRangeKt.a(iB2, iB3), fArr2);
                    int i2 = iF2;
                    while (i2 < iE) {
                        int iB4 = offsetMapping.b(i2);
                        int i3 = (iB4 - iB2) * 4;
                        int i4 = iE;
                        float f3 = fArr2[i3];
                        int i5 = iB2;
                        float f4 = fArr2[i3 + 1];
                        int i6 = i2;
                        float f5 = fArr2[i3 + 2];
                        float f6 = fArr2[i3 + 3];
                        boolean zI = rect.i(new Rect(f3, f4, f5, f6));
                        if (CursorAnchorInfoBuilder_androidKt.a(rect, f3, f4)) {
                            r13 = zI;
                            if (!CursorAnchorInfoBuilder_androidKt.a(rect, f5, f6)) {
                                r13 = (zI ? 1 : 0) | 2;
                            }
                        } else {
                            r13 = (zI ? 1 : 0) | 2;
                        }
                        if (textLayoutResult.a(iB4) == resolvedTextDirection) {
                            r13 = (r13 == true ? 1 : 0) | 4;
                        }
                        builder.addCharacterBounds(i6, f3, f4, f5, f6, r13 == true ? 1 : 0);
                        i2 = i6 + 1;
                        iE = i4;
                        iB2 = i5;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                CursorAnchorInfoApi33Helper.a(builder, rect2);
            }
            if (i7 >= 34 && z4) {
                CursorAnchorInfoApi34Helper.a(builder, textLayoutResult, rect);
            }
            ((android.view.inputmethod.InputMethodManager) lazy.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.d = false;
        }
    }
}
