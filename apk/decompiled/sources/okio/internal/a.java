package okio.internal;

import kotlin.jvm.functions.Function1;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ZipEntry zipEntry = (ZipEntry) obj;
        Path path = ResourceFileSystem.k;
        zipEntry.getClass();
        Path path2 = ResourceFileSystem.k;
        return Boolean.valueOf(ResourceFileSystem.Companion.a(zipEntry.a));
    }
}
