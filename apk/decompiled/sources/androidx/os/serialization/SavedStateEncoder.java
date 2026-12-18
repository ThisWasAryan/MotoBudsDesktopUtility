package androidx.os.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.os.SavedStateWriter;
import androidx.os.SavedStateWriterKt;
import androidx.os.serialization.serializers.CharSequenceArraySerializer;
import androidx.os.serialization.serializers.CharSequenceListSerializer;
import androidx.os.serialization.serializers.CharSequenceSerializer;
import androidx.os.serialization.serializers.DefaultJavaSerializableSerializer;
import androidx.os.serialization.serializers.DefaultParcelableSerializer;
import androidx.os.serialization.serializers.IBinderSerializer;
import androidx.os.serialization.serializers.ParcelableArraySerializer;
import androidx.os.serialization.serializers.ParcelableListSerializer;
import androidx.os.serialization.serializers.SparseParcelableArraySerializer;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/savedstate/serialization/SavedStateEncoder;", "Lkotlinx/serialization/encoding/AbstractEncoder;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateEncoder extends AbstractEncoder {
    public String a;

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void C(long j) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final boolean E(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void F(String str) {
        str.getClass();
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    public final void G(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        this.a = serialDescriptor.g(i);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getA() {
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (Intrinsics.a(this.a, "")) {
            throw null;
        }
        SavedStateWriter.b(null, this.a, BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0)));
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(SerializationStrategy serializationStrategy, Object obj) {
        serializationStrategy.getClass();
        SerialDescriptor descriptor = serializationStrategy.getB();
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.a)) {
            CharSequenceSerializer charSequenceSerializer = CharSequenceSerializer.a;
            obj.getClass();
            CharSequenceSerializer.b(this, (CharSequence) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.b)) {
            DefaultParcelableSerializer defaultParcelableSerializer = DefaultParcelableSerializer.b;
            obj.getClass();
            defaultParcelableSerializer.serialize(this, (Parcelable) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.c)) {
            DefaultJavaSerializableSerializer defaultJavaSerializableSerializer = DefaultJavaSerializableSerializer.b;
            obj.getClass();
            defaultJavaSerializableSerializer.serialize(this, (Serializable) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.d)) {
            SerialDescriptorImpl serialDescriptorImpl = IBinderSerializer.a;
            obj.getClass();
            IBinderSerializer.b(this, (IBinder) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.i) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.j)) {
            SerialDescriptorImpl serialDescriptorImpl2 = CharSequenceArraySerializer.a;
            obj.getClass();
            CharSequenceArraySerializer.b(this, (CharSequence[]) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.k) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.l)) {
            CharSequenceListSerializer charSequenceListSerializer = CharSequenceListSerializer.a;
            obj.getClass();
            charSequenceListSerializer.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.e) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.f)) {
            SerialDescriptorImpl serialDescriptorImpl3 = ParcelableArraySerializer.a;
            obj.getClass();
            ParcelableArraySerializer.b(this, (Parcelable[]) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.g) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.h)) {
            ParcelableListSerializer parcelableListSerializer = ParcelableListSerializer.a;
            obj.getClass();
            parcelableListSerializer.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.m) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.n) || Intrinsics.a(descriptor, SavedStateCodecUtils_androidKt.o)) {
            SparseParcelableArraySerializer sparseParcelableArraySerializer = SparseParcelableArraySerializer.a;
            obj.getClass();
            sparseParcelableArraySerializer.serialize(this, (SparseArray) obj);
            return;
        }
        SerialDescriptor descriptor2 = serializationStrategy.getB();
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.a)) {
            obj.getClass();
            this.a.getClass();
            SavedStateWriterKt.a((List) obj);
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.b)) {
            obj.getClass();
            SavedStateWriter.c(null, this.a, (List) obj);
            return;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.c)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.d)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.e)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.f)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.g)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.h)) {
            obj.getClass();
            this.a.getClass();
            throw null;
        }
        if (!Intrinsics.a(descriptor2, SavedStateCodecUtilsKt.i)) {
            serializationStrategy.serialize(this, obj);
            return;
        }
        obj.getClass();
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void f() {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void g(double d) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void h(short s) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void j(byte b) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void k(boolean z) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void o(float f) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void p(char c) {
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void v(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        this.a.getClass();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void w(int i) {
        this.a.getClass();
        throw null;
    }
}
