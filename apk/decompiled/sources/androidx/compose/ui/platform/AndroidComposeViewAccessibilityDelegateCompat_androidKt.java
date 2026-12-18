package androidx.compose.ui.platform;

import android.graphics.Region;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidComposeViewAccessibilityDelegateCompat_androidKt {
    public static final Rect a = new Rect(0.0f, 0.0f, 10.0f, 10.0f);

    public static final boolean a(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.h().f.get(SemanticsProperties.i);
        if (obj == null) {
            obj = null;
        }
        return obj == null;
    }

    public static final String b(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final LayoutNode c(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode layoutNodeZ = layoutNode.z(); layoutNodeZ != null; layoutNodeZ = layoutNodeZ.z()) {
            if (((Boolean) function1.i(layoutNodeZ)).booleanValue()) {
                return layoutNodeZ;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[EDGE_INSN: B:43:0x00cc->B:46:0x00e2 BREAK  A[LOOP:1: B:40:0x00c1->B:44:0x00cf]] */
    public static final void d(Region region, SemanticsNode semanticsNode, LinkedHashMap linkedHashMap, SemanticsNode semanticsNode2, Region region2) {
        Rect rect;
        LayoutNode layoutNode;
        SemanticsModifierNode semanticsModifierNodeC;
        int i = semanticsNode.g;
        LayoutNode layoutNode2 = semanticsNode2.c;
        int i2 = semanticsNode2.g;
        boolean z = (layoutNode2.L() && layoutNode2.K()) ? false : true;
        if (!region.isEmpty() || i2 == i) {
            if (!z || semanticsNode2.e) {
                DelegatableNode delegatableNode = semanticsNode2.a;
                SemanticsConfiguration semanticsConfiguration = semanticsNode2.d;
                if (semanticsConfiguration.g && (semanticsModifierNodeC = SemanticsNodeKt.c(layoutNode2)) != null) {
                    delegatableNode = semanticsModifierNodeC;
                }
                Modifier.Node f = delegatableNode.getF();
                Object obj = semanticsConfiguration.f.get(SemanticsActions.b);
                if (obj == null) {
                    obj = null;
                }
                boolean z2 = obj != null;
                if (!f.f.r) {
                    rect = Rect.e;
                    break;
                }
                if (z2) {
                    NodeCoordinator nodeCoordinatorD = DelegatableNodeKt.d(f, 8);
                    if (!nodeCoordinatorD.Q0().r) {
                        rect = Rect.e;
                        break;
                    }
                    LayoutCoordinates layoutCoordinatesC = LayoutCoordinatesKt.c(nodeCoordinatorD);
                    MutableRect mutableRect = nodeCoordinatorD.A;
                    if (mutableRect == null) {
                        mutableRect = new MutableRect();
                        mutableRect.a = 0.0f;
                        mutableRect.b = 0.0f;
                        mutableRect.c = 0.0f;
                        mutableRect.d = 0.0f;
                        nodeCoordinatorD.A = mutableRect;
                    }
                    long jS0 = nodeCoordinatorD.s0(nodeCoordinatorD.M0());
                    mutableRect.a = -Size.d(jS0);
                    mutableRect.b = -Size.b(jS0);
                    mutableRect.c = Size.d(jS0) + nodeCoordinatorD.T();
                    mutableRect.d = Size.b(jS0) + nodeCoordinatorD.O();
                    while (true) {
                        if (nodeCoordinatorD == layoutCoordinatesC) {
                            rect = new Rect(mutableRect.a, mutableRect.b, mutableRect.c, mutableRect.d);
                            break;
                        }
                        nodeCoordinatorD.D1(mutableRect, false, true);
                        if (mutableRect.b()) {
                            rect = Rect.e;
                            break;
                        } else {
                            nodeCoordinatorD = nodeCoordinatorD.p;
                            nodeCoordinatorD.getClass();
                        }
                    }
                } else {
                    NodeCoordinator nodeCoordinatorD2 = DelegatableNodeKt.d(f, 8);
                    rect = LayoutCoordinatesKt.c(nodeCoordinatorD2).r(nodeCoordinatorD2, true);
                }
                int iB = MathKt.b(rect.a);
                int iB2 = MathKt.b(rect.b);
                int iB3 = MathKt.b(rect.c);
                int iB4 = MathKt.b(rect.d);
                region2.set(iB, iB2, iB3, iB4);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (semanticsNode2.e) {
                        SemanticsNode semanticsNodeI = semanticsNode2.i();
                        Rect rectE = (semanticsNodeI == null || (layoutNode = semanticsNodeI.c) == null || !layoutNode.L()) ? a : semanticsNodeI.e();
                        linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, new android.graphics.Rect(MathKt.b(rectE.a), MathKt.b(rectE.b), MathKt.b(rectE.c), MathKt.b(rectE.d))));
                        return;
                    } else {
                        if (i2 == -1) {
                            linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap.put(Integer.valueOf(i2), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                List listG = semanticsNode2.g(false, true);
                for (int size = listG.size() - 1; -1 < size; size--) {
                    d(region, semanticsNode, linkedHashMap, (SemanticsNode) listG.get(size), region2);
                }
                if (f(semanticsNode2)) {
                    region.op(iB, iB2, iB3, iB4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean e(LayoutNode layoutNode, LayoutNode layoutNode2) {
        LayoutNode layoutNodeZ = layoutNode2.z();
        if (layoutNodeZ == null) {
            return false;
        }
        return layoutNodeZ == layoutNode || e(layoutNode, layoutNodeZ);
    }

    public static final boolean f(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
        if (semanticsConfiguration.g) {
            return true;
        }
        Set setKeySet = semanticsConfiguration.f.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((SemanticsPropertyKey) it.next()).c) {
                return true;
            }
        }
        return false;
    }

    public static final AndroidViewHolder g(AndroidViewsHandler androidViewsHandler, int i) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LayoutNode) ((Map.Entry) next).getKey()).g != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }
}
