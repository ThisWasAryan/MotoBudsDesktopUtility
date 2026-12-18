package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text2.input.internal.undo.TextEditType;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/TextUndoManager;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextUndoManager {
    public final UndoManager a;
    public final ParcelableSnapshotMutableState b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/TextUndoManager$Companion;", "", "Saver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/TextUndoManager$Companion$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/TextUndoManager;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Saver implements androidx.compose.runtime.saveable.Saver<TextUndoManager, Object> {
            public static final TextUndoManager$Companion$Saver$special$$inlined$createSaver$1 a = new TextUndoManager$Companion$Saver$special$$inlined$createSaver$1();

            public static TextUndoManager c(Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = list.get(1);
                TextUndoOperation textUndoOperation = obj2 != null ? (TextUndoOperation) TextUndoOperation.i.a(obj2) : null;
                obj3.getClass();
                return new TextUndoManager(textUndoOperation, (UndoManager) a.a(obj3));
            }

            public static List d(SaverScope saverScope, TextUndoManager textUndoManager) {
                TextUndoOperation textUndoOperation = (TextUndoOperation) textUndoManager.b.getF();
                return CollectionsKt.H(textUndoOperation != null ? TextUndoOperation.i.b(saverScope, textUndoOperation) : null, a.b(saverScope, textUndoManager.a));
            }

            @Override // androidx.compose.runtime.saveable.Saver
            public final /* bridge */ /* synthetic */ Object a(Object obj) {
                return c(obj);
            }

            @Override // androidx.compose.runtime.saveable.Saver
            public final /* bridge */ /* synthetic */ Object b(SaverScope saverScope, Object obj) {
                return d(saverScope, (TextUndoManager) obj);
            }
        }
    }

    public TextUndoManager(TextUndoOperation textUndoOperation, UndoManager undoManager) {
        this.a = undoManager;
        this.b = SnapshotStateKt.e(textUndoOperation, StructuralEqualityPolicy.a);
    }

    public final void a() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.b;
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                TextUndoOperation textUndoOperation = (TextUndoOperation) parcelableSnapshotMutableState.getF();
                Snapshot.p(snapshotJ);
                snapshotA.c();
                if (textUndoOperation != null) {
                    UndoManager undoManager = this.a;
                    SnapshotStateList snapshotStateList = undoManager.b;
                    SnapshotStateList snapshotStateList2 = undoManager.c;
                    snapshotStateList2.clear();
                    while (snapshotStateList2.size() + snapshotStateList.size() > undoManager.a - 1) {
                        CollectionsKt.T(snapshotStateList);
                    }
                    snapshotStateList.add(textUndoOperation);
                }
                parcelableSnapshotMutableState.setValue(null);
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    public final void b(TextUndoOperation textUndoOperation) {
        TextUndoOperation textUndoOperation2;
        TextUndoOperation textUndoOperation3;
        TextUndoOperation textUndoOperation4;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.b;
        String str = textUndoOperation.c;
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                TextUndoOperation textUndoOperation5 = (TextUndoOperation) parcelableSnapshotMutableState.getF();
                Snapshot.p(snapshotJ);
                snapshotA.c();
                if (textUndoOperation5 == null) {
                    parcelableSnapshotMutableState.setValue(textUndoOperation);
                    return;
                }
                boolean z = textUndoOperation5.g;
                String str2 = textUndoOperation5.b;
                String str3 = textUndoOperation5.c;
                int i = textUndoOperation5.a;
                TextEditType textEditType = textUndoOperation5.h;
                if (z) {
                    boolean z2 = textUndoOperation.g;
                    String str4 = textUndoOperation.b;
                    int i2 = textUndoOperation.a;
                    if (z2) {
                        long j = textUndoOperation.f;
                        long j2 = textUndoOperation5.f;
                        if (j < j2 || j - j2 >= 5000 || Intrinsics.a(str3, "\n") || Intrinsics.a(str3, "\r\n") || Intrinsics.a(str, "\n") || Intrinsics.a(str, "\r\n")) {
                            textUndoOperation2 = null;
                            textUndoOperation3 = textUndoOperation2;
                        } else if (textEditType != textUndoOperation.h) {
                            textUndoOperation3 = null;
                        } else {
                            if (textEditType == TextEditType.f && str3.length() + i == i2) {
                                textUndoOperation4 = new TextUndoOperation(textUndoOperation5.a, "", str3 + str, textUndoOperation5.d, textUndoOperation.e, textUndoOperation5.f, false, 64);
                            } else {
                                if (textEditType != TextEditType.g || textUndoOperation5.a() != textUndoOperation.a() || (textUndoOperation5.a() != TextDeleteType.f && textUndoOperation5.a() != TextDeleteType.g)) {
                                    textUndoOperation2 = null;
                                } else if (i == str4.length() + i2) {
                                    textUndoOperation4 = new TextUndoOperation(textUndoOperation.a, str4 + str2, "", textUndoOperation5.d, textUndoOperation.e, textUndoOperation5.f, false, 64);
                                } else {
                                    textUndoOperation2 = null;
                                    int i3 = textUndoOperation5.a;
                                    if (i3 == i2) {
                                        textUndoOperation2 = new TextUndoOperation(i3, str2 + str4, "", textUndoOperation5.d, textUndoOperation.e, textUndoOperation5.f, false, 64);
                                    }
                                }
                                textUndoOperation3 = textUndoOperation2;
                            }
                            textUndoOperation3 = textUndoOperation4;
                        }
                    } else {
                        textUndoOperation2 = null;
                        textUndoOperation3 = textUndoOperation2;
                    }
                } else {
                    textUndoOperation2 = null;
                    textUndoOperation3 = textUndoOperation2;
                }
                if (textUndoOperation3 != null) {
                    parcelableSnapshotMutableState.setValue(textUndoOperation3);
                } else {
                    a();
                    parcelableSnapshotMutableState.setValue(textUndoOperation);
                }
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }
}
