package androidx.window.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ValidSpecification;", "", "T", "Landroidx/window/core/SpecificationComputer;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class ValidSpecification<T> extends SpecificationComputer<T> {
    public final Object a;
    public final String b;
    public final VerificationMode c;
    public final Logger d;

    public ValidSpecification(Object obj, String str, VerificationMode verificationMode, Logger logger) {
        obj.getClass();
        this.a = obj;
        this.b = str;
        this.c = verificationMode;
        this.d = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getA() {
        return this.a;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer b(String str, Function1 function1) {
        if (((Boolean) function1.i(this.a)).booleanValue()) {
            return this;
        }
        return new FailedSpecification(this.a, this.b, str, this.d, this.c);
    }
}
