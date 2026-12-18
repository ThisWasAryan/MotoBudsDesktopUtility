package kotlinx.coroutines.slf4j;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ThreadContextElement;
import org.slf4j.MDC;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0002`\u00040\u00012\u00020\u0005:\u0001\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/slf4j/MDCContext;", "Lkotlinx/coroutines/ThreadContextElement;", "", "", "Lkotlinx/coroutines/slf4j/MDCContextMap;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Key", "kotlinx-coroutines-slf4j"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class MDCContext extends AbstractCoroutineContextElement implements ThreadContextElement<Map<String, ? extends String>> {
    public static final Key h = new Key();
    public final Map g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/slf4j/MDCContext$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/slf4j/MDCContext;", "kotlinx-coroutines-slf4j"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Key implements CoroutineContext.Key<MDCContext> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCContext() {
        super(h);
        if (MDC.a() == null) {
            j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            throw null;
        }
        Map mapB = MDC.a().b();
        this.g = mapB;
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final Object E1(CoroutineContext coroutineContext) {
        if (MDC.a() == null) {
            j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            return null;
        }
        Map mapB = MDC.a().b();
        Map map = this.g;
        if (map == null) {
            if (MDC.a() != null) {
                MDC.a().clear();
                return mapB;
            }
            j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            return null;
        }
        if (MDC.a() != null) {
            MDC.a().a(map);
            return mapB;
        }
        j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        return null;
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final void l1(Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            if (MDC.a() != null) {
                MDC.a().clear();
                return;
            } else {
                j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
                return;
            }
        }
        if (MDC.a() != null) {
            MDC.a().a(map);
        } else {
            j.m("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
    }
}
