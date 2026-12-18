package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.internal.NavControllerImpl;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.service.AmbientSoundService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ h0(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = serializable;
        this.j = obj3;
        this.k = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        List listSubList;
        int i = this.f;
        Unit unit = Unit.a;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Serializable serializable = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (i) {
            case 0:
                AmbientSoundService ambientSoundService = (AmbientSoundService) obj4;
                String str = (String) serializable;
                MutableState mutableState = (MutableState) obj2;
                Long l = (Long) obj;
                double dLongValue = l.longValue() / 60.0d;
                int iA = MathKt.a(dLongValue);
                ((MutableIntState) obj3).m(iA);
                ((MotoBudsPreferencesManager) obj5).t(iA);
                if (ambientSoundService != null) {
                    int iA2 = MathKt.a(dLongValue);
                    ambientSoundService.B.setValue(Integer.valueOf(iA2));
                    ambientSoundService.D.setValue(l);
                    ambientSoundService.F.setValue(Boolean.TRUE);
                    ambientSoundService.c().t(iA2);
                    if (((Boolean) ambientSoundService.v.getValue()).booleanValue()) {
                        ambientSoundService.k();
                    } else {
                        ambientSoundService.i(str);
                    }
                }
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj4;
                Ref.IntRef intRef = (Ref.IntRef) serializable;
                NavControllerImpl navControllerImpl = (NavControllerImpl) obj3;
                Bundle bundle = (Bundle) obj2;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                navBackStackEntry.getClass();
                ((Ref.BooleanRef) obj5).f = true;
                int iIndexOf = arrayList.indexOf(navBackStackEntry);
                if (iIndexOf != -1) {
                    int i2 = iIndexOf + 1;
                    listSubList = arrayList.subList(intRef.f, i2);
                    intRef.f = i2;
                } else {
                    listSubList = EmptyList.f;
                }
                navControllerImpl.a(navBackStackEntry.g, bundle, navBackStackEntry, listSubList);
                break;
        }
        return unit;
    }
}
