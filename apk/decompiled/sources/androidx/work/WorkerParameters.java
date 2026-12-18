package androidx.work;

import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {
    public UUID a;
    public Data b;
    public ExecutorService c;
    public CoroutineContext d;
    public WorkManagerTaskExecutor e;
    public WorkerFactory f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static class RuntimeExtras {
        public List a;
        public List b;

        public RuntimeExtras() {
            List list = Collections.EMPTY_LIST;
            this.a = list;
            this.b = list;
        }
    }
}
