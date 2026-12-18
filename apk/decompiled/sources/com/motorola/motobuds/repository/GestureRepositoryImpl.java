package com.motorola.motobuds.repository;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.GestureOffSettings;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.aa;
import defpackage.e3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/repository/GestureRepositoryImpl;", "Lcom/motorola/motobuds/repository/GestureRepository;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GestureRepositoryImpl implements GestureRepository {
    public static final String e;
    public final Context a;
    public final DeviceClientImpl b;
    public final MotoBudsPreferencesManager c;
    public final BudsFeatureManager d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/repository/GestureRepositoryImpl$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        e = Logger.Companion.a();
    }

    public GestureRepositoryImpl(Context context, DeviceClientImpl deviceClientImpl, MotoBudsPreferencesManager motoBudsPreferencesManager, BudsFeatureManager budsFeatureManager) {
        deviceClientImpl.getClass();
        budsFeatureManager.getClass();
        this.a = context;
        this.b = deviceClientImpl;
        this.c = motoBudsPreferencesManager;
        this.d = budsFeatureManager;
    }

    public final void a(String str, String str2) {
        int[] iArr;
        int[] iArr2;
        str.getClass();
        String str3 = e;
        Log.d(str3, "enforceDefaultPressAndHoldGesture");
        BudsFeature budsFeature = BudsFeature.AI;
        BudsFeatureManager budsFeatureManager = this.d;
        Integer numValueOf = null;
        boolean zF = budsFeatureManager.f(str, budsFeature, null);
        e3.A("isAISupportedOnBuds=", str3, zF);
        Set set = Utils.a;
        boolean z = zF && Utils.i(this.a, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App") && (f() || this.c.l());
        e3.A(" canShowQira=", str3, z);
        int i = 4;
        if (z) {
            int iB = b();
            e3.y("Evaluating aiTitleResId -> ", iB, str3);
            if (iB == R.string.quantum_motorola_title || iB == R.string.quantum_lenovo_title || iB == R.string.moto_ai_title) {
                i = 15;
            } else {
                Log.d(str3, " No match found for ID " + iB + ". Falling back to TOGGLE_CONFIG_VOICE_ASSISTANT");
            }
        }
        boolean z2 = budsFeatureManager.b(str) == BudType.OWS;
        e3.A("isOws=", str3, z2);
        List listG = z2 ? CollectionsKt.G(Integer.valueOf(i)) : CollectionsKt.H(10, 7, 8, 9);
        ToggleConfigs toggleConfigsE = e(str2);
        Integer numValueOf2 = (toggleConfigsE == null || (iArr2 = toggleConfigsE.b) == null) ? null : Integer.valueOf(iArr2[3]);
        if (toggleConfigsE != null && (iArr = toggleConfigsE.c) != null) {
            numValueOf = Integer.valueOf(iArr[3]);
        }
        DeviceClientImpl deviceClientImpl = this.b;
        if ((numValueOf2 == null || numValueOf2.intValue() != 0) && (numValueOf2 == null || numValueOf2.intValue() != i)) {
            h(str2, BudSide.LEFT, 3, i);
            try {
                if (deviceClientImpl.s(str2).c == 1) {
                    deviceClientImpl.D(str2, 13, 0);
                }
            } catch (Exception e2) {
                Log.e(str3, "enforceDefaultPressAndHoldGesture: Error updating dual connection", e2);
            }
        }
        if ((numValueOf != null && numValueOf.intValue() == 0) || CollectionsKt.p(listG, numValueOf)) {
            return;
        }
        h(str2, BudSide.RIGHT, 3, ((Number) listG.get(0)).intValue());
        if (z2) {
            try {
                if (deviceClientImpl.s(str2).c == 1) {
                    deviceClientImpl.D(str2, 13, 0);
                }
            } catch (Exception e3) {
                Log.e(str3, "enforceDefaultPressAndHoldGesture: Error updating dual connection", e3);
            }
        }
    }

    public final int b() {
        boolean zF = f();
        Context context = this.a;
        if (zF) {
            String str = QuantumUtils.a;
            return Utils.r(context) ? R.string.quantum_motorola_title : R.string.quantum_lenovo_title;
        }
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.c;
        boolean zN = motoBudsPreferencesManager.n();
        boolean zL = motoBudsPreferencesManager.l();
        if (zN) {
            if (zL) {
                return R.string.moto_ai_title;
            }
            String str2 = QuantumUtils.a;
            return Utils.r(context) ? R.string.quantum_motorola_title : R.string.quantum_lenovo_title;
        }
        Log.d(e, "AI Text Decision: qtInstalled=" + zF + ", qtEverInstalled=" + zN + ", motoAiEnabled=" + zL);
        return R.string.moto_ai_title;
    }

    public final ArrayList c(String str) {
        str.getClass();
        Log.d(e, "getGestureOffSettings: mac=".concat(str));
        String string = this.c.f().getString(str.concat("_gesture"), "");
        if (string == null || StringsKt.B(string)) {
            return null;
        }
        List listN = StringsKt.N(string, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            List listN2 = StringsKt.N((String) it.next(), new String[]{"|"}, 6);
            arrayList.add(new GestureOffSettings(Integer.parseInt((String) listN2.get(0)), Integer.parseInt((String) listN2.get(1)), Integer.parseInt((String) listN2.get(2))));
        }
        return arrayList;
    }

    public final PrimaryEarbud d(String str) {
        str.getClass();
        try {
            return this.b.y(str);
        } catch (Exception e2) {
            Log.e(e, "getPrimaryBudsInfo: Error", e2);
            return null;
        }
    }

    public final ToggleConfigs e(String str) {
        str.getClass();
        String strConcat = "getToggleConfigs: mac=".concat(str);
        String str2 = e;
        Log.d(str2, strConcat);
        try {
            return this.b.A(str);
        } catch (Exception e2) {
            Log.e(str2, "getToggleConfigs: Error", e2);
            return null;
        }
    }

    public final boolean f() {
        String str = QuantumUtils.a;
        return QuantumUtils.c(this.a).a;
    }

    public final void g(String str, List list) {
        str.getClass();
        Log.d(e, "setGestureOffSettings: mac=" + str + ", settings=" + list);
        this.c.f().edit().putString(str.concat("_gesture"), CollectionsKt.D(list, ",", null, null, new aa(0), 30)).apply();
    }

    public final void h(String str, BudSide budSide, int i, int i2) {
        str.getClass();
        String str2 = e;
        Log.d(str2, "setGestureToggle: mac=" + str + ", side=" + budSide + ", index=" + i + ", value=" + i2);
        try {
            this.b.H(str, new ToggleUnit(budSide.f, i, i2));
        } catch (RemoteException e2) {
            Log.e(str2, "setGestureToggle: Error", e2);
        }
    }
}
