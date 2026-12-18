package defpackage;

import com.motorola.otalib.cdsservice.webdataobjects.WebRequest;
import com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayload;
import com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayloadType;
import com.motorola.otalib.cdsservice.webdataobjects.WebResponse;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class td implements Function0 {
    public final /* synthetic */ int f;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                WebRequest.Companion companion = WebRequest.Companion;
                StringSerializer stringSerializer = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer, stringSerializer);
            case 1:
                WebRequestPayload.Companion companion2 = WebRequestPayload.Companion;
                return WebRequestPayloadType.Companion.serializer();
            case 2:
                WebRequestPayloadType[] webRequestPayloadTypeArrValues = WebRequestPayloadType.values();
                webRequestPayloadTypeArrValues.getClass();
                return new EnumSerializer("com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayloadType", webRequestPayloadTypeArrValues);
            default:
                WebResponse.Companion companion3 = WebResponse.Companion;
                StringSerializer stringSerializer2 = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer2, stringSerializer2);
        }
    }
}
