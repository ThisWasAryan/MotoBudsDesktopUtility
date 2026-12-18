package defpackage;

import java.util.Map;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class da implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((Integer) ((Map.Entry) obj).getKey()).intValue();
    }
}
