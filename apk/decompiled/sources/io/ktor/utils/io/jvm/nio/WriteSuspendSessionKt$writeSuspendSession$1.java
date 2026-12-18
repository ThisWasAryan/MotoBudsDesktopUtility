package io.ktor.utils.io.jvm.nio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", l = {43, DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER, DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER}, m = "writeSuspendSession", v = 1)
final class WriteSuspendSessionKt$writeSuspendSession$1 extends ContinuationImpl {
    public Throwable i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.j = obj;
        int i = (this.k | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.k = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                throw null;
            }
            if (i == 1) {
                ResultKt.b(obj);
                this.k = 2;
                throw null;
            }
            if (i == 2) {
                ResultKt.b(obj);
                return Unit.a;
            }
            if (i != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Throwable th = this.i;
            ResultKt.b(obj);
            throw th;
        } catch (Throwable th2) {
            this.i = th2;
            this.k = 3;
            throw null;
        }
    }
}
