package androidx.work.impl.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.ConfigurationKt$createDefaultTracer$tracer$1;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.OperationKt;
import androidx.work.WorkInfo;
import androidx.work.impl.Processor;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import defpackage.q;
import defpackage.qa;
import defpackage.z3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class CancelWorkRunnable {
    public static final void a(WorkManagerImpl workManagerImpl, String str) {
        WorkerWrapper workerWrapperB;
        WorkDatabase workDatabase = workManagerImpl.c;
        workDatabase.getClass();
        WorkSpecDao workSpecDaoE = workDatabase.E();
        DependencyDao dependencyDaoY = workDatabase.y();
        ArrayList arrayListN = CollectionsKt.N(str);
        while (!arrayListN.isEmpty()) {
            String str2 = (String) CollectionsKt.U(arrayListN);
            WorkInfo.State state = workSpecDaoE.getState(str2);
            if (state != WorkInfo.State.h && state != WorkInfo.State.i) {
                workSpecDaoE.setCancelledState(str2);
            }
            arrayListN.addAll(dependencyDaoY.getDependentWorkIds(str2));
        }
        Processor processor = workManagerImpl.f;
        processor.getClass();
        synchronized (processor.k) {
            Logger.e().a(Processor.l, "Processor cancelling " + str);
            processor.i.add(str);
            workerWrapperB = processor.b(str);
        }
        Processor.d(str, workerWrapperB, 1);
        Iterator it = workManagerImpl.e.iterator();
        while (it.hasNext()) {
            ((Scheduler) it.next()).e(str);
        }
    }

    public static final Operation b(final WorkManagerImpl workManagerImpl, final UUID uuid) {
        uuid.getClass();
        workManagerImpl.getClass();
        ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1 = workManagerImpl.b.m;
        SerialExecutorImpl serialExecutorImplC = workManagerImpl.d.c();
        serialExecutorImplC.getClass();
        return OperationKt.a(configurationKt$createDefaultTracer$tracer$1, "CancelWorkById", serialExecutorImplC, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                WorkManagerImpl workManagerImpl2 = workManagerImpl;
                WorkDatabase workDatabase = workManagerImpl2.c;
                workDatabase.getClass();
                workDatabase.v(new qa(7, new q(workManagerImpl2, 3, uuid)));
                Schedulers.b(workManagerImpl2.b, workManagerImpl2.c, workManagerImpl2.e);
                return Unit.a;
            }
        });
    }

    public static final Operation c(final WorkManagerImpl workManagerImpl, final String str) {
        ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1 = workManagerImpl.b.m;
        String strConcat = "CancelWorkByName_".concat(str);
        SerialExecutorImpl serialExecutorImplC = workManagerImpl.d.c();
        serialExecutorImplC.getClass();
        return OperationKt.a(configurationKt$createDefaultTracer$tracer$1, strConcat, serialExecutorImplC, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                WorkManagerImpl workManagerImpl2 = workManagerImpl;
                WorkDatabase workDatabase = workManagerImpl2.c;
                workDatabase.getClass();
                workDatabase.v(new qa(7, new z3(0, workDatabase, str, workManagerImpl2)));
                Schedulers.b(workManagerImpl2.b, workDatabase, workManagerImpl2.e);
                return Unit.a;
            }
        });
    }
}
