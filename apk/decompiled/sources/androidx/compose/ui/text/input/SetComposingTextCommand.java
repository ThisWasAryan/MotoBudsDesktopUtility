package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/SetComposingTextCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SetComposingTextCommand implements EditCommand {
    public final AnnotatedString a;
    public final int b;

    public SetComposingTextCommand(String str, int i) {
        this.a = new AnnotatedString(6, str, null);
        this.b = i;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void a(EditingBuffer editingBuffer) {
        boolean zE = editingBuffer.e();
        AnnotatedString annotatedString = this.a;
        if (zE) {
            int i = editingBuffer.d;
            int i2 = editingBuffer.e;
            String str = annotatedString.f;
            String str2 = annotatedString.f;
            editingBuffer.f(str, i, i2);
            if (str2.length() > 0) {
                editingBuffer.g(i, str2.length() + i);
            }
        } else {
            int i3 = editingBuffer.b;
            int i4 = editingBuffer.c;
            String str3 = annotatedString.f;
            String str4 = annotatedString.f;
            editingBuffer.f(str3, i3, i4);
            if (str4.length() > 0) {
                editingBuffer.g(i3, str4.length() + i3);
            }
        }
        int iD = editingBuffer.d();
        int i5 = this.b;
        int iC = RangesKt.c(i5 > 0 ? (iD + i5) - 1 : (iD + i5) - annotatedString.f.length(), 0, editingBuffer.a.a());
        editingBuffer.h(iC, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetComposingTextCommand)) {
            return false;
        }
        SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) obj;
        return Intrinsics.a(this.a.f, setComposingTextCommand.a.f) && this.b == setComposingTextCommand.b;
    }

    public final int hashCode() {
        return (this.a.f.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.f);
        sb.append("', newCursorPosition=");
        return l.n(sb, this.b, ')');
    }
}
