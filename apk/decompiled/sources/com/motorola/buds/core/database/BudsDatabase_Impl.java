package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.RoomOpenDelegateMarker;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.motorola.buds.core.database.BudsDatabase_Impl;
import com.motorola.buds.core.database.dao.AudioShareDao;
import com.motorola.buds.core.database.dao.AudioShareDao_Impl;
import com.motorola.buds.core.database.dao.BudsDAO;
import com.motorola.buds.core.database.dao.BudsDAO_Impl;
import com.motorola.buds.core.database.dao.GeminiMetricsDao;
import com.motorola.buds.core.database.dao.GeminiMetricsDao_Impl;
import defpackage.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase_Impl;", "Lcom/motorola/buds/core/database/BudsDatabase;", "<init>", "()V", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabase_Impl extends BudsDatabase {
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    public BudsDatabase_Impl() {
        final int i = 0;
        this.l = LazyKt.b(new Function0(this) { // from class: x2
            public final /* synthetic */ BudsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                BudsDatabase_Impl budsDatabase_Impl = this.g;
                switch (i2) {
                    case 0:
                        return new BudsDAO_Impl(budsDatabase_Impl);
                    case 1:
                        return new AudioShareDao_Impl(budsDatabase_Impl);
                    default:
                        return new GeminiMetricsDao_Impl(budsDatabase_Impl);
                }
            }
        });
        final int i2 = 1;
        this.m = LazyKt.b(new Function0(this) { // from class: x2
            public final /* synthetic */ BudsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                BudsDatabase_Impl budsDatabase_Impl = this.g;
                switch (i3) {
                    case 0:
                        return new BudsDAO_Impl(budsDatabase_Impl);
                    case 1:
                        return new AudioShareDao_Impl(budsDatabase_Impl);
                    default:
                        return new GeminiMetricsDao_Impl(budsDatabase_Impl);
                }
            }
        });
        final int i3 = 2;
        this.n = LazyKt.b(new Function0(this) { // from class: x2
            public final /* synthetic */ BudsDatabase_Impl g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                BudsDatabase_Impl budsDatabase_Impl = this.g;
                switch (i4) {
                    case 0:
                        return new BudsDAO_Impl(budsDatabase_Impl);
                    case 1:
                        return new AudioShareDao_Impl(budsDatabase_Impl);
                    default:
                        return new GeminiMetricsDao_Impl(budsDatabase_Impl);
                }
            }
        });
    }

    @Override // com.motorola.buds.core.database.BudsDatabase
    public final GeminiMetricsDao A() {
        return (GeminiMetricsDao) this.n.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public final List d(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BudsDatabase_AutoMigration_11_12_Impl());
        arrayList.add(new BudsDatabase_AutoMigration_12_13_Impl());
        arrayList.add(new BudsDatabase_AutoMigration_13_14_Impl(13, 14));
        arrayList.add(new BudsDatabase_AutoMigration_16_17_Impl(16, 17));
        arrayList.add(new BudsDatabase_AutoMigration_17_18_Impl(17, 18));
        arrayList.add(new BudsDatabase_AutoMigration_18_19_Impl());
        arrayList.add(new BudsDatabase_AutoMigration_19_20_Impl(19, 20));
        arrayList.add(new BudsDatabase_AutoMigration_20_21_Impl(20, 21));
        arrayList.add(new BudsDatabase_AutoMigration_21_22_Impl(21, 22));
        arrayList.add(new BudsDatabase_AutoMigration_22_23_Impl(22, 23));
        arrayList.add(new BudsDatabase_AutoMigration_29_30_Impl(29, 30));
        return arrayList;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker e() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "buds_table", "firmware_table", "scan_buds_table", "buds_metrics_table", "buds_usage_table", "audio_share_scanned_device_table", "gemini_metrics_table");
    }

    @Override // androidx.room.RoomDatabase
    public final RoomOpenDelegateMarker f() {
        return new RoomOpenDelegate() { // from class: com.motorola.buds.core.database.BudsDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super("f7f0b6c5d1009998bf131a124a3c8472", 30, "c8d9e0e385442c88e6284da96a925209");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void a(SQLiteConnection sQLiteConnection) {
                l.A(sQLiteConnection, sQLiteConnection, "CREATE TABLE IF NOT EXISTS `buds_table` (`br_edr_address` TEXT NOT NULL, `ble_address` TEXT NOT NULL, `primary_bud` INTEGER NOT NULL, `model_id` TEXT NOT NULL, `personalized_name` TEXT NOT NULL, `adaptation_status` INTEGER NOT NULL, `adaptation_scheme_status` INTEGER NOT NULL, `anc_mode` INTEGER NOT NULL, `anc_type` INTEGER NOT NULL, `hardware_info` TEXT NOT NULL, `battery_info` TEXT NOT NULL, `equaliser_config` TEXT NOT NULL, `equaliser_custom` TEXT NOT NULL, `in_ear_config` INTEGER NOT NULL, `hi_res` INTEGER NOT NULL, `gaming_mode` INTEGER NOT NULL, `le_audio` INTEGER NOT NULL, `dual_connection` INTEGER NOT NULL, `volume_boost` INTEGER NOT NULL, `colour_code` TEXT NOT NULL, `crystal_talk_config` INTEGER NOT NULL DEFAULT -1, `auto_volume` INTEGER NOT NULL DEFAULT -1, `bass_enhancement` INTEGER NOT NULL DEFAULT -1, `case_recording` INTEGER NOT NULL DEFAULT -1, `side_to_Side` INTEGER NOT NULL DEFAULT 6, `up_and_down` INTEGER NOT NULL DEFAULT 5, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `channel_id` INTEGER NOT NULL DEFAULT -1, `firmware_version` TEXT NOT NULL DEFAULT '', `buds_serial` TEXT NOT NULL DEFAULT '', `audio_sharing` INTEGER NOT NULL DEFAULT -1, `live_translation` INTEGER NOT NULL DEFAULT -1, `sound_recognition` INTEGER NOT NULL DEFAULT -1, `device_uuid` TEXT NOT NULL DEFAULT '', `set_cmp` INTEGER NOT NULL DEFAULT -1, `conv_aware` INTEGER NOT NULL DEFAULT -1, `boost_voice` INTEGER NOT NULL DEFAULT -1, `max_vol_prot` INTEGER NOT NULL DEFAULT -1, `leak_comp` INTEGER NOT NULL DEFAULT -1, `onb_step` INTEGER NOT NULL DEFAULT -1, PRIMARY KEY(`br_edr_address`))", sQLiteConnection, "CREATE TABLE IF NOT EXISTS `firmware_table` (`address` TEXT NOT NULL, `model_id` TEXT NOT NULL, `color_id` TEXT NOT NULL, `current_version` INTEGER NOT NULL DEFAULT 0, `current_version_code` TEXT NOT NULL, `new_version` INTEGER NOT NULL DEFAULT 0, `new_version_code` TEXT NOT NULL, `last_update_timestamp` INTEGER NOT NULL DEFAULT 0, `last_check_timestamp` INTEGER NOT NULL DEFAULT 0, `force_ota` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `scan_buds_table` (`advertisement_address` TEXT NOT NULL, `device_name` TEXT NOT NULL, `model_id` TEXT NOT NULL, `colour_code` TEXT NOT NULL, `capability` TEXT NOT NULL, `br_edr_address` TEXT NOT NULL, PRIMARY KEY(`advertisement_address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `buds_metrics_table` (`br_edr_address` TEXT NOT NULL, `left_dbl_tap` INTEGER NOT NULL, `right_dbl_tap` INTEGER NOT NULL, `left_trp_tap` INTEGER NOT NULL, `right_trp_tap` INTEGER NOT NULL, `left_long_tap` INTEGER NOT NULL, `right_long_tap` INTEGER NOT NULL, `fit` INTEGER NOT NULL DEFAULT 0, `ring` INTEGER NOT NULL DEFAULT 0, `tut` INTEGER NOT NULL DEFAULT 0, `home_wgt_uses` INTEGER NOT NULL DEFAULT 0, `cli_wgt_uses` INTEGER NOT NULL DEFAULT 0, `spa_aud` INTEGER, `spa_aud_sup` INTEGER, `le_audio_sup` INTEGER, `crystal_talk` INTEGER, `crystal_talk_sup` INTEGER, `left_sl_tap` INTEGER NOT NULL DEFAULT -1, `right_sl_tap` INTEGER NOT NULL DEFAULT -1, `left_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `right_dbl_cnt` INTEGER NOT NULL DEFAULT 0, `left_trp_cnt` INTEGER NOT NULL DEFAULT 0, `right_trp_cnt` INTEGER NOT NULL DEFAULT 0, `left_long_cnt` INTEGER NOT NULL DEFAULT 0, `right_long_cnt` INTEGER NOT NULL DEFAULT 0, `left_sl_cnt` INTEGER NOT NULL DEFAULT 0, `right_sl_cnt` INTEGER NOT NULL DEFAULT 0, `cs_rec_cnt` INTEGER NOT NULL DEFAULT 0, `dual_cn_usage` INTEGER NOT NULL DEFAULT -1, `cn_dev_type` INTEGER NOT NULL DEFAULT -1, `fmd_dp_cnt` INTEGER NOT NULL DEFAULT 0, `in_app_pair` INTEGER NOT NULL DEFAULT 0, `pair_count` INTEGER NOT NULL DEFAULT 0, `nod_ges_cnt` INTEGER NOT NULL DEFAULT 0, `shake_ges_cnt` INTEGER NOT NULL DEFAULT 0, `music_play_left` INTEGER NOT NULL DEFAULT -1, `music_play_right` INTEGER NOT NULL DEFAULT -1, `call_play_left` INTEGER NOT NULL DEFAULT -1, `call_play_right` INTEGER NOT NULL DEFAULT -1, `channel_id` INTEGER NOT NULL DEFAULT -1, `side_to_side_toggle` INTEGER NOT NULL DEFAULT 0, `up_and_down_toggle` INTEGER NOT NULL DEFAULT 0, `audio_shr_host_cnt` INTEGER NOT NULL DEFAULT -1, `audio_shr_join_cnt` INTEGER NOT NULL DEFAULT -1, `live_translation` INTEGER NOT NULL DEFAULT -1, `sound_recognition` INTEGER NOT NULL DEFAULT -1, `ambient_snd` INTEGER NOT NULL DEFAULT -1, `sess_cnt` INTEGER NOT NULL DEFAULT -1, `sess_dur` INTEGER NOT NULL DEFAULT -1, `scrn_view` TEXT NOT NULL DEFAULT '', PRIMARY KEY(`br_edr_address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `buds_usage_table` (`br_edr_address` TEXT NOT NULL, `connected_at` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `disconnected_at` INTEGER NOT NULL)");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `audio_share_scanned_device_table` (`mac_address` TEXT NOT NULL, `name` TEXT NOT NULL, `model_id` TEXT NOT NULL, `color_id` TEXT NOT NULL, `last_seen` INTEGER NOT NULL, `broadcast_id` TEXT, `is_encrypted` INTEGER NOT NULL, `source_address` TEXT, `broadcast_name` TEXT, `broadcast_code` BLOB, PRIMARY KEY(`mac_address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `gemini_metrics_table` (`br_edr_address` TEXT NOT NULL, `nc_success_cnt` INTEGER NOT NULL DEFAULT 0, `nc_fail_cnt` INTEGER NOT NULL DEFAULT 0, `vb_success_cnt` INTEGER NOT NULL DEFAULT 0, `vb_fail_cnt` INTEGER NOT NULL DEFAULT 0, `dc_success_cnt` INTEGER NOT NULL DEFAULT 0, `dc_fail_cnt` INTEGER NOT NULL DEFAULT 0, `ie_success_cnt` INTEGER NOT NULL DEFAULT 0, `ie_fail_cnt` INTEGER NOT NULL DEFAULT 0, `ct_success_cnt` INTEGER NOT NULL DEFAULT 0, `ct_fail_cnt` INTEGER NOT NULL DEFAULT 0, `cr_success_cnt` INTEGER NOT NULL DEFAULT 0, `cr_fail_cnt` INTEGER NOT NULL DEFAULT 0, `eq_success_cnt` INTEGER NOT NULL DEFAULT 0, `eq_fail_cnt` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`br_edr_address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.a(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f7f0b6c5d1009998bf131a124a3c8472')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void b(SQLiteConnection sQLiteConnection) {
                l.A(sQLiteConnection, sQLiteConnection, "DROP TABLE IF EXISTS `buds_table`", sQLiteConnection, "DROP TABLE IF EXISTS `firmware_table`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `scan_buds_table`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `buds_metrics_table`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `buds_usage_table`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `audio_share_scanned_device_table`");
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `gemini_metrics_table`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void c(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void d(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                this.d.t(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void e(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void f(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                DBUtil.a(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final RoomOpenDelegate.ValidationResult g(SQLiteConnection sQLiteConnection) {
                sQLiteConnection.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("br_edr_address", new TableInfo.Column("br_edr_address", "TEXT", true, 1, null, 1));
                linkedHashMap.put("ble_address", new TableInfo.Column("ble_address", "TEXT", true, 0, null, 1));
                linkedHashMap.put("primary_bud", new TableInfo.Column("primary_bud", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("model_id", new TableInfo.Column("model_id", "TEXT", true, 0, null, 1));
                linkedHashMap.put("personalized_name", new TableInfo.Column("personalized_name", "TEXT", true, 0, null, 1));
                linkedHashMap.put("adaptation_status", new TableInfo.Column("adaptation_status", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("adaptation_scheme_status", new TableInfo.Column("adaptation_scheme_status", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("anc_mode", new TableInfo.Column("anc_mode", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("anc_type", new TableInfo.Column("anc_type", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("hardware_info", new TableInfo.Column("hardware_info", "TEXT", true, 0, null, 1));
                linkedHashMap.put("battery_info", new TableInfo.Column("battery_info", "TEXT", true, 0, null, 1));
                linkedHashMap.put("equaliser_config", new TableInfo.Column("equaliser_config", "TEXT", true, 0, null, 1));
                linkedHashMap.put("equaliser_custom", new TableInfo.Column("equaliser_custom", "TEXT", true, 0, null, 1));
                linkedHashMap.put("in_ear_config", new TableInfo.Column("in_ear_config", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("hi_res", new TableInfo.Column("hi_res", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("gaming_mode", new TableInfo.Column("gaming_mode", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("le_audio", new TableInfo.Column("le_audio", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("dual_connection", new TableInfo.Column("dual_connection", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("volume_boost", new TableInfo.Column("volume_boost", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("colour_code", new TableInfo.Column("colour_code", "TEXT", true, 0, null, 1));
                linkedHashMap.put("crystal_talk_config", new TableInfo.Column("crystal_talk_config", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("auto_volume", new TableInfo.Column("auto_volume", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("bass_enhancement", new TableInfo.Column("bass_enhancement", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("case_recording", new TableInfo.Column("case_recording", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("side_to_Side", new TableInfo.Column("side_to_Side", "INTEGER", true, 0, "6", 1));
                linkedHashMap.put("up_and_down", new TableInfo.Column("up_and_down", "INTEGER", true, 0, "5", 1));
                linkedHashMap.put("side_to_side_toggle", new TableInfo.Column("side_to_side_toggle", "INTEGER", true, 0, "0", 1));
                linkedHashMap.put("up_and_down_toggle", new TableInfo.Column("up_and_down_toggle", "INTEGER", true, 0, "0", 1));
                linkedHashMap.put("channel_id", new TableInfo.Column("channel_id", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("firmware_version", new TableInfo.Column("firmware_version", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("buds_serial", new TableInfo.Column("buds_serial", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("audio_sharing", new TableInfo.Column("audio_sharing", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("live_translation", new TableInfo.Column("live_translation", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("sound_recognition", new TableInfo.Column("sound_recognition", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("device_uuid", new TableInfo.Column("device_uuid", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("set_cmp", new TableInfo.Column("set_cmp", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("conv_aware", new TableInfo.Column("conv_aware", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("boost_voice", new TableInfo.Column("boost_voice", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("max_vol_prot", new TableInfo.Column("max_vol_prot", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("leak_comp", new TableInfo.Column("leak_comp", "INTEGER", true, 0, "-1", 1));
                linkedHashMap.put("onb_step", new TableInfo.Column("onb_step", "INTEGER", true, 0, "-1", 1));
                TableInfo tableInfo = new TableInfo("buds_table", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA = TableInfo.Companion.a(sQLiteConnection, "buds_table");
                if (!tableInfo.equals(tableInfoA)) {
                    return new RoomOpenDelegate.ValidationResult("buds_table(com.motorola.buds.core.database.entities.BudsEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoA, false);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("address", new TableInfo.Column("address", "TEXT", true, 1, null, 1));
                linkedHashMap2.put("model_id", new TableInfo.Column("model_id", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("color_id", new TableInfo.Column("color_id", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("current_version", new TableInfo.Column("current_version", "INTEGER", true, 0, "0", 1));
                linkedHashMap2.put("current_version_code", new TableInfo.Column("current_version_code", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("new_version", new TableInfo.Column("new_version", "INTEGER", true, 0, "0", 1));
                linkedHashMap2.put("new_version_code", new TableInfo.Column("new_version_code", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("last_update_timestamp", new TableInfo.Column("last_update_timestamp", "INTEGER", true, 0, "0", 1));
                linkedHashMap2.put("last_check_timestamp", new TableInfo.Column("last_check_timestamp", "INTEGER", true, 0, "0", 1));
                linkedHashMap2.put("force_ota", new TableInfo.Column("force_ota", "INTEGER", true, 0, "0", 1));
                TableInfo tableInfo2 = new TableInfo("firmware_table", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA2 = TableInfo.Companion.a(sQLiteConnection, "firmware_table");
                if (!tableInfo2.equals(tableInfoA2)) {
                    return new RoomOpenDelegate.ValidationResult("firmware_table(com.motorola.buds.core.database.entities.FirmwareEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + tableInfoA2, false);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("advertisement_address", new TableInfo.Column("advertisement_address", "TEXT", true, 1, null, 1));
                linkedHashMap3.put("device_name", new TableInfo.Column("device_name", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("model_id", new TableInfo.Column("model_id", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("colour_code", new TableInfo.Column("colour_code", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("capability", new TableInfo.Column("capability", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("br_edr_address", new TableInfo.Column("br_edr_address", "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("scan_buds_table", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA3 = TableInfo.Companion.a(sQLiteConnection, "scan_buds_table");
                if (!tableInfo3.equals(tableInfoA3)) {
                    return new RoomOpenDelegate.ValidationResult("scan_buds_table(com.motorola.buds.core.database.entities.ScanBudsEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfoA3, false);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("br_edr_address", new TableInfo.Column("br_edr_address", "TEXT", true, 1, null, 1));
                linkedHashMap4.put("left_dbl_tap", new TableInfo.Column("left_dbl_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("right_dbl_tap", new TableInfo.Column("right_dbl_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("left_trp_tap", new TableInfo.Column("left_trp_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("right_trp_tap", new TableInfo.Column("right_trp_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("left_long_tap", new TableInfo.Column("left_long_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("right_long_tap", new TableInfo.Column("right_long_tap", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("fit", new TableInfo.Column("fit", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("ring", new TableInfo.Column("ring", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("tut", new TableInfo.Column("tut", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("home_wgt_uses", new TableInfo.Column("home_wgt_uses", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("cli_wgt_uses", new TableInfo.Column("cli_wgt_uses", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("spa_aud", new TableInfo.Column("spa_aud", "INTEGER", false, 0, null, 1));
                linkedHashMap4.put("spa_aud_sup", new TableInfo.Column("spa_aud_sup", "INTEGER", false, 0, null, 1));
                linkedHashMap4.put("le_audio_sup", new TableInfo.Column("le_audio_sup", "INTEGER", false, 0, null, 1));
                linkedHashMap4.put("crystal_talk", new TableInfo.Column("crystal_talk", "INTEGER", false, 0, null, 1));
                linkedHashMap4.put("crystal_talk_sup", new TableInfo.Column("crystal_talk_sup", "INTEGER", false, 0, null, 1));
                linkedHashMap4.put("left_sl_tap", new TableInfo.Column("left_sl_tap", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("right_sl_tap", new TableInfo.Column("right_sl_tap", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("left_dbl_cnt", new TableInfo.Column("left_dbl_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("right_dbl_cnt", new TableInfo.Column("right_dbl_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("left_trp_cnt", new TableInfo.Column("left_trp_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("right_trp_cnt", new TableInfo.Column("right_trp_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("left_long_cnt", new TableInfo.Column("left_long_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("right_long_cnt", new TableInfo.Column("right_long_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("left_sl_cnt", new TableInfo.Column("left_sl_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("right_sl_cnt", new TableInfo.Column("right_sl_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("cs_rec_cnt", new TableInfo.Column("cs_rec_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("dual_cn_usage", new TableInfo.Column("dual_cn_usage", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("cn_dev_type", new TableInfo.Column("cn_dev_type", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("fmd_dp_cnt", new TableInfo.Column("fmd_dp_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("in_app_pair", new TableInfo.Column("in_app_pair", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("pair_count", new TableInfo.Column("pair_count", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("nod_ges_cnt", new TableInfo.Column("nod_ges_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("shake_ges_cnt", new TableInfo.Column("shake_ges_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("music_play_left", new TableInfo.Column("music_play_left", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("music_play_right", new TableInfo.Column("music_play_right", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("call_play_left", new TableInfo.Column("call_play_left", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("call_play_right", new TableInfo.Column("call_play_right", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("channel_id", new TableInfo.Column("channel_id", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("side_to_side_toggle", new TableInfo.Column("side_to_side_toggle", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("up_and_down_toggle", new TableInfo.Column("up_and_down_toggle", "INTEGER", true, 0, "0", 1));
                linkedHashMap4.put("audio_shr_host_cnt", new TableInfo.Column("audio_shr_host_cnt", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("audio_shr_join_cnt", new TableInfo.Column("audio_shr_join_cnt", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("live_translation", new TableInfo.Column("live_translation", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("sound_recognition", new TableInfo.Column("sound_recognition", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("ambient_snd", new TableInfo.Column("ambient_snd", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("sess_cnt", new TableInfo.Column("sess_cnt", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("sess_dur", new TableInfo.Column("sess_dur", "INTEGER", true, 0, "-1", 1));
                linkedHashMap4.put("scrn_view", new TableInfo.Column("scrn_view", "TEXT", true, 0, "''", 1));
                TableInfo tableInfo4 = new TableInfo("buds_metrics_table", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA4 = TableInfo.Companion.a(sQLiteConnection, "buds_metrics_table");
                if (!tableInfo4.equals(tableInfoA4)) {
                    return new RoomOpenDelegate.ValidationResult("buds_metrics_table(com.motorola.buds.core.database.entities.BudsMetricsEntity).\n Expected:\n" + tableInfo4 + "\n Found:\n" + tableInfoA4, false);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("br_edr_address", new TableInfo.Column("br_edr_address", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("connected_at", new TableInfo.Column("connected_at", "INTEGER", true, 0, null, 1));
                linkedHashMap5.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap5.put("disconnected_at", new TableInfo.Column("disconnected_at", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("buds_usage_table", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA5 = TableInfo.Companion.a(sQLiteConnection, "buds_usage_table");
                if (!tableInfo5.equals(tableInfoA5)) {
                    return new RoomOpenDelegate.ValidationResult("buds_usage_table(com.motorola.buds.core.database.entities.BudsUsageEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfoA5, false);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("mac_address", new TableInfo.Column("mac_address", "TEXT", true, 1, null, 1));
                linkedHashMap6.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("model_id", new TableInfo.Column("model_id", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("color_id", new TableInfo.Column("color_id", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("last_seen", new TableInfo.Column("last_seen", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("broadcast_id", new TableInfo.Column("broadcast_id", "TEXT", false, 0, null, 1));
                linkedHashMap6.put("is_encrypted", new TableInfo.Column("is_encrypted", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("source_address", new TableInfo.Column("source_address", "TEXT", false, 0, null, 1));
                linkedHashMap6.put("broadcast_name", new TableInfo.Column("broadcast_name", "TEXT", false, 0, null, 1));
                linkedHashMap6.put("broadcast_code", new TableInfo.Column("broadcast_code", "BLOB", false, 0, null, 1));
                TableInfo tableInfo6 = new TableInfo("audio_share_scanned_device_table", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA6 = TableInfo.Companion.a(sQLiteConnection, "audio_share_scanned_device_table");
                if (!tableInfo6.equals(tableInfoA6)) {
                    return new RoomOpenDelegate.ValidationResult("audio_share_scanned_device_table(com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity).\n Expected:\n" + tableInfo6 + "\n Found:\n" + tableInfoA6, false);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                linkedHashMap7.put("br_edr_address", new TableInfo.Column("br_edr_address", "TEXT", true, 1, null, 1));
                linkedHashMap7.put("nc_success_cnt", new TableInfo.Column("nc_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("nc_fail_cnt", new TableInfo.Column("nc_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("vb_success_cnt", new TableInfo.Column("vb_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("vb_fail_cnt", new TableInfo.Column("vb_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("dc_success_cnt", new TableInfo.Column("dc_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("dc_fail_cnt", new TableInfo.Column("dc_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("ie_success_cnt", new TableInfo.Column("ie_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("ie_fail_cnt", new TableInfo.Column("ie_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("ct_success_cnt", new TableInfo.Column("ct_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("ct_fail_cnt", new TableInfo.Column("ct_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("cr_success_cnt", new TableInfo.Column("cr_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("cr_fail_cnt", new TableInfo.Column("cr_fail_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("eq_success_cnt", new TableInfo.Column("eq_success_cnt", "INTEGER", true, 0, "0", 1));
                linkedHashMap7.put("eq_fail_cnt", new TableInfo.Column("eq_fail_cnt", "INTEGER", true, 0, "0", 1));
                TableInfo tableInfo7 = new TableInfo("gemini_metrics_table", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfoA7 = TableInfo.Companion.a(sQLiteConnection, "gemini_metrics_table");
                if (tableInfo7.equals(tableInfoA7)) {
                    return new RoomOpenDelegate.ValidationResult(null, true);
                }
                return new RoomOpenDelegate.ValidationResult("gemini_metrics_table(com.motorola.buds.core.database.entities.GeminiMetricsEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfoA7, false);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    public final Set n() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final LinkedHashMap p() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ClassReference classReferenceA = Reflection.a(BudsDAO.class);
        EmptyList emptyList = EmptyList.f;
        linkedHashMap.put(classReferenceA, emptyList);
        linkedHashMap.put(Reflection.a(AudioShareDao.class), emptyList);
        linkedHashMap.put(Reflection.a(GeminiMetricsDao.class), emptyList);
        return linkedHashMap;
    }

    @Override // com.motorola.buds.core.database.BudsDatabase
    public final AudioShareDao y() {
        return (AudioShareDao) this.m.getValue();
    }

    @Override // com.motorola.buds.core.database.BudsDatabase
    public final BudsDAO z() {
        return (BudsDAO) this.l.getValue();
    }
}
