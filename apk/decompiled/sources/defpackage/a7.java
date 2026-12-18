package defpackage;

import com.motorola.motobuds.layouts.GeqView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a7 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ GeqView g;

    public /* synthetic */ a7(GeqView geqView, int i) {
        this.f = i;
        this.g = geqView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        GeqView geqView = this.g;
        switch (i) {
            case 0:
                int i2 = GeqView.N;
                geqView.s();
                break;
            default:
                int i3 = GeqView.N;
                geqView.s();
                break;
        }
        return unit;
    }
}
