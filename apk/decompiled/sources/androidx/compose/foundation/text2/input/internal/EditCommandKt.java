package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EditCommandKt {
    public static final void a(EditingBuffer editingBuffer, String str, int i) {
        int i2 = editingBuffer.e;
        if (i2 != -1) {
            editingBuffer.f(i2, editingBuffer.f, str);
        } else {
            editingBuffer.f(editingBuffer.c, editingBuffer.d, str);
        }
        int i3 = editingBuffer.c;
        int i4 = editingBuffer.d;
        int i5 = i3 == i4 ? i4 : -1;
        int iC = RangesKt.c(i > 0 ? (i5 + i) - 1 : (i5 + i) - str.length(), 0, editingBuffer.a.length());
        editingBuffer.h(iC, iC);
    }
}
