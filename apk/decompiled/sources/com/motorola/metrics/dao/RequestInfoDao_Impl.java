package com.motorola.metrics.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.motorola.metrics.entity.RequestInfoEntity;
import defpackage.q1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/dao/RequestInfoDao_Impl;", "Lcom/motorola/metrics/dao/RequestInfoDao;", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class RequestInfoDao_Impl implements RequestInfoDao {
    public final RoomDatabase a;
    public final AnonymousClass1 b = new AnonymousClass1();

    /* JADX INFO: renamed from: com.motorola.metrics.dao.RequestInfoDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/metrics/dao/RequestInfoDao_Impl$1", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/metrics/entity/RequestInfoEntity;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 extends EntityInsertAdapter<RequestInfoEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            RequestInfoEntity requestInfoEntity = (RequestInfoEntity) obj;
            sQLiteStatement.getClass();
            requestInfoEntity.getClass();
            sQLiteStatement.p(requestInfoEntity.getRequestTime(), 1);
            sQLiteStatement.q0(2, requestInfoEntity.getRequestType());
            sQLiteStatement.p(requestInfoEntity.getId(), 3);
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT OR ABORT INTO `request_info` (`requestTime`,`requestType`,`id`) VALUES (?,?,nullif(?, 0))";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/dao/RequestInfoDao_Impl$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public RequestInfoDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.motorola.metrics.dao.RequestInfoDao
    public final Object getRequestsOfType(final String str, final long j, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new Function1() { // from class: wb
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) throws Exception {
                String str2 = str;
                long j2 = j;
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT count(*) FROM request_info where requestType = ? and requestTime > ?");
                try {
                    sQLiteStatementS1.q0(1, str2);
                    sQLiteStatementS1.p(j2, 2);
                    return Long.valueOf(sQLiteStatementS1.J1() ? sQLiteStatementS1.getLong(0) : 0L);
                } finally {
                    sQLiteStatementS1.close();
                }
            }
        }, true, false);
    }

    @Override // com.motorola.metrics.dao.RequestInfoDao
    public final Object insertRequestInfo(RequestInfoEntity requestInfoEntity, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new q1(this, 28, requestInfoEntity), false, true);
    }
}
