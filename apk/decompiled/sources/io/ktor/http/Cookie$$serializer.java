package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.GMTDate$$serializer;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"io/ktor/http/Cookie.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lio/ktor/http/Cookie;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class Cookie$$serializer implements GeneratedSerializer<Cookie> {
    public static final Cookie$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Cookie$$serializer cookie$$serializer = new Cookie$$serializer();
        a = cookie$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.ktor.http.Cookie", cookie$$serializer, 10);
        pluginGeneratedSerialDescriptor.l("name", false);
        pluginGeneratedSerialDescriptor.l("value", false);
        pluginGeneratedSerialDescriptor.l("encoding", true);
        pluginGeneratedSerialDescriptor.l("maxAge", true);
        pluginGeneratedSerialDescriptor.l("expires", true);
        pluginGeneratedSerialDescriptor.l("domain", true);
        pluginGeneratedSerialDescriptor.l("path", true);
        pluginGeneratedSerialDescriptor.l("secure", true);
        pluginGeneratedSerialDescriptor.l("httpOnly", true);
        pluginGeneratedSerialDescriptor.l("extensions", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = Cookie.p;
        StringSerializer stringSerializer = StringSerializer.a;
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, lazyArr[2].getValue(), BuiltinSerializersKt.a(IntSerializer.a), BuiltinSerializersKt.a(GMTDate$$serializer.a), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), booleanSerializer, booleanSerializer, lazyArr[9].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = Cookie.p;
        Object obj = null;
        boolean z = true;
        Map map = null;
        String strR = null;
        String strR2 = null;
        CookieEncoding cookieEncoding = null;
        Integer num = null;
        GMTDate gMTDate = null;
        String str = null;
        String str2 = null;
        int i = 0;
        boolean zQ = false;
        boolean zQ2 = false;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strR2 = compositeDecoderC.r(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    cookieEncoding = (CookieEncoding) compositeDecoderC.n(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), cookieEncoding);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) compositeDecoderC.t(serialDescriptor, 3, IntSerializer.a, num);
                    i |= 8;
                    break;
                case 4:
                    gMTDate = (GMTDate) compositeDecoderC.t(serialDescriptor, 4, GMTDate$$serializer.a, gMTDate);
                    i |= 16;
                    break;
                case 5:
                    str = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 6, StringSerializer.a, str2);
                    i |= 64;
                    break;
                case 7:
                    zQ = compositeDecoderC.q(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    map = (Map) compositeDecoderC.n(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), map);
                    i |= 512;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new Cookie(i, strR, strR2, cookieEncoding, num, gMTDate, str, str2, zQ, zQ2, map);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Cookie cookie = (Cookie) obj;
        cookie.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = Cookie.p;
        String str = cookie.f;
        Map map = cookie.o;
        boolean z = cookie.n;
        boolean z2 = cookie.m;
        String str2 = cookie.l;
        String str3 = cookie.k;
        GMTDate gMTDate = cookie.j;
        Integer num = cookie.i;
        CookieEncoding cookieEncoding = cookie.h;
        compositeEncoderC.t(serialDescriptor, 0, str);
        compositeEncoderC.t(serialDescriptor, 1, cookie.g);
        if (compositeEncoderC.E(serialDescriptor) || cookieEncoding != CookieEncoding.g) {
            compositeEncoderC.y(serialDescriptor, 2, (SerializationStrategy) lazyArr[2].getValue(), cookieEncoding);
        }
        if (compositeEncoderC.E(serialDescriptor) || num != null) {
            compositeEncoderC.l(serialDescriptor, 3, IntSerializer.a, num);
        }
        if (compositeEncoderC.E(serialDescriptor) || gMTDate != null) {
            compositeEncoderC.l(serialDescriptor, 4, GMTDate$$serializer.a, gMTDate);
        }
        if (compositeEncoderC.E(serialDescriptor) || str3 != null) {
            compositeEncoderC.l(serialDescriptor, 5, StringSerializer.a, str3);
        }
        if (compositeEncoderC.E(serialDescriptor) || str2 != null) {
            compositeEncoderC.l(serialDescriptor, 6, StringSerializer.a, str2);
        }
        if (compositeEncoderC.E(serialDescriptor) || z2) {
            compositeEncoderC.s(serialDescriptor, 7, z2);
        }
        if (compositeEncoderC.E(serialDescriptor) || z) {
            compositeEncoderC.s(serialDescriptor, 8, z);
        }
        if (compositeEncoderC.E(serialDescriptor) || !Intrinsics.a(map, EmptyMap.f)) {
            compositeEncoderC.y(serialDescriptor, 9, (SerializationStrategy) lazyArr[9].getValue(), map);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
