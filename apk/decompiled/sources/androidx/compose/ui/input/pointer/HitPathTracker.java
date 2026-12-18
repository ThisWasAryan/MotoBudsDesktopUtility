package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/HitPathTracker;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HitPathTracker {
    public final LayoutCoordinates a;
    public final NodeParent b = new NodeParent();

    public HitPathTracker(LayoutCoordinates layoutCoordinates) {
        this.a = layoutCoordinates;
    }

    public final void a(long j, List list) {
        Object obj;
        int size = list.size();
        NodeParent nodeParent = this.b;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Modifier.Node node = (Modifier.Node) list.get(i);
            if (z) {
                MutableVector mutableVector = nodeParent.a;
                int i2 = mutableVector.h;
                if (i2 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = mutableVector.f;
                int i3 = 0;
                while (true) {
                    obj = objArr[i3];
                    if (Intrinsics.a(((Node) obj).b, node)) {
                        break;
                    }
                    i3++;
                    if (i3 >= i2) {
                        obj = null;
                        break;
                    }
                }
                Node node2 = (Node) obj;
                if (node2 != null) {
                    node2.h = true;
                    node2.c.a(j);
                    nodeParent = node2;
                } else {
                    z = false;
                    Node node3 = new Node(node);
                    node3.c.a(j);
                    nodeParent.a.c(node3);
                    nodeParent = node3;
                }
            } else {
                Node node4 = new Node(node);
                node4.c.a(j);
                nodeParent.a.c(node4);
                nodeParent = node4;
            }
        }
    }

    public final boolean b(InternalPointerEvent internalPointerEvent, boolean z) {
        boolean z2;
        boolean z3;
        LongSparseArray longSparseArray = internalPointerEvent.a;
        LayoutCoordinates layoutCoordinates = this.a;
        NodeParent nodeParent = this.b;
        boolean zA = nodeParent.a(longSparseArray, layoutCoordinates, internalPointerEvent, z);
        MutableVector mutableVector = nodeParent.a;
        if (zA) {
            int i = mutableVector.h;
            if (i > 0) {
                Object[] objArr = mutableVector.f;
                int i2 = 0;
                z2 = false;
                do {
                    z2 = ((Node) objArr[i2]).f(internalPointerEvent, z) || z2;
                    i2++;
                } while (i2 < i);
            } else {
                z2 = false;
            }
            int i3 = mutableVector.h;
            if (i3 > 0) {
                Object[] objArr2 = mutableVector.f;
                int i4 = 0;
                z3 = false;
                do {
                    z3 = ((Node) objArr2[i4]).e(internalPointerEvent) || z3;
                    i4++;
                } while (i4 < i3);
            } else {
                z3 = false;
            }
            nodeParent.b(internalPointerEvent);
            if (z3 || z2) {
                return true;
            }
        }
        return false;
    }
}
