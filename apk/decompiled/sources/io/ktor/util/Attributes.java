package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lio/ktor/util/Attributes;", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface Attributes {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    List a();

    void b(AttributeKey attributeKey);

    boolean c(AttributeKey attributeKey);

    default Object d(AttributeKey attributeKey) {
        attributeKey.getClass();
        Object objE = e(attributeKey);
        if (objE != null) {
            return objE;
        }
        j.k(attributeKey, "No instance for key ");
        return null;
    }

    Object e(AttributeKey attributeKey);

    Object f(AttributeKey attributeKey, Function0 function0);

    void g(AttributeKey attributeKey, Object obj);
}
