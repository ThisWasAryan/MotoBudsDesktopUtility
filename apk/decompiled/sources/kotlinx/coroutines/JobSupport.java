package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005\t\n\u000b\f\rR\u0013\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "Lkotlinx/atomicfu/AtomicRef;", "", "_state", "Lkotlinx/coroutines/ChildHandle;", "_parentHandle", "SelectOnJoinCompletionHandler", "Finishing", "ChildCompletion", "AwaitContinuation", "SelectOnAwaitCompletionHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class JobSupport implements Job, ChildJob, ParentJob {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class AwaitContinuation<T> extends CancellableContinuationImpl<T> {
        public final JobSupport n;

        public AwaitContinuation(Continuation continuation, JobSupport jobSupport) {
            super(1, continuation);
            this.n = jobSupport;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        public final Throwable o(JobSupport jobSupport) {
            Throwable thD;
            JobSupport jobSupport2 = this.n;
            jobSupport2.getClass();
            Object obj = JobSupport.f.get(jobSupport2);
            if (!(obj instanceof Finishing) || (thD = ((Finishing) obj).d()) == null) {
                return obj instanceof CompletedExceptionally ? ((CompletedExceptionally) obj).a : jobSupport.R();
            }
            return thD;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        public final String z() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class ChildCompletion extends JobNode {
        public final JobSupport j;
        public final Finishing k;
        public final ChildHandleNode l;
        public final Object m;

        public ChildCompletion(JobSupport jobSupport, Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
            this.j = jobSupport;
            this.k = finishing;
            this.l = childHandleNode;
            this.m = obj;
        }

        @Override // kotlinx.coroutines.JobNode
        public final boolean m() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        public final void n(Throwable th) {
            ChildHandleNode childHandleNode = this.l;
            ChildHandleNode childHandleNodeI0 = JobSupport.i0(childHandleNode);
            JobSupport jobSupport = this.j;
            Finishing finishing = this.k;
            Object obj = this.m;
            if (childHandleNodeI0 == null || !jobSupport.y0(finishing, childHandleNodeI0, obj)) {
                finishing.f.f(2);
                ChildHandleNode childHandleNodeI1 = JobSupport.i0(childHandleNode);
                if (childHandleNodeI1 == null || !jobSupport.y0(finishing, childHandleNodeI1, obj)) {
                    jobSupport.w(jobSupport.L(finishing, obj));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003R\u000b\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004R\u0013\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¨\u0006\n"}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Finishing implements Incomplete {
        public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(Finishing.class, "_isCompleting$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile = 0;
        private volatile /* synthetic */ Object _rootCause$volatile;
        public final NodeList f;

        public Finishing(NodeList nodeList, Throwable th) {
            this.f = nodeList;
            this._rootCause$volatile = th;
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: a */
        public final boolean getF() {
            return d() == null;
        }

        public final void b(Throwable th) {
            Throwable thD = d();
            if (thD == null) {
                h.set(this, th);
                return;
            }
            if (th == thD) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                    return;
                } else {
                    j.B(obj, "State is ");
                    return;
                }
            }
            if (th == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: c, reason: from getter */
        public final NodeList getF() {
            return this.f;
        }

        public final Throwable d() {
            return (Throwable) h.get(this);
        }

        public final boolean e() {
            return d() != null;
        }

        public final ArrayList f(Throwable th) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    j.B(obj, "State is ");
                    return null;
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thD = d();
            if (thD != null) {
                arrayList.add(0, thD);
            }
            if (th != null && !th.equals(thD)) {
                arrayList.add(th);
            }
            atomicReferenceFieldUpdater.set(this, JobSupportKt.e);
            return arrayList;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Finishing[cancelling=");
            sb.append(e());
            sb.append(", completing=");
            sb.append(g.get(this) == 1);
            sb.append(", rootCause=");
            sb.append(d());
            sb.append(", exceptions=");
            sb.append(i.get(this));
            sb.append(", list=");
            sb.append(this.f);
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnAwaitCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class SelectOnAwaitCompletionHandler extends JobNode {
        public final SelectInstance j;

        public SelectOnAwaitCompletionHandler(SelectInstance selectInstance) {
            this.j = selectInstance;
        }

        @Override // kotlinx.coroutines.JobNode
        public final boolean m() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        public final void n(Throwable th) {
            JobSupport jobSupport = JobSupport.this;
            jobSupport.getClass();
            Object objA = JobSupport.f.get(jobSupport);
            if (!(objA instanceof CompletedExceptionally)) {
                objA = JobSupportKt.a(objA);
            }
            this.j.b(jobSupport, objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnJoinCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class SelectOnJoinCompletionHandler extends JobNode {
        public final SelectInstance j;

        public SelectOnJoinCompletionHandler(SelectInstance selectInstance) {
            this.j = selectInstance;
        }

        @Override // kotlinx.coroutines.JobNode
        public final boolean m() {
            return false;
        }

        @Override // kotlinx.coroutines.JobNode
        public final void n(Throwable th) {
            this.j.b(JobSupport.this, Unit.a);
        }
    }

    public JobSupport(boolean z) {
        this._state$volatile = z ? JobSupportKt.g : JobSupportKt.f;
    }

    public static ChildHandleNode i0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.j()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.g;
            LockFreeLinkedListNode lockFreeLinkedListNodeG = lockFreeLinkedListNode.g();
            if (lockFreeLinkedListNodeG == null) {
                Object obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                while (true) {
                    lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                    if (!lockFreeLinkedListNode.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                }
            } else {
                lockFreeLinkedListNode = lockFreeLinkedListNodeG;
            }
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.i();
            if (!lockFreeLinkedListNode.j()) {
                if (lockFreeLinkedListNode instanceof ChildHandleNode) {
                    return (ChildHandleNode) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    public static String u0(Object obj) {
        if (!(obj instanceof Finishing)) {
            if (obj instanceof Incomplete) {
                return ((Incomplete) obj).getF() ? "Active" : "New";
            }
            return obj instanceof CompletedExceptionally ? "Cancelled" : "Completed";
        }
        Finishing finishing = (Finishing) obj;
        if (finishing.e()) {
            return "Cancelling";
        }
        return Finishing.g.get(finishing) == 1 ? "Completing" : "Active";
    }

    public static CancellationException v0(JobSupport jobSupport, Throwable th) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new JobCancellationException(jobSupport.D(), th, jobSupport) : cancellationException;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r0
  0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00b3->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0042, please report this as an issue */
    public final boolean A(Object obj) {
        Throwable thK;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        Throwable thD;
        Symbol symbol;
        Incomplete incomplete;
        NodeList nodeListS;
        Finishing finishing;
        Object objW0;
        Object objW1 = JobSupportKt.a;
        if (Q()) {
            do {
                Object obj3 = f.get(this);
                if (obj3 instanceof Incomplete) {
                    if (obj3 instanceof Finishing) {
                        if (Finishing.g.get((Finishing) obj3) == 1) {
                        }
                    }
                    objW1 = w0(obj3, new CompletedExceptionally(K(obj), false));
                }
                objW1 = JobSupportKt.a;
                break;
            } while (objW1 == JobSupportKt.c);
            if (objW1 != JobSupportKt.b) {
                if (objW1 == JobSupportKt.a) {
                    thK = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof Finishing) {
                            synchronized (obj2) {
                                if (Finishing.i.get((Finishing) obj2) == JobSupportKt.e) {
                                    symbol = JobSupportKt.d;
                                } else {
                                    boolean zE = ((Finishing) obj2).e();
                                    if (obj == null || !zE) {
                                        if (thK == null) {
                                            thK = K(obj);
                                        }
                                        ((Finishing) obj2).b(thK);
                                    }
                                    thD = zE ? null : ((Finishing) obj2).d();
                                    if (thD != null) {
                                        j0(((Finishing) obj2).f, thD);
                                    }
                                    symbol = JobSupportKt.a;
                                }
                            }
                        } else if (obj2 instanceof Incomplete) {
                            if (thK == null) {
                                thK = K(obj);
                            }
                            incomplete = (Incomplete) obj2;
                            if (incomplete.getF()) {
                                nodeListS = S(incomplete);
                                if (nodeListS == null) {
                                    continue;
                                } else {
                                    finishing = new Finishing(nodeListS, thK);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, incomplete, finishing)) {
                                            j0(nodeListS, thK);
                                            symbol = JobSupportKt.a;
                                        } else if (atomicReferenceFieldUpdater.get(this) != incomplete) {
                                        }
                                    }
                                }
                            } else {
                                objW0 = w0(obj2, new CompletedExceptionally(thK, false));
                                if (objW0 != JobSupportKt.a) {
                                    j.B(obj2, "Cannot happen in ");
                                    return false;
                                }
                                if (objW0 != JobSupportKt.c) {
                                    objW1 = objW0;
                                    break;
                                }
                            }
                        } else {
                            symbol = JobSupportKt.d;
                        }
                        objW1 = symbol;
                        break;
                    }
                }
                if (objW1 != JobSupportKt.a && objW1 != JobSupportKt.b) {
                    if (objW1 == JobSupportKt.d) {
                        return false;
                    }
                    w(objW1);
                    return true;
                }
            }
        } else {
            if (objW1 == JobSupportKt.a) {
                thK = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof Finishing) {
                        synchronized (obj2) {
                            if (Finishing.i.get((Finishing) obj2) == JobSupportKt.e) {
                                symbol = JobSupportKt.d;
                            } else {
                                boolean zE2 = ((Finishing) obj2).e();
                                if (obj == null) {
                                    if (thK == null) {
                                        thK = K(obj);
                                    }
                                    ((Finishing) obj2).b(thK);
                                } else {
                                    if (thK == null) {
                                        thK = K(obj);
                                    }
                                    ((Finishing) obj2).b(thK);
                                }
                                if (zE2) {
                                }
                                if (thD != null) {
                                    j0(((Finishing) obj2).f, thD);
                                }
                                symbol = JobSupportKt.a;
                            }
                        }
                    } else if (obj2 instanceof Incomplete) {
                        if (thK == null) {
                            thK = K(obj);
                        }
                        incomplete = (Incomplete) obj2;
                        if (incomplete.getF()) {
                            nodeListS = S(incomplete);
                            if (nodeListS == null) {
                                continue;
                            } else {
                                finishing = new Finishing(nodeListS, thK);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, incomplete, finishing)) {
                                        j0(nodeListS, thK);
                                        symbol = JobSupportKt.a;
                                    } else if (atomicReferenceFieldUpdater.get(this) != incomplete) {
                                    }
                                }
                            }
                        } else {
                            objW0 = w0(obj2, new CompletedExceptionally(thK, false));
                            if (objW0 != JobSupportKt.a) {
                                j.B(obj2, "Cannot happen in ");
                                return false;
                            }
                            if (objW0 != JobSupportKt.c) {
                                objW1 = objW0;
                                break;
                            }
                        }
                    } else {
                        symbol = JobSupportKt.d;
                    }
                    objW1 = symbol;
                    break;
                }
            }
            if (objW1 != JobSupportKt.a) {
                if (objW1 == JobSupportKt.d) {
                    return false;
                }
                w(objW1);
                return true;
            }
        }
        return true;
    }

    public void B(CancellationException cancellationException) {
        A(cancellationException);
    }

    public final boolean C(Throwable th) {
        if (!c0()) {
            boolean z = th instanceof CancellationException;
            ChildHandle childHandle = (ChildHandle) g.get(this);
            if (childHandle == null || childHandle == NonDisposableHandle.f) {
                return z;
            }
            return childHandle.d(th) || z;
        }
        return true;
    }

    public String D() {
        return "Job was cancelled";
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element F(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.a(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext G(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.c(this, coroutineContext);
    }

    public boolean I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && getH();
    }

    public final void J(Incomplete incomplete, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        ChildHandle childHandle = (ChildHandle) atomicReferenceFieldUpdater.get(this);
        if (childHandle != null) {
            childHandle.b();
            atomicReferenceFieldUpdater.set(this, NonDisposableHandle.f);
        }
        CompletionHandlerException completionHandlerException = null;
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        Throwable th = completedExceptionally != null ? completedExceptionally.a : null;
        if (incomplete instanceof JobNode) {
            try {
                ((JobNode) incomplete).n(th);
                return;
            } catch (Throwable th2) {
                V(new CompletionHandlerException("Exception in completion handler " + incomplete + " for " + this, th2));
                return;
            }
        }
        NodeList f2 = incomplete.getF();
        if (f2 != null) {
            f2.f(1);
            Object obj2 = LockFreeLinkedListNode.f.get(f2);
            obj2.getClass();
            for (LockFreeLinkedListNode lockFreeLinkedListNodeI = (LockFreeLinkedListNode) obj2; !lockFreeLinkedListNodeI.equals(f2); lockFreeLinkedListNodeI = lockFreeLinkedListNodeI.i()) {
                if (lockFreeLinkedListNodeI instanceof JobNode) {
                    try {
                        ((JobNode) lockFreeLinkedListNodeI).n(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            kotlin.ExceptionsKt.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeI + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                V(completionHandlerException);
            }
        }
    }

    public final Throwable K(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(D(), null, this) : th;
        }
        obj.getClass();
        return ((ParentJob) obj).n1();
    }

    public final Object L(Finishing finishing, Object obj) {
        boolean zE;
        Throwable thN;
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        Throwable th = completedExceptionally != null ? completedExceptionally.a : null;
        synchronized (finishing) {
            zE = finishing.e();
            ArrayList arrayListF = finishing.f(th);
            thN = N(finishing, arrayListF);
            if (thN != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size = arrayListF.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListF.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thN && th2 != thN && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        kotlin.ExceptionsKt.a(thN, th2);
                    }
                }
            }
        }
        if (thN != null && thN != th) {
            obj = new CompletedExceptionally(thN, false);
        }
        if (thN != null && (C(thN) || U(thN))) {
            obj.getClass();
            CompletedExceptionally.b.compareAndSet((CompletedExceptionally) obj, 0, 1);
        }
        if (!zE) {
            k0(thN);
        }
        m0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        Object incompleteStateBox = obj instanceof Incomplete ? new IncompleteStateBox((Incomplete) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, finishing, incompleteStateBox) && atomicReferenceFieldUpdater.get(this) == finishing) {
        }
        J(finishing, obj);
        return obj;
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle L0(Function1 function1) {
        return Z(true, new InvokeOnCompletion(function1));
    }

    @Override // kotlinx.coroutines.Job
    public final Object M(Continuation continuation) {
        Object obj;
        Unit unit;
        do {
            obj = f.get(this);
            boolean z = obj instanceof Incomplete;
            unit = Unit.a;
            if (!z) {
                JobKt.f(continuation.getG());
                return unit;
            }
        } while (s0(obj) < 0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        CancellableContinuationKt.a(cancellableContinuationImpl, JobKt.h(this, true, new ResumeOnCompletion(cancellableContinuationImpl)));
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (objQ != coroutineSingletons) {
            objQ = unit;
        }
        return objQ == coroutineSingletons ? objQ : unit;
    }

    public final Throwable N(Finishing finishing, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (finishing.e()) {
                return new JobCancellationException(D(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle O(boolean z, boolean z2, Function1 function1) {
        return Z(z2, z ? new InvokeOnCancelling(function1) : new InvokeOnCompletion(function1));
    }

    /* JADX INFO: renamed from: P */
    public boolean getH() {
        return true;
    }

    public boolean Q() {
        return this instanceof CompletableDeferredImpl;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException R() {
        Object obj = f.get(this);
        if (!(obj instanceof Finishing)) {
            if (!(obj instanceof Incomplete)) {
                return obj instanceof CompletedExceptionally ? v0(this, ((CompletedExceptionally) obj).a) : new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            j.B(this, "Job is still new or active: ");
            return null;
        }
        Throwable thD = ((Finishing) obj).d();
        if (thD == null) {
            j.B(this, "Job is still new or active: ");
            return null;
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException(strConcat, thD, this) : cancellationException;
    }

    public final NodeList S(Incomplete incomplete) {
        NodeList f2 = incomplete.getF();
        if (f2 != null) {
            return f2;
        }
        if (incomplete instanceof Empty) {
            return new NodeList();
        }
        if (incomplete instanceof JobNode) {
            q0((JobNode) incomplete);
            return null;
        }
        j.B(incomplete, "State should have list: ");
        return null;
    }

    public boolean U(Throwable th) {
        return false;
    }

    public final void Y(Job job) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        NonDisposableHandle nonDisposableHandle = NonDisposableHandle.f;
        if (job == null) {
            atomicReferenceFieldUpdater.set(this, nonDisposableHandle);
            return;
        }
        job.start();
        ChildHandle childHandleA0 = job.a0(this);
        atomicReferenceFieldUpdater.set(this, childHandleA0);
        if (x1()) {
            childHandleA0.b();
            atomicReferenceFieldUpdater.set(this, nonDisposableHandle);
        }
    }

    public final DisposableHandle Z(boolean z, JobNode jobNode) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z2;
        boolean zE;
        jobNode.i = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof Empty;
            NonDisposableHandle nonDisposableHandle = NonDisposableHandle.f;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof Incomplete)) {
                    z2 = false;
                    break;
                }
                Incomplete incomplete = (Incomplete) obj;
                NodeList f2 = incomplete.getF();
                if (f2 == null) {
                    q0((JobNode) obj);
                } else {
                    if (jobNode.m()) {
                        Finishing finishing = incomplete instanceof Finishing ? (Finishing) incomplete : null;
                        Throwable thD = finishing != null ? finishing.d() : null;
                        if (thD == null) {
                            zE = f2.e(jobNode, 5);
                        } else if (z) {
                            jobNode.n(thD);
                            return nonDisposableHandle;
                        }
                    } else {
                        zE = f2.e(jobNode, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                Empty empty = (Empty) obj;
                if (empty.f) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, jobNode)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    p0(empty);
                }
            }
            return nonDisposableHandle;
        }
        if (z2) {
            return jobNode;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            CompletedExceptionally completedExceptionally = obj2 instanceof CompletedExceptionally ? (CompletedExceptionally) obj2 : null;
            jobNode.n(completedExceptionally != null ? completedExceptionally.a : null);
        }
        return nonDisposableHandle;
    }

    @Override // kotlinx.coroutines.Job
    public boolean a() {
        Object obj = f.get(this);
        return (obj instanceof Incomplete) && ((Incomplete) obj).getF();
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle a0(JobSupport jobSupport) {
        ChildHandleNode childHandleNode = new ChildHandleNode(jobSupport);
        childHandleNode.i = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof Empty) {
                Empty empty = (Empty) obj;
                if (empty.f) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, childHandleNode)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                p0(empty);
            } else {
                boolean z = obj instanceof Incomplete;
                NonDisposableHandle nonDisposableHandle = NonDisposableHandle.f;
                Throwable thD = null;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    CompletedExceptionally completedExceptionally = obj2 instanceof CompletedExceptionally ? (CompletedExceptionally) obj2 : null;
                    childHandleNode.n(completedExceptionally != null ? completedExceptionally.a : null);
                    return nonDisposableHandle;
                }
                NodeList f2 = ((Incomplete) obj).getF();
                if (f2 != null) {
                    if (f2.e(childHandleNode, 7)) {
                        break;
                    }
                    boolean zE = f2.e(childHandleNode, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof Finishing) {
                        thD = ((Finishing) obj3).d();
                    } else {
                        CompletedExceptionally completedExceptionally2 = obj3 instanceof CompletedExceptionally ? (CompletedExceptionally) obj3 : null;
                        if (completedExceptionally2 != null) {
                            thD = completedExceptionally2.a;
                        }
                    }
                    childHandleNode.n(thD);
                    if (zE) {
                        break;
                    }
                    return nonDisposableHandle;
                }
                q0((JobNode) obj);
            }
        }
        return childHandleNode;
    }

    public boolean b1(Object obj) {
        return d0(obj);
    }

    public boolean c0() {
        return this instanceof BlockingCoroutine;
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence d() {
        return new SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1(new JobSupport$children$1(null, this));
    }

    public final boolean d0(Object obj) {
        Object objW0;
        do {
            objW0 = w0(f.get(this), obj);
            if (objW0 == JobSupportKt.a) {
                return false;
            }
            if (objW0 == JobSupportKt.b) {
                return true;
            }
        } while (objW0 == JobSupportKt.c);
        w(objW0);
        return true;
    }

    public final Object e0(Object obj) {
        Object objW0;
        do {
            objW0 = w0(f.get(this), obj);
            if (objW0 == JobSupportKt.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
                throw new IllegalStateException(str, completedExceptionally != null ? completedExceptionally.a : null);
            }
        } while (objW0 == JobSupportKt.c);
        return objW0;
    }

    public String f0() {
        return getClass().getSimpleName();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    /* JADX INFO: renamed from: getKey */
    public final CoroutineContext.Key getF() {
        return Job.Key.f;
    }

    @Override // kotlinx.coroutines.Job
    public void i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(D(), null, this);
        }
        B(cancellationException);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        Object obj = f.get(this);
        if (obj instanceof CompletedExceptionally) {
            return true;
        }
        return (obj instanceof Finishing) && ((Finishing) obj).e();
    }

    public final void j0(NodeList nodeList, Throwable th) {
        k0(th);
        nodeList.f(4);
        Object obj = LockFreeLinkedListNode.f.get(nodeList);
        obj.getClass();
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeI = (LockFreeLinkedListNode) obj; !lockFreeLinkedListNodeI.equals(nodeList); lockFreeLinkedListNodeI = lockFreeLinkedListNodeI.i()) {
            if ((lockFreeLinkedListNodeI instanceof JobNode) && ((JobNode) lockFreeLinkedListNodeI).m()) {
                try {
                    ((JobNode) lockFreeLinkedListNodeI).n(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.ExceptionsKt.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeI + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            V(completionHandlerException);
        }
        C(th);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext l0(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlinx.coroutines.ParentJob
    public final CancellationException n1() {
        Throwable thD;
        Object obj = f.get(this);
        if (obj instanceof Finishing) {
            thD = ((Finishing) obj).d();
        } else if (obj instanceof CompletedExceptionally) {
            thD = ((CompletedExceptionally) obj).a;
        } else {
            if (obj instanceof Incomplete) {
                j.B(obj, "Cannot be cancelling child in this state: ");
                return null;
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(u0(obj)), thD, this) : cancellationException;
    }

    public final void p0(Empty empty) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        NodeList nodeList = new NodeList();
        Object inactiveNodeList = nodeList;
        if (!empty.f) {
            inactiveNodeList = new InactiveNodeList(nodeList);
        }
        do {
            atomicReferenceFieldUpdater = f;
            if (atomicReferenceFieldUpdater.compareAndSet(this, empty, inactiveNodeList)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == empty);
    }

    public final void q0(JobNode jobNode) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        NodeList nodeList = new NodeList();
        jobNode.getClass();
        LockFreeLinkedListNode.g.set(nodeList, jobNode);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = LockFreeLinkedListNode.f;
        atomicReferenceFieldUpdater2.set(nodeList, jobNode);
        loop0: while (atomicReferenceFieldUpdater2.get(jobNode) == jobNode) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(jobNode, jobNode, nodeList)) {
                    nodeList.h(jobNode);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(jobNode) == jobNode);
        }
        LockFreeLinkedListNode lockFreeLinkedListNodeI = jobNode.i();
        do {
            atomicReferenceFieldUpdater = f;
            if (atomicReferenceFieldUpdater.compareAndSet(this, jobNode, lockFreeLinkedListNodeI)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == jobNode);
    }

    public Object s() throws Throwable {
        Object obj = f.get(this);
        if (obj instanceof Incomplete) {
            j.m("This job has not completed yet");
            return null;
        }
        if (obj instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) obj).a;
        }
        return JobSupportKt.a(obj);
    }

    public final int s0(Object obj) {
        boolean z = obj instanceof Empty;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        if (z) {
            if (((Empty) obj).f) {
                return 0;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, JobSupportKt.g)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            o0();
            return 1;
        }
        if (!(obj instanceof InactiveNodeList)) {
            return 0;
        }
        NodeList nodeList = ((InactiveNodeList) obj).f;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nodeList)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        o0();
        return 1;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        int iS0;
        do {
            iS0 = s0(f.get(this));
            if (iS0 == 0) {
                return false;
            }
        } while (iS0 != 1);
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object t1(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f0() + '{' + u0(f.get(this)) + '}');
        sb.append('@');
        sb.append(DebugStringsKt.a(this));
        return sb.toString();
    }

    public final Object w0(Object obj, Object obj2) {
        if (!(obj instanceof Incomplete)) {
            return JobSupportKt.a;
        }
        if (((obj instanceof Empty) || (obj instanceof JobNode)) && !(obj instanceof ChildHandleNode) && !(obj2 instanceof CompletedExceptionally)) {
            Incomplete incomplete = (Incomplete) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object incompleteStateBox = obj2 instanceof Incomplete ? new IncompleteStateBox((Incomplete) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, incomplete, incompleteStateBox)) {
                if (atomicReferenceFieldUpdater.get(this) != incomplete) {
                    return JobSupportKt.c;
                }
            }
            k0(null);
            m0(obj2);
            J(incomplete, obj2);
            return obj2;
        }
        Incomplete incomplete2 = (Incomplete) obj;
        NodeList nodeListS = S(incomplete2);
        if (nodeListS == null) {
            return JobSupportKt.c;
        }
        Finishing finishing = incomplete2 instanceof Finishing ? (Finishing) incomplete2 : null;
        if (finishing == null) {
            finishing = new Finishing(nodeListS, null);
        }
        synchronized (finishing) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Finishing.g;
            if (atomicIntegerFieldUpdater.get(finishing) == 1) {
                return JobSupportKt.a;
            }
            atomicIntegerFieldUpdater.set(finishing, 1);
            if (finishing != incomplete2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, incomplete2, finishing)) {
                    if (atomicReferenceFieldUpdater2.get(this) != incomplete2) {
                        return JobSupportKt.c;
                    }
                }
            }
            boolean zE = finishing.e();
            CompletedExceptionally completedExceptionally = obj2 instanceof CompletedExceptionally ? (CompletedExceptionally) obj2 : null;
            if (completedExceptionally != null) {
                finishing.b(completedExceptionally.a);
            }
            Throwable thD = zE ? null : finishing.d();
            if (thD != null) {
                j0(nodeListS, thD);
            }
            ChildHandleNode childHandleNodeI0 = i0(nodeListS);
            if (childHandleNodeI0 != null && y0(finishing, childHandleNodeI0, obj2)) {
                return JobSupportKt.b;
            }
            nodeListS.f(2);
            ChildHandleNode childHandleNodeI1 = i0(nodeListS);
            return (childHandleNodeI1 == null || !y0(finishing, childHandleNodeI1, obj2)) ? L(finishing, obj2) : JobSupportKt.b;
        }
    }

    @Override // kotlinx.coroutines.Job
    public final boolean x1() {
        return !(f.get(this) instanceof Incomplete);
    }

    public void y(Object obj) {
        w(obj);
    }

    public final boolean y0(Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
        while (JobKt.h(childHandleNode.j, false, new ChildCompletion(this, finishing, childHandleNode, obj)) == NonDisposableHandle.f) {
            childHandleNode = i0(childHandleNode);
            if (childHandleNode == null) {
                return false;
            }
        }
        return true;
    }

    public final Object z(Continuation continuation) throws Throwable {
        Object obj;
        do {
            obj = f.get(this);
            if (!(obj instanceof Incomplete)) {
                if (obj instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) obj).a;
                }
                return JobSupportKt.a(obj);
            }
        } while (s0(obj) < 0);
        AwaitContinuation awaitContinuation = new AwaitContinuation(IntrinsicsKt.b(continuation), this);
        awaitContinuation.r();
        CancellableContinuationKt.a(awaitContinuation, JobKt.h(this, true, new ResumeAwaitOnCompletion(awaitContinuation)));
        Object objQ = awaitContinuation.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }

    public void o0() {
    }

    public void V(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void k0(Throwable th) {
    }

    public void m0(Object obj) {
    }

    public void w(Object obj) {
    }
}
