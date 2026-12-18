package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.server.utils.PduParser;
import com.motorola.metrics.common.JsonCodec;
import com.motorola.metrics.entity.InstantMetricEntity;
import com.motorola.motobuds.MotoBudsBLEScanner$mBLEScanCallback$1;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.moto.ai.MotoAiEventController;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.LibCussm;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.builtins.InstantComponentSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.internal.StringOpsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g8 implements Function1 {
    public final /* synthetic */ int f;

    public /* synthetic */ g8(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        int i;
        String strA1;
        byte b;
        byte b2;
        int i2 = this.f;
        Unit unit = Unit.a;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        boolean z4 = false;
        z = false;
        boolean z5 = false;
        switch (i2) {
            case 0:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                InstallStatusInfo.Companion companion = InstallStatusInfo.Companion;
                jsonBuilder.getClass();
                jsonBuilder.a = true;
                return unit;
            case 1:
                ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
                SerialDescriptorImpl serialDescriptorImpl = InstantComponentSerializer.a;
                classSerialDescriptorBuilder.getClass();
                LongSerializer longSerializer = LongSerializer.a;
                PrimitiveSerialDescriptor primitiveSerialDescriptor = LongSerializer.b;
                classSerialDescriptorBuilder.a("epochSeconds", primitiveSerialDescriptor, false);
                classSerialDescriptorBuilder.a("nanosecondsOfSecond", primitiveSerialDescriptor, true);
                return unit;
            case 2:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 3:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 4:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 5:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 6:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 7:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 8:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT COUNT(*) FROM instant_metrics");
                try {
                    return Integer.valueOf(sQLiteStatementS1.J1() ? (int) sQLiteStatementS1.getLong(0) : 0);
                } finally {
                    sQLiteStatementS1.close();
                }
            case 9:
                InstantMetricEntity instantMetricEntity = (InstantMetricEntity) obj;
                instantMetricEntity.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", instantMetricEntity.getTag());
                jSONObject.put("event", instantMetricEntity.getEvent());
                jSONObject.put("deviceTs", instantMetricEntity.getMetricTimestamp());
                jSONObject.put("tz", instantMetricEntity.getMetricTimezone());
                jSONObject.put("version", instantMetricEntity.getMetricsVersion());
                String string = jSONObject.toString();
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.a);
                bytes.getClass();
                return Integer.valueOf(bytes.length);
            case 10:
                SQLiteStatement sQLiteStatementS2 = ((SQLiteConnection) obj).S1("SELECT * FROM device");
                try {
                    int iC = SQLiteStatementUtil.c(sQLiteStatementS2, "address");
                    int iC2 = SQLiteStatementUtil.c(sQLiteStatementS2, "model_Id");
                    int iC3 = SQLiteStatementUtil.c(sQLiteStatementS2, "color");
                    int iC4 = SQLiteStatementUtil.c(sQLiteStatementS2, "title");
                    int iC5 = SQLiteStatementUtil.c(sQLiteStatementS2, "subTitle");
                    int iC6 = SQLiteStatementUtil.c(sQLiteStatementS2, "status");
                    int iC7 = SQLiteStatementUtil.c(sQLiteStatementS2, "battery_level");
                    int iC8 = SQLiteStatementUtil.c(sQLiteStatementS2, "intent_type");
                    int iC9 = SQLiteStatementUtil.c(sQLiteStatementS2, "intent_action");
                    int iC10 = SQLiteStatementUtil.c(sQLiteStatementS2, "intent_package");
                    int iC11 = SQLiteStatementUtil.c(sQLiteStatementS2, "intent_class");
                    int iC12 = SQLiteStatementUtil.c(sQLiteStatementS2, "extra_type");
                    int iC13 = SQLiteStatementUtil.c(sQLiteStatementS2, "extra_key");
                    int iC14 = SQLiteStatementUtil.c(sQLiteStatementS2, "extra_value");
                    int iC15 = SQLiteStatementUtil.c(sQLiteStatementS2, "text1");
                    int iC16 = SQLiteStatementUtil.c(sQLiteStatementS2, "text2");
                    int iC17 = SQLiteStatementUtil.c(sQLiteStatementS2, "text3");
                    int iC18 = SQLiteStatementUtil.c(sQLiteStatementS2, "text4");
                    int iC19 = SQLiteStatementUtil.c(sQLiteStatementS2, "text5");
                    int iC20 = SQLiteStatementUtil.c(sQLiteStatementS2, "text6");
                    int iC21 = SQLiteStatementUtil.c(sQLiteStatementS2, "text7");
                    int iC22 = SQLiteStatementUtil.c(sQLiteStatementS2, "text8");
                    int iC23 = SQLiteStatementUtil.c(sQLiteStatementS2, "text9");
                    int iC24 = SQLiteStatementUtil.c(sQLiteStatementS2, "text10");
                    int iC25 = SQLiteStatementUtil.c(sQLiteStatementS2, "text11");
                    int iC26 = SQLiteStatementUtil.c(sQLiteStatementS2, "text12");
                    int iC27 = SQLiteStatementUtil.c(sQLiteStatementS2, "text13");
                    int iC28 = SQLiteStatementUtil.c(sQLiteStatementS2, "text14");
                    int iC29 = SQLiteStatementUtil.c(sQLiteStatementS2, "text15");
                    int iC30 = SQLiteStatementUtil.c(sQLiteStatementS2, "text16");
                    int iC31 = SQLiteStatementUtil.c(sQLiteStatementS2, "text17");
                    int iC32 = SQLiteStatementUtil.c(sQLiteStatementS2, "text18");
                    int iC33 = SQLiteStatementUtil.c(sQLiteStatementS2, "text19");
                    int iC34 = SQLiteStatementUtil.c(sQLiteStatementS2, "text20");
                    int iC35 = SQLiteStatementUtil.c(sQLiteStatementS2, "ui_style");
                    int iC36 = SQLiteStatementUtil.c(sQLiteStatementS2, "template");
                    int iC37 = SQLiteStatementUtil.c(sQLiteStatementS2, "image");
                    int iC38 = SQLiteStatementUtil.c(sQLiteStatementS2, "battery_icon");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementS2.J1()) {
                        String strA2 = sQLiteStatementS2.isNull(iC) ? null : sQLiteStatementS2.a1(iC);
                        String strA3 = sQLiteStatementS2.isNull(iC2) ? null : sQLiteStatementS2.a1(iC2);
                        int i3 = (int) sQLiteStatementS2.getLong(iC3);
                        String strA4 = sQLiteStatementS2.isNull(iC4) ? null : sQLiteStatementS2.a1(iC4);
                        String strA5 = sQLiteStatementS2.isNull(iC5) ? null : sQLiteStatementS2.a1(iC5);
                        String strA6 = sQLiteStatementS2.isNull(iC6) ? null : sQLiteStatementS2.a1(iC6);
                        String strA7 = sQLiteStatementS2.isNull(iC7) ? null : sQLiteStatementS2.a1(iC7);
                        String strA8 = sQLiteStatementS2.isNull(iC8) ? null : sQLiteStatementS2.a1(iC8);
                        String strA9 = sQLiteStatementS2.isNull(iC9) ? null : sQLiteStatementS2.a1(iC9);
                        String strA10 = sQLiteStatementS2.isNull(iC10) ? null : sQLiteStatementS2.a1(iC10);
                        String strA11 = sQLiteStatementS2.isNull(iC11) ? null : sQLiteStatementS2.a1(iC11);
                        String strA12 = sQLiteStatementS2.isNull(iC12) ? null : sQLiteStatementS2.a1(iC12);
                        String strA13 = sQLiteStatementS2.isNull(iC13) ? null : sQLiteStatementS2.a1(iC13);
                        int i4 = iC14;
                        if (sQLiteStatementS2.isNull(i4)) {
                            i = iC;
                            strA1 = null;
                        } else {
                            i = iC;
                            strA1 = sQLiteStatementS2.a1(i4);
                        }
                        String strA14 = sQLiteStatementS2.isNull(iC15) ? null : sQLiteStatementS2.a1(iC15);
                        int i5 = iC15;
                        int i6 = iC16;
                        String strA15 = sQLiteStatementS2.isNull(i6) ? null : sQLiteStatementS2.a1(i6);
                        iC16 = i6;
                        int i7 = iC17;
                        String strA16 = sQLiteStatementS2.isNull(i7) ? null : sQLiteStatementS2.a1(i7);
                        iC17 = i7;
                        int i8 = iC18;
                        String strA17 = sQLiteStatementS2.isNull(i8) ? null : sQLiteStatementS2.a1(i8);
                        iC18 = i8;
                        int i9 = iC19;
                        String strA18 = sQLiteStatementS2.isNull(i9) ? null : sQLiteStatementS2.a1(i9);
                        iC19 = i9;
                        int i10 = iC20;
                        String strA19 = sQLiteStatementS2.isNull(i10) ? null : sQLiteStatementS2.a1(i10);
                        iC20 = i10;
                        int i11 = iC21;
                        String strA20 = sQLiteStatementS2.isNull(i11) ? null : sQLiteStatementS2.a1(i11);
                        iC21 = i11;
                        int i12 = iC22;
                        String strA21 = sQLiteStatementS2.isNull(i12) ? null : sQLiteStatementS2.a1(i12);
                        iC22 = i12;
                        int i13 = iC23;
                        String strA22 = sQLiteStatementS2.isNull(i13) ? null : sQLiteStatementS2.a1(i13);
                        iC23 = i13;
                        int i14 = iC24;
                        String strA23 = sQLiteStatementS2.isNull(i14) ? null : sQLiteStatementS2.a1(i14);
                        iC24 = i14;
                        int i15 = iC25;
                        String strA24 = sQLiteStatementS2.isNull(i15) ? null : sQLiteStatementS2.a1(i15);
                        iC25 = i15;
                        int i16 = iC26;
                        String strA25 = sQLiteStatementS2.isNull(i16) ? null : sQLiteStatementS2.a1(i16);
                        iC26 = i16;
                        int i17 = iC27;
                        String strA26 = sQLiteStatementS2.isNull(i17) ? null : sQLiteStatementS2.a1(i17);
                        iC27 = i17;
                        int i18 = iC28;
                        String strA27 = sQLiteStatementS2.isNull(i18) ? null : sQLiteStatementS2.a1(i18);
                        iC28 = i18;
                        int i19 = iC29;
                        String strA28 = sQLiteStatementS2.isNull(i19) ? null : sQLiteStatementS2.a1(i19);
                        iC29 = i19;
                        int i20 = iC30;
                        String strA29 = sQLiteStatementS2.isNull(i20) ? null : sQLiteStatementS2.a1(i20);
                        iC30 = i20;
                        int i21 = iC31;
                        String strA30 = sQLiteStatementS2.isNull(i21) ? null : sQLiteStatementS2.a1(i21);
                        iC31 = i21;
                        int i22 = iC32;
                        String strA31 = sQLiteStatementS2.isNull(i22) ? null : sQLiteStatementS2.a1(i22);
                        iC32 = i22;
                        int i23 = iC33;
                        String strA32 = sQLiteStatementS2.isNull(i23) ? null : sQLiteStatementS2.a1(i23);
                        iC33 = i23;
                        iC34 = iC34;
                        String strA33 = sQLiteStatementS2.isNull(iC34) ? null : sQLiteStatementS2.a1(iC34);
                        int i24 = iC35;
                        int i25 = iC2;
                        int i26 = (int) sQLiteStatementS2.getLong(i24);
                        int i27 = iC5;
                        int i28 = iC36;
                        int i29 = iC4;
                        int i30 = iC37;
                        int i31 = iC38;
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new IotDevice(strA2, strA3, i3, i26, (int) sQLiteStatementS2.getLong(i28), sQLiteStatementS2.isNull(i30) ? null : sQLiteStatementS2.a1(i30), strA4, strA5, strA6, sQLiteStatementS2.isNull(i31) ? null : sQLiteStatementS2.a1(i31), strA7, strA8, strA9, strA10, strA11, strA12, strA13, strA1, strA14, strA15, strA16, strA17, strA18, strA19, strA20, strA21, strA22, strA23, strA24, strA25, strA26, strA27, strA28, strA29, strA30, strA31, strA32, strA33));
                        iC38 = i31;
                        iC14 = i4;
                        iC2 = i25;
                        iC35 = i24;
                        iC = i;
                        arrayList = arrayList2;
                        iC37 = i30;
                        iC4 = i29;
                        iC15 = i5;
                        iC5 = i27;
                        iC36 = i28;
                        iC3 = iC3;
                        break;
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementS2.close();
                }
            case 11:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                Json json = JsonCodec.a;
                jsonBuilder2.getClass();
                jsonBuilder2.b = true;
                jsonBuilder2.a = true;
                return unit;
            case 12:
                ClassSerialDescriptorBuilder classSerialDescriptorBuilder2 = (ClassSerialDescriptorBuilder) obj;
                JsonElementSerializer jsonElementSerializer = JsonElementSerializer.a;
                classSerialDescriptorBuilder2.getClass();
                final v5 v5Var = new v5(23);
                classSerialDescriptorBuilder2.a("JsonPrimitive", new SerialDescriptor(v5Var) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final Lazy a;

                    {
                        this.a = LazyKt.b(v5Var);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: a */
                    public final String getB() {
                        return b().getB();
                    }

                    public final SerialDescriptor b() {
                        return (SerialDescriptor) this.a.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int d(String str) {
                        str.getClass();
                        return b().d(str);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: e */
                    public final SerialKind getB() {
                        return b().getB();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: f */
                    public final int getC() {
                        return b().getC();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String g(int i32) {
                        return b().g(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List i(int i32) {
                        return b().i(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor j(int i32) {
                        return b().j(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean k(int i32) {
                        return b().k(i32);
                    }
                }, false);
                final v5 v5Var2 = new v5(24);
                classSerialDescriptorBuilder2.a("JsonNull", new SerialDescriptor(v5Var2) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final Lazy a;

                    {
                        this.a = LazyKt.b(v5Var2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: a */
                    public final String getB() {
                        return b().getB();
                    }

                    public final SerialDescriptor b() {
                        return (SerialDescriptor) this.a.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int d(String str) {
                        str.getClass();
                        return b().d(str);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: e */
                    public final SerialKind getB() {
                        return b().getB();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: f */
                    public final int getC() {
                        return b().getC();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String g(int i32) {
                        return b().g(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List i(int i32) {
                        return b().i(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor j(int i32) {
                        return b().j(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean k(int i32) {
                        return b().k(i32);
                    }
                }, false);
                final a aVar = new a();
                classSerialDescriptorBuilder2.a("JsonLiteral", new SerialDescriptor(aVar) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final Lazy a;

                    {
                        this.a = LazyKt.b(aVar);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: a */
                    public final String getB() {
                        return b().getB();
                    }

                    public final SerialDescriptor b() {
                        return (SerialDescriptor) this.a.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int d(String str) {
                        str.getClass();
                        return b().d(str);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: e */
                    public final SerialKind getB() {
                        return b().getB();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: f */
                    public final int getC() {
                        return b().getC();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String g(int i32) {
                        return b().g(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List i(int i32) {
                        return b().i(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor j(int i32) {
                        return b().j(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean k(int i32) {
                        return b().k(i32);
                    }
                }, false);
                final v5 v5Var3 = new v5(25);
                classSerialDescriptorBuilder2.a("JsonObject", new SerialDescriptor(v5Var3) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final Lazy a;

                    {
                        this.a = LazyKt.b(v5Var3);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: a */
                    public final String getB() {
                        return b().getB();
                    }

                    public final SerialDescriptor b() {
                        return (SerialDescriptor) this.a.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int d(String str) {
                        str.getClass();
                        return b().d(str);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: e */
                    public final SerialKind getB() {
                        return b().getB();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: f */
                    public final int getC() {
                        return b().getC();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String g(int i32) {
                        return b().g(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List i(int i32) {
                        return b().i(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor j(int i32) {
                        return b().j(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean k(int i32) {
                        return b().k(i32);
                    }
                }, false);
                final v5 v5Var4 = new v5(26);
                classSerialDescriptorBuilder2.a("JsonArray", new SerialDescriptor(v5Var4) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final Lazy a;

                    {
                        this.a = LazyKt.b(v5Var4);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: a */
                    public final String getB() {
                        return b().getB();
                    }

                    public final SerialDescriptor b() {
                        return (SerialDescriptor) this.a.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int d(String str) {
                        str.getClass();
                        return b().d(str);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: e */
                    public final SerialKind getB() {
                        return b().getB();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    /* JADX INFO: renamed from: f */
                    public final int getC() {
                        return b().getC();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String g(int i32) {
                        return b().g(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List i(int i32) {
                        return b().i(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor j(int i32) {
                        return b().j(i32);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean k(int i32) {
                        return b().k(i32);
                    }
                }, false);
                return unit;
            case 13:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                StringBuilder sb = new StringBuilder();
                StringOpsKt.a(sb, str);
                sb.append(':');
                sb.append(jsonElement);
                return sb.toString();
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                JsonBuilder jsonBuilder3 = (JsonBuilder) obj;
                int i32 = JsonSupportKt.a;
                jsonBuilder3.getClass();
                jsonBuilder3.a = true;
                jsonBuilder3.c = true;
                jsonBuilder3.e = true;
                jsonBuilder3.f = true;
                return unit;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                JsonBuilder jsonBuilder4 = (JsonBuilder) obj;
                Json json2 = LibCussm.q;
                jsonBuilder4.getClass();
                jsonBuilder4.b = true;
                jsonBuilder4.c = true;
                return unit;
            case 16:
                HttpClientCall httpClientCall = (HttpClientCall) obj;
                AttributeKey attributeKey = LoggingKt.a;
                httpClientCall.getClass();
                return Boolean.valueOf(!DoubleReceivePluginKt.b(httpClientCall.e()));
            case 17:
                JsonBuilder jsonBuilder5 = (JsonBuilder) obj;
                Json json3 = MetaDataBuilder.a;
                jsonBuilder5.getClass();
                jsonBuilder5.b = true;
                jsonBuilder5.d = true;
                jsonBuilder5.a = true;
                jsonBuilder5.c = true;
                jsonBuilder5.e = true;
                return unit;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS3 = sQLiteConnection2.S1("SELECT COUNT(*) FROM metrics");
                try {
                    return Integer.valueOf(sQLiteStatementS3.J1() ? (int) sQLiteStatementS3.getLong(0) : 0);
                } finally {
                    sQLiteStatementS3.close();
                }
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                JsonBuilder jsonBuilder6 = (JsonBuilder) obj;
                jsonBuilder6.getClass();
                jsonBuilder6.b = true;
                return unit;
            case 20:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                if (bArr.length < 3 || bArr[0] != 1 || bArr[1] != 1 || bArr[2] != 1) {
                    BudsLogger.a("MippHandshake", "Step 1: Discarding non-start notification (" + PduParser.f(bArr) + ")");
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                byte[] bArr2 = (byte[]) obj;
                bArr2.getClass();
                if (bArr2.length != 0 && bArr2[0] == 1) {
                    BudsLogger.a("MippHandshake", "Step 3: Discarding duplicate start handshake packet (" + PduParser.f(bArr2) + ")");
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                byte[] bArr3 = (byte[]) obj;
                bArr3.getClass();
                if (bArr3.length != 0 && ((b = bArr3[0]) == 1 || b == 3)) {
                    BudsLogger.a("MippHandshake", "Step 4: Discarding duplicate handshake packet with opcode " + ((int) b));
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                byte[] bArr4 = (byte[]) obj;
                bArr4.getClass();
                if (bArr4.length != 0 && (b2 = bArr4[0]) != 5) {
                    BudsLogger.a("MippHandshake", "Step 6: Discarding intermediate handshake packet with opcode " + ((int) b2));
                    z = true;
                }
                return Boolean.valueOf(z);
            case 24:
                String upperCase = StringsKt.F(2, UStringsKt.a(((Byte) obj).byteValue())).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            case 25:
                ((Boolean) obj).getClass();
                String str2 = MotoAiEventController.l;
                return unit;
            case 26:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                String str3 = MotoBudsAudioShareBLEScanner.n;
                return String.format("%02X", Arrays.copyOf(new Object[]{b3}, 1));
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                Byte b4 = (Byte) obj;
                b4.byteValue();
                int i33 = MotoBudsBLEScanner$mBLEScanCallback$1.b;
                return String.format("%02X", Arrays.copyOf(new Object[]{b4}, 1));
            case 28:
                String str4 = MotoBudsConnectivityManager.z;
                ((String) obj).getClass();
                return new Object();
            default:
                String str5 = MotoBudsConnectivityManager.z;
                ((String) obj).getClass();
                return new ConcurrentHashMap();
        }
    }
}
