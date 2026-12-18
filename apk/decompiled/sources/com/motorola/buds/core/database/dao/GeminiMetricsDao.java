package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\t¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/database/dao/GeminiMetricsDao;", "", "getMetrics", "Lcom/motorola/buds/core/database/entities/GeminiMetricsEntity;", "address", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMetrics", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdate", "", "entity", "(Lcom/motorola/buds/core/database/entities/GeminiMetricsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMetrics", "", "clearAll", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface GeminiMetricsDao {
    @Query
    @Nullable
    Object clearAll(@NotNull Continuation<? super Integer> continuation);

    @Query
    @Nullable
    Object deleteMetrics(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Query
    @Nullable
    Object getAllMetrics(@NotNull Continuation<? super List<GeminiMetricsEntity>> continuation);

    @Query
    @Nullable
    Object getMetrics(@NotNull String str, @NotNull Continuation<? super GeminiMetricsEntity> continuation);

    @Insert
    @Nullable
    Object insertOrUpdate(@NotNull GeminiMetricsEntity geminiMetricsEntity, @NotNull Continuation<? super Long> continuation);
}
