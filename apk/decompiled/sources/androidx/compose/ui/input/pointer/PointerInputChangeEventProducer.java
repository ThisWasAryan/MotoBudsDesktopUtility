package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "", "PointerInputData", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PointerInputChangeEventProducer {
    public final LongSparseArray a = new LongSparseArray((Object) null);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer$PointerInputData;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class PointerInputData {
        public final long a;
        public final long b;
        public final boolean c;

        public PointerInputData(long j, long j2, boolean z) {
            this.a = j;
            this.b = j2;
            this.c = z;
        }
    }

    public final InternalPointerEvent a(PointerInputEvent pointerInputEvent, AndroidComposeView androidComposeView) {
        long jK;
        long j;
        boolean z;
        List list = pointerInputEvent.a;
        LongSparseArray longSparseArray = new LongSparseArray(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            PointerInputEventData pointerInputEventData = (PointerInputEventData) list.get(i);
            long j2 = pointerInputEventData.a;
            LongSparseArray longSparseArray2 = this.a;
            PointerInputData pointerInputData = (PointerInputData) longSparseArray2.c(j2);
            if (pointerInputData == null) {
                j = pointerInputEventData.b;
                jK = pointerInputEventData.d;
                z = false;
            } else {
                long j3 = pointerInputData.a;
                boolean z2 = pointerInputData.c;
                jK = androidComposeView.K(pointerInputData.b);
                j = j3;
                z = z2;
            }
            long j4 = pointerInputEventData.a;
            List list2 = list;
            int i2 = size;
            longSparseArray.j(j4, new PointerInputChange(j4, pointerInputEventData.b, pointerInputEventData.d, pointerInputEventData.e, pointerInputEventData.f, j, jK, z, pointerInputEventData.g, pointerInputEventData.i, pointerInputEventData.j, pointerInputEventData.k));
            boolean z3 = pointerInputEventData.e;
            if (z3) {
                longSparseArray2.j(j2, new PointerInputData(pointerInputEventData.b, pointerInputEventData.c, z3));
            } else {
                longSparseArray2.k(j2);
            }
            i++;
            list = list2;
            size = i2;
        }
        return new InternalPointerEvent(longSparseArray, pointerInputEvent);
    }
}
