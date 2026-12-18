package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.CrossStatus;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustmentKt;
import androidx.compose.foundation.text.selection.SelectionLayout;
import defpackage.gc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bà\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface SelectionAdjustment {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final gc a;
        public static final gc b;
        public static final a c;
        public static final a d;
        public static final a e;

        /* JADX WARN: Type inference failed for: r0v0, types: [gc] */
        /* JADX WARN: Type inference failed for: r0v1, types: [gc] */
        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.selection.a] */
        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.foundation.text.selection.a] */
        /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.foundation.text.selection.a] */
        static {
            final int i = 0;
            a = new SelectionAdjustment() { // from class: gc
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection a(SelectionLayout selectionLayout) {
                    int i2 = i;
                    CrossStatus crossStatus = CrossStatus.f;
                    switch (i2) {
                        case 0:
                            return new Selection(selectionLayout.l().a(selectionLayout.l().c), selectionLayout.i().a(selectionLayout.i().d), selectionLayout.j() == crossStatus);
                        default:
                            return SelectionAdjustmentKt.e(new Selection(selectionLayout.l().a(selectionLayout.l().c), selectionLayout.i().a(selectionLayout.i().d), selectionLayout.j() == crossStatus), selectionLayout);
                    }
                }
            };
            final int i2 = 1;
            b = new SelectionAdjustment() { // from class: gc
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection a(SelectionLayout selectionLayout) {
                    int i3 = i2;
                    CrossStatus crossStatus = CrossStatus.f;
                    switch (i3) {
                        case 0:
                            return new Selection(selectionLayout.l().a(selectionLayout.l().c), selectionLayout.i().a(selectionLayout.i().d), selectionLayout.j() == crossStatus);
                        default:
                            return SelectionAdjustmentKt.e(new Selection(selectionLayout.l().a(selectionLayout.l().c), selectionLayout.i().a(selectionLayout.i().d), selectionLayout.j() == crossStatus), selectionLayout);
                    }
                }
            };
            final int i3 = 0;
            c = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection a(SelectionLayout selectionLayout) {
                    Selection.AnchorInfo anchorInfoB;
                    Selection.AnchorInfo anchorInfoB2;
                    int i4 = i3;
                    SelectionAdjustment$Companion$Word$1$1 selectionAdjustment$Companion$Word$1$1 = SelectionAdjustment$Companion$Word$1$1.a;
                    switch (i4) {
                        case 0:
                            return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                        case 1:
                            return SelectionAdjustmentKt.a(selectionLayout, SelectionAdjustment$Companion$Paragraph$1$1.a);
                        default:
                            Selection selectionD = selectionLayout.d();
                            if (selectionD == null) {
                                return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                            }
                            Selection.AnchorInfo anchorInfo = selectionD.b;
                            Selection.AnchorInfo anchorInfo2 = selectionD.a;
                            if (selectionLayout.b()) {
                                anchorInfoB2 = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.l(), anchorInfo2);
                                anchorInfoB = anchorInfo;
                                anchorInfo = anchorInfo2;
                                anchorInfo2 = anchorInfoB2;
                            } else {
                                anchorInfoB = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.i(), anchorInfo);
                                anchorInfoB2 = anchorInfoB;
                            }
                            if (Intrinsics.a(anchorInfoB2, anchorInfo)) {
                                return selectionD;
                            }
                            return SelectionAdjustmentKt.e(new Selection(anchorInfo2, anchorInfoB, selectionLayout.j() == CrossStatus.f || (selectionLayout.j() == CrossStatus.h && anchorInfo2.b > anchorInfoB.b)), selectionLayout);
                    }
                }
            };
            final int i4 = 1;
            d = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection a(SelectionLayout selectionLayout) {
                    Selection.AnchorInfo anchorInfoB;
                    Selection.AnchorInfo anchorInfoB2;
                    int i5 = i4;
                    SelectionAdjustment$Companion$Word$1$1 selectionAdjustment$Companion$Word$1$1 = SelectionAdjustment$Companion$Word$1$1.a;
                    switch (i5) {
                        case 0:
                            return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                        case 1:
                            return SelectionAdjustmentKt.a(selectionLayout, SelectionAdjustment$Companion$Paragraph$1$1.a);
                        default:
                            Selection selectionD = selectionLayout.d();
                            if (selectionD == null) {
                                return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                            }
                            Selection.AnchorInfo anchorInfo = selectionD.b;
                            Selection.AnchorInfo anchorInfo2 = selectionD.a;
                            if (selectionLayout.b()) {
                                anchorInfoB2 = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.l(), anchorInfo2);
                                anchorInfoB = anchorInfo;
                                anchorInfo = anchorInfo2;
                                anchorInfo2 = anchorInfoB2;
                            } else {
                                anchorInfoB = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.i(), anchorInfo);
                                anchorInfoB2 = anchorInfoB;
                            }
                            if (Intrinsics.a(anchorInfoB2, anchorInfo)) {
                                return selectionD;
                            }
                            return SelectionAdjustmentKt.e(new Selection(anchorInfo2, anchorInfoB, selectionLayout.j() == CrossStatus.f || (selectionLayout.j() == CrossStatus.h && anchorInfo2.b > anchorInfoB.b)), selectionLayout);
                    }
                }
            };
            final int i5 = 2;
            e = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection a(SelectionLayout selectionLayout) {
                    Selection.AnchorInfo anchorInfoB;
                    Selection.AnchorInfo anchorInfoB2;
                    int i6 = i5;
                    SelectionAdjustment$Companion$Word$1$1 selectionAdjustment$Companion$Word$1$1 = SelectionAdjustment$Companion$Word$1$1.a;
                    switch (i6) {
                        case 0:
                            return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                        case 1:
                            return SelectionAdjustmentKt.a(selectionLayout, SelectionAdjustment$Companion$Paragraph$1$1.a);
                        default:
                            Selection selectionD = selectionLayout.d();
                            if (selectionD == null) {
                                return SelectionAdjustmentKt.a(selectionLayout, selectionAdjustment$Companion$Word$1$1);
                            }
                            Selection.AnchorInfo anchorInfo = selectionD.b;
                            Selection.AnchorInfo anchorInfo2 = selectionD.a;
                            if (selectionLayout.b()) {
                                anchorInfoB2 = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.l(), anchorInfo2);
                                anchorInfoB = anchorInfo;
                                anchorInfo = anchorInfo2;
                                anchorInfo2 = anchorInfoB2;
                            } else {
                                anchorInfoB = SelectionAdjustmentKt.b(selectionLayout, selectionLayout.i(), anchorInfo);
                                anchorInfoB2 = anchorInfoB;
                            }
                            if (Intrinsics.a(anchorInfoB2, anchorInfo)) {
                                return selectionD;
                            }
                            return SelectionAdjustmentKt.e(new Selection(anchorInfo2, anchorInfoB, selectionLayout.j() == CrossStatus.f || (selectionLayout.j() == CrossStatus.h && anchorInfo2.b > anchorInfoB.b)), selectionLayout);
                    }
                }
            };
        }
    }

    Selection a(SelectionLayout selectionLayout);
}
