package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation$Companion$Saver$1;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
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
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004¸\u0006\u0000"}, d2 = {"androidx/compose/foundation/text2/input/internal/undo/UndoManager$Companion$createSaver$1", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextUndoManager$Companion$Saver$special$$inlined$createSaver$1 implements Saver<UndoManager<TextUndoOperation>, Object> {
    @Override // androidx.compose.runtime.saveable.Saver
    public final Object a(Object obj) {
        TextUndoOperation$Companion$Saver$1 textUndoOperation$Companion$Saver$1;
        obj.getClass();
        List list = (List) obj;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        int iIntValue3 = ((Number) list.get(2)).intValue();
        ListBuilder listBuilderR = CollectionsKt.r();
        int i = 3;
        while (true) {
            int i2 = iIntValue2 + 3;
            textUndoOperation$Companion$Saver$1 = TextUndoOperation.i;
            if (i >= i2) {
                break;
            }
            listBuilderR.add(textUndoOperation$Companion$Saver$1.a(list.get(i)));
            i++;
        }
        ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
        ListBuilder listBuilderR2 = CollectionsKt.r();
        while (i < iIntValue2 + iIntValue3 + 3) {
            listBuilderR2.add(textUndoOperation$Companion$Saver$1.a(list.get(i)));
            i++;
        }
        return new UndoManager(iIntValue, listBuilderN, CollectionsKt.n(listBuilderR2));
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object b(SaverScope saverScope, Object obj) {
        TextUndoOperation$Companion$Saver$1 textUndoOperation$Companion$Saver$1;
        UndoManager undoManager = (UndoManager) obj;
        ListBuilder listBuilderR = CollectionsKt.r();
        listBuilderR.add(Integer.valueOf(undoManager.a));
        SnapshotStateList snapshotStateList = undoManager.b;
        listBuilderR.add(Integer.valueOf(snapshotStateList.size()));
        SnapshotStateList snapshotStateList2 = undoManager.c;
        listBuilderR.add(Integer.valueOf(snapshotStateList2.size()));
        int size = snapshotStateList.size();
        int i = 0;
        while (true) {
            textUndoOperation$Companion$Saver$1 = TextUndoOperation.i;
            if (i >= size) {
                break;
            }
            listBuilderR.add(textUndoOperation$Companion$Saver$1.b(saverScope, snapshotStateList.get(i)));
            i++;
        }
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            listBuilderR.add(textUndoOperation$Companion$Saver$1.b(saverScope, snapshotStateList2.get(i2)));
        }
        return CollectionsKt.n(listBuilderR);
    }
}
