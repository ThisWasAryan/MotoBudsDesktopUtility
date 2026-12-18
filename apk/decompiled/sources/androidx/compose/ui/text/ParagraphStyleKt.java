package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParagraphStyleKt {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        a = TextUnit.c;
    }

    public static final ParagraphStyle a(ParagraphStyle paragraphStyle, int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion) {
        long j2;
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformParagraphStyle2 = platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = lineHeightStyle;
        int i5 = i3;
        int i6 = i4;
        if (i == Integer.MIN_VALUE || i == paragraphStyle.a) {
            if (TextUnitKt.c(j)) {
                j2 = j;
            } else {
                j2 = j;
                if (TextUnit.a(j2, paragraphStyle.c)) {
                }
            }
            if ((textIndent2 == null || textIndent2.equals(paragraphStyle.d)) && ((i2 == Integer.MIN_VALUE || i2 == paragraphStyle.b) && ((platformParagraphStyle2 == null || platformParagraphStyle2.equals(paragraphStyle.e)) && ((lineHeightStyle2 == null || lineHeightStyle2.equals(paragraphStyle.f)) && ((i5 == 0 || i5 == paragraphStyle.g) && ((i6 == Integer.MIN_VALUE || i6 == paragraphStyle.h) && (textMotion == null || textMotion.equals(paragraphStyle.i)))))))) {
                return paragraphStyle;
            }
        } else {
            j2 = j;
        }
        long j3 = TextUnitKt.c(j2) ? paragraphStyle.c : j2;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.d;
        }
        if (i == Integer.MIN_VALUE) {
            i = paragraphStyle.a;
        }
        int i7 = i2 == Integer.MIN_VALUE ? paragraphStyle.b : i2;
        PlatformParagraphStyle platformParagraphStyle3 = paragraphStyle.e;
        if (platformParagraphStyle3 != null && platformParagraphStyle2 == null) {
            platformParagraphStyle2 = platformParagraphStyle3;
        }
        if (lineHeightStyle2 == null) {
            lineHeightStyle2 = paragraphStyle.f;
        }
        if (i5 == 0) {
            i5 = paragraphStyle.g;
        }
        if (i6 == Integer.MIN_VALUE) {
            i6 = paragraphStyle.h;
        }
        return new ParagraphStyle(i, i7, j3, textIndent2, platformParagraphStyle2, lineHeightStyle2, i5, i6, textMotion == null ? paragraphStyle.i : textMotion);
    }
}
