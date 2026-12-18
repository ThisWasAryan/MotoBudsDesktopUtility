package defpackage;

import android.view.View;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.activity.HomeActivity;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w7 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ HomeActivity g;

    public /* synthetic */ w7(HomeActivity homeActivity, int i) {
        this.f = i;
        this.g = homeActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        HomeActivity homeActivity = this.g;
        switch (i) {
            case 0:
                String str = HomeActivity.c0;
                view.getClass();
                PopupMenu popupMenu = new PopupMenu(homeActivity, view);
                new SupportMenuInflater(homeActivity).inflate(R.menu.menu_home_activity, popupMenu.a);
                popupMenu.c = new f(9, homeActivity);
                MenuPopupHelper menuPopupHelper = popupMenu.b;
                if (!menuPopupHelper.b()) {
                    if (menuPopupHelper.e == null) {
                        j.m("MenuPopupHelper cannot be used without an anchor");
                    } else {
                        menuPopupHelper.e(0, 0, false, false);
                    }
                    break;
                }
                break;
            case 1:
                String str2 = HomeActivity.c0;
                homeActivity.C();
                break;
            default:
                String str3 = HomeActivity.c0;
                homeActivity.finish();
                break;
        }
    }
}
