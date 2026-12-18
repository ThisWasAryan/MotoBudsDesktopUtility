package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0004²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"", "currentRawLine", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "anchorSnappedToWordBoundary", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SelectionAdjustmentKt {
    public static final Selection a(SelectionLayout selectionLayout, BoundaryFunction boundaryFunction) {
        boolean z = selectionLayout.j() == CrossStatus.f;
        return new Selection(c(selectionLayout.l(), z, true, selectionLayout.getB(), boundaryFunction), c(selectionLayout.i(), z, false, selectionLayout.getC(), boundaryFunction), z);
    }

    public static final Selection.AnchorInfo b(final SelectionLayout selectionLayout, final SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        final int i = selectionLayout.getA() ? selectableInfo.c : selectableInfo.d;
        int b = selectionLayout.getA() ? selectionLayout.getB() : selectionLayout.getC();
        int i2 = selectableInfo.b;
        TextLayoutResult textLayoutResult = selectableInfo.f;
        int i3 = selectableInfo.e;
        if (b != i2) {
            return selectableInfo.a(i);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.g;
        final Lazy lazyA = LazyKt.a(lazyThreadSafetyMode, new Function0<Integer>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(selectableInfo.f.g(i));
            }
        });
        final int i4 = selectionLayout.getA() ? selectableInfo.d : selectableInfo.c;
        Lazy lazyA2 = LazyKt.a(lazyThreadSafetyMode, new Function0<Selection.AnchorInfo>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue = ((Number) lazyA.getValue()).intValue();
                SelectionLayout selectionLayout2 = selectionLayout;
                boolean a = selectionLayout2.getA();
                boolean z = selectionLayout2.j() == CrossStatus.f;
                SelectableInfo selectableInfo2 = selectableInfo;
                TextLayoutResult textLayoutResult2 = selectableInfo2.f;
                int i5 = i;
                long jO = textLayoutResult2.o(i5);
                TextLayoutResult textLayoutResult3 = selectableInfo2.f;
                int i6 = TextRange.c;
                int iK = (int) (jO >> 32);
                int iG = textLayoutResult3.g(iK);
                int i7 = textLayoutResult3.b.f;
                if (iG != iIntValue) {
                    iK = iIntValue >= i7 ? textLayoutResult3.k(i7 - 1) : textLayoutResult3.k(iIntValue);
                }
                int iF = (int) (jO & 4294967295L);
                if (textLayoutResult3.g(iF) != iIntValue) {
                    iF = iIntValue >= i7 ? textLayoutResult3.f(i7 - 1, false) : textLayoutResult3.f(iIntValue, false);
                }
                int i8 = i4;
                if (iK == i8) {
                    return selectableInfo2.a(iF);
                }
                if (iF == i8) {
                    return selectableInfo2.a(iK);
                }
                if (!(a ^ z) ? i5 >= iK : i5 > iF) {
                    iK = iF;
                }
                return selectableInfo2.a(iK);
            }
        });
        if (selectableInfo.a != anchorInfo.c) {
            return (Selection.AnchorInfo) lazyA2.getValue();
        }
        if (i == i3) {
            return anchorInfo;
        }
        if (((Number) lazyA.getValue()).intValue() != textLayoutResult.g(i3)) {
            return (Selection.AnchorInfo) lazyA2.getValue();
        }
        int i5 = anchorInfo.b;
        long jO = textLayoutResult.o(i5);
        boolean a = selectionLayout.getA();
        if (i3 != -1) {
            if (i != i3) {
                if (!(a ^ (selectableInfo.b() == CrossStatus.f))) {
                }
            }
            return selectableInfo.a(i);
        }
        int i6 = TextRange.c;
        return (i5 == ((int) (jO >> 32)) || i5 == ((int) (jO & 4294967295L))) ? (Selection.AnchorInfo) lazyA2.getValue() : selectableInfo.a(i);
    }

    public static final Selection.AnchorInfo c(SelectableInfo selectableInfo, boolean z, boolean z2, int i, BoundaryFunction boundaryFunction) {
        long j;
        int i2 = z2 ? selectableInfo.c : selectableInfo.d;
        if (i != selectableInfo.b) {
            return selectableInfo.a(i2);
        }
        long jA = boundaryFunction.a(selectableInfo, i2);
        if (z ^ z2) {
            int i3 = TextRange.c;
            j = jA >> 32;
        } else {
            int i4 = TextRange.c;
            j = 4294967295L & jA;
        }
        return selectableInfo.a((int) j);
    }

    public static final Selection.AnchorInfo d(Selection.AnchorInfo anchorInfo, SelectableInfo selectableInfo, int i) {
        return new Selection.AnchorInfo(selectableInfo.f.a(i), i, anchorInfo.c);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public static final Selection e(Selection selection, SelectionLayout selectionLayout) {
        boolean z;
        boolean z2 = false;
        if (selection == null) {
            z = true;
        } else {
            Selection.AnchorInfo anchorInfo = selection.a;
            long j = anchorInfo.c;
            Selection.AnchorInfo anchorInfo2 = selection.b;
            if (j != anchorInfo2.c) {
                boolean z3 = selection.c;
                if ((z3 ? anchorInfo : anchorInfo2).b == 0) {
                    if (z3) {
                        anchorInfo = anchorInfo2;
                    }
                    if (selectionLayout.e().f.a.a.f.length() == anchorInfo.b) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.f = true;
                        selectionLayout.k(new Function1<SelectableInfo, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                if (((SelectableInfo) obj).f.a.a.f.length() > 0) {
                                    booleanRef.f = false;
                                }
                                return Unit.a;
                            }
                        });
                        z = booleanRef.f;
                    }
                }
            } else if (anchorInfo.b == anchorInfo2.b) {
                z = true;
            }
            z = false;
        }
        if (!z) {
            return selection;
        }
        String str = selectionLayout.getE().f.a.a.f;
        if (selectionLayout.a() > 1 || selectionLayout.getD() == null) {
            return selection;
        }
        if (str.length() == 0) {
            return selection;
        }
        SelectableInfo e = selectionLayout.getE();
        String str2 = e.f.a.a.f;
        int i = e.c;
        int length = str2.length();
        if (i == 0) {
            int iA = StringHelpers_androidKt.a(0, str2);
            return selectionLayout.getA() ? Selection.a(selection, d(selection.a, e, iA), null, true, 2) : Selection.a(selection, null, d(selection.b, e, iA), false, 1);
        }
        if (i == length) {
            int iB = StringHelpers_androidKt.b(length, str2);
            return selectionLayout.getA() ? Selection.a(selection, d(selection.a, e, iB), null, false, 2) : Selection.a(selection, null, d(selection.b, e, iB), true, 1);
        }
        Selection d = selectionLayout.getD();
        if (d != null && d.c) {
            z2 = true;
        }
        int iB2 = selectionLayout.getA() ^ z2 ? StringHelpers_androidKt.b(i, str2) : StringHelpers_androidKt.a(i, str2);
        return selectionLayout.getA() ? Selection.a(selection, d(selection.a, e, iB2), null, z2, 2) : Selection.a(selection, null, d(selection.b, e, iB2), z2, 1);
    }
}
