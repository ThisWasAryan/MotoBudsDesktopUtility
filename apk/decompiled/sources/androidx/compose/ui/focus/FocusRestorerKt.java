package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusRestorerKt {
    public static final boolean a(FocusTargetNode focusTargetNode) {
        SaveableStateRegistry saveableStateRegistry;
        Object objC;
        if (focusTargetNode.v == 0 && (saveableStateRegistry = (SaveableStateRegistry) CompositionLocalConsumerModifierNodeKt.a(focusTargetNode, SaveableStateRegistryKt.a)) != null && (objC = saveableStateRegistry.c("previouslyFocusedChildHash")) != null) {
            focusTargetNode.v = ((Integer) objC).intValue();
        }
        if (focusTargetNode.v != 0) {
            Modifier.Node node = focusTargetNode.f;
            if (!node.r) {
                j.m("visitChildren called on an unattached node");
                return false;
            }
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.k;
            if (node2 == null) {
                DelegatableNodeKt.a(mutableVector, node);
            } else {
                mutableVector.c(node2);
            }
            loop0: while (mutableVector.n()) {
                Modifier.Node nodeB = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                if ((nodeB.i & 1024) == 0) {
                    DelegatableNodeKt.a(mutableVector, nodeB);
                } else {
                    while (nodeB != null) {
                        if ((nodeB.h & 1024) != 0) {
                            MutableVector mutableVector2 = null;
                            while (nodeB != null) {
                                if (nodeB instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeB;
                                    if (DelegatableNodeKt.e(focusTargetNode2).h == focusTargetNode.v) {
                                        if (a(focusTargetNode2) || FocusTransactionsKt.g(focusTargetNode2)) {
                                            return true;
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
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeB != null) {
                                                    mutableVector2.c(nodeB);
                                                    nodeB = null;
                                                }
                                                mutableVector2.c(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeB = DelegatableNodeKt.b(mutableVector2);
                            }
                            break;
                        }
                        nodeB = nodeB.k;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(final FocusTargetNode focusTargetNode) {
        if (focusTargetNode.O1().b()) {
            Modifier.Node node = focusTargetNode.f;
            if (!node.r) {
                j.m("visitChildren called on an unattached node");
                return false;
            }
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.k;
            if (node2 == null) {
                DelegatableNodeKt.a(mutableVector, node);
            } else {
                mutableVector.c(node2);
            }
            while (mutableVector.n()) {
                Modifier.Node nodeB = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                if ((nodeB.i & 1024) == 0) {
                    DelegatableNodeKt.a(mutableVector, nodeB);
                } else {
                    while (nodeB != null) {
                        if ((nodeB.h & 1024) != 0) {
                            MutableVector mutableVector2 = null;
                            while (nodeB != null) {
                                if (nodeB instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeB;
                                    if (focusTargetNode2.O1().b()) {
                                        focusTargetNode.v = DelegatableNodeKt.e(focusTargetNode2).h;
                                        SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) CompositionLocalConsumerModifierNodeKt.a(focusTargetNode, SaveableStateRegistryKt.a);
                                        if (saveableStateRegistry != null) {
                                            saveableStateRegistry.d("previouslyFocusedChildHash", new Function0<Object>() { // from class: androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Integer.valueOf(focusTargetNode.v);
                                                }
                                            });
                                        }
                                        return true;
                                    }
                                } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                        if ((node3.h & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeB = node3;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeB != null) {
                                                    mutableVector2.c(nodeB);
                                                    nodeB = null;
                                                }
                                                mutableVector2.c(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeB = DelegatableNodeKt.b(mutableVector2);
                            }
                            break;
                        }
                        nodeB = nodeB.k;
                    }
                }
            }
        }
        return false;
    }
}
