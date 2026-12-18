package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.concurrent.ExclusiveLock;
import androidx.room.concurrent.FileLock;
import androidx.room.migration.Migration;
import androidx.room.util.MigrationUtil;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.driver.SupportSQLiteConnection;
import defpackage.j;
import defpackage.l;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/BaseRoomConnectionManager;", "", "DriverWrapper", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public abstract class BaseRoomConnectionManager {
    public boolean a;
    public boolean b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/BaseRoomConnectionManager$Companion;", "", "", "BUSY_TIMEOUT_MS", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0084\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/BaseRoomConnectionManager$DriverWrapper;", "Landroidx/sqlite/SQLiteDriver;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public final class DriverWrapper implements SQLiteDriver {
        public final SQLiteDriver a;
        public final /* synthetic */ RoomConnectionManager b;

        public DriverWrapper(RoomConnectionManager roomConnectionManager, SQLiteDriver sQLiteDriver) {
            sQLiteDriver.getClass();
            this.b = roomConnectionManager;
            this.a = sQLiteDriver;
        }

        @Override // androidx.sqlite.SQLiteDriver
        public final SQLiteConnection a(final String str) {
            FileChannel fileChannel;
            FileChannel fileChannel2;
            str.getClass();
            boolean zEquals = str.equals(":memory:");
            RoomConnectionManager roomConnectionManager = this.b;
            if (!zEquals) {
                str = roomConnectionManager.c.a.getDatabasePath(str).getAbsolutePath();
                str.getClass();
            }
            boolean z = true;
            ExclusiveLock exclusiveLock = new ExclusiveLock(str, (roomConnectionManager.a || roomConnectionManager.b || str.equals(":memory:")) ? false : true);
            Function1 function1 = new Function1() { // from class: androidx.room.BaseRoomConnectionManager$DriverWrapper$openLocked$2
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Throwable th = (Throwable) obj;
                    th.getClass();
                    throw new IllegalStateException(l.p(new StringBuilder("Unable to open database '"), str, "'. Was a proper path / name used in Room's database builder?"), th);
                }
            };
            ReentrantLock reentrantLock = exclusiveLock.a;
            reentrantLock.lock();
            FileLock fileLock = exclusiveLock.b;
            if (fileLock != null) {
                try {
                    fileLock.a();
                } catch (Throwable th) {
                    th = th;
                    z = false;
                }
            }
            try {
                try {
                    if (roomConnectionManager.b) {
                        throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                    }
                    SQLiteConnection sQLiteConnectionA = this.a.a(str);
                    if (roomConnectionManager.a) {
                        BaseRoomConnectionManager.b(sQLiteConnectionA);
                        if (roomConnectionManager.getC().g == RoomDatabase.JournalMode.h) {
                            SQLite.a(sQLiteConnectionA, "PRAGMA synchronous = NORMAL");
                        } else {
                            SQLite.a(sQLiteConnectionA, "PRAGMA synchronous = FULL");
                        }
                        roomConnectionManager.getD().d(sQLiteConnectionA);
                    } else {
                        try {
                            roomConnectionManager.b = true;
                            BaseRoomConnectionManager.a(roomConnectionManager, sQLiteConnectionA);
                            roomConnectionManager.b = false;
                        } catch (Throwable th2) {
                            roomConnectionManager.b = false;
                            throw th2;
                        }
                    }
                    if (fileLock != null && (fileChannel2 = fileLock.b) != null) {
                        try {
                            fileChannel2.close();
                            fileLock.b = null;
                        } catch (Throwable th3) {
                            fileLock.b = null;
                            throw th3;
                        }
                    }
                    reentrantLock.unlock();
                    return sQLiteConnectionA;
                } catch (Throwable th4) {
                    if (fileLock != null && (fileChannel = fileLock.b) != null) {
                        try {
                            fileChannel.close();
                        } finally {
                            fileLock.b = null;
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            th = th5;
            try {
                if (z) {
                    throw th;
                }
                function1.i(th);
                throw null;
            } catch (Throwable th6) {
                reentrantLock.unlock();
                throw th6;
            }
        }

        @Override // androidx.sqlite.SQLiteDriver
        public final boolean b() {
            return this.a.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[RoomDatabase.JournalMode.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                RoomDatabase.JournalMode journalMode = RoomDatabase.JournalMode.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final void a(RoomConnectionManager roomConnectionManager, SQLiteConnection sQLiteConnection) throws Throwable {
        Object failure;
        RoomOpenDelegate roomOpenDelegate = roomConnectionManager.d;
        b(sQLiteConnection);
        RoomDatabase.JournalMode journalMode = roomConnectionManager.c.g;
        RoomDatabase.JournalMode journalMode2 = RoomDatabase.JournalMode.h;
        if (journalMode == journalMode2) {
            SQLite.a(sQLiteConnection, "PRAGMA journal_mode = WAL");
        } else {
            SQLite.a(sQLiteConnection, "PRAGMA journal_mode = TRUNCATE");
        }
        if (roomConnectionManager.getC().g == journalMode2) {
            SQLite.a(sQLiteConnection, "PRAGMA synchronous = NORMAL");
        } else {
            SQLite.a(sQLiteConnection, "PRAGMA synchronous = FULL");
        }
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA user_version");
        try {
            sQLiteStatementS1.J1();
            int i = (int) sQLiteStatementS1.getLong(0);
            AutoCloseableKt.a(sQLiteStatementS1, null);
            if (i != roomOpenDelegate.a) {
                SQLite.a(sQLiteConnection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        roomConnectionManager.f(sQLiteConnection);
                    } else {
                        roomConnectionManager.g(sQLiteConnection, i, roomOpenDelegate.a);
                    }
                    SQLite.a(sQLiteConnection, "PRAGMA user_version = " + roomOpenDelegate.a);
                    failure = Unit.a;
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                if (!(failure instanceof Result.Failure)) {
                    SQLite.a(sQLiteConnection, "END TRANSACTION");
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    SQLite.a(sQLiteConnection, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            roomConnectionManager.h(sQLiteConnection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.a(sQLiteStatementS1, th2);
                throw th3;
            }
        }
    }

    public static void b(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA busy_timeout");
        try {
            sQLiteStatementS1.J1();
            long j = sQLiteStatementS1.getLong(0);
            AutoCloseableKt.a(sQLiteStatementS1, null);
            if (j < 3000) {
                SQLite.a(sQLiteConnection, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract List getE();

    /* JADX INFO: renamed from: d */
    public abstract DatabaseConfiguration getC();

    /* JADX INFO: renamed from: e */
    public abstract RoomOpenDelegate getD();

    public final void f(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (sQLiteStatementS1.J1() && sQLiteStatementS1.getLong(0) == 0) {
                z = true;
            }
            AutoCloseableKt.a(sQLiteStatementS1, null);
            getD().a(sQLiteConnection);
            if (!z) {
                RoomOpenDelegate.ValidationResult validationResultG = getD().g(sQLiteConnection);
                if (!validationResultG.a) {
                    j.w(validationResultG.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            i(sQLiteConnection);
            getD().c(sQLiteConnection);
            Iterator it = getE().iterator();
            while (it.hasNext()) {
                ((RoomDatabase.Callback) it.next()).getClass();
                if (sQLiteConnection instanceof SupportSQLiteConnection) {
                    ((SupportSQLiteConnection) sQLiteConnection).f.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }

    public final void g(SQLiteConnection sQLiteConnection, int i, int i2) {
        sQLiteConnection.getClass();
        List listA = MigrationUtil.a(getC().d, i, i2);
        if (listA != null) {
            getD().f(sQLiteConnection);
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                ((Migration) it.next()).a(sQLiteConnection);
            }
            RoomOpenDelegate.ValidationResult validationResultG = getD().g(sQLiteConnection);
            if (!validationResultG.a) {
                j.w(validationResultG.b, "Migration didn't properly handle: ");
                return;
            } else {
                getD().e(sQLiteConnection);
                i(sQLiteConnection);
                return;
            }
        }
        if (MigrationUtil.b(getC(), i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (getC().t) {
            SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                ListBuilder listBuilderR = CollectionsKt.r();
                while (sQLiteStatementS1.J1()) {
                    String strA1 = sQLiteStatementS1.a1(0);
                    if (!StringsKt.S(strA1, "sqlite_", false) && !strA1.equals("android_metadata")) {
                        listBuilderR.add(new Pair(strA1, Boolean.valueOf(Intrinsics.a(sQLiteStatementS1.a1(1), "view"))));
                    }
                }
                ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
                AutoCloseableKt.a(sQLiteStatementS1, null);
                ListIterator listIterator = listBuilderN.listIterator(0);
                while (listIterator.hasNext()) {
                    Pair pair = (Pair) listIterator.next();
                    String str = (String) pair.f;
                    if (((Boolean) pair.g).booleanValue()) {
                        SQLite.a(sQLiteConnection, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.a(sQLiteStatementS1, th);
                    throw th2;
                }
            }
        } else {
            getD().b(sQLiteConnection);
        }
        Iterator it2 = getE().iterator();
        while (it2.hasNext()) {
            ((RoomDatabase.Callback) it2.next()).getClass();
            if (sQLiteConnection instanceof SupportSQLiteConnection) {
                ((SupportSQLiteConnection) sQLiteConnection).f.getClass();
            }
        }
        getD().a(sQLiteConnection);
    }

    public final void h(SQLiteConnection sQLiteConnection) throws Throwable {
        Object failure;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = sQLiteStatementS1.J1() && sQLiteStatementS1.getLong(0) != 0;
            AutoCloseableKt.a(sQLiteStatementS1, null);
            if (z) {
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection.S1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strA1 = sQLiteStatementS2.J1() ? sQLiteStatementS2.a1(0) : null;
                    AutoCloseableKt.a(sQLiteStatementS2, null);
                    if (!getD().b.equals(strA1) && !getD().c.equals(strA1)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + getD().b + ", found: " + strA1).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.a(sQLiteStatementS2, th);
                        throw th2;
                    }
                }
            } else {
                SQLite.a(sQLiteConnection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    RoomOpenDelegate.ValidationResult validationResultG = getD().g(sQLiteConnection);
                    if (!validationResultG.a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + validationResultG.b).toString());
                    }
                    getD().e(sQLiteConnection);
                    i(sQLiteConnection);
                    failure = Unit.a;
                    if (!(failure instanceof Result.Failure)) {
                        SQLite.a(sQLiteConnection, "END TRANSACTION");
                    }
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        SQLite.a(sQLiteConnection, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    failure = new Result.Failure(th3);
                }
            }
            getD().d(sQLiteConnection);
            for (RoomDatabase.Callback callback : getE()) {
                callback.getClass();
                if (sQLiteConnection instanceof SupportSQLiteConnection) {
                    callback.a(((SupportSQLiteConnection) sQLiteConnection).f);
                }
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AutoCloseableKt.a(sQLiteStatementS1, th4);
                throw th5;
            }
        }
    }

    public final void i(SQLiteConnection sQLiteConnection) {
        SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.a(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + getD().b + "')");
    }
}
