package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.room.util.MigrationUtil;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import androidx.sqlite.driver.SupportSQLiteConnection;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.yb;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/RoomOpenHelper;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "Delegate", "ValidationResult", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@Deprecated
@RestrictTo
@SourceDebugExtension
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
    public DatabaseConfiguration b;
    public final List c;
    public final Delegate d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomOpenHelper$Companion;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomOpenHelper$ValidationResult;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @Deprecated
    @RestrictTo
    public static class ValidationResult {
        public final boolean a;
        public final String b;

        public ValidationResult(String str, boolean z) {
            this.a = z;
            this.b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate) {
        super(23);
        databaseConfiguration.getClass();
        this.c = databaseConfiguration.e;
        this.b = databaseConfiguration;
        this.d = delegate;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void c(FrameworkSQLiteDatabase frameworkSQLiteDatabase) throws IOException {
        boolean z = false;
        Cursor cursorG1 = frameworkSQLiteDatabase.g1(new SimpleSQLiteQuery("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", 0));
        try {
            if (cursorG1.moveToFirst() && cursorG1.getInt(0) == 0) {
                z = true;
            }
            cursorG1.close();
            Delegate delegate = this.d;
            delegate.a(frameworkSQLiteDatabase);
            if (!z) {
                ValidationResult validationResultE = delegate.e(frameworkSQLiteDatabase);
                if (!validationResultE.a) {
                    yb.j(validationResultE.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = frameworkSQLiteDatabase.f;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(cursorG1, th);
                throw th2;
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void d(FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i, int i2) throws IOException {
        f(frameworkSQLiteDatabase, i, i2);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void e(FrameworkSQLiteDatabase frameworkSQLiteDatabase) throws IOException {
        Cursor cursorG1 = frameworkSQLiteDatabase.g1(new SimpleSQLiteQuery("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'", 0));
        try {
            boolean z = cursorG1.moveToFirst() && cursorG1.getInt(0) != 0;
            cursorG1.close();
            Delegate delegate = this.d;
            if (z) {
                Cursor cursorG2 = frameworkSQLiteDatabase.g1(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 0));
                try {
                    String string = cursorG2.moveToFirst() ? cursorG2.getString(0) : null;
                    cursorG2.close();
                    if (!"86254750241babac4b8d52996a675549".equals(string) && !"1cbd3130fa23b59692c061c594c16cc0".equals(string)) {
                        j.m(l.j("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(cursorG2, th);
                        throw th2;
                    }
                }
            } else {
                ValidationResult validationResultE = delegate.e(frameworkSQLiteDatabase);
                if (!validationResultE.a) {
                    yb.j(validationResultE.b, "Pre-packaged database has an invalid schema: ");
                    return;
                } else {
                    SQLiteDatabase sQLiteDatabase = frameworkSQLiteDatabase.f;
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                }
            }
            delegate.c(frameworkSQLiteDatabase);
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).a(frameworkSQLiteDatabase);
                }
            }
            this.b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.a(cursorG1, th3);
                throw th4;
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void f(FrameworkSQLiteDatabase frameworkSQLiteDatabase, int i, int i2) throws IOException {
        SQLiteDatabase sQLiteDatabase = frameworkSQLiteDatabase.f;
        DatabaseConfiguration databaseConfiguration = this.b;
        Delegate delegate = this.d;
        if (databaseConfiguration != null) {
            RoomDatabase.MigrationContainer migrationContainer = databaseConfiguration.d;
            migrationContainer.getClass();
            List listA = MigrationUtil.a(migrationContainer, i, i2);
            if (listA != null) {
                delegate.d(frameworkSQLiteDatabase);
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    ((Migration) it.next()).a(new SupportSQLiteConnection(frameworkSQLiteDatabase));
                }
                ValidationResult validationResultE = delegate.e(frameworkSQLiteDatabase);
                if (!validationResultE.a) {
                    yb.j(validationResultE.b, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                    return;
                }
            }
        }
        DatabaseConfiguration databaseConfiguration2 = this.b;
        if (databaseConfiguration2 == null || MigrationUtil.b(databaseConfiguration2, i, i2)) {
            j.m(wa.d(i, i2, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
            return;
        }
        if (databaseConfiguration2.t) {
            Cursor cursorG1 = frameworkSQLiteDatabase.g1(new SimpleSQLiteQuery("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'", 0));
            try {
                ListBuilder listBuilderR = CollectionsKt.r();
                while (cursorG1.moveToNext()) {
                    String string = cursorG1.getString(0);
                    string.getClass();
                    if (!StringsKt.S(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        listBuilderR.add(new Pair(string, Boolean.valueOf(Intrinsics.a(cursorG1.getString(1), "view"))));
                    }
                }
                ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
                cursorG1.close();
                ListIterator listIterator = listBuilderN.listIterator(0);
                while (listIterator.hasNext()) {
                    Pair pair = (Pair) listIterator.next();
                    String str = (String) pair.f;
                    if (((Boolean) pair.g).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(cursorG1, th);
                    throw th2;
                }
            }
        } else {
            delegate.b(frameworkSQLiteDatabase);
        }
        List list = this.c;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((RoomDatabase.Callback) it2.next()).getClass();
            }
        }
        delegate.a(frameworkSQLiteDatabase);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomOpenHelper$Delegate;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @Deprecated
    @RestrictTo
    public static abstract class Delegate {
        public abstract void a(FrameworkSQLiteDatabase frameworkSQLiteDatabase);

        public abstract void b(FrameworkSQLiteDatabase frameworkSQLiteDatabase);

        public abstract void c(FrameworkSQLiteDatabase frameworkSQLiteDatabase);

        public ValidationResult e(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }

        public void d(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void b(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
    }
}
