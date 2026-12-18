package defpackage;

import android.content.DialogInterface;
import com.motorola.cn.cta.ctadialog.MotoCtaDialog;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ha implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoCtaDialog g;

    public /* synthetic */ ha(MotoCtaDialog motoCtaDialog, int i) {
        this.f = i;
        this.g = motoCtaDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f;
        MotoCtaDialog motoCtaDialog = this.g;
        switch (i2) {
            case 0:
                o8 o8Var = motoCtaDialog.u;
                if (o8Var != null) {
                    o8Var.onClick(dialogInterface, -103);
                }
                break;
            default:
                o8 o8Var2 = motoCtaDialog.w;
                if (o8Var2 != null) {
                    o8Var2.onClick(dialogInterface, -101);
                }
                break;
        }
    }
}
