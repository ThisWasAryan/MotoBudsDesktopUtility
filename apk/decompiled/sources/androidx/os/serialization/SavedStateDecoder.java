package androidx.os.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.serialization.serializers.CharSequenceArraySerializer;
import androidx.os.serialization.serializers.CharSequenceListSerializer;
import androidx.os.serialization.serializers.CharSequenceSerializer;
import androidx.os.serialization.serializers.DefaultJavaSerializableSerializer;
import androidx.os.serialization.serializers.DefaultParcelableSerializer;
import androidx.os.serialization.serializers.IBinderSerializer;
import androidx.os.serialization.serializers.ParcelableArraySerializer;
import androidx.os.serialization.serializers.ParcelableListSerializer;
import androidx.os.serialization.serializers.SparseParcelableArraySerializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/savedstate/serialization/SavedStateDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateDecoder extends AbstractDecoder {
    public String a;
    public int b;

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final byte A() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final short B() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final float C() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final double E() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getD() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (Intrinsics.a(this.a, "")) {
            return this;
        }
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean e() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final char g() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int h(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int l() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final String o() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final long p() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean s() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int v(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (Intrinsics.a(serialDescriptor.getB(), StructureKind.LIST.a) || Intrinsics.a(serialDescriptor.getB(), StructureKind.MAP.a)) {
            throw null;
        }
        int iF = serialDescriptor.getC();
        int i = this.b;
        if (i < iF && serialDescriptor.k(i)) {
            throw null;
        }
        int i2 = this.b;
        if (i2 >= iF) {
            return -1;
        }
        this.a = serialDescriptor.g(i2);
        int i3 = this.b;
        this.b = i3 + 1;
        return i3;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object z(DeserializationStrategy deserializationStrategy) {
        deserializationStrategy.getClass();
        SerialDescriptor descriptor = deserializationStrategy.getB();
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.a)) {
            CharSequenceSerializer charSequenceSerializer = CharSequenceSerializer.a;
            CharSequenceSerializer.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.b)) {
            DefaultParcelableSerializer.b.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.c)) {
            DefaultJavaSerializableSerializer.b.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.d)) {
            IBinderSerializer.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.i) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.j)) {
            CharSequenceArraySerializer.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.k) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.l)) {
            CharSequenceListSerializer.a.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.e)) {
            ParcelableArraySerializer.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.f)) {
            ParcelableArraySerializer.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.g) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.h)) {
            ParcelableListSerializer.a.a(this);
            throw null;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.m) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.n) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.o)) {
            SparseParcelableArraySerializer.a.a(this);
            throw null;
        }
        SerialDescriptor descriptor2 = deserializationStrategy.getB();
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.a) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.b) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.c) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.d) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.e) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.f) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.g) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.h) || Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.i)) {
            throw null;
        }
        return deserializationStrategy.deserialize(this);
    }
}
