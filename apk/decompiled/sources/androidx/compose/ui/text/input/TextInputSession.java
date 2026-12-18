package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextInputSession;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextInputSession {
    public final TextInputService a;
    public final TextInputServiceAndroid b;

    public TextInputSession(TextInputService textInputService, TextInputServiceAndroid textInputServiceAndroid) {
        this.a = textInputService;
        this.b = textInputServiceAndroid;
    }

    public final void a(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        if (Intrinsics.a((TextInputSession) this.a.b.get(), this)) {
            TextInputServiceAndroid textInputServiceAndroid = this.b;
            InputMethodManagerImpl inputMethodManagerImpl = textInputServiceAndroid.b;
            ArrayList arrayList = textInputServiceAndroid.i;
            long j = textInputServiceAndroid.g.b;
            long j2 = textFieldValue2.b;
            TextRange textRange = textFieldValue2.c;
            boolean z = (TextRange.b(j, j2) && Intrinsics.a(textInputServiceAndroid.g.c, textRange)) ? false : true;
            textInputServiceAndroid.g = textFieldValue2;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                RecordingInputConnection recordingInputConnection = (RecordingInputConnection) ((WeakReference) arrayList.get(i)).get();
                if (recordingInputConnection != null) {
                    recordingInputConnection.d = textFieldValue2;
                }
            }
            CursorAnchorInfoController cursorAnchorInfoController = textInputServiceAndroid.l;
            cursorAnchorInfoController.i = null;
            cursorAnchorInfoController.k = null;
            cursorAnchorInfoController.j = null;
            cursorAnchorInfoController.l = CursorAnchorInfoController$invalidate$1.g;
            cursorAnchorInfoController.m = null;
            cursorAnchorInfoController.n = null;
            if (Intrinsics.a(textFieldValue, textFieldValue2)) {
                if (z) {
                    int iF = TextRange.f(j2);
                    int iE = TextRange.e(j2);
                    TextRange textRange2 = textInputServiceAndroid.g.c;
                    int iF2 = textRange2 != null ? TextRange.f(textRange2.a) : -1;
                    TextRange textRange3 = textInputServiceAndroid.g.c;
                    inputMethodManagerImpl.a(iF, iE, iF2, textRange3 != null ? TextRange.e(textRange3.a) : -1);
                    return;
                }
                return;
            }
            if (textFieldValue != null && (!Intrinsics.a(textFieldValue.a.f, textFieldValue2.a.f) || (TextRange.b(textFieldValue.b, j2) && !Intrinsics.a(textFieldValue.c, textRange)))) {
                ((android.view.inputmethod.InputMethodManager) inputMethodManagerImpl.b.getValue()).restartInput(inputMethodManagerImpl.a);
                return;
            }
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                RecordingInputConnection recordingInputConnection2 = (RecordingInputConnection) ((WeakReference) arrayList.get(i2)).get();
                if (recordingInputConnection2 != null) {
                    TextFieldValue textFieldValue3 = textInputServiceAndroid.g;
                    if (recordingInputConnection2.h) {
                        recordingInputConnection2.d = textFieldValue3;
                        if (recordingInputConnection2.f) {
                            ((android.view.inputmethod.InputMethodManager) inputMethodManagerImpl.b.getValue()).updateExtractedText(inputMethodManagerImpl.a, recordingInputConnection2.e, InputState_androidKt.a(textFieldValue3));
                        }
                        TextRange textRange4 = textFieldValue3.c;
                        long j3 = textFieldValue3.b;
                        int iF3 = textRange4 != null ? TextRange.f(textRange4.a) : -1;
                        TextRange textRange5 = textFieldValue3.c;
                        inputMethodManagerImpl.a(TextRange.f(j3), TextRange.e(j3), iF3, textRange5 != null ? TextRange.e(textRange5.a) : -1);
                    }
                }
            }
        }
    }
}
