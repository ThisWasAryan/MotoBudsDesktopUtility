package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002 \u0000*\u00028\u00002\b\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/TimeoutCoroutine;", "U", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class TimeoutCoroutine<U, T extends U> extends ScopeCoroutine<T> implements Runnable {
    public final long j;

    public TimeoutCoroutine(long j, ContinuationImpl continuationImpl) {
        super(continuationImpl, continuationImpl.getJ());
        this.j = j;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final String f0() {
        return super.f0() + "(timeMillis=" + this.j + ')';
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // java.lang.Runnable
    public final void run() {
        String strF;
        CoroutineContext coroutineContext = this.h;
        Delay delayC = DelayKt.c(coroutineContext);
        CoroutineName coroutineName = (CoroutineName) coroutineContext.F(CoroutineName.h);
        String str = coroutineName != null ? coroutineName.g : null;
        DelayWithTimeoutDiagnostics delayWithTimeoutDiagnostics = delayC instanceof DelayWithTimeoutDiagnostics ? (DelayWithTimeoutDiagnostics) delayC : null;
        long j = this.j;
        if (delayWithTimeoutDiagnostics != null) {
            Duration.Companion companion = Duration.g;
            DurationKt.f(j, DurationUnit.MILLISECONDS);
            strF = delayWithTimeoutDiagnostics.g();
            if (strF == null) {
                strF = wa.f(j, "Timed out waiting for ", " ms");
            }
        } else {
            strF = wa.f(j, "Timed out waiting for ", " ms");
        }
        if (str != null) {
            StringBuilder sbS = l.s("Coroutine \"", str, "\" ");
            if (strF.length() > 0) {
                strF = Character.toLowerCase(strF.charAt(0)) + strF.substring(1);
            }
            sbS.append(strF);
            strF = sbS.toString();
        }
        A(new TimeoutCancellationException(strF, this));
    }
}
