package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.Observable;
import androidx.databinding.PropertyChangeRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.gson.Gson;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.EqualizerCustomSettings;
import com.motorola.budslib.kmp.sdk.constant.EqualiserBandUnit;
import com.motorola.budslib.kmp.sdk.constant.UserSetEqualiserUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.layouts.GeqView;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import defpackage.v5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/viewmodel/EqualizerViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/databinding/Observable;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EqualizerViewModel extends ViewModel implements Observable {
    public final BudsDatabaseManager g;
    public final Lazy h;
    public DeviceClientImpl i;
    public MotoBudsPreferencesManager j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final EqualizerViewModel$internalInteractionListener$1 u;
    public final EqualizerViewModel$_graphicEqualizerPreset$1 v;
    public final EqualizerViewModel$_equalizerGainsLiveData$1 w;

    /* JADX WARN: Type inference failed for: r12v13, types: [com.motorola.motobuds.viewmodel.EqualizerViewModel$internalInteractionListener$1] */
    /* JADX WARN: Type inference failed for: r12v14, types: [com.motorola.motobuds.viewmodel.EqualizerViewModel$_graphicEqualizerPreset$1] */
    public EqualizerViewModel(BudsDatabaseManager budsDatabaseManager) {
        budsDatabaseManager.getClass();
        this.g = budsDatabaseManager;
        this.h = LazyKt.b(new v5(1));
        new Gson();
        this.k = 1;
        this.l = 2;
        this.m = 3;
        this.n = 4;
        this.o = 63;
        Boolean bool = Boolean.FALSE;
        this.p = new MutableLiveData(bool);
        this.q = new MutableLiveData(bool);
        this.r = new MutableLiveData(bool);
        this.s = new MutableLiveData();
        this.t = new MutableLiveData();
        this.u = new GeqView.InteractionListener() { // from class: com.motorola.motobuds.viewmodel.EqualizerViewModel$internalInteractionListener$1
            @Override // com.motorola.motobuds.layouts.GeqView.InteractionListener
            public final void a() {
                EqualizerViewModel equalizerViewModel = this.a;
                MutableLiveData mutableLiveData = equalizerViewModel.t;
                Float[] fArr = (Float[]) equalizerViewModel.s.d();
                if (fArr == null || fArr.length == 0) {
                    return;
                }
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "onInteractionFinish. savedEqualizerGainsLiveData: ".concat(ArraysKt.I(63, fArr)));
                String str = (String) mutableLiveData.d();
                if (str != null) {
                    if (mutableLiveData.d() != null) {
                        BudsDatabaseManager budsDatabaseManager2 = equalizerViewModel.g;
                        ArrayList arrayList = new ArrayList();
                        ArraysKt.Q(fArr, arrayList);
                        budsDatabaseManager2.d(str, new EqualizerCustomSettings(arrayList));
                    }
                    equalizerViewModel.t(fArr);
                    DeviceClientImpl deviceClientImpl = equalizerViewModel.i;
                    if (deviceClientImpl != null) {
                        deviceClientImpl.E(str, fArr);
                    } else {
                        Intrinsics.f("mTwsBudsManager");
                        throw null;
                    }
                }
            }
        };
        this.v = new MutableLiveData<Integer>() { // from class: com.motorola.motobuds.viewmodel.EqualizerViewModel$_graphicEqualizerPreset$1
            {
                super(Integer.MIN_VALUE);
            }

            @Override // androidx.lifecycle.LiveData
            public final void k(Object obj) {
                String str;
                Integer num = (Integer) obj;
                EqualizerViewModel equalizerViewModel = this.l;
                MutableLiveData mutableLiveData = equalizerViewModel.t;
                super.k(num);
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "setSelectedGeqPreset.set: geq=" + num);
                if (num == null || (str = (String) mutableLiveData.d()) == null) {
                    return;
                }
                DeviceClientImpl deviceClientImpl = equalizerViewModel.i;
                if (deviceClientImpl == null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                deviceClientImpl.F(num.intValue(), str);
                if (mutableLiveData.d() != null) {
                    BudsDatabaseManager budsDatabaseManager2 = equalizerViewModel.g;
                    Object objD = mutableLiveData.d();
                    objD.getClass();
                    budsDatabaseManager2.e((String) objD, String.valueOf(num.intValue()));
                }
            }
        };
        this.w = new EqualizerViewModel$_equalizerGainsLiveData$1(this, new EqualizerCustomSettings(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f).a());
    }

    public static ArrayList o(EqualiserConfig equaliserConfig) {
        List<UserSetEqualiserUnit> list = equaliserConfig.g;
        ArrayList arrayList = list != null ? new ArrayList(list.size()) : null;
        if (list == null) {
            boolean z = Logger.a;
            Log.e(Logger.Companion.a(), "User set equaliser unit list null");
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        boolean z2 = Logger.a;
        Log.d(Logger.Companion.a(), "User set equaliser unit list size " + list.size());
        for (UserSetEqualiserUnit userSetEqualiserUnit : list) {
            if (!userSetEqualiserUnit.e.isEmpty()) {
                ArrayList arrayList3 = userSetEqualiserUnit.e;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    EqualiserBandUnit equaliserBandUnit = (EqualiserBandUnit) obj;
                    boolean z3 = Logger.a;
                    Log.d(Logger.Companion.a(), "User set equaliser unit band frequency: " + equaliserBandUnit.c + ", gain: " + equaliserBandUnit.b);
                    arrayList2.add(Float.valueOf(equaliserBandUnit.b));
                }
            }
        }
        return arrayList2;
    }

    @Override // androidx.databinding.Observable
    public final void a(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        ((PropertyChangeRegistry) this.h.getValue()).a(onPropertyChangedCallback);
    }

    @Override // androidx.databinding.Observable
    public final void j(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        ((PropertyChangeRegistry) this.h.getValue()).h(onPropertyChangedCallback);
    }

    public final Float[] p() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.j;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String string = motoBudsPreferencesManager.f().getString("equalizer_gains", null);
        if (string != null) {
            return (Float[]) new Gson().b(Float[].class, string);
        }
        return null;
    }

    public final void q(int i, String str, boolean z) {
        Float[] fArrP;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z2 = Logger.a;
        Log.e(Logger.Companion.a(), "initEqualizerSettings for ".concat(str));
        this.t.i(str);
        int i2 = Intrinsics.a(this.r.d(), Boolean.TRUE) ? 5 : 10;
        try {
            DeviceClientImpl deviceClientImpl = this.i;
            if (deviceClientImpl == null) {
                Intrinsics.f("mTwsBudsManager");
                throw null;
            }
            EqualiserConfig equaliserConfigQ = deviceClientImpl.q(str);
            Integer numValueOf = equaliserConfigQ != null ? Integer.valueOf(equaliserConfigQ.e) : null;
            EqualizerViewModel$_graphicEqualizerPreset$1 equalizerViewModel$_graphicEqualizerPreset$1 = this.v;
            EqualizerViewModel$_equalizerGainsLiveData$1 equalizerViewModel$_equalizerGainsLiveData$1 = this.w;
            int i3 = 0;
            if (numValueOf != null && numValueOf.intValue() > 0) {
                equalizerViewModel$_graphicEqualizerPreset$1.i(numValueOf);
                ArrayList arrayListO = o(equaliserConfigQ);
                fArrP = arrayListO != null ? (Float[]) arrayListO.toArray(new Float[0]) : null;
                if (fArrP == null || fArrP.length != i2) {
                    fArrP = p();
                }
                if (fArrP == null || fArrP.length != i2) {
                    fArrP = new Float[i2];
                    while (i3 < i2) {
                        fArrP[i3] = fValueOf;
                        i3++;
                    }
                }
                int iIntValue = numValueOf.intValue();
                if ((1 > iIntValue || iIntValue >= 5) && z) {
                    equalizerViewModel$_equalizerGainsLiveData$1.i(fArrP);
                } else if (!z) {
                    equalizerViewModel$_equalizerGainsLiveData$1.i(fArrP);
                }
                t(fArrP);
                return;
            }
            Log.e(Logger.Companion.a(), "Set default config " + i);
            equalizerViewModel$_graphicEqualizerPreset$1.i(Integer.valueOf(i));
            if (equaliserConfigQ == null) {
                Float[] fArr = new Float[i2];
                while (i3 < i2) {
                    fArr[i3] = fValueOf;
                    i3++;
                }
                equalizerViewModel$_equalizerGainsLiveData$1.i(fArr);
                t(fArr);
                return;
            }
            ArrayList arrayListO2 = o(equaliserConfigQ);
            fArrP = arrayListO2 != null ? (Float[]) arrayListO2.toArray(new Float[0]) : null;
            if (fArrP == null || fArrP.length != i2) {
                fArrP = new Float[i2];
                while (i3 < i2) {
                    fArrP[i3] = fValueOf;
                    i3++;
                }
            }
            equalizerViewModel$_equalizerGainsLiveData$1.i(fArrP);
            t(fArrP);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void r(int i) {
        boolean z = Logger.a;
        e3.y("onSelectGeqPreset, newPreset=", i, Logger.Companion.a());
        i(Integer.valueOf(i));
    }

    public final void s(int i) {
        i(Integer.valueOf(i));
        int i2 = Intrinsics.a(this.r.d(), Boolean.TRUE) ? 5 : 10;
        Float[] fArr = new Float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = Float.valueOf(0.0f);
        }
        MutableLiveData mutableLiveData = this.t;
        Object objD = mutableLiveData.d();
        objD.getClass();
        ArrayList arrayList = new ArrayList();
        ArraysKt.Q(fArr, arrayList);
        this.g.d((String) objD, new EqualizerCustomSettings(arrayList));
        t(fArr);
        DeviceClientImpl deviceClientImpl = this.i;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        Object objD2 = mutableLiveData.d();
        objD2.getClass();
        deviceClientImpl.E((String) objD2, fArr);
    }

    public final void t(Float[] fArr) {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.j;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        motoBudsPreferencesManager.f().edit().putString("equalizer_gains", new Gson().g(fArr)).apply();
    }
}
