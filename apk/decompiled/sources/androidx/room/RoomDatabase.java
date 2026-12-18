package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.concurrent.CloseBarrier;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.migration.Migration;
import androidx.room.support.AutoClosingRoomOpenHelper;
import androidx.room.support.PrePackagedCopyOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.KClassUtil;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import com.motorola.buds.core.database.AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1;
import defpackage.d8;
import defpackage.e1;
import defpackage.f;
import defpackage.h9;
import defpackage.j;
import defpackage.r4;
import defpackage.wa;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Landroidx/room/RoomDatabase;", "", "JournalMode", "Builder", "MigrationContainer", "Callback", "PrepackagedDatabaseCallback", "QueryCallback", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class RoomDatabase {
    public ContextScope a;
    public CoroutineContext b;
    public Executor c;
    public TransactionExecutor d;
    public RoomConnectionManager e;
    public InvalidationTracker f;
    public boolean h;
    public final CloseBarrier g = new CloseBarrier(new RoomDatabase$closeBarrier$1(0, this, RoomDatabase.class, "onClosed", "onClosed()V", 0));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomDatabase$Callback;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static abstract class Callback {
        public void a(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/RoomDatabase$Companion;", "", "", "MAX_BIND_PARAMETER_CNT", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomDatabase$JournalMode;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class JournalMode {
        public static final JournalMode f;
        public static final JournalMode g;
        public static final JournalMode h;
        public static final /* synthetic */ JournalMode[] i;
        public static final /* synthetic */ EnumEntries j;

        static {
            JournalMode journalMode = new JournalMode("AUTOMATIC", 0);
            f = journalMode;
            JournalMode journalMode2 = new JournalMode("TRUNCATE", 1);
            g = journalMode2;
            JournalMode journalMode3 = new JournalMode("WRITE_AHEAD_LOGGING", 2);
            h = journalMode3;
            JournalMode[] journalModeArr = {journalMode, journalMode2, journalMode3};
            i = journalModeArr;
            j = EnumEntriesKt.a(journalModeArr);
        }

        public static JournalMode valueOf(String str) {
            return (JournalMode) Enum.valueOf(JournalMode.class, str);
        }

        public static JournalMode[] values() {
            return (JournalMode[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomDatabase$MigrationContainer;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static class MigrationContainer {
        public final LinkedHashMap a = new LinkedHashMap();

        public final void a(Migration migration) {
            migration.getClass();
            int i = migration.a;
            int i2 = migration.b;
            Integer numValueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = this.a;
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + migration);
            }
            treeMap2.put(Integer.valueOf(i2), migration);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static abstract class PrepackagedDatabaseCallback {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/room/RoomDatabase$QueryCallback;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public interface QueryCallback {
    }

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            j.m("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!r() || s()) {
            return;
        }
        CoroutineContext coroutineContext = (CoroutineContext) this.i.get();
        if ((coroutineContext != null ? (TransactionElement) coroutineContext.F(TransactionElement.g) : null) == null) {
            return;
        }
        j.m("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        SupportSQLiteDatabase supportSQLiteDatabaseN0 = l().N0();
        if (!supportSQLiteDatabaseN0.x()) {
            RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$syncBlocking$1(k(), null));
        }
        if (supportSQLiteDatabaseN0.r1()) {
            supportSQLiteDatabaseN0.C0();
        } else {
            supportSQLiteDatabaseN0.A();
        }
    }

    public List d(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.e(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(JvmClassMappingKt.a((KClass) entry.getKey()), entry.getValue());
        }
        return i(linkedHashMap2);
    }

    public abstract InvalidationTracker e();

    public RoomOpenDelegateMarker f() {
        throw new NotImplementedError(0);
    }

    public SupportSQLiteOpenHelper g(DatabaseConfiguration databaseConfiguration) {
        databaseConfiguration.getClass();
        throw new NotImplementedError(0);
    }

    public final void h() {
        l().N0().W0();
        if (s()) {
            return;
        }
        InvalidationTracker invalidationTrackerK = k();
        invalidationTrackerK.b.e(invalidationTrackerK.e, invalidationTrackerK.f);
    }

    public List i(LinkedHashMap linkedHashMap) {
        return EmptyList.f;
    }

    public final CoroutineScope j() {
        ContextScope contextScope = this.a;
        if (contextScope != null) {
            return contextScope;
        }
        Intrinsics.f("coroutineScope");
        throw null;
    }

    public final InvalidationTracker k() {
        InvalidationTracker invalidationTracker = this.f;
        if (invalidationTracker != null) {
            return invalidationTracker;
        }
        Intrinsics.f("internalTracker");
        throw null;
    }

    public final SupportSQLiteOpenHelper l() {
        RoomConnectionManager roomConnectionManager = this.e;
        if (roomConnectionManager == null) {
            Intrinsics.f("connectionManager");
            throw null;
        }
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = roomConnectionManager.g;
        if (supportSQLiteOpenHelper != null) {
            return supportSQLiteOpenHelper;
        }
        j.m("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public final CoroutineContext m() {
        ContextScope contextScope = this.a;
        if (contextScope != null) {
            return contextScope.f;
        }
        Intrinsics.f("coroutineScope");
        throw null;
    }

    public Set n() {
        Set<Class> setO = o();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(setO, 10));
        for (Class cls : setO) {
            cls.getClass();
            arrayList.add(Reflection.a(cls));
        }
        return CollectionsKt.o0(arrayList);
    }

    public Set o() {
        return EmptySet.f;
    }

    public LinkedHashMap p() {
        Set<Map.Entry> setEntrySet = q().entrySet();
        int iE = MapsKt.e(CollectionsKt.o(setEntrySet, 10));
        if (iE < 16) {
            iE = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iE);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List<Class> list = (List) entry.getValue();
            cls.getClass();
            ClassReference classReferenceA = Reflection.a(cls);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
            for (Class cls2 : list) {
                cls2.getClass();
                arrayList.add(Reflection.a(cls2));
            }
            linkedHashMap.put(classReferenceA, arrayList);
        }
        return linkedHashMap;
    }

    public Map q() {
        return EmptyMap.f;
    }

    public final boolean r() {
        RoomConnectionManager roomConnectionManager = this.e;
        if (roomConnectionManager != null) {
            return roomConnectionManager.g != null;
        }
        Intrinsics.f("connectionManager");
        throw null;
    }

    public final boolean s() {
        return u() && l().N0().x();
    }

    public final void t(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        InvalidationTracker invalidationTrackerK = k();
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = invalidationTrackerK.b;
        triggerBasedInvalidationTracker.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA query_only");
        try {
            sQLiteStatementS1.J1();
            boolean zR = sQLiteStatementS1.r();
            AutoCloseableKt.a(sQLiteStatementS1, null);
            if (!zR) {
                SQLite.a(sQLiteConnection, "PRAGMA temp_store = MEMORY");
                SQLite.a(sQLiteConnection, "PRAGMA recursive_triggers = 1");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS room_table_modification_log");
                if (triggerBasedInvalidationTracker.d) {
                    SQLite.a(sQLiteConnection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    SQLite.a(sQLiteConnection, StringsKt.M("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                ObservedTableStates observedTableStates = triggerBasedInvalidationTracker.h;
                ReentrantLock reentrantLock = observedTableStates.a;
                reentrantLock.lock();
                try {
                    observedTableStates.d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (invalidationTrackerK.h) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.a(sQLiteStatementS1, th2);
                throw th3;
            }
        }
    }

    public final boolean u() {
        RoomConnectionManager roomConnectionManager = this.e;
        if (roomConnectionManager == null) {
            Intrinsics.f("connectionManager");
            throw null;
        }
        SupportSQLiteDatabase supportSQLiteDatabase = roomConnectionManager.h;
        if (supportSQLiteDatabase != null) {
            return supportSQLiteDatabase.isOpen();
        }
        return false;
    }

    public final Object v(Function0 function0) {
        if (!r()) {
            return DBUtil.c(this, false, true, new r4(1, function0));
        }
        c();
        try {
            Object objInvoke = function0.invoke();
            w();
            return objInvoke;
        } finally {
            h();
        }
    }

    public final void w() {
        l().N0().A0();
    }

    public final Object x(boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        RoomConnectionManager roomConnectionManager = this.e;
        if (roomConnectionManager != null) {
            return roomConnectionManager.f.S0(z, function2, continuationImpl);
        }
        Intrinsics.f("connectionManager");
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/RoomDatabase$Builder;", "Landroidx/room/RoomDatabase;", "T", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static class Builder<T extends RoomDatabase> {
        public final ClassReference a;
        public final Context b;
        public final String c;
        public Executor g;
        public Executor h;
        public f i;
        public boolean j;
        public boolean r;
        public final ArrayList e = new ArrayList();
        public final ArrayList f = new ArrayList();
        public final JournalMode k = JournalMode.f;
        public final long l = -1;
        public final MigrationContainer m = new MigrationContainer();
        public final LinkedHashSet n = new LinkedHashSet();
        public final LinkedHashSet o = new LinkedHashSet();
        public final ArrayList p = new ArrayList();
        public boolean q = true;
        public final boolean s = true;
        public final AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 d = null;

        public Builder(Context context, Class cls, String str) {
            this.a = Reflection.a(cls);
            this.b = context;
            this.c = str;
        }

        public final void a(Migration... migrationArr) {
            for (Migration migration : migrationArr) {
                Integer numValueOf = Integer.valueOf(migration.a);
                LinkedHashSet linkedHashSet = this.o;
                linkedHashSet.add(numValueOf);
                linkedHashSet.add(Integer.valueOf(migration.b));
            }
            Migration[] migrationArr2 = (Migration[]) Arrays.copyOf(migrationArr, migrationArr.length);
            MigrationContainer migrationContainer = this.m;
            migrationContainer.getClass();
            for (Migration migration2 : migrationArr2) {
                migrationContainer.a(migration2);
            }
        }

        public final RoomDatabase b() {
            RoomDatabase roomDatabase;
            RoomOpenDelegate roomOpenDelegate;
            LinkedHashMap linkedHashMap;
            List list;
            int size;
            boolean[] zArr;
            Iterator it;
            boolean zContainsKey;
            Executor executor = this.g;
            if (executor == null && this.h == null) {
                e1 e1Var = ArchTaskExecutor.c;
                this.h = e1Var;
                this.g = e1Var;
            } else if (executor != null && this.h == null) {
                this.h = executor;
            } else if (executor == null) {
                this.g = this.h;
            }
            LinkedHashSet linkedHashSet = this.o;
            linkedHashSet.getClass();
            LinkedHashSet linkedHashSet2 = this.n;
            linkedHashSet2.getClass();
            if (!linkedHashSet.isEmpty()) {
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                        j.v(wa.e(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                        return null;
                    }
                }
            }
            SupportSQLiteOpenHelper.Factory frameworkSQLiteOpenHelperFactory = this.i;
            if (frameworkSQLiteOpenHelperFactory == null) {
                frameworkSQLiteOpenHelperFactory = new FrameworkSQLiteOpenHelperFactory();
            }
            SupportSQLiteOpenHelper.Factory factory = frameworkSQLiteOpenHelperFactory;
            if (this.l > 0) {
                if (this.c != null) {
                    j.x("Required value was null.");
                    return null;
                }
                j.x("Cannot create auto-closing database for an in-memory database.");
                return null;
            }
            boolean z = this.j;
            JournalMode journalMode = this.k;
            journalMode.getClass();
            Context context = this.b;
            context.getClass();
            if (journalMode == JournalMode.f) {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                journalMode = (activityManager == null || activityManager.isLowRamDevice()) ? JournalMode.g : JournalMode.h;
            }
            JournalMode journalMode2 = journalMode;
            Executor executor2 = this.g;
            if (executor2 == null) {
                j.x("Required value was null.");
                return null;
            }
            Executor executor3 = this.h;
            if (executor3 == null) {
                j.x("Required value was null.");
                return null;
            }
            DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration(context, this.c, factory, this.m, this.e, z, journalMode2, executor2, executor3, null, this.q, this.r, linkedHashSet2, null, null, null, null, this.f, this.p, false, null, null);
            databaseConfiguration.w = this.s;
            AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 androidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 = this.d;
            if (androidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 == null || (roomDatabase = (RoomDatabase) androidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1.invoke()) == null) {
                roomDatabase = (RoomDatabase) KClassUtil.a(JvmClassMappingKt.a(this.a));
            }
            RoomDatabase roomDatabase2 = roomDatabase;
            roomDatabase2.getClass();
            roomDatabase2.k = databaseConfiguration.w;
            try {
                RoomOpenDelegateMarker roomOpenDelegateMarkerF = roomDatabase2.f();
                roomOpenDelegateMarkerF.getClass();
                roomOpenDelegate = (RoomOpenDelegate) roomOpenDelegateMarkerF;
                while (true) {
                    int i = -1;
                    if (!it.hasNext()) {
                        int size2 = list.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i2 = size2 - 1;
                                if (size2 >= size || !zArr[size2]) {
                                    j.x("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                    return null;
                                }
                                if (i2 < 0) {
                                    break;
                                }
                                size2 = i2;
                            }
                        }
                        for (Migration migration : roomDatabase2.d(linkedHashMap)) {
                            int i3 = migration.a;
                            int i4 = migration.b;
                            MigrationContainer migrationContainer = databaseConfiguration.d;
                            LinkedHashMap linkedHashMap2 = migrationContainer.a;
                            if (linkedHashMap2.containsKey(Integer.valueOf(i3))) {
                                Map map = (Map) linkedHashMap2.get(Integer.valueOf(i3));
                                if (map == null) {
                                    map = EmptyMap.f;
                                }
                                zContainsKey = map.containsKey(Integer.valueOf(i4));
                            } else {
                                zContainsKey = false;
                            }
                            if (!zContainsKey) {
                                migrationContainer.a(migration);
                            }
                        }
                        LinkedHashMap linkedHashMapP = roomDatabase2.p();
                        List list2 = databaseConfiguration.r;
                        boolean[] zArr2 = new boolean[list2.size()];
                        for (Map.Entry entry : linkedHashMapP.entrySet()) {
                            KClass kClass = (KClass) entry.getKey();
                            for (KClass kClass2 : (List) entry.getValue()) {
                                int size3 = list2.size() - 1;
                                if (size3 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                while (true) {
                                    int i5 = size3 - 1;
                                    if (kClass2.p(list2.get(size3))) {
                                        zArr2[size3] = true;
                                        break;
                                    }
                                    if (i5 < 0) {
                                        size3 = -1;
                                        break;
                                    }
                                    size3 = i5;
                                }
                                if (size3 < 0) {
                                    throw new IllegalArgumentException(("A required type converter (" + kClass2.c() + ") for " + kClass.c() + " is missing in the database configuration.").toString());
                                }
                                Object obj = list2.get(size3);
                                kClass2.getClass();
                                obj.getClass();
                                roomDatabase2.j.put(kClass2, obj);
                            }
                        }
                        int size4 = list2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i6 = size4 - 1;
                                if (!zArr2[size4]) {
                                    y5.o(list2.get(size4), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", "Unexpected type converter ");
                                    return null;
                                }
                                if (i6 < 0) {
                                    break;
                                }
                                size4 = i6;
                            }
                        }
                        roomDatabase2.c = databaseConfiguration.h;
                        roomDatabase2.d = new TransactionExecutor(databaseConfiguration.i);
                        Executor executor4 = roomDatabase2.c;
                        if (executor4 == null) {
                            Intrinsics.f("internalQueryExecutor");
                            throw null;
                        }
                        ContextScope contextScopeA = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(ExecutorsKt.a(executor4), SupervisorKt.b()));
                        roomDatabase2.a = contextScopeA;
                        CoroutineContext coroutineContext = contextScopeA.f;
                        TransactionExecutor transactionExecutor = roomDatabase2.d;
                        if (transactionExecutor == null) {
                            Intrinsics.f("internalTransactionExecutor");
                            throw null;
                        }
                        roomDatabase2.b = coroutineContext.G(ExecutorsKt.a(transactionExecutor));
                        roomDatabase2.h = databaseConfiguration.f;
                        RoomConnectionManager roomConnectionManager = roomDatabase2.e;
                        if (roomConnectionManager == null) {
                            Intrinsics.f("connectionManager");
                            throw null;
                        }
                        SupportSQLiteOpenHelper supportSQLiteOpenHelperA = roomConnectionManager.g;
                        if (supportSQLiteOpenHelperA == null) {
                            supportSQLiteOpenHelperA = null;
                            break;
                        }
                        while (!(supportSQLiteOpenHelperA instanceof PrePackagedCopyOpenHelper)) {
                            if (!(supportSQLiteOpenHelperA instanceof DelegatingOpenHelper)) {
                                supportSQLiteOpenHelperA = null;
                                break;
                            }
                            supportSQLiteOpenHelperA = ((DelegatingOpenHelper) supportSQLiteOpenHelperA).a();
                        }
                        RoomConnectionManager roomConnectionManager2 = roomDatabase2.e;
                        if (roomConnectionManager2 == null) {
                            Intrinsics.f("connectionManager");
                            throw null;
                        }
                        SupportSQLiteOpenHelper supportSQLiteOpenHelperA2 = roomConnectionManager2.g;
                        if (supportSQLiteOpenHelperA2 == null) {
                            supportSQLiteOpenHelperA2 = null;
                            break;
                        }
                        while (!(supportSQLiteOpenHelperA2 instanceof AutoClosingRoomOpenHelper)) {
                            if (!(supportSQLiteOpenHelperA2 instanceof DelegatingOpenHelper)) {
                                supportSQLiteOpenHelperA2 = null;
                                break;
                            }
                            supportSQLiteOpenHelperA2 = ((DelegatingOpenHelper) supportSQLiteOpenHelperA2).a();
                        }
                        if (((AutoClosingRoomOpenHelper) supportSQLiteOpenHelperA2) == null) {
                            return roomDatabase2;
                        }
                        throw null;
                    }
                    KClass kClass3 = (KClass) it.next();
                    int size5 = list.size() - 1;
                    if (size5 >= 0) {
                        while (true) {
                            int i7 = size5 - 1;
                            if (kClass3.p(list.get(size5))) {
                                zArr[size5] = true;
                                i = size5;
                                break;
                            }
                            if (i7 < 0) {
                                break;
                            }
                            size5 = i7;
                        }
                    }
                    if (i < 0) {
                        h9.j(kClass3.c(), ") is missing in the database configuration.", "A required auto migration spec (");
                        return null;
                    }
                    linkedHashMap.put(kClass3, list.get(i));
                }
            } catch (NotImplementedError unused) {
                roomOpenDelegate = null;
            }
            roomDatabase2.e = roomOpenDelegate == null ? new RoomConnectionManager(databaseConfiguration, new d8(22, roomDatabase2), new RoomDatabase$createConnectionManager$2(2, roomDatabase2, RoomDatabaseKt__RoomDatabase_androidKt.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1)) : new RoomConnectionManager(databaseConfiguration, roomOpenDelegate, new RoomDatabase$createConnectionManager$3(2, roomDatabase2, RoomDatabaseKt__RoomDatabase_androidKt.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1));
            roomDatabase2.f = roomDatabase2.e();
            linkedHashMap = new LinkedHashMap();
            Set setN = roomDatabase2.n();
            list = databaseConfiguration.s;
            size = list.size();
            zArr = new boolean[size];
            it = setN.iterator();
        }

        public Builder(ClassReference classReference, String str, Context context) {
            this.a = classReference;
            this.b = context;
            this.c = str;
        }
    }
}
