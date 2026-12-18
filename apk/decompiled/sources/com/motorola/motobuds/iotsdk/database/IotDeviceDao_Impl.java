package com.motorola.motobuds.iotsdk.database;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.EntityUpsertAdapter;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import defpackage.g8;
import defpackage.q1;
import defpackage.v2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class IotDeviceDao_Impl implements IotDeviceDao {
    public final IotDeviceDatabase_Impl a;
    public final EntityUpsertAdapter b = new EntityUpsertAdapter(new AnonymousClass1(), new AnonymousClass2());

    /* JADX INFO: renamed from: com.motorola.motobuds.iotsdk.database.IotDeviceDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EntityInsertAdapter<IotDevice> {
        @Override // androidx.room.EntityInsertAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            IotDevice iotDevice = (IotDevice) obj;
            String str = iotDevice.address;
            if (str == null) {
                sQLiteStatement.u(1);
            } else {
                sQLiteStatement.q0(1, str);
            }
            String str2 = iotDevice.model_Id;
            if (str2 == null) {
                sQLiteStatement.u(2);
            } else {
                sQLiteStatement.q0(2, str2);
            }
            sQLiteStatement.p(iotDevice.color, 3);
            String str3 = iotDevice.title;
            if (str3 == null) {
                sQLiteStatement.u(4);
            } else {
                sQLiteStatement.q0(4, str3);
            }
            String str4 = iotDevice.subTitle;
            if (str4 == null) {
                sQLiteStatement.u(5);
            } else {
                sQLiteStatement.q0(5, str4);
            }
            String str5 = iotDevice.status;
            if (str5 == null) {
                sQLiteStatement.u(6);
            } else {
                sQLiteStatement.q0(6, str5);
            }
            String str6 = iotDevice.battery_level;
            if (str6 == null) {
                sQLiteStatement.u(7);
            } else {
                sQLiteStatement.q0(7, str6);
            }
            String str7 = iotDevice.intent_type;
            if (str7 == null) {
                sQLiteStatement.u(8);
            } else {
                sQLiteStatement.q0(8, str7);
            }
            String str8 = iotDevice.intent_action;
            if (str8 == null) {
                sQLiteStatement.u(9);
            } else {
                sQLiteStatement.q0(9, str8);
            }
            String str9 = iotDevice.intent_package;
            if (str9 == null) {
                sQLiteStatement.u(10);
            } else {
                sQLiteStatement.q0(10, str9);
            }
            String str10 = iotDevice.intent_class;
            if (str10 == null) {
                sQLiteStatement.u(11);
            } else {
                sQLiteStatement.q0(11, str10);
            }
            String str11 = iotDevice.extra_type;
            if (str11 == null) {
                sQLiteStatement.u(12);
            } else {
                sQLiteStatement.q0(12, str11);
            }
            String str12 = iotDevice.extra_key;
            if (str12 == null) {
                sQLiteStatement.u(13);
            } else {
                sQLiteStatement.q0(13, str12);
            }
            String str13 = iotDevice.extra_value;
            if (str13 == null) {
                sQLiteStatement.u(14);
            } else {
                sQLiteStatement.q0(14, str13);
            }
            String str14 = iotDevice.text1;
            if (str14 == null) {
                sQLiteStatement.u(15);
            } else {
                sQLiteStatement.q0(15, str14);
            }
            String str15 = iotDevice.text2;
            if (str15 == null) {
                sQLiteStatement.u(16);
            } else {
                sQLiteStatement.q0(16, str15);
            }
            String str16 = iotDevice.text3;
            if (str16 == null) {
                sQLiteStatement.u(17);
            } else {
                sQLiteStatement.q0(17, str16);
            }
            String str17 = iotDevice.text4;
            if (str17 == null) {
                sQLiteStatement.u(18);
            } else {
                sQLiteStatement.q0(18, str17);
            }
            String str18 = iotDevice.text5;
            if (str18 == null) {
                sQLiteStatement.u(19);
            } else {
                sQLiteStatement.q0(19, str18);
            }
            String str19 = iotDevice.text6;
            if (str19 == null) {
                sQLiteStatement.u(20);
            } else {
                sQLiteStatement.q0(20, str19);
            }
            String str20 = iotDevice.text7;
            if (str20 == null) {
                sQLiteStatement.u(21);
            } else {
                sQLiteStatement.q0(21, str20);
            }
            String str21 = iotDevice.text8;
            if (str21 == null) {
                sQLiteStatement.u(22);
            } else {
                sQLiteStatement.q0(22, str21);
            }
            String str22 = iotDevice.text9;
            if (str22 == null) {
                sQLiteStatement.u(23);
            } else {
                sQLiteStatement.q0(23, str22);
            }
            String str23 = iotDevice.text10;
            if (str23 == null) {
                sQLiteStatement.u(24);
            } else {
                sQLiteStatement.q0(24, str23);
            }
            String str24 = iotDevice.text11;
            if (str24 == null) {
                sQLiteStatement.u(25);
            } else {
                sQLiteStatement.q0(25, str24);
            }
            String str25 = iotDevice.text12;
            if (str25 == null) {
                sQLiteStatement.u(26);
            } else {
                sQLiteStatement.q0(26, str25);
            }
            String str26 = iotDevice.text13;
            if (str26 == null) {
                sQLiteStatement.u(27);
            } else {
                sQLiteStatement.q0(27, str26);
            }
            String str27 = iotDevice.text14;
            if (str27 == null) {
                sQLiteStatement.u(28);
            } else {
                sQLiteStatement.q0(28, str27);
            }
            String str28 = iotDevice.text15;
            if (str28 == null) {
                sQLiteStatement.u(29);
            } else {
                sQLiteStatement.q0(29, str28);
            }
            String str29 = iotDevice.text16;
            if (str29 == null) {
                sQLiteStatement.u(30);
            } else {
                sQLiteStatement.q0(30, str29);
            }
            String str30 = iotDevice.text17;
            if (str30 == null) {
                sQLiteStatement.u(31);
            } else {
                sQLiteStatement.q0(31, str30);
            }
            String str31 = iotDevice.text18;
            if (str31 == null) {
                sQLiteStatement.u(32);
            } else {
                sQLiteStatement.q0(32, str31);
            }
            String str32 = iotDevice.text19;
            if (str32 == null) {
                sQLiteStatement.u(33);
            } else {
                sQLiteStatement.q0(33, str32);
            }
            String str33 = iotDevice.text20;
            if (str33 == null) {
                sQLiteStatement.u(34);
            } else {
                sQLiteStatement.q0(34, str33);
            }
            sQLiteStatement.p(iotDevice.ui_style, 35);
            sQLiteStatement.p(iotDevice.template, 36);
            String str34 = iotDevice.image;
            if (str34 == null) {
                sQLiteStatement.u(37);
            } else {
                sQLiteStatement.q0(37, str34);
            }
            String str35 = iotDevice.battery_icon;
            if (str35 == null) {
                sQLiteStatement.u(38);
            } else {
                sQLiteStatement.q0(38, str35);
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        public final String b() {
            return "INSERT INTO `device` (`address`,`model_Id`,`color`,`title`,`subTitle`,`status`,`battery_level`,`intent_type`,`intent_action`,`intent_package`,`intent_class`,`extra_type`,`extra_key`,`extra_value`,`text1`,`text2`,`text3`,`text4`,`text5`,`text6`,`text7`,`text8`,`text9`,`text10`,`text11`,`text12`,`text13`,`text14`,`text15`,`text16`,`text17`,`text18`,`text19`,`text20`,`ui_style`,`template`,`image`,`battery_icon`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.iotsdk.database.IotDeviceDao_Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends EntityDeleteOrUpdateAdapter<IotDevice> {
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final void a(SQLiteStatement sQLiteStatement, Object obj) {
            IotDevice iotDevice = (IotDevice) obj;
            String str = iotDevice.address;
            if (str == null) {
                sQLiteStatement.u(1);
            } else {
                sQLiteStatement.q0(1, str);
            }
            String str2 = iotDevice.model_Id;
            if (str2 == null) {
                sQLiteStatement.u(2);
            } else {
                sQLiteStatement.q0(2, str2);
            }
            sQLiteStatement.p(iotDevice.color, 3);
            String str3 = iotDevice.title;
            if (str3 == null) {
                sQLiteStatement.u(4);
            } else {
                sQLiteStatement.q0(4, str3);
            }
            String str4 = iotDevice.subTitle;
            if (str4 == null) {
                sQLiteStatement.u(5);
            } else {
                sQLiteStatement.q0(5, str4);
            }
            String str5 = iotDevice.status;
            if (str5 == null) {
                sQLiteStatement.u(6);
            } else {
                sQLiteStatement.q0(6, str5);
            }
            String str6 = iotDevice.battery_level;
            if (str6 == null) {
                sQLiteStatement.u(7);
            } else {
                sQLiteStatement.q0(7, str6);
            }
            String str7 = iotDevice.intent_type;
            if (str7 == null) {
                sQLiteStatement.u(8);
            } else {
                sQLiteStatement.q0(8, str7);
            }
            String str8 = iotDevice.intent_action;
            if (str8 == null) {
                sQLiteStatement.u(9);
            } else {
                sQLiteStatement.q0(9, str8);
            }
            String str9 = iotDevice.intent_package;
            if (str9 == null) {
                sQLiteStatement.u(10);
            } else {
                sQLiteStatement.q0(10, str9);
            }
            String str10 = iotDevice.intent_class;
            if (str10 == null) {
                sQLiteStatement.u(11);
            } else {
                sQLiteStatement.q0(11, str10);
            }
            String str11 = iotDevice.extra_type;
            if (str11 == null) {
                sQLiteStatement.u(12);
            } else {
                sQLiteStatement.q0(12, str11);
            }
            String str12 = iotDevice.extra_key;
            if (str12 == null) {
                sQLiteStatement.u(13);
            } else {
                sQLiteStatement.q0(13, str12);
            }
            String str13 = iotDevice.extra_value;
            if (str13 == null) {
                sQLiteStatement.u(14);
            } else {
                sQLiteStatement.q0(14, str13);
            }
            String str14 = iotDevice.text1;
            if (str14 == null) {
                sQLiteStatement.u(15);
            } else {
                sQLiteStatement.q0(15, str14);
            }
            String str15 = iotDevice.text2;
            if (str15 == null) {
                sQLiteStatement.u(16);
            } else {
                sQLiteStatement.q0(16, str15);
            }
            String str16 = iotDevice.text3;
            if (str16 == null) {
                sQLiteStatement.u(17);
            } else {
                sQLiteStatement.q0(17, str16);
            }
            String str17 = iotDevice.text4;
            if (str17 == null) {
                sQLiteStatement.u(18);
            } else {
                sQLiteStatement.q0(18, str17);
            }
            String str18 = iotDevice.text5;
            if (str18 == null) {
                sQLiteStatement.u(19);
            } else {
                sQLiteStatement.q0(19, str18);
            }
            String str19 = iotDevice.text6;
            if (str19 == null) {
                sQLiteStatement.u(20);
            } else {
                sQLiteStatement.q0(20, str19);
            }
            String str20 = iotDevice.text7;
            if (str20 == null) {
                sQLiteStatement.u(21);
            } else {
                sQLiteStatement.q0(21, str20);
            }
            String str21 = iotDevice.text8;
            if (str21 == null) {
                sQLiteStatement.u(22);
            } else {
                sQLiteStatement.q0(22, str21);
            }
            String str22 = iotDevice.text9;
            if (str22 == null) {
                sQLiteStatement.u(23);
            } else {
                sQLiteStatement.q0(23, str22);
            }
            String str23 = iotDevice.text10;
            if (str23 == null) {
                sQLiteStatement.u(24);
            } else {
                sQLiteStatement.q0(24, str23);
            }
            String str24 = iotDevice.text11;
            if (str24 == null) {
                sQLiteStatement.u(25);
            } else {
                sQLiteStatement.q0(25, str24);
            }
            String str25 = iotDevice.text12;
            if (str25 == null) {
                sQLiteStatement.u(26);
            } else {
                sQLiteStatement.q0(26, str25);
            }
            String str26 = iotDevice.text13;
            if (str26 == null) {
                sQLiteStatement.u(27);
            } else {
                sQLiteStatement.q0(27, str26);
            }
            String str27 = iotDevice.text14;
            if (str27 == null) {
                sQLiteStatement.u(28);
            } else {
                sQLiteStatement.q0(28, str27);
            }
            String str28 = iotDevice.text15;
            if (str28 == null) {
                sQLiteStatement.u(29);
            } else {
                sQLiteStatement.q0(29, str28);
            }
            String str29 = iotDevice.text16;
            if (str29 == null) {
                sQLiteStatement.u(30);
            } else {
                sQLiteStatement.q0(30, str29);
            }
            String str30 = iotDevice.text17;
            if (str30 == null) {
                sQLiteStatement.u(31);
            } else {
                sQLiteStatement.q0(31, str30);
            }
            String str31 = iotDevice.text18;
            if (str31 == null) {
                sQLiteStatement.u(32);
            } else {
                sQLiteStatement.q0(32, str31);
            }
            String str32 = iotDevice.text19;
            if (str32 == null) {
                sQLiteStatement.u(33);
            } else {
                sQLiteStatement.q0(33, str32);
            }
            String str33 = iotDevice.text20;
            if (str33 == null) {
                sQLiteStatement.u(34);
            } else {
                sQLiteStatement.q0(34, str33);
            }
            sQLiteStatement.p(iotDevice.ui_style, 35);
            sQLiteStatement.p(iotDevice.template, 36);
            String str34 = iotDevice.image;
            if (str34 == null) {
                sQLiteStatement.u(37);
            } else {
                sQLiteStatement.q0(37, str34);
            }
            String str35 = iotDevice.battery_icon;
            if (str35 == null) {
                sQLiteStatement.u(38);
            } else {
                sQLiteStatement.q0(38, str35);
            }
            String str36 = iotDevice.address;
            if (str36 == null) {
                sQLiteStatement.u(39);
            } else {
                sQLiteStatement.q0(39, str36);
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public final String b() {
            return "UPDATE `device` SET `address` = ?,`model_Id` = ?,`color` = ?,`title` = ?,`subTitle` = ?,`status` = ?,`battery_level` = ?,`intent_type` = ?,`intent_action` = ?,`intent_package` = ?,`intent_class` = ?,`extra_type` = ?,`extra_key` = ?,`extra_value` = ?,`text1` = ?,`text2` = ?,`text3` = ?,`text4` = ?,`text5` = ?,`text6` = ?,`text7` = ?,`text8` = ?,`text9` = ?,`text10` = ?,`text11` = ?,`text12` = ?,`text13` = ?,`text14` = ?,`text15` = ?,`text16` = ?,`text17` = ?,`text18` = ?,`text19` = ?,`text20` = ?,`ui_style` = ?,`template` = ?,`image` = ?,`battery_icon` = ? WHERE `address` = ?";
        }
    }

    public IotDeviceDao_Impl(IotDeviceDatabase_Impl iotDeviceDatabase_Impl) {
        this.a = iotDeviceDatabase_Impl;
    }

    @Override // com.motorola.motobuds.iotsdk.database.IotDeviceDao
    public final int delete(String str) {
        return ((Integer) DBUtil.c(this.a, false, true, new v2(str, 12))).intValue();
    }

    @Override // com.motorola.motobuds.iotsdk.database.IotDeviceDao
    public final List getAllIotDevices() {
        return (List) DBUtil.c(this.a, true, false, new g8(10));
    }

    @Override // com.motorola.motobuds.iotsdk.database.IotDeviceDao
    public final IotDevice getIotDeviceWithAddress(String str) {
        return (IotDevice) DBUtil.c(this.a, true, false, new v2(str, 11));
    }

    @Override // com.motorola.motobuds.iotsdk.database.IotDeviceDao
    public final long updateIotDeviceEntity(IotDevice iotDevice) {
        iotDevice.getClass();
        return ((Long) DBUtil.c(this.a, false, true, new q1(this, 21, iotDevice))).longValue();
    }
}
