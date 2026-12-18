package defpackage;

import android.content.DialogInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g7 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;

    public /* synthetic */ g7(int i) {
        this.a = i;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
            case 1:
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
            case 2:
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
            case 3:
                int i = SupportedBudsBottomSheetFragment.F0;
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, true);
                break;
            case 4:
                String str = TutorialBottomSheetFragment.O0;
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
            case 5:
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
            default:
                String str2 = UserAppRatingBottomSheetFragment.J0;
                dialogInterface.getClass();
                Utils.a((BottomSheetDialog) dialogInterface, false);
                break;
        }
    }
}
