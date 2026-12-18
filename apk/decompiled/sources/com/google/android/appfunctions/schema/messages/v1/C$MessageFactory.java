package com.google.android.appfunctions.schema.messages.v1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.C$DateTimeFactory;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.messages.v1.$MessageFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/messages/v1/$MessageFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/messages/v1/Message;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.messages.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$MessageFactory implements AppFunctionSerializableFactory<Message> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final Message fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.messages.v1.Message");
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        C$AttachmentFactory c$AttachmentFactory = new C$AttachmentFactory();
        String strQ = appFunctionDataWithSpec.q("id");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("messageType");
        if (strQ2 == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ3 = appFunctionDataWithSpec.q("body");
        if (strQ3 == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ4 = appFunctionDataWithSpec.q("senderId");
        if (strQ4 == null) {
            j.m("Required value was null.");
            return null;
        }
        List listP = appFunctionDataWithSpec.p("recipientsIds");
        List list = EmptyList.f;
        if (listP == null) {
            listP = list;
        }
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("dateSent");
        DateTime dateTimeFromAppFunctionData = appFunctionDataB != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB) : null;
        AppFunctionData appFunctionDataB2 = appFunctionDataWithSpec.b("dateReceived");
        DateTime dateTimeFromAppFunctionData2 = appFunctionDataB2 != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB2) : null;
        AppFunctionData appFunctionDataB3 = appFunctionDataWithSpec.b("dateRead");
        DateTime dateTimeFromAppFunctionData3 = appFunctionDataB3 != null ? c$DateTimeFactory.fromAppFunctionData(appFunctionDataB3) : null;
        ArrayList arrayListC = appFunctionDataWithSpec.c("messageAttachments");
        if (arrayListC != null) {
            list = arrayListC;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c$AttachmentFactory.fromAppFunctionData((AppFunctionData) it.next()));
        }
        return new Message(strQ, strQ2, strQ3, strQ4, listP, dateTimeFromAppFunctionData, dateTimeFromAppFunctionData2, dateTimeFromAppFunctionData3, arrayList);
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
    public final AppFunctionData toAppFunctionData(@NonNull Message appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$DateTimeFactory c$DateTimeFactory = new C$DateTimeFactory();
        C$AttachmentFactory c$AttachmentFactory = new C$AttachmentFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.messages.v1.Message");
        appFunctionDataBuilder.j("id", appFunctionSerializable.a);
        appFunctionDataBuilder.j("messageType", appFunctionSerializable.b);
        appFunctionDataBuilder.j("body", appFunctionSerializable.c);
        appFunctionDataBuilder.j("senderId", appFunctionSerializable.d);
        appFunctionDataBuilder.k("recipientsIds", appFunctionSerializable.e);
        DateTime dateTime = appFunctionSerializable.f;
        if (dateTime != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime), "dateSent");
        }
        DateTime dateTime2 = appFunctionSerializable.g;
        if (dateTime2 != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime2), "dateReceived");
        }
        DateTime dateTime3 = appFunctionSerializable.h;
        if (dateTime3 != null) {
            appFunctionDataBuilder.b(c$DateTimeFactory.toAppFunctionData(dateTime3), "dateRead");
        }
        ArrayList arrayList = appFunctionSerializable.i;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(c$AttachmentFactory.toAppFunctionData((Attachment) obj));
        }
        appFunctionDataBuilder.c("messageAttachments", arrayList2);
        return appFunctionDataBuilder.a();
    }
}
