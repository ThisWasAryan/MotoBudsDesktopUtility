package androidx.compose.foundation.text2.input.internal;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import defpackage.j;
import defpackage.wa;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StatelessInputConnection;", "Landroid/view/inputmethod/InputConnection;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StatelessInputConnection implements InputConnection {
    public final AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1 a;
    public int b;
    public final MutableVector c = new MutableVector(new Function1[16]);

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$finishComposingText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class C01591 extends Lambda implements Function1<EditingBuffer, Unit> {
        public static final C01591 g = new C01591(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            ((EditingBuffer) obj).b();
            return Unit.a;
        }
    }

    public StatelessInputConnection(AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1 androidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1) {
        this.a = androidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1;
    }

    public final void b(Function1 function1) {
        this.b++;
        try {
            this.c.c(function1);
        } finally {
            c();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.b++;
        return true;
    }

    public final boolean c() {
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            MutableVector mutableVector = this.c;
            if (mutableVector.n()) {
                Function1<EditingBuffer, Unit> function1 = new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$endBatchEditInternal$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        EditingBuffer editingBuffer = (EditingBuffer) obj;
                        MutableVector mutableVector2 = this.g.c;
                        int i2 = mutableVector2.h;
                        if (i2 > 0) {
                            Object[] objArr = mutableVector2.f;
                            int i3 = 0;
                            do {
                                ((Function1) objArr[i3]).i(editingBuffer);
                                i3++;
                            } while (i3 < i2);
                        }
                        return Unit.a;
                    }
                };
                TransformedTextFieldState transformedTextFieldState = this.a.a;
                TextFieldState textFieldState = transformedTextFieldState.a;
                InputTransformation inputTransformation = transformedTextFieldState.b;
                TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
                textFieldState.b.b.e();
                function1.i(textFieldState.b);
                if (textFieldState.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) || !Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
                    TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, false, TextFieldEditUndoBehavior.f);
                }
                mutableVector.h();
            }
        }
        return this.b > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.c.h();
        this.b = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(final CharSequence charSequence, final int i) {
        Objects.toString(charSequence);
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.commitText.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                EditCommandKt.a((EditingBuffer) obj, String.valueOf(charSequence), i);
                return Unit.a;
            }
        });
        return true;
    }

    public final void d(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(final int i, final int i2) {
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.deleteSurroundingText.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                EditingBuffer editingBuffer = (EditingBuffer) obj;
                int i3 = i;
                int i4 = i2;
                if (i3 < 0 || i4 < 0) {
                    j.v(wa.d(i3, i4, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively."));
                    return null;
                }
                int i5 = editingBuffer.d;
                PartialGapBuffer partialGapBuffer = editingBuffer.a;
                int length = i5 + i4;
                if (((i4 ^ length) & (i5 ^ length)) < 0) {
                    length = partialGapBuffer.length();
                }
                editingBuffer.c(editingBuffer.d, Math.min(length, partialGapBuffer.length()));
                int i6 = editingBuffer.c;
                int i7 = i6 - i3;
                if (((i6 ^ i7) & (i3 ^ i6)) < 0) {
                    i7 = 0;
                }
                editingBuffer.c(Math.max(0, i7), editingBuffer.c);
                return Unit.a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int i, final int i2) {
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.deleteSurroundingTextInCodePoints.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0034  */
            /* JADX WARN: Code duplicated, block: B:27:0x006b  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                EditingBuffer editingBuffer = (EditingBuffer) obj;
                int i3 = i;
                int i4 = i2;
                if (i3 < 0 || i4 < 0) {
                    j.v(wa.d(i3, i4, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively."));
                    return null;
                }
                int i5 = 0;
                for (int i6 = 0; i6 < i3; i6++) {
                    int i7 = i5 + 1;
                    int i8 = editingBuffer.c;
                    PartialGapBuffer partialGapBuffer = editingBuffer.a;
                    if (i8 > i7) {
                        char cCharAt = partialGapBuffer.charAt((i8 - i7) - 1);
                        char cCharAt2 = partialGapBuffer.charAt(editingBuffer.c - i7);
                        if (Character.isHighSurrogate(cCharAt) && Character.isLowSurrogate(cCharAt2)) {
                            i5 += 2;
                        } else {
                            i5 = i7;
                        }
                    } else {
                        i5 = i7;
                    }
                    if (i5 == editingBuffer.c) {
                        break;
                    }
                }
                int i9 = 0;
                for (int i10 = 0; i10 < i4; i10++) {
                    int i11 = i9 + 1;
                    int i12 = editingBuffer.d;
                    PartialGapBuffer partialGapBuffer2 = editingBuffer.a;
                    if (i12 + i11 < partialGapBuffer2.length()) {
                        char cCharAt3 = partialGapBuffer2.charAt((editingBuffer.d + i11) - 1);
                        char cCharAt4 = partialGapBuffer2.charAt(editingBuffer.d + i11);
                        if (Character.isHighSurrogate(cCharAt3) && Character.isLowSurrogate(cCharAt4)) {
                            i9 += 2;
                        } else {
                            i9 = i11;
                        }
                    } else {
                        i9 = i11;
                    }
                    if (editingBuffer.d + i9 == partialGapBuffer2.length()) {
                        break;
                    }
                }
                int i13 = editingBuffer.d;
                editingBuffer.c(i13, i9 + i13);
                int i14 = editingBuffer.c;
                editingBuffer.c(i14 - i5, i14);
                return Unit.a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return c();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        b(C01591.g);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        TransformedTextFieldState transformedTextFieldState = this.a.a;
        return TextUtils.getCapsMode(transformedTextFieldState.c(), TextRange.f(transformedTextFieldState.c().getG()), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        Objects.toString(extractedTextRequest);
        TextFieldCharSequence textFieldCharSequenceC = this.a.a.c();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldCharSequenceC;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldCharSequenceC.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.f(textFieldCharSequenceC.getG());
        extractedText.selectionEnd = TextRange.e(textFieldCharSequenceC.getG());
        extractedText.flags = !StringsKt.n(textFieldCharSequenceC, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        TransformedTextFieldState transformedTextFieldState = this.a.a;
        if (TextRange.c(transformedTextFieldState.c().getG())) {
            return null;
        }
        TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState.c();
        return textFieldCharSequenceC.subSequence(TextRange.f(textFieldCharSequenceC.getG()), TextRange.e(textFieldCharSequenceC.getG())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        TextFieldCharSequence textFieldCharSequenceC = this.a.a.c();
        return textFieldCharSequenceC.subSequence(TextRange.e(textFieldCharSequenceC.getG()), Math.min(TextRange.e(textFieldCharSequenceC.getG()) + i, textFieldCharSequenceC.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        TextFieldCharSequence textFieldCharSequenceC = this.a.a.c();
        return textFieldCharSequenceC.subSequence(Math.max(0, TextRange.f(textFieldCharSequenceC.getG()) - i), TextRange.f(textFieldCharSequenceC.getG())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        switch (i) {
            case R.id.selectAll:
                b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.performContextMenuAction.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        ((EditingBuffer) obj).h(0, StatelessInputConnection.this.a.a.c().length());
                        return Unit.a;
                    }
                });
                break;
            case R.id.cut:
                d(277);
                break;
            case R.id.copy:
                d(278);
                break;
            case R.id.paste:
                d(279);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0006  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        if (i != 0) {
            switch (i) {
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 6;
                    break;
                case 6:
                    i2 = 7;
                    break;
                case 7:
                    i2 = 5;
                    break;
                default:
                    i2 = 1;
                    break;
            }
        } else {
            i2 = 1;
        }
        Function1 function1 = this.a.c;
        if (function1 != null) {
            function1.i(new ImeAction(i2));
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        this.a.b.sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(final int i, final int i2) {
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setComposingRegion.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                EditingBuffer editingBuffer = (EditingBuffer) obj;
                boolean z = editingBuffer.e != -1;
                PartialGapBuffer partialGapBuffer = editingBuffer.a;
                if (z) {
                    editingBuffer.b();
                }
                int iC = RangesKt.c(i, 0, partialGapBuffer.length());
                int iC2 = RangesKt.c(i2, 0, partialGapBuffer.length());
                if (iC != iC2) {
                    if (iC < iC2) {
                        editingBuffer.g(iC, iC2);
                    } else {
                        editingBuffer.g(iC2, iC);
                    }
                }
                return Unit.a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(final CharSequence charSequence, final int i) {
        Objects.toString(charSequence);
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setComposingText.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                EditingBuffer editingBuffer = (EditingBuffer) obj;
                String strValueOf = String.valueOf(charSequence);
                int i2 = editingBuffer.e;
                if (i2 != -1) {
                    editingBuffer.f(i2, editingBuffer.f, strValueOf);
                    if (strValueOf.length() > 0) {
                        editingBuffer.g(i2, strValueOf.length() + i2);
                    }
                } else {
                    int i3 = editingBuffer.c;
                    editingBuffer.f(i3, editingBuffer.d, strValueOf);
                    if (strValueOf.length() > 0) {
                        editingBuffer.g(i3, strValueOf.length() + i3);
                    }
                }
                int i4 = editingBuffer.c;
                int i5 = editingBuffer.d;
                int i6 = i4 == i5 ? i5 : -1;
                int i7 = i;
                int iC = RangesKt.c(i7 > 0 ? (i6 + i7) - 1 : (i6 + i7) - strValueOf.length(), 0, editingBuffer.a.length());
                editingBuffer.h(iC, iC);
                return Unit.a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(final int i, final int i2) {
        b(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setSelection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ((EditingBuffer) obj).h(i, i2);
                return Unit.a;
            }
        });
        return true;
    }
}
