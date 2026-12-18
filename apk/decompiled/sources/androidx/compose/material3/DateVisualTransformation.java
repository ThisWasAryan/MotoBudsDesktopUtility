package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DateVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class DateVisualTransformation implements VisualTransformation {
    public final DateInputFormat f;
    public final int g;
    public final int h;
    public final int i;
    public final DateVisualTransformation$dateOffsetTranslator$1 j;

    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1] */
    public DateVisualTransformation(DateInputFormat dateInputFormat) {
        this.f = dateInputFormat;
        String str = dateInputFormat.a;
        char c = dateInputFormat.b;
        this.g = StringsKt.y(str, c, 0, 6);
        this.h = StringsKt.D(str, c, 0, 6);
        this.i = dateInputFormat.c.length();
        this.j = new OffsetMapping() { // from class: androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1
            @Override // androidx.compose.ui.text.input.OffsetMapping
            public final int a(int i) {
                DateVisualTransformation dateVisualTransformation = this.a;
                if (i <= dateVisualTransformation.g - 1) {
                    return i;
                }
                if (i <= dateVisualTransformation.h - 1) {
                    return i - 1;
                }
                int i2 = dateVisualTransformation.i;
                return i <= i2 + 1 ? i - 2 : i2;
            }

            @Override // androidx.compose.ui.text.input.OffsetMapping
            public final int b(int i) {
                DateVisualTransformation dateVisualTransformation = this.a;
                if (i < dateVisualTransformation.g) {
                    return i;
                }
                if (i < dateVisualTransformation.h) {
                    return i + 1;
                }
                int i2 = dateVisualTransformation.i;
                return i <= i2 ? i + 2 : i2 + 2;
            }
        };
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public final TransformedText f(AnnotatedString annotatedString) {
        int length = annotatedString.f.length();
        String strSubstring = annotatedString.f;
        int i = 0;
        int i2 = this.i;
        if (length > i2) {
            IntRange intRangeI = RangesKt.i(0, i2);
            strSubstring.getClass();
            intRangeI.getClass();
            strSubstring = strSubstring.substring(intRangeI.f, intRangeI.g + 1);
        }
        String string = "";
        int i3 = 0;
        while (i < strSubstring.length()) {
            int i4 = i3 + 1;
            string = string + strSubstring.charAt(i);
            if (i4 == this.g || i3 + 2 == this.h) {
                StringBuilder sbO = e3.o(string);
                sbO.append(this.f.b);
                string = sbO.toString();
            }
            i++;
            i3 = i4;
        }
        return new TransformedText(new AnnotatedString(6, string, null), this.j);
    }
}
