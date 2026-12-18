package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesSingleImpl;", "Lio/ktor/util/StringValues;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class StringValuesSingleImpl implements StringValues {
    @Override // io.ktor.util.StringValues
    public final boolean a() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    public final List b(String str) {
        str.getClass();
        return null;
    }

    @Override // io.ktor.util.StringValues
    public final String c(String str) {
        str.getClass();
        if (!str.equals(null)) {
            return null;
        }
        kotlin.collections.CollectionsKt.y(null);
        throw null;
    }

    @Override // io.ktor.util.StringValues
    public final boolean contains(String str) {
        return str.equals(null);
    }

    @Override // io.ktor.util.StringValues
    public final void d(Function2 function2) {
        function2.invoke(null, null);
    }

    @Override // io.ktor.util.StringValues
    public final Set e() {
        return SetsKt.d(new StringValuesSingleImpl$entries$1());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (stringValues.a()) {
            return false;
        }
        return e().equals(stringValues.e());
    }

    public final int hashCode() {
        Set setE = e();
        return setE.hashCode() + (Boolean.hashCode(false) * 961);
    }

    @Override // io.ktor.util.StringValues
    public final boolean isEmpty() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        return SetsKt.d(null);
    }

    public String toString() {
        return "StringValues(case=true) " + e();
    }
}
