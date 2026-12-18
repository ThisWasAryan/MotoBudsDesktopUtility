package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class NamedUnsignedIntFieldFormatDirective$formatter$1 extends FunctionReferenceImpl implements Function1<Object, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective = (NamedUnsignedIntFieldFormatDirective) this.g;
        UnsignedFieldSpec unsignedFieldSpec = namedUnsignedIntFieldFormatDirective.a;
        int iIntValue = ((Number) unsignedFieldSpec.a.b(obj)).intValue();
        String str = (String) CollectionsKt.B(iIntValue - unsignedFieldSpec.b, namedUnsignedIntFieldFormatDirective.b);
        return str == null ? l.p(e3.p("The value ", iIntValue, " of "), unsignedFieldSpec.d, " does not have a corresponding string representation") : str;
    }
}
