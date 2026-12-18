package com.motorola.metrics.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.motorola.metrics.entity.RequestInfoEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/dao/RequestInfoDao;", "", "insertRequestInfo", "", "requestInfoEntity", "Lcom/motorola/metrics/entity/RequestInfoEntity;", "(Lcom/motorola/metrics/entity/RequestInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRequestsOfType", "requestType", "", "threshold", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface RequestInfoDao {
    @Query
    @Nullable
    Object getRequestsOfType(@NotNull String str, long j, @NotNull Continuation<? super Long> continuation);

    @Insert
    @Nullable
    Object insertRequestInfo(@NotNull RequestInfoEntity requestInfoEntity, @NotNull Continuation<? super Long> continuation);
}
