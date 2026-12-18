package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lio/ktor/util/StringValues;", "", "Companion", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface StringValues {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValues$Companion;", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ int a = 0;

        static {
            new StringValuesImpl(false, EmptyMap.f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    static {
        int i = Companion.a;
    }

    /* JADX INFO: renamed from: a */
    boolean getC();

    List b(String str);

    default String c(String str) {
        str.getClass();
        List listB = b(str);
        if (listB != null) {
            return (String) kotlin.collections.CollectionsKt.y(listB);
        }
        return null;
    }

    default boolean contains(String str) {
        return b(str) != null;
    }

    default void d(Function2 function2) {
        for (Map.Entry entry : e()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    Set e();

    boolean isEmpty();

    Set names();
}
