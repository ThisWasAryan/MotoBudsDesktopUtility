package okhttp3.internal.concurrent;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okhttp"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class TaskLoggerKt {
    public static final void a(Logger logger, Task task, TaskQueue taskQueue, String str) {
        logger.fine(taskQueue.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.a);
    }

    public static final String b(long j) {
        String strI;
        if (j <= -999500000) {
            strI = l.i((j - 500000000) / 1000000000, " s ", new StringBuilder());
        } else if (j <= -999500) {
            strI = l.i((j - 500000) / 1000000, " ms", new StringBuilder());
        } else if (j <= 0) {
            strI = l.i((j - 500) / 1000, " µs", new StringBuilder());
        } else if (j < 999500) {
            strI = l.i((j + 500) / 1000, " µs", new StringBuilder());
        } else if (j < 999500000) {
            strI = l.i((j + 500000) / 1000000, " ms", new StringBuilder());
        } else {
            strI = l.i((j + 500000000) / 1000000000, " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strI}, 1));
    }
}
