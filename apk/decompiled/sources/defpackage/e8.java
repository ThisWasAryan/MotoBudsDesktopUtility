package defpackage;

import android.content.res.AssetFileDescriptor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import androidx.work.impl.utils.IdGenerator;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = ((IdGenerator) obj).a;
                Long longValue = workDatabase.z().getLongValue("next_alarm_manager_id");
                int iLongValue = longValue != null ? (int) longValue.longValue() : 0;
                workDatabase.z().insertPreference(new Preference("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case 1:
                return LottieCompositionFactory.c((ByteArrayInputStream) obj, null);
            case 2:
                HashMap map = LottieCompositionFactory.a;
                return new LottieResult((LottieComposition) obj);
            default:
                return (AssetFileDescriptor) obj;
        }
    }
}
