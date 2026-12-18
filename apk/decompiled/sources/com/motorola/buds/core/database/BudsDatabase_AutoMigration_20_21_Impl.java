package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase_AutoMigration_20_21_Impl;", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabase_AutoMigration_20_21_Impl extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "CREATE TABLE IF NOT EXISTS `_new_buds_table` (`br_edr_address` TEXT NOT NULL, `ble_address` TEXT NOT NULL, `primary_bud` INTEGER NOT NULL, `model_id` TEXT NOT NULL, `personalized_name` TEXT NOT NULL, `adaptation_status` INTEGER NOT NULL, `adaptation_scheme_status` INTEGER NOT NULL, `anc_mode` INTEGER NOT NULL, `anc_type` INTEGER NOT NULL, `hardware_info` TEXT NOT NULL, `battery_info` TEXT NOT NULL, `equaliser_config` TEXT NOT NULL, `equaliser_custom` TEXT NOT NULL, `in_ear_config` INTEGER NOT NULL, `hi_res` INTEGER NOT NULL, `gaming_mode` INTEGER NOT NULL, `le_audio` INTEGER NOT NULL, `dual_connection` INTEGER NOT NULL, `volume_boost` INTEGER NOT NULL, `colour_code` TEXT NOT NULL, `crystal_talk_config` INTEGER NOT NULL DEFAULT -1, `auto_volume` INTEGER NOT NULL DEFAULT -1, `bass_enhancement` INTEGER NOT NULL DEFAULT -1, `case_recording` INTEGER NOT NULL DEFAULT -1, `side_to_Side` INTEGER NOT NULL DEFAULT 6, `up_and_down` INTEGER NOT NULL DEFAULT 5, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `channel_id` INTEGER NOT NULL DEFAULT -1, `firmware_version` TEXT NOT NULL DEFAULT '', `buds_serial` TEXT NOT NULL DEFAULT '', PRIMARY KEY(`br_edr_address`))", sQLiteConnection, "INSERT INTO `_new_buds_table` (`br_edr_address`,`ble_address`,`primary_bud`,`model_id`,`personalized_name`,`adaptation_status`,`adaptation_scheme_status`,`anc_mode`,`anc_type`,`hardware_info`,`battery_info`,`equaliser_config`,`equaliser_custom`,`in_ear_config`,`hi_res`,`gaming_mode`,`le_audio`,`dual_connection`,`volume_boost`,`colour_code`,`crystal_talk_config`,`auto_volume`,`bass_enhancement`,`case_recording`,`side_to_Side`,`up_and_down`,`side_to_side_toggle`,`up_and_down_toggle`,`channel_id`,`firmware_version`,`buds_serial`) SELECT `br_edr_address`,`ble_address`,`primary_bud`,`model_id`,`personalized_name`,`adaptation_status`,`adaptation_scheme_status`,`anc_mode`,`anc_type`,`hardware_info`,`battery_info`,`equaliser_config`,`equaliser_custom`,`in_ear_config`,`hi_res`,`gaming_mode`,`le_audio`,`dual_connection`,`volume_boost`,`colour_code`,`crystal_talk_config`,`auto_volume`,`bass_enhancement`,`case_recording`,`side_to_Side`,`up_and_down`,`side_to_side_toggle`,`up_and_down_toggle`,`channel_id`,`firmware_version`,`buds_serial` FROM `buds_table`");
        SQLite.a(sQLiteConnection, "DROP TABLE `buds_table`");
        SQLite.a(sQLiteConnection, "ALTER TABLE `_new_buds_table` RENAME TO `buds_table`");
    }
}
