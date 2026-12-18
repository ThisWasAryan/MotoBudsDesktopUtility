package androidx.os.serialization.serializers;

import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SparseArraySerializer.SparseArraySurrogate.Companion companion = SparseArraySerializer.SparseArraySurrogate.INSTANCE;
        return new ArrayListSerializer(IntSerializer.a);
    }
}
