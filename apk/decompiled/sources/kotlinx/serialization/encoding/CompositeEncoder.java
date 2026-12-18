package kotlinx.serialization.encoding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.PrimitiveArrayDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lkotlinx/serialization/encoding/CompositeEncoder;", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface CompositeEncoder {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    void A(SerialDescriptor serialDescriptor, int i, short s);

    void B(SerialDescriptor serialDescriptor, int i, double d);

    void D(SerialDescriptor serialDescriptor, int i, long j);

    default boolean E(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return true;
    }

    void b(SerialDescriptor serialDescriptor);

    void i(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i, char c);

    void l(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj);

    void m(SerialDescriptor serialDescriptor, int i, float f);

    void n(int i, int i2, SerialDescriptor serialDescriptor);

    void q(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i, byte b);

    void s(SerialDescriptor serialDescriptor, int i, boolean z);

    void t(SerialDescriptor serialDescriptor, int i, String str);

    Encoder u(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i);

    void y(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj);
}
