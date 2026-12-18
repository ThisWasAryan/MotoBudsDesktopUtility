package androidx.compose.runtime.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposableLambdaKt {
    public static final int a(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final ComposableLambdaImpl b(Composer composer, int i, Function function) {
        ComposableLambdaImpl composableLambdaImpl;
        composer.e(Integer.rotateLeft(i, 1));
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            composableLambdaImpl = new ComposableLambdaImpl(i, function, true);
            composer.C(composableLambdaImpl);
        } else {
            objF.getClass();
            composableLambdaImpl = (ComposableLambdaImpl) objF;
            if (!Intrinsics.a(composableLambdaImpl.h, function)) {
                boolean z = composableLambdaImpl.h == null;
                composableLambdaImpl.h = function;
                if (!z && composableLambdaImpl.g) {
                    RecomposeScope recomposeScope = composableLambdaImpl.i;
                    if (recomposeScope != null) {
                        recomposeScope.invalidate();
                        composableLambdaImpl.i = null;
                    }
                    ArrayList arrayList = composableLambdaImpl.j;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((RecomposeScope) arrayList.get(i2)).invalidate();
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        composer.G();
        return composableLambdaImpl;
    }

    public static final boolean c(RecomposeScope recomposeScope, RecomposeScope recomposeScope2) {
        if (recomposeScope == null) {
            return true;
        }
        if (!(recomposeScope instanceof RecomposeScopeImpl) || !(recomposeScope2 instanceof RecomposeScopeImpl)) {
            return false;
        }
        RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) recomposeScope;
        return !recomposeScopeImpl.a() || recomposeScope == recomposeScope2 || Intrinsics.a(recomposeScopeImpl.c, ((RecomposeScopeImpl) recomposeScope2).c);
    }
}
