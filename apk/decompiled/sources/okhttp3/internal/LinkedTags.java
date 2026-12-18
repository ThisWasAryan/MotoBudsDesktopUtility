package okhttp3.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/LinkedTags;", "", "K", "Lokhttp3/internal/Tags;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class LinkedTags<K> extends Tags {
    @Override // okhttp3.internal.Tags
    public final Object a(ClassReference classReference) {
        if (classReference.equals(null)) {
            return JvmClassMappingKt.a(classReference).cast(null);
        }
        throw null;
    }

    public final String toString() {
        final int i = 0;
        List listV = CollectionsKt.V(SequencesKt.l(SequencesKt.f(this, new Function1() { // from class: okhttp3.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                LinkedTags linkedTags = (LinkedTags) obj;
                switch (i) {
                    case 0:
                        linkedTags.getClass();
                        return null;
                    default:
                        linkedTags.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) null);
                        sb.append('=');
                        sb.append((Object) null);
                        return sb.toString();
                }
            }
        })));
        final int i2 = 1;
        return CollectionsKt.D(listV, null, "{", "}", new Function1() { // from class: okhttp3.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                LinkedTags linkedTags = (LinkedTags) obj;
                switch (i2) {
                    case 0:
                        linkedTags.getClass();
                        return null;
                    default:
                        linkedTags.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) null);
                        sb.append('=');
                        sb.append((Object) null);
                        return sb.toString();
                }
            }
        }, 25);
    }
}
