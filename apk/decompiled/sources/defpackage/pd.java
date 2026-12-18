package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.zzd;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pd implements OnCompleteListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ UserAppRatingBottomSheetFragment g;

    public /* synthetic */ pd(UserAppRatingBottomSheetFragment userAppRatingBottomSheetFragment, int i) {
        this.f = i;
        this.g = userAppRatingBottomSheetFragment;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void e(Task task) {
        int i = this.f;
        int i2 = 1;
        UserAppRatingBottomSheetFragment userAppRatingBottomSheetFragment = this.g;
        switch (i) {
            case 0:
                String str = UserAppRatingBottomSheetFragment.J0;
                task.getClass();
                FragmentActivity fragmentActivityE = userAppRatingBottomSheetFragment.e();
                if (userAppRatingBottomSheetFragment.D() || fragmentActivityE != null) {
                    if (!task.m()) {
                        userAppRatingBottomSheetFragment.u0().f().edit().putBoolean("user_app_review_shown", false).apply();
                        userAppRatingBottomSheetFragment.v0();
                        return;
                    }
                    ReviewInfo reviewInfo = (ReviewInfo) task.i();
                    Task taskA = null;
                    if (fragmentActivityE != null) {
                        zzd zzdVar = userAppRatingBottomSheetFragment.D0;
                        if (zzdVar == null) {
                            Intrinsics.f("reviewManager");
                            throw null;
                        }
                        taskA = zzdVar.a(fragmentActivityE, reviewInfo);
                    }
                    if (taskA != null) {
                        taskA.b(new pd(userAppRatingBottomSheetFragment, i2));
                        return;
                    }
                    return;
                }
                return;
            default:
                String str2 = UserAppRatingBottomSheetFragment.J0;
                task.getClass();
                userAppRatingBottomSheetFragment.u0().f().edit().putBoolean("user_app_review_shown", true).apply();
                userAppRatingBottomSheetFragment.v0();
                return;
        }
    }
}
