package defpackage;

import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.MaterialCheckable;
import com.motorola.motobuds.databinding.FragmentFindMyDeviceBinding;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.ui.fragment.FindMyDeviceFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c4 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Integer num;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Chip chip = (Chip) obj;
                MaterialCheckable.OnCheckedChangeListener onCheckedChangeListener = chip.o;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.a(chip, z);
                    throw null;
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = chip.n;
                if (onCheckedChangeListener2 != null) {
                    onCheckedChangeListener2.onCheckedChanged(compoundButton, z);
                    return;
                }
                return;
            case 1:
                compoundButton.getClass();
                ViewDataBinding viewDataBinding = ((FindMyDeviceFragment) obj).l0;
                viewDataBinding.getClass();
                ((FragmentFindMyDeviceBinding) viewDataBinding).z.setChecked(z);
                return;
            default:
                SoundsFragment soundsFragment = (SoundsFragment) obj;
                String str = SoundsFragment.y0;
                compoundButton.getClass();
                if (z) {
                    ViewDataBinding viewDataBinding2 = soundsFragment.l0;
                    viewDataBinding2.getClass();
                    if (((FragmentSoundBinding) viewDataBinding2).F.isChecked() && (num = (Integer) soundsFragment.z0().s0.d()) != null && num.intValue() == 1 && soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                        soundsFragment.z0().O(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
