package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PointerInputEventProcessor {
    public final LayoutNode a;
    public final HitPathTracker b;
    public final PointerInputChangeEventProducer c = new PointerInputChangeEventProducer();
    public final HitTestResult d = new HitTestResult();
    public boolean e;

    public PointerInputEventProcessor(LayoutNode layoutNode) {
        this.a = layoutNode;
        this.b = new HitPathTracker(layoutNode.F.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(PointerInputEvent pointerInputEvent, AndroidComposeView androidComposeView, boolean z) {
        int i;
        Object[] objArr;
        HitPathTracker hitPathTracker;
        int i2;
        HitTestResult hitTestResult = this.d;
        if (this.e) {
            return 0;
        }
        try {
            this.e = true;
            InternalPointerEvent internalPointerEventA = this.c.a(pointerInputEvent, androidComposeView);
            LongSparseArray longSparseArray = internalPointerEventA.a;
            int iL = longSparseArray.l();
            while (true) {
                if (i >= iL) {
                    objArr = true;
                    break;
                }
                PointerInputChange pointerInputChange = (PointerInputChange) longSparseArray.m(i);
                i = (pointerInputChange.d || pointerInputChange.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int iL2 = longSparseArray.l();
            int i3 = 0;
            while (true) {
                hitPathTracker = this.b;
                if (i3 >= iL2) {
                    break;
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) longSparseArray.m(i3);
                if (objArr != false || PointerEventKt.a(pointerInputChange2)) {
                    boolean z2 = pointerInputChange2.i == 1;
                    LayoutNode layoutNode = this.a;
                    long j = pointerInputChange2.c;
                    HitTestResult hitTestResult2 = this.d;
                    LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
                    layoutNode.D(j, hitTestResult2, z2, true);
                    if (!hitTestResult.isEmpty()) {
                        hitPathTracker.a(pointerInputChange2.a, hitTestResult);
                        hitTestResult.clear();
                    }
                }
                i3++;
            }
            hitPathTracker.b.c();
            boolean zB = hitPathTracker.b(internalPointerEventA, z);
            if (!internalPointerEventA.c) {
                int iL3 = longSparseArray.l();
                for (int i4 = 0; i4 < iL3; i4++) {
                    PointerInputChange pointerInputChange3 = (PointerInputChange) longSparseArray.m(i4);
                    if (!Offset.b(PointerEventKt.f(pointerInputChange3, true), Offset.b) && pointerInputChange3.b()) {
                        i2 = 2;
                        int i5 = (zB ? 1 : 0) | i2;
                        this.e = false;
                        return i5;
                    }
                }
            }
            i2 = 0;
            int i6 = (zB ? 1 : 0) | i2;
            this.e = false;
            return i6;
        } catch (Throwable th) {
            this.e = false;
            throw th;
        }
    }

    public final void b() {
        if (this.e) {
            return;
        }
        this.c.a.a();
        NodeParent nodeParent = this.b.b;
        MutableVector mutableVector = nodeParent.a;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                ((Node) objArr[i2]).d();
                i2++;
            } while (i2 < i);
        }
        nodeParent.a.h();
    }
}
