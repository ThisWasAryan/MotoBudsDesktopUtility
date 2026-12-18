package com.motorola.budslib.kmp.sdk.constant;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g;
import defpackage.s2;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF1' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/BudsConfigType;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsConfigType {
    public static final Companion h;
    public static final LinkedHashMap i;
    public static final BudsConfigType j;
    public static final BudsConfigType k;
    public static final BudsConfigType l;
    public static final BudsConfigType m;
    public static final BudsConfigType n;
    public static final BudsConfigType o;
    public static final /* synthetic */ BudsConfigType[] p;
    public static final /* synthetic */ EnumEntries q;
    public final int f;
    public final Function0 g;

    /* JADX INFO: Fake field, exist only in values array */
    BudsConfigType EF1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/BudsConfigType$Companion;", "", "", "", "Lcom/motorola/budslib/kmp/sdk/constant/BudsConfigType;", "idMap", "Ljava/util/Map;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static BudsConfigType a(int i) {
            return (BudsConfigType) BudsConfigType.i.get(Integer.valueOf(i));
        }
    }

    static {
        int i2 = 11;
        BudsConfigType budsConfigType = new BudsConfigType("DEMO_STATE", 0, 0, new g(i2));
        int i3 = 13;
        BudsConfigType budsConfigType2 = new BudsConfigType("NOISE_CONTROL_ANC", 1, 1, new g(i3));
        j = budsConfigType2;
        BudsConfigType budsConfigType3 = new BudsConfigType("NOISE_CONTROL_ADAPTIVE_HEARING", 2, 2, new g(25));
        BudsConfigType budsConfigType4 = new BudsConfigType("FIT_STATE", 3, 3, new s2(7));
        k = budsConfigType4;
        BudsConfigType budsConfigType5 = new BudsConfigType("FIT_STATUS", 4, 4, new s2(i2));
        BudsConfigType budsConfigType6 = new BudsConfigType("IN_EAR_DETECTION", 5, 5, new s2(12));
        BudsConfigType budsConfigType7 = new BudsConfigType("IN_EAR_STATUS", 6, 6, new s2(i3));
        BudsConfigType budsConfigType8 = new BudsConfigType("FIND_DEVICE", 7, 7, new s2(15));
        BudsConfigType budsConfigType9 = new BudsConfigType("SPATIAL_AUDIO", 8, 8, new s2(16));
        BudsConfigType budsConfigType10 = new BudsConfigType("LE_AUDIO", 9, 9, new s2(17));
        BudsConfigType budsConfigType11 = new BudsConfigType("HI_RES", 10, 10, new g(22));
        BudsConfigType budsConfigType12 = new BudsConfigType("GAME_MODE", 11, 11, new s2(3));
        BudsConfigType budsConfigType13 = new BudsConfigType("TOGGLE", 12, 12, new s2(14));
        l = budsConfigType13;
        BudsConfigType budsConfigType14 = new BudsConfigType("DUAL_CONNECTION_STATE", 13, 13, new s2(18));
        m = budsConfigType14;
        BudsConfigType budsConfigType15 = new BudsConfigType("DUAL_CONNECTION_DEVICE", 14, 14, new s2(19));
        BudsConfigType budsConfigType16 = new BudsConfigType("EQUALISER_STATE", 15, 15, new s2(20));
        n = budsConfigType16;
        BudsConfigType budsConfigType17 = new BudsConfigType("EQUALISER_AVAILABLE_EQ_SETS", 16, 16, new s2(21));
        BudsConfigType budsConfigType18 = new BudsConfigType("EQUALISER_EQ_SET", 17, 17, new s2(22));
        BudsConfigType budsConfigType19 = new BudsConfigType("EQUALISER_EQ_NUM_OF_BANDS", 18, 18, new s2(23));
        BudsConfigType budsConfigType20 = new BudsConfigType("EAR_CANAL", 19, 19, new g(12));
        BudsConfigType budsConfigType21 = new BudsConfigType("IN_CASE_STATUS", 20, 20, new g(14));
        BudsConfigType budsConfigType22 = new BudsConfigType("VOLUME_BOOST", 21, 21, new g(15));
        BudsConfigType budsConfigType23 = new BudsConfigType("CRYSTAL_TALK", 22, 22, new g(16));
        BudsConfigType budsConfigType24 = new BudsConfigType("ASR", 23, 23, new g(17));
        BudsConfigType budsConfigType25 = new BudsConfigType("FMD_VALUES_CONFIG", 24, 24, new g(18));
        BudsConfigType budsConfigType26 = new BudsConfigType("AUTO_VOLUME", 25, 25, new g(19));
        BudsConfigType budsConfigType27 = new BudsConfigType("QUICK_RECORDING", 26, 26, new g(20));
        BudsConfigType budsConfigType28 = new BudsConfigType("CASE_RECORDING", 27, 27, new g(21));
        BudsConfigType budsConfigType29 = new BudsConfigType("MOTO_AI", 28, 28, new g(23));
        BudsConfigType budsConfigType30 = new BudsConfigType("MOTO_AI_CATCH_ME_UP", 29, 29, new g(24));
        BudsConfigType budsConfigType31 = new BudsConfigType("BASS_ENHANCEMENT", 30, 30, new g(26));
        BudsConfigType budsConfigType32 = new BudsConfigType("LOGCOLLECT_DATA_STATUS", 31, 31, new g(27));
        BudsConfigType budsConfigType33 = new BudsConfigType("LOGCOLLECT_DATA", 32, 32, new g(28));
        BudsConfigType budsConfigType34 = new BudsConfigType("CHECKPOINT_DATA_CURRENT_TIME", 33, 33, new g(29));
        BudsConfigType budsConfigType35 = new BudsConfigType("CHECKPOINT_DATA_STATUS", 34, 34, new s2(0));
        BudsConfigType budsConfigType36 = new BudsConfigType("CHECKPOINT_DATA", 35, 35, new s2(1));
        BudsConfigType budsConfigType37 = new BudsConfigType("AUDIO_SHARING", 36, 36, new s2(2));
        o = budsConfigType37;
        BudsConfigType[] budsConfigTypeArr = {budsConfigType, budsConfigType2, budsConfigType3, budsConfigType4, budsConfigType5, budsConfigType6, budsConfigType7, budsConfigType8, budsConfigType9, budsConfigType10, budsConfigType11, budsConfigType12, budsConfigType13, budsConfigType14, budsConfigType15, budsConfigType16, budsConfigType17, budsConfigType18, budsConfigType19, budsConfigType20, budsConfigType21, budsConfigType22, budsConfigType23, budsConfigType24, budsConfigType25, budsConfigType26, budsConfigType27, budsConfigType28, budsConfigType29, budsConfigType30, budsConfigType31, budsConfigType32, budsConfigType33, budsConfigType34, budsConfigType35, budsConfigType36, budsConfigType37, new BudsConfigType("DANGER_DETECTION", 37, 37, new s2(4)), new BudsConfigType("LOG_DATA_TYPE", 38, 38, new s2(5)), new BudsConfigType("MAX_VOLUME_PROTECTION", 39, 39, new s2(6)), new BudsConfigType("BOOST_VOICE_STRONGLY", 40, 40, new s2(8)), new BudsConfigType("CONVERSATION_AWARENESS", 41, 41, new s2(9)), new BudsConfigType("LEAKAGE_COMPENSATION", 42, 42, new s2(10))};
        p = budsConfigTypeArr;
        q = EnumEntriesKt.a(budsConfigTypeArr);
        h = new Companion();
        BudsConfigType[] budsConfigTypeArrValues = values();
        int iE = MapsKt.e(budsConfigTypeArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iE < 16 ? 16 : iE);
        for (BudsConfigType budsConfigType38 : budsConfigTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(budsConfigType38.f), budsConfigType38);
        }
        i = linkedHashMap;
    }

    public BudsConfigType(String str, int i2, int i3, Function0 function0) {
        super(str, i2);
        this.f = i3;
        this.g = function0;
    }

    public static BudsConfigType valueOf(String str) {
        return (BudsConfigType) Enum.valueOf(BudsConfigType.class, str);
    }

    public static BudsConfigType[] values() {
        return (BudsConfigType[]) p.clone();
    }
}
