package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import defpackage.q1;
import defpackage.u4;
import defpackage.v2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/database/dao/GeminiMetricsDao_Impl;", "Lcom/motorola/buds/core/database/dao/GeminiMetricsDao;", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GeminiMetricsDao_Impl implements GeminiMetricsDao {
    public final RoomDatabase a;
    public final AnonymousClass1 b = new AnonymousClass1();

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.GeminiMetricsDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/GeminiMetricsDao_Impl$1", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/GeminiMetricsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 extends EntityInsertAdapter<GeminiMetricsEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            GeminiMetricsEntity geminiMetricsEntity = (GeminiMetricsEntity) obj;
            sQLiteStatement.getClass();
            geminiMetricsEntity.getClass();
            sQLiteStatement.q0(1, geminiMetricsEntity.getBrEdrAddress());
            sQLiteStatement.p(geminiMetricsEntity.getNcSuccessCnt(), 2);
            sQLiteStatement.p(geminiMetricsEntity.getNcFailCnt(), 3);
            sQLiteStatement.p(geminiMetricsEntity.getVbSuccessCnt(), 4);
            sQLiteStatement.p(geminiMetricsEntity.getVbFailCnt(), 5);
            sQLiteStatement.p(geminiMetricsEntity.getDcSuccessCnt(), 6);
            sQLiteStatement.p(geminiMetricsEntity.getDcFailCnt(), 7);
            sQLiteStatement.p(geminiMetricsEntity.getIeSuccessCnt(), 8);
            sQLiteStatement.p(geminiMetricsEntity.getIeFailCnt(), 9);
            sQLiteStatement.p(geminiMetricsEntity.getCtSuccessCnt(), 10);
            sQLiteStatement.p(geminiMetricsEntity.getCtFailCnt(), 11);
            sQLiteStatement.p(geminiMetricsEntity.getCrSuccessCnt(), 12);
            sQLiteStatement.p(geminiMetricsEntity.getCrFailCnt(), 13);
            sQLiteStatement.p(geminiMetricsEntity.getEqSuccessCnt(), 14);
            sQLiteStatement.p(geminiMetricsEntity.getEqFailCnt(), 15);
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT OR REPLACE INTO `gemini_metrics_table` (`br_edr_address`,`nc_success_cnt`,`nc_fail_cnt`,`vb_success_cnt`,`vb_fail_cnt`,`dc_success_cnt`,`dc_fail_cnt`,`ie_success_cnt`,`ie_fail_cnt`,`ct_success_cnt`,`ct_fail_cnt`,`cr_success_cnt`,`cr_fail_cnt`,`eq_success_cnt`,`eq_fail_cnt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/dao/GeminiMetricsDao_Impl$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public GeminiMetricsDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.motorola.buds.core.database.dao.GeminiMetricsDao
    public final Object clearAll(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new u4(19), false, true);
    }

    @Override // com.motorola.buds.core.database.dao.GeminiMetricsDao
    public final Object deleteMetrics(String str, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new v2(str, 9), false, true);
    }

    @Override // com.motorola.buds.core.database.dao.GeminiMetricsDao
    public final Object getAllMetrics(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new u4(20), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.GeminiMetricsDao
    public final Object getMetrics(String str, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new v2(str, 10), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.GeminiMetricsDao
    public final Object insertOrUpdate(GeminiMetricsEntity geminiMetricsEntity, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new q1(this, 17, geminiMetricsEntity), false, true);
    }
}
