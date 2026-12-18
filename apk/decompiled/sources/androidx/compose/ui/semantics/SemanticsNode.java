package androidx.compose.ui.semantics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SemanticsNode {
    public final Modifier.Node a;
    public final boolean b;
    public final LayoutNode c;
    public final SemanticsConfiguration d;
    public boolean e;
    public SemanticsNode f;
    public final int g;

    public SemanticsNode(Modifier.Node node, boolean z, LayoutNode layoutNode, SemanticsConfiguration semanticsConfiguration) {
        this.a = node;
        this.b = z;
        this.c = layoutNode;
        this.d = semanticsConfiguration;
        this.g = layoutNode.g;
    }

    public final SemanticsNode a(Role role, Function1 function1) {
        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        semanticsConfiguration.g = false;
        semanticsConfiguration.h = false;
        function1.i(semanticsConfiguration);
        SemanticsNode semanticsNode = new SemanticsNode(new SemanticsNode$fakeSemanticsNode$fakeNode$1(function1), false, new LayoutNode(this.g + (role != null ? 1000000000 : 2000000000), true), semanticsConfiguration);
        semanticsNode.e = true;
        semanticsNode.f = this;
        return semanticsNode;
    }

    public final void b(LayoutNode layoutNode, ArrayList arrayList) {
        MutableVector mutableVectorB = layoutNode.B();
        int i = mutableVectorB.h;
        if (i > 0) {
            Object[] objArr = mutableVectorB.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (layoutNode2.K()) {
                    if (layoutNode2.F.d(8)) {
                        arrayList.add(SemanticsNodeKt.a(layoutNode2, this.b));
                    } else {
                        b(layoutNode2, arrayList);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final NodeCoordinator c() {
        if (this.e) {
            SemanticsNode semanticsNodeI = i();
            if (semanticsNodeI != null) {
                return semanticsNodeI.c();
            }
            return null;
        }
        DelegatableNode delegatableNodeC = SemanticsNodeKt.c(this.c);
        if (delegatableNodeC == null) {
            delegatableNodeC = this.a;
        }
        return DelegatableNodeKt.d(delegatableNodeC, 8);
    }

    public final void d(ArrayList arrayList) {
        List listM = m(false);
        int size = listM.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM.get(i);
            if (semanticsNode.j()) {
                arrayList.add(semanticsNode);
            } else if (!semanticsNode.d.h) {
                semanticsNode.d(arrayList);
            }
        }
    }

    public final Rect e() {
        NodeCoordinator nodeCoordinatorC = c();
        if (nodeCoordinatorC != null) {
            if (!nodeCoordinatorC.Q0().r) {
                nodeCoordinatorC = null;
            }
            if (nodeCoordinatorC != null) {
                return LayoutCoordinatesKt.c(nodeCoordinatorC).r(nodeCoordinatorC, true);
            }
        }
        return Rect.e;
    }

    public final Rect f() {
        NodeCoordinator nodeCoordinatorC = c();
        if (nodeCoordinatorC != null) {
            if (!nodeCoordinatorC.Q0().r) {
                nodeCoordinatorC = null;
            }
            if (nodeCoordinatorC != null) {
                return LayoutCoordinatesKt.b(nodeCoordinatorC);
            }
        }
        return Rect.e;
    }

    public final List g(boolean z, boolean z2) {
        if (!z && this.d.h) {
            return EmptyList.f;
        }
        if (!j()) {
            return m(z2);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final SemanticsConfiguration h() {
        boolean zJ = j();
        SemanticsConfiguration semanticsConfiguration = this.d;
        if (!zJ) {
            return semanticsConfiguration;
        }
        SemanticsConfiguration semanticsConfiguration2 = new SemanticsConfiguration();
        semanticsConfiguration2.g = semanticsConfiguration.g;
        semanticsConfiguration2.h = semanticsConfiguration.h;
        semanticsConfiguration2.f.putAll(semanticsConfiguration.f);
        l(semanticsConfiguration2);
        return semanticsConfiguration2;
    }

    public final SemanticsNode i() {
        SemanticsNode semanticsNode = this.f;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        LayoutNode layoutNode = this.c;
        boolean z = this.b;
        LayoutNode layoutNodeB = z ? SemanticsNodeKt.b(layoutNode, SemanticsNode$parent$1.g) : null;
        if (layoutNodeB == null) {
            layoutNodeB = SemanticsNodeKt.b(layoutNode, SemanticsNode$parent$2.g);
        }
        if (layoutNodeB == null) {
            return null;
        }
        return SemanticsNodeKt.a(layoutNodeB, z);
    }

    public final boolean j() {
        return this.b && this.d.g;
    }

    public final boolean k() {
        return !this.e && g(false, true).isEmpty() && SemanticsNodeKt.b(this.c, SemanticsNode$isUnmergedLeafNode$1.g) == null;
    }

    public final void l(SemanticsConfiguration semanticsConfiguration) {
        if (this.d.h) {
            return;
        }
        List listM = m(false);
        int size = listM.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = (SemanticsNode) listM.get(i);
            if (!semanticsNode.j()) {
                SemanticsConfiguration semanticsConfiguration2 = semanticsNode.d;
                LinkedHashMap linkedHashMap = semanticsConfiguration.f;
                for (Map.Entry entry : semanticsConfiguration2.f.entrySet()) {
                    SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(semanticsPropertyKey);
                    semanticsPropertyKey.getClass();
                    Object objInvoke = semanticsPropertyKey.b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(semanticsPropertyKey, objInvoke);
                    }
                }
                semanticsNode.l(semanticsConfiguration);
            }
        }
    }

    public final List m(boolean z) {
        if (this.e) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList);
        if (z) {
            SemanticsConfiguration semanticsConfiguration = this.d;
            LinkedHashMap linkedHashMap = semanticsConfiguration.f;
            Object obj = linkedHashMap.get(SemanticsProperties.s);
            if (obj == null) {
                obj = null;
            }
            final Role role = (Role) obj;
            if (role != null && semanticsConfiguration.g && !arrayList.isEmpty()) {
                arrayList.add(a(role, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        SemanticsPropertiesKt.q((SemanticsPropertyReceiver) obj2, role.a);
                        return Unit.a;
                    }
                }));
            }
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.a;
            if (linkedHashMap.containsKey(semanticsPropertyKey) && !arrayList.isEmpty() && semanticsConfiguration.g) {
                Object obj2 = linkedHashMap.get(semanticsPropertyKey);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                final String str = list != null ? (String) CollectionsKt.y(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj3) {
                            SemanticsPropertiesKt.k((SemanticsPropertyReceiver) obj3, str);
                            return Unit.a;
                        }
                    }));
                }
            }
        }
        return arrayList;
    }
}
