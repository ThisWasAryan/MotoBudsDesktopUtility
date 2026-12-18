package io.ktor.serialization.kotlinx;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.content.ChannelWriterContent;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.SourceByteReadChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lio/ktor/serialization/kotlinx/KotlinxSerializationExtension;", "", "ktor-serialization-kotlinx"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface KotlinxSerializationExtension {
    ChannelWriterContent a(ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj);

    Object b(Charset charset, TypeInfo typeInfo, SourceByteReadChannel sourceByteReadChannel, ContinuationImpl continuationImpl);
}
