package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.StringValuesImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/UrlDecodedParametersBuilder;", "Lio/ktor/http/ParametersBuilder;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UrlDecodedParametersBuilder implements ParametersBuilder {
    public final ParametersBuilder a;
    public final boolean b;

    public UrlDecodedParametersBuilder(ParametersBuilder parametersBuilder) {
        parametersBuilder.getClass();
        this.a = parametersBuilder;
        this.b = parametersBuilder.getB();
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final List b(String str) {
        str.getClass();
        List listB = this.a.b(CodecsKt.e(str, false));
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.d((String) it.next(), 0, 0, 11));
        }
        return arrayList;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void c(String str, List list) {
        str.getClass();
        list.getClass();
        String strE = CodecsKt.e(str, false);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(CodecsKt.e(str2, true));
        }
        this.a.c(strE, arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void clear() {
        this.a.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean contains(String str) {
        str.getClass();
        return this.a.contains(CodecsKt.e(str, false));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.d(CodecsKt.e(str, false), CodecsKt.e(str2, true));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set e() {
        return ((StringValuesImpl) UrlDecodedParametersBuilderKt.a(this.a)).e();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set names() {
        Set setNames = this.a.names();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(setNames, 10));
        Iterator it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.d((String) it.next(), 0, 0, 15));
        }
        return CollectionsKt.o0(arrayList);
    }
}
