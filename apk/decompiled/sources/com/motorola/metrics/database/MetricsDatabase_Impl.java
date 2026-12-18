package com.motorola.metrics.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.RoomOpenDelegateMarker;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.motorola.metrics.dao.InstantMetricDao;
import com.motorola.metrics.dao.InstantMetricDao_Impl;
import com.motorola.metrics.dao.MetricsDao;
import com.motorola.metrics.dao.MetricsDao_Impl;
import com.motorola.metrics.dao.RequestInfoDao;
import com.motorola.metrics.dao.RequestInfoDao_Impl;
import com.motorola.metrics.database.MetricsDatabase_Impl;
import defpackage.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/metrics/database/MetricsDatabase_Impl;", "Lcom/motorola/metrics/database/MetricsDatabase;", "<init>", "()V", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MetricsDatabase_Impl extends MetricsDatabase {
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    public MetricsDatabase_Impl() {
        final int i = 0;
        this.l = LazyKt.b(new Function0(this) { // from class: o9
            public final /* synthetic */ MetricsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                MetricsDatabase_Impl metricsDatabase_Impl = this.g;
                switch (i2) {
                    case 0:
                        return new MetricsDao_Impl(metricsDatabase_Impl);
                    case 1:
                        return new InstantMetricDao_Impl(metricsDatabase_Impl);
                    default:
                        return new RequestInfoDao_Impl(metricsDatabase_Impl);
                }
            }
        });
        final int i2 = 1;
        this.m = LazyKt.b(new Function0(this) { // from class: o9
            public final /* synthetic */ MetricsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                MetricsDatabase_Impl metricsDatabase_Impl = this.g;
                switch (i3) {
                    case 0:
                        return new MetricsDao_Impl(metricsDatabase_Impl);
                    case 1:
                        return new InstantMetricDao_Impl(metricsDatabase_Impl);
                    default:
                        return new RequestInfoDao_Impl(metricsDatabase_Impl);
                }
            }
        });
        final int i3 = 2;
        this.n = LazyKt.b(new Function0(this) { // from class: o9
            public final /* synthetic */ MetricsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                MetricsDatabase_Impl metricsDatabase_Impl = this.g;
                switch (i4) {
                    case 0:
                        return new MetricsDao_Impl(metricsDatabase_Impl);
                    case 1:
                        return new InstantMetricDao_Impl(metricsDatabase_Impl);
                    default:
                        return new RequestInfoDao_Impl(metricsDatabase_Impl);
                }
            }
        });
    }

    @Override // com.motorola.metrics.database.MetricsDatabase
    public final RequestInfoDao A() {
        return (RequestInfoDao) this.n.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker e() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "metrics", "instant_metrics", "request_info");
    }

    @Override // androidx.room.RoomDatabase
    public final RoomOpenDelegateMarker f() {
        return new RoomOpenDelegate() { // from class: com.motorola.metrics.database.MetricsDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super("aeb12095d81c911d5959ccc4bb8121c7", 4, "5d8f4c954aaaca6a9e42be024f9b6451");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void a(SQLiteConnection sQLiteConnection) {
                l.A(sQLiteConnection, sQLiteConnection, "CREATE TABLE IF NOT EXISTS `metrics` (`tag` TEXT NOT NULL, `event` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `metricTimestamp` INTEGER NOT NULL, `metricTimezone` INTEGER NOT NULL, `metricsVersion` TEXT NOT NULL)", sQLiteConnection, "CREATE TABLE IF NOT EXISTS `instant_metrics` (`tag` TEXT NOT NULL, `event` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `metricTimestamp` INTEGER NOT NULL, `metricTimezone` INTEGER NOT NULL, `metricsVersion` TEXT NOT NULL)");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `request_info` (`requestTime` INTEGER NOT NULL, `requestType` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.a(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aeb12095d81c911d5959ccc4bb8121c7')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void b(SQLiteConnection sQLiteConnection) {
                l.A(sQLiteConnection, sQLiteConnection, "DROP TABLE IF EXISTS `metrics`", sQLiteConnection, "DROP TABLE IF EXISTS `instant_metrics`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `request_info`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void c(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void d(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                this.d.t(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void e(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void f(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                DBUtil.a(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final RoomOpenDelegate.ValidationResult g(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("tag", new TableInfo.Column("tag", "TEXT", true, 0, null, 1));
                linkedHashMap.put("event", new TableInfo.Column("event", "TEXT", true, 0, null, 1));
                linkedHashMap.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("metricTimestamp", new TableInfo.Column("metricTimestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("metricTimezone", new TableInfo.Column("metricTimezone", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("metricsVersion", new TableInfo.Column("metricsVersion", "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("metrics", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA = TableInfo.Companion.a(sQLiteConnection, "metrics");
                if (!tableInfo.equals(tableInfoA)) {
                    return new RoomOpenDelegate.ValidationResult("metrics(com.motorola.metrics.entity.MetricsEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoA, false);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("tag", new TableInfo.Column("tag", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("event", new TableInfo.Column("event", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap2.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("metricTimestamp", new TableInfo.Column("metricTimestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("metricTimezone", new TableInfo.Column("metricTimezone", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("metricsVersion", new TableInfo.Column("metricsVersion", "TEXT", true, 0, null, 1));
                TableInfo tableInfo2 = new TableInfo("instant_metrics", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA2 = TableInfo.Companion.a(sQLiteConnection, "instant_metrics");
                if (!tableInfo2.equals(tableInfoA2)) {
                    return new RoomOpenDelegate.ValidationResult("instant_metrics(com.motorola.metrics.entity.InstantMetricEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + tableInfoA2, false);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("requestTime", new TableInfo.Column("requestTime", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("requestType", new TableInfo.Column("requestType", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                TableInfo tableInfo3 = new TableInfo("request_info", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA3 = TableInfo.Companion.a(sQLiteConnection, "request_info");
                if (tableInfo3.equals(tableInfoA3)) {
                    return new RoomOpenDelegate.ValidationResult(null, true);
                }
                return new RoomOpenDelegate.ValidationResult("request_info(com.motorola.metrics.entity.RequestInfoEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfoA3, false);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    public final Set n() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final LinkedHashMap p() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ClassReference classReferenceA = Reflection.a(MetricsDao.class);
        EmptyList emptyList = EmptyList.f;
        linkedHashMap.put(classReferenceA, emptyList);
        linkedHashMap.put(Reflection.a(InstantMetricDao.class), emptyList);
        linkedHashMap.put(Reflection.a(RequestInfoDao.class), emptyList);
        return linkedHashMap;
    }

    @Override // com.motorola.metrics.database.MetricsDatabase
    public final InstantMetricDao y() {
        return (InstantMetricDao) this.m.getValue();
    }

    @Override // com.motorola.metrics.database.MetricsDatabase
    public final MetricsDao z() {
        return (MetricsDao) this.l.getValue();
    }
}
