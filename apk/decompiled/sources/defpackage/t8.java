package defpackage;

import android.content.DialogInterface;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.fragment.SendBugFragment;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import com.motorola.motobuds.viewmodel.SendBugViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t8 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t8(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                String str = LandingPageActivity.c0;
                ((LandingPageActivity) obj).Q().g.k(LandingPageViewModel.DialogType.f);
                break;
            default:
                SendBugFragment sendBugFragment = (SendBugFragment) obj;
                String str2 = SendBugFragment.y0;
                if (sendBugFragment.v0().j.d() == SendBugViewModel.LogUIState.g) {
                    sendBugFragment.v0().l.i(Boolean.FALSE);
                }
                break;
        }
    }
}
