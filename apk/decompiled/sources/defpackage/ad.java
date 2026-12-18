package defpackage;

import android.view.View;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ad implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ AdaptiveAlertDialog g;
    public final /* synthetic */ TransparentActivity h;

    public /* synthetic */ ad(AdaptiveAlertDialog adaptiveAlertDialog, TransparentActivity transparentActivity, int i) {
        this.f = i;
        this.g = adaptiveAlertDialog;
        this.h = transparentActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        TransparentActivity transparentActivity = this.h;
        AdaptiveAlertDialog adaptiveAlertDialog = this.g;
        switch (i) {
            case 0:
                int i2 = TransparentActivity.d0;
                if (adaptiveAlertDialog.h) {
                    transparentActivity.N(adaptiveAlertDialog);
                }
                break;
            case 1:
                int i3 = TransparentActivity.d0;
                Function0 function0 = adaptiveAlertDialog.j;
                if (function0 != null) {
                    function0.invoke();
                }
                transparentActivity.N(adaptiveAlertDialog);
                break;
            case 2:
                int i4 = TransparentActivity.d0;
                Function0 function1 = adaptiveAlertDialog.k;
                if (function1 != null) {
                    function1.invoke();
                }
                transparentActivity.N(adaptiveAlertDialog);
                break;
            case 3:
                int i5 = TransparentActivity.d0;
                Function0 function2 = adaptiveAlertDialog.j;
                if (function2 != null) {
                    function2.invoke();
                }
                transparentActivity.N(adaptiveAlertDialog);
                break;
            default:
                int i6 = TransparentActivity.d0;
                Function0 function3 = adaptiveAlertDialog.k;
                if (function3 != null) {
                    function3.invoke();
                }
                transparentActivity.N(adaptiveAlertDialog);
                break;
        }
    }
}
