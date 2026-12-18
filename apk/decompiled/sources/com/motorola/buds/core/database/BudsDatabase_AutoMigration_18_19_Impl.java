package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.driver.SupportSQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase_AutoMigration_18_19_Impl;", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabase_AutoMigration_18_19_Impl extends Migration {
    public final DeleteSerialAndFirmwareFromBudsMetricsTableMigration c;

    public BudsDatabase_AutoMigration_18_19_Impl() {
        super(18, 19);
        this.c = new DeleteSerialAndFirmwareFromBudsMetricsTableMigration();
    }

    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "ALTER TABLE `buds_table` ADD COLUMN `firmware_version` TEXT NOT NULL DEFAULT ''", sQLiteConnection, "ALTER TABLE `buds_table` ADD COLUMN `buds_serial` TEXT NOT NULL DEFAULT ''");
        SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `_new_buds_metrics_table` (`br_edr_address` TEXT NOT NULL, `left_dbl_tap` INTEGER NOT NULL, `right_dbl_tap` INTEGER NOT NULL, `left_trp_tap` INTEGER NOT NULL, `right_trp_tap` INTEGER NOT NULL, `left_long_tap` INTEGER NOT NULL, `right_long_tap` INTEGER NOT NULL, `fit` INTEGER NOT NULL, `ring` INTEGER NOT NULL, `tut` INTEGER NOT NULL, `home_wgt_uses` INTEGER NOT NULL, `cli_wgt_uses` INTEGER NOT NULL, `spa_aud` INTEGER NOT NULL, `spa_aud_sup` INTEGER NOT NULL, `le_audio_sup` INTEGER NOT NULL, `crystal_talk` INTEGER NOT NULL DEFAULT -1, `crystal_talk_sup` INTEGER NOT NULL DEFAULT -1, `left_sl_tap` INTEGER NOT NULL DEFAULT -1, `right_sl_tap` INTEGER NOT NULL DEFAULT -1, `left_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `right_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `left_trp_cnt` INTEGER NOT NULL DEFAULT 0, `right_trp_cnt` INTEGER NOT NULL DEFAULT 0, `left_long_cnt` INTEGER NOT NULL DEFAULT 0, `right_long_cnt` INTEGER NOT NULL DEFAULT 0, `left_sl_cnt` INTEGER NOT NULL DEFAULT 0, `right_sl_cnt` INTEGER NOT NULL DEFAULT 0, `cs_rec_cnt` INTEGER NOT NULL DEFAULT 0, `dual_cn_usage` INTEGER NOT NULL DEFAULT -1, `cn_dev_type` INTEGER NOT NULL DEFAULT -1, `fmd_dp_cnt` INTEGER NOT NULL DEFAULT 0, `in_app_pair` INTEGER NOT NULL DEFAULT 0, `pair_count` INTEGER NOT NULL DEFAULT 0, `nod_ges_cnt` INTEGER NOT NULL DEFAULT 0, `shake_ges_cnt` INTEGER NOT NULL DEFAULT 0, `music_play_left` INTEGER NOT NULL DEFAULT -1, `music_play_right` INTEGER NOT NULL DEFAULT -1, `call_play_left` INTEGER NOT NULL DEFAULT -1, `call_play_right` INTEGER NOT NULL DEFAULT -1, PRIMARY KEY(`br_edr_address`))");
        SQLite.a(sQLiteConnection, "INSERT INTO `_new_buds_metrics_table` (`br_edr_address`,`left_dbl_tap`,`right_dbl_tap`,`left_trp_tap`,`right_trp_tap`,`left_long_tap`,`right_long_tap`,`fit`,`ring`,`tut`,`home_wgt_uses`,`cli_wgt_uses`,`spa_aud`,`spa_aud_sup`,`le_audio_sup`,`crystal_talk`,`crystal_talk_sup`,`left_sl_tap`,`right_sl_tap`,`left_dbl_cnt`,`right_dbl_cnt`,`left_trp_cnt`,`right_trp_cnt`,`left_long_cnt`,`right_long_cnt`,`left_sl_cnt`,`right_sl_cnt`,`cs_rec_cnt`,`dual_cn_usage`,`cn_dev_type`,`fmd_dp_cnt`,`in_app_pair`,`pair_count`,`nod_ges_cnt`,`shake_ges_cnt`,`music_play_left`,`music_play_right`,`call_play_left`,`call_play_right`) SELECT `br_edr_address`,`left_dbl_tap`,`right_dbl_tap`,`left_trp_tap`,`right_trp_tap`,`left_long_tap`,`right_long_tap`,`fit`,`ring`,`tut`,`home_wgt_uses`,`cli_wgt_uses`,`spa_aud`,`spa_aud_sup`,`le_audio_sup`,`crystal_talk`,`crystal_talk_sup`,`left_sl_tap`,`right_sl_tap`,`left_dbl_cnt`,`right_dbl_cnt`,`left_trp_cnt`,`right_trp_cnt`,`left_long_cnt`,`right_long_cnt`,`left_sl_cnt`,`right_sl_cnt`,`cs_rec_cnt`,`dual_cn_usage`,`cn_dev_type`,`fmd_dp_cnt`,`in_app_pair`,`pair_count`,`nod_ges_cnt`,`shake_ges_cnt`,`music_play_left`,`music_play_right`,`call_play_left`,`call_play_right` FROM `buds_metrics_table`");
        SQLite.a(sQLiteConnection, "DROP TABLE `buds_metrics_table`");
        SQLite.a(sQLiteConnection, "ALTER TABLE `_new_buds_metrics_table` RENAME TO `buds_metrics_table`");
        if (sQLiteConnection instanceof SupportSQLiteConnection) {
            this.c.a(((SupportSQLiteConnection) sQLiteConnection).f);
        }
    }
}
