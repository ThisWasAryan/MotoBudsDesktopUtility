package androidx.os.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.serialization.serializers.CharSequenceSerializer;
import androidx.os.serialization.serializers.DefaultParcelableSerializer;
import androidx.os.serialization.serializers.SparseArraySerializer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.ArrayClassDesc;
import kotlinx.serialization.internal.ArrayListClassDesc;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateCodecUtils_androidKt {
    public static final SerialDescriptor a = new PolymorphicSerializer(Reflection.a(CharSequence.class)).getB();
    public static final SerialDescriptor b = new PolymorphicSerializer(Reflection.a(Parcelable.class)).getB();
    public static final SerialDescriptor c = new PolymorphicSerializer(Reflection.a(Serializable.class)).getB();
    public static final SerialDescriptor d = new PolymorphicSerializer(Reflection.a(IBinder.class)).getB();
    public static final ArrayClassDesc e;
    public static final ArrayClassDesc f;
    public static final ArrayListClassDesc g;
    public static final ArrayListClassDesc h;
    public static final ArrayClassDesc i;
    public static final ArrayClassDesc j;
    public static final ArrayListClassDesc k;
    public static final ArrayListClassDesc l;
    public static final SerialDescriptor m;
    public static final SerialDescriptor n;
    public static final SerialDescriptor o;

    static {
        DefaultParcelableSerializer defaultParcelableSerializer = DefaultParcelableSerializer.b;
        ClassReference classReferenceA = Reflection.a(Parcelable.class);
        defaultParcelableSerializer.getClass();
        e = new ReferenceArraySerializer(classReferenceA, defaultParcelableSerializer).c;
        f = new ReferenceArraySerializer(Reflection.a(Parcelable.class), new PolymorphicSerializer(Reflection.a(Parcelable.class))).c;
        g = new ArrayListSerializer(defaultParcelableSerializer).b;
        h = new ArrayListSerializer(new PolymorphicSerializer(Reflection.a(Parcelable.class))).b;
        CharSequenceSerializer charSequenceSerializer = CharSequenceSerializer.a;
        i = new ReferenceArraySerializer(Reflection.a(CharSequence.class), charSequenceSerializer).c;
        j = new ReferenceArraySerializer(Reflection.a(CharSequence.class), new PolymorphicSerializer(Reflection.a(CharSequence.class))).c;
        k = new ArrayListSerializer(charSequenceSerializer).b;
        l = new ArrayListSerializer(new PolymorphicSerializer(Reflection.a(CharSequence.class))).b;
        m = new SparseArraySerializer(defaultParcelableSerializer).b;
        n = new SparseArraySerializer(new PolymorphicSerializer(Reflection.a(Parcelable.class))).b;
        o = new SparseArraySerializer(BuiltinSerializersKt.a(new PolymorphicSerializer(Reflection.a(Parcelable.class)))).b;
    }
}
