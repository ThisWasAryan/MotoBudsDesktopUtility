package androidx.compose.runtime.changelist;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.SlotTableKt;
import androidx.compose.runtime.SlotWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OperationKt {
    public static final void a(SlotWriter slotWriter, Applier applier, int i) {
        while (true) {
            int i2 = slotWriter.t;
            if (i > i2 && i < slotWriter.s) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            slotWriter.F();
            if (SlotTableKt.d(slotWriter.b, slotWriter.n(slotWriter.t))) {
                applier.e();
            }
            slotWriter.h();
        }
    }
}
