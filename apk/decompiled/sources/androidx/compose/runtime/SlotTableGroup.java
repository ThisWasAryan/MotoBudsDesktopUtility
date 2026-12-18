package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.tooling.CompositionGroup;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/SlotTableGroup;", "Landroidx/compose/runtime/tooling/CompositionGroup;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SlotTableGroup implements CompositionGroup, Iterable<CompositionGroup>, KMappedMarker {
    public final SlotTable f;
    public final int g;
    public final int h;

    public SlotTableGroup(SlotTable slotTable, int i, int i2) {
        this.f = slotTable;
        this.g = i;
        this.h = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator<CompositionGroup> iterator() {
        int i;
        ArrayList arrayList;
        int iJ;
        SlotTable slotTable = this.f;
        GroupSourceInformation groupSourceInformation = null;
        if (slotTable.l != this.h) {
            j.b();
            return null;
        }
        HashMap map = slotTable.n;
        int i2 = this.g;
        if (map != null) {
            if (slotTable.k) {
                ComposerKt.c("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            Anchor anchor = (i2 < 0 || i2 >= (i = slotTable.g) || (iJ = SlotTableKt.j((arrayList = slotTable.m), i2, i)) < 0) ? null : (Anchor) arrayList.get(iJ);
            if (anchor != null) {
                groupSourceInformation = (GroupSourceInformation) map.get(anchor);
            }
        }
        return groupSourceInformation != null ? new SourceInformationGroupIterator(slotTable, groupSourceInformation) : new GroupIterator(slotTable, i2 + 1, slotTable.f[(i2 * 5) + 3] + i2);
    }
}
