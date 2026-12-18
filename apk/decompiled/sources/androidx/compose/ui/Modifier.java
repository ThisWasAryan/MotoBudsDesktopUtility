package androidx.compose.ui;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "Companion", "Element", "Node", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface Modifier {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/Modifier;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Element extends Modifier {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class DefaultImpls {
        }

        @Override // androidx.compose.ui.Modifier
        default Object m(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }

        @Override // androidx.compose.ui.Modifier
        default boolean u(Function1 function1) {
            return ((Boolean) function1.i(this)).booleanValue();
        }
    }

    default Modifier K(Modifier modifier) {
        return modifier == Companion.f ? this : new CombinedModifier(this, modifier);
    }

    Object m(Object obj, Function2 function2);

    boolean u(Function1 function1);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static abstract class Node implements DelegatableNode {
        public CoroutineScope g;
        public int h;
        public Node j;
        public Node k;
        public ObserverNodeOwnerScope l;
        public NodeCoordinator m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q;
        public boolean r;
        public Node f = this;
        public int i = -1;

        public final CoroutineScope B1() {
            CoroutineScope coroutineScope = this.g;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            ContextScope contextScopeA = CoroutineScopeKt.a(DelegatableNodeKt.f(this).getCoroutineContext().G(new JobImpl((Job) DelegatableNodeKt.f(this).getCoroutineContext().F(Job.Key.f))));
            this.g = contextScopeA;
            return contextScopeA;
        }

        public boolean D1() {
            return true;
        }

        public void E1() {
            if (this.r) {
                j.m("node attached multiple times");
            } else if (this.m == null) {
                j.m("attach invoked on a node without a coordinator");
            } else {
                this.r = true;
                this.p = true;
            }
        }

        public void F1() {
            if (!this.r) {
                j.m("Cannot detach a node that is not attached");
                return;
            }
            if (this.p) {
                j.m("Must run runAttachLifecycle() before markAsDetached()");
                return;
            }
            if (this.q) {
                j.m("Must run runDetachLifecycle() before markAsDetached()");
                return;
            }
            this.r = false;
            CoroutineScope coroutineScope = this.g;
            if (coroutineScope != null) {
                CoroutineScopeKt.b(coroutineScope, new ModifierNodeDetachedCancellationException("The Modifier.Node was detached"));
                this.g = null;
            }
        }

        public void J1() {
            if (this.r) {
                I1();
            } else {
                j.m("reset() called on an unattached node");
            }
        }

        public void K1() {
            if (!this.r) {
                j.m("Must run markAsAttached() prior to runAttachLifecycle");
            } else {
                if (!this.p) {
                    j.m("Must run runAttachLifecycle() only once after markAsAttached()");
                    return;
                }
                this.p = false;
                G1();
                this.q = true;
            }
        }

        public void L1() {
            if (!this.r) {
                j.m("node detached multiple times");
                return;
            }
            if (this.m == null) {
                j.m("detach invoked on a node without a coordinator");
            } else if (!this.q) {
                j.m("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            } else {
                this.q = false;
                H1();
            }
        }

        @Override // androidx.compose.ui.node.DelegatableNode
        /* JADX INFO: renamed from: M0, reason: from getter */
        public final Node getF() {
            return this.f;
        }

        public void M1(NodeCoordinator nodeCoordinator) {
            this.m = nodeCoordinator;
        }

        public void G1() {
        }

        public void H1() {
        }

        public void I1() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/Modifier$Companion;", "Landroidx/compose/ui/Modifier;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Modifier {
        public static final /* synthetic */ Companion f = new Companion();

        public final String toString() {
            return "Modifier";
        }

        @Override // androidx.compose.ui.Modifier
        public final boolean u(Function1 function1) {
            return true;
        }

        @Override // androidx.compose.ui.Modifier
        public final Modifier K(Modifier modifier) {
            return modifier;
        }

        @Override // androidx.compose.ui.Modifier
        public final Object m(Object obj, Function2 function2) {
            return obj;
        }
    }
}
