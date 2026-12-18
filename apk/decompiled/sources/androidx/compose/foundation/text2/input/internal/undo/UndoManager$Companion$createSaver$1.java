package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"androidx/compose/foundation/text2/input/internal/undo/UndoManager$Companion$createSaver$1", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension
public final class UndoManager$Companion$createSaver$1 implements Saver<UndoManager<Object>, Object> {
    @Override // androidx.compose.runtime.saveable.Saver
    public final Object a(Object obj) {
        obj.getClass();
        List list = (List) obj;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        int iIntValue3 = ((Number) list.get(2)).intValue();
        ListBuilder listBuilderR = CollectionsKt.r();
        if (3 < iIntValue2 + 3) {
            list.get(3);
            throw null;
        }
        ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
        ListBuilder listBuilderR2 = CollectionsKt.r();
        if (3 >= iIntValue2 + iIntValue3 + 3) {
            return new UndoManager(iIntValue, listBuilderN, CollectionsKt.n(listBuilderR2));
        }
        list.get(3);
        throw null;
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object b(SaverScope saverScope, Object obj) {
        UndoManager undoManager = (UndoManager) obj;
        ListBuilder listBuilderR = CollectionsKt.r();
        listBuilderR.add(Integer.valueOf(undoManager.a));
        SnapshotStateList snapshotStateList = undoManager.b;
        listBuilderR.add(Integer.valueOf(snapshotStateList.size()));
        SnapshotStateList snapshotStateList2 = undoManager.c;
        listBuilderR.add(Integer.valueOf(snapshotStateList2.size()));
        if (snapshotStateList.size() > 0) {
            snapshotStateList.get(0);
            throw null;
        }
        if (snapshotStateList2.size() <= 0) {
            return CollectionsKt.n(listBuilderR);
        }
        snapshotStateList2.get(0);
        throw null;
    }
}
