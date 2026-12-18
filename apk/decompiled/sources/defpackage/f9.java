package defpackage;

import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f9 implements LottieListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f9(MotoBudsAnimationView motoBudsAnimationView, String str) {
        this.a = 2;
        this.c = motoBudsAnimationView;
        this.b = str;
    }

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        int i = this.a;
        String str = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                LottieCompositionFactory.a.remove(str);
                ((AtomicBoolean) obj2).set(true);
                break;
            case 1:
                LottieCompositionFactory.a.remove(str);
                ((AtomicBoolean) obj2).set(true);
                break;
            default:
                MotoBudsAnimationView motoBudsAnimationView = (MotoBudsAnimationView) obj2;
                String str2 = MotoBudsAnimationView.C;
                motoBudsAnimationView.setAnimation(str);
                motoBudsAnimationView.e();
                break;
        }
    }

    public /* synthetic */ f9(String str, AtomicBoolean atomicBoolean, int i) {
        this.a = i;
        this.b = str;
        this.c = atomicBoolean;
    }
}
