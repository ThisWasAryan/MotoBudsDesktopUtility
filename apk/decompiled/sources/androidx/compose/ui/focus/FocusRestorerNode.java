package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusRestorerNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FocusRestorerNode extends Modifier.Node implements FocusPropertiesModifierNode, FocusRequesterModifierNode {
    public final Function1 s = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onExit$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            int i = ((FocusDirection) obj).a;
            FocusRestorerNode focusRestorerNode = this.g;
            Modifier.Node nodeB = focusRestorerNode.f;
            MutableVector mutableVector = null;
            while (true) {
                int i2 = 0;
                if (nodeB == null) {
                    Modifier.Node node = focusRestorerNode.f;
                    if (!node.r) {
                        j.m("visitChildren called on an unattached node");
                        return null;
                    }
                    MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                    Modifier.Node node2 = node.k;
                    if (node2 == null) {
                        DelegatableNodeKt.a(mutableVector2, node);
                    } else {
                        mutableVector2.c(node2);
                    }
                    loop2: while (mutableVector2.n()) {
                        Modifier.Node nodeB2 = (Modifier.Node) mutableVector2.p(mutableVector2.h - 1);
                        if ((nodeB2.i & 1024) == 0) {
                            DelegatableNodeKt.a(mutableVector2, nodeB2);
                        } else {
                            while (nodeB2 != null) {
                                if ((nodeB2.h & 1024) != 0) {
                                    MutableVector mutableVector3 = null;
                                    while (nodeB2 != null) {
                                        if (nodeB2 instanceof FocusTargetNode) {
                                            if (FocusRestorerKt.b((FocusTargetNode) nodeB2)) {
                                                break;
                                            }
                                        } else if ((nodeB2.h & 1024) != 0 && (nodeB2 instanceof DelegatingNode)) {
                                            int i3 = 0;
                                            for (Modifier.Node node3 = ((DelegatingNode) nodeB2).t; node3 != null; node3 = node3.k) {
                                                if ((node3.h & 1024) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        nodeB2 = node3;
                                                    } else {
                                                        if (mutableVector3 == null) {
                                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeB2 != null) {
                                                            mutableVector3.c(nodeB2);
                                                            nodeB2 = null;
                                                        }
                                                        mutableVector3.c(node3);
                                                    }
                                                }
                                            }
                                            if (i3 == 1) {
                                            }
                                        }
                                        nodeB2 = DelegatableNodeKt.b(mutableVector3);
                                    }
                                    break;
                                }
                                nodeB2 = nodeB2.k;
                            }
                        }
                    }
                    break;
                }
                if (nodeB instanceof FocusTargetNode) {
                    if (FocusRestorerKt.b((FocusTargetNode) nodeB)) {
                        break;
                    }
                } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                    for (Modifier.Node node4 = ((DelegatingNode) nodeB).t; node4 != null; node4 = node4.k) {
                        if ((node4.h & 1024) != 0) {
                            i2++;
                            if (i2 == 1) {
                                nodeB = node4;
                            } else {
                                if (mutableVector == null) {
                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                }
                                if (nodeB != null) {
                                    mutableVector.c(nodeB);
                                    nodeB = null;
                                }
                                mutableVector.c(node4);
                            }
                        }
                    }
                    if (i2 == 1) {
                    }
                }
                nodeB = DelegatableNodeKt.b(mutableVector);
            }
            return FocusRequester.b;
        }
    };
    public final Function1 t = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            int i = ((FocusDirection) obj).a;
            FocusRestorerNode focusRestorerNode = this.g;
            Modifier.Node nodeB = focusRestorerNode.f;
            MutableVector mutableVector = null;
            while (true) {
                int i2 = 0;
                if (nodeB == null) {
                    Modifier.Node node = focusRestorerNode.f;
                    if (!node.r) {
                        j.m("visitChildren called on an unattached node");
                        return null;
                    }
                    MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                    Modifier.Node node2 = node.k;
                    if (node2 == null) {
                        DelegatableNodeKt.a(mutableVector2, node);
                    } else {
                        mutableVector2.c(node2);
                    }
                    while (mutableVector2.n()) {
                        Modifier.Node nodeB2 = (Modifier.Node) mutableVector2.p(mutableVector2.h - 1);
                        if ((nodeB2.i & 1024) == 0) {
                            DelegatableNodeKt.a(mutableVector2, nodeB2);
                        } else {
                            while (nodeB2 != null) {
                                if ((nodeB2.h & 1024) != 0) {
                                    MutableVector mutableVector3 = null;
                                    while (nodeB2 != null) {
                                        if (nodeB2 instanceof FocusTargetNode) {
                                            if (FocusRestorerKt.a((FocusTargetNode) nodeB2)) {
                                                break;
                                            }
                                        } else if ((nodeB2.h & 1024) != 0 && (nodeB2 instanceof DelegatingNode)) {
                                            int i3 = 0;
                                            for (Modifier.Node node3 = ((DelegatingNode) nodeB2).t; node3 != null; node3 = node3.k) {
                                                if ((node3.h & 1024) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        nodeB2 = node3;
                                                    } else {
                                                        if (mutableVector3 == null) {
                                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeB2 != null) {
                                                            mutableVector3.c(nodeB2);
                                                            nodeB2 = null;
                                                        }
                                                        mutableVector3.c(node3);
                                                    }
                                                }
                                            }
                                            if (i3 == 1) {
                                            }
                                        }
                                        nodeB2 = DelegatableNodeKt.b(mutableVector3);
                                    }
                                    break;
                                }
                                nodeB2 = nodeB2.k;
                            }
                        }
                    }
                    return FocusRequester.b;
                }
                if (nodeB instanceof FocusTargetNode) {
                    if (FocusRestorerKt.a((FocusTargetNode) nodeB)) {
                        break;
                    }
                } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                    for (Modifier.Node node4 = ((DelegatingNode) nodeB).t; node4 != null; node4 = node4.k) {
                        if ((node4.h & 1024) != 0) {
                            i2++;
                            if (i2 == 1) {
                                nodeB = node4;
                            } else {
                                if (mutableVector == null) {
                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                }
                                if (nodeB != null) {
                                    mutableVector.c(nodeB);
                                    nodeB = null;
                                }
                                mutableVector.c(node4);
                            }
                        }
                    }
                    if (i2 == 1) {
                    }
                }
                nodeB = DelegatableNodeKt.b(mutableVector);
            }
            return FocusRequester.c;
        }
    };

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void W(FocusProperties focusProperties) {
        focusProperties.c(this.t);
        focusProperties.a(this.s);
    }
}
