package io.ktor.client.plugins.contentnegotiation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypeMatcher;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.kotlinx.KotlinxSerializationConverter;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/contentnegotiation/ContentNegotiationConfig;", "Lio/ktor/serialization/Configuration;", "ConverterRegistration", "ktor-client-content-negotiation"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ContentNegotiationConfig implements Configuration {
    public final LinkedHashSet a = CollectionsKt.n0(SetsKt.c(DefaultIgnoredTypesJvmKt.a, ContentNegotiationKt.b));
    public final ArrayList b = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/contentnegotiation/ContentNegotiationConfig$ConverterRegistration;", "", "ktor-client-content-negotiation"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class ConverterRegistration {
        public final KotlinxSerializationConverter a;
        public final ContentType b;
        public final ContentTypeMatcher c;

        public ConverterRegistration(KotlinxSerializationConverter kotlinxSerializationConverter, ContentType contentType, ContentTypeMatcher contentTypeMatcher) {
            contentType.getClass();
            this.a = kotlinxSerializationConverter;
            this.b = contentType;
            this.c = contentTypeMatcher;
        }
    }
}
