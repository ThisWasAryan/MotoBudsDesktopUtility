package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.e3;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/EditProcessor;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EditProcessor {
    public TextFieldValue a;
    public EditingBuffer b;

    public final TextFieldValue a(List list) {
        final EditCommand editCommand;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    EditCommand editCommand2 = (EditCommand) list.get(i);
                    try {
                        editCommand2.a(this.b);
                        i++;
                        editCommand = editCommand2;
                    } catch (Exception e2) {
                        e = e2;
                        editCommand = editCommand2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(this.b.a.a());
                        sb2.append(", composition=");
                        sb2.append(this.b.c());
                        sb2.append(", selection=");
                        EditingBuffer editingBuffer = this.b;
                        sb2.append((Object) TextRange.h(TextRangeKt.a(editingBuffer.b, editingBuffer.c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        CollectionsKt.C(list, sb, "\n", new Function1<EditCommand, CharSequence>(this) { // from class: androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                String strConcat;
                                EditCommand editCommand3 = (EditCommand) obj;
                                StringBuilder sbO = e3.o(this.g == editCommand3 ? " > " : "   ");
                                if (editCommand3 instanceof CommitTextCommand) {
                                    StringBuilder sb3 = new StringBuilder("CommitTextCommand(text.length=");
                                    CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand3;
                                    sb3.append(commitTextCommand.a.f.length());
                                    sb3.append(", newCursorPosition=");
                                    strConcat = l.n(sb3, commitTextCommand.b, ')');
                                } else if (editCommand3 instanceof SetComposingTextCommand) {
                                    StringBuilder sb4 = new StringBuilder("SetComposingTextCommand(text.length=");
                                    SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand3;
                                    sb4.append(setComposingTextCommand.a.f.length());
                                    sb4.append(", newCursorPosition=");
                                    strConcat = l.n(sb4, setComposingTextCommand.b, ')');
                                } else if ((editCommand3 instanceof SetComposingRegionCommand) || (editCommand3 instanceof DeleteSurroundingTextCommand) || (editCommand3 instanceof DeleteSurroundingTextInCodePointsCommand) || (editCommand3 instanceof SetSelectionCommand)) {
                                    strConcat = editCommand3.toString();
                                } else if (editCommand3 instanceof FinishComposingTextCommand) {
                                    strConcat = "FinishComposingTextCommand()";
                                } else if (editCommand3 instanceof BackspaceCommand) {
                                    strConcat = "BackspaceCommand()";
                                } else if (editCommand3 instanceof MoveCursorCommand) {
                                    strConcat = "MoveCursorCommand(amount=0)";
                                } else if (editCommand3 instanceof DeleteAllCommand) {
                                    strConcat = "DeleteAllCommand()";
                                } else {
                                    String strJ = Reflection.a(editCommand3.getClass()).j();
                                    if (strJ == null) {
                                        strJ = "{anonymous EditCommand}";
                                    }
                                    strConcat = "Unknown EditCommand: ".concat(strJ);
                                }
                                sbO.append(strConcat);
                                return sbO.toString();
                            }
                        }, 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            AnnotatedString annotatedString = new AnnotatedString(6, this.b.a.toString(), null);
            EditingBuffer editingBuffer2 = this.b;
            long jA = TextRangeKt.a(editingBuffer2.b, editingBuffer2.c);
            TextRange textRange = TextRange.g(this.a.b) ? null : new TextRange(jA);
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString, textRange != null ? textRange.a : TextRangeKt.a(TextRange.e(jA), TextRange.f(jA)), this.b.c());
            this.a = textFieldValue;
            return textFieldValue;
        } catch (Exception e4) {
            editCommand = null;
            e = e4;
        }
    }
}
