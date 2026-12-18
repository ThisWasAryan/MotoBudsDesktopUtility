package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/Composer;", "", "Companion", "Landroidx/compose/runtime/ComposerImpl;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface Composer {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Composer$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final Composer$Companion$Empty$1 a = new Composer$Companion$Empty$1();
    }

    void A();

    void B(RecomposeScope recomposeScope);

    void C(Object obj);

    /* JADX INFO: renamed from: D */
    int getP();

    CompositionContext E();

    void F();

    void G();

    void H();

    boolean I(Object obj);

    void J(Function0 function0);

    void a();

    RecomposeScopeImpl b();

    default boolean c(boolean z) {
        return c(z);
    }

    void d();

    void e(int i);

    Object f();

    default boolean g(float f) {
        return g(f);
    }

    default boolean h(int i) {
        return h(i);
    }

    default boolean i(long j) {
        return i(j);
    }

    /* JADX INFO: renamed from: j */
    SlotTable getC();

    default boolean k(Object obj) {
        return I(obj);
    }

    /* JADX INFO: renamed from: l */
    boolean getO();

    void m(Object obj);

    void n(boolean z);

    ComposerImpl o(int i);

    void p(int i, Object obj);

    void q();

    boolean r();

    Applier s();

    void t(Function0 function0);

    void u(Object obj, Function2 function2);

    void v();

    Object w(CompositionLocal compositionLocal);

    void x(Object obj);

    CoroutineContext y();

    PersistentCompositionLocalMap z();
}
