package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/serialization/internal/TaggedEncoder;", "", "Tag", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@InternalSerializationApi
@SourceDebugExtension
public abstract class TaggedEncoder<Tag> implements Encoder, CompositeEncoder {
    public final ArrayList a = new ArrayList();

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void A(SerialDescriptor serialDescriptor, int i, short s) {
        serialDescriptor.getClass();
        Q(U(serialDescriptor, i), s);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void B(SerialDescriptor serialDescriptor, int i, double d) {
        serialDescriptor.getClass();
        J(U(serialDescriptor, i), d);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void C(long j) {
        O(j, V());
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void D(SerialDescriptor serialDescriptor, int i, long j) {
        serialDescriptor.getClass();
        O(j, U(serialDescriptor, i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void F(String str) {
        str.getClass();
        R(V(), str);
    }

    public void G(Object obj, boolean z) {
        S(obj, Boolean.valueOf(z));
    }

    public void H(Object obj, byte b) {
        S(obj, Byte.valueOf(b));
    }

    public void I(Object obj, char c) {
        S(obj, Character.valueOf(c));
    }

    public void J(Object obj, double d) {
        S(obj, Double.valueOf(d));
    }

    public void K(Object obj, SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        S(obj, Integer.valueOf(i));
    }

    public void L(Object obj, float f) {
        S(obj, Float.valueOf(f));
    }

    public Encoder M(Object obj, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.a.add(obj);
        return this;
    }

    public void N(int i, Object obj) {
        S(obj, Integer.valueOf(i));
    }

    public void O(long j, Object obj) {
        S(obj, Long.valueOf(j));
    }

    public void P(Object obj) {
        throw new SerializationException("null is not supported");
    }

    public void Q(Object obj, short s) {
        S(obj, Short.valueOf(s));
    }

    public void R(Object obj, String str) {
        str.getClass();
        S(obj, str);
    }

    public void S(Object obj, Object obj2) {
        obj2.getClass();
        throw new SerializationException("Non-serializable " + Reflection.a(obj2.getClass()) + " is not supported by " + Reflection.a(getClass()) + " encoder");
    }

    public void T(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    public abstract String U(SerialDescriptor serialDescriptor, int i);

    public final Object V() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        return arrayList.remove(CollectionsKt.A(arrayList));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public SerializersModule getE() {
        return SerializersModuleKt.a;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (!this.a.isEmpty()) {
            V();
        }
        T(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public CompositeEncoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void f() {
        P(V());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void g(double d) {
        J(V(), d);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void h(short s) {
        Q(V(), s);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void i(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i, char c) {
        primitiveArrayDescriptor.getClass();
        I(U(primitiveArrayDescriptor, i), c);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void j(byte b) {
        H(V(), b);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void k(boolean z) {
        G(V(), z);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public void l(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj) {
        serialDescriptor.getClass();
        serializationStrategy.getClass();
        this.a.add(U(serialDescriptor, i));
        if (serializationStrategy.getB().c()) {
            e(serializationStrategy, obj);
        } else if (obj == null) {
            f();
        } else {
            r();
            e(serializationStrategy, obj);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void m(SerialDescriptor serialDescriptor, int i, float f) {
        serialDescriptor.getClass();
        L(U(serialDescriptor, i), f);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void n(int i, int i2, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        N(i2, U(serialDescriptor, i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void o(float f) {
        L(V(), f);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void p(char c) {
        I(V(), c);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void q(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i, byte b) {
        primitiveArrayDescriptor.getClass();
        H(U(primitiveArrayDescriptor, i), b);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void r() {
        CollectionsKt.E(this.a);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void s(SerialDescriptor serialDescriptor, int i, boolean z) {
        serialDescriptor.getClass();
        G(U(serialDescriptor, i), z);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void t(SerialDescriptor serialDescriptor, int i, String str) {
        serialDescriptor.getClass();
        str.getClass();
        R(U(serialDescriptor, i), str);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final Encoder u(PrimitiveArrayDescriptor primitiveArrayDescriptor, int i) {
        primitiveArrayDescriptor.getClass();
        return M(U(primitiveArrayDescriptor, i), primitiveArrayDescriptor.j(i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void v(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        K(V(), serialDescriptor, i);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void w(int i) {
        N(i, V());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder x(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return M(V(), serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void y(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj) {
        serialDescriptor.getClass();
        serializationStrategy.getClass();
        this.a.add(U(serialDescriptor, i));
        e(serializationStrategy, obj);
    }
}
