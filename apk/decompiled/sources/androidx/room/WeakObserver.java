package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/WeakObserver;", "Landroidx/room/InvalidationTracker$Observer;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class WeakObserver extends InvalidationTracker.Observer {
    public final InvalidationTracker b;
    public final WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeakObserver(InvalidationTracker invalidationTracker, RoomTrackingLiveData$observer$1 roomTrackingLiveData$observer$1) {
        super(roomTrackingLiveData$observer$1.a);
        roomTrackingLiveData$observer$1.getClass();
        this.b = invalidationTracker;
        this.c = new WeakReference(roomTrackingLiveData$observer$1);
    }

    @Override // androidx.room.InvalidationTracker.Observer
    public final void a(Set set) {
        set.getClass();
        InvalidationTracker.Observer observer = (InvalidationTracker.Observer) this.c.get();
        if (observer != null) {
            observer.a(set);
            return;
        }
        InvalidationTracker invalidationTracker = this.b;
        invalidationTracker.getClass();
        ReentrantLock reentrantLock = invalidationTracker.d;
        reentrantLock.lock();
        try {
            ObserverWrapper observerWrapper = (ObserverWrapper) invalidationTracker.c.remove(this);
            reentrantLock.unlock();
            if (observerWrapper != null) {
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = invalidationTracker.b;
                int[] iArr = observerWrapper.b;
                triggerBasedInvalidationTracker.getClass();
                iArr.getClass();
                if (triggerBasedInvalidationTracker.h.b(iArr)) {
                    RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$removeObserver$1(invalidationTracker, null));
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
