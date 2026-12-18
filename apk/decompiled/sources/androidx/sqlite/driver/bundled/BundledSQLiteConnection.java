package androidx.sqlite.driver.bundled;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/bundled/BundledSQLiteConnection;", "Landroidx/sqlite/SQLiteConnection;", "sqlite-bundled"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class BundledSQLiteConnection implements SQLiteConnection {
    public final long f;
    public volatile boolean g;

    public BundledSQLiteConnection(long j) {
        this.f = j;
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final SQLiteStatement S1(String str) {
        str.getClass();
        if (!this.g) {
            return new BundledSQLiteStatement(BundledSQLiteConnectionKt.nativePrepare(this.f, str));
        }
        SQLite.b(21, "connection is closed");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        this.g = true;
        BundledSQLiteConnectionKt.nativeClose(this.f);
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean x() {
        if (!this.g) {
            return BundledSQLiteConnectionKt.nativeInTransaction(this.f);
        }
        SQLite.b(21, "connection is closed");
        throw null;
    }
}
