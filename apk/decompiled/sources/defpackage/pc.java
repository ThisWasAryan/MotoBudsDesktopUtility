package defpackage;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.SoundsFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pc implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ SoundsFragment g;
    public final /* synthetic */ CustomSwitchPreference h;
    public final /* synthetic */ boolean i;

    public /* synthetic */ pc(SoundsFragment soundsFragment, CustomSwitchPreference customSwitchPreference, boolean z, int i) {
        this.f = i;
        this.g = soundsFragment;
        this.h = customSwitchPreference;
        this.i = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        boolean z = this.i;
        CustomSwitchPreference customSwitchPreference = this.h;
        SoundsFragment soundsFragment = this.g;
        switch (i) {
            case 0:
                String str = SoundsFragment.y0;
                FragmentSoundBinding fragmentSoundBinding = (FragmentSoundBinding) soundsFragment.l0;
                if (fragmentSoundBinding != null) {
                    fragmentSoundBinding.z(Boolean.FALSE);
                    fragmentSoundBinding.C.setVisibility(0);
                }
                customSwitchPreference.toggle();
                if (!z) {
                    soundsFragment.z0().X0 = true;
                }
                soundsFragment.z0().N(z);
                AdaptiveAlertDialog adaptiveAlertDialog = soundsFragment.k0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                soundsFragment.k0 = null;
                break;
            default:
                String str2 = SoundsFragment.y0;
                ViewDataBinding viewDataBinding = soundsFragment.l0;
                viewDataBinding.getClass();
                ((FragmentSoundBinding) viewDataBinding).z(Boolean.FALSE);
                customSwitchPreference.toggle();
                if (!z) {
                    soundsFragment.z0().X0 = true;
                }
                soundsFragment.z0().N(z);
                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment.k0;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                soundsFragment.k0 = null;
                break;
        }
    }
}
