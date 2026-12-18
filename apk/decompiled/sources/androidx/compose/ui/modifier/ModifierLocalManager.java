package androidx.compose.ui.modifier;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.j;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalManager;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ModifierLocalManager {
    public final AndroidComposeView a;
    public final MutableVector b = new MutableVector(new BackwardsCompatNode[16]);
    public final MutableVector c = new MutableVector(new ModifierLocal[16]);
    public final MutableVector d = new MutableVector(new LayoutNode[16]);
    public final MutableVector e = new MutableVector(new ModifierLocal[16]);
    public boolean f;

    public ModifierLocalManager(AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(Modifier.Node node, ModifierLocal modifierLocal, HashSet hashSet) {
        Modifier.Node node2 = node.f;
        if (!node2.r) {
            j.m("visitSubtreeIf called on an unattached node");
            return;
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node3 = node2.k;
        if (node3 == null) {
            DelegatableNodeKt.a(mutableVector, node2);
        } else {
            mutableVector.c(node3);
        }
        while (mutableVector.n()) {
            Modifier.Node node4 = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
            if ((node4.i & 32) != 0) {
                Modifier.Node node5 = node4;
                while (true) {
                    if (node5 != null) {
                        if ((node5.h & 32) != 0) {
                            ?? B = node5;
                            ?? mutableVector2 = 0;
                            while (B != 0) {
                                if (B instanceof ModifierLocalModifierNode) {
                                    ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) B;
                                    if (modifierLocalModifierNode instanceof BackwardsCompatNode) {
                                        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) modifierLocalModifierNode;
                                        if ((backwardsCompatNode.s instanceof ModifierLocalConsumer) && backwardsCompatNode.v.contains(modifierLocal)) {
                                            hashSet.add(modifierLocalModifierNode);
                                        }
                                    }
                                    if (modifierLocalModifierNode.x0().a(modifierLocal)) {
                                        break;
                                    }
                                } else if ((B.h & 32) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node6 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector2 = mutableVector2;
                                    while (node6 != null) {
                                        if ((node6.h & 32) != 0) {
                                            i++;
                                            mutableVector2 = mutableVector2;
                                            if (i == 1) {
                                                B = node6;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector2.c(B);
                                                    B = 0;
                                                }
                                                mutableVector2.c(node6);
                                            }
                                        }
                                        node6 = node6.k;
                                        B = B;
                                        mutableVector2 = mutableVector2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector2);
                            }
                        }
                        node5 = node5.k;
                    }
                }
            }
            DelegatableNodeKt.a(mutableVector, node4);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.a.n(new Function0<Unit>() { // from class: androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ModifierLocalManager modifierLocalManager = this.g;
                MutableVector mutableVector = modifierLocalManager.c;
                MutableVector mutableVector2 = modifierLocalManager.b;
                MutableVector mutableVector3 = modifierLocalManager.e;
                int i = 0;
                modifierLocalManager.f = false;
                HashSet hashSet = new HashSet();
                MutableVector mutableVector4 = modifierLocalManager.d;
                int i2 = mutableVector4.h;
                if (i2 > 0) {
                    Object[] objArr = mutableVector4.f;
                    int i3 = 0;
                    do {
                        LayoutNode layoutNode = (LayoutNode) objArr[i3];
                        ModifierLocal modifierLocal = (ModifierLocal) mutableVector3.f[i3];
                        Modifier.Node node = layoutNode.F.e;
                        if (node.r) {
                            ModifierLocalManager.b(node, modifierLocal, hashSet);
                        }
                        i3++;
                    } while (i3 < i2);
                }
                mutableVector4.h();
                mutableVector3.h();
                int i4 = mutableVector2.h;
                if (i4 > 0) {
                    Object[] objArr2 = mutableVector2.f;
                    do {
                        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) objArr2[i];
                        ModifierLocal modifierLocal2 = (ModifierLocal) mutableVector.f[i];
                        if (backwardsCompatNode.r) {
                            ModifierLocalManager.b(backwardsCompatNode, modifierLocal2, hashSet);
                        }
                        i++;
                    } while (i < i4);
                }
                mutableVector2.h();
                mutableVector.h();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((BackwardsCompatNode) it.next()).P1();
                }
                return Unit.a;
            }
        });
    }
}
