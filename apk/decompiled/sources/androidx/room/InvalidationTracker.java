package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.o;
import defpackage.v5;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/InvalidationTracker;", "", "Observer", "MultiInstanceClientInitState", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class InvalidationTracker {
    public final RoomDatabase a;
    public final TriggerBasedInvalidationTracker b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final v5 e;
    public final v5 f;
    public final InvalidationLiveDataContainer g;
    public final Object h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/InvalidationTracker$Companion;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/InvalidationTracker$MultiInstanceClientInitState;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class MultiInstanceClientInitState {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MultiInstanceClientInitState);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "MultiInstanceClientInitState(context=null, name=null, serviceIntent=null)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/InvalidationTracker$Observer;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static abstract class Observer {
        public final String[] a;

        public Observer(String[] strArr) {
            this.a = strArr;
        }

        public abstract void a(Set set);
    }

    public InvalidationTracker(RoomDatabase roomDatabase, HashMap map, HashMap map2, String... strArr) {
        this.a = roomDatabase;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(roomDatabase, map, map2, strArr, roomDatabase.k, new InvalidationTracker$implementation$1(1, this, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0));
        this.b = triggerBasedInvalidationTracker;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new v5(this, 21);
        this.f = new v5(this, 22);
        this.g = new InvalidationLiveDataContainer(roomDatabase);
        this.h = new Object();
        triggerBasedInvalidationTracker.k = new o(19, this);
    }

    public final Flow a(String[] strArr) {
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.b;
        Pair pairG = triggerBasedInvalidationTracker.g(strArr);
        String[] strArr2 = (String[]) pairG.f;
        int[] iArr = (int[]) pairG.g;
        strArr2.getClass();
        iArr.getClass();
        return FlowKt.r(new TriggerBasedInvalidationTracker$createFlow$1(triggerBasedInvalidationTracker, iArr, strArr2, null));
    }

    public final RoomCallableTrackingLiveData b(String[] strArr, boolean z, Callable callable) {
        this.b.g(strArr);
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.g;
        invalidationLiveDataContainer.getClass();
        return new RoomCallableTrackingLiveData(invalidationLiveDataContainer.a, invalidationLiveDataContainer, z, strArr, callable);
    }

    public final void c() {
        this.b.e(this.e, this.f);
    }

    public final Object d(SuspendLambda suspendLambda) throws Throwable {
        Object objF = this.b.f(suspendLambda);
        return objF == CoroutineSingletons.f ? objF : Unit.a;
    }
}
