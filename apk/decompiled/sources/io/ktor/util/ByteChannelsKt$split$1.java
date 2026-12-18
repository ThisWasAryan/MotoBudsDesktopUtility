package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1", f = "ByteChannels.kt", l = {DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER, 32}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class ByteChannelsKt$split$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public byte[] j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ByteReadChannel m;
    public final /* synthetic */ ByteChannel n;
    public final /* synthetic */ ByteChannel o;

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$1", f = "ByteChannels.kt", l = {30}, m = "invokeSuspend", v = 1)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ ByteChannel k;
        public final /* synthetic */ byte[] l;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteChannel byteChannel, byte[] bArr, int i, Continuation continuation) {
            super(2, continuation);
            this.k = byteChannel;
            this.l = bArr;
            this.m = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, this.m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (ByteWriteChannelOperationsKt.d(this.k, this.l, 0, this.m, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$2", f = "ByteChannels.kt", l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m = "invokeSuspend", v = 1)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ ByteChannel k;
        public final /* synthetic */ byte[] l;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ByteChannel byteChannel, byte[] bArr, int i, Continuation continuation) {
            super(2, continuation);
            this.k = byteChannel;
            this.l = bArr;
            this.m = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.k, this.l, this.m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (ByteWriteChannelOperationsKt.d(this.k, this.l, 0, this.m, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$split$1(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation continuation) {
        super(2, continuation);
        this.m = byteReadChannel;
        this.n = byteChannel;
        this.o = byteChannel2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteChannelsKt$split$1 byteChannelsKt$split$1 = new ByteChannelsKt$split$1(this.m, this.n, this.o, continuation);
        byteChannelsKt$split$1.l = obj;
        return byteChannelsKt$split$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ByteChannelsKt$split$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[Catch: all -> 0x001d, PHI: r2
  0x0038: PHI (r2v4 ??) = (r2v2 byte[]), (r2v7 ??), (r2v8 ??), (r2v9 ??) binds: [B:16:0x002c, B:23:0x0052, B:25:0x007c, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:17:0x0038, B:19:0x003e, B:22:0x004c, B:24:0x0054, B:27:0x007f, B:31:0x0091, B:14:0x0028), top: B:41:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:17:0x0038, B:19:0x003e, B:22:0x004c, B:24:0x0054, B:27:0x007f, B:31:0x0091, B:14:0x0028), top: B:41:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c A[Catch: all -> 0x001d, PHI: r2 r13
  0x004c: PHI (r2v3 byte[]) = (r2v10 byte[]), (r2v11 byte[]) binds: [B:20:0x0049, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r13v5 java.lang.Object) = (r13v13 java.lang.Object), (r13v0 java.lang.Object) binds: [B:20:0x0049, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:17:0x0038, B:19:0x003e, B:22:0x004c, B:24:0x0054, B:27:0x007f, B:31:0x0091, B:14:0x0028), top: B:41:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:17:0x0038, B:19:0x003e, B:22:0x004c, B:24:0x0054, B:27:0x007f, B:31:0x0091, B:14:0x0028), top: B:41:0x0011 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0052 -> B:17:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:17:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.l
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r12.k
            r3 = 0
            io.ktor.utils.io.ByteReadChannel r4 = r12.m
            r5 = 2
            r6 = 1
            io.ktor.utils.io.ByteChannel r7 = r12.o
            io.ktor.utils.io.ByteChannel r8 = r12.n
            if (r2 == 0) goto L2c
            if (r2 == r6) goto L26
            if (r2 != r5) goto L20
            byte[] r2 = r12.j
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> L1d
            goto L38
        L1d:
            r12 = move-exception
            goto L92
        L20:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            return r3
        L26:
            byte[] r2 = r12.j
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> L1d
            goto L4c
        L2c:
            kotlin.ResultKt.b(r13)
            io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1 r13 = io.ktor.utils.io.pool.ByteArrayPoolKt.a
            java.lang.Object r13 = r13.c0()
            byte[] r13 = (byte[]) r13
            r2 = r13
        L38:
            boolean r13 = r4.f()     // Catch: java.lang.Throwable -> L1d
            if (r13 != 0) goto L7f
            r12.l = r0     // Catch: java.lang.Throwable -> L1d
            r12.j = r2     // Catch: java.lang.Throwable -> L1d
            r12.k = r6     // Catch: java.lang.Throwable -> L1d
            int r13 = r2.length     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r13 = io.ktor.utils.io.ByteReadChannelOperationsKt.l(r4, r2, r13, r12)     // Catch: java.lang.Throwable -> L1d
            if (r13 != r1) goto L4c
            goto L7e
        L4c:
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Throwable -> L1d
            int r13 = r13.intValue()     // Catch: java.lang.Throwable -> L1d
            if (r13 <= 0) goto L38
            io.ktor.util.ByteChannelsKt$split$1$1 r9 = new io.ktor.util.ByteChannelsKt$split$1$1     // Catch: java.lang.Throwable -> L1d
            r9.<init>(r8, r2, r13, r3)     // Catch: java.lang.Throwable -> L1d
            r10 = 3
            kotlinx.coroutines.Deferred r9 = kotlinx.coroutines.BuildersKt.a(r0, r3, r9, r10)     // Catch: java.lang.Throwable -> L1d
            io.ktor.util.ByteChannelsKt$split$1$2 r11 = new io.ktor.util.ByteChannelsKt$split$1$2     // Catch: java.lang.Throwable -> L1d
            r11.<init>(r7, r2, r13, r3)     // Catch: java.lang.Throwable -> L1d
            kotlinx.coroutines.Deferred r13 = kotlinx.coroutines.BuildersKt.a(r0, r3, r11, r10)     // Catch: java.lang.Throwable -> L1d
            kotlinx.coroutines.Deferred[] r10 = new kotlinx.coroutines.Deferred[r5]     // Catch: java.lang.Throwable -> L1d
            r11 = 0
            r10[r11] = r9     // Catch: java.lang.Throwable -> L1d
            r10[r6] = r13     // Catch: java.lang.Throwable -> L1d
            java.util.List r13 = kotlin.collections.CollectionsKt.H(r10)     // Catch: java.lang.Throwable -> L1d
            r12.l = r0     // Catch: java.lang.Throwable -> L1d
            r12.j = r2     // Catch: java.lang.Throwable -> L1d
            r12.k = r5     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r13 = kotlinx.coroutines.AwaitKt.a(r13, r12)     // Catch: java.lang.Throwable -> L1d
            if (r13 != r1) goto L38
        L7e:
            return r1
        L7f:
            java.lang.Throwable r12 = r4.c()     // Catch: java.lang.Throwable -> L1d
            if (r12 != 0) goto L91
            io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1 r12 = io.ktor.utils.io.pool.ByteArrayPoolKt.a
            r12.v1(r2)
        L8a:
            r8.a()
            r7.a()
            goto La1
        L91:
            throw r12     // Catch: java.lang.Throwable -> L1d
        L92:
            r4.b(r12)     // Catch: java.lang.Throwable -> La4
            r8.b(r12)     // Catch: java.lang.Throwable -> La4
            r7.b(r12)     // Catch: java.lang.Throwable -> La4
            io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1 r12 = io.ktor.utils.io.pool.ByteArrayPoolKt.a
            r12.v1(r2)
            goto L8a
        La1:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        La4:
            r12 = move-exception
            io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1 r13 = io.ktor.utils.io.pool.ByteArrayPoolKt.a
            r13.v1(r2)
            r8.a()
            r7.a()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$split$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
