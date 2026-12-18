package app.cash.sqldelight.driver.android;

import android.database.Cursor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import app.cash.sqldelight.db.QueryResult;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AndroidQuery implements SupportSQLiteQuery, AndroidStatement {
    public final String f;
    public final SupportSQLiteDatabase g;
    public final ArrayList h;

    public AndroidQuery(String str, SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        str.getClass();
        supportSQLiteDatabase.getClass();
        this.f = str;
        this.g = supportSQLiteDatabase;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        this.h = arrayList;
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void a(final int i, final Long l) {
        this.h.set(i, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindLong$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SupportSQLiteProgram supportSQLiteProgram = (SupportSQLiteProgram) obj;
                supportSQLiteProgram.getClass();
                supportSQLiteProgram.p(l.longValue(), i + 1);
                return Unit.a;
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final Object b(Function1 function1) throws IOException {
        Cursor cursorG1 = this.g.g1(this);
        try {
            Object b = ((QueryResult) function1.i(new AndroidCursor(cursorG1))).getB();
            cursorG1.close();
            return b;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(cursorG1, th);
                throw th2;
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF() {
        return this.f;
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void d(final int i, final byte[] bArr) {
        this.h.set(i, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindBytes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SupportSQLiteProgram supportSQLiteProgram = (SupportSQLiteProgram) obj;
                supportSQLiteProgram.getClass();
                supportSQLiteProgram.H0(i + 1, bArr);
                return Unit.a;
            }
        });
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void e(final int i, final Boolean bool) {
        this.h.set(i, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindBoolean$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SupportSQLiteProgram supportSQLiteProgram = (SupportSQLiteProgram) obj;
                supportSQLiteProgram.getClass();
                Boolean bool2 = bool;
                int i2 = i;
                if (bool2 == null) {
                    supportSQLiteProgram.u(i2 + 1);
                } else {
                    supportSQLiteProgram.p(bool2.booleanValue() ? 1L : 0L, i2 + 1);
                }
                return Unit.a;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final void f(SupportSQLiteProgram supportSQLiteProgram) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Function1 function1 = (Function1) obj;
            function1.getClass();
            function1.i(supportSQLiteProgram);
        }
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final long l() {
        throw new UnsupportedOperationException();
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void n(final int i, final String str) {
        this.h.set(i, new Function1<SupportSQLiteProgram, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery$bindString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SupportSQLiteProgram supportSQLiteProgram = (SupportSQLiteProgram) obj;
                supportSQLiteProgram.getClass();
                String str2 = str;
                int i2 = i + 1;
                if (str2 == null) {
                    supportSQLiteProgram.u(i2);
                } else {
                    supportSQLiteProgram.n(i2, str2);
                }
                return Unit.a;
            }
        });
    }

    public final String toString() {
        return this.f;
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final void close() {
    }
}
