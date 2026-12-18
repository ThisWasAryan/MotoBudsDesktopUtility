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
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/database/DatabaseMigrations$MIGRATION_26_27$1", "Landroidx/room/migration/Migration;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DatabaseMigrations$MIGRATION_26_27$1 extends Migration {
    public static final boolean c(SQLiteConnection sQLiteConnection, String str, String str2) throws Exception {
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
        boolean zJ1;
        sQLiteConnection.getClass();
        try {
            if (c(sQLiteConnection, "buds_usage_table", "timestamp")) {
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `buds_usage_table`");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `buds_usage_table` (`br_edr_address` TEXT NOT NULL, `connected_at` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `disconnected_at` INTEGER NOT NULL)");
            }
            if (c(sQLiteConnection, "scan_buds_table", "public_address")) {
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `scan_buds_table`");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `scan_buds_table` (`advertisement_address` TEXT NOT NULL, `device_name` TEXT NOT NULL, `model_id` TEXT NOT NULL, `colour_code` TEXT NOT NULL, `capability` TEXT NOT NULL, `br_edr_address` TEXT NOT NULL, PRIMARY KEY(`advertisement_address`))");
            }
            SQLiteStatement sQLiteStatementS1 = null;
            try {
                sQLiteStatementS1 = sQLiteConnection.S1("SELECT name FROM sqlite_master WHERE type='table' AND name=?");
                sQLiteStatementS1.q0(1, "audio_share_scanned_device_table");
                zJ1 = sQLiteStatementS1.J1();
                sQLiteStatementS1.close();
            } catch (Exception unused) {
                if (sQLiteStatementS1 != null) {
                    sQLiteStatementS1.close();
                }
                zJ1 = false;
            } catch (Throwable th) {
                if (sQLiteStatementS1 != null) {
                    sQLiteStatementS1.close();
                }
                throw th;
            }
            if (!zJ1) {
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `audio_share_scanned_device_table` (`mac_address` TEXT NOT NULL, `name` TEXT NOT NULL, `model_id` TEXT NOT NULL, `color_id` TEXT NOT NULL, `last_seen` INTEGER NOT NULL, `broadcast_id` TEXT, `is_encrypted` INTEGER NOT NULL, `source_address` TEXT, `broadcast_name` TEXT, `broadcast_code` BLOB, PRIMARY KEY(`mac_address`))");
            } else if (c(sQLiteConnection, "audio_share_scanned_device_table", "address")) {
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `audio_share_scanned_device_table`");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `audio_share_scanned_device_table` (`mac_address` TEXT NOT NULL, `name` TEXT NOT NULL, `model_id` TEXT NOT NULL, `color_id` TEXT NOT NULL, `last_seen` INTEGER NOT NULL, `broadcast_id` TEXT, `is_encrypted` INTEGER NOT NULL, `source_address` TEXT, `broadcast_name` TEXT, `broadcast_code` BLOB, PRIMARY KEY(`mac_address`))");
            }
        } catch (Exception unused2) {
        }
    }
}
