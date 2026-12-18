package kotlinx.coroutines.sync;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectInstanceInternal;
import kotlinx.coroutines.sync.MutexImpl.SelectInstanceWithOwner;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements Function3<MutexImpl, SelectInstance<?>, Object, Unit> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        int andDecrement;
        MutexImpl mutexImpl = (MutexImpl) obj;
        SelectInstance selectInstance = (SelectInstance) obj2;
        Unit unit = Unit.a;
        if (obj3 != null) {
            while (mutexImpl.f()) {
                Object obj4 = MutexImpl.m.get(mutexImpl);
                if (obj4 != MutexKt.a) {
                    if (obj4 != obj3) {
                        break;
                    }
                    selectInstance.e(MutexKt.b);
                    return unit;
                }
            }
        } else {
            mutexImpl.getClass();
        }
        selectInstance.getClass();
        MutexImpl.SelectInstanceWithOwner selectInstanceWithOwner = mutexImpl.new SelectInstanceWithOwner((SelectInstanceInternal) selectInstance, obj3);
        do {
            mutexImpl.getClass();
            do {
                andDecrement = SemaphoreAndMutexImpl.l.getAndDecrement(mutexImpl);
            } while (andDecrement > mutexImpl.f);
            if (andDecrement > 0) {
                selectInstanceWithOwner.e(unit);
                return unit;
            }
        } while (!mutexImpl.e(selectInstanceWithOwner));
        return unit;
    }
}
