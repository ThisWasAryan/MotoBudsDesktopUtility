package defpackage;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatDialog;
import com.motorola.cn.cta.ctadialog.MotoCtaDialog;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ia implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ia(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                int i2 = MotoCtaDialog.z;
                ((AppCompatDialog) obj).dismiss();
                break;
            case 1:
                ((OwsGestureTutorialFragment) obj).n0();
                break;
            case 2:
                TransparentActivity transparentActivity = (TransparentActivity) obj;
                if (!transparentActivity.isChangingConfigurations()) {
                    transparentActivity.finish();
                    transparentActivity.overridePendingTransition(0, 0);
                }
                break;
            default:
                String str = TwsGestureTutorialFragment.v0;
                ((TwsGestureTutorialFragment) obj).n0();
                break;
        }
    }
}
