package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {106}, m = "parseHeaders", v = 1)
final class HttpParserKt$parseHeaders$1 extends ContinuationImpl {
    public CharArrayBuilder i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CharArrayBuilder charArrayBuilder;
        this.j = obj;
        int i = this.k | Integer.MIN_VALUE;
        this.k = i;
        Set set = HttpParserKt.a;
        int i2 = i - Integer.MIN_VALUE;
        this.k = i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i2 == 0) {
            ResultKt.b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder();
            this.i = charArrayBuilder2;
            this.k = 1;
            Object objC = HttpParserKt.c(null, charArrayBuilder2, new MutableRange(), this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objC;
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = this.i;
            ResultKt.b(obj);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }
}
