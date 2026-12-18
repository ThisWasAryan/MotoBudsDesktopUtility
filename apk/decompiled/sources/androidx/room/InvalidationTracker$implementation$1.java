package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements Function1<Set<? extends Integer>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Set set = (Set) obj;
        set.getClass();
        InvalidationTracker invalidationTracker = (InvalidationTracker) this.g;
        ReentrantLock reentrantLock = invalidationTracker.d;
        reentrantLock.lock();
        try {
            List<ObserverWrapper> listK0 = CollectionsKt.k0(invalidationTracker.c.values());
            reentrantLock.unlock();
            for (ObserverWrapper observerWrapper : listK0) {
                observerWrapper.getClass();
                int[] iArr = observerWrapper.b;
                int length = iArr.length;
                Set setA = EmptySet.f;
                if (length != 0) {
                    int i = 0;
                    if (length != 1) {
                        SetBuilder setBuilder = new SetBuilder();
                        int length2 = iArr.length;
                        int i2 = 0;
                        while (i < length2) {
                            int i3 = i2 + 1;
                            if (set.contains(Integer.valueOf(iArr[i]))) {
                                setBuilder.add(observerWrapper.c[i2]);
                            }
                            i++;
                            i2 = i3;
                        }
                        setA = SetsKt.a(setBuilder);
                    } else if (set.contains(Integer.valueOf(iArr[0]))) {
                        setA = observerWrapper.d;
                    }
                }
                if (!setA.isEmpty()) {
                    observerWrapper.a.a(setA);
                }
            }
            return Unit.a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
