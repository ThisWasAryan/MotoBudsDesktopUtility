package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/RoomCallableTrackingLiveData;", "T", "Landroidx/room/RoomTrackingLiveData;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class RoomCallableTrackingLiveData<T> extends RoomTrackingLiveData<T> {
    public final Callable t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomCallableTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, String[] strArr, Callable callable) {
        super(roomDatabase, invalidationLiveDataContainer, z, strArr);
        invalidationLiveDataContainer.getClass();
        this.t = callable;
    }

    @Override // androidx.room.RoomTrackingLiveData
    public final Object m(Continuation continuation) {
        return this.t.call();
    }
}
