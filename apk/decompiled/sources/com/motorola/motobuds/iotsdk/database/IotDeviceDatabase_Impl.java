package com.motorola.motobuds.iotsdk.database;

import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.RoomOpenDelegateMarker;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class IotDeviceDatabase_Impl extends IotDeviceDatabase {
    public volatile IotDeviceDao_Impl n;

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker e() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "device");
    }

    @Override // androidx.room.RoomDatabase
    public final RoomOpenDelegateMarker f() {
        return new RoomOpenDelegate() { // from class: com.motorola.motobuds.iotsdk.database.IotDeviceDatabase_Impl.1
            @Override // androidx.room.RoomOpenDelegate
            public final void a(SQLiteConnection sQLiteConnection) {
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `device` (`address` TEXT NOT NULL, `model_Id` TEXT DEFAULT '', `color` INTEGER NOT NULL DEFAULT -1, `title` TEXT DEFAULT '', `subTitle` TEXT DEFAULT '', `status` TEXT DEFAULT '', `battery_level` TEXT DEFAULT '', `intent_type` TEXT DEFAULT '', `intent_action` TEXT DEFAULT '', `intent_package` TEXT DEFAULT '', `intent_class` TEXT DEFAULT '', `extra_type` TEXT DEFAULT '', `extra_key` TEXT DEFAULT '', `extra_value` TEXT DEFAULT '', `text1` TEXT DEFAULT '', `text2` TEXT DEFAULT '', `text3` TEXT DEFAULT '', `text4` TEXT DEFAULT '', `text5` TEXT DEFAULT '', `text6` TEXT DEFAULT '', `text7` TEXT DEFAULT '', `text8` TEXT DEFAULT '', `text9` TEXT DEFAULT '', `text10` TEXT DEFAULT '', `text11` TEXT DEFAULT '', `text12` TEXT DEFAULT '', `text13` TEXT DEFAULT '', `text14` TEXT DEFAULT '', `text15` TEXT DEFAULT '', `text16` TEXT DEFAULT '', `text17` TEXT DEFAULT '', `text18` TEXT DEFAULT '', `text19` TEXT DEFAULT '', `text20` TEXT DEFAULT '', `ui_style` INTEGER NOT NULL DEFAULT 0, `template` INTEGER NOT NULL DEFAULT 0, `image` TEXT DEFAULT '', `battery_icon` TEXT DEFAULT '', PRIMARY KEY(`address`))");
                SQLite.a(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.a(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0c31144d7a2432ae4c3c9c582be38a3d')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void b(SQLiteConnection sQLiteConnection) {
                SQLite.a(sQLiteConnection, "DROP TABLE IF EXISTS `device`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void d(SQLiteConnection sQLiteConnection) {
                IotDeviceDatabase_Impl.this.t(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void f(SQLiteConnection sQLiteConnection) {
                DBUtil.a(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final RoomOpenDelegate.ValidationResult g(SQLiteConnection sQLiteConnection) {
                HashMap map = new HashMap(38);
                map.put("address", new TableInfo.Column("address", "TEXT", true, 1, null, 1));
                map.put("model_Id", new TableInfo.Column("model_Id", "TEXT", false, 0, "''", 1));
                map.put("color", new TableInfo.Column("color", "INTEGER", true, 0, "-1", 1));
                map.put("title", new TableInfo.Column("title", "TEXT", false, 0, "''", 1));
                map.put("subTitle", new TableInfo.Column("subTitle", "TEXT", false, 0, "''", 1));
                map.put("status", new TableInfo.Column("status", "TEXT", false, 0, "''", 1));
                map.put("battery_level", new TableInfo.Column("battery_level", "TEXT", false, 0, "''", 1));
                map.put("intent_type", new TableInfo.Column("intent_type", "TEXT", false, 0, "''", 1));
                map.put("intent_action", new TableInfo.Column("intent_action", "TEXT", false, 0, "''", 1));
                map.put("intent_package", new TableInfo.Column("intent_package", "TEXT", false, 0, "''", 1));
                map.put("intent_class", new TableInfo.Column("intent_class", "TEXT", false, 0, "''", 1));
                map.put("extra_type", new TableInfo.Column("extra_type", "TEXT", false, 0, "''", 1));
                map.put("extra_key", new TableInfo.Column("extra_key", "TEXT", false, 0, "''", 1));
                map.put("extra_value", new TableInfo.Column("extra_value", "TEXT", false, 0, "''", 1));
                map.put("text1", new TableInfo.Column("text1", "TEXT", false, 0, "''", 1));
                map.put("text2", new TableInfo.Column("text2", "TEXT", false, 0, "''", 1));
                map.put("text3", new TableInfo.Column("text3", "TEXT", false, 0, "''", 1));
                map.put("text4", new TableInfo.Column("text4", "TEXT", false, 0, "''", 1));
                map.put("text5", new TableInfo.Column("text5", "TEXT", false, 0, "''", 1));
                map.put("text6", new TableInfo.Column("text6", "TEXT", false, 0, "''", 1));
                map.put("text7", new TableInfo.Column("text7", "TEXT", false, 0, "''", 1));
                map.put("text8", new TableInfo.Column("text8", "TEXT", false, 0, "''", 1));
                map.put("text9", new TableInfo.Column("text9", "TEXT", false, 0, "''", 1));
                map.put("text10", new TableInfo.Column("text10", "TEXT", false, 0, "''", 1));
                map.put("text11", new TableInfo.Column("text11", "TEXT", false, 0, "''", 1));
                map.put("text12", new TableInfo.Column("text12", "TEXT", false, 0, "''", 1));
                map.put("text13", new TableInfo.Column("text13", "TEXT", false, 0, "''", 1));
                map.put("text14", new TableInfo.Column("text14", "TEXT", false, 0, "''", 1));
                map.put("text15", new TableInfo.Column("text15", "TEXT", false, 0, "''", 1));
                map.put("text16", new TableInfo.Column("text16", "TEXT", false, 0, "''", 1));
                map.put("text17", new TableInfo.Column("text17", "TEXT", false, 0, "''", 1));
                map.put("text18", new TableInfo.Column("text18", "TEXT", false, 0, "''", 1));
                map.put("text19", new TableInfo.Column("text19", "TEXT", false, 0, "''", 1));
                map.put("text20", new TableInfo.Column("text20", "TEXT", false, 0, "''", 1));
                map.put("ui_style", new TableInfo.Column("ui_style", "INTEGER", true, 0, "0", 1));
                map.put("template", new TableInfo.Column("template", "INTEGER", true, 0, "0", 1));
                map.put("image", new TableInfo.Column("image", "TEXT", false, 0, "''", 1));
                map.put("battery_icon", new TableInfo.Column("battery_icon", "TEXT", false, 0, "''", 1));
                TableInfo tableInfo = new TableInfo("device", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfoA = TableInfo.Companion.a(sQLiteConnection, "device");
                if (tableInfo.equals(tableInfoA)) {
                    return new RoomOpenDelegate.ValidationResult(null, true);
                }
                return new RoomOpenDelegate.ValidationResult("device(com.moto.smartconnect.iot.provider.bean.IotDevice).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoA, false);
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void c(SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public final void e(SQLiteConnection sQLiteConnection) {
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    public final List i(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final Set o() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map q() {
        HashMap map = new HashMap();
        map.put(IotDeviceDao.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.motorola.motobuds.iotsdk.database.IotDeviceDatabase
    public final IotDeviceDao y() {
        IotDeviceDao_Impl iotDeviceDao_Impl;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new IotDeviceDao_Impl(this);
                }
                iotDeviceDao_Impl = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iotDeviceDao_Impl;
    }
}
