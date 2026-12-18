package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.StringValuesBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UrlDecodedParametersBuilderKt {
    public static final Parameters a(StringValuesBuilder stringValuesBuilder) {
        stringValuesBuilder.getClass();
        ParametersBuilderImpl parametersBuilderImpl = new ParametersBuilderImpl();
        for (String str : stringValuesBuilder.names()) {
            List listB = stringValuesBuilder.b(str);
            if (listB == null) {
                listB = EmptyList.f;
            }
            String strD = CodecsKt.d(str, 0, 0, 15);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.d((String) it.next(), 0, 0, 11));
            }
            parametersBuilderImpl.c(strD, arrayList);
        }
        Map map = parametersBuilderImpl.a;
        map.getClass();
        return new ParametersImpl(true, map);
    }
}
