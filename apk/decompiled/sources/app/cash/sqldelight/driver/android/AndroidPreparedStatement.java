package app.cash.sqldelight.driver.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidPreparedStatement;", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class AndroidPreparedStatement implements AndroidStatement {
    public final SupportSQLiteStatement f;

    public AndroidPreparedStatement(SupportSQLiteStatement supportSQLiteStatement) {
        supportSQLiteStatement.getClass();
        this.f = supportSQLiteStatement;
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void a(int i, Long l) {
        long jLongValue = l.longValue();
        this.f.p(jLongValue, i + 1);
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final Object b(Function1 function1) {
        throw new UnsupportedOperationException();
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void d(int i, byte[] bArr) {
        this.f.H0(i + 1, bArr);
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void e(int i, Boolean bool) {
        SupportSQLiteStatement supportSQLiteStatement = this.f;
        if (bool == null) {
            supportSQLiteStatement.u(i + 1);
        } else {
            supportSQLiteStatement.p(bool.booleanValue() ? 1L : 0L, i + 1);
        }
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final long l() {
        return this.f.S();
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void n(int i, String str) {
        SupportSQLiteStatement supportSQLiteStatement = this.f;
        int i2 = i + 1;
        if (str == null) {
            supportSQLiteStatement.u(i2);
        } else {
            supportSQLiteStatement.n(i2, str);
        }
    }
}
