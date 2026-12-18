package com.motorola.motobuds.common;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.data.CodecConfigInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/CodecUtils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CodecUtils {
    public static final Map a = MapsKt.g(new Pair(0, "SBC"), new Pair(1, "AAC"), new Pair(2, "aptX"), new Pair(3, "aptX HD"), new Pair(4, "LDAC"), new Pair(5, "LC3"), new Pair(6, "Opus"), new Pair(7, "aptX Adaptive"), new Pair(8, "aptX TWS+"), new Pair(9, "LHDC V3"), new Pair(10, "LLAC (LHDC LL)"), new Pair(11, "LHDC V5"), new Pair(12, "HWA (LHDC HWA)"), new Pair(13, "aptX Low Latency"), new Pair(14, "aptX Lossless"), new Pair(15, "aptX Voice"), new Pair(16, "aptX Adaptive TWS"), new Pair(17, "Samsung SSC"), new Pair(18, "Samsung SSC HiFi"), new Pair(19, "LHDC (Generic)"), new Pair(20, "Samsung UHQ-BT"), new Pair(30, "Dirac Virtuo"), new Pair(31, "Dirac Spatial"), new Pair(32, "Dirac Custom"), new Pair(40, "Mi True Wireless HD"), new Pair(41, "Sony Proprietary"), new Pair(42, "Vendor Reserved"), new Pair(1000, "INVALID CODEC"));

    public static CodecConfigInfo a(Object obj) {
        int iIntValue;
        if (obj == null) {
            return null;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "codec raw is " + obj);
        try {
            String string = obj.toString();
            String strY = StringsKt.Y(StringsKt.V(string, "codecName:", string), ",");
            Object objInvoke = obj.getClass().getDeclaredMethod("getCodecType", null).invoke(obj, null);
            Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
            if (num == null) {
                return null;
            }
            int iIntValue2 = num.intValue();
            Object objInvoke2 = obj.getClass().getDeclaredMethod("getSampleRate", null).invoke(obj, null);
            Integer num2 = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
            if (num2 == null) {
                return null;
            }
            int iIntValue3 = num2.intValue();
            Object objInvoke3 = obj.getClass().getDeclaredMethod("getBitsPerSample", null).invoke(obj, null);
            Integer num3 = objInvoke3 instanceof Integer ? (Integer) objInvoke3 : null;
            if (num3 == null) {
                return null;
            }
            int iIntValue4 = num3.intValue();
            Object objInvoke4 = obj.getClass().getDeclaredMethod("getChannelMode", null).invoke(obj, null);
            Integer num4 = objInvoke4 instanceof Integer ? (Integer) objInvoke4 : null;
            if (num4 == null) {
                return null;
            }
            int iIntValue5 = num4.intValue();
            try {
                Object objInvoke5 = obj.getClass().getDeclaredMethod("getBitRate", null).invoke(obj, null);
                objInvoke5.getClass();
                iIntValue = ((Integer) objInvoke5).intValue();
            } catch (Exception unused) {
                iIntValue = -1;
            }
            int i = iIntValue;
            ListBuilder listBuilderR = CollectionsKt.r();
            if ((iIntValue3 & 1) != 0) {
                listBuilderR.add(44100);
            }
            if ((iIntValue3 & 2) != 0) {
                listBuilderR.add(48000);
            }
            if ((iIntValue3 & 4) != 0) {
                listBuilderR.add(88200);
            }
            if ((iIntValue3 & 8) != 0) {
                listBuilderR.add(96000);
            }
            if ((iIntValue3 & 16) != 0) {
                listBuilderR.add(176400);
            }
            if ((iIntValue3 & 32) != 0) {
                listBuilderR.add(192000);
            }
            ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
            ListBuilder listBuilderR2 = CollectionsKt.r();
            if ((iIntValue4 & 1) != 0) {
                listBuilderR2.add(16);
            }
            if ((iIntValue4 & 2) != 0) {
                listBuilderR2.add(24);
            }
            if ((iIntValue4 & 4) != 0) {
                listBuilderR2.add(32);
            }
            ListBuilder listBuilderN2 = CollectionsKt.n(listBuilderR2);
            ListBuilder listBuilderR3 = CollectionsKt.r();
            if ((iIntValue5 & 1) != 0) {
                listBuilderR3.add("Mono");
            }
            if ((iIntValue5 & 2) != 0) {
                listBuilderR3.add("Stereo");
            }
            return new CodecConfigInfo(iIntValue2, strY, listBuilderN, listBuilderN2, CollectionsKt.n(listBuilderR3), i);
        } catch (Exception unused2) {
            return null;
        }
    }
}
