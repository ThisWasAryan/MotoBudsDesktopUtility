package io.ktor.http;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
@SourceDebugExtension
public final class CookieUtilsKt$tryParseDayOfMonth$2 implements Function1<Character, Boolean> {
    public static final CookieUtilsKt$tryParseDayOfMonth$2 f = new CookieUtilsKt$tryParseDayOfMonth$2();

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        char cCharValue = ((Character) obj).charValue();
        boolean z = false;
        if (cCharValue >= 0 && cCharValue < 256) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
