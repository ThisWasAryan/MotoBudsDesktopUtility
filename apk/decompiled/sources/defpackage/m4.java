package defpackage;

import coil3.decode.Decoder;
import coil3.util.UtilsKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m4 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Decoder.Factory g;

    public /* synthetic */ m4(Decoder.Factory factory, int i) {
        this.f = i;
        this.g = factory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Decoder.Factory factory = this.g;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            default:
                Function1 function1 = UtilsKt.a;
                break;
        }
        return CollectionsKt.G(factory);
    }
}
