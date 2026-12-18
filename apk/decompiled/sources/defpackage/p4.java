package defpackage;

import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteChannelCtorKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p4 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ OutgoingContent g;

    public /* synthetic */ p4(OutgoingContent outgoingContent, int i) {
        this.f = i;
        this.g = outgoingContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        OutgoingContent outgoingContent = this.g;
        switch (i) {
            case 0:
                return ((OutgoingContent.ReadChannelContent) outgoingContent).e();
            case 1:
                return ByteChannelCtorKt.a(((OutgoingContent.ByteArrayContent) outgoingContent).e());
            default:
                return ((OutgoingContent.ReadChannelContent) outgoingContent).e();
        }
    }
}
