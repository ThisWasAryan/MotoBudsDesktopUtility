package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class InvalidationTracker$setAutoCloser$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InvalidationTracker invalidationTracker = (InvalidationTracker) this.g;
        synchronized (invalidationTracker.h) {
            ObservedTableStates observedTableStates = invalidationTracker.b.h;
            ReentrantLock reentrantLock = observedTableStates.a;
            reentrantLock.lock();
            try {
                boolean[] zArr = observedTableStates.c;
                Arrays.fill(zArr, 0, zArr.length, false);
                observedTableStates.d = true;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        return Unit.a;
    }
}
