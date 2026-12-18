package io.ktor.utils.io;

import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {204, 208}, m = "read", v = 1)
@SourceDebugExtension
final class ByteReadChannelOperations_jvmKt$read$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public int j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        int i = (this.j | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.j = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 2;
            ByteReadChannel.Companion companion = ByteReadChannel.a;
            throw null;
        }
        if (i == 1) {
            ResultKt.b(obj);
            if (((Boolean) obj).booleanValue()) {
                throw null;
            }
            ByteReadChannelOperationsKt.g(null);
            throw null;
        }
        if (i != 2) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        if (((Boolean) obj).booleanValue()) {
            throw null;
        }
        return Unit.a;
    }
}
