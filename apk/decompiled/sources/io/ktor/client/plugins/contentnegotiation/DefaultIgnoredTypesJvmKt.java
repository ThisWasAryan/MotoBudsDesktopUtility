package io.ktor.client.plugins.contentnegotiation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.InputStream;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-content-negotiation"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DefaultIgnoredTypesJvmKt {
    public static final LinkedHashSet a;

    static {
        KClass[] kClassArr = {Reflection.a(InputStream.class)};
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.e(1));
        ArraysKt.Q(kClassArr, linkedHashSet);
        a = linkedHashSet;
    }
}
