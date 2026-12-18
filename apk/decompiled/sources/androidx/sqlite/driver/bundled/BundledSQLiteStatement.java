package androidx.sqlite.driver.bundled;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteStatement;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/sqlite/driver/bundled/BundledSQLiteStatement;", "Landroidx/sqlite/SQLiteStatement;", "Companion", "sqlite-bundled"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class BundledSQLiteStatement implements SQLiteStatement {
    public final long f;
    public volatile boolean g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/sqlite/driver/bundled/BundledSQLiteStatement$Companion;", "", "", "COLUMN_TYPE_INTEGER", "I", "COLUMN_TYPE_FLOAT", "COLUMN_TYPE_TEXT", "COLUMN_TYPE_BLOB", "COLUMN_TYPE_NULL", "sqlite-bundled"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public BundledSQLiteStatement(long j) {
        this.f = j;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final boolean J1() {
        a();
        return BundledSQLiteStatementKt.nativeStep(this.f);
    }

    public final void a() {
        if (this.g) {
            SQLite.b(21, "statement is closed");
            throw null;
        }
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final String a1(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetText(this.f, i);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        this.g = true;
        BundledSQLiteStatementKt.nativeClose(this.f);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final byte[] getBlob(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetBlob(this.f, i);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final int getColumnCount() {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnCount(this.f);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final String getColumnName(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnName(this.f, i);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final long getLong(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetLong(this.f, i);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final boolean isNull(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnType(this.f, i) == 5;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void p(long j, int i) {
        a();
        BundledSQLiteStatementKt.nativeBindLong(this.f, i, j);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void q0(int i, String str) {
        str.getClass();
        a();
        BundledSQLiteStatementKt.nativeBindText(this.f, i, str);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void reset() {
        a();
        BundledSQLiteStatementKt.nativeReset(this.f);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void s1(byte[] bArr) {
        a();
        BundledSQLiteStatementKt.nativeBindBlob(this.f, 10, bArr);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void u(int i) {
        a();
        BundledSQLiteStatementKt.nativeBindNull(this.f, i);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public final void y() {
        a();
        BundledSQLiteStatementKt.nativeClearBindings(this.f);
    }
}
