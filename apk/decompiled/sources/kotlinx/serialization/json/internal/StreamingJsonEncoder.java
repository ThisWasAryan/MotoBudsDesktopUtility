package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/encoding/AbstractEncoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StreamingJsonEncoder extends AbstractEncoder implements JsonEncoder {
    public final Composer a;
    public final Json b;
    public final WriteMode c;
    public final JsonEncoder[] d;
    public final SerializersModule e;
    public final JsonConfiguration f;
    public boolean g;
    public String h;
    public String i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                WriteMode writeMode = WriteMode.OBJ;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                WriteMode writeMode2 = WriteMode.OBJ;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public StreamingJsonEncoder(Composer composer, Json json, WriteMode writeMode, JsonEncoder[] jsonEncoderArr) {
        composer.getClass();
        this.a = composer;
        this.b = json;
        this.c = writeMode;
        this.d = jsonEncoderArr;
        this.e = json.b;
        this.f = json.a;
        int iOrdinal = writeMode.ordinal();
        if (jsonEncoderArr != null) {
            JsonEncoder jsonEncoder = jsonEncoderArr[iOrdinal];
            if (jsonEncoder == null && jsonEncoder == this) {
                return;
            }
            jsonEncoderArr[iOrdinal] = this;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void C(long j) {
        if (this.g) {
            F(String.valueOf(j));
        } else {
            this.a.g(j);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final boolean E(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.f.a;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void F(String str) {
        str.getClass();
        this.a.i(str);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    public final void G(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        int iOrdinal = this.c.ordinal();
        Composer composer = this.a;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!composer.b) {
                composer.e(',');
            }
            composer.b();
            return;
        }
        if (iOrdinal == 2) {
            if (composer.b) {
                this.g = true;
                composer.b();
                return;
            }
            if (i % 2 == 0) {
                composer.e(',');
                composer.b();
            } else {
                composer.e(':');
                composer.j();
                z = false;
            }
            this.g = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!composer.b) {
                composer.e(',');
            }
            composer.b();
            JsonNamesMapKt.e(serialDescriptor, this.b);
            F(serialDescriptor.g(i));
            composer.e(':');
            composer.j();
            return;
        }
        if (i == 0) {
            this.g = true;
        }
        if (i == 1) {
            composer.e(',');
            composer.j();
            this.g = false;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public final SerializersModule getA() {
        return this.e;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Composer composer = this.a;
        composer.k();
        composer.c();
        composer.e(this.c.g);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder c(SerialDescriptor serialDescriptor) {
        JsonEncoder jsonEncoder;
        serialDescriptor.getClass();
        Json json = this.b;
        WriteMode writeModeB = WriteModeKt.b(serialDescriptor, json);
        char c = writeModeB.f;
        Composer composer = this.a;
        composer.e(c);
        composer.a();
        String str = this.h;
        if (str != null) {
            String a = this.i;
            if (a == null) {
                a = serialDescriptor.getA();
            }
            composer.b();
            composer.i(str);
            composer.e(':');
            composer.j();
            F(a);
            this.h = null;
            this.i = null;
        }
        if (this.c == writeModeB) {
            return this;
        }
        JsonEncoder[] jsonEncoderArr = this.d;
        return (jsonEncoderArr == null || (jsonEncoder = jsonEncoderArr[writeModeB.ordinal()]) == null) ? new StreamingJsonEncoder(composer, json, writeModeB, jsonEncoderArr) : jsonEncoder;
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getB() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(SerializationStrategy serializationStrategy, Object obj) {
        String strC;
        SerializationStrategy serializationStrategyB;
        serializationStrategy.getClass();
        Json json = this.b;
        boolean z = serializationStrategy instanceof AbstractPolymorphicSerializer;
        ClassDiscriminatorMode classDiscriminatorMode = json.a.k;
        if (!z) {
            int iOrdinal = classDiscriminatorMode.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    SerialKind b = serializationStrategy.getB().getB();
                    strC = (Intrinsics.a(b, StructureKind.CLASS.a) || Intrinsics.a(b, StructureKind.OBJECT.a)) ? PolymorphicKt.c(serializationStrategy.getB(), json) : null;
                } else if (iOrdinal != 2) {
                    y5.d();
                    return;
                }
            }
        } else if (classDiscriminatorMode != ClassDiscriminatorMode.f) {
        }
        if (z) {
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) serializationStrategy;
            if (obj == null) {
                h9.j(abstractPolymorphicSerializer.getB(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            serializationStrategyB = PolymorphicSerializerKt.b(abstractPolymorphicSerializer, this, obj);
        } else {
            serializationStrategyB = serializationStrategy;
        }
        if (strC != null) {
            PolymorphicKt.a(json, serializationStrategy, serializationStrategyB, strC);
            PolymorphicKt.b(serializationStrategyB.getB().getB());
            String a = serializationStrategyB.getB().getA();
            this.h = strC;
            this.i = a;
        }
        serializationStrategyB.serialize(this, obj);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void f() {
        Composer composer = this.a;
        composer.getClass();
        composer.a.c("null");
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void g(double d) {
        if (this.g) {
            F(String.valueOf(d));
        } else {
            this.a.a.c(String.valueOf(d));
        }
        if (!this.f.i && Math.abs(d) > Double.MAX_VALUE) {
            throw JsonExceptionsKt.a(Double.valueOf(d), null);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void h(short s) {
        if (this.g) {
            F(String.valueOf((int) s));
        } else {
            this.a.h(s);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void j(byte b) {
        if (this.g) {
            F(String.valueOf((int) b));
        } else {
            this.a.d(b);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void k(boolean z) {
        if (this.g) {
            F(String.valueOf(z));
        } else {
            this.a.a.c(String.valueOf(z));
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final void l(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj) {
        serialDescriptor.getClass();
        serializationStrategy.getClass();
        if (obj != null || this.f.e) {
            super.l(serialDescriptor, i, serializationStrategy, obj);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void o(float f) {
        if (this.g) {
            F(String.valueOf(f));
        } else {
            this.a.a.c(String.valueOf(f));
        }
        if (!this.f.i && Math.abs(f) > Float.MAX_VALUE) {
            throw JsonExceptionsKt.a(Float.valueOf(f), null);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void p(char c) {
        F(String.valueOf(c));
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void v(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        F(serialDescriptor.g(i));
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void w(int i) {
        if (this.g) {
            F(String.valueOf(i));
        } else {
            this.a.f(i);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final Encoder x(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zA = StreamingJsonEncoderKt.a(serialDescriptor);
        WriteMode writeMode = this.c;
        Json json = this.b;
        Composer composerForUnquotedLiterals = this.a;
        if (zA) {
            if (!(composerForUnquotedLiterals instanceof ComposerForUnsignedNumbers)) {
                composerForUnquotedLiterals = new ComposerForUnsignedNumbers(composerForUnquotedLiterals.a, this.g);
            }
            return new StreamingJsonEncoder(composerForUnquotedLiterals, json, writeMode, null);
        }
        if (serialDescriptor.getL() && serialDescriptor.equals(JsonElementKt.a)) {
            if (!(composerForUnquotedLiterals instanceof ComposerForUnquotedLiterals)) {
                composerForUnquotedLiterals = new ComposerForUnquotedLiterals(composerForUnquotedLiterals.a, this.g);
            }
            return new StreamingJsonEncoder(composerForUnquotedLiterals, json, writeMode, null);
        }
        if (this.h != null) {
            this.i = serialDescriptor.getA();
        }
        return this;
    }
}
