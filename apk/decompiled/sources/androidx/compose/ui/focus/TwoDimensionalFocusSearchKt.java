package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TwoDimensionalFocusSearchKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[FocusStateImpl.values().length];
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
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final boolean a(Rect rect, Rect rect2, Rect rect3, int i) {
        float f;
        float f2;
        boolean zB = b(i, rect3, rect);
        float f3 = rect3.b;
        float f4 = rect3.d;
        float f5 = rect3.a;
        float f6 = rect3.c;
        float f7 = rect.d;
        float f8 = rect.b;
        float f9 = rect.c;
        float f10 = rect.a;
        if (zB || !b(i, rect2, rect)) {
            return false;
        }
        if (i == 3) {
            if (f10 < f6) {
                return true;
            }
        } else if (i == 4) {
            if (f9 > f5) {
                return true;
            }
        } else if (i == 5) {
            if (f8 < f4) {
                return true;
            }
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return false;
            }
            if (f7 > f3) {
                return true;
            }
        }
        if (i == 3 || i == 4) {
            return true;
        }
        if (i == 3) {
            f = f10 - rect2.c;
        } else if (i == 4) {
            f = rect2.a - f9;
        } else if (i == 5) {
            f = f8 - rect2.d;
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return false;
            }
            f = rect2.b - f7;
        }
        float fMax = Math.max(0.0f, f);
        if (i == 3) {
            f2 = f10 - f5;
        } else if (i == 4) {
            f2 = f6 - f9;
        } else if (i == 5) {
            f2 = f8 - f3;
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return false;
            }
            f2 = f4 - f7;
        }
        return fMax < Math.max(1.0f, f2);
    }

    public static final boolean b(int i, Rect rect, Rect rect2) {
        if (i == 3 || i == 4) {
            if (rect.d > rect2.b && rect.b < rect2.d) {
                return true;
            }
        } else {
            if (i != 5 && i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return false;
            }
            if (rect.c > rect2.a && rect.a < rect2.c) {
                return true;
            }
        }
        return false;
    }

    public static final void c(FocusTargetNode focusTargetNode, MutableVector mutableVector) {
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitChildren called on an unattached node");
            return;
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.k;
        if (node2 == null) {
            DelegatableNodeKt.a(mutableVector2, node);
        } else {
            mutableVector2.c(node2);
        }
        while (mutableVector2.n()) {
            Modifier.Node nodeB = (Modifier.Node) mutableVector2.p(mutableVector2.h - 1);
            if ((nodeB.i & 1024) == 0) {
                DelegatableNodeKt.a(mutableVector2, nodeB);
            } else {
                while (nodeB != null) {
                    if ((nodeB.h & 1024) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeB != null) {
                            if (nodeB instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeB;
                                if (focusTargetNode2.r) {
                                    if (focusTargetNode2.N1().a) {
                                        mutableVector.c(focusTargetNode2);
                                    } else {
                                        c(focusTargetNode2, mutableVector);
                                    }
                                }
                            } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeB = node3;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector3.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector3.c(node3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            nodeB = DelegatableNodeKt.b(mutableVector3);
                        }
                        break;
                    }
                    nodeB = nodeB.k;
                }
            }
        }
    }

    public static final FocusTargetNode d(MutableVector mutableVector, Rect rect, int i) {
        Rect rectJ;
        FocusTargetNode focusTargetNode = null;
        if (i == 3) {
            rectJ = rect.j(rect.g() + 1.0f, 0.0f);
        } else if (i == 4) {
            rectJ = rect.j(-(rect.g() + 1.0f), 0.0f);
        } else if (i == 5) {
            rectJ = rect.j(0.0f, rect.d() + 1.0f);
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return null;
            }
            rectJ = rect.j(0.0f, -(rect.d() + 1.0f));
        }
        int i2 = mutableVector.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector.f;
            int i3 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                if (FocusTraversalKt.d(focusTargetNode2)) {
                    Rect rectB = FocusTraversalKt.b(focusTargetNode2);
                    if (g(i, rectB, rect) && (!g(i, rectJ, rect) || a(rect, rectB, rectJ, i) || (!a(rect, rectJ, rectB, i) && h(i, rect, rectB) < h(i, rect, rectJ)))) {
                        focusTargetNode = focusTargetNode2;
                        rectJ = rectB;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return focusTargetNode;
    }

    public static final boolean e(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        Rect rect;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        c(focusTargetNode, mutableVector);
        if (mutableVector.h <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (mutableVector.m() ? null : mutableVector.f[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.i(focusTargetNode2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                Rect rectB = FocusTraversalKt.b(focusTargetNode);
                float f = rectB.a;
                float f2 = rectB.b;
                rect = new Rect(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    j.m("This function should only be used for 2-D focus search");
                    return false;
                }
                Rect rectB2 = FocusTraversalKt.b(focusTargetNode);
                float f3 = rectB2.c;
                float f4 = rectB2.d;
                rect = new Rect(f3, f4, f3, f4);
            }
            FocusTargetNode focusTargetNodeD = d(mutableVector, rect, i);
            if (focusTargetNodeD != null) {
                return ((Boolean) function1.i(focusTargetNodeD)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean f(final FocusTargetNode focusTargetNode, final FocusTargetNode focusTargetNode2, final int i, final Function1 function1) {
        if (i(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.a(focusTargetNode, i, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope = (BeyondBoundsLayout.BeyondBoundsScope) obj;
                boolean zI = TwoDimensionalFocusSearchKt.i(focusTargetNode, focusTargetNode2, i, function1);
                Boolean boolValueOf = Boolean.valueOf(zI);
                if (zI || !beyondBoundsScope.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(int i, Rect rect, Rect rect2) {
        float f = rect.b;
        float f2 = rect.d;
        float f3 = rect.a;
        float f4 = rect.c;
        float f5 = rect2.b;
        float f6 = rect2.d;
        float f7 = rect2.a;
        float f8 = rect2.c;
        if (i == 3) {
            if ((f8 > f4 || f7 >= f4) && f7 > f3) {
                return true;
            }
        } else if (i == 4) {
            if ((f7 < f3 || f8 <= f3) && f8 < f4) {
                return true;
            }
        } else if (i == 5) {
            if ((f6 > f2 || f5 >= f2) && f5 > f) {
                return true;
            }
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return false;
            }
            if ((f5 < f || f6 <= f) && f6 < f2) {
                return true;
            }
        }
        return false;
    }

    public static final long h(int i, Rect rect, Rect rect2) {
        float f;
        float fD;
        float fD2;
        float f2 = rect.b;
        float f3 = rect.a;
        float f4 = rect2.b;
        float f5 = rect2.a;
        if (i == 3) {
            f = f3 - rect2.c;
        } else if (i == 4) {
            f = f5 - rect.c;
        } else if (i == 5) {
            f = f2 - rect2.d;
        } else {
            if (i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = f4 - rect.d;
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f));
        if (i == 3 || i == 4) {
            fD = (rect.d() / 2.0f) + f2;
            fD2 = (rect2.d() / 2.0f) + f4;
        } else {
            if (i != 5 && i != 6) {
                j.m("This function should only be used for 2-D focus search");
                return 0L;
            }
            fD = (rect.g() / 2.0f) + f3;
            fD2 = (rect2.g() / 2.0f) + f5;
        }
        long jAbs2 = (long) Math.abs(fD - fD2);
        return (jAbs2 * jAbs2) + (13 * jAbs * jAbs);
    }

    public static final boolean i(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1 function1) {
        FocusTargetNode focusTargetNodeD;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitChildren called on an unattached node");
            return false;
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.k;
        if (node2 == null) {
            DelegatableNodeKt.a(mutableVector2, node);
        } else {
            mutableVector2.c(node2);
        }
        while (mutableVector2.n()) {
            Modifier.Node nodeB = (Modifier.Node) mutableVector2.p(mutableVector2.h - 1);
            if ((nodeB.i & 1024) == 0) {
                DelegatableNodeKt.a(mutableVector2, nodeB);
            } else {
                while (nodeB != null) {
                    if ((nodeB.h & 1024) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeB != null) {
                            if (nodeB instanceof FocusTargetNode) {
                                mutableVector.c((FocusTargetNode) nodeB);
                            } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeB = node3;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector3.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector3.c(node3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nodeB = DelegatableNodeKt.b(mutableVector3);
                        }
                        break;
                    }
                    nodeB = nodeB.k;
                }
            }
        }
        while (mutableVector.n() && (focusTargetNodeD = d(mutableVector, FocusTraversalKt.b(focusTargetNode2), i)) != null) {
            if (focusTargetNodeD.N1().a) {
                return ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNodeD)).booleanValue();
            }
            if (f(focusTargetNodeD, focusTargetNode2, i, function1)) {
                return true;
            }
            mutableVector.o(focusTargetNodeD);
        }
        return false;
    }

    public static final Boolean j(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC == null) {
                    j.m("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = focusTargetNodeC.O1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolJ = j(focusTargetNodeC, i, function1);
                        if (!Intrinsics.a(boolJ, Boolean.FALSE)) {
                            return boolJ;
                        }
                        if (focusTargetNodeC.O1() != FocusStateImpl.g) {
                            j.m("Searching for active node in inactive hierarchy");
                            return null;
                        }
                        FocusTargetNode focusTargetNodeA = FocusTraversalKt.a(focusTargetNodeC);
                        if (focusTargetNodeA != null) {
                            return Boolean.valueOf(f(focusTargetNode, focusTargetNodeA, i, function1));
                        }
                        j.m("ActiveParent must have a focusedChild");
                        return null;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            y5.d();
                            return null;
                        }
                        j.m("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                return Boolean.valueOf(f(focusTargetNode, focusTargetNodeC, i, function1));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return focusTargetNode.N1().a ? (Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNode) : Boolean.FALSE;
                }
                y5.d();
                return null;
            }
        }
        return Boolean.valueOf(e(focusTargetNode, i, function1));
    }
}
