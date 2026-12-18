package kotlinx.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.xb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.CachingKt;
import kotlinx.serialization.internal.ParametrizedSerializerCache;
import kotlinx.serialization.internal.SerializerCache;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SerializersCacheKt {
    public static final SerializerCache a = CachingKt.a(new xb(10));
    public static final SerializerCache b = CachingKt.a(new xb(11));
    public static final ParametrizedSerializerCache c = CachingKt.b(new f1(18));
    public static final ParametrizedSerializerCache d = CachingKt.b(new f1(19));
}
