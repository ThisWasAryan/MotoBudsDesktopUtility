package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.data.BTDeviceDetails;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    public /* synthetic */ v2(String str, int i) {
        this.f = i;
        this.g = str;
    }

    private final Object b(Object obj) throws Exception {
        String str = this.g;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT * FROM gemini_metrics_table WHERE br_edr_address = ? LIMIT 1");
        try {
            sQLiteStatementS1.q0(1, str);
            return sQLiteStatementS1.J1() ? new GeminiMetricsEntity(sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "br_edr_address")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "nc_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "nc_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "vb_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "vb_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "dc_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "dc_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "ie_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "ie_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "ct_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "ct_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "cr_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "cr_fail_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "eq_success_cnt")), (int) sQLiteStatementS1.getLong(SQLiteStatementUtil.c(sQLiteStatementS1, "eq_fail_cnt"))) : null;
        } finally {
            sQLiteStatementS1.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object c(Object obj) throws Exception {
        SQLiteStatement sQLiteStatementS1 = ((SQLiteConnection) obj).S1("SELECT * FROM device where address = ?");
        String str = this.g;
        try {
            if (str == null) {
                sQLiteStatementS1.u(1);
            } else {
                sQLiteStatementS1.q0(1, str);
            }
            int iC = SQLiteStatementUtil.c(sQLiteStatementS1, "address");
            int iC2 = SQLiteStatementUtil.c(sQLiteStatementS1, "model_Id");
            int iC3 = SQLiteStatementUtil.c(sQLiteStatementS1, "color");
            int iC4 = SQLiteStatementUtil.c(sQLiteStatementS1, "title");
            int iC5 = SQLiteStatementUtil.c(sQLiteStatementS1, "subTitle");
            int iC6 = SQLiteStatementUtil.c(sQLiteStatementS1, "status");
            int iC7 = SQLiteStatementUtil.c(sQLiteStatementS1, "battery_level");
            int iC8 = SQLiteStatementUtil.c(sQLiteStatementS1, "intent_type");
            int iC9 = SQLiteStatementUtil.c(sQLiteStatementS1, "intent_action");
            int iC10 = SQLiteStatementUtil.c(sQLiteStatementS1, "intent_package");
            int iC11 = SQLiteStatementUtil.c(sQLiteStatementS1, "intent_class");
            int iC12 = SQLiteStatementUtil.c(sQLiteStatementS1, "extra_type");
            int iC13 = SQLiteStatementUtil.c(sQLiteStatementS1, "extra_key");
            int iC14 = SQLiteStatementUtil.c(sQLiteStatementS1, "extra_value");
            int iC15 = SQLiteStatementUtil.c(sQLiteStatementS1, "text1");
            int iC16 = SQLiteStatementUtil.c(sQLiteStatementS1, "text2");
            int iC17 = SQLiteStatementUtil.c(sQLiteStatementS1, "text3");
            int iC18 = SQLiteStatementUtil.c(sQLiteStatementS1, "text4");
            int iC19 = SQLiteStatementUtil.c(sQLiteStatementS1, "text5");
            int iC20 = SQLiteStatementUtil.c(sQLiteStatementS1, "text6");
            int iC21 = SQLiteStatementUtil.c(sQLiteStatementS1, "text7");
            int iC22 = SQLiteStatementUtil.c(sQLiteStatementS1, "text8");
            int iC23 = SQLiteStatementUtil.c(sQLiteStatementS1, "text9");
            int iC24 = SQLiteStatementUtil.c(sQLiteStatementS1, "text10");
            int iC25 = SQLiteStatementUtil.c(sQLiteStatementS1, "text11");
            int iC26 = SQLiteStatementUtil.c(sQLiteStatementS1, "text12");
            int iC27 = SQLiteStatementUtil.c(sQLiteStatementS1, "text13");
            int iC28 = SQLiteStatementUtil.c(sQLiteStatementS1, "text14");
            int iC29 = SQLiteStatementUtil.c(sQLiteStatementS1, "text15");
            int iC30 = SQLiteStatementUtil.c(sQLiteStatementS1, "text16");
            int iC31 = SQLiteStatementUtil.c(sQLiteStatementS1, "text17");
            int iC32 = SQLiteStatementUtil.c(sQLiteStatementS1, "text18");
            int iC33 = SQLiteStatementUtil.c(sQLiteStatementS1, "text19");
            int iC34 = SQLiteStatementUtil.c(sQLiteStatementS1, "text20");
            int iC35 = SQLiteStatementUtil.c(sQLiteStatementS1, "ui_style");
            int iC36 = SQLiteStatementUtil.c(sQLiteStatementS1, "template");
            int iC37 = SQLiteStatementUtil.c(sQLiteStatementS1, "image");
            int iC38 = SQLiteStatementUtil.c(sQLiteStatementS1, "battery_icon");
            Object iotDevice = null;
            if (sQLiteStatementS1.J1()) {
                iotDevice = new IotDevice(sQLiteStatementS1.isNull(iC) ? null : sQLiteStatementS1.a1(iC), sQLiteStatementS1.isNull(iC2) ? null : sQLiteStatementS1.a1(iC2), (int) sQLiteStatementS1.getLong(iC3), (int) sQLiteStatementS1.getLong(iC35), (int) sQLiteStatementS1.getLong(iC36), sQLiteStatementS1.isNull(iC37) ? null : sQLiteStatementS1.a1(iC37), sQLiteStatementS1.isNull(iC4) ? null : sQLiteStatementS1.a1(iC4), sQLiteStatementS1.isNull(iC5) ? null : sQLiteStatementS1.a1(iC5), sQLiteStatementS1.isNull(iC6) ? null : sQLiteStatementS1.a1(iC6), sQLiteStatementS1.isNull(iC38) ? null : sQLiteStatementS1.a1(iC38), sQLiteStatementS1.isNull(iC7) ? null : sQLiteStatementS1.a1(iC7), sQLiteStatementS1.isNull(iC8) ? null : sQLiteStatementS1.a1(iC8), sQLiteStatementS1.isNull(iC9) ? null : sQLiteStatementS1.a1(iC9), sQLiteStatementS1.isNull(iC10) ? null : sQLiteStatementS1.a1(iC10), sQLiteStatementS1.isNull(iC11) ? null : sQLiteStatementS1.a1(iC11), sQLiteStatementS1.isNull(iC12) ? null : sQLiteStatementS1.a1(iC12), sQLiteStatementS1.isNull(iC13) ? null : sQLiteStatementS1.a1(iC13), sQLiteStatementS1.isNull(iC14) ? null : sQLiteStatementS1.a1(iC14), sQLiteStatementS1.isNull(iC15) ? null : sQLiteStatementS1.a1(iC15), sQLiteStatementS1.isNull(iC16) ? null : sQLiteStatementS1.a1(iC16), sQLiteStatementS1.isNull(iC17) ? null : sQLiteStatementS1.a1(iC17), sQLiteStatementS1.isNull(iC18) ? null : sQLiteStatementS1.a1(iC18), sQLiteStatementS1.isNull(iC19) ? null : sQLiteStatementS1.a1(iC19), sQLiteStatementS1.isNull(iC20) ? null : sQLiteStatementS1.a1(iC20), sQLiteStatementS1.isNull(iC21) ? null : sQLiteStatementS1.a1(iC21), sQLiteStatementS1.isNull(iC22) ? null : sQLiteStatementS1.a1(iC22), sQLiteStatementS1.isNull(iC23) ? null : sQLiteStatementS1.a1(iC23), sQLiteStatementS1.isNull(iC24) ? null : sQLiteStatementS1.a1(iC24), sQLiteStatementS1.isNull(iC25) ? null : sQLiteStatementS1.a1(iC25), sQLiteStatementS1.isNull(iC26) ? null : sQLiteStatementS1.a1(iC26), sQLiteStatementS1.isNull(iC27) ? null : sQLiteStatementS1.a1(iC27), sQLiteStatementS1.isNull(iC28) ? null : sQLiteStatementS1.a1(iC28), sQLiteStatementS1.isNull(iC29) ? null : sQLiteStatementS1.a1(iC29), sQLiteStatementS1.isNull(iC30) ? null : sQLiteStatementS1.a1(iC30), sQLiteStatementS1.isNull(iC31) ? null : sQLiteStatementS1.a1(iC31), sQLiteStatementS1.isNull(iC32) ? null : sQLiteStatementS1.a1(iC32), sQLiteStatementS1.isNull(iC33) ? null : sQLiteStatementS1.a1(iC33), sQLiteStatementS1.isNull(iC34) ? null : sQLiteStatementS1.a1(iC34));
            }
            sQLiteStatementS1.close();
            return iotDevice;
        } catch (Throwable th) {
            sQLiteStatementS1.close();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        BudsEntity budsEntity;
        BudsMetricsEntity budsMetricsEntity;
        FirmwareEntity firmwareEntity;
        int i = this.f;
        Unit unit = Unit.a;
        String str = this.g;
        switch (i) {
            case 0:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT * FROM scan_buds_table WHERE br_edr_address = ? AND advertisement_address = ?");
                try {
                    sQLiteStatementS1.q0(1, str);
                    sQLiteStatementS1.q0(2, str);
                    return sQLiteStatementS1.J1() ? new ScanBudsEntity(sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "advertisement_address")), sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "device_name")), sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "model_id")), sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "colour_code")), sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "capability")), sQLiteStatementS1.a1(SQLiteStatementUtil.c(sQLiteStatementS1, "br_edr_address"))) : null;
                } finally {
                    sQLiteStatementS1.close();
                }
            case 1:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection2.S1("DELETE FROM firmware_table WHERE address = ?");
                try {
                    sQLiteStatementS2.q0(1, str);
                    sQLiteStatementS2.J1();
                    return unit;
                } finally {
                    sQLiteStatementS2.close();
                }
            case 2:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                SQLiteStatement sQLiteStatementS3 = sQLiteConnection3.S1("SELECT * FROM buds_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS3.q0(1, str);
                    int iC = SQLiteStatementUtil.c(sQLiteStatementS3, "br_edr_address");
                    int iC2 = SQLiteStatementUtil.c(sQLiteStatementS3, "ble_address");
                    int iC3 = SQLiteStatementUtil.c(sQLiteStatementS3, "primary_bud");
                    int iC4 = SQLiteStatementUtil.c(sQLiteStatementS3, "model_id");
                    int iC5 = SQLiteStatementUtil.c(sQLiteStatementS3, "personalized_name");
                    int iC6 = SQLiteStatementUtil.c(sQLiteStatementS3, "adaptation_status");
                    int iC7 = SQLiteStatementUtil.c(sQLiteStatementS3, "adaptation_scheme_status");
                    int iC8 = SQLiteStatementUtil.c(sQLiteStatementS3, "anc_mode");
                    int iC9 = SQLiteStatementUtil.c(sQLiteStatementS3, "anc_type");
                    int iC10 = SQLiteStatementUtil.c(sQLiteStatementS3, "hardware_info");
                    int iC11 = SQLiteStatementUtil.c(sQLiteStatementS3, "battery_info");
                    int iC12 = SQLiteStatementUtil.c(sQLiteStatementS3, "equaliser_config");
                    int iC13 = SQLiteStatementUtil.c(sQLiteStatementS3, "equaliser_custom");
                    int iC14 = SQLiteStatementUtil.c(sQLiteStatementS3, "in_ear_config");
                    int iC15 = SQLiteStatementUtil.c(sQLiteStatementS3, "hi_res");
                    int iC16 = SQLiteStatementUtil.c(sQLiteStatementS3, "gaming_mode");
                    int iC17 = SQLiteStatementUtil.c(sQLiteStatementS3, "le_audio");
                    int iC18 = SQLiteStatementUtil.c(sQLiteStatementS3, "dual_connection");
                    int iC19 = SQLiteStatementUtil.c(sQLiteStatementS3, "volume_boost");
                    int iC20 = SQLiteStatementUtil.c(sQLiteStatementS3, "colour_code");
                    int iC21 = SQLiteStatementUtil.c(sQLiteStatementS3, "crystal_talk_config");
                    int iC22 = SQLiteStatementUtil.c(sQLiteStatementS3, "auto_volume");
                    int iC23 = SQLiteStatementUtil.c(sQLiteStatementS3, "bass_enhancement");
                    int iC24 = SQLiteStatementUtil.c(sQLiteStatementS3, "case_recording");
                    int iC25 = SQLiteStatementUtil.c(sQLiteStatementS3, "side_to_Side");
                    int iC26 = SQLiteStatementUtil.c(sQLiteStatementS3, "up_and_down");
                    int iC27 = SQLiteStatementUtil.c(sQLiteStatementS3, "side_to_side_toggle");
                    int iC28 = SQLiteStatementUtil.c(sQLiteStatementS3, "up_and_down_toggle");
                    int iC29 = SQLiteStatementUtil.c(sQLiteStatementS3, "channel_id");
                    int iC30 = SQLiteStatementUtil.c(sQLiteStatementS3, "firmware_version");
                    int iC31 = SQLiteStatementUtil.c(sQLiteStatementS3, "buds_serial");
                    int iC32 = SQLiteStatementUtil.c(sQLiteStatementS3, "audio_sharing");
                    int iC33 = SQLiteStatementUtil.c(sQLiteStatementS3, "live_translation");
                    int iC34 = SQLiteStatementUtil.c(sQLiteStatementS3, "sound_recognition");
                    int iC35 = SQLiteStatementUtil.c(sQLiteStatementS3, "device_uuid");
                    int iC36 = SQLiteStatementUtil.c(sQLiteStatementS3, "set_cmp");
                    int iC37 = SQLiteStatementUtil.c(sQLiteStatementS3, "conv_aware");
                    int iC38 = SQLiteStatementUtil.c(sQLiteStatementS3, "boost_voice");
                    int iC39 = SQLiteStatementUtil.c(sQLiteStatementS3, "max_vol_prot");
                    int iC40 = SQLiteStatementUtil.c(sQLiteStatementS3, "leak_comp");
                    int iC41 = SQLiteStatementUtil.c(sQLiteStatementS3, "onb_step");
                    if (sQLiteStatementS3.J1()) {
                        budsEntity = new BudsEntity(sQLiteStatementS3.a1(iC), sQLiteStatementS3.a1(iC2), (int) sQLiteStatementS3.getLong(iC3), sQLiteStatementS3.a1(iC4), sQLiteStatementS3.a1(iC5), (int) sQLiteStatementS3.getLong(iC6), (int) sQLiteStatementS3.getLong(iC7), (int) sQLiteStatementS3.getLong(iC8), (int) sQLiteStatementS3.getLong(iC9), sQLiteStatementS3.a1(iC10), sQLiteStatementS3.a1(iC11), sQLiteStatementS3.a1(iC12), sQLiteStatementS3.a1(iC13), (int) sQLiteStatementS3.getLong(iC14), (int) sQLiteStatementS3.getLong(iC15), (int) sQLiteStatementS3.getLong(iC16), (int) sQLiteStatementS3.getLong(iC17), (int) sQLiteStatementS3.getLong(iC18), (int) sQLiteStatementS3.getLong(iC19), sQLiteStatementS3.a1(iC20), (int) sQLiteStatementS3.getLong(iC21), (int) sQLiteStatementS3.getLong(iC22), (int) sQLiteStatementS3.getLong(iC23), (int) sQLiteStatementS3.getLong(iC24), (int) sQLiteStatementS3.getLong(iC25), (int) sQLiteStatementS3.getLong(iC26), ((int) sQLiteStatementS3.getLong(iC27)) != 0, ((int) sQLiteStatementS3.getLong(iC28)) != 0, (int) sQLiteStatementS3.getLong(iC29), sQLiteStatementS3.a1(iC30), sQLiteStatementS3.a1(iC31), (int) sQLiteStatementS3.getLong(iC32), (int) sQLiteStatementS3.getLong(iC33), (int) sQLiteStatementS3.getLong(iC34), sQLiteStatementS3.a1(iC35), (int) sQLiteStatementS3.getLong(iC36), (int) sQLiteStatementS3.getLong(iC37), (int) sQLiteStatementS3.getLong(iC38), (int) sQLiteStatementS3.getLong(iC39), (int) sQLiteStatementS3.getLong(iC40), (int) sQLiteStatementS3.getLong(iC41));
                    } else {
                        budsEntity = null;
                    }
                    return budsEntity;
                } finally {
                    sQLiteStatementS3.close();
                }
            case 3:
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                SQLiteStatement sQLiteStatementS4 = sQLiteConnection4.S1("SELECT * FROM buds_usage_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS4.q0(1, str);
                    int iC42 = SQLiteStatementUtil.c(sQLiteStatementS4, "br_edr_address");
                    int iC43 = SQLiteStatementUtil.c(sQLiteStatementS4, "connected_at");
                    int iC44 = SQLiteStatementUtil.c(sQLiteStatementS4, "id");
                    int iC45 = SQLiteStatementUtil.c(sQLiteStatementS4, "disconnected_at");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementS4.J1()) {
                        BudsUsageEntity budsUsageEntity = new BudsUsageEntity(sQLiteStatementS4.a1(iC42), sQLiteStatementS4.getLong(iC43));
                        budsUsageEntity.setId((int) sQLiteStatementS4.getLong(iC44));
                        budsUsageEntity.setDisconnectedAt(sQLiteStatementS4.getLong(iC45));
                        arrayList.add(budsUsageEntity);
                    }
                    sQLiteStatementS4.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementS4.close();
                    throw th;
                }
            case 4:
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                SQLiteStatement sQLiteStatementS5 = sQLiteConnection5.S1("SELECT personalized_name FROM buds_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS5.q0(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementS5.J1()) {
                        arrayList2.add(sQLiteStatementS5.a1(0));
                    }
                    sQLiteStatementS5.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    sQLiteStatementS5.close();
                    throw th2;
                }
            case 5:
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                SQLiteStatement sQLiteStatementS6 = sQLiteConnection6.S1("SELECT * FROM buds_metrics_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS6.q0(1, str);
                    int iC46 = SQLiteStatementUtil.c(sQLiteStatementS6, "br_edr_address");
                    int iC47 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_dbl_tap");
                    int iC48 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_dbl_tap");
                    int iC49 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_trp_tap");
                    int iC50 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_trp_tap");
                    int iC51 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_long_tap");
                    int iC52 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_long_tap");
                    int iC53 = SQLiteStatementUtil.c(sQLiteStatementS6, "fit");
                    int iC54 = SQLiteStatementUtil.c(sQLiteStatementS6, "ring");
                    int iC55 = SQLiteStatementUtil.c(sQLiteStatementS6, "tut");
                    int iC56 = SQLiteStatementUtil.c(sQLiteStatementS6, "home_wgt_uses");
                    int iC57 = SQLiteStatementUtil.c(sQLiteStatementS6, "cli_wgt_uses");
                    int iC58 = SQLiteStatementUtil.c(sQLiteStatementS6, "spa_aud");
                    int iC59 = SQLiteStatementUtil.c(sQLiteStatementS6, "spa_aud_sup");
                    int iC60 = SQLiteStatementUtil.c(sQLiteStatementS6, "le_audio_sup");
                    int iC61 = SQLiteStatementUtil.c(sQLiteStatementS6, "crystal_talk");
                    int iC62 = SQLiteStatementUtil.c(sQLiteStatementS6, "crystal_talk_sup");
                    int iC63 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_sl_tap");
                    int iC64 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_sl_tap");
                    int iC65 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_dbl_cnt");
                    int iC66 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_dbl_cnt");
                    int iC67 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_trp_cnt");
                    int iC68 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_trp_cnt");
                    int iC69 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_long_cnt");
                    int iC70 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_long_cnt");
                    int iC71 = SQLiteStatementUtil.c(sQLiteStatementS6, "left_sl_cnt");
                    int iC72 = SQLiteStatementUtil.c(sQLiteStatementS6, "right_sl_cnt");
                    int iC73 = SQLiteStatementUtil.c(sQLiteStatementS6, "cs_rec_cnt");
                    int iC74 = SQLiteStatementUtil.c(sQLiteStatementS6, "dual_cn_usage");
                    int iC75 = SQLiteStatementUtil.c(sQLiteStatementS6, "cn_dev_type");
                    int iC76 = SQLiteStatementUtil.c(sQLiteStatementS6, "fmd_dp_cnt");
                    int iC77 = SQLiteStatementUtil.c(sQLiteStatementS6, "in_app_pair");
                    int iC78 = SQLiteStatementUtil.c(sQLiteStatementS6, "pair_count");
                    int iC79 = SQLiteStatementUtil.c(sQLiteStatementS6, "nod_ges_cnt");
                    int iC80 = SQLiteStatementUtil.c(sQLiteStatementS6, "shake_ges_cnt");
                    int iC81 = SQLiteStatementUtil.c(sQLiteStatementS6, "music_play_left");
                    int iC82 = SQLiteStatementUtil.c(sQLiteStatementS6, "music_play_right");
                    int iC83 = SQLiteStatementUtil.c(sQLiteStatementS6, "call_play_left");
                    int iC84 = SQLiteStatementUtil.c(sQLiteStatementS6, "call_play_right");
                    int iC85 = SQLiteStatementUtil.c(sQLiteStatementS6, "channel_id");
                    int iC86 = SQLiteStatementUtil.c(sQLiteStatementS6, "side_to_side_toggle");
                    int iC87 = SQLiteStatementUtil.c(sQLiteStatementS6, "up_and_down_toggle");
                    int iC88 = SQLiteStatementUtil.c(sQLiteStatementS6, "audio_shr_host_cnt");
                    int iC89 = SQLiteStatementUtil.c(sQLiteStatementS6, "audio_shr_join_cnt");
                    int iC90 = SQLiteStatementUtil.c(sQLiteStatementS6, "live_translation");
                    int iC91 = SQLiteStatementUtil.c(sQLiteStatementS6, "sound_recognition");
                    int iC92 = SQLiteStatementUtil.c(sQLiteStatementS6, "ambient_snd");
                    int iC93 = SQLiteStatementUtil.c(sQLiteStatementS6, "sess_cnt");
                    int iC94 = SQLiteStatementUtil.c(sQLiteStatementS6, "sess_dur");
                    int iC95 = SQLiteStatementUtil.c(sQLiteStatementS6, "scrn_view");
                    if (sQLiteStatementS6.J1()) {
                        budsMetricsEntity = new BudsMetricsEntity(sQLiteStatementS6.a1(iC46), (int) sQLiteStatementS6.getLong(iC47), (int) sQLiteStatementS6.getLong(iC48), (int) sQLiteStatementS6.getLong(iC49), (int) sQLiteStatementS6.getLong(iC50), (int) sQLiteStatementS6.getLong(iC51), (int) sQLiteStatementS6.getLong(iC52), (int) sQLiteStatementS6.getLong(iC53), (int) sQLiteStatementS6.getLong(iC54), (int) sQLiteStatementS6.getLong(iC55), (int) sQLiteStatementS6.getLong(iC56), (int) sQLiteStatementS6.getLong(iC57), sQLiteStatementS6.isNull(iC58) ? null : Integer.valueOf((int) sQLiteStatementS6.getLong(iC58)), sQLiteStatementS6.isNull(iC59) ? null : Integer.valueOf((int) sQLiteStatementS6.getLong(iC59)), sQLiteStatementS6.isNull(iC60) ? null : Integer.valueOf((int) sQLiteStatementS6.getLong(iC60)), sQLiteStatementS6.isNull(iC61) ? null : Integer.valueOf((int) sQLiteStatementS6.getLong(iC61)), sQLiteStatementS6.isNull(iC62) ? null : Integer.valueOf((int) sQLiteStatementS6.getLong(iC62)), (int) sQLiteStatementS6.getLong(iC63), (int) sQLiteStatementS6.getLong(iC64), (int) sQLiteStatementS6.getLong(iC65), (int) sQLiteStatementS6.getLong(iC66), (int) sQLiteStatementS6.getLong(iC67), (int) sQLiteStatementS6.getLong(iC68), (int) sQLiteStatementS6.getLong(iC69), (int) sQLiteStatementS6.getLong(iC70), (int) sQLiteStatementS6.getLong(iC71), (int) sQLiteStatementS6.getLong(iC72), (int) sQLiteStatementS6.getLong(iC73), (int) sQLiteStatementS6.getLong(iC74), (int) sQLiteStatementS6.getLong(iC75), (int) sQLiteStatementS6.getLong(iC76), (int) sQLiteStatementS6.getLong(iC77), (int) sQLiteStatementS6.getLong(iC78), (int) sQLiteStatementS6.getLong(iC79), (int) sQLiteStatementS6.getLong(iC80), (int) sQLiteStatementS6.getLong(iC81), (int) sQLiteStatementS6.getLong(iC82), (int) sQLiteStatementS6.getLong(iC83), (int) sQLiteStatementS6.getLong(iC84), (int) sQLiteStatementS6.getLong(iC85), ((int) sQLiteStatementS6.getLong(iC86)) != 0, ((int) sQLiteStatementS6.getLong(iC87)) != 0, (int) sQLiteStatementS6.getLong(iC88), (int) sQLiteStatementS6.getLong(iC89), (int) sQLiteStatementS6.getLong(iC90), (int) sQLiteStatementS6.getLong(iC91), (int) sQLiteStatementS6.getLong(iC92), (int) sQLiteStatementS6.getLong(iC93), (int) sQLiteStatementS6.getLong(iC94), sQLiteStatementS6.a1(iC95));
                    } else {
                        budsMetricsEntity = null;
                    }
                    return budsMetricsEntity;
                } finally {
                    sQLiteStatementS6.close();
                }
            case 6:
                SQLiteConnection sQLiteConnection7 = (SQLiteConnection) obj;
                sQLiteConnection7.getClass();
                SQLiteStatement sQLiteStatementS7 = sQLiteConnection7.S1("SELECT * FROM firmware_table WHERE address = ?");
                try {
                    sQLiteStatementS7.q0(1, str);
                    int iC96 = SQLiteStatementUtil.c(sQLiteStatementS7, "address");
                    int iC97 = SQLiteStatementUtil.c(sQLiteStatementS7, "model_id");
                    int iC98 = SQLiteStatementUtil.c(sQLiteStatementS7, "color_id");
                    int iC99 = SQLiteStatementUtil.c(sQLiteStatementS7, "current_version");
                    int iC100 = SQLiteStatementUtil.c(sQLiteStatementS7, "current_version_code");
                    int iC101 = SQLiteStatementUtil.c(sQLiteStatementS7, "new_version");
                    int iC102 = SQLiteStatementUtil.c(sQLiteStatementS7, "new_version_code");
                    int iC103 = SQLiteStatementUtil.c(sQLiteStatementS7, "last_update_timestamp");
                    int iC104 = SQLiteStatementUtil.c(sQLiteStatementS7, "last_check_timestamp");
                    int iC105 = SQLiteStatementUtil.c(sQLiteStatementS7, "force_ota");
                    if (sQLiteStatementS7.J1()) {
                        firmwareEntity = new FirmwareEntity(sQLiteStatementS7.a1(iC96), sQLiteStatementS7.a1(iC97), sQLiteStatementS7.a1(iC98), (int) sQLiteStatementS7.getLong(iC99), sQLiteStatementS7.a1(iC100), (int) sQLiteStatementS7.getLong(iC101), sQLiteStatementS7.a1(iC102), sQLiteStatementS7.getLong(iC103), sQLiteStatementS7.getLong(iC104), ((int) sQLiteStatementS7.getLong(iC105)) != 0);
                    } else {
                        firmwareEntity = null;
                    }
                    return firmwareEntity;
                } finally {
                    sQLiteStatementS7.close();
                }
            case 7:
                SQLiteConnection sQLiteConnection8 = (SQLiteConnection) obj;
                sQLiteConnection8.getClass();
                SQLiteStatement sQLiteStatementS8 = sQLiteConnection8.S1("DELETE FROM buds_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS8.q0(1, str);
                    sQLiteStatementS8.J1();
                    return unit;
                } finally {
                    sQLiteStatementS8.close();
                }
            case 8:
                Pair pair = (Pair) obj;
                pair.getClass();
                return Boolean.valueOf(Intrinsics.a(pair.f, str));
            case 9:
                SQLiteConnection sQLiteConnection9 = (SQLiteConnection) obj;
                sQLiteConnection9.getClass();
                SQLiteStatement sQLiteStatementS9 = sQLiteConnection9.S1("DELETE FROM gemini_metrics_table WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS9.q0(1, str);
                    sQLiteStatementS9.J1();
                    return Integer.valueOf(SQLiteConnectionUtil.b(sQLiteConnection9));
                } finally {
                    sQLiteStatementS9.close();
                }
            case 10:
                return b(obj);
            case 11:
                return c(obj);
            case 12:
                SQLiteConnection sQLiteConnection10 = (SQLiteConnection) obj;
                SQLiteStatement sQLiteStatementS10 = sQLiteConnection10.S1("DELETE FROM device WHERE address = ?");
                try {
                    if (str == null) {
                        sQLiteStatementS10.u(1);
                    } else {
                        sQLiteStatementS10.q0(1, str);
                    }
                    sQLiteStatementS10.J1();
                    Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.b(sQLiteConnection10));
                    sQLiteStatementS10.close();
                    return numValueOf;
                } catch (Throwable th3) {
                    sQLiteStatementS10.close();
                    throw th3;
                }
            case 13:
                AudioShareBudBeacon audioShareBudBeacon = (AudioShareBudBeacon) obj;
                audioShareBudBeacon.getClass();
                return Boolean.valueOf(Intrinsics.a(audioShareBudBeacon.f.h, str));
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) obj;
                bTDeviceDetails.getClass();
                return Boolean.valueOf(Intrinsics.a(bTDeviceDetails.f.getAddress(), str));
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(Intrinsics.a((String) obj, str));
            case 16:
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.n(0, str);
                return unit;
            default:
                String str2 = (String) obj;
                str2.getClass();
                if (StringsKt.B(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
        }
    }
}
