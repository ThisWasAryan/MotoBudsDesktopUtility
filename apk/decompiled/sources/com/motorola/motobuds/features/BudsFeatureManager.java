package com.motorola.motobuds.features;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.GestureType;
import defpackage.e3;
import defpackage.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/features/BudsFeatureManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class BudsFeatureManager {
    public final Context a;
    public final FeaturesConfigManager b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/features/BudsFeatureManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsFeature.values().length];
            try {
                iArr[10] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsFeature budsFeature = BudsFeature.ACTIVE_NOISE_CANCELLATION;
                iArr[16] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public BudsFeatureManager(Context context, FeaturesConfigManager featuresConfigManager) {
        featuresConfigManager.getClass();
        this.a = context;
        this.b = featuresConfigManager;
    }

    public final String a(String str, String str2) {
        Object next;
        String prcMarketName;
        str.getClass();
        str2.getClass();
        List listB = this.b.b(str);
        Iterator it = listB.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((DeviceVariation) next).getDefaultColorId(), str2));
        DeviceVariation deviceVariation = (DeviceVariation) next;
        if (deviceVariation == null) {
            if (!listB.isEmpty()) {
                Log.w("BudsFeatureManager", e3.m("No variation found for modelId: ", str, " and colorId: ", str2, ". Falling back to first variation."));
            }
            deviceVariation = (DeviceVariation) CollectionsKt.y(listB);
        }
        if (deviceVariation != null) {
            Set set = Utils.a;
            String rowMarketName = (!Utils.w() || (prcMarketName = deviceVariation.getPrcMarketName()) == null || prcMarketName.length() == 0) ? deviceVariation.getRowMarketName() : deviceVariation.getPrcMarketName();
            if (rowMarketName != null) {
                return rowMarketName;
            }
        }
        String string = this.a.getString(R.string.moto_buds_txt);
        string.getClass();
        return string;
    }

    public final BudType b(String str) {
        Integer deviceType;
        str.getClass();
        FeaturesConfigManager featuresConfigManager = this.b;
        featuresConfigManager.getClass();
        DeviceVariation deviceVariation = (DeviceVariation) CollectionsKt.y(featuresConfigManager.b(str));
        Object obj = null;
        if (deviceVariation == null || (deviceType = deviceVariation.getDeviceType()) == null) {
            return null;
        }
        int iIntValue = deviceType.intValue();
        for (Object obj2 : (AbstractList) BudType.j) {
            if (((BudType) obj2).f == iIntValue) {
                obj = obj2;
                break;
            }
        }
        return (BudType) obj;
    }

    public final ArrayList c() {
        BudsFeaturesConfig budsFeaturesConfig = this.b.b;
        List<DeviceVariation> devices = budsFeaturesConfig != null ? budsFeaturesConfig.getDevices() : null;
        if (devices == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : devices) {
            Integer deviceType = ((DeviceVariation) obj).getDeviceType();
            BudType budType = BudType.TWS;
            if (deviceType != null && deviceType.intValue() == 0) {
                arrayList.add(obj);
            }
        }
        final BudsFeatureManager$getDevices$$inlined$compareByDescending$1 budsFeatureManager$getDevices$$inlined$compareByDescending$1 = new BudsFeatureManager$getDevices$$inlined$compareByDescending$1();
        List listB0 = CollectionsKt.b0(arrayList, new Comparator() { // from class: com.motorola.motobuds.features.BudsFeatureManager$getDevices$$inlined$thenByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) throws IOException {
                Integer numD0;
                Integer numD1;
                Integer num = 0;
                int iCompare = budsFeatureManager$getDevices$$inlined$compareByDescending$1.compare(obj2, obj3);
                if (iCompare != 0) {
                    return iCompare;
                }
                String defaultColorId = ((DeviceVariation) obj3).getDefaultColorId();
                if (defaultColorId == null || (numD0 = StringsKt.d0(defaultColorId)) == null) {
                    numD0 = num;
                }
                String defaultColorId2 = ((DeviceVariation) obj2).getDefaultColorId();
                if (defaultColorId2 != null && (numD1 = StringsKt.d0(defaultColorId2)) != null) {
                    num = numD1;
                }
                return ComparisonsKt.a(numD0, num);
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : devices) {
            Integer deviceType2 = ((DeviceVariation) obj2).getDeviceType();
            BudType budType2 = BudType.TWS;
            if (deviceType2 != null && deviceType2.intValue() == 1) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.P(listB0, arrayList2);
    }

    public final MotoBudsModel d(String str, String str2) {
        Object next;
        Object next2;
        str.getClass();
        str2.getClass();
        List listB = this.b.b(str);
        Integer numD0 = StringsKt.d0(str2);
        int iIntValue = numD0 != null ? numD0.intValue() : -1;
        Iterator it = listB.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List<FirmwareConfig> firmware = ((DeviceVariation) next).getFirmware();
            if (firmware != null && !firmware.isEmpty()) {
                Iterator<T> it2 = firmware.iterator();
                while (it2.hasNext()) {
                    List<Integer> colourIds = ((FirmwareConfig) it2.next()).getColourIds();
                    if (colourIds != null && colourIds.contains(Integer.valueOf(iIntValue))) {
                        break loop0;
                    }
                }
            }
        }
        DeviceVariation deviceVariation = (DeviceVariation) next;
        if (deviceVariation == null) {
            Iterator it3 = listB.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!Intrinsics.a(((DeviceVariation) next2).getDefaultColorId(), str2));
            deviceVariation = (DeviceVariation) next2;
            if (deviceVariation == null) {
                deviceVariation = (DeviceVariation) CollectionsKt.y(listB);
            }
        }
        String internalName = deviceVariation != null ? deviceVariation.getInternalName() : null;
        StringBuilder sbT = l.t("getMotoBudsModel: modelId=", str, " colorId=", str2, " resolved to ");
        sbT.append(internalName);
        Log.d("BudsFeatureManager", sbT.toString());
        if (deviceVariation != null) {
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            String internalName2 = deviceVariation.getInternalName();
            companion.getClass();
            if (internalName2 != null && internalName2.length() != 0) {
                for (MotoBudsModel motoBudsModel : MotoBudsModel.values()) {
                    if (StringsKt.w(motoBudsModel.name(), internalName2, true)) {
                        return motoBudsModel;
                    }
                }
            }
        }
        return null;
    }

    public final List e() {
        ArrayList arrayListC = c();
        if (arrayListC == null) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            CollectionsKt.i(arrayList, ((DeviceVariation) obj).getUuids());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public final boolean f(String str, BudsFeature budsFeature, Boolean bool) {
        boolean zA;
        str.getClass();
        budsFeature.getClass();
        List listB = this.b.b(str);
        if (!listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                List<Integer> featureList = ((DeviceVariation) it.next()).getFeatureList();
                if (featureList != null && featureList.contains(Integer.valueOf(budsFeature.f))) {
                    int iOrdinal = budsFeature.ordinal();
                    if (iOrdinal == 10) {
                        zA = Intrinsics.a(bool, Boolean.TRUE);
                    } else if (iOrdinal != 16) {
                        zA = true;
                    } else {
                        Set set = Utils.a;
                        Context context = this.a;
                        if (Utils.i(context, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App")) {
                            boolean zI = Utils.i(context, "com.motorola.journal", "supports_launch_pay_attention_in_background", "Journal App");
                            boolean zI2 = Utils.i(context, "com.motorola.audiorecorder", "supports_action_start_stop_recording", "Audio Recorder App");
                            if (zI || zI2) {
                                zA = true;
                            }
                        }
                        zA = false;
                    }
                    if (zA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean h(String str, GestureType gestureType) {
        List<Integer> types;
        str.getClass();
        GestureConfig gestureConfigC = this.b.c(str);
        return (gestureConfigC == null || (types = gestureConfigC.getTypes()) == null || !types.contains(Integer.valueOf(gestureType.a))) ? false : true;
    }

    public final boolean i(String str) {
        str.getClass();
        if (!h(str, GestureType.BothLongTap.b) || !f(str, BudsFeature.LIVE_TRANSLATION, null)) {
            return false;
        }
        Set set = Utils.a;
        Context context = this.a;
        boolean zI = Utils.i(context, "com.motorola.iotservice", "com.motorola.iotservice.supports_dynamic_at_command_handling", "Iot Service App");
        e3.A("isDynamicATCmdSupportedInIOTService: ", Utils.c, zI);
        return zI && Utils.p(context);
    }

    public final boolean j(String str, String str2) {
        Object next;
        str.getClass();
        str2.getClass();
        List listB = this.b.b(str);
        Iterator it = listB.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((DeviceVariation) next).getDefaultColorId(), str2));
        DeviceVariation deviceVariation = (DeviceVariation) next;
        if (deviceVariation == null) {
            deviceVariation = (DeviceVariation) CollectionsKt.y(listB);
        }
        return deviceVariation != null && deviceVariation.isNpsRequired();
    }

    public final boolean k(String str) {
        List listB = this.b.b(str);
        if (listB.isEmpty()) {
            return false;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(((DeviceVariation) it.next()).getSoundByBose(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(String str) {
        Set setO0;
        str.getClass();
        ArrayList arrayListC = c();
        if (arrayListC != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.o(arrayListC, 10));
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                arrayList.add(((DeviceVariation) obj).getModelId());
            }
            setO0 = CollectionsKt.o0(arrayList);
        } else {
            setO0 = EmptySet.f;
        }
        return setO0.contains(str);
    }
}
