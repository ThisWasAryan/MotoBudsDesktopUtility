package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import defpackage.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "destination", "Landroidx/compose/ui/focus/FocusTargetNode;", "invoke", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class FocusOwnerImpl$moveFocus$foundNextItem$1 extends Lambda implements Function1<FocusTargetNode, Boolean> {
    public final /* synthetic */ FocusTargetNode g;
    public final /* synthetic */ FocusOwnerImpl h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Ref.BooleanRef j;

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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOwnerImpl$moveFocus$foundNextItem$1(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, int i, Ref.BooleanRef booleanRef) {
        super(1);
        this.g = focusTargetNode;
        this.h = focusOwnerImpl;
        this.i = i;
        this.j = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        boolean zF;
        Modifier.Node nodeB;
        NodeChain nodeChain;
        FocusTargetNode focusTargetNode = (FocusTargetNode) obj;
        if (Intrinsics.a(focusTargetNode, this.g)) {
            return Boolean.FALSE;
        }
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return null;
        }
        Modifier.Node node2 = node.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
        loop0: while (true) {
            zF = true;
            if (layoutNodeE == null) {
                nodeB = null;
                break;
            }
            if ((layoutNodeE.F.e.i & 1024) != 0) {
                while (node2 != null) {
                    if ((node2.h & 1024) != 0) {
                        nodeB = node2;
                        MutableVector mutableVector = null;
                        while (nodeB != null) {
                            if (nodeB instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i == 1) {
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
        if (nodeB == null) {
            j.m("Focus search landed at the root.");
            return null;
        }
        FocusTransactionManager focusTransactionManager = this.h.c;
        int i2 = this.i;
        Ref.BooleanRef booleanRef = this.j;
        try {
            if (focusTransactionManager.c) {
                FocusTransactionManager.a(focusTransactionManager);
            }
            focusTransactionManager.c = true;
            int iOrdinal = FocusTransactionsKt.e(focusTargetNode, i2).ordinal();
            if (iOrdinal == 0) {
                zF = FocusTransactionsKt.f(focusTargetNode);
            } else if (iOrdinal == 1) {
                booleanRef.f = true;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                booleanRef.f = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zF);
            FocusTransactionManager.b(focusTransactionManager);
            return boolValueOf;
        } catch (Throwable th) {
            FocusTransactionManager.b(focusTransactionManager);
            throw th;
        }
    }
}
