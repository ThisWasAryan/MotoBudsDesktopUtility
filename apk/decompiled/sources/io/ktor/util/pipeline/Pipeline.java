package io.ktor.util.pipeline;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/pipeline/Pipeline;", "", "TSubject", "TContext", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class Pipeline<TSubject, TContext> {
    public final ArrayList b;
    public int c;
    public boolean d;
    public PipelinePhase e;
    public final Attributes a = AttributesJvmKt.a();

    @NotNull
    private volatile /* synthetic */ Object interceptors$delegate = null;

    public Pipeline(PipelinePhase... pipelinePhaseArr) {
        this.b = CollectionsKt.N(Arrays.copyOf(pipelinePhaseArr, pipelinePhaseArr.length));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[LOOP:2: B:33:0x007d->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[LOOP:1: B:26:0x005b->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:37:0x008e BREAK  A[LOOP:1: B:26:0x005b->B:36:0x008b], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, ContinuationImpl continuationImpl) {
        ArrayList arrayList;
        int iA;
        int i;
        Object obj3;
        PhaseContent phaseContent;
        List list;
        int size;
        int i2;
        int iA2;
        CoroutineContext h = continuationImpl.getH();
        if (((List) this.interceptors$delegate) == null) {
            int i3 = this.c;
            if (i3 == 0) {
                this.interceptors$delegate = EmptyList.f;
                this.d = false;
                this.e = null;
            } else {
                ArrayList arrayList2 = this.b;
                if (i3 != 1 || (iA2 = CollectionsKt.A(arrayList2)) < 0) {
                    arrayList = new ArrayList();
                    iA = CollectionsKt.A(arrayList2);
                    if (iA >= 0) {
                        i = 0;
                        while (true) {
                            obj3 = arrayList2.get(i);
                            if (obj3 instanceof PhaseContent) {
                                phaseContent = (PhaseContent) obj3;
                            } else {
                                phaseContent = null;
                            }
                            if (phaseContent != null) {
                                list = phaseContent.c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size = list.size();
                                for (i2 = 0; i2 < size; i2++) {
                                    arrayList.add(list.get(i2));
                                }
                            }
                            if (i != iA) {
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.d = false;
                    this.e = null;
                } else {
                    int i4 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i4);
                        PhaseContent phaseContent2 = obj4 instanceof PhaseContent ? (PhaseContent) obj4 : null;
                        if (phaseContent2 != null && !phaseContent2.c.isEmpty()) {
                            List list2 = phaseContent2.c;
                            phaseContent2.d = true;
                            this.interceptors$delegate = list2;
                            this.d = false;
                            this.e = phaseContent2.a;
                        } else if (i4 != iA2) {
                            i4++;
                        } else {
                            arrayList = new ArrayList();
                            iA = CollectionsKt.A(arrayList2);
                            if (iA >= 0) {
                                i = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i);
                                    if (obj3 instanceof PhaseContent) {
                                        phaseContent = (PhaseContent) obj3;
                                    } else {
                                        phaseContent = null;
                                    }
                                    if (phaseContent != null) {
                                        list = phaseContent.c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size = list.size();
                                        while (i2 < size) {
                                            arrayList.add(list.get(i2));
                                        }
                                    }
                                    if (i != iA) {
                                        break;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.d = false;
                            this.e = null;
                        }
                    }
                }
            }
        }
        this.d = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj.getClass();
        obj2.getClass();
        h.getClass();
        return ((PipelineContext_jvmKt.a || zD) ? new DebugPipelineContext(obj, list3, obj2, h) : new SuspendFunctionGun(obj2, obj, list3)).a(obj2, continuationImpl);
    }

    public final PhaseContent b(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == pipelinePhase) {
                PhaseContent phaseContent = new PhaseContent(pipelinePhase, PipelinePhaseRelation.Last.a);
                arrayList.set(i, phaseContent);
                return phaseContent;
            }
            if (obj instanceof PhaseContent) {
                PhaseContent phaseContent2 = (PhaseContent) obj;
                if (phaseContent2.a == pipelinePhase) {
                    return phaseContent2;
                }
            }
        }
        return null;
    }

    public final int c(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == pipelinePhase || ((obj instanceof PhaseContent) && ((PhaseContent) obj).a == pipelinePhase)) {
                return i;
            }
        }
        return -1;
    }

    public boolean d() {
        return false;
    }

    public final boolean e(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == pipelinePhase) {
                return true;
            }
            if ((obj instanceof PhaseContent) && ((PhaseContent) obj).a == pipelinePhase) {
                return true;
            }
        }
        return false;
    }

    public final void f(PipelinePhase pipelinePhase, PipelinePhase pipelinePhase2) throws InvalidPhaseException {
        PipelinePhaseRelation pipelinePhaseRelation;
        PipelinePhase pipelinePhase3;
        pipelinePhase.getClass();
        pipelinePhase2.getClass();
        if (e(pipelinePhase2)) {
            return;
        }
        int iC = c(pipelinePhase);
        if (iC == -1) {
            throw new InvalidPhaseException("Phase " + pipelinePhase + " was not registered for this pipeline");
        }
        int i = iC + 1;
        ArrayList arrayList = this.b;
        int iA = CollectionsKt.A(arrayList);
        if (i <= iA) {
            while (true) {
                Object obj = arrayList.get(i);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && (pipelinePhaseRelation = phaseContent.b) != null) {
                    PipelinePhaseRelation.After after = pipelinePhaseRelation instanceof PipelinePhaseRelation.After ? (PipelinePhaseRelation.After) pipelinePhaseRelation : null;
                    if (after != null && (pipelinePhase3 = after.a) != null && pipelinePhase3 == pipelinePhase) {
                        iC = i;
                    }
                    if (i == iA) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    break;
                }
            }
        }
        arrayList.add(iC + 1, new PhaseContent(pipelinePhase2, new PipelinePhaseRelation.After(pipelinePhase)));
    }

    public final void g(PipelinePhase pipelinePhase, Function3 function3) {
        pipelinePhase.getClass();
        PhaseContent phaseContentB = b(pipelinePhase);
        if (phaseContentB == null) {
            throw new InvalidPhaseException("Phase " + pipelinePhase + " was not registered for this pipeline");
        }
        List list = (List) this.interceptors$delegate;
        if (!this.b.isEmpty() && list != null && !this.d && (!(list instanceof KMappedMarker) || (list instanceof KMutableList))) {
            if (Intrinsics.a(this.e, pipelinePhase)) {
                list.add(function3);
            } else if (pipelinePhase == CollectionsKt.E(this.b) || c(pipelinePhase) == CollectionsKt.A(this.b)) {
                PhaseContent phaseContentB2 = b(pipelinePhase);
                phaseContentB2.getClass();
                if (phaseContentB2.d) {
                    phaseContentB2.c = CollectionsKt.m0(phaseContentB2.c);
                    phaseContentB2.d = false;
                }
                phaseContentB2.c.add(function3);
                list.add(function3);
            }
            this.c++;
            return;
        }
        if (phaseContentB.d) {
            phaseContentB.c = CollectionsKt.m0(phaseContentB.c);
            phaseContentB.d = false;
        }
        phaseContentB.c.add(function3);
        this.c++;
        this.interceptors$delegate = null;
        this.d = false;
        this.e = null;
    }
}
