package com.motorola.motobuds.iotsdk.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Upsert;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H'J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH'¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/iotsdk/database/IotDeviceDao;", "", "updateIotDeviceEntity", "", "entity", "Lcom/moto/smartconnect/iot/provider/bean/IotDevice;", "getAllIotDevices", "", "getIotDeviceWithAddress", "address", "", "delete", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface IotDeviceDao {
    @Query
    int delete(@NotNull String address);

    @Query
    @NotNull
    List<IotDevice> getAllIotDevices();

    @Query
    @Nullable
    IotDevice getIotDeviceWithAddress(@NotNull String address);

    @Upsert
    long updateIotDeviceEntity(@NotNull IotDevice entity);
}
