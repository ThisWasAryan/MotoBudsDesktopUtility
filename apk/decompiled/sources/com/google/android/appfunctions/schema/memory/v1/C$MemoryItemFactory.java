package com.google.android.appfunctions.schema.memory.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$DateTimeFactory;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.memory.v1.$MemoryItemFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/memory/v1/$MemoryItemFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/memory/v1/MemoryItem;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.memory.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$MemoryItemFactory implements AppFunctionSerializableFactory<MemoryItem> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final MemoryItem fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.memory.v1.MemoryItem");
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        String strQ = appFunctionDataWithSpec.q("id");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("title");
        String strQ3 = appFunctionDataWithSpec.q("summary");
        String strQ4 = appFunctionDataWithSpec.q("textContent");
        if (strQ4 == null) {
            j.m("Required value was null.");
            return null;
        }
        List listP = appFunctionDataWithSpec.p("keywords");
        if (listP == null) {
            listP = EmptyList.f;
        }
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("createdAt");
        if (appFunctionDataB == null) {
            j.m("Required value was null.");
            return null;
        }
        DateTime dateTimeFromAppFunctionData = c$DateTimeFactory.fromAppFunctionData(appFunctionDataB);
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("lastUpdatedAt");
        if (appFunctionDataB2 != null) {
            return new MemoryItem(strQ, strQ2, strQ3, strQ4, listP, dateTimeFromAppFunctionData, c$DateTimeFactory.fromAppFunctionData(appFunctionDataB2), appFunctionDataWithSpec.q("additionalMetadataJson"));
        }
        j.m("Required value was null.");
        return null;
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final /* bridge */ /* synthetic */ AppFunctionData.Builder getAppFunctionDataBuilder(@NotNull String str) {
        return super.getAppFunctionDataBuilder(str);
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final /* bridge */ /* synthetic */ AppFunctionData getAppFunctionDataWithSpec(@NotNull AppFunctionData appFunctionData, @NotNull String str) {
        return super.getAppFunctionDataWithSpec(appFunctionData, str);
    }

    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final AppFunctionData toAppFunctionData(@NonNull MemoryItem appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.memory.v1.MemoryItem");
        appFunctionDataBuilder.j("id", appFunctionSerializable.a);
        String str = appFunctionSerializable.b;
        if (str != null) {
            appFunctionDataBuilder.j("title", str);
        }
        String str2 = appFunctionSerializable.c;
        if (str2 != null) {
            appFunctionDataBuilder.j("summary", str2);
        }
        appFunctionDataBuilder.j("textContent", appFunctionSerializable.d);
        appFunctionDataBuilder.k("keywords", appFunctionSerializable.e);
        appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(appFunctionSerializable.f), "createdAt");
        appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(appFunctionSerializable.g), "lastUpdatedAt");
        String str3 = appFunctionSerializable.h;
        if (str3 != null) {
            appFunctionDataBuilder.j("additionalMetadataJson", str3);
        }
        return appFunctionDataBuilder.a();
    }
}
