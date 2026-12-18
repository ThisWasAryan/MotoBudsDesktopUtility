package io.ktor.serialization.kotlinx.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1 implements FlowCollector<Object> {
    public int f;
    public final /* synthetic */ ByteWriteChannel g;
    public final /* synthetic */ JsonArraySymbols h;
    public final /* synthetic */ KotlinxSerializationJsonExtensions i;
    public final /* synthetic */ KSerializer j;
    public final /* synthetic */ Charset k;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1", f = "KotlinxSerializationJsonExtensions.kt", l = {138, 141, 142}, m = "emit", v = 1)
    public final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int j;
        public Object l;
        public int m;
        public int n;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            return KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1.this.emit(null, this);
        }
    }

    public KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1(ByteWriteChannel byteWriteChannel, JsonArraySymbols jsonArraySymbols, KotlinxSerializationJsonExtensions kotlinxSerializationJsonExtensions, KSerializer kSerializer, Charset charset) {
        this.g = byteWriteChannel;
        this.h = jsonArraySymbols;
        this.i = kotlinxSerializationJsonExtensions;
        this.j = kSerializer;
        this.k = charset;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r3, r12, 0, r12.length, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r3.g(r0) == r1) goto L31;
     */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) throws java.nio.charset.CharacterCodingException {
        /*
            r10 = this;
            boolean r0 = r12 instanceof io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1 r0 = (io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1.AnonymousClass1) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1 r0 = new io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.j
            io.ktor.utils.io.ByteWriteChannel r3 = r10.g
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L4c
            if (r2 == r7) goto L40
            if (r2 == r6) goto L38
            if (r2 != r5) goto L32
            kotlin.ResultKt.b(r12)
            goto La1
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r8
        L38:
            int r10 = r0.n
            int r11 = r0.m
            kotlin.ResultKt.b(r12)
            goto L92
        L40:
            int r11 = r0.n
            int r2 = r0.m
            java.lang.Object r7 = r0.l
            kotlin.ResultKt.b(r12)
            r12 = r11
            r11 = r7
            goto L6e
        L4c:
            kotlin.ResultKt.b(r12)
            int r2 = r10.f
            int r12 = r2 + 1
            r10.f = r12
            if (r2 < 0) goto La4
            if (r2 <= 0) goto L6d
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r12 = r10.h
            byte[] r12 = r12.c
            r0.l = r11
            r0.m = r2
            r0.n = r4
            r0.j = r7
            int r7 = r12.length
            java.lang.Object r12 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r3, r12, r4, r7, r0)
            if (r12 != r1) goto L6d
            goto La0
        L6d:
            r12 = r4
        L6e:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions r7 = r10.i
            kotlinx.serialization.json.Json r7 = r7.a
            kotlinx.serialization.KSerializer r9 = r10.j
            kotlinx.serialization.SerializationStrategy r9 = (kotlinx.serialization.SerializationStrategy) r9
            java.lang.String r11 = r7.b(r9, r11)
            java.nio.charset.Charset r10 = r10.k
            byte[] r10 = io.ktor.utils.io.core.StringsKt.b(r11, r10)
            r0.l = r8
            r0.m = r2
            r0.n = r12
            r0.j = r6
            int r11 = r10.length
            java.lang.Object r10 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r3, r10, r4, r11, r0)
            if (r10 != r1) goto L90
            goto La0
        L90:
            r10 = r12
            r11 = r2
        L92:
            r0.l = r8
            r0.m = r11
            r0.n = r10
            r0.j = r5
            java.lang.Object r10 = r3.g(r0)
            if (r10 != r1) goto La1
        La0:
            return r1
        La1:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        La4:
            java.lang.ArithmeticException r10 = new java.lang.ArithmeticException
            java.lang.String r11 = "Index overflow has happened"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
