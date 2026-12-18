package defpackage;

import com.motorola.motobuds.databinding.FragmentSupportedBudsBottomSheetBinding;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ SupportedBudsBottomSheetFragment g;

    public /* synthetic */ vc(SupportedBudsBottomSheetFragment supportedBudsBottomSheetFragment, int i) {
        this.f = i;
        this.g = supportedBudsBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        SupportedBudsBottomSheetFragment supportedBudsBottomSheetFragment = this.g;
        switch (i) {
            case 0:
                FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding = supportedBudsBottomSheetFragment.C0;
                fragmentSupportedBudsBottomSheetBinding.getClass();
                fragmentSupportedBudsBottomSheetBinding.j.post(new vc(supportedBudsBottomSheetFragment, 1));
                break;
            default:
                FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding2 = supportedBudsBottomSheetFragment.C0;
                fragmentSupportedBudsBottomSheetBinding2.getClass();
                fragmentSupportedBudsBottomSheetBinding2.j.scrollTo(0, 0);
                break;
        }
    }
}
