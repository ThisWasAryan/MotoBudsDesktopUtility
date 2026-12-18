package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate;", "Landroidx/compose/foundation/text/selection/Selectable;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class MultiWidgetSelectionDelegate implements Selectable {
    public final long a;
    public final Function0 b;
    public final Function0 c;
    public TextLayoutResult d;
    public int e = -1;

    public MultiWidgetSelectionDelegate(long j, Function0 function0, Function0 function1) {
        this.a = j;
        this.b = function0;
        this.c = function1;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final int a() {
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult == null) {
            return 0;
        }
        return k(textLayoutResult);
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float b(int i) {
        int iG;
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult == null || (iG = textLayoutResult.g(i)) >= textLayoutResult.b.f) {
            return -1.0f;
        }
        float fL = textLayoutResult.l(iG);
        return ((textLayoutResult.e(iG) - fL) / 2.0f) + fL;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getA() {
        return this.a;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float d(int i) {
        int iG;
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult != null && (iG = textLayoutResult.g(i)) < textLayoutResult.b.f) {
            return textLayoutResult.j(iG);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final Selection e() {
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult == null) {
            return null;
        }
        int length = textLayoutResult.a.a.f.length();
        ResolvedTextDirection resolvedTextDirectionA = textLayoutResult.a(0);
        long j = this.a;
        return new Selection(new Selection.AnchorInfo(resolvedTextDirectionA, 0, j), new Selection.AnchorInfo(textLayoutResult.a(Math.max(length - 1, 0)), length, j), false);
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final void f(SelectionLayoutBuilder selectionLayoutBuilder) {
        TextLayoutResult textLayoutResult;
        Direction direction;
        SelectionLayoutBuilder selectionLayoutBuilder2;
        Direction direction2;
        Direction direction3;
        Direction direction4;
        Direction directionA;
        Direction direction5;
        Direction direction6;
        Direction directionA2;
        int i;
        int iB;
        Selection.AnchorInfo anchorInfo;
        Selection.AnchorInfo anchorInfo2;
        LayoutCoordinates layoutCoordinatesG = g();
        if (layoutCoordinatesG == null || (textLayoutResult = (TextLayoutResult) this.c.invoke()) == null) {
            return;
        }
        LayoutCoordinates layoutCoordinates = selectionLayoutBuilder.c;
        boolean z = selectionLayoutBuilder.d;
        long j = selectionLayoutBuilder.b;
        long j2 = layoutCoordinates.j(layoutCoordinatesG, Offset.b);
        long jF = Offset.f(selectionLayoutBuilder.a, j2);
        long jF2 = OffsetKt.d(j) ? Offset.d : Offset.f(j, j2);
        long j3 = textLayoutResult.c;
        float f = (int) (j3 >> 32);
        float f2 = (int) (j3 & 4294967295L);
        float fD = Offset.d(jF);
        Direction direction7 = Direction.h;
        Direction direction8 = Direction.f;
        Direction direction9 = Direction.g;
        if (fD < 0.0f) {
            direction = direction8;
        } else {
            direction = Offset.d(jF) > f ? direction7 : direction9;
        }
        if (Offset.e(jF) < 0.0f) {
            direction7 = direction8;
        } else if (Offset.e(jF) <= f2) {
            direction7 = direction9;
        }
        SelectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1 selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1 = selectionLayoutBuilder.f;
        Selection selection = selectionLayoutBuilder.e;
        long j4 = this.a;
        if (z) {
            direction2 = direction;
            Direction direction10 = direction7;
            directionA2 = MultiWidgetSelectionDelegateKt.a(direction2, direction10, selectionLayoutBuilder, j4, selection != null ? selection.b : null);
            selectionLayoutBuilder2 = selectionLayoutBuilder;
            directionA = directionA2;
            direction4 = directionA;
            direction5 = direction10;
            direction6 = direction2;
            direction3 = direction5;
        } else {
            selectionLayoutBuilder2 = selectionLayoutBuilder;
            direction2 = direction;
            direction3 = direction7;
            direction4 = direction3;
            directionA = MultiWidgetSelectionDelegateKt.a(direction2, direction3, selectionLayoutBuilder2, j4, selection != null ? selection.a : null);
            direction5 = directionA;
            direction6 = direction5;
            directionA2 = direction2;
        }
        Direction directionC = SelectionLayoutKt.c(direction2, direction3);
        if (directionC == direction9 || directionC != directionA) {
            int length = textLayoutResult.a.a.f.length();
            if (z) {
                iB = MultiWidgetSelectionDelegateKt.b(jF, textLayoutResult);
                if (selection == null || (anchorInfo2 = selection.b) == null) {
                    length = iB;
                } else {
                    int iCompare = selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1.compare(Long.valueOf(anchorInfo2.c), Long.valueOf(j4));
                    if (iCompare < 0) {
                        length = 0;
                    } else if (iCompare <= 0) {
                        length = anchorInfo2.b;
                    }
                }
                i = length;
            } else {
                int iB2 = MultiWidgetSelectionDelegateKt.b(jF, textLayoutResult);
                if (selection == null || (anchorInfo = selection.a) == null) {
                    length = iB2;
                } else {
                    int iCompare2 = selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1.compare(Long.valueOf(anchorInfo.c), Long.valueOf(j4));
                    if (iCompare2 < 0) {
                        length = 0;
                    } else if (iCompare2 <= 0) {
                        length = anchorInfo.b;
                    }
                }
                i = iB2;
                iB = length;
            }
            int iB3 = OffsetKt.d(jF2) ? -1 : MultiWidgetSelectionDelegateKt.b(jF2, textLayoutResult);
            int i2 = selectionLayoutBuilder2.k + 2;
            selectionLayoutBuilder2.k = i2;
            Direction direction11 = direction5;
            SelectableInfo selectableInfo = new SelectableInfo(j4, i2, iB, i, iB3, textLayoutResult);
            selectionLayoutBuilder2.i = selectionLayoutBuilder2.a(selectionLayoutBuilder2.i, direction6, direction11);
            selectionLayoutBuilder2.j = selectionLayoutBuilder2.a(selectionLayoutBuilder2.j, directionA2, direction4);
            Long lValueOf = Long.valueOf(j4);
            LinkedHashMap linkedHashMap = selectionLayoutBuilder2.g;
            ArrayList arrayList = selectionLayoutBuilder2.h;
            linkedHashMap.put(lValueOf, Integer.valueOf(arrayList.size()));
            arrayList.add(selectableInfo);
        }
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final LayoutCoordinates g() {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.b.invoke();
        if (layoutCoordinates == null || !layoutCoordinates.p()) {
            return null;
        }
        return layoutCoordinates;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final AnnotatedString getText() {
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        return textLayoutResult == null ? new AnnotatedString(6, "", null) : textLayoutResult.a.a;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final long h(int i) {
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult == null) {
            return TextRange.b;
        }
        int iK = k(textLayoutResult);
        if (iK < 1) {
            return TextRange.b;
        }
        int iG = textLayoutResult.g(RangesKt.c(i, 0, iK - 1));
        return TextRangeKt.a(textLayoutResult.k(iG), textLayoutResult.f(iG, true));
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final long i(Selection selection, boolean z) {
        Selection.AnchorInfo anchorInfo = selection.b;
        Selection.AnchorInfo anchorInfo2 = selection.a;
        long j = this.a;
        if ((z && anchorInfo2.c != j) || (!z && anchorInfo.c != j)) {
            return Offset.d;
        }
        if (g() == null) {
            return Offset.d;
        }
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult == null) {
            return Offset.d;
        }
        return TextSelectionDelegateKt.a(textLayoutResult, RangesKt.c(z ? anchorInfo2.b : anchorInfo.b, 0, k(textLayoutResult)), z, selection.c);
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float j(int i) {
        int iG;
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.c.invoke();
        if (textLayoutResult != null && (iG = textLayoutResult.g(i)) < textLayoutResult.b.f) {
            return textLayoutResult.i(iG);
        }
        return -1.0f;
    }

    public final synchronized int k(TextLayoutResult textLayoutResult) {
        try {
            if (this.d != textLayoutResult) {
                MultiParagraph multiParagraph = textLayoutResult.b;
                boolean z = multiParagraph.c;
                int i = 0;
                if (!(z || ((float) ((int) (textLayoutResult.c & 4294967295L))) < multiParagraph.e) || z) {
                    i = multiParagraph.f - 1;
                } else {
                    int iH = textLayoutResult.h((int) (textLayoutResult.c & 4294967295L));
                    int i2 = textLayoutResult.b.f - 1;
                    if (iH > i2) {
                        iH = i2;
                    }
                    while (iH >= 0 && textLayoutResult.l(iH) >= ((int) (textLayoutResult.c & 4294967295L))) {
                        iH--;
                    }
                    if (iH >= 0) {
                        i = iH;
                    }
                }
                this.e = textLayoutResult.f(i, true);
                this.d = textLayoutResult;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
