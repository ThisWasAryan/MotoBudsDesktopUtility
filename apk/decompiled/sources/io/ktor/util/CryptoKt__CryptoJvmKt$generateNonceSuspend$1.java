package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.CryptoKt__CryptoJvmKt", f = "CryptoJvm.kt", l = {68, 75, 77}, m = "generateNonceSuspend", v = 1)
final class CryptoKt__CryptoJvmKt$generateNonceSuspend$1 extends ContinuationImpl {
    public int i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        int i2;
        this.j = obj;
        int i3 = (this.k | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.k = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i3 == 0) {
            ResultKt.b(obj);
            ((JobSupport) NonceKt.h).start();
            BufferedChannel bufferedChannel = NonceKt.g;
            this.i = 0;
            this.k = 1;
            obj = bufferedChannel.n(this);
            if (obj != coroutineSingletons) {
                i = 0;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            i = this.i;
            ResultKt.b(obj);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.i;
            ResultKt.b(obj);
        }
        return ((String) obj).substring(0, i2);
        String str = (String) obj;
        if (str.length() >= i) {
            return str.substring(0, i);
        }
        if (i <= 32) {
            BufferedChannel bufferedChannel2 = NonceKt.g;
            this.i = i;
            this.k = 2;
            obj = bufferedChannel2.n(this);
            if (obj != coroutineSingletons) {
                i2 = i;
                return ((String) obj).substring(0, i2);
            }
        } else {
            this.i = i;
            this.k = 3;
            Object objA = CryptoKt__CryptoJvmKt.a(str, i, this);
            if (objA != coroutineSingletons) {
                return objA;
            }
        }
        return coroutineSingletons;
    }
}
