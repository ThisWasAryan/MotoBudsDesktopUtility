package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.util.PointerIdArray;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/Node;", "Landroidx/compose/ui/input/pointer/NodeParent;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Node extends NodeParent {
    public final Modifier.Node b;
    public final PointerIdArray c;
    public final LongSparseArray d;
    public NodeCoordinator e;
    public PointerEvent f;
    public boolean g;
    public boolean h;
    public boolean i;

    public Node(Modifier.Node node) {
        this.b = node;
        PointerIdArray pointerIdArray = new PointerIdArray();
        pointerIdArray.b = new long[2];
        this.c = pointerIdArray;
        this.d = new LongSparseArray(2);
        this.h = true;
        this.i = true;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0241  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final boolean a(LongSparseArray longSparseArray, LayoutCoordinates layoutCoordinates, InternalPointerEvent internalPointerEvent, boolean z) {
        PointerIdArray pointerIdArray;
        LongSparseArray longSparseArray2;
        Object obj;
        boolean z2;
        boolean z3;
        PointerEvent pointerEvent;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        boolean zA = super.a(longSparseArray, layoutCoordinates, internalPointerEvent, z);
        ?? B = this.b;
        boolean z6 = true;
        if (!B.r) {
            return true;
        }
        ?? mutableVector = 0;
        while (B != 0) {
            if (B instanceof PointerInputModifierNode) {
                this.e = DelegatableNodeKt.d((PointerInputModifierNode) B, 16);
            } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                Modifier.Node node = ((DelegatingNode) B).t;
                int i4 = 0;
                B = B;
                mutableVector = mutableVector;
                while (node != null) {
                    if ((node.h & 16) != 0) {
                        i4++;
                        mutableVector = mutableVector;
                        if (i4 == 1) {
                            B = node;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (B != 0) {
                                mutableVector.c(B);
                                B = 0;
                            }
                            mutableVector.c(node);
                        }
                    }
                    node = node.k;
                    B = B;
                    mutableVector = mutableVector;
                }
                if (i4 == 1) {
                }
            }
            B = DelegatableNodeKt.b(mutableVector);
        }
        int iL = longSparseArray.l();
        int i5 = 0;
        while (true) {
            pointerIdArray = this.c;
            longSparseArray2 = this.d;
            if (i5 >= iL) {
                break;
            }
            long jI = longSparseArray.i(i5);
            PointerInputChange pointerInputChange = (PointerInputChange) longSparseArray.m(i5);
            int i6 = pointerIdArray.a;
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    z4 = zA;
                    i2 = iL;
                    z5 = z6;
                    i3 = i5;
                    break;
                }
                z5 = z6;
                if (pointerIdArray.b[i7] == jI) {
                    List list = pointerInputChange.k;
                    List list2 = EmptyList.f;
                    if (list == null) {
                        list = list2;
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    ArrayList arrayList2 = pointerInputChange.k;
                    if (arrayList2 != null) {
                        list2 = arrayList2;
                    }
                    int size = list2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        HistoricalChange historicalChange = (HistoricalChange) list2.get(i8);
                        boolean z7 = zA;
                        long j = historicalChange.a;
                        NodeCoordinator nodeCoordinator = this.e;
                        nodeCoordinator.getClass();
                        arrayList.add(new HistoricalChange(j, nodeCoordinator.j(layoutCoordinates, historicalChange.b), historicalChange.c));
                        i8++;
                        i5 = i5;
                        size = size;
                        zA = z7;
                        iL = iL;
                    }
                    z4 = zA;
                    i2 = iL;
                    NodeCoordinator nodeCoordinator2 = this.e;
                    nodeCoordinator2.getClass();
                    long j2 = nodeCoordinator2.j(layoutCoordinates, pointerInputChange.g);
                    NodeCoordinator nodeCoordinator3 = this.e;
                    nodeCoordinator3.getClass();
                    i3 = i5;
                    PointerInputChange pointerInputChange2 = new PointerInputChange(pointerInputChange.a, pointerInputChange.b, nodeCoordinator3.j(layoutCoordinates, pointerInputChange.c), pointerInputChange.d, pointerInputChange.e, pointerInputChange.f, j2, pointerInputChange.h, pointerInputChange.i, arrayList, pointerInputChange.j, pointerInputChange.l);
                    pointerInputChange2.m = pointerInputChange.m;
                    longSparseArray2.j(jI, pointerInputChange2);
                    break;
                }
                i7++;
                layoutCoordinates = layoutCoordinates;
                z6 = z5;
            }
            i5 = i3 + 1;
            z6 = z5;
            zA = z4;
            iL = i2;
        }
        boolean z8 = zA;
        boolean z9 = z6;
        if (longSparseArray2.h()) {
            pointerIdArray.a = 0;
            this.a.h();
            return z9;
        }
        int i9 = pointerIdArray.a;
        while (true) {
            i9--;
            if (-1 >= i9) {
                break;
            }
            if (longSparseArray.f(pointerIdArray.b[i9]) < 0) {
                pointerIdArray.b(i9);
            }
        }
        ArrayList arrayList3 = new ArrayList(longSparseArray2.l());
        int iL2 = longSparseArray2.l();
        for (int i10 = 0; i10 < iL2; i10++) {
            arrayList3.add(longSparseArray2.m(i10));
        }
        PointerEvent pointerEvent2 = new PointerEvent(arrayList3, internalPointerEvent);
        int size2 = arrayList3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i11);
            if (internalPointerEvent.a(((PointerInputChange) obj).a)) {
                break;
            }
            i11++;
        }
        PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
        if (pointerInputChange3 != null) {
            boolean z10 = pointerInputChange3.d;
            if (z) {
                z2 = false;
                if (!this.h && (z10 || pointerInputChange3.h)) {
                    NodeCoordinator nodeCoordinator4 = this.e;
                    nodeCoordinator4.getClass();
                    this.h = !PointerEventKt.d(pointerInputChange3, nodeCoordinator4.h);
                }
            } else {
                z2 = false;
                this.h = false;
            }
            boolean z11 = this.h;
            boolean z12 = this.g;
            if (z11 == z12 || !((i = pointerEvent2.d) == 3 || i == 4 || i == 5)) {
                int i12 = pointerEvent2.d;
                if (i12 == 4 && z12 && !this.i) {
                    pointerEvent2.d = 3;
                } else if (i12 == 5 && z11 && z10) {
                    pointerEvent2.d = 3;
                }
            } else {
                pointerEvent2.d = z11 ? 4 : 5;
            }
        } else {
            z2 = false;
        }
        if (!z8 && pointerEvent2.d == 3 && (pointerEvent = this.f) != null) {
            ?? r1 = pointerEvent.a;
            int size3 = r1.size();
            ?? r5 = pointerEvent2.a;
            if (size3 != r5.size()) {
                z3 = z9;
                break;
            }
            int size4 = r5.size();
            ?? r6 = z2;
            while (true) {
                if (r6 >= size4) {
                    z3 = z2;
                    break;
                }
                if (!Offset.b(((PointerInputChange) r1.get(r6)).c, ((PointerInputChange) r5.get(r6)).c)) {
                    z3 = z9;
                    break;
                }
                r6++;
            }
        } else {
            z3 = z9;
            break;
        }
        this.f = pointerEvent2;
        return z3;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void b(InternalPointerEvent internalPointerEvent) {
        super.b(internalPointerEvent);
        PointerEvent pointerEvent = this.f;
        if (pointerEvent == null) {
            return;
        }
        this.g = this.h;
        List list = pointerEvent.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            boolean z = pointerInputChange.d;
            long j = pointerInputChange.a;
            if (!z && (!internalPointerEvent.a(j) || !this.h)) {
                PointerIdArray pointerIdArray = this.c;
                int i2 = pointerIdArray.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (j == pointerIdArray.b[i3]) {
                        pointerIdArray.b(i3);
                        break;
                    }
                }
            }
        }
        this.h = false;
        this.i = pointerEvent.d == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void d() {
        MutableVector mutableVector = this.a;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                ((Node) objArr[i2]).d();
                i2++;
            } while (i2 < i);
        }
        ?? B = this.b;
        ?? mutableVector2 = 0;
        while (B != 0) {
            if (B instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) B).n0();
            } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                Modifier.Node node = ((DelegatingNode) B).t;
                int i3 = 0;
                mutableVector2 = mutableVector2;
                B = B;
                while (node != null) {
                    if ((node.h & 16) != 0) {
                        i3++;
                        mutableVector2 = mutableVector2;
                        if (i3 == 1) {
                            B = node;
                        } else {
                            if (mutableVector2 == 0) {
                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (B != 0) {
                                mutableVector2.c(B);
                                B = 0;
                            }
                            mutableVector2.c(node);
                        }
                    }
                    node = node.k;
                    mutableVector2 = mutableVector2;
                    B = B;
                }
                if (i3 == 1) {
                }
            }
            B = DelegatableNodeKt.b(mutableVector2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean e(InternalPointerEvent internalPointerEvent) {
        MutableVector mutableVector;
        int i;
        LongSparseArray longSparseArray = this.d;
        boolean z = false;
        int i2 = 0;
        z = false;
        if (!longSparseArray.h()) {
            Modifier.Node node = this.b;
            if (node.r) {
                PointerEvent pointerEvent = this.f;
                pointerEvent.getClass();
                NodeCoordinator nodeCoordinator = this.e;
                nodeCoordinator.getClass();
                long j = nodeCoordinator.h;
                ?? B = node;
                ?? mutableVector2 = 0;
                while (B != 0) {
                    if (B instanceof PointerInputModifierNode) {
                        ((PointerInputModifierNode) B).k0(pointerEvent, PointerEventPass.h, j);
                    } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                        Modifier.Node node2 = ((DelegatingNode) B).t;
                        int i3 = 0;
                        B = B;
                        mutableVector2 = mutableVector2;
                        while (node2 != null) {
                            if ((node2.h & 16) != 0) {
                                i3++;
                                mutableVector2 = mutableVector2;
                                if (i3 == 1) {
                                    B = node2;
                                } else {
                                    if (mutableVector2 == 0) {
                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B != 0) {
                                        mutableVector2.c(B);
                                        B = 0;
                                    }
                                    mutableVector2.c(node2);
                                }
                            }
                            node2 = node2.k;
                            B = B;
                            mutableVector2 = mutableVector2;
                        }
                        if (i3 == 1) {
                        }
                    }
                    B = DelegatableNodeKt.b(mutableVector2);
                }
                if (node.r && (i = (mutableVector = this.a).h) > 0) {
                    Object[] objArr = mutableVector.f;
                    do {
                        ((Node) objArr[i2]).e(internalPointerEvent);
                        i2++;
                    } while (i2 < i);
                }
                z = true;
            }
        }
        b(internalPointerEvent);
        longSparseArray.a();
        this.e = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean f(InternalPointerEvent internalPointerEvent, boolean z) {
        MutableVector mutableVector;
        int i;
        if (!this.d.h()) {
            ?? B = this.b;
            if (B.r) {
                PointerEvent pointerEvent = this.f;
                pointerEvent.getClass();
                NodeCoordinator nodeCoordinator = this.e;
                nodeCoordinator.getClass();
                long j = nodeCoordinator.h;
                ?? B2 = B;
                ?? mutableVector2 = 0;
                while (B2 != 0) {
                    if (B2 instanceof PointerInputModifierNode) {
                        ((PointerInputModifierNode) B2).k0(pointerEvent, PointerEventPass.f, j);
                    } else if ((B2.h & 16) != 0 && (B2 instanceof DelegatingNode)) {
                        Modifier.Node node = ((DelegatingNode) B2).t;
                        int i2 = 0;
                        B2 = B2;
                        mutableVector2 = mutableVector2;
                        while (node != null) {
                            if ((node.h & 16) != 0) {
                                i2++;
                                mutableVector2 = mutableVector2;
                                if (i2 == 1) {
                                    B2 = node;
                                } else {
                                    if (mutableVector2 == 0) {
                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B2 != 0) {
                                        mutableVector2.c(B2);
                                        B2 = 0;
                                    }
                                    mutableVector2.c(node);
                                }
                            }
                            node = node.k;
                            B2 = B2;
                            mutableVector2 = mutableVector2;
                        }
                        if (i2 == 1) {
                        }
                    }
                    B2 = DelegatableNodeKt.b(mutableVector2);
                }
                if (B.r && (i = (mutableVector = this.a).h) > 0) {
                    Object[] objArr = mutableVector.f;
                    int i3 = 0;
                    do {
                        Node node2 = (Node) objArr[i3];
                        this.e.getClass();
                        node2.f(internalPointerEvent, z);
                        i3++;
                    } while (i3 < i);
                }
                if (B.r) {
                    ?? mutableVector3 = 0;
                    while (B != 0) {
                        if (B instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) B).k0(pointerEvent, PointerEventPass.g, j);
                        } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                            Modifier.Node node3 = ((DelegatingNode) B).t;
                            int i4 = 0;
                            B = B;
                            mutableVector3 = mutableVector3;
                            while (node3 != null) {
                                if ((node3.h & 16) != 0) {
                                    i4++;
                                    mutableVector3 = mutableVector3;
                                    if (i4 == 1) {
                                        B = node3;
                                    } else {
                                        if (mutableVector3 == 0) {
                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (B != 0) {
                                            mutableVector3.c(B);
                                            B = 0;
                                        }
                                        mutableVector3.c(node3);
                                    }
                                }
                                node3 = node3.k;
                                B = B;
                                mutableVector3 = mutableVector3;
                            }
                            if (i4 == 1) {
                            }
                        }
                        B = DelegatableNodeKt.b(mutableVector3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.a + ", pointerIds=" + this.c + ')';
    }
}
