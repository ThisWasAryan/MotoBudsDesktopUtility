package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLiteConnection;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_9_10$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_9_10$1 extends Migration {
    @Override // androidx.room.migration.Migration
    public final void a(SQLiteConnection sQLiteConnection) {
        l.A(sQLiteConnection, sQLiteConnection, "DROP TABLE IF EXISTS buds_metrics_table", sQLiteConnection, "CREATE TABLE IF NOT EXISTS buds_metrics_table (\n    br_edr_address TEXT NOT NULL,\n    model_id TEXT NOT NULL,\n    firmware_version TEXT NOT NULL,\n    buds_serial TEXT NOT NULL,\n    anc_mode INTEGER NOT NULL DEFAULT -1,\n    left_dbl_tap INTEGER NOT NULL DEFAULT -1,\n    right_dbl_tap INTEGER NOT NULL DEFAULT -1,\n    left_trp_tap INTEGER NOT NULL DEFAULT -1,\n    right_trp_tap INTEGER NOT NULL DEFAULT -1,\n    left_long_tap INTEGER NOT NULL DEFAULT -1,\n    right_long_tap INTEGER NOT NULL DEFAULT -1,\n    hardware_info TEXT NOT NULL,\n    in_ear_detection INTEGER NOT NULL DEFAULT -1,\n    hi_res INTEGER NOT NULL DEFAULT -1,\n    gaming_mode INTEGER NOT NULL DEFAULT -1,\n    le_audio INTEGER NOT NULL DEFAULT -1,\n    dual_connection INTEGER NOT NULL DEFAULT -1,\n    colour_code TEXT NOT NULL,\n    fit INTEGER NOT NULL DEFAULT 0,\n    ring INTEGER NOT NULL DEFAULT 0,\n    tut INTEGER NOT NULL DEFAULT 0,\n    PRIMARY KEY(br_edr_address)\n)");
    }
}
