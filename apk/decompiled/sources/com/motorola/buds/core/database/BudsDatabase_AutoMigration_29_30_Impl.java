package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase_AutoMigration_29_30_Impl;", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabase_AutoMigration_29_30_Impl extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `gemini_metrics_table` (`br_edr_address` TEXT NOT NULL, `nc_success_cnt` INTEGER NOT NULL DEFAULT 0, `nc_fail_cnt` INTEGER NOT NULL DEFAULT 0, `vb_success_cnt` INTEGER NOT NULL DEFAULT 0, `vb_fail_cnt` INTEGER NOT NULL DEFAULT 0, `dc_success_cnt` INTEGER NOT NULL DEFAULT 0, `dc_fail_cnt` INTEGER NOT NULL DEFAULT 0, `ie_success_cnt` INTEGER NOT NULL DEFAULT 0, `ie_fail_cnt` INTEGER NOT NULL DEFAULT 0, `ct_success_cnt` INTEGER NOT NULL DEFAULT 0, `ct_fail_cnt` INTEGER NOT NULL DEFAULT 0, `cr_success_cnt` INTEGER NOT NULL DEFAULT 0, `cr_fail_cnt` INTEGER NOT NULL DEFAULT 0, `eq_success_cnt` INTEGER NOT NULL DEFAULT 0, `eq_fail_cnt` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`br_edr_address`))");
    }
}
