package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.EntityUpsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import defpackage.j1;
import defpackage.k;
import defpackage.q1;
import defpackage.t2;
import defpackage.u2;
import defpackage.v2;
import defpackage.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/database/dao/BudsDAO_Impl;", "Lcom/motorola/buds/core/database/dao/BudsDAO;", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDAO_Impl extends BudsDAO {
    public final RoomDatabase a;
    public final AnonymousClass1 b = new AnonymousClass1();
    public final AnonymousClass2 c = new AnonymousClass2();
    public final EntityUpsertAdapter d = new EntityUpsertAdapter(new AnonymousClass3(), new AnonymousClass4());
    public final EntityUpsertAdapter e = new EntityUpsertAdapter(new AnonymousClass5(), new AnonymousClass6());
    public final EntityUpsertAdapter f = new EntityUpsertAdapter(new AnonymousClass7(), new AnonymousClass8());
    public final EntityUpsertAdapter g = new EntityUpsertAdapter(new AnonymousClass9(), new AnonymousClass10());
    public final EntityUpsertAdapter h = new EntityUpsertAdapter(new AnonymousClass11(), new AnonymousClass12());

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$1", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/ScanBudsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 extends EntityDeleteOrUpdateAdapter<ScanBudsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) obj;
            sQLiteStatement.getClass();
            scanBudsEntity.getClass();
            sQLiteStatement.q0(1, scanBudsEntity.getAdvertisementAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "DELETE FROM `scan_buds_table` WHERE `advertisement_address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$10", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/FirmwareEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass10 extends EntityDeleteOrUpdateAdapter<FirmwareEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            FirmwareEntity firmwareEntity = (FirmwareEntity) obj;
            sQLiteStatement.getClass();
            firmwareEntity.getClass();
            sQLiteStatement.q0(1, firmwareEntity.getAddress());
            sQLiteStatement.q0(2, firmwareEntity.getModelId());
            sQLiteStatement.q0(3, firmwareEntity.getColorId());
            sQLiteStatement.p(firmwareEntity.getCurrentVersion(), 4);
            sQLiteStatement.q0(5, firmwareEntity.getCurrentVersionCode());
            sQLiteStatement.p(firmwareEntity.getNewVersion(), 6);
            sQLiteStatement.q0(7, firmwareEntity.getNewVersionCode());
            sQLiteStatement.p(firmwareEntity.getLastUpdated(), 8);
            sQLiteStatement.p(firmwareEntity.getLastChecked(), 9);
            sQLiteStatement.p(firmwareEntity.getForceOTA() ? 1L : 0L, 10);
            sQLiteStatement.q0(11, firmwareEntity.getAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `firmware_table` SET `address` = ?,`model_id` = ?,`color_id` = ?,`current_version` = ?,`current_version_code` = ?,`new_version` = ?,`new_version_code` = ?,`last_update_timestamp` = ?,`last_check_timestamp` = ?,`force_ota` = ? WHERE `address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$11", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/BudsUsageEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass11 extends EntityInsertAdapter<BudsUsageEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsUsageEntity budsUsageEntity = (BudsUsageEntity) obj;
            sQLiteStatement.getClass();
            budsUsageEntity.getClass();
            sQLiteStatement.q0(1, budsUsageEntity.getBrEdrAddress());
            sQLiteStatement.p(budsUsageEntity.getConnectedAt(), 2);
            sQLiteStatement.p(budsUsageEntity.getId(), 3);
            sQLiteStatement.p(budsUsageEntity.getDisconnectedAt(), 4);
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `buds_usage_table` (`br_edr_address`,`connected_at`,`id`,`disconnected_at`) VALUES (?,?,nullif(?, 0),?)";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$12", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/BudsUsageEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass12 extends EntityDeleteOrUpdateAdapter<BudsUsageEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsUsageEntity budsUsageEntity = (BudsUsageEntity) obj;
            sQLiteStatement.getClass();
            budsUsageEntity.getClass();
            sQLiteStatement.q0(1, budsUsageEntity.getBrEdrAddress());
            sQLiteStatement.p(budsUsageEntity.getConnectedAt(), 2);
            sQLiteStatement.p(budsUsageEntity.getId(), 3);
            sQLiteStatement.p(budsUsageEntity.getDisconnectedAt(), 4);
            sQLiteStatement.p(budsUsageEntity.getId(), 5);
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `buds_usage_table` SET `br_edr_address` = ?,`connected_at` = ?,`id` = ?,`disconnected_at` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$2", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/BudsMetricsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass2 extends EntityDeleteOrUpdateAdapter<BudsMetricsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) obj;
            sQLiteStatement.getClass();
            budsMetricsEntity.getClass();
            sQLiteStatement.q0(1, budsMetricsEntity.getBrEdrAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "DELETE FROM `buds_metrics_table` WHERE `br_edr_address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$3", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/ScanBudsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass3 extends EntityInsertAdapter<ScanBudsEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) obj;
            sQLiteStatement.getClass();
            scanBudsEntity.getClass();
            sQLiteStatement.q0(1, scanBudsEntity.getAdvertisementAddress());
            sQLiteStatement.q0(2, scanBudsEntity.getDeviceName());
            sQLiteStatement.q0(3, scanBudsEntity.getModelId());
            sQLiteStatement.q0(4, scanBudsEntity.getColourCode());
            sQLiteStatement.q0(5, scanBudsEntity.getCapability());
            sQLiteStatement.q0(6, scanBudsEntity.getPublicAddress());
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `scan_buds_table` (`advertisement_address`,`device_name`,`model_id`,`colour_code`,`capability`,`br_edr_address`) VALUES (?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$4", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/ScanBudsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass4 extends EntityDeleteOrUpdateAdapter<ScanBudsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) obj;
            sQLiteStatement.getClass();
            scanBudsEntity.getClass();
            sQLiteStatement.q0(1, scanBudsEntity.getAdvertisementAddress());
            sQLiteStatement.q0(2, scanBudsEntity.getDeviceName());
            sQLiteStatement.q0(3, scanBudsEntity.getModelId());
            sQLiteStatement.q0(4, scanBudsEntity.getColourCode());
            sQLiteStatement.q0(5, scanBudsEntity.getCapability());
            sQLiteStatement.q0(6, scanBudsEntity.getPublicAddress());
            sQLiteStatement.q0(7, scanBudsEntity.getAdvertisementAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `scan_buds_table` SET `advertisement_address` = ?,`device_name` = ?,`model_id` = ?,`colour_code` = ?,`capability` = ?,`br_edr_address` = ? WHERE `advertisement_address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$5", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/BudsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass5 extends EntityInsertAdapter<BudsEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsEntity budsEntity = (BudsEntity) obj;
            sQLiteStatement.getClass();
            budsEntity.getClass();
            sQLiteStatement.q0(1, budsEntity.getBrEdrAddress());
            sQLiteStatement.q0(2, budsEntity.getBleAddress());
            sQLiteStatement.p(budsEntity.getPrimaryBud(), 3);
            sQLiteStatement.q0(4, budsEntity.getModelId());
            sQLiteStatement.q0(5, budsEntity.getPersonalizedName());
            sQLiteStatement.p(budsEntity.getAdaptionStatus(), 6);
            sQLiteStatement.p(budsEntity.getAdaptionSchemeStatus(), 7);
            sQLiteStatement.p(budsEntity.getAncMode(), 8);
            sQLiteStatement.p(budsEntity.getAncType(), 9);
            sQLiteStatement.q0(10, budsEntity.getHardwareInfo());
            sQLiteStatement.q0(11, budsEntity.getBatteryInfo());
            sQLiteStatement.q0(12, budsEntity.getEqualiserConfig());
            sQLiteStatement.q0(13, budsEntity.getEqualiserCustom());
            sQLiteStatement.p(budsEntity.getInEarConfig(), 14);
            sQLiteStatement.p(budsEntity.getHiRes(), 15);
            sQLiteStatement.p(budsEntity.getGamingMode(), 16);
            sQLiteStatement.p(budsEntity.getLeAudio(), 17);
            sQLiteStatement.p(budsEntity.getDualConnection(), 18);
            sQLiteStatement.p(budsEntity.getVolumeBoost(), 19);
            sQLiteStatement.q0(20, budsEntity.getColourCode());
            sQLiteStatement.p(budsEntity.getCrystalTalkConfig(), 21);
            sQLiteStatement.p(budsEntity.getAutoVolume(), 22);
            sQLiteStatement.p(budsEntity.getBassEnhancement(), 23);
            sQLiteStatement.p(budsEntity.getCaseRecording(), 24);
            sQLiteStatement.p(budsEntity.getSideToSide(), 25);
            sQLiteStatement.p(budsEntity.getUpAndDown(), 26);
            sQLiteStatement.p(budsEntity.getSideToSideToggle() ? 1L : 0L, 27);
            sQLiteStatement.p(budsEntity.getUpAndDownToggle() ? 1L : 0L, 28);
            sQLiteStatement.p(budsEntity.getChannelId(), 29);
            sQLiteStatement.q0(30, budsEntity.getFirmwareVersion());
            sQLiteStatement.q0(31, budsEntity.getBudsSerial());
            sQLiteStatement.p(budsEntity.getAudioSharing(), 32);
            sQLiteStatement.p(budsEntity.getLiveTranslation(), 33);
            sQLiteStatement.p(budsEntity.getSoundRecognition(), 34);
            sQLiteStatement.q0(35, budsEntity.getDeviceUuid());
            sQLiteStatement.p(budsEntity.getSetCmp(), 36);
            sQLiteStatement.p(budsEntity.getConvAware(), 37);
            sQLiteStatement.p(budsEntity.getBoostVoice(), 38);
            sQLiteStatement.p(budsEntity.getMaxVolProt(), 39);
            sQLiteStatement.p(budsEntity.getLeakComp(), 40);
            sQLiteStatement.p(budsEntity.getOnbStep(), 41);
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `buds_table` (`br_edr_address`,`ble_address`,`primary_bud`,`model_id`,`personalized_name`,`adaptation_status`,`adaptation_scheme_status`,`anc_mode`,`anc_type`,`hardware_info`,`battery_info`,`equaliser_config`,`equaliser_custom`,`in_ear_config`,`hi_res`,`gaming_mode`,`le_audio`,`dual_connection`,`volume_boost`,`colour_code`,`crystal_talk_config`,`auto_volume`,`bass_enhancement`,`case_recording`,`side_to_Side`,`up_and_down`,`side_to_side_toggle`,`up_and_down_toggle`,`channel_id`,`firmware_version`,`buds_serial`,`audio_sharing`,`live_translation`,`sound_recognition`,`device_uuid`,`set_cmp`,`conv_aware`,`boost_voice`,`max_vol_prot`,`leak_comp`,`onb_step`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$6", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/BudsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass6 extends EntityDeleteOrUpdateAdapter<BudsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsEntity budsEntity = (BudsEntity) obj;
            sQLiteStatement.getClass();
            budsEntity.getClass();
            sQLiteStatement.q0(1, budsEntity.getBrEdrAddress());
            sQLiteStatement.q0(2, budsEntity.getBleAddress());
            sQLiteStatement.p(budsEntity.getPrimaryBud(), 3);
            sQLiteStatement.q0(4, budsEntity.getModelId());
            sQLiteStatement.q0(5, budsEntity.getPersonalizedName());
            sQLiteStatement.p(budsEntity.getAdaptionStatus(), 6);
            sQLiteStatement.p(budsEntity.getAdaptionSchemeStatus(), 7);
            sQLiteStatement.p(budsEntity.getAncMode(), 8);
            sQLiteStatement.p(budsEntity.getAncType(), 9);
            sQLiteStatement.q0(10, budsEntity.getHardwareInfo());
            sQLiteStatement.q0(11, budsEntity.getBatteryInfo());
            sQLiteStatement.q0(12, budsEntity.getEqualiserConfig());
            sQLiteStatement.q0(13, budsEntity.getEqualiserCustom());
            sQLiteStatement.p(budsEntity.getInEarConfig(), 14);
            sQLiteStatement.p(budsEntity.getHiRes(), 15);
            sQLiteStatement.p(budsEntity.getGamingMode(), 16);
            sQLiteStatement.p(budsEntity.getLeAudio(), 17);
            sQLiteStatement.p(budsEntity.getDualConnection(), 18);
            sQLiteStatement.p(budsEntity.getVolumeBoost(), 19);
            sQLiteStatement.q0(20, budsEntity.getColourCode());
            sQLiteStatement.p(budsEntity.getCrystalTalkConfig(), 21);
            sQLiteStatement.p(budsEntity.getAutoVolume(), 22);
            sQLiteStatement.p(budsEntity.getBassEnhancement(), 23);
            sQLiteStatement.p(budsEntity.getCaseRecording(), 24);
            sQLiteStatement.p(budsEntity.getSideToSide(), 25);
            sQLiteStatement.p(budsEntity.getUpAndDown(), 26);
            sQLiteStatement.p(budsEntity.getSideToSideToggle() ? 1L : 0L, 27);
            sQLiteStatement.p(budsEntity.getUpAndDownToggle() ? 1L : 0L, 28);
            sQLiteStatement.p(budsEntity.getChannelId(), 29);
            sQLiteStatement.q0(30, budsEntity.getFirmwareVersion());
            sQLiteStatement.q0(31, budsEntity.getBudsSerial());
            sQLiteStatement.p(budsEntity.getAudioSharing(), 32);
            sQLiteStatement.p(budsEntity.getLiveTranslation(), 33);
            sQLiteStatement.p(budsEntity.getSoundRecognition(), 34);
            sQLiteStatement.q0(35, budsEntity.getDeviceUuid());
            sQLiteStatement.p(budsEntity.getSetCmp(), 36);
            sQLiteStatement.p(budsEntity.getConvAware(), 37);
            sQLiteStatement.p(budsEntity.getBoostVoice(), 38);
            sQLiteStatement.p(budsEntity.getMaxVolProt(), 39);
            sQLiteStatement.p(budsEntity.getLeakComp(), 40);
            sQLiteStatement.p(budsEntity.getOnbStep(), 41);
            sQLiteStatement.q0(42, budsEntity.getBrEdrAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `buds_table` SET `br_edr_address` = ?,`ble_address` = ?,`primary_bud` = ?,`model_id` = ?,`personalized_name` = ?,`adaptation_status` = ?,`adaptation_scheme_status` = ?,`anc_mode` = ?,`anc_type` = ?,`hardware_info` = ?,`battery_info` = ?,`equaliser_config` = ?,`equaliser_custom` = ?,`in_ear_config` = ?,`hi_res` = ?,`gaming_mode` = ?,`le_audio` = ?,`dual_connection` = ?,`volume_boost` = ?,`colour_code` = ?,`crystal_talk_config` = ?,`auto_volume` = ?,`bass_enhancement` = ?,`case_recording` = ?,`side_to_Side` = ?,`up_and_down` = ?,`side_to_side_toggle` = ?,`up_and_down_toggle` = ?,`channel_id` = ?,`firmware_version` = ?,`buds_serial` = ?,`audio_sharing` = ?,`live_translation` = ?,`sound_recognition` = ?,`device_uuid` = ?,`set_cmp` = ?,`conv_aware` = ?,`boost_voice` = ?,`max_vol_prot` = ?,`leak_comp` = ?,`onb_step` = ? WHERE `br_edr_address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$7", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/BudsMetricsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass7 extends EntityInsertAdapter<BudsMetricsEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) obj;
            sQLiteStatement.getClass();
            budsMetricsEntity.getClass();
            sQLiteStatement.q0(1, budsMetricsEntity.getBrEdrAddress());
            sQLiteStatement.p(budsMetricsEntity.getLeftDoubleTapAction(), 2);
            sQLiteStatement.p(budsMetricsEntity.getRightDoubleTapAction(), 3);
            sQLiteStatement.p(budsMetricsEntity.getLeftTripleTapAction(), 4);
            sQLiteStatement.p(budsMetricsEntity.getRightTripleTapAction(), 5);
            sQLiteStatement.p(budsMetricsEntity.getLeftLongTapAction(), 6);
            sQLiteStatement.p(budsMetricsEntity.getRightLongTapAction(), 7);
            sQLiteStatement.p(budsMetricsEntity.getFitTest(), 8);
            sQLiteStatement.p(budsMetricsEntity.getRing(), 9);
            sQLiteStatement.p(budsMetricsEntity.getTutorial(), 10);
            sQLiteStatement.p(budsMetricsEntity.getHomeWgtUses(), 11);
            sQLiteStatement.p(budsMetricsEntity.getCliWgtUses(), 12);
            Integer spatialAudio = budsMetricsEntity.getSpatialAudio();
            if (spatialAudio == null) {
                sQLiteStatement.u(13);
            } else {
                sQLiteStatement.p(spatialAudio.intValue(), 13);
            }
            Integer spatialAudioSupport = budsMetricsEntity.getSpatialAudioSupport();
            if (spatialAudioSupport == null) {
                sQLiteStatement.u(14);
            } else {
                sQLiteStatement.p(spatialAudioSupport.intValue(), 14);
            }
            Integer leAudioSupport = budsMetricsEntity.getLeAudioSupport();
            if (leAudioSupport == null) {
                sQLiteStatement.u(15);
            } else {
                sQLiteStatement.p(leAudioSupport.intValue(), 15);
            }
            Integer crystalTalk = budsMetricsEntity.getCrystalTalk();
            if (crystalTalk == null) {
                sQLiteStatement.u(16);
            } else {
                sQLiteStatement.p(crystalTalk.intValue(), 16);
            }
            Integer crystalTalkSup = budsMetricsEntity.getCrystalTalkSup();
            if (crystalTalkSup == null) {
                sQLiteStatement.u(17);
            } else {
                sQLiteStatement.p(crystalTalkSup.intValue(), 17);
            }
            sQLiteStatement.p(budsMetricsEntity.getLeftSingleTapAction(), 18);
            sQLiteStatement.p(budsMetricsEntity.getRightSingleTapAction(), 19);
            sQLiteStatement.p(budsMetricsEntity.getLeftDoubleTapCount(), 20);
            sQLiteStatement.p(budsMetricsEntity.getRightDoubleTapCount(), 21);
            sQLiteStatement.p(budsMetricsEntity.getLeftTripleTapCount(), 22);
            sQLiteStatement.p(budsMetricsEntity.getRightTripleTapCount(), 23);
            sQLiteStatement.p(budsMetricsEntity.getLeftLongTapCount(), 24);
            sQLiteStatement.p(budsMetricsEntity.getRightLongTapCount(), 25);
            sQLiteStatement.p(budsMetricsEntity.getLeftSingleTapCount(), 26);
            sQLiteStatement.p(budsMetricsEntity.getRightSingleTapCount(), 27);
            sQLiteStatement.p(budsMetricsEntity.getCaseRecordingCount(), 28);
            sQLiteStatement.p(budsMetricsEntity.getDualConnectionUsage(), 29);
            sQLiteStatement.p(budsMetricsEntity.getConnectedDeviceType(), 30);
            sQLiteStatement.p(budsMetricsEntity.getFmdDeeplinkCount(), 31);
            sQLiteStatement.p(budsMetricsEntity.getInAppPairing(), 32);
            sQLiteStatement.p(budsMetricsEntity.getOboePairingCount(), 33);
            sQLiteStatement.p(budsMetricsEntity.getNodGestureCount(), 34);
            sQLiteStatement.p(budsMetricsEntity.getShakeGestureCount(), 35);
            sQLiteStatement.p(budsMetricsEntity.getMusicPlayLeft(), 36);
            sQLiteStatement.p(budsMetricsEntity.getMusicPlayRight(), 37);
            sQLiteStatement.p(budsMetricsEntity.getCallPlayLeft(), 38);
            sQLiteStatement.p(budsMetricsEntity.getCallPlayRight(), 39);
            sQLiteStatement.p(budsMetricsEntity.getChannelId(), 40);
            sQLiteStatement.p(budsMetricsEntity.getSideToSideToggle() ? 1L : 0L, 41);
            sQLiteStatement.p(budsMetricsEntity.getUpAndDownToggle() ? 1L : 0L, 42);
            sQLiteStatement.p(budsMetricsEntity.getAudioSharingHostCount(), 43);
            sQLiteStatement.p(budsMetricsEntity.getAudioSharingJoinCount(), 44);
            sQLiteStatement.p(budsMetricsEntity.getLiveTranslation(), 45);
            sQLiteStatement.p(budsMetricsEntity.getSoundRecognition(), 46);
            sQLiteStatement.p(budsMetricsEntity.getAmbientSnd(), 47);
            sQLiteStatement.p(budsMetricsEntity.getSessCnt(), 48);
            sQLiteStatement.p(budsMetricsEntity.getSessDur(), 49);
            sQLiteStatement.q0(50, budsMetricsEntity.getScrnView());
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `buds_metrics_table` (`br_edr_address`,`left_dbl_tap`,`right_dbl_tap`,`left_trp_tap`,`right_trp_tap`,`left_long_tap`,`right_long_tap`,`fit`,`ring`,`tut`,`home_wgt_uses`,`cli_wgt_uses`,`spa_aud`,`spa_aud_sup`,`le_audio_sup`,`crystal_talk`,`crystal_talk_sup`,`left_sl_tap`,`right_sl_tap`,`left_dbl_cnt`,`right_dbl_cnt`,`left_trp_cnt`,`right_trp_cnt`,`left_long_cnt`,`right_long_cnt`,`left_sl_cnt`,`right_sl_cnt`,`cs_rec_cnt`,`dual_cn_usage`,`cn_dev_type`,`fmd_dp_cnt`,`in_app_pair`,`pair_count`,`nod_ges_cnt`,`shake_ges_cnt`,`music_play_left`,`music_play_right`,`call_play_left`,`call_play_right`,`channel_id`,`side_to_side_toggle`,`up_and_down_toggle`,`audio_shr_host_cnt`,`audio_shr_join_cnt`,`live_translation`,`sound_recognition`,`ambient_snd`,`sess_cnt`,`sess_dur`,`scrn_view`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$8", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Lcom/motorola/buds/core/database/entities/BudsMetricsEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass8 extends EntityDeleteOrUpdateAdapter<BudsMetricsEntity> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) obj;
            sQLiteStatement.getClass();
            budsMetricsEntity.getClass();
            sQLiteStatement.q0(1, budsMetricsEntity.getBrEdrAddress());
            sQLiteStatement.p(budsMetricsEntity.getLeftDoubleTapAction(), 2);
            sQLiteStatement.p(budsMetricsEntity.getRightDoubleTapAction(), 3);
            sQLiteStatement.p(budsMetricsEntity.getLeftTripleTapAction(), 4);
            sQLiteStatement.p(budsMetricsEntity.getRightTripleTapAction(), 5);
            sQLiteStatement.p(budsMetricsEntity.getLeftLongTapAction(), 6);
            sQLiteStatement.p(budsMetricsEntity.getRightLongTapAction(), 7);
            sQLiteStatement.p(budsMetricsEntity.getFitTest(), 8);
            sQLiteStatement.p(budsMetricsEntity.getRing(), 9);
            sQLiteStatement.p(budsMetricsEntity.getTutorial(), 10);
            sQLiteStatement.p(budsMetricsEntity.getHomeWgtUses(), 11);
            sQLiteStatement.p(budsMetricsEntity.getCliWgtUses(), 12);
            Integer spatialAudio = budsMetricsEntity.getSpatialAudio();
            if (spatialAudio == null) {
                sQLiteStatement.u(13);
            } else {
                sQLiteStatement.p(spatialAudio.intValue(), 13);
            }
            Integer spatialAudioSupport = budsMetricsEntity.getSpatialAudioSupport();
            if (spatialAudioSupport == null) {
                sQLiteStatement.u(14);
            } else {
                sQLiteStatement.p(spatialAudioSupport.intValue(), 14);
            }
            Integer leAudioSupport = budsMetricsEntity.getLeAudioSupport();
            if (leAudioSupport == null) {
                sQLiteStatement.u(15);
            } else {
                sQLiteStatement.p(leAudioSupport.intValue(), 15);
            }
            Integer crystalTalk = budsMetricsEntity.getCrystalTalk();
            if (crystalTalk == null) {
                sQLiteStatement.u(16);
            } else {
                sQLiteStatement.p(crystalTalk.intValue(), 16);
            }
            Integer crystalTalkSup = budsMetricsEntity.getCrystalTalkSup();
            if (crystalTalkSup == null) {
                sQLiteStatement.u(17);
            } else {
                sQLiteStatement.p(crystalTalkSup.intValue(), 17);
            }
            sQLiteStatement.p(budsMetricsEntity.getLeftSingleTapAction(), 18);
            sQLiteStatement.p(budsMetricsEntity.getRightSingleTapAction(), 19);
            sQLiteStatement.p(budsMetricsEntity.getLeftDoubleTapCount(), 20);
            sQLiteStatement.p(budsMetricsEntity.getRightDoubleTapCount(), 21);
            sQLiteStatement.p(budsMetricsEntity.getLeftTripleTapCount(), 22);
            sQLiteStatement.p(budsMetricsEntity.getRightTripleTapCount(), 23);
            sQLiteStatement.p(budsMetricsEntity.getLeftLongTapCount(), 24);
            sQLiteStatement.p(budsMetricsEntity.getRightLongTapCount(), 25);
            sQLiteStatement.p(budsMetricsEntity.getLeftSingleTapCount(), 26);
            sQLiteStatement.p(budsMetricsEntity.getRightSingleTapCount(), 27);
            sQLiteStatement.p(budsMetricsEntity.getCaseRecordingCount(), 28);
            sQLiteStatement.p(budsMetricsEntity.getDualConnectionUsage(), 29);
            sQLiteStatement.p(budsMetricsEntity.getConnectedDeviceType(), 30);
            sQLiteStatement.p(budsMetricsEntity.getFmdDeeplinkCount(), 31);
            sQLiteStatement.p(budsMetricsEntity.getInAppPairing(), 32);
            sQLiteStatement.p(budsMetricsEntity.getOboePairingCount(), 33);
            sQLiteStatement.p(budsMetricsEntity.getNodGestureCount(), 34);
            sQLiteStatement.p(budsMetricsEntity.getShakeGestureCount(), 35);
            sQLiteStatement.p(budsMetricsEntity.getMusicPlayLeft(), 36);
            sQLiteStatement.p(budsMetricsEntity.getMusicPlayRight(), 37);
            sQLiteStatement.p(budsMetricsEntity.getCallPlayLeft(), 38);
            sQLiteStatement.p(budsMetricsEntity.getCallPlayRight(), 39);
            sQLiteStatement.p(budsMetricsEntity.getChannelId(), 40);
            sQLiteStatement.p(budsMetricsEntity.getSideToSideToggle() ? 1L : 0L, 41);
            sQLiteStatement.p(budsMetricsEntity.getUpAndDownToggle() ? 1L : 0L, 42);
            sQLiteStatement.p(budsMetricsEntity.getAudioSharingHostCount(), 43);
            sQLiteStatement.p(budsMetricsEntity.getAudioSharingJoinCount(), 44);
            sQLiteStatement.p(budsMetricsEntity.getLiveTranslation(), 45);
            sQLiteStatement.p(budsMetricsEntity.getSoundRecognition(), 46);
            sQLiteStatement.p(budsMetricsEntity.getAmbientSnd(), 47);
            sQLiteStatement.p(budsMetricsEntity.getSessCnt(), 48);
            sQLiteStatement.p(budsMetricsEntity.getSessDur(), 49);
            sQLiteStatement.q0(50, budsMetricsEntity.getScrnView());
            sQLiteStatement.q0(51, budsMetricsEntity.getBrEdrAddress());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `buds_metrics_table` SET `br_edr_address` = ?,`left_dbl_tap` = ?,`right_dbl_tap` = ?,`left_trp_tap` = ?,`right_trp_tap` = ?,`left_long_tap` = ?,`right_long_tap` = ?,`fit` = ?,`ring` = ?,`tut` = ?,`home_wgt_uses` = ?,`cli_wgt_uses` = ?,`spa_aud` = ?,`spa_aud_sup` = ?,`le_audio_sup` = ?,`crystal_talk` = ?,`crystal_talk_sup` = ?,`left_sl_tap` = ?,`right_sl_tap` = ?,`left_dbl_cnt` = ?,`right_dbl_cnt` = ?,`left_trp_cnt` = ?,`right_trp_cnt` = ?,`left_long_cnt` = ?,`right_long_cnt` = ?,`left_sl_cnt` = ?,`right_sl_cnt` = ?,`cs_rec_cnt` = ?,`dual_cn_usage` = ?,`cn_dev_type` = ?,`fmd_dp_cnt` = ?,`in_app_pair` = ?,`pair_count` = ?,`nod_ges_cnt` = ?,`shake_ges_cnt` = ?,`music_play_left` = ?,`music_play_right` = ?,`call_play_left` = ?,`call_play_right` = ?,`channel_id` = ?,`side_to_side_toggle` = ?,`up_and_down_toggle` = ?,`audio_shr_host_cnt` = ?,`audio_shr_join_cnt` = ?,`live_translation` = ?,`sound_recognition` = ?,`ambient_snd` = ?,`sess_cnt` = ?,`sess_dur` = ?,`scrn_view` = ? WHERE `br_edr_address` = ?";
        }
    }

    /* JADX INFO: renamed from: com.motorola.buds.core.database.dao.BudsDAO_Impl$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/motorola/buds/core/database/dao/BudsDAO_Impl$9", "Landroidx/room/EntityInsertAdapter;", "Lcom/motorola/buds/core/database/entities/FirmwareEntity;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass9 extends EntityInsertAdapter<FirmwareEntity> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            FirmwareEntity firmwareEntity = (FirmwareEntity) obj;
            sQLiteStatement.getClass();
            firmwareEntity.getClass();
            sQLiteStatement.q0(1, firmwareEntity.getAddress());
            sQLiteStatement.q0(2, firmwareEntity.getModelId());
            sQLiteStatement.q0(3, firmwareEntity.getColorId());
            sQLiteStatement.p(firmwareEntity.getCurrentVersion(), 4);
            sQLiteStatement.q0(5, firmwareEntity.getCurrentVersionCode());
            sQLiteStatement.p(firmwareEntity.getNewVersion(), 6);
            sQLiteStatement.q0(7, firmwareEntity.getNewVersionCode());
            sQLiteStatement.p(firmwareEntity.getLastUpdated(), 8);
            sQLiteStatement.p(firmwareEntity.getLastChecked(), 9);
            sQLiteStatement.p(firmwareEntity.getForceOTA() ? 1L : 0L, 10);
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `firmware_table` (`address`,`model_id`,`color_id`,`current_version`,`current_version_code`,`new_version`,`new_version_code`,`last_update_timestamp`,`last_check_timestamp`,`force_ota`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/dao/BudsDAO_Impl$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public BudsDAO_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object A(BudsUsageEntity budsUsageEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 6, budsUsageEntity), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object B(FirmwareEntity firmwareEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 5, firmwareEntity), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object C(ScanBudsEntity scanBudsEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new u2(this, scanBudsEntity, 1), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object b(Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new k(14), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object c(String str, ContinuationImpl continuationImpl) {
        Object objD = DBUtil.d(this.a, continuationImpl, new v2(str, 7), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object d(BudsMetricsEntity budsMetricsEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new t2(this, budsMetricsEntity, 0), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object e(String str, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new v2(str, 1), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object f(ScanBudsEntity scanBudsEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new u2(this, scanBudsEntity, 0), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object g(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new k(15), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final FlowUtil$createFlow$$inlined$map$1 h() {
        k kVar = new k(17);
        return FlowUtil.a(this.a, false, new String[]{"buds_table"}, kVar);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object i(Continuation continuation) {
        return DBUtil.d(this.a, continuation, new k(18), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object j(ContinuationImpl continuationImpl) {
        return DBUtil.d(this.a, continuationImpl, new k(19), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final FlowUtil$createFlow$$inlined$map$1 k() {
        k kVar = new k(16);
        return FlowUtil.a(this.a, false, new String[]{"scan_buds_table"}, kVar);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object l(String str, Continuation continuation) {
        return DBUtil.d(this.a, continuation, new v2(str, 2), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final FlowUtil$createFlow$$inlined$map$1 m(String str) {
        str.getClass();
        v2 v2Var = new v2(str, 4);
        return FlowUtil.a(this.a, false, new String[]{"buds_table"}, v2Var);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object n(String str, SuspendLambda suspendLambda) {
        return DBUtil.d(this.a, suspendLambda, new v2(str, 3), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object o(String str, ContinuationImpl continuationImpl) {
        return DBUtil.d(this.a, continuationImpl, new v2(str, 6), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object p(String str, ContinuationImpl continuationImpl) {
        return DBUtil.d(this.a, continuationImpl, new v2(str, 5), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object q(String str, ContinuationImpl continuationImpl) {
        return DBUtil.d(this.a, continuationImpl, new v2(str, 0), true, false);
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object r(String str, String str2, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new j1(str2, 3, str, false), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object s(String str, int i, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new w2(str, i, 0), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object t(String str, String str2, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new j1(str2, 2, str, false), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object u(String str, int i, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new w2(str, i, 1), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object w(BudsEntity budsEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new q1(this, 4, budsEntity), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // com.motorola.buds.core.database.dao.BudsDAO
    public final Object y(BudsMetricsEntity budsMetricsEntity, Continuation continuation) {
        Object objD = DBUtil.d(this.a, continuation, new t2(this, budsMetricsEntity, 1), false, true);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }
}
