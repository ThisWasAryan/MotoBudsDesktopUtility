package androidx.work;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "DeprecatedDispatcher", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class CoroutineWorker extends ListenableWorker {
    public final WorkerParameters e;
    public final CoroutineDispatcher f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/CoroutineWorker$DeprecatedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class DeprecatedDispatcher extends CoroutineDispatcher {
        public static final DeprecatedDispatcher h = new DeprecatedDispatcher();
        public static final DefaultScheduler i = Dispatchers.a;

        @Override // kotlinx.coroutines.CoroutineDispatcher
        public final boolean E0(CoroutineContext coroutineContext) {
            coroutineContext.getClass();
            i.getClass();
            return !false;
        }

        @Override // kotlinx.coroutines.CoroutineDispatcher
        public final void n0(CoroutineContext coroutineContext, Runnable runnable) {
            coroutineContext.getClass();
            runnable.getClass();
            i.n0(coroutineContext, runnable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.e = workerParameters;
        this.f = DeprecatedDispatcher.h;
    }

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture a() {
        DeprecatedDispatcher deprecatedDispatcher = DeprecatedDispatcher.h;
        CoroutineContext coroutineContext = this.f;
        if (Intrinsics.a(coroutineContext, deprecatedDispatcher)) {
            coroutineContext = this.e.d;
        }
        coroutineContext.getClass();
        return ListenableFutureKt.a(coroutineContext.G(JobKt.a()), new CoroutineWorker$startWork$1(this, null));
    }

    public abstract Object b(Continuation continuation);
}
