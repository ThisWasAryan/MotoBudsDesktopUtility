package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.emoji2.text.EmojiCompat;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StringHelpers_androidKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final int a(int i, String str) {
        EmojiCompat emojiCompatA;
        Integer num = null;
        if (EmojiCompat.g()) {
            emojiCompatA = EmojiCompat.a();
            if (emojiCompatA.d() != 1) {
                emojiCompatA = null;
            }
        } else {
            emojiCompatA = null;
        }
        if (emojiCompatA != null) {
            int iB = emojiCompatA.b(i, str);
            Integer numValueOf = Integer.valueOf(iB);
            if (iB != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final int b(int i, String str) {
        EmojiCompat emojiCompatA;
        Integer num = null;
        if (EmojiCompat.g()) {
            emojiCompatA = EmojiCompat.a();
            if (emojiCompatA.d() != 1) {
                emojiCompatA = null;
            }
        } else {
            emojiCompatA = null;
        }
        if (emojiCompatA != null) {
            int iC = emojiCompatA.c(Math.max(0, i - 1), str);
            Integer numValueOf = Integer.valueOf(iC);
            if (iC != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }
}
