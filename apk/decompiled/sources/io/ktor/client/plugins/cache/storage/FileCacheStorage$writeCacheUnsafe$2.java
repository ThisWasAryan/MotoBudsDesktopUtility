package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2", f = "FileCacheStorage.kt", l = {162}, m = "invokeSuspend", v = 1)
final class FileCacheStorage$writeCacheUnsafe$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public BufferedOutputStream j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ FileCacheStorage m;
    public final /* synthetic */ String n;
    public final /* synthetic */ ByteChannel o;
    public final /* synthetic */ List p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCacheUnsafe$2(FileCacheStorage fileCacheStorage, String str, ByteChannel byteChannel, List list, Continuation continuation) {
        super(2, continuation);
        this.m = fileCacheStorage;
        this.n = str;
        this.o = byteChannel;
        this.p = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileCacheStorage$writeCacheUnsafe$2 fileCacheStorage$writeCacheUnsafe$2 = new FileCacheStorage$writeCacheUnsafe$2(this.m, this.n, this.o, this.p, continuation);
        fileCacheStorage$writeCacheUnsafe$2.l = obj;
        return fileCacheStorage$writeCacheUnsafe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileCacheStorage$writeCacheUnsafe$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        CoroutineScope coroutineScope = (CoroutineScope) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            FileCacheStorage fileCacheStorage = this.m;
            fileCacheStorage.getClass();
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(new File((File) null, this.n)), 8192);
            ByteChannel byteChannel = this.o;
            try {
                BuildersKt.c(coroutineScope, null, null, new FileCacheStorage$writeCacheUnsafe$2$1$1(byteChannel, this.p, fileCacheStorage, null), 3);
                this.l = null;
                this.j = bufferedOutputStream2;
                this.k = 1;
                obj = WritingKt.a(byteChannel, bufferedOutputStream2, Long.MAX_VALUE, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bufferedOutputStream = bufferedOutputStream2;
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                throw th;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bufferedOutputStream = this.j;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    CloseableKt.a(bufferedOutputStream, th);
                    throw th3;
                }
            }
        }
        Long l = new Long(((Number) obj).longValue());
        CloseableKt.a(bufferedOutputStream, null);
        return l;
    }
}
