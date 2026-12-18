package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Logger;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkerWrapper;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/utils/StopWorkRunnable;", "Ljava/lang/Runnable;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class StopWorkRunnable implements Runnable {
    public final Processor f;
    public final StartStopToken g;
    public final boolean h;
    public final int i;

    public StopWorkRunnable(Processor processor, StartStopToken startStopToken, boolean z, int i) {
        processor.getClass();
        startStopToken.getClass();
        this.f = processor;
        this.g = startStopToken;
        this.h = z;
        this.i = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        WorkerWrapper workerWrapperB;
        boolean z = this.h;
        Processor processor = this.f;
        StartStopToken startStopToken = this.g;
        if (z) {
            int i = this.i;
            processor.getClass();
            String str = startStopToken.a.a;
            synchronized (processor.k) {
                workerWrapperB = processor.b(str);
            }
            zD = Processor.d(str, workerWrapperB, i);
        } else {
            int i2 = this.i;
            processor.getClass();
            String str2 = startStopToken.a.a;
            synchronized (processor.k) {
                try {
                    if (processor.f.get(str2) != null) {
                        Logger.e().a(Processor.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) processor.h.get(str2);
                        if (set != null && set.contains(startStopToken)) {
                            zD = Processor.d(str2, processor.b(str2), i2);
                        }
                    }
                    zD = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Logger.e().a(Logger.g("StopWorkRunnable"), "StopWorkRunnable for " + this.g.a.a + "; Processor.stopWork = " + zD);
    }
}
