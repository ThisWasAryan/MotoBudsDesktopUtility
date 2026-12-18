package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_25_26$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_25_26$1 extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        try {
            SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `_new_buds_table` (`br_edr_address` TEXT NOT NULL, `ble_address` TEXT NOT NULL, `primary_bud` INTEGER NOT NULL, `model_id` TEXT NOT NULL, `personalized_name` TEXT NOT NULL, `adaptation_status` INTEGER NOT NULL, `adaptation_scheme_status` INTEGER NOT NULL, `anc_mode` INTEGER NOT NULL, `anc_type` INTEGER NOT NULL, `hardware_info` TEXT NOT NULL, `battery_info` TEXT NOT NULL, `equaliser_config` TEXT NOT NULL, `equaliser_custom` TEXT NOT NULL, `in_ear_config` INTEGER NOT NULL, `hi_res` INTEGER NOT NULL, `gaming_mode` INTEGER NOT NULL, `le_audio` INTEGER NOT NULL, `dual_connection` INTEGER NOT NULL, `volume_boost` INTEGER NOT NULL, `colour_code` TEXT NOT NULL, `crystal_talk_config` INTEGER NOT NULL DEFAULT -1, `auto_volume` INTEGER NOT NULL DEFAULT -1, `bass_enhancement` INTEGER NOT NULL DEFAULT -1, `case_recording` INTEGER NOT NULL DEFAULT -1, `side_to_Side` INTEGER NOT NULL DEFAULT 6, `up_and_down` INTEGER NOT NULL DEFAULT 5, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `channel_id` INTEGER NOT NULL DEFAULT -1, `firmware_version` TEXT NOT NULL DEFAULT '', `buds_serial` TEXT NOT NULL DEFAULT '', `audio_sharing` INTEGER NOT NULL DEFAULT -1, `live_translation` INTEGER NOT NULL DEFAULT -1, `sound_recognition` INTEGER NOT NULL DEFAULT -1, `device_uuid` TEXT NOT NULL DEFAULT '', PRIMARY KEY(`br_edr_address`))");
            SQLite.a(sQLiteConnection, "INSERT INTO `_new_buds_table` SELECT * FROM `buds_table`");
            SQLite.a(sQLiteConnection, "DROP TABLE `buds_table`");
            SQLite.a(sQLiteConnection, "ALTER TABLE `_new_buds_table` RENAME TO `buds_table`");
        } catch (Exception unused) {
        }
        try {
            SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `_new_buds_metrics_table` (`br_edr_address` TEXT NOT NULL, `left_dbl_tap` INTEGER NOT NULL, `right_dbl_tap` INTEGER NOT NULL, `left_trp_tap` INTEGER NOT NULL, `right_trp_tap` INTEGER NOT NULL, `left_long_tap` INTEGER NOT NULL, `right_long_tap` INTEGER NOT NULL, `fit` INTEGER NOT NULL DEFAULT 0, `ring` INTEGER NOT NULL DEFAULT 0, `tut` INTEGER NOT NULL DEFAULT 0, `home_wgt_uses` INTEGER NOT NULL DEFAULT 0, `cli_wgt_uses` INTEGER NOT NULL DEFAULT 0, `spa_aud` INTEGER, `spa_aud_sup` INTEGER, `le_audio_sup` INTEGER, `crystal_talk` INTEGER, `crystal_talk_sup` INTEGER, `left_sl_tap` INTEGER NOT NULL DEFAULT -1, `right_sl_tap` INTEGER NOT NULL DEFAULT -1, `left_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `right_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `left_trp_cnt` INTEGER NOT NULL DEFAULT 0, `right_trp_cnt` INTEGER NOT NULL DEFAULT 0, `left_long_cnt` INTEGER NOT NULL DEFAULT 0, `right_long_cnt` INTEGER NOT NULL DEFAULT 0, `left_sl_cnt` INTEGER NOT NULL DEFAULT 0, `right_sl_cnt` INTEGER NOT NULL DEFAULT 0, `cs_rec_cnt` INTEGER NOT NULL DEFAULT 0, `dual_cn_usage` INTEGER NOT NULL DEFAULT -1, `cn_dev_type` INTEGER NOT NULL DEFAULT -1, `fmd_dp_cnt` INTEGER NOT NULL DEFAULT 0, `in_app_pair` INTEGER NOT NULL DEFAULT 0, `pair_count` INTEGER NOT NULL DEFAULT 0, `nod_ges_cnt` INTEGER NOT NULL DEFAULT 0, `shake_ges_cnt` INTEGER NOT NULL DEFAULT 0, `music_play_left` INTEGER NOT NULL DEFAULT -1, `music_play_right` INTEGER NOT NULL DEFAULT -1, `call_play_left` INTEGER NOT NULL DEFAULT -1, `call_play_right` INTEGER NOT NULL DEFAULT -1, `channel_id` INTEGER NOT NULL DEFAULT -1, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `audio_shr_host_cnt` INTEGER NOT NULL DEFAULT -1, `audio_shr_join_cnt` INTEGER NOT NULL DEFAULT -1, `live_translation` INTEGER NOT NULL DEFAULT -1, `sound_recognition` INTEGER NOT NULL DEFAULT -1, PRIMARY KEY(`br_edr_address`))");
            SQLite.a(sQLiteConnection, "INSERT INTO `_new_buds_metrics_table` SELECT `br_edr_address`,`left_dbl_tap`,`right_dbl_tap`,`left_trp_tap`,`right_trp_tap`,`left_long_tap`,`right_long_tap`, COALESCE(`fit`, 0), COALESCE(`ring`, 0), COALESCE(`tut`, 0), COALESCE(`home_wgt_uses`, 0), COALESCE(`cli_wgt_uses`, 0),`spa_aud`,`spa_aud_sup`,`le_audio_sup`,`crystal_talk`,`crystal_talk_sup`,`left_sl_tap`,`right_sl_tap`,`left_dbl_cnt`,`right_dbl_cnt`,`left_trp_cnt`,`right_trp_cnt`,`left_long_cnt`,`right_long_cnt`,`left_sl_cnt`,`right_sl_cnt`,`cs_rec_cnt`,`dual_cn_usage`,`cn_dev_type`,`fmd_dp_cnt`,`in_app_pair`,`pair_count`,`nod_ges_cnt`,`shake_ges_cnt`,`music_play_left`,`music_play_right`,`call_play_left`,`call_play_right`,`channel_id`,`side_to_side_toggle`,`up_and_down_toggle`,`audio_shr_host_cnt`,`audio_shr_join_cnt`,`live_translation`,`sound_recognition` FROM `buds_metrics_table`");
            SQLite.a(sQLiteConnection, "DROP TABLE `buds_metrics_table`");
            SQLite.a(sQLiteConnection, "ALTER TABLE `_new_buds_metrics_table` RENAME TO `buds_metrics_table`");
        } catch (Exception unused2) {
        }
    }
}
