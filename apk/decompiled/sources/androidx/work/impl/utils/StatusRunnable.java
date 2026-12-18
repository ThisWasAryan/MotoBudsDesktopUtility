package androidx.work.impl.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.c5;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class StatusRunnable {
    public static final ListenableFuture a(final WorkDatabase workDatabase, TaskExecutor taskExecutor, String str) {
        workDatabase.getClass();
        taskExecutor.getClass();
        final StatusRunnable$forUniqueWork$1 statusRunnable$forUniqueWork$1 = new StatusRunnable$forUniqueWork$1(str);
        SerialExecutorImpl serialExecutorImplC = taskExecutor.c();
        serialExecutorImplC.getClass();
        return CallbackToFutureAdapter.a(new c5(serialExecutorImplC, "loadStatusFuture", new Function0<Object>() { // from class: androidx.work.impl.utils.StatusRunnable$loadStatusFuture$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((StatusRunnable$forUniqueWork$1) statusRunnable$forUniqueWork$1).i(workDatabase);
            }
        }));
    }
}
