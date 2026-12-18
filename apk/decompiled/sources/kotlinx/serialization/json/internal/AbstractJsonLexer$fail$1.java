package kotlinx.serialization.json.internal;

import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
@SourceDebugExtension
public final class AbstractJsonLexer$fail$1 implements Function2<String, String, String> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(str);
        sb.append(", but had '");
        return l.p(sb, str2, "' instead");
    }
}
