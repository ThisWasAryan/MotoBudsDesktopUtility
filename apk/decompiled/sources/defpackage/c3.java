package defpackage;

import android.view.View;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c3 implements View.OnClickListener {
    public final /* synthetic */ int f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                String str = BudsDetailFragment.Q0;
                break;
            case 1:
                String str2 = BudsDetailedInfoActivity.t0;
                break;
            default:
                String str3 = SoundsFragment.y0;
                break;
        }
    }
}
