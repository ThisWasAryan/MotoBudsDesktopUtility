package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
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
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$logRequestBody$4", f = "Logging.kt", l = {753}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class LoggingKt$Logging$2$logRequestBody$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Charset j;
    public int k;
    public final /* synthetic */ ByteChannel l;
    public final /* synthetic */ Charset m;
    public final /* synthetic */ StringBuilder n;
    public final /* synthetic */ HttpClientCallLogger o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$logRequestBody$4(ByteChannel byteChannel, Charset charset, StringBuilder sb, HttpClientCallLogger httpClientCallLogger, Continuation continuation) {
        super(2, continuation);
        this.l = byteChannel;
        this.m = charset;
        this.n = sb;
        this.o = httpClientCallLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoggingKt$Logging$2$logRequestBody$4(this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoggingKt$Logging$2$logRequestBody$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Charset charset;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        String strA = null;
        HttpClientCallLogger httpClientCallLogger = this.o;
        StringBuilder sb = this.n;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                try {
                    ByteChannel byteChannel = this.l;
                    Charset charset2 = this.m;
                    this.j = charset2;
                    this.k = 1;
                    obj = ByteReadChannelOperationsKt.y(byteChannel, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    charset = charset2;
                } catch (Throwable th) {
                    httpClientCallLogger.c(sb.toString());
                    httpClientCallLogger.a();
                    throw th;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                charset = this.j;
                ResultKt.b(obj);
            }
            strA = StringsKt.a((Source) obj, charset, 2);
        } catch (Throwable unused) {
        }
        if (strA == null) {
            strA = "[request body omitted]";
        }
        sb.append("BODY START");
        sb.append('\n');
        sb.append(strA);
        sb.append('\n');
        sb.append("BODY END");
        httpClientCallLogger.c(sb.toString());
        httpClientCallLogger.a();
        return Unit.a;
    }
}
