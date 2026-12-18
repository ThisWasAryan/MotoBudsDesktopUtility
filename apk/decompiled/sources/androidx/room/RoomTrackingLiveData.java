package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.LiveData;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import defpackage.j;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/RoomTrackingLiveData;", "T", "Landroidx/lifecycle/LiveData;", "Landroidx/room/RoomCallableTrackingLiveData;", "Landroidx/room/RoomLambdaTrackingLiveData;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public abstract class RoomTrackingLiveData<T> extends LiveData<T> {
    public final RoomDatabase l;
    public final InvalidationLiveDataContainer m;
    public final boolean n;
    public final RoomTrackingLiveData$observer$1 o;
    public final AtomicBoolean p = new AtomicBoolean(true);
    public final AtomicBoolean q = new AtomicBoolean(false);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final CoroutineContext s;

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.room.RoomTrackingLiveData$observer$1] */
    public RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, final String[] strArr) {
        CoroutineContext coroutineContextM;
        this.l = roomDatabase;
        this.m = invalidationLiveDataContainer;
        this.n = z;
        this.o = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomTrackingLiveData$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public final void a(Set set) {
                set.getClass();
                ArchTaskExecutor archTaskExecutorA = ArchTaskExecutor.a();
                final RoomTrackingLiveData roomTrackingLiveData = this;
                Runnable runnable = new Runnable() { // from class: androidx.room.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        RoomTrackingLiveData roomTrackingLiveData2 = roomTrackingLiveData;
                        boolean z2 = roomTrackingLiveData2.c > 0;
                        if (roomTrackingLiveData2.p.compareAndSet(false, true) && z2) {
                            BuildersKt.c(roomTrackingLiveData2.l.j(), roomTrackingLiveData2.s, null, new RoomTrackingLiveData$invalidated$1(roomTrackingLiveData2, null), 2);
                        }
                    }
                };
                if (archTaskExecutorA.a.a()) {
                    runnable.run();
                } else {
                    archTaskExecutorA.b(runnable);
                }
            }
        };
        if (!roomDatabase.r()) {
            coroutineContextM = EmptyCoroutineContext.f;
        } else if (z) {
            coroutineContextM = roomDatabase.b;
            if (coroutineContextM == null) {
                Intrinsics.f("transactionContext");
                throw null;
            }
        } else {
            coroutineContextM = roomDatabase.m();
        }
        this.s = coroutineContextM;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be A[Catch: all -> 0x0039, Exception -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:12:0x002f, B:44:0x00be), top: B:61:0x002f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9 A[LOOP:0: B:42:0x00b8->B:47:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x002f, B:42:0x00b8, B:44:0x00be, B:51:0x00d6, B:48:0x00cc, B:49:0x00d3), top: B:61:0x002f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b6 -> B:42:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e1 -> B:56:0x00e2). Please report as a decompilation issue!!! */
    public static final Object l(RoomTrackingLiveData roomTrackingLiveData, ContinuationImpl continuationImpl) {
        RoomTrackingLiveData$refresh$1 roomTrackingLiveData$refresh$1;
        int i;
        Object obj;
        Object objM;
        AtomicBoolean atomicBoolean = roomTrackingLiveData.p;
        AtomicBoolean atomicBoolean2 = roomTrackingLiveData.q;
        if (continuationImpl instanceof RoomTrackingLiveData$refresh$1) {
            roomTrackingLiveData$refresh$1 = (RoomTrackingLiveData$refresh$1) continuationImpl;
            int i2 = roomTrackingLiveData$refresh$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                roomTrackingLiveData$refresh$1.l = i2 - Integer.MIN_VALUE;
            } else {
                roomTrackingLiveData$refresh$1 = new RoomTrackingLiveData$refresh$1(roomTrackingLiveData, continuationImpl);
            }
        } else {
            roomTrackingLiveData$refresh$1 = new RoomTrackingLiveData$refresh$1(roomTrackingLiveData, continuationImpl);
        }
        Object obj2 = roomTrackingLiveData$refresh$1.j;
        Object obj3 = CoroutineSingletons.f;
        int i3 = roomTrackingLiveData$refresh$1.l;
        if (i3 == 0) {
            ResultKt.b(obj2);
            if (roomTrackingLiveData.r.compareAndSet(false, true)) {
                InvalidationTracker invalidationTrackerK = roomTrackingLiveData.l.k();
                RoomTrackingLiveData$observer$1 roomTrackingLiveData$observer$1 = roomTrackingLiveData.o;
                roomTrackingLiveData$observer$1.getClass();
                WeakObserver weakObserver = new WeakObserver(invalidationTrackerK, roomTrackingLiveData$observer$1);
                LinkedHashMap linkedHashMap = invalidationTrackerK.c;
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = invalidationTrackerK.b;
                Pair pairG = triggerBasedInvalidationTracker.g(weakObserver.a);
                String[] strArr = (String[]) pairG.f;
                int[] iArr = (int[]) pairG.g;
                ObserverWrapper observerWrapper = new ObserverWrapper(weakObserver, iArr, strArr);
                ReentrantLock reentrantLock = invalidationTrackerK.d;
                reentrantLock.lock();
                try {
                    ObserverWrapper observerWrapper2 = linkedHashMap.containsKey(weakObserver) ? (ObserverWrapper) MapsKt.c(weakObserver, linkedHashMap) : (ObserverWrapper) linkedHashMap.put(weakObserver, observerWrapper);
                    reentrantLock.unlock();
                    if (observerWrapper2 == null && triggerBasedInvalidationTracker.h.a(iArr)) {
                        RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$addObserver$1(invalidationTrackerK, null));
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (atomicBoolean2.compareAndSet(false, true)) {
                obj = null;
                i = 0;
                while (atomicBoolean.compareAndSet(true, false)) {
                    roomTrackingLiveData$refresh$1.i = 1;
                    roomTrackingLiveData$refresh$1.l = 1;
                    objM = roomTrackingLiveData.m(roomTrackingLiveData$refresh$1);
                    if (objM == obj3) {
                        return obj3;
                    }
                    obj = objM;
                    i = 1;
                }
                if (i != 0) {
                    roomTrackingLiveData.i(obj);
                }
                atomicBoolean2.set(false);
            } else {
                i = 0;
            }
            if (i != 0) {
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = roomTrackingLiveData$refresh$1.i;
        try {
            try {
                ResultKt.b(obj2);
                obj = obj2;
                i = i4;
                while (atomicBoolean.compareAndSet(true, false)) {
                    roomTrackingLiveData$refresh$1.i = 1;
                    roomTrackingLiveData$refresh$1.l = 1;
                    objM = roomTrackingLiveData.m(roomTrackingLiveData$refresh$1);
                    if (objM == obj3) {
                        return obj3;
                    }
                    obj = objM;
                    i = 1;
                }
                if (i != 0) {
                    roomTrackingLiveData.i(obj);
                }
                atomicBoolean2.set(false);
                if (i != 0 || !atomicBoolean.get()) {
                    return Unit.a;
                }
                if (atomicBoolean2.compareAndSet(false, true)) {
                    obj = null;
                    i = 0;
                    while (atomicBoolean.compareAndSet(true, false)) {
                        roomTrackingLiveData$refresh$1.i = 1;
                        roomTrackingLiveData$refresh$1.l = 1;
                        objM = roomTrackingLiveData.m(roomTrackingLiveData$refresh$1);
                        if (objM == obj3) {
                            return obj3;
                        }
                        obj = objM;
                        i = 1;
                    }
                    if (i != 0) {
                        roomTrackingLiveData.i(obj);
                    }
                    atomicBoolean2.set(false);
                } else {
                    i = 0;
                }
                if (i != 0) {
                }
                return Unit.a;
            } catch (Exception e) {
                throw new RuntimeException("Exception while computing database live data.", e);
            }
        } catch (Throwable th2) {
            atomicBoolean2.set(false);
            throw th2;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void g() {
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.m;
        invalidationLiveDataContainer.getClass();
        invalidationLiveDataContainer.b.add(this);
        BuildersKt.c(this.l.j(), this.s, null, new RoomTrackingLiveData$onActive$1(this, null), 2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void h() {
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.m;
        invalidationLiveDataContainer.getClass();
        invalidationLiveDataContainer.b.remove(this);
    }

    public abstract Object m(Continuation continuation);
}
