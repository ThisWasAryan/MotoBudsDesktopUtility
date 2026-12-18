package com.motorola.metrics.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.motorola.metrics.MetricsEntityConverter;
import com.motorola.metrics.entity.MetricsEntity;
import defpackage.d8;
import defpackage.g8;
import defpackage.q1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/dao/MetricsDao_Impl;", "Lcom/motorola/metrics/dao/MetricsDao;", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MetricsDao_Impl implements MetricsDao {
    public final RoomDatabase a;
    public final MetricsEntityConverter c = new MetricsEntityConverter();
    public final AnonymousClass1 b = new EntityInsertAdapter<MetricsEntity>() { // from class: com.motorola.metrics.dao.MetricsDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            MetricsEntity metricsEntity = (MetricsEntity) obj;
            sQLiteStatement.getClass();
            metricsEntity.getClass();
            sQLiteStatement.q0(1, metricsEntity.getTag());
            String strFromJSONObject = MetricsDao_Impl.this.c.fromJSONObject(metricsEntity.getEvent());
            if (strFromJSONObject == null) {
                sQLiteStatement.u(2);
            } else {
                sQLiteStatement.q0(2, strFromJSONObject);
            }
            sQLiteStatement.p(metricsEntity.getId(), 3);
            sQLiteStatement.p(metricsEntity.getTimestamp(), 4);
            sQLiteStatement.p(metricsEntity.getMetricTimestamp(), 5);
            sQLiteStatement.p(metricsEntity.getMetricTimezone(), 6);
            sQLiteStatement.q0(7, metricsEntity.getMetricsVersion());
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT OR ABORT INTO `metrics` (`tag`,`event`,`id`,`timestamp`,`metricTimestamp`,`metricTimezone`,`metricsVersion`) VALUES (?,?,nullif(?, 0),?,?,?,?)";
        }
    };
    public final AnonymousClass2 d = new AnonymousClass2();

    /* JADX INFO: renamed from: com.motorola.metrics.dao.MetricsDao_Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/metrics/dao/MetricsDao_Impl$2", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/metrics/entity/MetricsEntity;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass2 extends EntityDeleteOrUpdateAdapter<MetricsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            MetricsEntity metricsEntity = (MetricsEntity) obj;
            sQLiteStatement.getClass();
            metricsEntity.getClass();
            sQLiteStatement.p(metricsEntity.getId(), 1);
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "DELETE FROM `metrics` WHERE `id` = ?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/dao/MetricsDao_Impl$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.motorola.metrics.dao.MetricsDao_Impl$1] */
    public MetricsDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.motorola.metrics.dao.MetricsDao
    public final Object deleteRows(List list, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 23, list), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.metrics.dao.MetricsDao
    public final Object getAllData(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new d8(5, this), true, false);
    }

    @Override // com.motorola.metrics.dao.MetricsDao
    public final Object getDataCount(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new g8(18), true, false);
    }

    @Override // com.motorola.metrics.dao.MetricsDao
    public final Object insertMetrics(MetricsEntity metricsEntity, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new q1(this, 24, metricsEntity), false, true);
    }
}
