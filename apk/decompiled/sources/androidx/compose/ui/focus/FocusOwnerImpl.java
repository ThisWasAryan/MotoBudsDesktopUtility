package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableLongSet;
import androidx.collection.ScatterMapKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.y5;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/FocusOwner;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusOwnerImpl implements FocusOwner {
    public final FocusInvalidationManager b;
    public LayoutDirection e;
    public MutableLongSet f;
    public final FocusTargetNode a = new FocusTargetNode();
    public final FocusTransactionManager c = new FocusTransactionManager();
    public final FocusOwnerImpl$modifier$1 d = new ModifierNodeElement<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node a() {
            return this.f.a;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void d(Modifier.Node node) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final int hashCode() {
            return this.f.a.hashCode();
        }
    };

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public FocusOwnerImpl(Function1 function1) {
        this.b = new FocusInvalidationManager(function1);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void a(LayoutDirection layoutDirection) {
        this.e = layoutDirection;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void b(FocusEventModifierNode focusEventModifierNode) {
        FocusInvalidationManager focusInvalidationManager = this.b;
        focusInvalidationManager.a(focusInvalidationManager.c, focusEventModifierNode);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void c(FocusTargetNode focusTargetNode) {
        FocusInvalidationManager focusInvalidationManager = this.b;
        focusInvalidationManager.a(focusInvalidationManager.b, focusTargetNode);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* JADX INFO: renamed from: d, reason: from getter */
    public final FocusOwnerImpl$modifier$1 getD() {
        return this.d;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void e() {
        FocusTargetNode focusTargetNode = this.a;
        if (focusTargetNode.O1() == FocusStateImpl.h) {
            focusTargetNode.R1(FocusStateImpl.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r12v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v19 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public final boolean f(RotaryScrollEvent rotaryScrollEvent) {
        RotaryInputModifierNode rotaryInputModifierNode;
        int size;
        NodeChain nodeChain;
        ?? B;
        NodeChain nodeChain2;
        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(this.a);
        if (focusTargetNodeA != null) {
            Modifier.Node node = focusTargetNodeA.f;
            if (!node.r) {
                j.m("visitAncestors called on an unattached node");
                return false;
            }
            Modifier.Node node2 = node.j;
            LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNodeA);
            loop0: while (true) {
                if (layoutNodeE == null) {
                    B = 0;
                    break;
                }
                if ((layoutNodeE.F.e.i & 16384) != 0) {
                    while (node2 != null) {
                        if ((node2.h & 16384) != 0) {
                            ?? mutableVector = 0;
                            B = node2;
                            while (B != 0) {
                                if (B instanceof RotaryInputModifierNode) {
                                    break loop0;
                                }
                                if ((B.h & 16384) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node3 != null) {
                                        if ((node3.h & 16384) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
                                                B = node3;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node3);
                                            }
                                        }
                                        node3 = node3.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                        node2 = node2.j;
                    }
                }
                layoutNodeE = layoutNodeE.z();
                node2 = (layoutNodeE == null || (nodeChain2 = layoutNodeE.F) == null) ? null : nodeChain2.d;
            }
            rotaryInputModifierNode = (RotaryInputModifierNode) B;
        } else {
            rotaryInputModifierNode = null;
        }
        if (rotaryInputModifierNode != null) {
            if (rotaryInputModifierNode.getF().r) {
                Modifier.Node node4 = rotaryInputModifierNode.getF().j;
                LayoutNode layoutNodeE2 = DelegatableNodeKt.e(rotaryInputModifierNode);
                ArrayList arrayList = null;
                while (layoutNodeE2 != null) {
                    if ((layoutNodeE2.F.e.i & 16384) != 0) {
                        while (node4 != null) {
                            if ((node4.h & 16384) != 0) {
                                Modifier.Node nodeB = node4;
                                MutableVector mutableVector2 = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof RotaryInputModifierNode) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(nodeB);
                                    } else if ((nodeB.h & 16384) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node5 = ((DelegatingNode) nodeB).t; node5 != null; node5 = node5.k) {
                                            if ((node5.h & 16384) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeB = node5;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector2.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector2.c(node5);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector2);
                                }
                            }
                            node4 = node4.j;
                        }
                    }
                    layoutNodeE2 = layoutNodeE2.z();
                    node4 = (layoutNodeE2 == null || (nodeChain = layoutNodeE2.F) == null) ? null : nodeChain.d;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i3 = size - 1;
                        if (!((RotaryInputModifierNode) arrayList.get(size)).j0(rotaryScrollEvent)) {
                            if (i3 < 0) {
                                break;
                            }
                            size = i3;
                        }
                        return true;
                    }
                }
                ?? f = rotaryInputModifierNode.getF();
                ?? mutableVector3 = 0;
                while (f != 0) {
                    if (f instanceof RotaryInputModifierNode) {
                        if (((RotaryInputModifierNode) f).j0(rotaryScrollEvent)) {
                            return true;
                        }
                    } else if ((f.h & 16384) != 0 && (f instanceof DelegatingNode)) {
                        Modifier.Node node6 = ((DelegatingNode) f).t;
                        int i4 = 0;
                        mutableVector3 = mutableVector3;
                        f = f;
                        while (node6 != null) {
                            if ((node6.h & 16384) != 0) {
                                i4++;
                                mutableVector3 = mutableVector3;
                                if (i4 == 1) {
                                    f = node6;
                                } else {
                                    if (mutableVector3 == 0) {
                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (f != 0) {
                                        mutableVector3.c(f);
                                        f = 0;
                                    }
                                    mutableVector3.c(node6);
                                }
                            }
                            node6 = node6.k;
                            mutableVector3 = mutableVector3;
                            f = f;
                        }
                        if (i4 == 1) {
                        }
                    }
                    f = DelegatableNodeKt.b(mutableVector3);
                }
                ?? f2 = rotaryInputModifierNode.getF();
                ?? mutableVector4 = 0;
                while (f2 != 0) {
                    if (f2 instanceof RotaryInputModifierNode) {
                        if (((RotaryInputModifierNode) f2).i0(rotaryScrollEvent)) {
                            return true;
                        }
                    } else if ((f2.h & 16384) != 0 && (f2 instanceof DelegatingNode)) {
                        Modifier.Node node7 = ((DelegatingNode) f2).t;
                        int i5 = 0;
                        mutableVector4 = mutableVector4;
                        f2 = f2;
                        while (node7 != null) {
                            if ((node7.h & 16384) != 0) {
                                i5++;
                                mutableVector4 = mutableVector4;
                                if (i5 == 1) {
                                    f2 = node7;
                                } else {
                                    if (mutableVector4 == 0) {
                                        mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (f2 != 0) {
                                        mutableVector4.c(f2);
                                        f2 = 0;
                                    }
                                    mutableVector4.c(node7);
                                }
                            }
                            node7 = node7.k;
                            mutableVector4 = mutableVector4;
                            f2 = f2;
                        }
                        if (i5 == 1) {
                        }
                    }
                    f2 = DelegatableNodeKt.b(mutableVector4);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        if (((RotaryInputModifierNode) arrayList.get(i6)).i0(rotaryScrollEvent)) {
                            return true;
                        }
                    }
                }
            } else {
                j.m("visitAncestors called on an unattached node");
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void g(boolean z, boolean z2) {
        FocusStateImpl focusStateImpl;
        int iOrdinal;
        FocusTransactionManager focusTransactionManager = this.c;
        try {
            if (focusTransactionManager.c) {
                FocusTransactionManager.a(focusTransactionManager);
            }
            focusTransactionManager.c = true;
            FocusTargetNode focusTargetNode = this.a;
            if (!z && ((iOrdinal = FocusTransactionsKt.c(focusTargetNode, 8).ordinal()) == 1 || iOrdinal == 2 || iOrdinal == 3)) {
                FocusTransactionManager.b(focusTransactionManager);
                return;
            }
            FocusStateImpl focusStateImplO1 = focusTargetNode.O1();
            if (FocusTransactionsKt.a(focusTargetNode, z, z2)) {
                int iOrdinal2 = focusStateImplO1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    focusStateImpl = FocusStateImpl.f;
                } else {
                    if (iOrdinal2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    focusStateImpl = FocusStateImpl.h;
                }
                focusTargetNode.R1(focusStateImpl);
            }
            FocusTransactionManager.b(focusTransactionManager);
        } catch (Throwable th) {
            FocusTransactionManager.b(focusTransactionManager);
            throw th;
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* JADX INFO: renamed from: h, reason: from getter */
    public final FocusTransactionManager getC() {
        return this.c;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void i(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        FocusInvalidationManager focusInvalidationManager = this.b;
        focusInvalidationManager.a(focusInvalidationManager.d, focusPropertiesModifierNode);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final Rect j() {
        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(this.a);
        if (focusTargetNodeA != null) {
            return FocusTraversalKt.b(focusTargetNodeA);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    @Override // androidx.compose.ui.focus.FocusManager
    public final boolean k(int i) {
        FocusRequester focusRequester;
        boolean zA;
        boolean zK;
        FocusTargetNode focusTargetNode;
        NodeChain nodeChain;
        Boolean boolJ;
        FocusTargetNode focusTargetNode2 = this.a;
        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(focusTargetNode2);
        if (focusTargetNodeA != null) {
            LayoutDirection layoutDirection = this.e;
            if (layoutDirection == null) {
                Intrinsics.f("layoutDirection");
                throw null;
            }
            FocusPropertiesImpl focusPropertiesImplN1 = focusTargetNodeA.N1();
            FocusRequester focusRequester2 = focusPropertiesImplN1.h;
            FocusRequester focusRequester3 = focusPropertiesImplN1.i;
            int i2 = 4;
            if (i == 1) {
                focusRequester = focusPropertiesImplN1.b;
            } else if (i == 2) {
                focusRequester = focusPropertiesImplN1.c;
            } else if (i == 5) {
                focusRequester = focusPropertiesImplN1.d;
            } else if (i == 6) {
                focusRequester = focusPropertiesImplN1.e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        y5.d();
                        return false;
                    }
                    focusRequester2 = focusRequester3;
                }
                focusRequester = focusRequester2 == FocusRequester.b ? null : focusRequester2;
                if (focusRequester == null) {
                    focusRequester = focusPropertiesImplN1.f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    focusRequester2 = focusRequester3;
                } else if (iOrdinal2 != 1) {
                    y5.d();
                    return false;
                }
                focusRequester = focusRequester2 == FocusRequester.b ? null : focusRequester2;
                if (focusRequester == null) {
                    focusRequester = focusPropertiesImplN1.g;
                }
            } else if (i == 7) {
                focusRequester = (FocusRequester) focusPropertiesImplN1.j.i(new FocusDirection(i));
            } else {
                if (i != 8) {
                    j.m("invalid FocusDirection");
                    return false;
                }
                focusRequester = (FocusRequester) focusPropertiesImplN1.k.i(new FocusDirection(i));
            }
            if (focusRequester == FocusRequester.b) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                LayoutDirection layoutDirection2 = this.e;
                if (layoutDirection2 == null) {
                    Intrinsics.f("layoutDirection");
                    throw null;
                }
                FocusOwnerImpl$moveFocus$foundNextItem$1 focusOwnerImpl$moveFocus$foundNextItem$1 = new FocusOwnerImpl$moveFocus$foundNextItem$1(focusTargetNodeA, this, i, booleanRef);
                if (i == 1 || i == 2) {
                    if (i == 1) {
                        zA = OneDimensionalFocusSearchKt.b(focusTargetNode2, focusOwnerImpl$moveFocus$foundNextItem$1);
                    } else {
                        if (i != 2) {
                            j.m("This function should only be used for 1-D focus search");
                            return false;
                        }
                        zA = OneDimensionalFocusSearchKt.a(focusTargetNode2, focusOwnerImpl$moveFocus$foundNextItem$1);
                    }
                } else if (i == 3 || i == 4 || i == 5 || i == 6) {
                    Boolean boolJ2 = TwoDimensionalFocusSearchKt.j(focusTargetNode2, i, focusOwnerImpl$moveFocus$foundNextItem$1);
                    if (boolJ2 != null) {
                        zA = boolJ2.booleanValue();
                    } else {
                        zA = false;
                    }
                } else if (i == 7) {
                    int iOrdinal3 = layoutDirection2.ordinal();
                    if (iOrdinal3 != 0) {
                        if (iOrdinal3 != 1) {
                            y5.d();
                            return false;
                        }
                        i2 = 3;
                    }
                    FocusTargetNode focusTargetNodeA2 = FocusTraversalKt.a(focusTargetNode2);
                    if (focusTargetNodeA2 == null || (boolJ = TwoDimensionalFocusSearchKt.j(focusTargetNodeA2, i2, focusOwnerImpl$moveFocus$foundNextItem$1)) == null) {
                        zA = false;
                    } else {
                        zA = boolJ.booleanValue();
                    }
                } else {
                    if (i != 8) {
                        j.w(FocusDirection.a(i), "Focus search invoked with invalid FocusDirection ");
                        return false;
                    }
                    FocusTargetNode focusTargetNodeA3 = FocusTraversalKt.a(focusTargetNode2);
                    if (focusTargetNodeA3 == null) {
                        focusTargetNode = null;
                        break;
                    }
                    Modifier.Node node = focusTargetNodeA3.f;
                    if (!node.r) {
                        j.m("visitAncestors called on an unattached node");
                        return false;
                    }
                    Modifier.Node node2 = node.j;
                    LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNodeA3);
                    loop0: while (true) {
                        if (layoutNodeE == null) {
                            focusTargetNode = null;
                            break;
                        }
                        if ((layoutNodeE.F.e.i & 1024) != 0) {
                            while (node2 != null) {
                                if ((node2.h & 1024) != 0) {
                                    Modifier.Node nodeB = node2;
                                    MutableVector mutableVector = null;
                                    while (nodeB != null) {
                                        if (nodeB instanceof FocusTargetNode) {
                                            FocusTargetNode focusTargetNode3 = (FocusTargetNode) nodeB;
                                            if (focusTargetNode3.N1().a) {
                                                focusTargetNode = focusTargetNode3;
                                                break loop0;
                                            }
                                        } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                            int i3 = 0;
                                            for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                                if ((node3.h & 1024) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        nodeB = node3;
                                                    } else {
                                                        if (mutableVector == null) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeB != null) {
                                                            mutableVector.c(nodeB);
                                                            nodeB = null;
                                                        }
                                                        mutableVector.c(node3);
                                                    }
                                                }
                                            }
                                            if (i3 == 1) {
                                            }
                                        }
                                        nodeB = DelegatableNodeKt.b(mutableVector);
                                    }
                                }
                                node2 = node2.j;
                            }
                        }
                        layoutNodeE = layoutNodeE.z();
                        node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
                    }
                    if (focusTargetNode == null || focusTargetNode == focusTargetNode2) {
                        zA = false;
                    } else {
                        zA = ((Boolean) focusOwnerImpl$moveFocus$foundNextItem$1.i(focusTargetNode)).booleanValue();
                    }
                }
                if (!booleanRef.f) {
                    if (!zA) {
                        if (focusTargetNode2.O1().b() && !focusTargetNode2.O1().a() && (i == 1 || i == 2)) {
                            g(false, true);
                            if (focusTargetNode2.O1().a()) {
                                zK = k(i);
                            } else {
                                zK = false;
                            }
                        } else {
                            zK = false;
                        }
                        if (zK) {
                        }
                    }
                }
            } else if (focusRequester == FocusRequester.c || !focusRequester.a()) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public final boolean l(KeyEvent keyEvent) {
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode;
        int size;
        NodeChain nodeChain;
        ?? B;
        NodeChain nodeChain2;
        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(this.a);
        if (focusTargetNodeA != null) {
            Modifier.Node node = focusTargetNodeA.f;
            if (!node.r) {
                j.m("visitAncestors called on an unattached node");
                return false;
            }
            Modifier.Node node2 = node.j;
            LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNodeA);
            loop0: while (true) {
                if (layoutNodeE == null) {
                    B = 0;
                    break;
                }
                if ((layoutNodeE.F.e.i & 131072) != 0) {
                    while (node2 != null) {
                        if ((node2.h & 131072) != 0) {
                            ?? mutableVector = 0;
                            B = node2;
                            while (B != 0) {
                                if (B instanceof SoftKeyboardInterceptionModifierNode) {
                                    break loop0;
                                }
                                if ((B.h & 131072) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node3 != null) {
                                        if ((node3.h & 131072) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
                                                B = node3;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node3);
                                            }
                                        }
                                        node3 = node3.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                        node2 = node2.j;
                    }
                }
                layoutNodeE = layoutNodeE.z();
                node2 = (layoutNodeE == null || (nodeChain2 = layoutNodeE.F) == null) ? null : nodeChain2.d;
            }
            softKeyboardInterceptionModifierNode = (SoftKeyboardInterceptionModifierNode) B;
        } else {
            softKeyboardInterceptionModifierNode = null;
        }
        if (softKeyboardInterceptionModifierNode != null) {
            if (softKeyboardInterceptionModifierNode.getF().r) {
                Modifier.Node node4 = softKeyboardInterceptionModifierNode.getF().j;
                LayoutNode layoutNodeE2 = DelegatableNodeKt.e(softKeyboardInterceptionModifierNode);
                ArrayList arrayList = null;
                while (layoutNodeE2 != null) {
                    if ((layoutNodeE2.F.e.i & 131072) != 0) {
                        while (node4 != null) {
                            if ((node4.h & 131072) != 0) {
                                Modifier.Node nodeB = node4;
                                MutableVector mutableVector2 = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof SoftKeyboardInterceptionModifierNode) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(nodeB);
                                    } else if ((nodeB.h & 131072) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node5 = ((DelegatingNode) nodeB).t; node5 != null; node5 = node5.k) {
                                            if ((node5.h & 131072) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeB = node5;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector2.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector2.c(node5);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector2);
                                }
                            }
                            node4 = node4.j;
                        }
                    }
                    layoutNodeE2 = layoutNodeE2.z();
                    node4 = (layoutNodeE2 == null || (nodeChain = layoutNodeE2.F) == null) ? null : nodeChain.d;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i3 = size - 1;
                        if (!((SoftKeyboardInterceptionModifierNode) arrayList.get(size)).L(keyEvent)) {
                            if (i3 < 0) {
                                break;
                            }
                            size = i3;
                        }
                        return true;
                    }
                }
                ?? f = softKeyboardInterceptionModifierNode.getF();
                ?? mutableVector3 = 0;
                while (f != 0) {
                    if (f instanceof SoftKeyboardInterceptionModifierNode) {
                        if (((SoftKeyboardInterceptionModifierNode) f).L(keyEvent)) {
                            return true;
                        }
                    } else if ((f.h & 131072) != 0 && (f instanceof DelegatingNode)) {
                        Modifier.Node node6 = ((DelegatingNode) f).t;
                        int i4 = 0;
                        mutableVector3 = mutableVector3;
                        f = f;
                        while (node6 != null) {
                            if ((node6.h & 131072) != 0) {
                                i4++;
                                mutableVector3 = mutableVector3;
                                if (i4 == 1) {
                                    f = node6;
                                } else {
                                    if (mutableVector3 == 0) {
                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (f != 0) {
                                        mutableVector3.c(f);
                                        f = 0;
                                    }
                                    mutableVector3.c(node6);
                                }
                            }
                            node6 = node6.k;
                            mutableVector3 = mutableVector3;
                            f = f;
                        }
                        if (i4 == 1) {
                        }
                    }
                    f = DelegatableNodeKt.b(mutableVector3);
                }
                ?? f2 = softKeyboardInterceptionModifierNode.getF();
                ?? mutableVector4 = 0;
                while (f2 != 0) {
                    if (f2 instanceof SoftKeyboardInterceptionModifierNode) {
                        if (((SoftKeyboardInterceptionModifierNode) f2).F0(keyEvent)) {
                            return true;
                        }
                    } else if ((f2.h & 131072) != 0 && (f2 instanceof DelegatingNode)) {
                        Modifier.Node node7 = ((DelegatingNode) f2).t;
                        int i5 = 0;
                        mutableVector4 = mutableVector4;
                        f2 = f2;
                        while (node7 != null) {
                            if ((node7.h & 131072) != 0) {
                                i5++;
                                mutableVector4 = mutableVector4;
                                if (i5 == 1) {
                                    f2 = node7;
                                } else {
                                    if (mutableVector4 == 0) {
                                        mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (f2 != 0) {
                                        mutableVector4.c(f2);
                                        f2 = 0;
                                    }
                                    mutableVector4.c(node7);
                                }
                            }
                            node7 = node7.k;
                            mutableVector4 = mutableVector4;
                            f2 = f2;
                        }
                        if (i5 == 1) {
                        }
                    }
                    f2 = DelegatableNodeKt.b(mutableVector4);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        if (((SoftKeyboardInterceptionModifierNode) arrayList.get(i6)).F0(keyEvent)) {
                            return true;
                        }
                    }
                }
            } else {
                j.m("visitAncestors called on an unattached node");
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void m() {
        FocusTransactionsKt.a(this.a, true, true);
    }

    @Override // androidx.compose.ui.focus.FocusManager
    public final void n(boolean z) {
        g(z, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v93 */
    /* JADX WARN: Type inference failed for: r6v94 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r8v26 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public final boolean o(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        Modifier.Node f;
        int size;
        NodeChain nodeChain;
        ?? B;
        NodeChain nodeChain2;
        int i;
        long j;
        int iNumberOfTrailingZeros2;
        int i2;
        long[] jArr;
        long[] jArr2;
        long jA = Key_androidKt.a(keyEvent.getKeyCode());
        int iB = KeyEvent_androidKt.b(keyEvent);
        int i3 = -862048943;
        long j2 = -9187201950435737472L;
        int i4 = 1;
        if (iB != 2) {
            if (iB == 1) {
                MutableLongSet mutableLongSet = this.f;
                if (mutableLongSet != null && mutableLongSet.a(jA)) {
                    MutableLongSet mutableLongSet2 = this.f;
                    if (mutableLongSet2 != null) {
                        int iHashCode = Long.hashCode(jA) * (-862048943);
                        int i5 = iHashCode ^ (iHashCode << 16);
                        int i6 = i5 & 127;
                        int i7 = mutableLongSet2.c;
                        int i8 = (i5 >>> 7) & i7;
                        int i9 = 0;
                        loop20: while (true) {
                            long[] jArr3 = mutableLongSet2.a;
                            int i10 = i8 >> 3;
                            int i11 = (i8 & 7) << 3;
                            long j3 = ((jArr3[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr3[i10] >>> i11);
                            long j4 = (((long) i6) * 72340172838076673L) ^ j3;
                            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i7;
                                if (mutableLongSet2.b[iNumberOfTrailingZeros] == jA) {
                                    break loop20;
                                }
                            }
                            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                                iNumberOfTrailingZeros = -1;
                                break;
                            }
                            i9 += 8;
                            i8 = (i8 + i9) & i7;
                        }
                        if (iNumberOfTrailingZeros >= 0) {
                            mutableLongSet2.d--;
                            long[] jArr4 = mutableLongSet2.a;
                            int i12 = mutableLongSet2.c;
                            int i13 = iNumberOfTrailingZeros >> 3;
                            int i14 = (iNumberOfTrailingZeros & 7) << 3;
                            long j6 = (jArr4[i13] & (~(255 << i14))) | (254 << i14);
                            jArr4[i13] = j6;
                            jArr4[(((iNumberOfTrailingZeros - 7) & i12) + (i12 & 7)) >> 3] = j6;
                        }
                    }
                }
            }
            return false;
        }
        MutableLongSet mutableLongSet3 = this.f;
        if (mutableLongSet3 == null) {
            mutableLongSet3 = new MutableLongSet(3);
            this.f = mutableLongSet3;
        }
        MutableLongSet mutableLongSet4 = mutableLongSet3;
        int iHashCode2 = Long.hashCode(jA) * (-862048943);
        int i15 = iHashCode2 ^ (iHashCode2 << 16);
        int i16 = i15 >>> 7;
        int i17 = i15 & 127;
        int i18 = mutableLongSet4.c;
        int i19 = i16 & i18;
        int i20 = 0;
        loop0: while (true) {
            long[] jArr5 = mutableLongSet4.a;
            int i21 = i19 >> 3;
            int i22 = (i19 & 7) << 3;
            long j7 = (jArr5[i21] >>> i22) | ((jArr5[i21 + 1] << (64 - i22)) & ((-i22) >> 63));
            int i23 = i3;
            long j8 = i17;
            int i24 = i18;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                iNumberOfTrailingZeros2 = (i19 + (Long.numberOfTrailingZeros(j10) >> 3)) & i24;
                if (mutableLongSet4.b[iNumberOfTrailingZeros2] == jA) {
                    break loop0;
                }
            }
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iB2 = mutableLongSet4.b(i16);
                if (mutableLongSet4.e != 0 || ((mutableLongSet4.a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    i = 1;
                    j = 128;
                } else {
                    int i25 = mutableLongSet4.c;
                    if (i25 > 8) {
                        j = 128;
                        if (Long.compareUnsigned(((long) mutableLongSet4.d) * 32, ((long) i25) * 25) <= 0) {
                            long[] jArr6 = mutableLongSet4.a;
                            int i26 = mutableLongSet4.c;
                            long[] jArr7 = mutableLongSet4.b;
                            int i27 = (i26 + 7) >> 3;
                            int i28 = 0;
                            while (i28 < i27) {
                                long j11 = j2;
                                long j12 = jArr6[i28] & j11;
                                jArr6[i28] = ((~j12) + (j12 >>> 7)) & (-72340172838076674L);
                                i28++;
                                j2 = j11;
                                i4 = i4;
                                i16 = i16;
                            }
                            i = i4;
                            i2 = i16;
                            int iZ = ArraysKt.z(jArr6);
                            int i29 = iZ - 1;
                            jArr6[i29] = (jArr6[i29] & 72057594037927935L) | (-72057594037927936L);
                            jArr6[iZ] = jArr6[0];
                            int i30 = 0;
                            while (i30 != i26) {
                                int i31 = i30 >> 3;
                                int i32 = (i30 & 7) << 3;
                                long j13 = (jArr6[i31] >> i32) & 255;
                                if (j13 != 128 && j13 == 254) {
                                    int iHashCode3 = Long.hashCode(jArr7[i30]) * i23;
                                    int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                    int i34 = i33 >>> 7;
                                    int iB3 = mutableLongSet4.b(i34);
                                    int i35 = i34 & i26;
                                    if (((iB3 - i35) & i26) / 8 == ((i30 - i35) & i26) / 8) {
                                        jArr2 = jArr7;
                                        jArr6[i31] = (jArr6[i31] & (~(255 << i32))) | (((long) (i33 & 127)) << i32);
                                        jArr6[jArr6.length - 1] = (jArr6[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    } else {
                                        jArr2 = jArr7;
                                        int i36 = iB3 >> 3;
                                        long j14 = jArr6[i36];
                                        int i37 = (iB3 & 7) << 3;
                                        if (((j14 >> i37) & 255) == 128) {
                                            jArr6[i36] = (j14 & (~(255 << i37))) | (((long) (i33 & 127)) << i37);
                                            jArr6[i31] = (jArr6[i31] & (~(255 << i32))) | (128 << i32);
                                            jArr2[iB3] = jArr2[i30];
                                            jArr2[i30] = 0;
                                        } else {
                                            jArr6[i36] = (((long) (i33 & 127)) << i37) | (j14 & (~(255 << i37)));
                                            long j15 = jArr2[iB3];
                                            jArr2[iB3] = jArr2[i30];
                                            jArr2[i30] = j15;
                                            i30--;
                                        }
                                        jArr6[jArr6.length - 1] = (jArr6[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    }
                                    i30++;
                                    i26 = i26;
                                    jArr7 = jArr2;
                                } else {
                                    i30++;
                                }
                            }
                            mutableLongSet4.e = ScatterMapKt.a(mutableLongSet4.c) - mutableLongSet4.d;
                        }
                        iB2 = mutableLongSet4.b(i2);
                    } else {
                        j = 128;
                    }
                    i = 1;
                    i2 = i16;
                    int iB4 = ScatterMapKt.b(mutableLongSet4.c);
                    long[] jArr8 = mutableLongSet4.a;
                    long[] jArr9 = mutableLongSet4.b;
                    int i38 = mutableLongSet4.c;
                    mutableLongSet4.c(iB4);
                    long[] jArr10 = mutableLongSet4.a;
                    long[] jArr11 = mutableLongSet4.b;
                    int i39 = mutableLongSet4.c;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr8[i40 >> 3] >> ((i40 & 7) << 3)) & 255) < j) {
                            long j16 = jArr9[i40];
                            int iHashCode4 = Long.hashCode(j16) * i23;
                            int i41 = iHashCode4 ^ (iHashCode4 << 16);
                            jArr = jArr10;
                            int iB5 = mutableLongSet4.b(i41 >>> 7);
                            int i42 = iB5 >> 3;
                            int i43 = (iB5 & 7) << 3;
                            long j17 = (jArr[i42] & (~(255 << i43))) | (((long) (i41 & 127)) << i43);
                            jArr[i42] = j17;
                            jArr[(((iB5 - 7) & i39) + (i39 & 7)) >> 3] = j17;
                            jArr11[iB5] = j16;
                        } else {
                            jArr = jArr10;
                        }
                        i40++;
                        jArr8 = jArr8;
                        jArr10 = jArr;
                        jArr9 = jArr9;
                    }
                    iB2 = mutableLongSet4.b(i2);
                }
                iNumberOfTrailingZeros2 = iB2;
                mutableLongSet4.d++;
                int i44 = mutableLongSet4.e;
                long[] jArr12 = mutableLongSet4.a;
                int i45 = iNumberOfTrailingZeros2 >> 3;
                long j18 = jArr12[i45];
                int i46 = (iNumberOfTrailingZeros2 & 7) << 3;
                mutableLongSet4.e = i44 - (((j18 >> i46) & 255) == j ? i : 0);
                int i47 = mutableLongSet4.c;
                long j19 = (j18 & (~(255 << i46))) | (j8 << i46);
                jArr12[i45] = j19;
                jArr12[(((iNumberOfTrailingZeros2 - 7) & i47) + (i47 & 7)) >> 3] = j19;
                break;
            }
            i20 += 8;
            i19 = (i19 + i20) & i24;
            i3 = i23;
            i18 = i24;
        }
        mutableLongSet4.b[iNumberOfTrailingZeros2] = jA;
        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(this.a);
        if (focusTargetNodeA == null) {
            j.m("Event can't be processed because we do not have an active focus target.");
            return false;
        }
        Modifier.Node node = focusTargetNodeA.f;
        if (!node.r) {
            j.m("visitLocalDescendants called on an unattached node");
            return false;
        }
        if ((node.i & 9216) != 0) {
            f = null;
            for (Modifier.Node node2 = node.k; node2 != null; node2 = node2.k) {
                int i48 = node2.h;
                if ((i48 & 9216) != 0) {
                    if ((i48 & 1024) != 0) {
                        break;
                    }
                    f = node2;
                }
            }
        } else {
            f = null;
        }
        if (f == null) {
            Modifier.Node node3 = focusTargetNodeA.f;
            if (!node3.r) {
                j.m("visitAncestors called on an unattached node");
                return false;
            }
            Modifier.Node node4 = node3.j;
            LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNodeA);
            loop3: while (true) {
                if (layoutNodeE == null) {
                    B = 0;
                    break;
                }
                if ((layoutNodeE.F.e.i & 8192) != 0) {
                    while (node4 != null) {
                        if ((node4.h & 8192) != 0) {
                            B = node4;
                            ?? mutableVector = 0;
                            while (B != 0) {
                                if (B instanceof KeyInputModifierNode) {
                                    break loop3;
                                }
                                if ((B.h & 8192) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node5 = ((DelegatingNode) B).t;
                                    int i49 = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node5 != null) {
                                        if ((node5.h & 8192) != 0) {
                                            i49++;
                                            mutableVector = mutableVector;
                                            if (i49 == 1) {
                                                B = node5;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node5);
                                            }
                                        }
                                        node5 = node5.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i49 == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                        node4 = node4.j;
                    }
                }
                layoutNodeE = layoutNodeE.z();
                node4 = (layoutNodeE == null || (nodeChain2 = layoutNodeE.F) == null) ? null : nodeChain2.d;
            }
            KeyInputModifierNode keyInputModifierNode = (KeyInputModifierNode) B;
            f = keyInputModifierNode != null ? keyInputModifierNode.getF() : null;
        }
        if (f != null) {
            Modifier.Node node6 = f.f;
            if (node6.r) {
                Modifier.Node node7 = node6.j;
                LayoutNode layoutNodeE2 = DelegatableNodeKt.e(f);
                ArrayList arrayList = null;
                while (layoutNodeE2 != null) {
                    if ((layoutNodeE2.F.e.i & 8192) != 0) {
                        while (node7 != null) {
                            if ((node7.h & 8192) != 0) {
                                Modifier.Node nodeB = node7;
                                MutableVector mutableVector2 = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof KeyInputModifierNode) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(nodeB);
                                    } else if ((nodeB.h & 8192) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i50 = 0;
                                        for (Modifier.Node node8 = ((DelegatingNode) nodeB).t; node8 != null; node8 = node8.k) {
                                            if ((node8.h & 8192) != 0) {
                                                i50++;
                                                if (i50 == 1) {
                                                    nodeB = node8;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector2.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector2.c(node8);
                                                }
                                            }
                                        }
                                        if (i50 == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector2);
                                }
                            }
                            node7 = node7.j;
                        }
                    }
                    layoutNodeE2 = layoutNodeE2.z();
                    node7 = (layoutNodeE2 == null || (nodeChain = layoutNodeE2.F) == null) ? null : nodeChain.d;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i51 = size - 1;
                        if (((KeyInputModifierNode) arrayList.get(size)).A(keyEvent)) {
                            return true;
                        }
                        if (i51 < 0) {
                            break;
                        }
                        size = i51;
                    }
                }
                ?? B2 = f.f;
                ?? mutableVector3 = 0;
                while (B2 != 0) {
                    if (B2 instanceof KeyInputModifierNode) {
                        if (((KeyInputModifierNode) B2).A(keyEvent)) {
                            return true;
                        }
                    } else if ((B2.h & 8192) != 0 && (B2 instanceof DelegatingNode)) {
                        Modifier.Node node9 = ((DelegatingNode) B2).t;
                        int i52 = 0;
                        B2 = B2;
                        mutableVector3 = mutableVector3;
                        while (node9 != null) {
                            if ((node9.h & 8192) != 0) {
                                i52++;
                                mutableVector3 = mutableVector3;
                                if (i52 == 1) {
                                    B2 = node9;
                                } else {
                                    if (mutableVector3 == 0) {
                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B2 != 0) {
                                        mutableVector3.c(B2);
                                        B2 = 0;
                                    }
                                    mutableVector3.c(node9);
                                }
                            }
                            node9 = node9.k;
                            B2 = B2;
                            mutableVector3 = mutableVector3;
                        }
                        if (i52 == 1) {
                        }
                    }
                    B2 = DelegatableNodeKt.b(mutableVector3);
                }
                ?? B3 = f.f;
                ?? mutableVector4 = 0;
                while (B3 != 0) {
                    if (B3 instanceof KeyInputModifierNode) {
                        if (((KeyInputModifierNode) B3).e0(keyEvent)) {
                            return true;
                        }
                    } else if ((B3.h & 8192) != 0 && (B3 instanceof DelegatingNode)) {
                        Modifier.Node node10 = ((DelegatingNode) B3).t;
                        int i53 = 0;
                        B3 = B3;
                        mutableVector4 = mutableVector4;
                        while (node10 != null) {
                            if ((node10.h & 8192) != 0) {
                                i53++;
                                mutableVector4 = mutableVector4;
                                if (i53 == 1) {
                                    B3 = node10;
                                } else {
                                    if (mutableVector4 == 0) {
                                        mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B3 != 0) {
                                        mutableVector4.c(B3);
                                        B3 = 0;
                                    }
                                    mutableVector4.c(node10);
                                }
                            }
                            node10 = node10.k;
                            B3 = B3;
                            mutableVector4 = mutableVector4;
                        }
                        if (i53 == 1) {
                        }
                    }
                    B3 = DelegatableNodeKt.b(mutableVector4);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i54 = 0; i54 < size2; i54++) {
                        if (((KeyInputModifierNode) arrayList.get(i54)).e0(keyEvent)) {
                            return true;
                        }
                    }
                }
            } else {
                j.m("visitAncestors called on an unattached node");
            }
        }
        return false;
    }
}
