package androidx.navigation.serialization;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/serialization/RouteEncoder;", "", "T", "Lkotlinx/serialization/encoding/AbstractEncoder;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class RouteEncoder<T> extends AbstractEncoder {
    public int a;

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    public final void G(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        this.a = i;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    public final void H(Object obj) {
        obj.getClass();
        I(obj);
    }

    public final void I(Object obj) {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getE() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(SerializationStrategy serializationStrategy, Object obj) {
        serializationStrategy.getClass();
        I(obj);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void f() {
        I(null);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final Encoder x(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (RouteSerializerKt.a(serialDescriptor)) {
            this.a = 0;
        }
        return this;
    }
}
