package com.motorola.metrics.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.motorola.metrics.entity.InstantMetricEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H§@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H§@¢\u0006\u0002\u0010\nJ\u001c\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H§@¢\u0006\u0002\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/dao/InstantMetricDao;", "", "insertDataEntities", "", "", "instantMetricsEntities", "Lcom/motorola/metrics/entity/InstantMetricEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllData", "deleteRows", "", "rows", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface InstantMetricDao {
    @Delete
    @Nullable
    Object deleteRows(@NotNull List<InstantMetricEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query
    @Nullable
    Object getAllData(@NotNull Continuation<? super List<InstantMetricEntity>> continuation);

    @Query
    @Nullable
    Object getDataCount(@NotNull Continuation<? super Integer> continuation);

    @Insert
    @Nullable
    Object insertDataEntities(@NotNull List<InstantMetricEntity> list, @NotNull Continuation<? super List<Long>> continuation);
}
