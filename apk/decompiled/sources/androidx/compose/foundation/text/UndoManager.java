package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/UndoManager;", "", "Entry", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class UndoManager {
    public Entry a;
    public Entry b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/UndoManager$Entry;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Entry {
        public Entry a;
        public TextFieldValue b;

        public Entry(Entry entry, TextFieldValue textFieldValue) {
            this.a = entry;
            this.b = textFieldValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    public final void a(TextFieldValue textFieldValue) {
        Entry entry;
        TextFieldValue textFieldValue2;
        this.e = false;
        Entry entry2 = this.a;
        if (Intrinsics.a(textFieldValue, entry2 != null ? entry2.b : null)) {
            return;
        }
        String str = textFieldValue.a.f;
        Entry entry3 = this.a;
        boolean zA = Intrinsics.a(str, (entry3 == null || (textFieldValue2 = entry3.b) == null) ? null : textFieldValue2.a.f);
        Entry entry4 = this.a;
        if (zA) {
            if (entry4 == null) {
                return;
            }
            entry4.b = textFieldValue;
            return;
        }
        this.a = new Entry(entry4, textFieldValue);
        this.b = null;
        int length = textFieldValue.a.f.length() + this.c;
        this.c = length;
        if (length > 100000) {
            Entry entry5 = this.a;
            if ((entry5 != null ? entry5.a : null) == null) {
                return;
            }
            while (true) {
                if (entry5 == null) {
                    entry = null;
                } else {
                    Entry entry6 = entry5.a;
                    if (entry6 != null) {
                        entry = entry6.a;
                    } else {
                        entry = null;
                    }
                }
                if (entry == null) {
                    break;
                } else {
                    entry5 = entry5.a;
                }
            }
            if (entry5 == null) {
                return;
            }
            entry5.a = null;
        }
    }
}
