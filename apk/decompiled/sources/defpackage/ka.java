package defpackage;

import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.internal.NavControllerImpl;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.DialogHiResSwitchBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ka implements Function1 {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ ka(String str, String str2, SoundsFragment soundsFragment, CustomSwitchPreference customSwitchPreference, boolean z) {
        this.h = str;
        this.i = str2;
        this.j = soundsFragment;
        this.k = customSwitchPreference;
        this.g = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        int i2 = 1;
        boolean z = this.g;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Serializable serializable = this.i;
        Serializable serializable2 = this.h;
        switch (i) {
            case 0:
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                navBackStackEntry.getClass();
                ((Ref.BooleanRef) serializable2).f = true;
                ((Ref.BooleanRef) serializable).f = true;
                ((NavControllerImpl) obj3).n(navBackStackEntry, z, (ArrayDeque) obj2);
                break;
            default:
                SoundsFragment soundsFragment = (SoundsFragment) obj3;
                View view = (View) obj;
                String str = SoundsFragment.y0;
                view.getClass();
                int i3 = DialogHiResSwitchBinding.C;
                DialogHiResSwitchBinding dialogHiResSwitchBinding = (DialogHiResSwitchBinding) DataBindingUtil.a.b(null, view, R.layout.dialog_hi_res_switch);
                dialogHiResSwitchBinding.B.setText((String) serializable2);
                MaterialButton materialButton = dialogHiResSwitchBinding.A;
                materialButton.setText((String) serializable);
                materialButton.setOnClickListener(new pc(soundsFragment, (CustomSwitchPreference) obj2, z, i2));
                dialogHiResSwitchBinding.z.setOnClickListener(new nc(soundsFragment, 4));
                break;
        }
        return unit;
    }

    public /* synthetic */ ka(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, NavControllerImpl navControllerImpl, boolean z, ArrayDeque arrayDeque) {
        this.h = booleanRef;
        this.i = booleanRef2;
        this.j = navControllerImpl;
        this.g = z;
        this.k = arrayDeque;
    }
}
