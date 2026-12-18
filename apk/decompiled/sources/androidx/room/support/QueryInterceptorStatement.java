package androidx.room.support;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteStatement;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/support/QueryInterceptorStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class QueryInterceptorStatement implements SupportSQLiteStatement {
    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void H0(int i, byte[] bArr) {
        bArr.getClass();
        a(i, bArr);
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final long O1() {
        CollectionsKt.k0(null);
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final int S() {
        CollectionsKt.k0(null);
        throw null;
    }

    public final void a(int i, Object obj) {
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void d1(double d, int i) {
        a(i, Double.valueOf(d));
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final void l() {
        CollectionsKt.k0(null);
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void n(int i, String str) {
        str.getClass();
        a(i, str);
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void p(long j, int i) {
        a(i, Long.valueOf(j));
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void u(int i) {
        a(i, null);
        throw null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void y() {
        throw null;
    }
}
