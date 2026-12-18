package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.SupportedBud;
import com.motorola.motobuds.data.SupportedBudsListItem;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.features.VariationOverride;
import com.motorola.motobuds.viewmodel.SupportedBudsViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/viewmodel/SupportedBudsViewModel;", "Landroidx/lifecycle/ViewModel;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SupportedBudsViewModel extends ViewModel {
    public static final String j;
    public final BudsFeatureManager g;
    public final Lazy h;
    public final Lazy i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/SupportedBudsViewModel$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        j = Logger.Companion.a();
    }

    public SupportedBudsViewModel(BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.g = budsFeatureManager;
        final int i = 0;
        this.h = LazyKt.b(new Function0(this) { // from class: wc
            public final /* synthetic */ SupportedBudsViewModel g;

            {
                this.g = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                int i2 = i;
                SupportedBudsViewModel supportedBudsViewModel = this.g;
                switch (i2) {
                    case 0:
                        String str = SupportedBudsViewModel.j;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayListC = supportedBudsViewModel.g.c();
                        if (arrayListC != null) {
                            arrayList = new ArrayList();
                            int size = arrayListC.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayListC.get(i3);
                                i3++;
                                if (((DeviceVariation) obj).isVisibleInSupportedList()) {
                                    arrayList.add(obj);
                                }
                            }
                        } else {
                            arrayList = EmptyList.f;
                        }
                        Log.d(str, "fetchSupportedBuds: total devices from manager: " + arrayList.size());
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : arrayList) {
                            Integer deviceType = ((DeviceVariation) obj2).getDeviceType();
                            Object arrayList3 = linkedHashMap.get(deviceType);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                linkedHashMap.put(deviceType, arrayList3);
                            }
                            ((List) arrayList3).add(obj2);
                        }
                        BudType budType = BudType.TWS;
                        supportedBudsViewModel.o(arrayList2, linkedHashMap, 0, R.string.supported_buds_tile2);
                        supportedBudsViewModel.o(arrayList2, linkedHashMap, 1, R.string.supported_buds_tile1);
                        Log.d(str, "fetchSupportedBuds: Final listItems size: " + arrayList2.size());
                        return StateFlowKt.a(arrayList2);
                    default:
                        return FlowKt.c((MutableStateFlow) supportedBudsViewModel.h.getValue());
                }
            }
        });
        final int i2 = 1;
        this.i = LazyKt.b(new Function0(this) { // from class: wc
            public final /* synthetic */ SupportedBudsViewModel g;

            {
                this.g = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                int i3 = i2;
                SupportedBudsViewModel supportedBudsViewModel = this.g;
                switch (i3) {
                    case 0:
                        String str = SupportedBudsViewModel.j;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayListC = supportedBudsViewModel.g.c();
                        if (arrayListC != null) {
                            arrayList = new ArrayList();
                            int size = arrayListC.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayListC.get(i4);
                                i4++;
                                if (((DeviceVariation) obj).isVisibleInSupportedList()) {
                                    arrayList.add(obj);
                                }
                            }
                        } else {
                            arrayList = EmptyList.f;
                        }
                        Log.d(str, "fetchSupportedBuds: total devices from manager: " + arrayList.size());
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : arrayList) {
                            Integer deviceType = ((DeviceVariation) obj2).getDeviceType();
                            Object arrayList3 = linkedHashMap.get(deviceType);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                linkedHashMap.put(deviceType, arrayList3);
                            }
                            ((List) arrayList3).add(obj2);
                        }
                        BudType budType = BudType.TWS;
                        supportedBudsViewModel.o(arrayList2, linkedHashMap, 0, R.string.supported_buds_tile2);
                        supportedBudsViewModel.o(arrayList2, linkedHashMap, 1, R.string.supported_buds_tile1);
                        Log.d(str, "fetchSupportedBuds: Final listItems size: " + arrayList2.size());
                        return StateFlowKt.a(arrayList2);
                    default:
                        return FlowKt.c((MutableStateFlow) supportedBudsViewModel.h.getValue());
                }
            }
        });
    }

    public final void o(ArrayList arrayList, LinkedHashMap linkedHashMap, int i, int i2) {
        Object next;
        String strA;
        List<DeviceVariation> list = (List) linkedHashMap.get(Integer.valueOf(i));
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                arrayList.add(new SupportedBudsListItem.Header(i2));
                for (DeviceVariation deviceVariation : list) {
                    deviceVariation.getClass();
                    List<VariationOverride> overrides = deviceVariation.getOverrides();
                    BudsFeatureManager budsFeatureManager = this.g;
                    String str = "0";
                    if (overrides == null) {
                        String modelId = deviceVariation.getModelId();
                        String defaultColorId = deviceVariation.getDefaultColorId();
                        if (defaultColorId == null) {
                            defaultColorId = "0";
                        }
                        strA = budsFeatureManager.a(modelId, defaultColorId);
                    } else {
                        String country = Locale.getDefault().getCountry();
                        country.getClass();
                        Locale locale = Locale.US;
                        locale.getClass();
                        String upperCase = country.toUpperCase(locale);
                        upperCase.getClass();
                        int i3 = ArraysKt.Z(new String[]{"US", "CA", "MX"}).contains(upperCase) ? 4 : ArraysKt.Z(new String[]{"CN", "HK", "MO", "TW"}).contains(upperCase) ? 3 : 0;
                        Iterator<T> it = overrides.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            Integer channelId = ((VariationOverride) next).getConditions().getChannelId();
                            if (channelId != null && channelId.intValue() == i3) {
                                break;
                            }
                        }
                        VariationOverride variationOverride = (VariationOverride) next;
                        if (variationOverride == null || (strA = variationOverride.getRowMarketName()) == null) {
                            String modelId2 = deviceVariation.getModelId();
                            String defaultColorId2 = deviceVariation.getDefaultColorId();
                            if (defaultColorId2 == null) {
                                defaultColorId2 = "0";
                            }
                            strA = budsFeatureManager.a(modelId2, defaultColorId2);
                        }
                    }
                    String modelId3 = deviceVariation.getModelId();
                    String defaultColorId3 = deviceVariation.getDefaultColorId();
                    if (defaultColorId3 != null) {
                        str = defaultColorId3;
                    }
                    arrayList.add(new SupportedBudsListItem.BudItem(new SupportedBud(strA, modelId3, str)));
                }
            }
        }
    }
}
