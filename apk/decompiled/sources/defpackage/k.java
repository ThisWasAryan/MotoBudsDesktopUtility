package defpackage;

import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.widget.ImageView;
import androidx.appfunctions.internal.AppSearchAppFunctionReader;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadataDocument;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.app.SearchResult;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.airbnb.lottie.LottieAnimationView;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetrics;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.otalib.main.checkUpdate.builders.CheckRequestBuilder;
import com.motorola.otalib.main.checkUpdate.builders.CheckResponseBuilder;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.CookieUtilsKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function1 {
    public final /* synthetic */ int f;

    private final Object b(Object obj) throws Exception {
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT model_id, colour_code, anc_mode, hardware_info,in_ear_config, hi_res, gaming_mode, le_audio, dual_connection, adaptation_status,firmware_version,buds_serial,left_dbl_tap,right_dbl_tap,left_trp_tap,right_trp_tap,left_long_tap,right_long_tap,fit,ring,tut,home_wgt_uses,cli_wgt_uses,spa_aud,spa_aud_sup,le_audio_sup,br_edr_address,crystal_talk,crystal_talk_sup,auto_volume,bass_enhancement,case_recording,volume_boost,left_sl_tap,right_sl_tap,left_dbl_cnt,right_dbl_cnt,left_trp_cnt,right_trp_cnt,left_sl_cnt,right_sl_cnt,left_long_cnt,right_long_cnt,cs_rec_cnt,dual_cn_usage,cn_dev_type,fmd_dp_cnt,in_app_pair,pair_count,nod_ges_cnt,shake_ges_cnt,music_play_left,music_play_right,call_play_left,call_play_right,a.channel_id, a.side_to_side_toggle, a.up_and_down_toggle, audio_shr_host_cnt, audio_shr_join_cnt, a.live_translation, a.sound_recognition, a.set_cmp, a.conv_aware, a.boost_voice, a.max_vol_prot, a.leak_comp, ambient_snd, sess_cnt, sess_dur, a.onb_step, COALESCE(scrn_view, '') AS scrn_view FROM buds_table a LEFT JOIN buds_metrics_table USING (br_edr_address)");
        try {
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementS1.J1()) {
                String strA1 = sQLiteStatementS1.a1(0);
                String strA2 = sQLiteStatementS1.a1(1);
                int i = (int) sQLiteStatementS1.getLong(2);
                String strA3 = sQLiteStatementS1.a1(3);
                int i2 = (int) sQLiteStatementS1.getLong(4);
                int i3 = (int) sQLiteStatementS1.getLong(5);
                int i4 = (int) sQLiteStatementS1.getLong(6);
                int i5 = (int) sQLiteStatementS1.getLong(7);
                int i6 = (int) sQLiteStatementS1.getLong(8);
                int i7 = (int) sQLiteStatementS1.getLong(9);
                String strA4 = sQLiteStatementS1.isNull(10) ? null : sQLiteStatementS1.a1(10);
                String strA5 = sQLiteStatementS1.isNull(11) ? null : sQLiteStatementS1.a1(11);
                Integer numValueOf = sQLiteStatementS1.isNull(12) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(12));
                Integer numValueOf2 = sQLiteStatementS1.isNull(13) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(13));
                Integer numValueOf3 = sQLiteStatementS1.isNull(14) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(14));
                Integer numValueOf4 = sQLiteStatementS1.isNull(15) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(15));
                Integer numValueOf5 = sQLiteStatementS1.isNull(16) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(16));
                Integer numValueOf6 = sQLiteStatementS1.isNull(17) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(17));
                Integer numValueOf7 = sQLiteStatementS1.isNull(18) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(18));
                Integer numValueOf8 = sQLiteStatementS1.isNull(19) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(19));
                Integer numValueOf9 = sQLiteStatementS1.isNull(20) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(20));
                Integer numValueOf10 = sQLiteStatementS1.isNull(21) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(21));
                Integer numValueOf11 = sQLiteStatementS1.isNull(22) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(22));
                Integer numValueOf12 = sQLiteStatementS1.isNull(23) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(23));
                Integer numValueOf13 = sQLiteStatementS1.isNull(24) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(24));
                Integer numValueOf14 = sQLiteStatementS1.isNull(25) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(25));
                arrayList.add(new BudsMetrics(sQLiteStatementS1.a1(26), strA1, strA4, strA5, i, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, strA3, i2, i3, i4, i5, i6, strA2, numValueOf7, numValueOf8, numValueOf9, numValueOf10, numValueOf11, numValueOf12, numValueOf13, i7, numValueOf14, sQLiteStatementS1.isNull(27) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(27)), sQLiteStatementS1.isNull(28) ? null : Integer.valueOf((int) sQLiteStatementS1.getLong(28)), (int) sQLiteStatementS1.getLong(29), (int) sQLiteStatementS1.getLong(30), (int) sQLiteStatementS1.getLong(31), (int) sQLiteStatementS1.getLong(32), (int) sQLiteStatementS1.getLong(33), (int) sQLiteStatementS1.getLong(34), (int) sQLiteStatementS1.getLong(35), (int) sQLiteStatementS1.getLong(36), (int) sQLiteStatementS1.getLong(37), (int) sQLiteStatementS1.getLong(38), (int) sQLiteStatementS1.getLong(41), (int) sQLiteStatementS1.getLong(42), (int) sQLiteStatementS1.getLong(39), (int) sQLiteStatementS1.getLong(40), (int) sQLiteStatementS1.getLong(43), (int) sQLiteStatementS1.getLong(44), (int) sQLiteStatementS1.getLong(45), (int) sQLiteStatementS1.getLong(46), (int) sQLiteStatementS1.getLong(47), (int) sQLiteStatementS1.getLong(48), (int) sQLiteStatementS1.getLong(49), (int) sQLiteStatementS1.getLong(50), (int) sQLiteStatementS1.getLong(51), (int) sQLiteStatementS1.getLong(52), (int) sQLiteStatementS1.getLong(53), (int) sQLiteStatementS1.getLong(54), (int) sQLiteStatementS1.getLong(55), ((int) sQLiteStatementS1.getLong(56)) != 0, ((int) sQLiteStatementS1.getLong(57)) != 0, (int) sQLiteStatementS1.getLong(58), (int) sQLiteStatementS1.getLong(59), (int) sQLiteStatementS1.getLong(60), (int) sQLiteStatementS1.getLong(61), (int) sQLiteStatementS1.getLong(62), (int) sQLiteStatementS1.getLong(63), (int) sQLiteStatementS1.getLong(64), (int) sQLiteStatementS1.getLong(65), (int) sQLiteStatementS1.getLong(66), (int) sQLiteStatementS1.getLong(67), (int) sQLiteStatementS1.getLong(68), (int) sQLiteStatementS1.getLong(69), (int) sQLiteStatementS1.getLong(70), sQLiteStatementS1.isNull(71) ? null : sQLiteStatementS1.a1(71)));
            }
            return arrayList;
        } finally {
            sQLiteStatementS1.close();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        AppFunctionComponentsMetadata appFunctionComponentsMetadataA;
        Object objK;
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b}, 1));
            case 2:
                BluetoothGatt bluetoothGatt = (BluetoothGatt) obj;
                bluetoothGatt.getClass();
                bluetoothGatt.requestMtu(512);
                return unit;
            case 3:
                ((CorruptionException) obj).getClass();
                return new MutablePreferences(true);
            case 4:
                SearchResult searchResult = (SearchResult) obj;
                int i2 = AppSearchAppFunctionReader.c;
                searchResult.getClass();
                String strG = searchResult.a().g("packageName");
                try {
                    GenericDocument genericDocumentA = searchResult.a();
                    genericDocumentA.getClass();
                    try {
                        objK = genericDocumentA.k(AppFunctionComponentsMetadataDocument.class, DocumentClassMappingContext.c);
                    } catch (Exception e) {
                        Log.w("AppFunctions", "Failed to convert search result " + genericDocumentA.a.g + " to " + Reflection.a(AppFunctionComponentsMetadataDocument.class).j(), e);
                        objK = null;
                    }
                    AppFunctionComponentsMetadataDocument appFunctionComponentsMetadataDocument = (AppFunctionComponentsMetadataDocument) objK;
                    appFunctionComponentsMetadataA = appFunctionComponentsMetadataDocument != null ? appFunctionComponentsMetadataDocument.a() : null;
                    break;
                } catch (Exception e2) {
                    Log.w("AppFunctions", "Failed to convert search result " + searchResult.a().a.g + " to " + Reflection.a(AppFunctionComponentsMetadata.class).j(), e2);
                }
                if (strG == null || appFunctionComponentsMetadataA == null || appFunctionComponentsMetadataA.a.isEmpty()) {
                    return null;
                }
                return new Pair(strG, appFunctionComponentsMetadataA);
            case 5:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return Integer.valueOf(charSequence.length());
            case 6:
                Context context2 = (Context) obj;
                context2.getClass();
                MotoBudsImageView motoBudsImageView = new MotoBudsImageView(context2);
                motoBudsImageView.setImageSrc(AssetManagerUtil.IMAGE.BOTH_GESTURE_INDICATION);
                motoBudsImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                return motoBudsImageView;
            case 7:
                Context context3 = (Context) obj;
                context3.getClass();
                MotoBudsImageView motoBudsImageView2 = new MotoBudsImageView(context3);
                motoBudsImageView2.setImageSrc(AssetManagerUtil.IMAGE.CASE_OPEN_TOP);
                motoBudsImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                return motoBudsImageView2;
            case 8:
                Context context4 = (Context) obj;
                context4.getClass();
                MotoBudsAnimationView motoBudsAnimationView = new MotoBudsAnimationView(context4);
                motoBudsAnimationView.setPlaceHolderSrc(AssetManagerUtil.IMAGE.CASE_OPEN_TOP);
                motoBudsAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                return motoBudsAnimationView;
            case 9:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("DELETE FROM audio_share_scanned_device_table WHERE mac_address NOT IN (SELECT mac_address FROM audio_share_scanned_device_table ORDER BY last_seen DESC LIMIT 5)");
                try {
                    sQLiteStatementS1.J1();
                    return unit;
                } finally {
                    sQLiteStatementS1.close();
                }
            case 10:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection2.S1("SELECT * FROM audio_share_scanned_device_table ORDER BY last_seen DESC LIMIT 5");
                try {
                    int iC = SQLiteStatementUtil.c(sQLiteStatementS2, "mac_address");
                    int iC2 = SQLiteStatementUtil.c(sQLiteStatementS2, "name");
                    int iC3 = SQLiteStatementUtil.c(sQLiteStatementS2, "model_id");
                    int iC4 = SQLiteStatementUtil.c(sQLiteStatementS2, "color_id");
                    int iC5 = SQLiteStatementUtil.c(sQLiteStatementS2, "last_seen");
                    int iC6 = SQLiteStatementUtil.c(sQLiteStatementS2, "broadcast_id");
                    int iC7 = SQLiteStatementUtil.c(sQLiteStatementS2, "is_encrypted");
                    int iC8 = SQLiteStatementUtil.c(sQLiteStatementS2, "source_address");
                    int iC9 = SQLiteStatementUtil.c(sQLiteStatementS2, "broadcast_name");
                    int iC10 = SQLiteStatementUtil.c(sQLiteStatementS2, "broadcast_code");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementS2.J1()) {
                        arrayList.add(new AudioShareScannedDeviceEntity(sQLiteStatementS2.a1(iC), sQLiteStatementS2.a1(iC2), sQLiteStatementS2.a1(iC3), sQLiteStatementS2.a1(iC4), sQLiteStatementS2.getLong(iC5), sQLiteStatementS2.isNull(iC6) ? null : sQLiteStatementS2.a1(iC6), ((int) sQLiteStatementS2.getLong(iC7)) != 0, sQLiteStatementS2.isNull(iC8) ? null : sQLiteStatementS2.a1(iC8), sQLiteStatementS2.isNull(iC9) ? null : sQLiteStatementS2.a1(iC9), sQLiteStatementS2.isNull(iC10) ? null : sQLiteStatementS2.getBlob(iC10)));
                        break;
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementS2.close();
                }
            case 11:
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                SQLiteStatement sQLiteStatementS3 = sQLiteConnection3.S1("DELETE FROM audio_share_scanned_device_table");
                try {
                    sQLiteStatementS3.J1();
                    return unit;
                } finally {
                    sQLiteStatementS3.close();
                }
            case 12:
                Context context5 = (Context) obj;
                context5.getClass();
                LottieAnimationView lottieAnimationView = new LottieAnimationView(context5);
                lottieAnimationView.setAnimation((lottieAnimationView.getResources().getConfiguration().uiMode & 48) == 32 ? R.raw.bass_search_dark : R.raw.bass_search_light);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.e();
                return lottieAnimationView;
            case 13:
                Context context6 = (Context) obj;
                context6.getClass();
                LottieAnimationView lottieAnimationView2 = new LottieAnimationView(context6);
                lottieAnimationView2.setAnimation((lottieAnimationView2.getResources().getConfiguration().uiMode & 48) == 32 ? R.raw.bass_search_dark : R.raw.bass_search_light);
                lottieAnimationView2.setRepeatCount(-1);
                lottieAnimationView2.e();
                return lottieAnimationView2;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                SQLiteStatement sQLiteStatementS4 = sQLiteConnection4.S1("DELETE FROM buds_metrics_table");
                try {
                    sQLiteStatementS4.J1();
                    return unit;
                } finally {
                    sQLiteStatementS4.close();
                }
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                SQLiteStatement sQLiteStatementS5 = sQLiteConnection5.S1("SELECT * FROM buds_table");
                try {
                    int iC11 = SQLiteStatementUtil.c(sQLiteStatementS5, "br_edr_address");
                    int iC12 = SQLiteStatementUtil.c(sQLiteStatementS5, "ble_address");
                    int iC13 = SQLiteStatementUtil.c(sQLiteStatementS5, "primary_bud");
                    int iC14 = SQLiteStatementUtil.c(sQLiteStatementS5, "model_id");
                    int iC15 = SQLiteStatementUtil.c(sQLiteStatementS5, "personalized_name");
                    int iC16 = SQLiteStatementUtil.c(sQLiteStatementS5, "adaptation_status");
                    int iC17 = SQLiteStatementUtil.c(sQLiteStatementS5, "adaptation_scheme_status");
                    int iC18 = SQLiteStatementUtil.c(sQLiteStatementS5, "anc_mode");
                    int iC19 = SQLiteStatementUtil.c(sQLiteStatementS5, "anc_type");
                    int iC20 = SQLiteStatementUtil.c(sQLiteStatementS5, "hardware_info");
                    int iC21 = SQLiteStatementUtil.c(sQLiteStatementS5, "battery_info");
                    int iC22 = SQLiteStatementUtil.c(sQLiteStatementS5, "equaliser_config");
                    int iC23 = SQLiteStatementUtil.c(sQLiteStatementS5, "equaliser_custom");
                    int iC24 = SQLiteStatementUtil.c(sQLiteStatementS5, "in_ear_config");
                    int iC25 = SQLiteStatementUtil.c(sQLiteStatementS5, "hi_res");
                    int iC26 = SQLiteStatementUtil.c(sQLiteStatementS5, "gaming_mode");
                    int iC27 = SQLiteStatementUtil.c(sQLiteStatementS5, "le_audio");
                    int iC28 = SQLiteStatementUtil.c(sQLiteStatementS5, "dual_connection");
                    int iC29 = SQLiteStatementUtil.c(sQLiteStatementS5, "volume_boost");
                    int iC30 = SQLiteStatementUtil.c(sQLiteStatementS5, "colour_code");
                    int iC31 = SQLiteStatementUtil.c(sQLiteStatementS5, "crystal_talk_config");
                    int iC32 = SQLiteStatementUtil.c(sQLiteStatementS5, "auto_volume");
                    int iC33 = SQLiteStatementUtil.c(sQLiteStatementS5, "bass_enhancement");
                    int iC34 = SQLiteStatementUtil.c(sQLiteStatementS5, "case_recording");
                    int iC35 = SQLiteStatementUtil.c(sQLiteStatementS5, "side_to_Side");
                    int iC36 = SQLiteStatementUtil.c(sQLiteStatementS5, "up_and_down");
                    int iC37 = SQLiteStatementUtil.c(sQLiteStatementS5, "side_to_side_toggle");
                    int iC38 = SQLiteStatementUtil.c(sQLiteStatementS5, "up_and_down_toggle");
                    int iC39 = SQLiteStatementUtil.c(sQLiteStatementS5, "channel_id");
                    int iC40 = SQLiteStatementUtil.c(sQLiteStatementS5, "firmware_version");
                    int iC41 = SQLiteStatementUtil.c(sQLiteStatementS5, "buds_serial");
                    int iC42 = SQLiteStatementUtil.c(sQLiteStatementS5, "audio_sharing");
                    int iC43 = SQLiteStatementUtil.c(sQLiteStatementS5, "live_translation");
                    int iC44 = SQLiteStatementUtil.c(sQLiteStatementS5, "sound_recognition");
                    int iC45 = SQLiteStatementUtil.c(sQLiteStatementS5, "device_uuid");
                    int iC46 = SQLiteStatementUtil.c(sQLiteStatementS5, "set_cmp");
                    int iC47 = SQLiteStatementUtil.c(sQLiteStatementS5, "conv_aware");
                    int iC48 = SQLiteStatementUtil.c(sQLiteStatementS5, "boost_voice");
                    int iC49 = SQLiteStatementUtil.c(sQLiteStatementS5, "max_vol_prot");
                    int iC50 = SQLiteStatementUtil.c(sQLiteStatementS5, "leak_comp");
                    int iC51 = SQLiteStatementUtil.c(sQLiteStatementS5, "onb_step");
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementS5.J1()) {
                        String strA1 = sQLiteStatementS5.a1(iC11);
                        String strA2 = sQLiteStatementS5.a1(iC12);
                        int i3 = iC11;
                        int i4 = iC12;
                        int i5 = (int) sQLiteStatementS5.getLong(iC13);
                        String strA3 = sQLiteStatementS5.a1(iC14);
                        String strA4 = sQLiteStatementS5.a1(iC15);
                        int i6 = (int) sQLiteStatementS5.getLong(iC16);
                        int i7 = (int) sQLiteStatementS5.getLong(iC17);
                        int i8 = (int) sQLiteStatementS5.getLong(iC18);
                        int i9 = (int) sQLiteStatementS5.getLong(iC19);
                        String strA5 = sQLiteStatementS5.a1(iC20);
                        String strA6 = sQLiteStatementS5.a1(iC21);
                        String strA7 = sQLiteStatementS5.a1(iC22);
                        String strA8 = sQLiteStatementS5.a1(iC23);
                        int i10 = iC24;
                        int i11 = iC19;
                        int i12 = iC18;
                        int i13 = (int) sQLiteStatementS5.getLong(i10);
                        int i14 = iC25;
                        int i15 = (int) sQLiteStatementS5.getLong(i14);
                        iC25 = i14;
                        int i16 = iC26;
                        int i17 = (int) sQLiteStatementS5.getLong(i16);
                        iC26 = i16;
                        int i18 = iC27;
                        int i19 = (int) sQLiteStatementS5.getLong(i18);
                        iC27 = i18;
                        int i20 = iC28;
                        int i21 = (int) sQLiteStatementS5.getLong(i20);
                        iC28 = i20;
                        int i22 = (int) sQLiteStatementS5.getLong(iC29);
                        String strA9 = sQLiteStatementS5.a1(iC30);
                        int i23 = iC31;
                        int i24 = (int) sQLiteStatementS5.getLong(i23);
                        iC31 = i23;
                        int i25 = iC32;
                        int i26 = (int) sQLiteStatementS5.getLong(i25);
                        iC32 = i25;
                        int i27 = iC33;
                        int i28 = (int) sQLiteStatementS5.getLong(i27);
                        iC33 = i27;
                        int i29 = iC34;
                        int i30 = (int) sQLiteStatementS5.getLong(i29);
                        iC34 = i29;
                        int i31 = iC35;
                        int i32 = (int) sQLiteStatementS5.getLong(i31);
                        iC35 = i31;
                        int i33 = iC36;
                        int i34 = (int) sQLiteStatementS5.getLong(i33);
                        iC36 = i33;
                        int i35 = iC37;
                        boolean z = ((int) sQLiteStatementS5.getLong(i35)) != 0;
                        iC37 = i35;
                        int i36 = iC38;
                        boolean z2 = ((int) sQLiteStatementS5.getLong(i36)) != 0;
                        int i37 = iC39;
                        int i38 = (int) sQLiteStatementS5.getLong(i37);
                        int i39 = iC40;
                        String strA10 = sQLiteStatementS5.a1(i39);
                        iC38 = i36;
                        int i40 = iC41;
                        String strA11 = sQLiteStatementS5.a1(i40);
                        iC41 = i40;
                        iC40 = i39;
                        int i41 = iC42;
                        iC42 = i41;
                        iC39 = i37;
                        int i42 = iC43;
                        iC43 = i42;
                        int i43 = iC44;
                        int i44 = iC46;
                        iC46 = i44;
                        iC44 = i43;
                        int i45 = iC47;
                        iC47 = i45;
                        int i46 = iC48;
                        iC48 = i46;
                        int i47 = iC49;
                        iC49 = i47;
                        int i48 = iC50;
                        iC50 = i48;
                        int i49 = iC51;
                        arrayList2.add(new BudsEntity(strA1, strA2, i5, strA3, strA4, i6, i7, i8, i9, strA5, strA6, strA7, strA8, i13, i15, i17, i19, i21, i22, strA9, i24, i26, i28, i30, i32, i34, z, z2, i38, strA10, strA11, (int) sQLiteStatementS5.getLong(i41), (int) sQLiteStatementS5.getLong(i42), (int) sQLiteStatementS5.getLong(i43), sQLiteStatementS5.a1(iC45), (int) sQLiteStatementS5.getLong(i44), (int) sQLiteStatementS5.getLong(i45), (int) sQLiteStatementS5.getLong(i46), (int) sQLiteStatementS5.getLong(i47), (int) sQLiteStatementS5.getLong(i48), (int) sQLiteStatementS5.getLong(i49)));
                        iC51 = i49;
                        iC11 = i3;
                        iC12 = i4;
                        iC19 = i11;
                        iC18 = i12;
                        iC24 = i10;
                    }
                    sQLiteStatementS5.close();
                    return arrayList2;
                } catch (Throwable th) {
                    sQLiteStatementS5.close();
                    throw th;
                }
            case 16:
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                SQLiteStatement sQLiteStatementS6 = sQLiteConnection6.S1("SELECT * FROM scan_buds_table");
                try {
                    int iC52 = SQLiteStatementUtil.c(sQLiteStatementS6, "advertisement_address");
                    int iC53 = SQLiteStatementUtil.c(sQLiteStatementS6, "device_name");
                    int iC54 = SQLiteStatementUtil.c(sQLiteStatementS6, "model_id");
                    int iC55 = SQLiteStatementUtil.c(sQLiteStatementS6, "colour_code");
                    int iC56 = SQLiteStatementUtil.c(sQLiteStatementS6, "capability");
                    int iC57 = SQLiteStatementUtil.c(sQLiteStatementS6, "br_edr_address");
                    ArrayList arrayList3 = new ArrayList();
                    while (sQLiteStatementS6.J1()) {
                        arrayList3.add(new ScanBudsEntity(sQLiteStatementS6.a1(iC52), sQLiteStatementS6.a1(iC53), sQLiteStatementS6.a1(iC54), sQLiteStatementS6.a1(iC55), sQLiteStatementS6.a1(iC56), sQLiteStatementS6.a1(iC57)));
                    }
                    sQLiteStatementS6.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    sQLiteStatementS6.close();
                    throw th2;
                }
            case 17:
                SQLiteConnection sQLiteConnection7 = (SQLiteConnection) obj;
                sQLiteConnection7.getClass();
                SQLiteStatement sQLiteStatementS7 = sQLiteConnection7.S1("SELECT * FROM buds_table");
                try {
                    int iC58 = SQLiteStatementUtil.c(sQLiteStatementS7, "br_edr_address");
                    int iC59 = SQLiteStatementUtil.c(sQLiteStatementS7, "ble_address");
                    int iC60 = SQLiteStatementUtil.c(sQLiteStatementS7, "primary_bud");
                    int iC61 = SQLiteStatementUtil.c(sQLiteStatementS7, "model_id");
                    int iC62 = SQLiteStatementUtil.c(sQLiteStatementS7, "personalized_name");
                    int iC63 = SQLiteStatementUtil.c(sQLiteStatementS7, "adaptation_status");
                    int iC64 = SQLiteStatementUtil.c(sQLiteStatementS7, "adaptation_scheme_status");
                    int iC65 = SQLiteStatementUtil.c(sQLiteStatementS7, "anc_mode");
                    int iC66 = SQLiteStatementUtil.c(sQLiteStatementS7, "anc_type");
                    int iC67 = SQLiteStatementUtil.c(sQLiteStatementS7, "hardware_info");
                    int iC68 = SQLiteStatementUtil.c(sQLiteStatementS7, "battery_info");
                    int iC69 = SQLiteStatementUtil.c(sQLiteStatementS7, "equaliser_config");
                    int iC70 = SQLiteStatementUtil.c(sQLiteStatementS7, "equaliser_custom");
                    int iC71 = SQLiteStatementUtil.c(sQLiteStatementS7, "in_ear_config");
                    int iC72 = SQLiteStatementUtil.c(sQLiteStatementS7, "hi_res");
                    int iC73 = SQLiteStatementUtil.c(sQLiteStatementS7, "gaming_mode");
                    int iC74 = SQLiteStatementUtil.c(sQLiteStatementS7, "le_audio");
                    int iC75 = SQLiteStatementUtil.c(sQLiteStatementS7, "dual_connection");
                    int iC76 = SQLiteStatementUtil.c(sQLiteStatementS7, "volume_boost");
                    int iC77 = SQLiteStatementUtil.c(sQLiteStatementS7, "colour_code");
                    int iC78 = SQLiteStatementUtil.c(sQLiteStatementS7, "crystal_talk_config");
                    int iC79 = SQLiteStatementUtil.c(sQLiteStatementS7, "auto_volume");
                    int iC80 = SQLiteStatementUtil.c(sQLiteStatementS7, "bass_enhancement");
                    int iC81 = SQLiteStatementUtil.c(sQLiteStatementS7, "case_recording");
                    int iC82 = SQLiteStatementUtil.c(sQLiteStatementS7, "side_to_Side");
                    int iC83 = SQLiteStatementUtil.c(sQLiteStatementS7, "up_and_down");
                    int iC84 = SQLiteStatementUtil.c(sQLiteStatementS7, "side_to_side_toggle");
                    int iC85 = SQLiteStatementUtil.c(sQLiteStatementS7, "up_and_down_toggle");
                    int iC86 = SQLiteStatementUtil.c(sQLiteStatementS7, "channel_id");
                    int iC87 = SQLiteStatementUtil.c(sQLiteStatementS7, "firmware_version");
                    int iC88 = SQLiteStatementUtil.c(sQLiteStatementS7, "buds_serial");
                    int iC89 = SQLiteStatementUtil.c(sQLiteStatementS7, "audio_sharing");
                    int iC90 = SQLiteStatementUtil.c(sQLiteStatementS7, "live_translation");
                    int iC91 = SQLiteStatementUtil.c(sQLiteStatementS7, "sound_recognition");
                    int iC92 = SQLiteStatementUtil.c(sQLiteStatementS7, "device_uuid");
                    int iC93 = SQLiteStatementUtil.c(sQLiteStatementS7, "set_cmp");
                    int iC94 = SQLiteStatementUtil.c(sQLiteStatementS7, "conv_aware");
                    int iC95 = SQLiteStatementUtil.c(sQLiteStatementS7, "boost_voice");
                    int iC96 = SQLiteStatementUtil.c(sQLiteStatementS7, "max_vol_prot");
                    int iC97 = SQLiteStatementUtil.c(sQLiteStatementS7, "leak_comp");
                    int iC98 = SQLiteStatementUtil.c(sQLiteStatementS7, "onb_step");
                    ArrayList arrayList4 = new ArrayList();
                    while (sQLiteStatementS7.J1()) {
                        String strA12 = sQLiteStatementS7.a1(iC58);
                        String strA13 = sQLiteStatementS7.a1(iC59);
                        int i50 = iC58;
                        int i51 = iC59;
                        int i52 = (int) sQLiteStatementS7.getLong(iC60);
                        String strA14 = sQLiteStatementS7.a1(iC61);
                        String strA15 = sQLiteStatementS7.a1(iC62);
                        int i53 = (int) sQLiteStatementS7.getLong(iC63);
                        int i54 = (int) sQLiteStatementS7.getLong(iC64);
                        int i55 = (int) sQLiteStatementS7.getLong(iC65);
                        int i56 = (int) sQLiteStatementS7.getLong(iC66);
                        String strA16 = sQLiteStatementS7.a1(iC67);
                        String strA17 = sQLiteStatementS7.a1(iC68);
                        String strA18 = sQLiteStatementS7.a1(iC69);
                        String strA19 = sQLiteStatementS7.a1(iC70);
                        int i57 = iC71;
                        int i58 = iC66;
                        int i59 = iC65;
                        int i60 = (int) sQLiteStatementS7.getLong(i57);
                        int i61 = iC72;
                        int i62 = (int) sQLiteStatementS7.getLong(i61);
                        int i63 = iC73;
                        int i64 = (int) sQLiteStatementS7.getLong(i63);
                        int i65 = iC74;
                        int i66 = (int) sQLiteStatementS7.getLong(i65);
                        int i67 = iC75;
                        int i68 = (int) sQLiteStatementS7.getLong(i67);
                        int i69 = (int) sQLiteStatementS7.getLong(iC76);
                        int i70 = iC77;
                        String strA20 = sQLiteStatementS7.a1(i70);
                        int i71 = iC61;
                        int i72 = iC78;
                        int i73 = iC76;
                        int i74 = (int) sQLiteStatementS7.getLong(i72);
                        int i75 = iC79;
                        int i76 = (int) sQLiteStatementS7.getLong(i75);
                        int i77 = iC80;
                        int i78 = (int) sQLiteStatementS7.getLong(i77);
                        int i79 = iC81;
                        int i80 = (int) sQLiteStatementS7.getLong(i79);
                        int i81 = iC82;
                        int i82 = (int) sQLiteStatementS7.getLong(i81);
                        int i83 = iC83;
                        int i84 = (int) sQLiteStatementS7.getLong(i83);
                        int i85 = iC84;
                        boolean z3 = ((int) sQLiteStatementS7.getLong(i85)) != 0;
                        int i86 = iC85;
                        boolean z4 = ((int) sQLiteStatementS7.getLong(i86)) != 0;
                        iC85 = i86;
                        int i87 = iC86;
                        int i88 = (int) sQLiteStatementS7.getLong(i87);
                        int i89 = iC87;
                        String strA21 = sQLiteStatementS7.a1(i89);
                        iC86 = i87;
                        int i90 = iC88;
                        String strA22 = sQLiteStatementS7.a1(i90);
                        iC88 = i90;
                        iC87 = i89;
                        int i91 = iC89;
                        int i92 = iC90;
                        int i93 = iC91;
                        int i94 = iC93;
                        int i95 = iC94;
                        int i96 = iC95;
                        int i97 = iC96;
                        int i98 = iC97;
                        int i99 = iC98;
                        arrayList4.add(new BudsEntity(strA12, strA13, i52, strA14, strA15, i53, i54, i55, i56, strA16, strA17, strA18, strA19, i60, i62, i64, i66, i68, i69, strA20, i74, i76, i78, i80, i82, i84, z3, z4, i88, strA21, strA22, (int) sQLiteStatementS7.getLong(i91), (int) sQLiteStatementS7.getLong(i92), (int) sQLiteStatementS7.getLong(i93), sQLiteStatementS7.a1(iC92), (int) sQLiteStatementS7.getLong(i94), (int) sQLiteStatementS7.getLong(i95), (int) sQLiteStatementS7.getLong(i96), (int) sQLiteStatementS7.getLong(i97), (int) sQLiteStatementS7.getLong(i98), (int) sQLiteStatementS7.getLong(i99)));
                        iC65 = i59;
                        iC71 = i57;
                        iC72 = i61;
                        iC73 = i63;
                        iC74 = i65;
                        iC75 = i67;
                        iC61 = i71;
                        iC77 = i70;
                        iC79 = i75;
                        iC80 = i77;
                        iC81 = i79;
                        iC82 = i81;
                        iC83 = i83;
                        iC84 = i85;
                        iC89 = i91;
                        iC90 = i92;
                        iC91 = i93;
                        iC93 = i94;
                        iC94 = i95;
                        iC95 = i96;
                        iC96 = i97;
                        iC97 = i98;
                        iC58 = i50;
                        iC59 = i51;
                        iC66 = i58;
                        iC98 = i99;
                        iC76 = i73;
                        iC78 = i72;
                    }
                    sQLiteStatementS7.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    sQLiteStatementS7.close();
                    throw th3;
                }
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                return b(obj);
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                SQLiteConnection sQLiteConnection8 = (SQLiteConnection) obj;
                sQLiteConnection8.getClass();
                SQLiteStatement sQLiteStatementS8 = sQLiteConnection8.S1("SELECT * FROM scan_buds_table");
                try {
                    int iC99 = SQLiteStatementUtil.c(sQLiteStatementS8, "advertisement_address");
                    int iC100 = SQLiteStatementUtil.c(sQLiteStatementS8, "device_name");
                    int iC101 = SQLiteStatementUtil.c(sQLiteStatementS8, "model_id");
                    int iC102 = SQLiteStatementUtil.c(sQLiteStatementS8, "colour_code");
                    int iC103 = SQLiteStatementUtil.c(sQLiteStatementS8, "capability");
                    int iC104 = SQLiteStatementUtil.c(sQLiteStatementS8, "br_edr_address");
                    ArrayList arrayList5 = new ArrayList();
                    while (sQLiteStatementS8.J1()) {
                        arrayList5.add(new ScanBudsEntity(sQLiteStatementS8.a1(iC99), sQLiteStatementS8.a1(iC100), sQLiteStatementS8.a1(iC101), sQLiteStatementS8.a1(iC102), sQLiteStatementS8.a1(iC103), sQLiteStatementS8.a1(iC104)));
                    }
                    sQLiteStatementS8.close();
                    return arrayList5;
                } catch (Throwable th4) {
                    sQLiteStatementS8.close();
                    throw th4;
                }
            case 20:
                AttributeKey attributeKey = BuildersKt.a;
                ((HttpRequestBuilder) obj).getClass();
                return unit;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                HttpMethod httpMethod = (HttpMethod) obj;
                AsciiCharTree asciiCharTree = CharsKt.a;
                httpMethod.getClass();
                return Integer.valueOf(httpMethod.a.length());
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                Json json = CheckRequestBuilder.a;
                jsonBuilder.getClass();
                jsonBuilder.a = true;
                jsonBuilder.b = true;
                return unit;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                int i100 = com.motorola.otalib.cdsservice.requestdataobjects.builders.CheckRequestBuilder.a;
                jsonBuilder2.getClass();
                jsonBuilder2.a = true;
                jsonBuilder2.b = true;
                return unit;
            case 24:
                JsonBuilder jsonBuilder3 = (JsonBuilder) obj;
                Json json2 = CheckResponseBuilder.a;
                jsonBuilder3.getClass();
                jsonBuilder3.b = true;
                jsonBuilder3.c = true;
                return unit;
            case 25:
                JsonBuilder jsonBuilder4 = (JsonBuilder) obj;
                jsonBuilder4.getClass();
                jsonBuilder4.b = true;
                jsonBuilder4.c = true;
                return unit;
            case 26:
                Pair pair = (Pair) obj;
                int i101 = ConnectionOptions.e;
                pair.getClass();
                return Integer.valueOf(((String) pair.f).length());
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                ContentNegotiationConfig.ConverterRegistration converterRegistration = (ContentNegotiationConfig.ConverterRegistration) obj;
                Logger logger = ContentNegotiationKt.a;
                converterRegistration.getClass();
                return converterRegistration.a.toString();
            case 28:
                return Boolean.valueOf(CookieUtilsKt.a(((Character) obj).charValue()));
            default:
                return Boolean.valueOf(CookieUtilsKt.c(((Character) obj).charValue()));
        }
    }

    public /* synthetic */ k(int i) {
        this.f = i;
    }
}
