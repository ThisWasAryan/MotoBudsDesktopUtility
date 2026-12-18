package com.motorola.otalib.main.checkUpdate.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.t3;
import defpackage.wa;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\"!B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/builders/ContentResource;", "", "", "url", "", "size", "md5", "version", "", "tags", "", "headers", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "J", "c", "()J", "b", "f", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ContentResource {

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private final Map<String, String> headers;

    @Nullable
    private final String md5;
    private final long size;

    @Nullable
    private final List<String> tags;

    @Nullable
    private final String url;

    @Nullable
    private final String version;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/builders/ContentResource$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/checkUpdate/builders/ContentResource;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<ContentResource> serializer() {
            return ContentResource$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        $childSerializers = new Lazy[]{null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new t3(11)), LazyKt.a(lazyThreadSafetyMode, new t3(13))};
    }

    public /* synthetic */ ContentResource(int i, String str, long j, String str2, String str3, List list, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.url = null;
        } else {
            this.url = str;
        }
        if ((i & 2) == 0) {
            this.size = 0L;
        } else {
            this.size = j;
        }
        if ((i & 4) == 0) {
            this.md5 = null;
        } else {
            this.md5 = str2;
        }
        if ((i & 8) == 0) {
            this.version = null;
        } else {
            this.version = str3;
        }
        if ((i & 16) == 0) {
            this.tags = null;
        } else {
            this.tags = list;
        }
        if ((i & 32) == 0) {
            this.headers = null;
        } else {
            this.headers = map;
        }
    }

    public static final /* synthetic */ void g(ContentResource contentResource, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || contentResource.url != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, contentResource.url);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResource.size != 0) {
            compositeEncoder.D(serialDescriptor, 1, contentResource.size);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResource.md5 != null) {
            compositeEncoder.l(serialDescriptor, 2, StringSerializer.a, contentResource.md5);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResource.version != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, contentResource.version);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResource.tags != null) {
            compositeEncoder.l(serialDescriptor, 4, (SerializationStrategy) lazyArr[4].getValue(), contentResource.tags);
        }
        if (!compositeEncoder.E(serialDescriptor) && contentResource.headers == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 5, (SerializationStrategy) lazyArr[5].getValue(), contentResource.headers);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentResource)) {
            return false;
        }
        ContentResource contentResource = (ContentResource) obj;
        return Intrinsics.a(this.url, contentResource.url) && this.size == contentResource.size && Intrinsics.a(this.md5, contentResource.md5) && Intrinsics.a(this.version, contentResource.version) && Intrinsics.a(this.tags, contentResource.tags) && Intrinsics.a(this.headers, contentResource.headers);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final int hashCode() {
        String str = this.url;
        int iB = l.b((str == null ? 0 : str.hashCode()) * 31, 31, this.size);
        String str2 = this.md5;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.tags;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.headers;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        String str = this.url;
        long j = this.size;
        String str2 = this.md5;
        String str3 = this.version;
        List<String> list = this.tags;
        Map<String, String> map = this.headers;
        StringBuilder sb = new StringBuilder("ContentResource(url=");
        sb.append(str);
        sb.append(", size=");
        sb.append(j);
        wa.o(sb, ", md5=", str2, ", version=", str3);
        sb.append(", tags=");
        sb.append(list);
        sb.append(", headers=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }

    public ContentResource() {
        this((String) null, 0L, (String) null, (String) null, (List) null, (Map) null, 63, (DefaultConstructorMarker) null);
    }

    public ContentResource(@Nullable String str, long j, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable Map<String, String> map) {
        this.url = str;
        this.size = j;
        this.md5 = str2;
        this.version = str3;
        this.tags = list;
        this.headers = map;
    }

    public /* synthetic */ ContentResource(String str, long j, String str2, String str3, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : map);
    }
}
