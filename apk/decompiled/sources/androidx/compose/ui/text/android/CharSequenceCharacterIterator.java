package androidx.compose.ui.text.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import java.text.CharacterIterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/android/CharSequenceCharacterIterator;", "Ljava/lang/Object;", "Ljava/text/CharacterIterator;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CharSequenceCharacterIterator implements CharacterIterator {
    public final CharSequence f;
    public final int g;
    public int h = 0;

    public CharSequenceCharacterIterator(CharSequence charSequence, int i) {
        this.f = charSequence;
        this.g = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.h;
        if (i == this.g) {
            return (char) 65535;
        }
        return this.f.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.h = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.g;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.h;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.g;
        if (i == 0) {
            this.h = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.h = i2;
        return this.f.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.h + 1;
        this.h = i;
        int i2 = this.g;
        if (i < i2) {
            return this.f.charAt(i);
        }
        this.h = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.h;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.h = i2;
        return this.f.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.g || i < 0) {
            j.x("invalid position");
            return (char) 0;
        }
        this.h = i;
        return current();
    }
}
