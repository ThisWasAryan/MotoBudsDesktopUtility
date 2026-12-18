package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/room/MultiInstanceInvalidationClient$invalidationCallback$1", "Landroidx/room/IMultiInstanceInvalidationCallback$Stub;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class MultiInstanceInvalidationClient$invalidationCallback$1 extends IMultiInstanceInvalidationCallback.Stub {
    @Override // androidx.room.IMultiInstanceInvalidationCallback
    public final void i0(String[] strArr) {
        strArr.getClass();
        BuildersKt.c(null, null, null, new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(strArr, null, null), 3);
    }
}
