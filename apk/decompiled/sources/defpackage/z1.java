package defpackage;

import android.view.View;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.databinding.DataBindingUtil;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.DialogHiResSwitchBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z1 implements Function1 {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ z1(String str, SoundsFragment soundsFragment, CustomSwitchPreference customSwitchPreference, boolean z) {
        this.h = str;
        this.i = soundsFragment;
        this.j = customSwitchPreference;
        this.g = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        boolean z = this.g;
        Object obj2 = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (i) {
            case 0:
                State state = (State) obj4;
                MutableState mutableState = (MutableState) obj3;
                MutableIntState mutableIntState = (MutableIntState) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i2 = AudioSharerFragment.x0;
                if (z) {
                    if (iIntValue == 1 && ((Boolean) state.getF()).booleanValue()) {
                        mutableState.setValue(Boolean.TRUE);
                    } else {
                        mutableIntState.m(iIntValue);
                    }
                }
                break;
            default:
                SoundsFragment soundsFragment = (SoundsFragment) obj3;
                View view = (View) obj;
                String str = SoundsFragment.y0;
                view.getClass();
                int i3 = DialogHiResSwitchBinding.C;
                DialogHiResSwitchBinding dialogHiResSwitchBinding = (DialogHiResSwitchBinding) DataBindingUtil.a.b(null, view, R.layout.dialog_hi_res_switch);
                dialogHiResSwitchBinding.B.setText((String) obj4);
                MaterialButton materialButton = dialogHiResSwitchBinding.A;
                materialButton.setText(soundsFragment.x(R.string.continue_text));
                materialButton.setOnClickListener(new pc(soundsFragment, (CustomSwitchPreference) obj2, z, 0));
                dialogHiResSwitchBinding.z.setOnClickListener(new nc(soundsFragment, 3));
                break;
        }
        return unit;
    }

    public /* synthetic */ z1(boolean z, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState) {
        this.g = z;
        this.h = mutableState;
        this.i = mutableState2;
        this.j = mutableIntState;
    }
}
