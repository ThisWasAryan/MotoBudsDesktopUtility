package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase_AutoMigration_16_17_Impl;", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabase_AutoMigration_16_17_Impl extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "ALTER TABLE `buds_table` ADD COLUMN `channel_id` INTEGER NOT NULL DEFAULT -1", sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `left_sl_tap` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `right_sl_tap` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `left_dbl_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `right_dbl_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `left_trp_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `right_trp_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `left_long_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `right_long_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `left_sl_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `right_sl_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `cs_rec_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `dual_cn_usage` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `cn_dev_type` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `fmd_dp_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `in_app_pair` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `pair_count` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `nod_ges_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `shake_ges_cnt` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `music_play_left` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `music_play_right` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `call_play_left` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `call_play_right` INTEGER NOT NULL DEFAULT -1");
    }
}
