package androidx.room.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import defpackage.qa;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/coroutines/PassthroughConnectionPool;", "Landroidx/room/coroutines/ConnectionPool;", "ConnectionElement", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class PassthroughConnectionPool implements ConnectionPool {
    public final SQLiteDriver f;
    public final String g;
    public final Function2 h;
    public final Lazy i = LazyKt.b(new qa(1, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/coroutines/PassthroughConnectionPool$ConnectionElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "Key", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class ConnectionElement implements CoroutineContext.Element {
        public static final Key g = new Key();
        public final PassthroughConnection f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/room/coroutines/PassthroughConnectionPool$ConnectionElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/room/coroutines/PassthroughConnectionPool$ConnectionElement;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class Key implements CoroutineContext.Key<ConnectionElement> {
        }

        public ConnectionElement(PassthroughConnection passthroughConnection) {
            this.f = passthroughConnection;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext.Element F(CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.a(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext G(CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.c(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        /* JADX INFO: renamed from: getKey */
        public final CoroutineContext.Key getF() {
            return g;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext l0(CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.b(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final Object t1(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }
    }

    public PassthroughConnectionPool(SQLiteDriver sQLiteDriver, String str, Function2 function2) {
        this.f = sQLiteDriver;
        this.g = str;
        this.h = function2;
    }

    @Override // androidx.room.coroutines.ConnectionPool
    public final Object S0(boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        ConnectionElement connectionElement = (ConnectionElement) continuationImpl.getJ().F(ConnectionElement.g);
        PassthroughConnection passthroughConnection = connectionElement != null ? connectionElement.f : null;
        if (passthroughConnection != null) {
            return function2.invoke(passthroughConnection, continuationImpl);
        }
        PassthroughConnection passthroughConnection2 = new PassthroughConnection(this.h, (SQLiteConnection) this.i.getValue());
        return BuildersKt.f(new ConnectionElement(passthroughConnection2), new PassthroughConnectionPool$useConnection$2(function2, passthroughConnection2, null), continuationImpl);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        Lazy lazy = this.i;
        if (lazy.d()) {
            ((SQLiteConnection) lazy.getValue()).close();
        }
    }
}
