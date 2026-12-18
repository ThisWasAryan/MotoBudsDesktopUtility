package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_28_29$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_28_29$1 extends Migration {
    public static final void c(SQLiteConnection sQLiteConnection, String str) {
        if (d(sQLiteConnection, "buds_table", str)) {
            return;
        }
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_table` ADD COLUMN `" + str + "` INTEGER NOT NULL DEFAULT -1");
    }

    public static final boolean d(SQLiteConnection sQLiteConnection, String str, String str2) throws Exception {
        boolean z = false;
        SQLiteStatement sQLiteStatementS1 = null;
        try {
            sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA table_info(`" + str + "`)");
            while (sQLiteStatementS1.J1()) {
                if (StringsKt.w(sQLiteStatementS1.a1(1), str2, true)) {
                    z = true;
                    break;
                }
            }
            sQLiteStatementS1.close();
            return z;
        } catch (Exception unused) {
            if (sQLiteStatementS1 != null) {
                sQLiteStatementS1.close();
            }
            return false;
        } catch (Throwable th) {
            if (sQLiteStatementS1 != null) {
                sQLiteStatementS1.close();
            }
            throw th;
        }
    }

    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        c(sQLiteConnection, "set_cmp");
        c(sQLiteConnection, "conv_aware");
        c(sQLiteConnection, "boost_voice");
        c(sQLiteConnection, "max_vol_prot");
        c(sQLiteConnection, "leak_comp");
        c(sQLiteConnection, "onb_step");
        if (d(sQLiteConnection, "buds_metrics_table", "set_cmp")) {
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `set_cmp` = (SELECT `set_cmp` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `conv_aware` = (SELECT `conv_aware` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `boost_voice` = (SELECT `boost_voice` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `max_vol_prot` = (SELECT `max_vol_prot` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `leak_comp` = (SELECT `leak_comp` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
            SQLite.a(sQLiteConnection, "UPDATE `buds_table` SET `onb_step` = (SELECT `onb_step` FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`) WHERE EXISTS (SELECT 1 FROM `buds_metrics_table` WHERE `buds_metrics_table`.`br_edr_address` = `buds_table`.`br_edr_address`)");
        }
        SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `_new_buds_metrics_table` (`br_edr_address` TEXT NOT NULL, `left_dbl_tap` INTEGER NOT NULL, `right_dbl_tap` INTEGER NOT NULL, `left_trp_tap` INTEGER NOT NULL, `right_trp_tap` INTEGER NOT NULL, `left_long_tap` INTEGER NOT NULL, `right_long_tap` INTEGER NOT NULL, `fit` INTEGER NOT NULL DEFAULT 0, `ring` INTEGER NOT NULL DEFAULT 0, `tut` INTEGER NOT NULL DEFAULT 0, `home_wgt_uses` INTEGER NOT NULL DEFAULT 0, `cli_wgt_uses` INTEGER NOT NULL DEFAULT 0, `spa_aud` INTEGER, `spa_aud_sup` INTEGER, `le_audio_sup` INTEGER, `crystal_talk` INTEGER, `crystal_talk_sup` INTEGER, `left_sl_tap` INTEGER NOT NULL DEFAULT -1, `right_sl_tap` INTEGER NOT NULL DEFAULT -1, `left_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `right_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `left_trp_cnt` INTEGER NOT NULL DEFAULT 0, `right_trp_cnt` INTEGER NOT NULL DEFAULT 0, `left_long_cnt` INTEGER NOT NULL DEFAULT 0, `right_long_cnt` INTEGER NOT NULL DEFAULT 0, `left_sl_cnt` INTEGER NOT NULL DEFAULT 0, `right_sl_cnt` INTEGER NOT NULL DEFAULT 0, `cs_rec_cnt` INTEGER NOT NULL DEFAULT 0, `dual_cn_usage` INTEGER NOT NULL DEFAULT -1, `cn_dev_type` INTEGER NOT NULL DEFAULT -1, `fmd_dp_cnt` INTEGER NOT NULL DEFAULT 0, `in_app_pair` INTEGER NOT NULL DEFAULT 0, `pair_count` INTEGER NOT NULL DEFAULT 0, `nod_ges_cnt` INTEGER NOT NULL DEFAULT 0, `shake_ges_cnt` INTEGER NOT NULL DEFAULT 0, `music_play_left` INTEGER NOT NULL DEFAULT -1, `music_play_right` INTEGER NOT NULL DEFAULT -1, `call_play_left` INTEGER NOT NULL DEFAULT -1, `call_play_right` INTEGER NOT NULL DEFAULT -1, `channel_id` INTEGER NOT NULL DEFAULT -1, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `audio_shr_host_cnt` INTEGER NOT NULL DEFAULT -1, `audio_shr_join_cnt` INTEGER NOT NULL DEFAULT -1, `live_translation` INTEGER NOT NULL DEFAULT -1, `sound_recognition` INTEGER NOT NULL DEFAULT -1, `ambient_snd` INTEGER NOT NULL DEFAULT -1, `sess_cnt` INTEGER NOT NULL DEFAULT -1, `sess_dur` INTEGER NOT NULL DEFAULT -1, `scrn_view` TEXT NOT NULL DEFAULT '', PRIMARY KEY(`br_edr_address`))");
        SQLite.a(sQLiteConnection, "INSERT INTO `_new_buds_metrics_table` SELECT `br_edr_address`,`left_dbl_tap`,`right_dbl_tap`,`left_trp_tap`,`right_trp_tap`,`left_long_tap`,`right_long_tap`,`fit`,`ring`,`tut`,`home_wgt_uses`,`cli_wgt_uses`,`spa_aud`,`spa_aud_sup`,`le_audio_sup`,`crystal_talk`,`crystal_talk_sup`,`left_sl_tap`,`right_sl_tap`,`left_dbl_cnt`,`right_dbl_cnt`,`left_trp_cnt`,`right_trp_cnt`,`left_long_cnt`,`right_long_cnt`,`left_sl_cnt`,`right_sl_cnt`,`cs_rec_cnt`,`dual_cn_usage`,`cn_dev_type`,`fmd_dp_cnt`,`in_app_pair`,`pair_count`,`nod_ges_cnt`,`shake_ges_cnt`,`music_play_left`,`music_play_right`,`call_play_left`,`call_play_right`,`channel_id`,`side_to_side_toggle`,`up_and_down_toggle`,`audio_shr_host_cnt`,`audio_shr_join_cnt`,`live_translation`,`sound_recognition`,`ambient_snd`,`sess_cnt`,`sess_dur`,`scrn_view` FROM `buds_metrics_table`");
        SQLite.a(sQLiteConnection, "DROP TABLE `buds_metrics_table`");
        SQLite.a(sQLiteConnection, "ALTER TABLE `_new_buds_metrics_table` RENAME TO `buds_metrics_table`");
    }
}
