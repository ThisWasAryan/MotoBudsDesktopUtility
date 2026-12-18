package io.ktor.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.content.NullBody;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-serialization"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentConverterKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ArrayList arrayList, final ByteReadChannel byteReadChannel, final TypeInfo typeInfo, final Charset charset, ContinuationImpl continuationImpl) {
        ContentConverterKt$deserialize$1 contentConverterKt$deserialize$1;
        if (continuationImpl instanceof ContentConverterKt$deserialize$1) {
            contentConverterKt$deserialize$1 = (ContentConverterKt$deserialize$1) continuationImpl;
            int i = contentConverterKt$deserialize$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                contentConverterKt$deserialize$1.l = i - Integer.MIN_VALUE;
            } else {
                contentConverterKt$deserialize$1 = new ContentConverterKt$deserialize$1(continuationImpl);
            }
        } else {
            contentConverterKt$deserialize$1 = new ContentConverterKt$deserialize$1(continuationImpl);
        }
        Object objQ = contentConverterKt$deserialize$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = contentConverterKt$deserialize$1.l;
        if (i2 == 0) {
            ResultKt.b(objQ);
            final FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(arrayList);
            Flow<Object> flow = new Flow<Object>() { // from class: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @SourceDebugExtension
                public final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector f;
                    public final /* synthetic */ Charset g;
                    public final /* synthetic */ TypeInfo h;
                    public final /* synthetic */ ByteReadChannel i;

                    /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2", f = "ContentConverter.kt", l = {218, 217}, m = "emit", v = 1)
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

                    public AnonymousClass2(FlowCollector flowCollector, Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel) {
                        this.f = flowCollector;
                        this.g = charset;
                        this.h = typeInfo;
                        this.i = byteReadChannel;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
                    
                        if (r8.emit(r9, r0) == r1) goto L22;
                     */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                        /*
                            r7 = this;
                            boolean r0 = r9 instanceof io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r9
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.j
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.j = r1
                            goto L18
                        L13:
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1
                            r0.<init>(r9)
                        L18:
                            java.lang.Object r9 = r0.i
                            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                            int r2 = r0.j
                            r3 = 2
                            r4 = 1
                            r5 = 0
                            if (r2 == 0) goto L39
                            if (r2 == r4) goto L31
                            if (r2 != r3) goto L2b
                            kotlin.ResultKt.b(r9)
                            goto L64
                        L2b:
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            defpackage.j.m(r7)
                            return r5
                        L31:
                            int r7 = r0.l
                            kotlinx.coroutines.flow.FlowCollector r8 = r0.k
                            kotlin.ResultKt.b(r9)
                            goto L57
                        L39:
                            kotlin.ResultKt.b(r9)
                            io.ktor.serialization.ContentConverter r8 = (io.ktor.serialization.ContentConverter) r8
                            kotlinx.coroutines.flow.FlowCollector r9 = r7.f
                            r0.k = r9
                            r2 = 0
                            r0.l = r2
                            r0.j = r4
                            java.nio.charset.Charset r4 = r7.g
                            io.ktor.util.reflect.TypeInfo r6 = r7.h
                            io.ktor.utils.io.ByteReadChannel r7 = r7.i
                            java.lang.Object r7 = r8.a(r4, r6, r7, r0)
                            if (r7 != r1) goto L54
                            goto L63
                        L54:
                            r8 = r9
                            r9 = r7
                            r7 = r2
                        L57:
                            r0.k = r5
                            r0.l = r7
                            r0.j = r3
                            java.lang.Object r7 = r8.emit(r9, r0)
                            if (r7 != r1) goto L64
                        L63:
                            return r1
                        L64:
                            kotlin.Unit r7 = kotlin.Unit.a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public final Object b(FlowCollector flowCollector, Continuation continuation) {
                    Object objB = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.b(new AnonymousClass2(flowCollector, charset, typeInfo, byteReadChannel), continuation);
                    return objB == CoroutineSingletons.f ? objB : Unit.a;
                }
            };
            ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2(byteReadChannel, null);
            contentConverterKt$deserialize$1.i = byteReadChannel;
            contentConverterKt$deserialize$1.j = typeInfo;
            contentConverterKt$deserialize$1.l = 1;
            objQ = FlowKt.q(flow, contentConverterKt$deserialize$result$2, contentConverterKt$deserialize$1);
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            typeInfo = contentConverterKt$deserialize$1.j;
            byteReadChannel = contentConverterKt$deserialize$1.i;
            ResultKt.b(objQ);
        }
        if (objQ != null) {
            return objQ;
        }
        if (!byteReadChannel.f()) {
            return byteReadChannel;
        }
        KType kType = typeInfo.b;
        if (kType != null && kType.h()) {
            return NullBody.a;
        }
        throw new ContentConvertException("No suitable converter found for " + typeInfo, null);
    }
}
