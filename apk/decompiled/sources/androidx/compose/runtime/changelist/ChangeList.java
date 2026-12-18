package androidx.compose.runtime.changelist;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/changelist/ChangeList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ChangeList implements OperationsDebugStringFormattable {
    public final Operations a = new Operations();

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public final String a(String str) {
        StringBuilder sbO = e3.o("ChangeList instance containing");
        Operations operations = this.a;
        sbO.append(operations.b);
        sbO.append(" operations");
        if (sbO.length() > 0) {
            sbO.append(":\n");
            sbO.append(operations.a(str));
        }
        return sbO.toString();
    }

    public final void b(Applier applier, SlotWriter slotWriter, RememberManager rememberManager) {
        this.a.d(applier, slotWriter, rememberManager);
    }
}
