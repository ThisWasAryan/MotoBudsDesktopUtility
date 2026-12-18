package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.LineEnding;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {81, 90}, m = "parseResponse", v = 1)
final class HttpParserKt$parseResponse$1 extends ContinuationImpl {
    public CharArrayBuilder i;
    public MutableRange j;
    public String k;
    public Object l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:7:0x0021, B:29:0x0095, B:31:0x0099, B:32:0x009e), top: B:40:0x0021 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CharArrayBuilder charArrayBuilder;
        MutableRange mutableRange;
        Object objT;
        Throwable th;
        CharArrayBuilder charArrayBuilder2;
        String str;
        CharSequence charSequence;
        HttpHeadersMap httpHeadersMap;
        this.m = obj;
        int i = this.n | Integer.MIN_VALUE;
        this.n = i;
        Set set = HttpParserKt.a;
        int i2 = i - Integer.MIN_VALUE;
        this.n = i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i2 == 0) {
            ResultKt.b(obj);
            charArrayBuilder = new CharArrayBuilder();
            mutableRange = new MutableRange();
            try {
                this.i = charArrayBuilder;
                this.j = mutableRange;
                this.n = 1;
                objT = ByteReadChannelOperationsKt.t(null, charArrayBuilder, 8192L, LineEnding.f, this);
                if (objT == coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                CharArrayBuilder charArrayBuilder3 = charArrayBuilder;
                th = th2;
                charArrayBuilder2 = charArrayBuilder3;
                charArrayBuilder2.h();
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charSequence = (CharSequence) this.l;
            str = this.k;
            charArrayBuilder2 = this.i;
            try {
                ResultKt.b(obj);
                httpHeadersMap = (HttpHeadersMap) obj;
                if (httpHeadersMap == null) {
                    httpHeadersMap = new HttpHeadersMap(charArrayBuilder2);
                }
                return new Response(str, charSequence, httpHeadersMap, charArrayBuilder2);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder2.h();
                throw th;
            }
        }
        mutableRange = this.j;
        CharArrayBuilder charArrayBuilder4 = this.i;
        try {
            ResultKt.b(obj);
            objT = obj;
            charArrayBuilder = charArrayBuilder4;
        } catch (Throwable th4) {
            th = th4;
            charArrayBuilder2 = charArrayBuilder4;
            charArrayBuilder2.h();
            throw th;
        }
        if (((Number) objT).longValue() == -1) {
            return null;
        }
        mutableRange.b = charArrayBuilder.l;
        String strF = HttpParserKt.f(charArrayBuilder, mutableRange);
        HttpParserKt.e(charArrayBuilder, mutableRange);
        TokenizerKt.b(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, mutableRange.b);
        mutableRange.a = mutableRange.b;
        this.i = charArrayBuilder;
        this.j = null;
        this.k = strF;
        this.l = charSequenceSubSequence;
        this.n = 2;
        Object objC = HttpParserKt.c(null, charArrayBuilder, mutableRange, this);
        if (objC != coroutineSingletons) {
            CharArrayBuilder charArrayBuilder5 = charArrayBuilder;
            obj = objC;
            charArrayBuilder2 = charArrayBuilder5;
            str = strF;
            charSequence = charSequenceSubSequence;
            httpHeadersMap = (HttpHeadersMap) obj;
            if (httpHeadersMap == null) {
                httpHeadersMap = new HttpHeadersMap(charArrayBuilder2);
            }
            return new Response(str, charSequence, httpHeadersMap, charArrayBuilder2);
        }
        return coroutineSingletons;
    }
}
