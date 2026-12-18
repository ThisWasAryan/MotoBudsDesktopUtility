package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.coroutines.ConnectionPool;
import androidx.room.coroutines.ConnectionPoolImpl;
import androidx.room.coroutines.PassthroughConnectionPool;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import androidx.sqlite.driver.SupportSQLiteConnection;
import androidx.sqlite.driver.SupportSQLiteDriver;
import defpackage.d8;
import defpackage.j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/RoomConnectionManager;", "Landroidx/room/BaseRoomConnectionManager;", "SupportOpenHelperCallback", "NoOpOpenDelegate", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class RoomConnectionManager extends BaseRoomConnectionManager {
    public final DatabaseConfiguration c;
    public final RoomOpenDelegate d;
    public final List e;
    public final ConnectionPool f;
    public final SupportSQLiteOpenHelper g;
    public SupportSQLiteDatabase h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomConnectionManager$NoOpOpenDelegate;", "Landroidx/room/RoomOpenDelegate;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class NoOpOpenDelegate extends RoomOpenDelegate {
        @Override // androidx.room.RoomOpenDelegate
        public final void a(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final void b(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final void c(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final void d(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final void e(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final void f(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.RoomOpenDelegate
        public final RoomOpenDelegate.ValidationResult g(SQLiteConnection sQLiteConnection) {
            sQLiteConnection.getClass();
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomConnectionManager$SupportOpenHelperCallback;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public final class SupportOpenHelperCallback extends SupportSQLiteOpenHelper.Callback {
        public SupportOpenHelperCallback(int i) {
            super(i);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void c(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
            RoomConnectionManager.this.f(new SupportSQLiteConnection(frameworkSQLiteDatabase));
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void d(FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i, int i2) {
            f(frameworkSQLiteDatabase, i, i2);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void e(FrameworkSQLiteDatabase frameworkSQLiteDatabase) throws Throwable {
            SupportSQLiteConnection supportSQLiteConnection = new SupportSQLiteConnection(frameworkSQLiteDatabase);
            RoomConnectionManager roomConnectionManager = RoomConnectionManager.this;
            roomConnectionManager.h(supportSQLiteConnection);
            roomConnectionManager.h = frameworkSQLiteDatabase;
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public final void f(FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i, int i2) {
            RoomConnectionManager.this.g(new SupportSQLiteConnection(frameworkSQLiteDatabase), i, i2);
        }
    }

    public RoomConnectionManager(DatabaseConfiguration databaseConfiguration, RoomOpenDelegate roomOpenDelegate, Function2 function2) {
        int i;
        ConnectionPool connectionPoolImpl;
        RoomDatabase.JournalMode journalMode = databaseConfiguration.g;
        SupportSQLiteOpenHelper.Factory factory = databaseConfiguration.c;
        SQLiteDriver sQLiteDriver = databaseConfiguration.u;
        String str = databaseConfiguration.b;
        this.c = databaseConfiguration;
        this.d = roomOpenDelegate;
        List list = databaseConfiguration.e;
        this.e = list == null ? EmptyList.f : list;
        if (sQLiteDriver != null) {
            this.g = null;
            if (sQLiteDriver.b()) {
                connectionPoolImpl = new PassthroughConnectionPool(new BaseRoomConnectionManager.DriverWrapper(this, sQLiteDriver), str == null ? ":memory:" : str, function2);
            } else if (str == null) {
                connectionPoolImpl = new ConnectionPoolImpl(new BaseRoomConnectionManager.DriverWrapper(this, sQLiteDriver));
            } else {
                BaseRoomConnectionManager.DriverWrapper driverWrapper = new BaseRoomConnectionManager.DriverWrapper(this, sQLiteDriver);
                int iOrdinal = journalMode.ordinal();
                if (iOrdinal == 1) {
                    i = 1;
                } else {
                    if (iOrdinal != 2) {
                        j.A(journalMode, "Can't get max number of reader for journal mode '");
                        throw null;
                    }
                    i = 4;
                }
                int iOrdinal2 = journalMode.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    j.A(journalMode, "Can't get max number of writers for journal mode '");
                    throw null;
                }
                connectionPoolImpl = new ConnectionPoolImpl(driverWrapper, str, i);
            }
            this.f = connectionPoolImpl;
        } else {
            if (factory == null) {
                j.x("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = databaseConfiguration.a;
            context.getClass();
            SupportSQLiteOpenHelper.Configuration.Builder builder = new SupportSQLiteOpenHelper.Configuration.Builder(context);
            builder.b = str;
            builder.c = new SupportOpenHelperCallback(roomOpenDelegate.a);
            SupportSQLiteOpenHelper supportSQLiteOpenHelperH = factory.h(builder.a());
            this.g = supportSQLiteOpenHelperH;
            this.f = new PassthroughConnectionPool(new SupportSQLiteDriver(supportSQLiteOpenHelperH), str == null ? ":memory:" : str, function2);
        }
        boolean z = journalMode == RoomDatabase.JournalMode.h;
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.g;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(z);
        }
    }

    @Override // androidx.room.BaseRoomConnectionManager
    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getE() {
        return this.e;
    }

    @Override // androidx.room.BaseRoomConnectionManager
    /* JADX INFO: renamed from: d, reason: from getter */
    public final DatabaseConfiguration getC() {
        return this.c;
    }

    @Override // androidx.room.BaseRoomConnectionManager
    /* JADX INFO: renamed from: e, reason: from getter */
    public final RoomOpenDelegate getD() {
        return this.d;
    }

    public RoomConnectionManager(DatabaseConfiguration databaseConfiguration, d8 d8Var, Function2 function2) {
        RoomDatabase.JournalMode journalMode = databaseConfiguration.g;
        this.c = databaseConfiguration;
        this.d = new NoOpOpenDelegate("", -1, "");
        List list = databaseConfiguration.e;
        EmptyList emptyList = EmptyList.f;
        this.e = list == null ? emptyList : list;
        final d8 d8Var2 = new d8(21, this);
        ArrayList arrayListO = CollectionsKt.O(new RoomDatabase.Callback() { // from class: androidx.room.RoomConnectionManager$installOnOpenCallback$newCallbacks$1
            @Override // androidx.room.RoomDatabase.Callback
            public final void a(SupportSQLiteDatabase supportSQLiteDatabase) throws Exception {
                supportSQLiteDatabase.getClass();
                d8Var2.i(supportSQLiteDatabase);
            }
        }, list == null ? emptyList : list);
        Context context = databaseConfiguration.a;
        String str = databaseConfiguration.b;
        SupportSQLiteOpenHelper.Factory factory = databaseConfiguration.c;
        RoomDatabase.MigrationContainer migrationContainer = databaseConfiguration.d;
        boolean z = databaseConfiguration.f;
        Executor executor = databaseConfiguration.h;
        Executor executor2 = databaseConfiguration.i;
        Intent intent = databaseConfiguration.j;
        boolean z2 = databaseConfiguration.k;
        boolean z3 = databaseConfiguration.l;
        Set set = databaseConfiguration.m;
        String str2 = databaseConfiguration.n;
        File file = databaseConfiguration.o;
        Callable callable = databaseConfiguration.p;
        RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback = databaseConfiguration.q;
        List list2 = databaseConfiguration.r;
        List list3 = databaseConfiguration.s;
        boolean z4 = databaseConfiguration.t;
        SQLiteDriver sQLiteDriver = databaseConfiguration.u;
        CoroutineContext coroutineContext = databaseConfiguration.v;
        context.getClass();
        migrationContainer.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        DatabaseConfiguration databaseConfiguration2 = new DatabaseConfiguration(context, str, factory, migrationContainer, arrayListO, z, journalMode, executor, executor2, intent, z2, z3, set, str2, file, callable, prepackagedDatabaseCallback, list2, list3, z4, sQLiteDriver, coroutineContext);
        databaseConfiguration2.w = databaseConfiguration.w;
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = (SupportSQLiteOpenHelper) d8Var.i(databaseConfiguration2);
        this.g = supportSQLiteOpenHelper;
        SupportSQLiteDriver supportSQLiteDriver = new SupportSQLiteDriver(supportSQLiteOpenHelper);
        String str3 = databaseConfiguration.b;
        this.f = new PassthroughConnectionPool(supportSQLiteDriver, str3 == null ? ":memory:" : str3, function2);
        boolean z5 = journalMode == RoomDatabase.JournalMode.h;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(z5);
        }
    }
}
