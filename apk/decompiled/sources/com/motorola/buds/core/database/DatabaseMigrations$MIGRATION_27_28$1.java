package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_27_28$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_27_28$1 extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `set_cmp` INTEGER NOT NULL DEFAULT -1", sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `conv_aware` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `boost_voice` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `max_vol_prot` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `leak_comp` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `ambient_snd` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `sess_cnt` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `sess_dur` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `onb_step` INTEGER NOT NULL DEFAULT -1");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `scrn_view` TEXT NOT NULL DEFAULT ''");
    }
}
