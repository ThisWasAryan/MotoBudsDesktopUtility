package kotlinx.coroutines.tasks;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class TasksKt$awaitImpl$2$1<TResult> implements OnCompleteListener {
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void e(Task task) {
        Exception excH = task.h();
        if (excH != null) {
            new Result.Failure(excH);
            throw null;
        }
        if (task.k()) {
            throw null;
        }
        task.i();
        throw null;
    }
}
