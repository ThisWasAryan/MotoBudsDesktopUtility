package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/AttributesJvmBase;", "Lio/ktor/util/Attributes;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
abstract class AttributesJvmBase implements Attributes {
    @Override // io.ktor.util.Attributes
    public final List a() {
        return kotlin.collections.CollectionsKt.k0(h().keySet());
    }

    @Override // io.ktor.util.Attributes
    public final void b(AttributeKey attributeKey) {
        attributeKey.getClass();
        h().remove(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final boolean c(AttributeKey attributeKey) {
        attributeKey.getClass();
        return h().containsKey(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final Object e(AttributeKey attributeKey) {
        attributeKey.getClass();
        return h().get(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final void g(AttributeKey attributeKey, Object obj) {
        attributeKey.getClass();
        obj.getClass();
        h().put(attributeKey, obj);
    }

    public abstract Map h();
}
