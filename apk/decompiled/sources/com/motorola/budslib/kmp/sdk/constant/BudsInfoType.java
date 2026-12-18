package com.motorola.budslib.kmp.sdk.constant;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.s2;
import defpackage.t3;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF5' uses external variables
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/BudsInfoType;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsInfoType {
    public static final Companion h;
    public static final LinkedHashMap i;
    public static final BudsInfoType j;
    public static final BudsInfoType k;
    public static final /* synthetic */ BudsInfoType[] l;
    public static final /* synthetic */ EnumEntries m;
    public final int f;
    public final Function0 g;

    /* JADX INFO: Fake field, exist only in values array */
    BudsInfoType EF0;

    /* JADX INFO: Fake field, exist only in values array */
    BudsInfoType EF2;

    /* JADX INFO: Fake field, exist only in values array */
    BudsInfoType EF3;

    /* JADX INFO: Fake field, exist only in values array */
    BudsInfoType EF4;

    /* JADX INFO: Fake field, exist only in values array */
    BudsInfoType EF5;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/BudsInfoType$Companion;", "", "", "", "Lcom/motorola/budslib/kmp/sdk/constant/BudsInfoType;", "idMap", "Ljava/util/Map;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        int i2 = 0;
        BudsInfoType budsInfoType = new BudsInfoType("PROFILE_VERSION", 0, 0, new s2(25));
        BudsInfoType budsInfoType2 = new BudsInfoType("HARDWARE_INFO", 1, 1, new s2(26));
        j = budsInfoType2;
        BudsInfoType budsInfoType3 = new BudsInfoType("BATTERY", 2, 2, new s2(27));
        BudsInfoType budsInfoType4 = new BudsInfoType("PRIMARY_EARBUD", 3, 3, new s2(28));
        BudsInfoType budsInfoType5 = new BudsInfoType("CHARGE_STATUS", 4, 4, new s2(29));
        BudsInfoType budsInfoType6 = new BudsInfoType("FEATURE_LIST", 5, 5, new t3(i2));
        BudsInfoType budsInfoType7 = new BudsInfoType("NAME", 6, 6, new t3(1));
        k = budsInfoType7;
        BudsInfoType[] budsInfoTypeArr = {budsInfoType, budsInfoType2, budsInfoType3, budsInfoType4, budsInfoType5, budsInfoType6, budsInfoType7, new BudsInfoType("COLOR", 7, 7, new t3(2)), new BudsInfoType("CHANNEL_ID", 8, 8, new t3(3)), new BudsInfoType("ACCOUNT_KEY", 9, 10, new t3(4))};
        l = budsInfoTypeArr;
        m = EnumEntriesKt.a(budsInfoTypeArr);
        h = new Companion();
        BudsInfoType[] budsInfoTypeArrValues = values();
        int iE = MapsKt.e(budsInfoTypeArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iE < 16 ? 16 : iE);
        int length = budsInfoTypeArrValues.length;
        while (i2 < length) {
            BudsInfoType budsInfoType8 = budsInfoTypeArrValues[i2];
            linkedHashMap.put(Integer.valueOf(budsInfoType8.f), budsInfoType8);
            i2++;
        }
        i = linkedHashMap;
    }

    public BudsInfoType(String str, int i2, int i3, Function0 function0) {
        super(str, i2);
        this.f = i3;
        this.g = function0;
    }

    public static BudsInfoType valueOf(String str) {
        return (BudsInfoType) Enum.valueOf(BudsInfoType.class, str);
    }

    public static BudsInfoType[] values() {
        return (BudsInfoType[]) l.clone();
    }
}
