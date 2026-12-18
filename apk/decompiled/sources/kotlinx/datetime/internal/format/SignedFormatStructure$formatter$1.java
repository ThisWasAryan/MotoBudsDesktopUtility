package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class SignedFormatStructure$formatter$1 extends FunctionReferenceImpl implements Function1<Object, Boolean> {
    public final /* synthetic */ SignedFormatStructure n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignedFormatStructure$formatter$1(SignedFormatStructure signedFormatStructure) {
        super(1, Intrinsics.Kotlin.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        this.n = signedFormatStructure;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        boolean z = false;
        boolean z2 = false;
        for (FieldSign fieldSign : this.n.b) {
            if (Intrinsics.a(fieldSign.getA().a.get(obj), Boolean.TRUE)) {
                z2 = true;
            } else if (!fieldSign.b(obj)) {
                return Boolean.valueOf(z);
            }
        }
        z = z2;
        return Boolean.valueOf(z);
    }
}
