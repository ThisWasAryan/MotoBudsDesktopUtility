package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.theme.ThemeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b2 implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ AudioSharerFragment g;
    public final /* synthetic */ boolean h;

    public /* synthetic */ b2(AudioSharerFragment audioSharerFragment, boolean z, int i) {
        this.f = 0;
        this.g = audioSharerFragment;
        this.h = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f;
        Unit unit = Unit.a;
        byte b = 0;
        int i2 = 2;
        boolean z = this.h;
        AudioSharerFragment audioSharerFragment = this.g;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                int i3 = AudioSharerFragment.x0;
                audioSharerFragment.u0(z, composer, RecomposeScopeImplKt.a(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                int i4 = AudioSharerFragment.x0;
                if ((iIntValue & 3) == 2 && composer.r()) {
                    composer.v();
                } else {
                    ThemeKt.a(false, ComposableLambdaKt.b(composer, -1160645016, new b2(audioSharerFragment, z, i2, b)), composer, 384);
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                int i5 = AudioSharerFragment.x0;
                if ((iIntValue2 & 3) == 2 && composer.r()) {
                    composer.v();
                } else {
                    audioSharerFragment.u0(z, composer, 0);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ b2(AudioSharerFragment audioSharerFragment, boolean z, int i, byte b) {
        this.f = i;
        this.g = audioSharerFragment;
        this.h = z;
    }
}
