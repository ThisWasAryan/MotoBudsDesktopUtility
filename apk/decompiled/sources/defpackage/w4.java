package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.motorola.motobuds.ui.theme.ThemeKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CopyableThreadContextElement;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w4 implements Function2 {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ w4(Ref.ObjectRef objectRef, boolean z) {
        this.h = objectRef;
        this.g = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f;
        Object obj3 = this.h;
        boolean z = this.g;
        switch (i) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj3;
                CoroutineContext coroutineContext = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                if (!(element instanceof CopyableThreadContextElement)) {
                    return coroutineContext.G(element);
                }
                if (((CoroutineContext) objectRef.f).F(element.getF()) == null) {
                    return coroutineContext.G(z ? ((CopyableThreadContextElement) element).Q0() : (CopyableThreadContextElement) element);
                }
                objectRef.f = ((CoroutineContext) objectRef.f).l0(element.getF());
                return coroutineContext.G(((CopyableThreadContextElement) element).C1());
            default:
                ((Integer) obj2).getClass();
                ThemeKt.a(z, (ComposableLambdaImpl) obj3, (Composer) obj, RecomposeScopeImplKt.a(385));
                return Unit.a;
        }
    }

    public /* synthetic */ w4(boolean z, ComposableLambdaImpl composableLambdaImpl, int i) {
        this.g = z;
        this.h = composableLambdaImpl;
    }
}
