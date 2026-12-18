package androidx.compose.ui.input.pointer;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class MotionEventAdapter {
    public long a;
    public final SparseLongArray b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final ArrayList d = new ArrayList();
    public int e = -1;
    public int f = -1;

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    public final PointerInputEvent a(MotionEvent motionEvent, AndroidComposeView androidComposeView) {
        long j;
        int i;
        int i2;
        long jValueAt;
        long jA;
        long jK;
        int i3;
        char c;
        char c2;
        long jA2;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        SparseBooleanArray sparseBooleanArray = this.c;
        if (actionMasked == 3) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType != this.e || source != this.f) {
                this.e = toolType;
                this.f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j2 = this.a;
                this.a = j2 + 1;
                sparseLongArray.put(pointerId, j2);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j3 = this.a;
                j = 1;
                this.a = j3 + 1;
                sparseLongArray.put(pointerId2, j3);
            } else {
                j = 1;
            }
        }
        boolean z = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z2 = actionMasked == 8;
        if (z) {
            i = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i = 1;
        }
        int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.d;
        arrayList.clear();
        long j4 = j;
        int pointerCount = motionEvent.getPointerCount();
        int i4 = 0;
        while (i4 < pointerCount) {
            boolean z3 = (z || i4 == actionIndex2 || (z2 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i4);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j5 = this.a;
                this.a = j5 + j4;
                sparseLongArray.put(pointerId3, j5);
                jValueAt = j5;
            }
            float pressure = motionEvent.getPressure(i4);
            long jA3 = Offset.a(OffsetKt.a(motionEvent.getX(i4), motionEvent.getY(i4)), 3);
            if (i4 == 0) {
                jA = OffsetKt.a(motionEvent.getRawX(), motionEvent.getRawY());
                jK = androidComposeView.K(jA);
            } else {
                jA = MotionEventHelper.a.a(motionEvent, i4);
                jK = androidComposeView.K(jA);
            }
            long j6 = jA;
            long j7 = jK;
            int toolType2 = motionEvent.getToolType(i4);
            if (toolType2 == 0) {
                i3 = 0;
            } else if (toolType2 != 1) {
                int i5 = 2;
                if (toolType2 != 2) {
                    if (toolType2 != 3) {
                        i5 = 4;
                        if (toolType2 != 4) {
                            i3 = 0;
                        }
                    }
                    i3 = i5;
                } else {
                    i3 = 3;
                }
            } else {
                i3 = 1;
            }
            ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
            int historySize = motionEvent.getHistorySize();
            for (int i6 = 0; i6 < historySize; i6++) {
                float historicalX = motionEvent.getHistoricalX(i4, i6);
                float historicalY = motionEvent.getHistoricalY(i4, i6);
                if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                    long jA4 = OffsetKt.a(historicalX, historicalY);
                    arrayList2.add(new HistoricalChange(motionEvent.getHistoricalEventTime(i6), jA4, jA4));
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c2 = '\n';
                c = '\t';
                jA2 = OffsetKt.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c = '\t';
                c2 = '\n';
                jA2 = Offset.b;
            }
            arrayList.add(new PointerInputEventData(jValueAt, motionEvent.getEventTime(), j6, j7, z3, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i4), false), arrayList2, jA2, jA3));
            i4++;
            z = z;
            z2 = z2;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i2 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i2 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i7 = i2;
                while (true) {
                    if (i7 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i7) == iKeyAt) {
                        break;
                    }
                    i7++;
                }
            }
        }
        motionEvent.getEventTime();
        return new PointerInputEvent(arrayList, motionEvent);
    }
}
