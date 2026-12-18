package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import androidx.work.impl.utils.IdGenerator;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieCompositionFactory;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f8(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = ((IdGenerator) obj).a;
                Long longValue = workDatabase.z().getLongValue("next_job_scheduler_id");
                int i3 = 0;
                int iLongValue = longValue != null ? (int) longValue.longValue() : 0;
                workDatabase.z().insertPreference(new Preference("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                if (iLongValue < 0 || iLongValue > i2) {
                    workDatabase.z().insertPreference(new Preference("next_job_scheduler_id", (Long) 1L));
                } else {
                    i3 = iLongValue;
                }
                return Integer.valueOf(i3);
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                if (!lottieAnimationView.r) {
                    return LottieCompositionFactory.e(i2, lottieAnimationView.getContext(), null);
                }
                Context context = lottieAnimationView.getContext();
                return LottieCompositionFactory.e(i2, context, LottieCompositionFactory.i(context, i2));
        }
    }
}
