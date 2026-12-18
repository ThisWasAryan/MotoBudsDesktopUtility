package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.charset.Charset;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpPlainTextKt$HttpPlainText$lambda$0$$inlined$sortedBy$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Charset charset = (Charset) obj;
        charset.getClass();
        String strName = charset.name();
        strName.getClass();
        Charset charset2 = (Charset) obj2;
        charset2.getClass();
        String strName2 = charset2.name();
        strName2.getClass();
        return ComparisonsKt.a(strName, strName2);
    }
}
