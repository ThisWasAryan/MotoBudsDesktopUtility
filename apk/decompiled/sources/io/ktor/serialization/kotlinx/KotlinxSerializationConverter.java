package io.ktor.serialization.kotlinx;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions;
import io.ktor.util.reflect.TypeInfo;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/serialization/kotlinx/KotlinxSerializationConverter;", "Lio/ktor/serialization/ContentConverter;", "ktor-serialization-kotlinx"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class KotlinxSerializationConverter implements ContentConverter {
    public final Json a;
    public final ArrayList b;

    public KotlinxSerializationConverter(Json json) {
        this.a = json;
        List list = ExtensionsJvmKt.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinxSerializationJsonExtensions kotlinxSerializationJsonExtensionsA = ((KotlinxSerializationExtensionProvider) it.next()).a(json);
            if (kotlinxSerializationJsonExtensionsA != null) {
                arrayList.add(kotlinxSerializationJsonExtensionsA);
            }
        }
        this.b = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:25:0x0082). Please report as a decompilation issue!!! */
    @Override // io.ktor.serialization.ContentConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.nio.charset.Charset r6, io.ktor.util.reflect.TypeInfo r7, io.ktor.utils.io.ByteReadChannel r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws io.ktor.serialization.JsonConvertException {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.l
            kotlinx.io.Source r7 = r0.k
            io.ktor.util.reflect.TypeInfo r8 = r0.j
            java.nio.charset.Charset r2 = r0.i
            kotlin.ResultKt.b(r9)
            goto L82
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            r5 = 0
            return r5
        L39:
            io.ktor.util.reflect.TypeInfo r7 = r0.j
            java.nio.charset.Charset r6 = r0.i
            kotlin.ResultKt.b(r9)
            goto L51
        L41:
            kotlin.ResultKt.b(r9)
            r0.i = r6
            r0.j = r7
            r0.o = r4
            java.lang.Object r9 = io.ktor.utils.io.ByteReadChannelOperationsKt.y(r8, r0)
            if (r9 != r1) goto L51
            goto L81
        L51:
            kotlinx.io.Source r9 = (kotlinx.io.Source) r9
            java.util.ArrayList r8 = r5.b
            java.util.Iterator r8 = r8.iterator()
            r2 = r6
            r6 = r8
            r8 = r7
            r7 = r9
        L5d:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L86
            java.lang.Object r9 = r6.next()
            io.ktor.serialization.kotlinx.KotlinxSerializationExtension r9 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r9
            r7.getClass()
            io.ktor.utils.io.SourceByteReadChannel r4 = new io.ktor.utils.io.SourceByteReadChannel
            r4.<init>(r7)
            r0.i = r2
            r0.j = r8
            r0.k = r7
            r0.l = r6
            r0.o = r3
            java.lang.Object r9 = r9.b(r2, r8, r4, r0)
            if (r9 != r1) goto L82
        L81:
            return r1
        L82:
            if (r9 != 0) goto L85
            goto L5d
        L85:
            return r9
        L86:
            kotlinx.serialization.json.Json r5 = r5.a
            kotlinx.serialization.modules.SerializersModule r6 = r5.b
            kotlinx.serialization.KSerializer r6 = io.ktor.serialization.kotlinx.SerializerLookupKt.c(r6, r8)
            kotlinx.serialization.DeserializationStrategy r6 = (kotlinx.serialization.DeserializationStrategy) r6     // Catch: java.lang.Throwable -> L99
            java.lang.String r7 = io.ktor.utils.io.core.StringsKt.a(r7, r2, r3)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r5 = r5.a(r6, r7)     // Catch: java.lang.Throwable -> L99
            return r5
        L99:
            r5 = move-exception
            io.ktor.serialization.JsonConvertException r6 = new io.ktor.serialization.JsonConvertException
            java.lang.String r7 = r5.getMessage()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Illegal input: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter.a(java.nio.charset.Charset, io.ktor.util.reflect.TypeInfo, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(final ContentType contentType, Charset charset, TypeInfo typeInfo, final Object obj, Continuation continuation) {
        KotlinxSerializationConverter$serialize$1 kotlinxSerializationConverter$serialize$1;
        final Charset charset2;
        final TypeInfo typeInfo2;
        ContentType contentType2;
        Object obj2;
        KSerializer kSerializerB;
        Json json = this.a;
        SerializersModule serializersModule = json.b;
        if (continuation instanceof KotlinxSerializationConverter$serialize$1) {
            kotlinxSerializationConverter$serialize$1 = (KotlinxSerializationConverter$serialize$1) continuation;
            int i = kotlinxSerializationConverter$serialize$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                kotlinxSerializationConverter$serialize$1.o = i - Integer.MIN_VALUE;
            } else {
                kotlinxSerializationConverter$serialize$1 = new KotlinxSerializationConverter$serialize$1(this, (ContinuationImpl) continuation);
            }
        } else {
            kotlinxSerializationConverter$serialize$1 = new KotlinxSerializationConverter$serialize$1(this, (ContinuationImpl) continuation);
        }
        Object objQ = kotlinxSerializationConverter$serialize$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = kotlinxSerializationConverter$serialize$1.o;
        if (i2 == 0) {
            ResultKt.b(objQ);
            final FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(this.b);
            charset2 = charset;
            typeInfo2 = typeInfo;
            Flow<OutgoingContent> flow = new Flow<OutgoingContent>() { // from class: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @SourceDebugExtension
                public final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector f;
                    public final /* synthetic */ ContentType g;
                    public final /* synthetic */ Charset h;
                    public final /* synthetic */ TypeInfo i;
                    public final /* synthetic */ Object j;

                    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2", f = "KotlinxSerializationConverter.kt", l = {218, 217}, m = "emit", v = 1)
                    public final class AnonymousClass1 extends ContinuationImpl {
                        public /* synthetic */ Object i;
                        public int j;
                        public FlowCollector k;
                        public int l;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.i = obj;
                            this.j |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj) {
                        this.f = flowCollector;
                        this.g = contentType;
                        this.h = charset;
                        this.i = typeInfo;
                        this.j = obj;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
                    
                        if (r9.emit(r10, r0) == r1) goto L22;
                     */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                        /*
                            r8 = this;
                            boolean r0 = r10 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r10
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.j
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.j = r1
                            goto L18
                        L13:
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1
                            r0.<init>(r10)
                        L18:
                            java.lang.Object r10 = r0.i
                            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                            int r2 = r0.j
                            r3 = 2
                            r4 = 1
                            r5 = 0
                            if (r2 == 0) goto L39
                            if (r2 == r4) goto L31
                            if (r2 != r3) goto L2b
                            kotlin.ResultKt.b(r10)
                            goto L66
                        L2b:
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            defpackage.j.m(r8)
                            return r5
                        L31:
                            int r8 = r0.l
                            kotlinx.coroutines.flow.FlowCollector r9 = r0.k
                            kotlin.ResultKt.b(r10)
                            goto L59
                        L39:
                            kotlin.ResultKt.b(r10)
                            io.ktor.serialization.kotlinx.KotlinxSerializationExtension r9 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r9
                            kotlinx.coroutines.flow.FlowCollector r10 = r8.f
                            r0.k = r10
                            r2 = 0
                            r0.l = r2
                            r0.j = r4
                            io.ktor.http.ContentType r4 = r8.g
                            java.nio.charset.Charset r6 = r8.h
                            io.ktor.util.reflect.TypeInfo r7 = r8.i
                            java.lang.Object r8 = r8.j
                            io.ktor.http.content.ChannelWriterContent r8 = r9.a(r4, r6, r7, r8)
                            if (r8 != r1) goto L56
                            goto L65
                        L56:
                            r9 = r10
                            r10 = r8
                            r8 = r2
                        L59:
                            r0.k = r5
                            r0.l = r8
                            r0.j = r3
                            java.lang.Object r8 = r9.emit(r10, r0)
                            if (r8 != r1) goto L66
                        L65:
                            return r1
                        L66:
                            kotlin.Unit r8 = kotlin.Unit.a
                            return r8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public final Object b(FlowCollector flowCollector, Continuation continuation2) {
                    Object objB = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.b(new AnonymousClass2(flowCollector, contentType, charset2, typeInfo2, obj), continuation2);
                    return objB == CoroutineSingletons.f ? objB : Unit.a;
                }
            };
            KotlinxSerializationConverter$serialize$fromExtension$2 kotlinxSerializationConverter$serialize$fromExtension$2 = new KotlinxSerializationConverter$serialize$fromExtension$2(2, null);
            kotlinxSerializationConverter$serialize$1.i = contentType;
            kotlinxSerializationConverter$serialize$1.j = charset2;
            kotlinxSerializationConverter$serialize$1.k = typeInfo2;
            kotlinxSerializationConverter$serialize$1.l = obj;
            kotlinxSerializationConverter$serialize$1.o = 1;
            objQ = FlowKt.q(flow, kotlinxSerializationConverter$serialize$fromExtension$2, kotlinxSerializationConverter$serialize$1);
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
            contentType2 = contentType;
            obj2 = obj;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = kotlinxSerializationConverter$serialize$1.l;
            TypeInfo typeInfo3 = kotlinxSerializationConverter$serialize$1.k;
            Charset charset3 = kotlinxSerializationConverter$serialize$1.j;
            ContentType contentType3 = kotlinxSerializationConverter$serialize$1.i;
            ResultKt.b(objQ);
            contentType2 = contentType3;
            typeInfo2 = typeInfo3;
            charset2 = charset3;
        }
        OutgoingContent outgoingContent = (OutgoingContent) objQ;
        if (outgoingContent != null) {
            return outgoingContent;
        }
        try {
            kSerializerB = SerializerLookupKt.c(serializersModule, typeInfo2);
        } catch (SerializationException unused) {
            kSerializerB = SerializerLookupKt.b(obj2, serializersModule);
        }
        return new TextContent(json.b(kSerializerB, obj2), ContentTypesKt.b(contentType2, charset2));
    }
}
