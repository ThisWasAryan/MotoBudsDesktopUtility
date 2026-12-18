package kotlin.collections;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
class MapsKt__MapsKt extends MapsKt__MapsJVMKt {
    public static final void a(HashMap map, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            map.put(pair.f, pair.g);
        }
    }
}
