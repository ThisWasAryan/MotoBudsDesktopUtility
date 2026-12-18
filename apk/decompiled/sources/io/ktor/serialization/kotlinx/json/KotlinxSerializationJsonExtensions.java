package io.ktor.serialization.kotlinx.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.content.ChannelWriterContent;
import io.ktor.serialization.JsonConvertException;
import io.ktor.serialization.kotlinx.KotlinxSerializationExtension;
import io.ktor.serialization.kotlinx.SerializerLookupKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.SourceByteReadChannel;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/serialization/kotlinx/json/KotlinxSerializationJsonExtensions;", "Lio/ktor/serialization/kotlinx/KotlinxSerializationExtension;", "ktor-serialization-kotlinx-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class KotlinxSerializationJsonExtensions implements KotlinxSerializationExtension {
    public final Json a;
    public final LinkedHashMap b = new LinkedHashMap();

    public KotlinxSerializationJsonExtensions(Json json) {
        this.a = json;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c0, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r1, r0, 0, r0.length, r6) == r7) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions r14, kotlinx.coroutines.flow.Flow r15, kotlinx.serialization.KSerializer r16, java.nio.charset.Charset r17, io.ktor.utils.io.ByteWriteChannel r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r4 = r2 instanceof io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3
            if (r4 == 0) goto L1a
            r4 = r2
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3 r4 = (io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3) r4
            int r5 = r4.p
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1a
            int r5 = r5 - r6
            r4.p = r5
        L18:
            r6 = r4
            goto L20
        L1a:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3 r4 = new io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$3
            r4.<init>(r14, r2)
            goto L18
        L20:
            java.lang.Object r2 = r6.n
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r4 = r6.p
            r8 = 0
            r9 = 3
            r10 = 2
            r5 = 1
            r11 = 0
            if (r4 == 0) goto L5f
            if (r4 == r5) goto L49
            if (r4 == r10) goto L3e
            if (r4 != r9) goto L38
            kotlin.ResultKt.b(r2)
            goto Lc3
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r11
        L3e:
            java.lang.Object r0 = r6.m
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r0 = (io.ktor.serialization.kotlinx.json.JsonArraySymbols) r0
            io.ktor.utils.io.ByteWriteChannel r1 = r6.l
            kotlin.ResultKt.b(r2)
            goto Lad
        L49:
            java.lang.Object r0 = r6.m
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r0 = (io.ktor.serialization.kotlinx.json.JsonArraySymbols) r0
            io.ktor.utils.io.ByteWriteChannel r1 = r6.l
            java.nio.charset.Charset r4 = r6.k
            kotlinx.serialization.KSerializer r5 = r6.j
            kotlinx.serialization.KSerializer r5 = (kotlinx.serialization.KSerializer) r5
            kotlinx.coroutines.flow.Flow r12 = r6.i
            kotlin.ResultKt.b(r2)
            r2 = r5
            r5 = r4
            r4 = r2
            r2 = r0
            goto L93
        L5f:
            kotlin.ResultKt.b(r2)
            java.util.LinkedHashMap r2 = r14.b
            java.lang.Object r4 = r2.get(r0)
            if (r4 != 0) goto L72
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r4 = new io.ktor.serialization.kotlinx.json.JsonArraySymbols
            r4.<init>(r0)
            r2.put(r0, r4)
        L72:
            r2 = r4
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r2 = (io.ktor.serialization.kotlinx.json.JsonArraySymbols) r2
            byte[] r4 = r2.a
            r6.i = r15
            r13 = r16
            kotlinx.serialization.KSerializer r13 = (kotlinx.serialization.KSerializer) r13
            r6.j = r13
            r6.k = r0
            r6.l = r1
            r6.m = r2
            r6.p = r5
            int r5 = r4.length
            java.lang.Object r4 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r1, r4, r8, r5, r6)
            if (r4 != r7) goto L8f
            goto Lc2
        L8f:
            r12 = r15
            r4 = r16
            r5 = r0
        L93:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1 r0 = new io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r6.i = r11
            r6.j = r11
            r6.k = r11
            r6.l = r1
            r6.m = r2
            r6.p = r10
            java.lang.Object r0 = r12.b(r0, r6)
            if (r0 != r7) goto Lac
            goto Lc2
        Lac:
            r0 = r2
        Lad:
            byte[] r0 = r0.b
            r6.i = r11
            r6.j = r11
            r6.k = r11
            r6.l = r11
            r6.m = r11
            r6.p = r9
            int r2 = r0.length
            java.lang.Object r0 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r1, r0, r8, r2, r6)
            if (r0 != r7) goto Lc3
        Lc2:
            return r7
        Lc3:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions.c(io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions, kotlinx.coroutines.flow.Flow, kotlinx.serialization.KSerializer, java.nio.charset.Charset, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.ktor.serialization.kotlinx.KotlinxSerializationExtension
    public final ChannelWriterContent a(ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj) {
        if (!Intrinsics.a(charset, Charsets.a) || !typeInfo.a.equals(Reflection.a(Flow.class))) {
            return null;
        }
        return new ChannelWriterContent(new KotlinxSerializationJsonExtensions$serialize$2(this, obj, SerializerLookupKt.c(this.a.b, KotlinxSerializationJsonExtensionsKt.a(typeInfo)), charset, null), ContentTypesKt.b(contentType, charset));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.serialization.kotlinx.KotlinxSerializationExtension
    public final Object b(Charset charset, TypeInfo typeInfo, SourceByteReadChannel sourceByteReadChannel, ContinuationImpl continuationImpl) throws JsonConvertException {
        KotlinxSerializationJsonExtensions$deserialize$1 kotlinxSerializationJsonExtensions$deserialize$1;
        if (continuationImpl instanceof KotlinxSerializationJsonExtensions$deserialize$1) {
            kotlinxSerializationJsonExtensions$deserialize$1 = (KotlinxSerializationJsonExtensions$deserialize$1) continuationImpl;
            int i = kotlinxSerializationJsonExtensions$deserialize$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                kotlinxSerializationJsonExtensions$deserialize$1.k = i - Integer.MIN_VALUE;
            } else {
                kotlinxSerializationJsonExtensions$deserialize$1 = new KotlinxSerializationJsonExtensions$deserialize$1(this, continuationImpl);
            }
        } else {
            kotlinxSerializationJsonExtensions$deserialize$1 = new KotlinxSerializationJsonExtensions$deserialize$1(this, continuationImpl);
        }
        Object obj = kotlinxSerializationJsonExtensions$deserialize$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = kotlinxSerializationJsonExtensions$deserialize$1.k;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            if (!Intrinsics.a(charset, Charsets.a) || !typeInfo.a.equals(Reflection.a(Sequence.class))) {
                return null;
            }
            Json json = this.a;
            kotlinxSerializationJsonExtensions$deserialize$1.k = 1;
            DefaultScheduler defaultScheduler = Dispatchers.a;
            Object objF = BuildersKt.f(DefaultIoScheduler.h, new JsonExtensionsJvmKt$deserializeSequence$2(sourceByteReadChannel, typeInfo, json, null), kotlinxSerializationJsonExtensions$deserialize$1);
            return objF == coroutineSingletons ? coroutineSingletons : objF;
        } catch (Throwable th) {
            throw new JsonConvertException("Illegal input: " + th.getMessage(), th);
        }
    }
}
