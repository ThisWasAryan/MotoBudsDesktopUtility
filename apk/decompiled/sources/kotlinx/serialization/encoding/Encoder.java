package kotlinx.serialization.encoding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lkotlinx/serialization/encoding/Encoder;", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface Encoder {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    void C(long j);

    void F(String str);

    SerializersModule a();

    CompositeEncoder c(SerialDescriptor serialDescriptor);

    default void e(SerializationStrategy serializationStrategy, Object obj) {
        serializationStrategy.getClass();
        serializationStrategy.serialize(this, obj);
    }

    void f();

    void g(double d);

    void h(short s);

    void j(byte b);

    void k(boolean z);

    void o(float f);

    void p(char c);

    void v(SerialDescriptor serialDescriptor, int i);

    void w(int i);

    Encoder x(SerialDescriptor serialDescriptor);

    default CompositeEncoder z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return c(serialDescriptor);
    }

    default void r() {
    }
}
