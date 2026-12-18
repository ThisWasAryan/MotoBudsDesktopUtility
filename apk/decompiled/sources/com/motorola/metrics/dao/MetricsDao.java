package com.motorola.metrics.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.motorola.metrics.entity.MetricsEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH§@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/dao/MetricsDao;", "", "insertMetrics", "", "metricsEntity", "Lcom/motorola/metrics/entity/MetricsEntity;", "(Lcom/motorola/metrics/entity/MetricsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllData", "", "deleteRows", "", "rows", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface MetricsDao {
    @Delete
    @Nullable
    Object deleteRows(@NotNull List<MetricsEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query
    @Nullable
    Object getAllData(@NotNull Continuation<? super List<MetricsEntity>> continuation);

    @Query
    @Nullable
    Object getDataCount(@NotNull Continuation<? super Integer> continuation);

    @Insert
    @Nullable
    Object insertMetrics(@NotNull MetricsEntity metricsEntity, @NotNull Continuation<? super Long> continuation);
}
