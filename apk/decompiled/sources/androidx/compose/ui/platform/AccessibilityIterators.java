package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators;", "", "AbstractTextSegmentIterator", "CharacterTextSegmentIterator", "LineTextSegmentIterator", "PageTextSegmentIterator", "ParagraphTextSegmentIterator", "TextSegmentIterator", "WordTextSegmentIterator", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AccessibilityIterators {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static abstract class AbstractTextSegmentIterator implements TextSegmentIterator {
        public String a;
        public final int[] b = new int[2];

        public final int[] c(int i, int i2) {
            if (i < 0 || i2 < 0 || i == i2) {
                return null;
            }
            int[] iArr = this.b;
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        }

        public final String d() {
            String str = this.a;
            if (str != null) {
                return str;
            }
            Intrinsics.f("text");
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static class CharacterTextSegmentIterator extends AbstractTextSegmentIterator {
        public static CharacterTextSegmentIterator d;
        public BreakIterator c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator$Companion;", "", "Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] a(int i) {
            int length = d().length();
            if (length <= 0 || i >= length) {
                return null;
            }
            if (i < 0) {
                i = 0;
            }
            do {
                BreakIterator breakIterator = this.c;
                if (breakIterator == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                boolean zIsBoundary = breakIterator.isBoundary(i);
                BreakIterator breakIterator2 = this.c;
                if (zIsBoundary) {
                    if (breakIterator2 == null) {
                        Intrinsics.f("impl");
                        throw null;
                    }
                    int iFollowing = breakIterator2.following(i);
                    if (iFollowing == -1) {
                        return null;
                    }
                    return c(i, iFollowing);
                }
                if (breakIterator2 == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                i = breakIterator2.following(i);
            } while (i != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] b(int i) {
            int length = d().length();
            if (length <= 0 || i <= 0) {
                return null;
            }
            if (i > length) {
                i = length;
            }
            do {
                BreakIterator breakIterator = this.c;
                if (breakIterator == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                boolean zIsBoundary = breakIterator.isBoundary(i);
                BreakIterator breakIterator2 = this.c;
                if (zIsBoundary) {
                    if (breakIterator2 == null) {
                        Intrinsics.f("impl");
                        throw null;
                    }
                    int iPreceding = breakIterator2.preceding(i);
                    if (iPreceding == -1) {
                        return null;
                    }
                    return c(iPreceding, i);
                }
                if (breakIterator2 == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                i = breakIterator2.preceding(i);
            } while (i != -1);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class LineTextSegmentIterator extends AbstractTextSegmentIterator {
        public static LineTextSegmentIterator d;
        public TextLayoutResult c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator$Companion;", "", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionEnd", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionStart", "Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "lineInstance", "Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] a(int i) {
            int iG;
            if (d().length() > 0 && i < d().length()) {
                TextLayoutResult textLayoutResult = this.c;
                ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.g;
                if (i < 0) {
                    if (textLayoutResult == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    iG = textLayoutResult.g(0);
                } else {
                    if (textLayoutResult == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    int iG2 = textLayoutResult.g(i);
                    iG = e(iG2, resolvedTextDirection) == i ? iG2 : iG2 + 1;
                }
                TextLayoutResult textLayoutResult2 = this.c;
                if (textLayoutResult2 == null) {
                    Intrinsics.f("layoutResult");
                    throw null;
                }
                if (iG < textLayoutResult2.b.f) {
                    return c(e(iG, resolvedTextDirection), e(iG, ResolvedTextDirection.f) + 1);
                }
            }
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] b(int i) {
            int iG;
            if (d().length() <= 0 || i <= 0) {
                return null;
            }
            int length = d().length();
            TextLayoutResult textLayoutResult = this.c;
            ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.f;
            if (i > length) {
                if (textLayoutResult == null) {
                    Intrinsics.f("layoutResult");
                    throw null;
                }
                iG = textLayoutResult.g(d().length());
            } else {
                if (textLayoutResult == null) {
                    Intrinsics.f("layoutResult");
                    throw null;
                }
                int iG2 = textLayoutResult.g(i);
                iG = e(iG2, resolvedTextDirection) + 1 == i ? iG2 : iG2 - 1;
            }
            if (iG < 0) {
                return null;
            }
            return c(e(iG, ResolvedTextDirection.g), e(iG, resolvedTextDirection) + 1);
        }

        public final int e(int i, ResolvedTextDirection resolvedTextDirection) {
            TextLayoutResult textLayoutResult = this.c;
            if (textLayoutResult == null) {
                Intrinsics.f("layoutResult");
                throw null;
            }
            int iK = textLayoutResult.k(i);
            TextLayoutResult textLayoutResult2 = this.c;
            if (textLayoutResult2 == null) {
                Intrinsics.f("layoutResult");
                throw null;
            }
            ResolvedTextDirection resolvedTextDirectionM = textLayoutResult2.m(iK);
            TextLayoutResult textLayoutResult3 = this.c;
            if (resolvedTextDirection != resolvedTextDirectionM) {
                if (textLayoutResult3 != null) {
                    return textLayoutResult3.k(i);
                }
                Intrinsics.f("layoutResult");
                throw null;
            }
            if (textLayoutResult3 != null) {
                return textLayoutResult3.f(i, false) - 1;
            }
            Intrinsics.f("layoutResult");
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class PageTextSegmentIterator extends AbstractTextSegmentIterator {
        public static PageTextSegmentIterator e;
        public TextLayoutResult c;
        public SemanticsNode d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator$Companion;", "", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionEnd", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionStart", "Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "pageInstance", "Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] a(int i) {
            int iH;
            if (d().length() > 0 && i < d().length()) {
                try {
                    SemanticsNode semanticsNode = this.d;
                    if (semanticsNode == null) {
                        Intrinsics.f("node");
                        throw null;
                    }
                    int iB = MathKt.b(semanticsNode.e().d());
                    if (i <= 0) {
                        i = 0;
                    }
                    TextLayoutResult textLayoutResult = this.c;
                    if (textLayoutResult == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    int iG = textLayoutResult.g(i);
                    TextLayoutResult textLayoutResult2 = this.c;
                    if (textLayoutResult2 == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    float fL = textLayoutResult2.l(iG) + iB;
                    TextLayoutResult textLayoutResult3 = this.c;
                    if (textLayoutResult3 == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    float fL2 = textLayoutResult3.l(textLayoutResult3.b.f - 1);
                    TextLayoutResult textLayoutResult4 = this.c;
                    if (fL < fL2) {
                        if (textLayoutResult4 == null) {
                            Intrinsics.f("layoutResult");
                            throw null;
                        }
                        iH = textLayoutResult4.h(fL);
                    } else {
                        if (textLayoutResult4 == null) {
                            Intrinsics.f("layoutResult");
                            throw null;
                        }
                        iH = textLayoutResult4.b.f;
                    }
                    return c(i, e(iH - 1, ResolvedTextDirection.f) + 1);
                } catch (IllegalStateException unused) {
                }
            }
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] b(int i) {
            int iH;
            if (d().length() <= 0 || i <= 0) {
                return null;
            }
            try {
                SemanticsNode semanticsNode = this.d;
                if (semanticsNode == null) {
                    Intrinsics.f("node");
                    throw null;
                }
                int iB = MathKt.b(semanticsNode.e().d());
                int length = d().length();
                if (length <= i) {
                    i = length;
                }
                TextLayoutResult textLayoutResult = this.c;
                if (textLayoutResult == null) {
                    Intrinsics.f("layoutResult");
                    throw null;
                }
                int iG = textLayoutResult.g(i);
                TextLayoutResult textLayoutResult2 = this.c;
                if (textLayoutResult2 == null) {
                    Intrinsics.f("layoutResult");
                    throw null;
                }
                float fL = textLayoutResult2.l(iG) - iB;
                if (fL > 0.0f) {
                    TextLayoutResult textLayoutResult3 = this.c;
                    if (textLayoutResult3 == null) {
                        Intrinsics.f("layoutResult");
                        throw null;
                    }
                    iH = textLayoutResult3.h(fL);
                } else {
                    iH = 0;
                }
                if (i == d().length() && iH < iG) {
                    iH++;
                }
                return c(e(iH, ResolvedTextDirection.g), i);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        public final int e(int i, ResolvedTextDirection resolvedTextDirection) {
            TextLayoutResult textLayoutResult = this.c;
            if (textLayoutResult == null) {
                Intrinsics.f("layoutResult");
                throw null;
            }
            int iK = textLayoutResult.k(i);
            TextLayoutResult textLayoutResult2 = this.c;
            if (textLayoutResult2 == null) {
                Intrinsics.f("layoutResult");
                throw null;
            }
            ResolvedTextDirection resolvedTextDirectionM = textLayoutResult2.m(iK);
            TextLayoutResult textLayoutResult3 = this.c;
            if (resolvedTextDirection != resolvedTextDirectionM) {
                if (textLayoutResult3 != null) {
                    return textLayoutResult3.k(i);
                }
                Intrinsics.f("layoutResult");
                throw null;
            }
            if (textLayoutResult3 != null) {
                return textLayoutResult3.f(i, false) - 1;
            }
            Intrinsics.f("layoutResult");
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class ParagraphTextSegmentIterator extends AbstractTextSegmentIterator {
        public static ParagraphTextSegmentIterator c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator$Companion;", "", "Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] a(int i) {
            int length = d().length();
            if (length <= 0 || i >= length) {
                return null;
            }
            if (i < 0) {
                i = 0;
            }
            while (i < length && d().charAt(i) == '\n' && (d().charAt(i) == '\n' || (i != 0 && d().charAt(i - 1) != '\n'))) {
                i++;
            }
            if (i >= length) {
                return null;
            }
            int i2 = i + 1;
            while (i2 < length && !e(i2)) {
                i2++;
            }
            return c(i, i2);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] b(int i) {
            int length = d().length();
            if (length <= 0 || i <= 0) {
                return null;
            }
            if (i > length) {
                i = length;
            }
            while (i > 0 && d().charAt(i - 1) == '\n' && !e(i)) {
                i--;
            }
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            while (i2 > 0 && (d().charAt(i2) == '\n' || (i2 != 0 && d().charAt(i2 - 1) != '\n'))) {
                i2--;
            }
            return c(i2, i);
        }

        public final boolean e(int i) {
            if (i <= 0 || d().charAt(i - 1) == '\n') {
                return false;
            }
            return i == d().length() || d().charAt(i) == '\n';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface TextSegmentIterator {
        int[] a(int i);

        int[] b(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class WordTextSegmentIterator extends AbstractTextSegmentIterator {
        public static WordTextSegmentIterator d;
        public BreakIterator c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator$Companion;", "", "Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] a(int i) {
            if (d().length() > 0 && i < d().length()) {
                if (i < 0) {
                    i = 0;
                }
                while (!f(i) && (!f(i) || (i != 0 && f(i - 1)))) {
                    BreakIterator breakIterator = this.c;
                    if (breakIterator == null) {
                        Intrinsics.f("impl");
                        throw null;
                    }
                    i = breakIterator.following(i);
                    if (i == -1) {
                    }
                }
                BreakIterator breakIterator2 = this.c;
                if (breakIterator2 == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                int iFollowing = breakIterator2.following(i);
                if (iFollowing != -1 && e(iFollowing)) {
                    return c(i, iFollowing);
                }
            }
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] b(int i) {
            int length = d().length();
            if (length > 0 && i > 0) {
                if (i > length) {
                    i = length;
                }
                while (i > 0 && !f(i - 1) && !e(i)) {
                    BreakIterator breakIterator = this.c;
                    if (breakIterator == null) {
                        Intrinsics.f("impl");
                        throw null;
                    }
                    i = breakIterator.preceding(i);
                    if (i == -1) {
                    }
                }
                BreakIterator breakIterator2 = this.c;
                if (breakIterator2 == null) {
                    Intrinsics.f("impl");
                    throw null;
                }
                int iPreceding = breakIterator2.preceding(i);
                if (iPreceding != -1 && f(iPreceding) && (iPreceding == 0 || !f(iPreceding - 1))) {
                    return c(iPreceding, i);
                }
            }
            return null;
        }

        public final boolean e(int i) {
            if (i <= 0 || !f(i - 1)) {
                return false;
            }
            return i == d().length() || !f(i);
        }

        public final boolean f(int i) {
            if (i < 0 || i >= d().length()) {
                return false;
            }
            return Character.isLetterOrDigit(d().codePointAt(i));
        }
    }
}
