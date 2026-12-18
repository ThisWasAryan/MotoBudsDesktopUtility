package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.ChangeTracker;
import androidx.compose.foundation.text2.input.internal.EditingBuffer;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState;", "", "NotifyImeListener", "Saver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@ExperimentalFoundationApi
@SourceDebugExtension
public final class TextFieldState {
    public final TextUndoManager a;
    public EditingBuffer b;
    public final ParcelableSnapshotMutableState c;
    public final UndoState d = new UndoState(this);
    public final MutableVector e = new MutableVector(new NotifyImeListener[16]);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState$NotifyImeListener;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface NotifyImeListener {
        void a(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/TextFieldState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Saver implements androidx.compose.runtime.saveable.Saver<TextFieldState, Object> {
        @Override // androidx.compose.runtime.saveable.Saver
        public final Object a(Object obj) {
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            obj2.getClass();
            obj3.getClass();
            int iIntValue = ((Integer) obj3).intValue();
            obj4.getClass();
            long jA = TextRangeKt.a(iIntValue, ((Integer) obj4).intValue());
            obj5.getClass();
            return new TextFieldState((String) obj2, jA, TextUndoManager.Companion.Saver.c(obj5));
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final Object b(SaverScope saverScope, Object obj) {
            TextFieldState textFieldState = (TextFieldState) obj;
            String string = textFieldState.b().toString();
            long g = textFieldState.b().getG();
            int i = TextRange.c;
            return CollectionsKt.H(string, Integer.valueOf((int) (g >> 32)), Integer.valueOf((int) (textFieldState.b().getG() & 4294967295L)), TextUndoManager.Companion.Saver.d(saverScope, textFieldState.a));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[TextFieldEditUndoBehavior.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TextFieldState(String str, long j, TextUndoManager textUndoManager) {
        this.a = textUndoManager;
        this.b = new EditingBuffer(str, TextRangeKt.b(j, str.length()));
        this.c = SnapshotStateKt.e(new TextFieldCharSequenceWrapper(str, j, null), StructuralEqualityPolicy.a);
    }

    public static final void a(TextFieldState textFieldState, TextFieldCharSequence textFieldCharSequence, InputTransformation inputTransformation, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        EditingBuffer editingBuffer = textFieldState.b;
        TextUndoManager textUndoManager = textFieldState.a;
        String string = editingBuffer.a.toString();
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper = new TextFieldCharSequenceWrapper(string, textFieldState.b.e(), textFieldState.b.d());
        if (inputTransformation == null) {
            TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
            textFieldState.e(textFieldCharSequenceWrapper);
            if (z) {
                textFieldState.c(textFieldCharSequenceB, textFieldCharSequenceWrapper);
            }
            TextFieldCharSequence textFieldCharSequenceB2 = textFieldState.b();
            ChangeTracker changeTracker = textFieldState.b.b;
            int iOrdinal = textFieldEditUndoBehavior.ordinal();
            if (iOrdinal == 0) {
                TextUndoManagerKt.a(textUndoManager, textFieldCharSequence, textFieldCharSequenceB2, changeTracker, true);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                TextUndoManagerKt.a(textUndoManager, textFieldCharSequence, textFieldCharSequenceB2, changeTracker, false);
                return;
            } else {
                textUndoManager.b.setValue(null);
                UndoManager undoManager = textUndoManager.a;
                undoManager.b.clear();
                undoManager.c.clear();
                return;
            }
        }
        TextFieldCharSequence textFieldCharSequenceB3 = textFieldState.b();
        if (StringsKt.o(string, textFieldCharSequenceB3) && TextRange.b(textFieldCharSequenceWrapper.g, textFieldCharSequenceB3.getG())) {
            textFieldState.e(textFieldCharSequenceWrapper);
            if (z) {
                textFieldState.c(textFieldCharSequenceB3, textFieldCharSequenceWrapper);
                return;
            }
            return;
        }
        TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldCharSequenceWrapper, textFieldState.b.b, textFieldCharSequenceB3);
        inputTransformation.a(textFieldCharSequenceB3, textFieldBuffer);
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper2 = new TextFieldCharSequenceWrapper(textFieldBuffer.g.toString(), textFieldBuffer.i, textFieldCharSequenceWrapper.h);
        if (textFieldCharSequenceWrapper2.equals(textFieldCharSequenceWrapper)) {
            textFieldState.e(textFieldCharSequenceWrapper2);
            if (z) {
                textFieldState.c(textFieldCharSequenceB3, textFieldCharSequenceWrapper);
            }
        } else {
            textFieldState.d(textFieldCharSequenceWrapper2);
        }
        TextFieldCharSequence textFieldCharSequenceB4 = textFieldState.b();
        TextFieldBuffer.ChangeList changeListA = textFieldBuffer.a();
        int iOrdinal2 = textFieldEditUndoBehavior.ordinal();
        if (iOrdinal2 == 0) {
            TextUndoManagerKt.a(textUndoManager, textFieldCharSequence, textFieldCharSequenceB4, changeListA, true);
            return;
        }
        if (iOrdinal2 != 1) {
            if (iOrdinal2 != 2) {
                return;
            }
            TextUndoManagerKt.a(textUndoManager, textFieldCharSequence, textFieldCharSequenceB4, changeListA, false);
        } else {
            textUndoManager.b.setValue(null);
            UndoManager undoManager2 = textUndoManager.a;
            undoManager2.b.clear();
            undoManager2.c.clear();
        }
    }

    public final TextFieldCharSequence b() {
        return (TextFieldCharSequence) this.c.getF();
    }

    public final void c(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2) {
        MutableVector mutableVector = this.e;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                ((NotifyImeListener) objArr[i2]).a(textFieldCharSequence, textFieldCharSequence2);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    public final void d(TextFieldCharSequence textFieldCharSequence) {
        String string = this.b.a.toString();
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper = new TextFieldCharSequenceWrapper(string, this.b.e(), this.b.d());
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper2 = (TextFieldCharSequenceWrapper) textFieldCharSequence;
        long j = textFieldCharSequenceWrapper2.g;
        TextRange textRange = textFieldCharSequenceWrapper2.h;
        boolean zA = Intrinsics.a(textRange, this.b.d());
        boolean z = true;
        boolean z2 = false;
        if (!StringsKt.o(string, textFieldCharSequence)) {
            this.b = new EditingBuffer(textFieldCharSequenceWrapper2.f.toString(), j);
        } else if (TextRange.b(textFieldCharSequenceWrapper.g, j)) {
            z = false;
        } else {
            this.b.h((int) (j >> 32), (int) (j & 4294967295L));
            z2 = true;
            z = false;
        }
        if (textRange != null) {
            long j2 = textRange.a;
            if (TextRange.c(j2)) {
                this.b.b();
            } else {
                this.b.g(TextRange.f(j2), TextRange.e(j2));
            }
        } else {
            this.b.b();
        }
        if (z || (!z2 && !zA)) {
            this.b.b();
        }
        if (!z) {
            textFieldCharSequence = textFieldCharSequenceWrapper;
        }
        TextFieldCharSequence textFieldCharSequenceWrapper3 = new TextFieldCharSequenceWrapper(textFieldCharSequence, this.b.e(), this.b.d());
        e(textFieldCharSequenceWrapper3);
        c(textFieldCharSequenceWrapper, textFieldCharSequenceWrapper3);
    }

    public final void e(TextFieldCharSequence textFieldCharSequence) {
        this.c.setValue(textFieldCharSequence);
    }

    public final String toString() {
        return "TextFieldState(selectionInChars=" + ((Object) TextRange.h(b().getG())) + ", text=\"" + ((Object) b()) + "\")";
    }
}
