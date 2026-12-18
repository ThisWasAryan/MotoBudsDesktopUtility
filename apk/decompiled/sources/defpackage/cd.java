package defpackage;

import android.view.View;
import com.motorola.motobuds.ui.activity.TutorialActivity;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cd implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ TutorialActivity g;

    public /* synthetic */ cd(TutorialActivity tutorialActivity, int i) {
        this.f = i;
        this.g = tutorialActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        TutorialActivity tutorialActivity = this.g;
        switch (i) {
            case 0:
                int i2 = TutorialActivity.V;
                tutorialActivity.M().s.k(Boolean.TRUE);
                break;
            default:
                int i3 = TutorialActivity.V;
                tutorialActivity.finishAndRemoveTask();
                break;
        }
    }
}
