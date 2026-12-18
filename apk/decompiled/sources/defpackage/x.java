package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ MutableState g;

    public /* synthetic */ x(MutableState mutableState, int i) {
        this.f = i;
        this.g = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        MutableState mutableState = this.g;
        switch (i) {
            case 0:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 1:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                mutableState.setValue(Boolean.TRUE);
                break;
        }
        return unit;
    }
}
