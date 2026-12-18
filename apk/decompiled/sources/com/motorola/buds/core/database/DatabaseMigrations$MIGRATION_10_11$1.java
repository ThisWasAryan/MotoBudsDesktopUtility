package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_10_11$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_10_11$1 extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `home_wgt_uses` INTEGER NOT NULL DEFAULT 0", sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `cli_wgt_uses` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `spa_aud` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `spa_aud_sup` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `adapt_hear` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `adapt_hear_sup` INTEGER NOT NULL DEFAULT 0");
        SQLite.a(sQLiteConnection, "ALTER TABLE `buds_metrics_table` ADD COLUMN `le_audio_sup` INTEGER NOT NULL DEFAULT 0");
    }
}
