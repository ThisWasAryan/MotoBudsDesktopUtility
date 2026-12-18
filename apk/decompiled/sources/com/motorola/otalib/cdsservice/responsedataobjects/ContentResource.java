package com.motorola.otalib.cdsservice.responsedataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.t3;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B-\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0012R*\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u0013\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR0\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u001f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResource;", "", "<init>", "()V", "", "url", "Lkotlinx/serialization/json/JsonObject;", "headers", "", "tags", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;)V", "", "seen0", "mUrl", "mHeaders", "mTags", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "getMUrl", "()Ljava/lang/String;", "setMUrl", "(Ljava/lang/String;)V", "getMUrl$annotations", "Lkotlinx/serialization/json/JsonObject;", "getMHeaders", "()Lkotlinx/serialization/json/JsonObject;", "setMHeaders", "(Lkotlinx/serialization/json/JsonObject;)V", "getMHeaders$annotations", "Ljava/util/List;", "getMTags", "()Ljava/util/List;", "setMTags", "(Ljava/util/List;)V", "getMTags$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class ContentResource {

    @Nullable
    private JsonObject mHeaders;

    @Nullable
    private List<String> mTags;

    @Nullable
    private String mUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.a(LazyThreadSafetyMode.f, new t3(12))};

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResource$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResource;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<ContentResource> serializer() {
            return ContentResource$$serializer.a;
        }
    }

    public /* synthetic */ ContentResource(int i, String str, JsonObject jsonObject, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mUrl = null;
        } else {
            this.mUrl = str;
        }
        if ((i & 2) == 0) {
            this.mHeaders = null;
        } else {
            this.mHeaders = jsonObject;
        }
        if ((i & 4) == 0) {
            this.mTags = null;
        } else {
            this.mTags = list;
        }
    }

    public static final /* synthetic */ void b(ContentResource contentResource, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || contentResource.mUrl != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, contentResource.mUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResource.mHeaders != null) {
            compositeEncoder.l(serialDescriptor, 1, JsonObjectSerializer.a, contentResource.mHeaders);
        }
        if (!compositeEncoder.E(serialDescriptor) && contentResource.mTags == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 2, (SerializationStrategy) lazyArr[2].getValue(), contentResource.mTags);
    }

    public ContentResource() {
    }

    public ContentResource(@Nullable String str, @Nullable JsonObject jsonObject, @Nullable List<String> list) {
        this.mUrl = str;
        this.mHeaders = jsonObject;
        this.mTags = list;
    }
}
