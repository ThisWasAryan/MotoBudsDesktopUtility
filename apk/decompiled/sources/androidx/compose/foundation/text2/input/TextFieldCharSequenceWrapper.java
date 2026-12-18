package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldCharSequenceWrapper;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TextFieldCharSequenceWrapper implements TextFieldCharSequence {
    public final CharSequence f;
    public final long g;
    public final TextRange h;

    public TextFieldCharSequenceWrapper(CharSequence charSequence, long j, TextRange textRange) {
        this.f = charSequence;
        this.g = TextRangeKt.b(j, charSequence.length());
        this.h = textRange != null ? new TextRange(TextRangeKt.b(textRange.a, charSequence.length())) : null;
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextRange getH() {
        return this.h;
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    public final boolean b(CharSequence charSequence) {
        return StringsKt.o(this.f, charSequence);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getG() {
        return this.g;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextFieldCharSequenceWrapper.class != obj.getClass()) {
            return false;
        }
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper = (TextFieldCharSequenceWrapper) obj;
        if (TextRange.b(this.g, textFieldCharSequenceWrapper.g) && Intrinsics.a(this.h, textFieldCharSequenceWrapper.h)) {
            return StringsKt.o(this.f, textFieldCharSequenceWrapper.f);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        int i = TextRange.c;
        int iB = l.b(iHashCode, 31, this.g);
        TextRange textRange = this.h;
        return iB + (textRange != null ? Long.hashCode(textRange.a) : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f.toString();
    }
}
