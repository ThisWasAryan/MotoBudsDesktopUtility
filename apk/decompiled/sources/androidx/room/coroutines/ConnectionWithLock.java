package androidx.room.coroutines;

import androidx.collection.LruCache;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt__StringsKt$lineSequence$$inlined$Sequence$1;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/coroutines/ConnectionWithLock;", "Landroidx/sqlite/SQLiteConnection;", "Lkotlinx/coroutines/sync/Mutex;", "PreparedStatementCache", "CachedStatement", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ConnectionWithLock implements SQLiteConnection, Mutex {
    public final SQLiteConnection f;
    public final Mutex g;
    public CoroutineContext h;
    public Throwable i;
    public final PreparedStatementCache j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/coroutines/ConnectionWithLock$CachedStatement;", "Landroidx/sqlite/SQLiteStatement;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class CachedStatement implements SQLiteStatement {
        public final SQLiteStatement f;

        public CachedStatement(SQLiteStatement sQLiteStatement) {
            this.f = sQLiteStatement;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            return this.f.J1();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            return this.f.a1(i);
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            SQLiteStatement sQLiteStatement = this.f;
            sQLiteStatement.reset();
            sQLiteStatement.y();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            return this.f.getBlob(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            return this.f.getColumnCount();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            return this.f.getColumnName(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            return this.f.getLong(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            return this.f.isNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            this.f.p(j, i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            this.f.q0(i, str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean r() {
            return this.f.r();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void reset() {
            this.f.reset();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            this.f.s1(bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            this.f.u(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void y() {
            this.f.y();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Landroidx/room/coroutines/ConnectionWithLock$PreparedStatementCache;", "Landroidx/collection/LruCache;", "", "Landroidx/sqlite/SQLiteStatement;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public final class PreparedStatementCache extends LruCache<String, SQLiteStatement> {
        public PreparedStatementCache() {
            super(25);
        }

        @Override // androidx.collection.LruCache
        public final Object a(Object obj) {
            String str = (String) obj;
            str.getClass();
            return ConnectionWithLock.this.f.S1(str);
        }

        @Override // androidx.collection.LruCache
        public final void b(Object obj, Object obj2, Object obj3) throws Exception {
            SQLiteStatement sQLiteStatement = (SQLiteStatement) obj2;
            ((String) obj).getClass();
            sQLiteStatement.getClass();
            sQLiteStatement.close();
        }
    }

    public ConnectionWithLock(SQLiteConnection sQLiteConnection) {
        MutexImpl mutexImpl = new MutexImpl();
        sQLiteConnection.getClass();
        this.f = sQLiteConnection;
        this.g = mutexImpl;
        this.j = new PreparedStatementCache();
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final SQLiteStatement S1(String str) {
        str.getClass();
        PreparedStatementCache preparedStatementCache = this.j;
        if (preparedStatementCache == null) {
            return this.f.S1(str);
        }
        Object objC = preparedStatementCache.c(str);
        objC.getClass();
        return new CachedStatement((SQLiteStatement) objC);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object a(Continuation continuation) {
        return this.g.a(continuation);
    }

    public final void c(StringBuilder sb) {
        int i;
        if (this.h == null && this.i == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            CoroutineContext coroutineContext = this.h;
            if (coroutineContext != null) {
                sb.append("\t\tCoroutine: " + coroutineContext);
                sb.append('\n');
            }
            Throwable th = this.i;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = CollectionsKt.s(SequencesKt.l(new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1(ExceptionsKt.b(th)))).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.j != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            PreparedStatementCache preparedStatementCache = this.j;
            synchronized (preparedStatementCache.c) {
                i = preparedStatementCache.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        PreparedStatementCache preparedStatementCache = this.j;
        if (preparedStatementCache != null) {
            preparedStatementCache.g(-1);
        }
        this.f.close();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void d(Object obj) {
        this.g.d(null);
    }

    public final String toString() {
        return this.f.toString();
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean x() {
        return this.f.x();
    }
}
