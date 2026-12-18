package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DataStoreImpl$writeActor$1 extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ DataStoreImpl g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeActor$1(DataStoreImpl dataStoreImpl) {
        super(1);
        this.g = dataStoreImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Throwable th = (Throwable) obj;
        DataStoreImpl dataStoreImpl = this.g;
        Lazy lazy = dataStoreImpl.j;
        if (th != null) {
            dataStoreImpl.h.b(new Final(th));
        }
        if (lazy.d()) {
            ((StorageConnection) lazy.getValue()).close();
        }
        return Unit.a;
    }
}
