package io.ktor.util.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode;", "", "CondAddOp", "AddLastDesc", "RemoveFirstDesc", "AbstractAtomicDesc", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class LockFreeLinkedListNode {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "removedRef");

    @NotNull
    volatile /* synthetic */ Object _next;

    @NotNull
    volatile /* synthetic */ Object _prev;

    @NotNull
    private volatile /* synthetic */ Object removedRef;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lio/ktor/util/internal/AtomicDesc;", "PrepareOp", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static abstract class AbstractAtomicDesc extends AtomicDesc {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc$PrepareOp;", "Lio/ktor/util/internal/OpDescriptor;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class PrepareOp extends OpDescriptor {
            @Override // io.ktor.util.internal.OpDescriptor
            public final Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AddLastDesc;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lio/ktor/util/internal/Node;", "T", "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static class AddLastDesc<T extends LockFreeLinkedListNode> extends AbstractAtomicDesc {

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;

        static {
            AtomicReferenceFieldUpdater.newUpdater(AddLastDesc.class, Object.class, "_affectedNode");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "T", "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static class RemoveFirstDesc<T> extends AbstractAtomicDesc {

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;

        @NotNull
        private volatile /* synthetic */ Object _originalNext;

        static {
            AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_affectedNode");
            AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_originalNext");
        }
    }

    public final Object a() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).a(this);
        }
    }

    public void b() {
        Object objA;
        LockFreeLinkedListNode lockFreeLinkedListNodeA;
        Object obj;
        LockFreeLinkedListNode lockFreeLinkedListNodeA2;
        while (true) {
            Object objA2 = a();
            if ((objA2 instanceof Removed) || objA2 == this) {
                return;
            }
            objA2.getClass();
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) objA2;
            Removed removedE = lockFreeLinkedListNode.e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, objA2, removedE)) {
                    LockFreeLinkedListNode lockFreeLinkedListNodeC = c();
                    Object obj2 = this._next;
                    obj2.getClass();
                    LockFreeLinkedListNode lockFreeLinkedListNode2 = lockFreeLinkedListNodeC;
                    LockFreeLinkedListNode lockFreeLinkedListNode3 = ((Removed) obj2).a;
                    loop2: while (true) {
                        LockFreeLinkedListNode lockFreeLinkedListNode4 = null;
                        while (true) {
                            Object objA3 = lockFreeLinkedListNode3.a();
                            if (objA3 instanceof Removed) {
                                lockFreeLinkedListNode3.c();
                                lockFreeLinkedListNode3 = ((Removed) objA3).a;
                            } else {
                                objA = lockFreeLinkedListNode2.a();
                                if (objA instanceof Removed) {
                                    if (lockFreeLinkedListNode4 != null) {
                                        break;
                                    } else {
                                        lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNode2._prev);
                                    }
                                } else if (objA != this) {
                                    objA.getClass();
                                    lockFreeLinkedListNodeA = (LockFreeLinkedListNode) objA;
                                    if (lockFreeLinkedListNodeA == lockFreeLinkedListNode3) {
                                        break loop2;
                                    } else {
                                        lockFreeLinkedListNode4 = lockFreeLinkedListNode2;
                                    }
                                } else {
                                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(lockFreeLinkedListNode2, this, lockFreeLinkedListNode3)) {
                                            break loop2;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(lockFreeLinkedListNode2) == this);
                                }
                                lockFreeLinkedListNode2 = lockFreeLinkedListNodeA;
                            }
                        }
                        lockFreeLinkedListNode2.c();
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f;
                        LockFreeLinkedListNode lockFreeLinkedListNode5 = ((Removed) objA).a;
                        while (!atomicReferenceFieldUpdater3.compareAndSet(lockFreeLinkedListNode4, lockFreeLinkedListNode2, lockFreeLinkedListNode5) && atomicReferenceFieldUpdater3.get(lockFreeLinkedListNode4) == lockFreeLinkedListNode2) {
                        }
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode4;
                    }
                    LockFreeLinkedListNode lockFreeLinkedListNodeA3 = LockFreeLinkedListKt.a(this._prev);
                    while (true) {
                        LockFreeLinkedListNode lockFreeLinkedListNode6 = null;
                        while (true) {
                            obj = lockFreeLinkedListNodeA3._next;
                            if (obj == null) {
                                return;
                            }
                            if (obj instanceof OpDescriptor) {
                                ((OpDescriptor) obj).a(lockFreeLinkedListNodeA3);
                            } else {
                                if (!(obj instanceof Removed)) {
                                    Object obj3 = lockFreeLinkedListNode._prev;
                                    if (obj3 instanceof Removed) {
                                        return;
                                    }
                                    if (obj != lockFreeLinkedListNode) {
                                        obj.getClass();
                                        lockFreeLinkedListNodeA2 = (LockFreeLinkedListNode) obj;
                                        lockFreeLinkedListNode6 = lockFreeLinkedListNodeA3;
                                    } else {
                                        if (obj3 == lockFreeLinkedListNodeA3) {
                                            return;
                                        }
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = g;
                                        do {
                                            if (atomicReferenceFieldUpdater4.compareAndSet(lockFreeLinkedListNode, obj3, lockFreeLinkedListNodeA3)) {
                                                if (lockFreeLinkedListNodeA3._prev instanceof Removed) {
                                                    break;
                                                } else {
                                                    return;
                                                }
                                            }
                                        } while (atomicReferenceFieldUpdater4.get(lockFreeLinkedListNode) == obj3);
                                    }
                                } else if (lockFreeLinkedListNode6 != null) {
                                    break;
                                } else {
                                    lockFreeLinkedListNodeA2 = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA3._prev);
                                }
                                lockFreeLinkedListNodeA3 = lockFreeLinkedListNodeA2;
                            }
                        }
                        lockFreeLinkedListNodeA3.c();
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5 = f;
                        LockFreeLinkedListNode lockFreeLinkedListNode7 = ((Removed) obj).a;
                        while (!atomicReferenceFieldUpdater5.compareAndSet(lockFreeLinkedListNode6, lockFreeLinkedListNodeA3, lockFreeLinkedListNode7) && atomicReferenceFieldUpdater5.get(lockFreeLinkedListNode6) == lockFreeLinkedListNodeA3) {
                        }
                        lockFreeLinkedListNodeA3 = lockFreeLinkedListNode6;
                    }
                }
            } while (atomicReferenceFieldUpdater.get(this) == objA2);
        }
    }

    public final LockFreeLinkedListNode c() {
        LockFreeLinkedListNode lockFreeLinkedListNodeA;
        while (true) {
            Object obj = this._prev;
            if (obj instanceof Removed) {
                return ((Removed) obj).a;
            }
            if (obj == this) {
                lockFreeLinkedListNodeA = this;
                while (!(lockFreeLinkedListNodeA instanceof LockFreeLinkedListHead)) {
                    lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA.a());
                    if (lockFreeLinkedListNodeA == this) {
                        j.m("Cannot loop to this while looking for list head");
                        return null;
                    }
                }
            } else {
                obj.getClass();
                lockFreeLinkedListNodeA = (LockFreeLinkedListNode) obj;
            }
            Removed removedE = lockFreeLinkedListNodeA.e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, removedE)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return (LockFreeLinkedListNode) obj;
        }
    }

    public final Removed e() {
        Removed removed = (Removed) this.removedRef;
        if (removed != null) {
            return removed;
        }
        Removed removed2 = new Removed(this);
        h.lazySet(this, removed2);
        return removed2;
    }

    public final String toString() {
        return Reflection.a(getClass()).j() + '@' + hashCode();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$CondAddOp;", "Lio/ktor/util/internal/AtomicOp;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lio/ktor/util/internal/Node;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @PublishedApi
    public static abstract class CondAddOp extends AtomicOp<LockFreeLinkedListNode> {
        @Override // io.ktor.util.internal.AtomicOp
        public final void b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        }
    }
}
