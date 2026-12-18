package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.Instant;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PrimitivesKt {
    public static final MapBuilder a;

    static {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(Reflection.a(String.class), StringSerializer.a);
        mapBuilder.put(Reflection.a(Character.TYPE), CharSerializer.a);
        mapBuilder.put(Reflection.a(char[].class), CharArraySerializer.c);
        mapBuilder.put(Reflection.a(Double.TYPE), DoubleSerializer.a);
        mapBuilder.put(Reflection.a(double[].class), DoubleArraySerializer.c);
        mapBuilder.put(Reflection.a(Float.TYPE), FloatSerializer.a);
        mapBuilder.put(Reflection.a(float[].class), FloatArraySerializer.c);
        mapBuilder.put(Reflection.a(Long.TYPE), LongSerializer.a);
        mapBuilder.put(Reflection.a(long[].class), LongArraySerializer.c);
        mapBuilder.put(Reflection.a(ULong.class), ULongSerializer.a);
        mapBuilder.put(Reflection.a(Integer.TYPE), IntSerializer.a);
        mapBuilder.put(Reflection.a(int[].class), IntArraySerializer.c);
        mapBuilder.put(Reflection.a(UInt.class), UIntSerializer.a);
        mapBuilder.put(Reflection.a(Short.TYPE), ShortSerializer.a);
        mapBuilder.put(Reflection.a(short[].class), ShortArraySerializer.c);
        mapBuilder.put(Reflection.a(UShort.class), UShortSerializer.a);
        mapBuilder.put(Reflection.a(Byte.TYPE), ByteSerializer.a);
        mapBuilder.put(Reflection.a(byte[].class), ByteArraySerializer.c);
        mapBuilder.put(Reflection.a(UByte.class), UByteSerializer.a);
        mapBuilder.put(Reflection.a(Boolean.TYPE), BooleanSerializer.a);
        mapBuilder.put(Reflection.a(boolean[].class), BooleanArraySerializer.c);
        mapBuilder.put(Reflection.a(Unit.class), UnitSerializer.b);
        mapBuilder.put(Reflection.a(Void.class), NothingSerializer.a);
        try {
            ClassReference classReferenceA = Reflection.a(Duration.class);
            Duration.Companion companion = Duration.g;
            mapBuilder.put(classReferenceA, DurationSerializer.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapBuilder.put(Reflection.a(ULongArray.class), ULongArraySerializer.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapBuilder.put(Reflection.a(UIntArray.class), UIntArraySerializer.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapBuilder.put(Reflection.a(UShortArray.class), UShortArraySerializer.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapBuilder.put(Reflection.a(UByteArray.class), UByteArraySerializer.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapBuilder.put(Reflection.a(Uuid.class), UuidSerializer.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            ClassReference classReferenceA2 = Reflection.a(Instant.class);
            Instant instant = Instant.h;
            mapBuilder.put(classReferenceA2, InstantSerializer.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        a = mapBuilder.b();
    }
}
