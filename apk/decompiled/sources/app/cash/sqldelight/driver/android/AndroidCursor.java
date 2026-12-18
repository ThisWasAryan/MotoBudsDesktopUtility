package app.cash.sqldelight.driver.android;

import android.database.Cursor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidCursor;", "Lapp/cash/sqldelight/db/SqlCursor;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class AndroidCursor implements SqlCursor {
    public final Cursor a;

    public AndroidCursor(Cursor cursor) {
        cursor.getClass();
        this.a = cursor;
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final byte[] a() {
        Cursor cursor = this.a;
        if (cursor.isNull(4)) {
            return null;
        }
        return cursor.getBlob(4);
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final Long getLong(int i) {
        Cursor cursor = this.a;
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final String getString(int i) {
        Cursor cursor = this.a;
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getString(i);
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final QueryResult.Value next() {
        return new QueryResult.Value(Boolean.valueOf(this.a.moveToNext()));
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final Boolean r() {
        Cursor cursor = this.a;
        if (cursor.isNull(7)) {
            return null;
        }
        return Boolean.valueOf(cursor.getLong(7) == 1);
    }
}
