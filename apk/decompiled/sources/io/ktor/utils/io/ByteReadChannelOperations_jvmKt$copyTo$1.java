package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {217, 221}, m = "copyTo", v = 1)
final class ByteReadChannelOperations_jvmKt$copyTo$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public Ref.LongRef j;
    public Function1 k;
    public ByteReadChannel l;
    public Function1 m;
    public long n;
    public /* synthetic */ Object o;
    public int p;

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007d -> B:25:0x007f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j;
        Function1 function1;
        Ref.LongRef longRef;
        ByteReadChannel byteReadChannel;
        Function1 function2;
        ByteReadChannel byteReadChannel2;
        Throwable thC;
        this.o = obj;
        int i = this.p | Integer.MIN_VALUE;
        this.p = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.p = i - Integer.MIN_VALUE;
        } else {
            this = new ByteReadChannelOperations_jvmKt$copyTo$1(this);
        }
        Object objE = this.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.p;
        if (i2 == 0) {
            ResultKt.b(objE);
            throw null;
        }
        if (i2 == 1) {
            j = this.n;
            Function1 function3 = this.m;
            ByteReadChannel byteReadChannel3 = this.l;
            function1 = this.k;
            longRef = this.j;
            byteReadChannel = this.i;
            ResultKt.b(objE);
            if (!((Boolean) objE).booleanValue()) {
                throw new EOFException("Not enough bytes available: required 0 but " + ByteReadChannelOperationsKt.g(byteReadChannel3) + " available");
            }
            ByteReadPacketExtensions_jvmKt.a(byteReadChannel3.getD(), function3);
            function2 = function1;
            byteReadChannel2 = byteReadChannel;
            if (longRef.f < j || byteReadChannel2.f()) {
                thC = byteReadChannel2.c();
                if (thC == null) {
                    return new Long(longRef.f);
                }
                throw thC;
            }
            this.i = byteReadChannel2;
            this.j = longRef;
            this.k = function2;
            this.l = byteReadChannel2;
            this.m = function2;
            this.n = j;
            this.p = 2;
            objE = byteReadChannel2.e(1, this);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            function1 = function2;
            byteReadChannel = byteReadChannel2;
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.n;
            function2 = this.m;
            byteReadChannel2 = this.l;
            function1 = this.k;
            longRef = this.j;
            byteReadChannel = this.i;
            ResultKt.b(objE);
        }
        if (((Boolean) objE).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.a(byteReadChannel2.getD(), function2);
        }
        function2 = function1;
        byteReadChannel2 = byteReadChannel;
        if (longRef.f < j) {
        }
        thC = byteReadChannel2.c();
        if (thC == null) {
            return new Long(longRef.f);
        }
        throw thC;
    }
}
