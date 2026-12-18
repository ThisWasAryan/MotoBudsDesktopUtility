package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import defpackage.k;
import defpackage.q1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/database/dao/AudioShareDao_Impl;", "Lcom/motorola/buds/core/database/dao/AudioShareDao;", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AudioShareDao_Impl implements AudioShareDao {
    public final RoomDatabase a;
    public final AnonymousClass1 b = new AnonymousClass1();

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.AudioShareDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/AudioShareDao_Impl$1", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/AudioShareScannedDeviceEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 extends EntityInsertAdapter<AudioShareScannedDeviceEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            AudioShareScannedDeviceEntity audioShareScannedDeviceEntity = (AudioShareScannedDeviceEntity) obj;
            sQLiteStatement.getClass();
            audioShareScannedDeviceEntity.getClass();
            sQLiteStatement.q0(1, audioShareScannedDeviceEntity.getMacAddress());
            sQLiteStatement.q0(2, audioShareScannedDeviceEntity.getName());
            sQLiteStatement.q0(3, audioShareScannedDeviceEntity.getModelId());
            sQLiteStatement.q0(4, audioShareScannedDeviceEntity.getColorId());
            sQLiteStatement.p(audioShareScannedDeviceEntity.getLastSeen(), 5);
            String broadcastId = audioShareScannedDeviceEntity.getBroadcastId();
            if (broadcastId == null) {
                sQLiteStatement.u(6);
            } else {
                sQLiteStatement.q0(6, broadcastId);
            }
            sQLiteStatement.p(audioShareScannedDeviceEntity.isEncrypted() ? 1L : 0L, 7);
            String sourceAddress = audioShareScannedDeviceEntity.getSourceAddress();
            if (sourceAddress == null) {
                sQLiteStatement.u(8);
            } else {
                sQLiteStatement.q0(8, sourceAddress);
            }
            String broadcastName = audioShareScannedDeviceEntity.getBroadcastName();
            if (broadcastName == null) {
                sQLiteStatement.u(9);
            } else {
                sQLiteStatement.q0(9, broadcastName);
            }
            byte[] broadcastCode = audioShareScannedDeviceEntity.getBroadcastCode();
            if (broadcastCode == null) {
                sQLiteStatement.u(10);
            } else {
                sQLiteStatement.s1(broadcastCode);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT OR REPLACE INTO `audio_share_scanned_device_table` (`mac_address`,`name`,`model_id`,`color_id`,`last_seen`,`broadcast_id`,`is_encrypted`,`source_address`,`broadcast_name`,`broadcast_code`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/dao/AudioShareDao_Impl$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AudioShareDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.motorola.buds.core.database.dao.AudioShareDao
    public final Object clearAll(Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new k(11), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.AudioShareDao
    public final Flow getRecentDevices() {
        k kVar = new k(10);
        return FlowUtil.a(this.a, false, new String[]{"audio_share_scanned_device_table"}, kVar);
    }

    @Override // com.motorola.buds.core.database.dao.AudioShareDao
    public final Object insertDevice(AudioShareScannedDeviceEntity audioShareScannedDeviceEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 1, audioShareScannedDeviceEntity), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.AudioShareDao
    public final Object insertDevices(List list, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 0, list), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.AudioShareDao
    public final Object pruneOldDevices(Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new k(9), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }
}
