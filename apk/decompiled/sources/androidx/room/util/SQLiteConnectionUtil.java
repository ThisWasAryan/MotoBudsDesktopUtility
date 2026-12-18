package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"room-runtime"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class SQLiteConnectionUtil {
    public static final long a(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        if (b(sQLiteConnection) == 0) {
            return -1L;
        }
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT last_insert_rowid()");
        try {
            sQLiteStatementS1.J1();
            long j = sQLiteStatementS1.getLong(0);
            AutoCloseableKt.a(sQLiteStatementS1, null);
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }

    public static final int b(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT changes()");
        try {
            sQLiteStatementS1.J1();
            int i = (int) sQLiteStatementS1.getLong(0);
            AutoCloseableKt.a(sQLiteStatementS1, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }
}
