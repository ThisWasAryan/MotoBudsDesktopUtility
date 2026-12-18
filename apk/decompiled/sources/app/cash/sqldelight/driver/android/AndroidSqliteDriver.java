package app.cash.sqldelight.driver.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.db.AfterVersion;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlDriver;
import com.motorola.otalib.db.a;
import com.motorola.otalib.db.shared.OTALibDatabaseImpl;
import defpackage.j;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver;", "Lapp/cash/sqldelight/db/SqlDriver;", "Callback", "Transaction", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidSqliteDriver implements SqlDriver {
    public final SupportSQLiteOpenHelper f;
    public final ThreadLocal g;
    public final Lazy h;
    public final AndroidSqliteDriver$statements$1 i;
    public final LinkedHashMap j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver$Callback;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static class Callback extends SupportSQLiteOpenHelper.Callback {
        public final OTALibDatabaseImpl.Schema b;
        public final AfterVersion[] c;

        public Callback(AfterVersion... afterVersionArr) {
            super(1);
            this.b = OTALibDatabaseImpl.Schema.a;
            this.c = afterVersionArr;
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void c(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
            AndroidSqliteDriver androidSqliteDriver = new AndroidSqliteDriver(frameworkSQLiteDatabase);
            this.b.getClass();
            androidSqliteDriver.a(null, "CREATE TABLE VersionEntity (\n    time INTEGER,\n    version TEXT NOT NULL PRIMARY KEY,\n    state TEXT NOT NULL DEFAULT 'Notified',\n    repository TEXT,\n    metadata BLOB,\n    status TEXT,\n    info TEXT,\n    dirty INTEGER DEFAULT 0,\n    updateVia INTEGER NOT NULL\n)", null);
            androidSqliteDriver.a(null, "CREATE TABLE StatusEntity (\n    id INTEGER PRIMARY KEY AUTOINCREMENT,\n    time INTEGER,\n    dev TEXT NOT NULL,\n    src TEXT,\n    dest TEXT,\n    state TEXT NOT NULL,\n    status TEXT,\n    info TEXT,\n    repository TEXT,\n    reportingTag TEXT,\n    trackingId TEXT,\n    srcSha1 TEXT NOT NULL,\n    targetSha1 TEXT NOT NULL,\n    updateVia INTEGER NOT NULL\n)", null);
            QueryResult.a.getClass();
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void f(FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i, int i2) {
            new AndroidSqliteDriver(frameworkSQLiteDatabase);
            AfterVersion[] afterVersionArr = this.c;
            this.b.getClass();
            QueryResult.a.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidSqliteDriver$Transaction;", "Lapp/cash/sqldelight/Transacter$Transaction;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class Transaction extends Transacter.Transaction {
        public final Transacter.Transaction h;

        public Transaction(Transacter.Transaction transaction) {
            this.h = transaction;
        }

        @Override // app.cash.sqldelight.Transacter.Transaction
        public final QueryResult.Value a(boolean z) {
            AndroidSqliteDriver androidSqliteDriver = AndroidSqliteDriver.this;
            Transacter.Transaction transaction = this.h;
            if (transaction == null) {
                if (z) {
                    androidSqliteDriver.e().A0();
                    androidSqliteDriver.e().W0();
                } else {
                    androidSqliteDriver.e().W0();
                }
            }
            androidSqliteDriver.g.set(transaction);
            QueryResult.a.getClass();
            return new QueryResult.Value(Unit.a);
        }

        @Override // app.cash.sqldelight.Transacter.Transaction
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Transacter.Transaction getH() {
            return this.h;
        }
    }

    public AndroidSqliteDriver(SupportSQLiteOpenHelper supportSQLiteOpenHelper, final FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i) {
        this.f = supportSQLiteOpenHelper;
        if (!((supportSQLiteOpenHelper != null) ^ (frameworkSQLiteDatabase != null))) {
            j.x("Failed requirement.");
            throw null;
        }
        this.g = new ThreadLocal();
        this.h = LazyKt.b(new Function0<SupportSQLiteDatabase>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$database$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SupportSQLiteDatabase supportSQLiteDatabaseN0;
                SupportSQLiteOpenHelper supportSQLiteOpenHelper2 = this.g.f;
                if (supportSQLiteOpenHelper2 != null && (supportSQLiteDatabaseN0 = supportSQLiteOpenHelper2.N0()) != null) {
                    return supportSQLiteDatabaseN0;
                }
                SupportSQLiteDatabase supportSQLiteDatabase = frameworkSQLiteDatabase;
                supportSQLiteDatabase.getClass();
                return supportSQLiteDatabase;
            }
        });
        this.i = new AndroidSqliteDriver$statements$1(i);
        this.j = new LinkedHashMap();
    }

    public final QueryResult a(Integer num, final String str, Function1 function1) {
        return new QueryResult.Value(c(num, new Function0<AndroidStatement>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new AndroidPreparedStatement(this.g.e().U(str));
            }
        }, function1, AndroidSqliteDriver$execute$2.g));
    }

    public final Object c(Integer num, Function0 function0, Function1 function1, Function1 function2) {
        AndroidSqliteDriver$statements$1 androidSqliteDriver$statements$1 = this.i;
        AndroidStatement androidStatementRemove = num != null ? androidSqliteDriver$statements$1.remove(num) : null;
        if (androidStatementRemove == null) {
            androidStatementRemove = (AndroidStatement) function0.invoke();
        }
        if (function1 != null) {
            try {
                function1.i(androidStatementRemove);
            } catch (Throwable th) {
                if (num != null) {
                    AndroidStatement androidStatementPut = androidSqliteDriver$statements$1.put(num, androidStatementRemove);
                    if (androidStatementPut != null) {
                        androidStatementPut.close();
                    }
                } else {
                    androidStatementRemove.close();
                }
                throw th;
            }
        }
        Object objI = function2.i(androidStatementRemove);
        if (num == null) {
            androidStatementRemove.close();
            return objI;
        }
        AndroidStatement androidStatementPut2 = androidSqliteDriver$statements$1.put(num, androidStatementRemove);
        if (androidStatementPut2 != null) {
            androidStatementPut2.close();
        }
        return objI;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Unit unit;
        this.i.evictAll();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.f;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.close();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            e().close();
        }
    }

    public final QueryResult d(Integer num, final String str, final Function1 function1, final int i, a aVar) {
        str.getClass();
        return new QueryResult.Value(c(num, new Function0<AndroidStatement>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$executeQuery$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new AndroidQuery(str, this.e(), i);
            }
        }, aVar, new Function1<AndroidStatement, Object>() { // from class: app.cash.sqldelight.driver.android.AndroidSqliteDriver$executeQuery$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AndroidStatement androidStatement = (AndroidStatement) obj;
                androidStatement.getClass();
                return androidStatement.b(function1);
            }
        }));
    }

    public final SupportSQLiteDatabase e() {
        return (SupportSQLiteDatabase) this.h.getValue();
    }

    public final void f(String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.j) {
            for (String str : strArr) {
                Set set = (Set) this.j.get(str);
                if (set != null) {
                    linkedHashSet.addAll(set);
                }
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Query.Listener) it.next()).a();
        }
    }

    public /* synthetic */ AndroidSqliteDriver(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        this(null, frameworkSQLiteDatabase, 1);
    }
}
