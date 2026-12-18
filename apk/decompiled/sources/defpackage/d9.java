package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d9 implements LottieListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieAnimationView b;

    public /* synthetic */ d9(LottieAnimationView lottieAnimationView, int i) {
        this.a = i;
        this.b = lottieAnimationView;
    }

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        int i = this.a;
        LottieAnimationView lottieAnimationView = this.b;
        switch (i) {
            case 0:
                lottieAnimationView.setComposition((LottieComposition) obj);
                break;
            default:
                MotoBudsAnimationView motoBudsAnimationView = (MotoBudsAnimationView) lottieAnimationView;
                String str = MotoBudsAnimationView.C;
                motoBudsAnimationView.setComposition((LottieComposition) obj);
                motoBudsAnimationView.e();
                break;
        }
    }
}
