package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
final class EmojiTextWatcher implements TextWatcher {
    public final EditText f;
    public EmojiCompat.InitCallback g;
    public boolean h = true;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class InitCallbackImpl extends EmojiCompat.InitCallback {
        public final WeakReference a;

        public InitCallbackImpl(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void b() throws Throwable {
            EmojiTextWatcher.a((EditText) this.a.get(), 1);
        }
    }

    public EmojiTextWatcher(EditText editText) {
        this.f = editText;
    }

    public static void a(EditText editText, int i) throws Throwable {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat emojiCompatA = EmojiCompat.a();
            if (editableText == null) {
                length = 0;
            } else {
                emojiCompatA.getClass();
                length = editableText.length();
            }
            emojiCompatA.j(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.f;
        if (!editText.isInEditMode() && this.h && EmojiCompat.g() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iD = EmojiCompat.a().d();
            if (iD != 0) {
                if (iD == 1) {
                    EmojiCompat.a().j(i, i3 + i, (Spannable) charSequence);
                    return;
                } else if (iD != 3) {
                    return;
                }
            }
            EmojiCompat emojiCompatA = EmojiCompat.a();
            if (this.g == null) {
                this.g = new InitCallbackImpl(editText);
            }
            emojiCompatA.k(this.g);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
