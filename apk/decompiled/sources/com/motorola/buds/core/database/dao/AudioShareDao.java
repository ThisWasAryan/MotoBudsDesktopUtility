package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/database/dao/AudioShareDao;", "", "getRecentDevices", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/motorola/buds/core/database/entities/AudioShareScannedDeviceEntity;", "insertDevice", "", "device", "(Lcom/motorola/buds/core/database/entities/AudioShareScannedDeviceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDevices", "devices", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pruneOldDevices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface AudioShareDao {
    @Query
    @Nullable
    Object clearAll(@NotNull Continuation<? super Unit> continuation);

    @Query
    @NotNull
    Flow<List<AudioShareScannedDeviceEntity>> getRecentDevices();

    @Insert
    @Nullable
    Object insertDevice(@NotNull AudioShareScannedDeviceEntity audioShareScannedDeviceEntity, @NotNull Continuation<? super Unit> continuation);

    @Insert
    @Nullable
    Object insertDevices(@NotNull List<AudioShareScannedDeviceEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query
    @Nullable
    Object pruneOldDevices(@NotNull Continuation<? super Unit> continuation);
}
