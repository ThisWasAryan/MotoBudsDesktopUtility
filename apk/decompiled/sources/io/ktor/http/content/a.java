package io.ktor.http.content;

import defpackage.f1;
import defpackage.u;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ OutgoingContent g;

    public /* synthetic */ a(OutgoingContent outgoingContent, int i) {
        this.f = i;
        this.g = outgoingContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        int i2 = 2;
        OutgoingContent outgoingContent = this.g;
        switch (i) {
            case 0:
                CompressedReadChannelResponse compressedReadChannelResponse = (CompressedReadChannelResponse) outgoingContent;
                Headers.Companion companion = Headers.a;
                HeadersBuilder headersBuilder = new HeadersBuilder();
                OutgoingContent outgoingContent2 = compressedReadChannelResponse.a;
                Headers e = outgoingContent2.getE();
                f1 f1Var = new f1(4);
                e.getClass();
                e.d(new u(headersBuilder, i2, f1Var));
                headersBuilder.d("Content-Encoding", compressedReadChannelResponse.c.getName());
                String strC = outgoingContent2.getE().c("Vary");
                headersBuilder.d("Vary", strC != null ? strC.concat(", Accept-Encoding") : "Accept-Encoding");
                return headersBuilder.l();
            default:
                CompressedWriteChannelResponse compressedWriteChannelResponse = (CompressedWriteChannelResponse) outgoingContent;
                Headers.Companion companion2 = Headers.a;
                HeadersBuilder headersBuilder2 = new HeadersBuilder();
                OutgoingContent.WriteChannelContent writeChannelContent = compressedWriteChannelResponse.a;
                Headers e2 = writeChannelContent.getE();
                f1 f1Var2 = new f1(5);
                e2.getClass();
                e2.d(new u(headersBuilder2, i2, f1Var2));
                headersBuilder2.d("Content-Encoding", compressedWriteChannelResponse.b.getName());
                String strC2 = writeChannelContent.getE().c("Vary");
                headersBuilder2.d("Vary", strC2 != null ? strC2.concat(", Accept-Encoding") : "Accept-Encoding");
                return headersBuilder2.l();
        }
    }
}
