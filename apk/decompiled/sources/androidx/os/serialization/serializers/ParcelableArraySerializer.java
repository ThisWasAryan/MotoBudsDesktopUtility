package androidx.os.serialization.serializers;

import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.serialization.SavedStateDecoder;
import androidx.os.serialization.SavedStateEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Landroidx/savedstate/serialization/serializers/ParcelableArraySerializer;", "Lkotlinx/serialization/KSerializer;", "", "Landroid/os/Parcelable;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParcelableArraySerializer implements KSerializer<Parcelable[]> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.c("kotlin.Array<android.os.Parcelable>", new SerialDescriptor[0]);

    public static Parcelable[] a(Decoder decoder) {
        if (decoder instanceof SavedStateDecoder) {
            throw null;
        }
        throw new IllegalArgumentException(BuiltInSerializerKt.a(a.a, decoder).toString());
    }

    public static void b(Encoder encoder, Parcelable[] parcelableArr) {
        parcelableArr.getClass();
        if (!(encoder instanceof SavedStateEncoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.b(a.a, encoder).toString());
        }
        ((SavedStateEncoder) encoder).a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        a(decoder);
        throw null;
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return a;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        b(encoder, (Parcelable[]) obj);
    }
}
