package com.google.android.appfunctions.schema.persons.v1;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.internal.AppFunctionSerializableFactory;
import androidx.appfunctions.internal.serializableproxies.C$UriFactory;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.google.android.appfunctions.schema.persons.v1.$PersonFactory, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/google/android/appfunctions/schema/persons/v1/$PersonFactory", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "Lcom/google/android/appfunctions/schema/persons/v1/Person;", "<init>", "()V", "fromAppFunctionData", "appFunctionData", "Landroidx/appfunctions/AppFunctionData;", "toAppFunctionData", "appFunctionSerializable", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.persons.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class C$PersonFactory implements AppFunctionSerializableFactory<Person> {
    @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory
    @NotNull
    public final Person fromAppFunctionData(@NonNull AppFunctionData appFunctionData) {
        appFunctionData.getClass();
        AppFunctionData appFunctionDataWithSpec = super.getAppFunctionDataWithSpec(appFunctionData, "com.google.android.appfunctions.schema.persons.v1.Person");
        C$PersonPhoneNumberFactory c$PersonPhoneNumberFactory = new C$PersonPhoneNumberFactory();
        C$PersonEmailAddressFactory c$PersonEmailAddressFactory = new C$PersonEmailAddressFactory();
        C$UriFactory c$UriFactory = new C$UriFactory();
        String strQ = appFunctionDataWithSpec.q("id");
        if (strQ == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ2 = appFunctionDataWithSpec.q("displayName");
        if (strQ2 == null) {
            j.m("Required value was null.");
            return null;
        }
        String strQ3 = appFunctionDataWithSpec.q("givenName");
        String strQ4 = appFunctionDataWithSpec.q("middleName");
        String strQ5 = appFunctionDataWithSpec.q("familyName");
        AppFunctionData appFunctionDataB = appFunctionDataWithSpec.b("externalUri");
        Uri uriFromAppFunctionData = appFunctionDataB != null ? c$UriFactory.fromAppFunctionData(appFunctionDataB) : null;
        Iterable iterableC = appFunctionDataWithSpec.c("phoneNumbers");
        Iterable iterable = EmptyList.f;
        if (iterableC == null) {
            iterableC = iterable;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(c$PersonPhoneNumberFactory.fromAppFunctionData((AppFunctionData) it.next()));
        }
        ArrayList arrayListC = appFunctionDataWithSpec.c("emailAddresses");
        if (arrayListC != null) {
            iterable = arrayListC;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c$PersonEmailAddressFactory.fromAppFunctionData((AppFunctionData) it2.next()));
        }
        return new Person(strQ, strQ2, strQ3, strQ4, strQ5, uriFromAppFunctionData, arrayList, arrayList2);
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
    public final AppFunctionData toAppFunctionData(@NonNull Person appFunctionSerializable) {
        appFunctionSerializable.getClass();
        C$PersonPhoneNumberFactory c$PersonPhoneNumberFactory = new C$PersonPhoneNumberFactory();
        C$PersonEmailAddressFactory c$PersonEmailAddressFactory = new C$PersonEmailAddressFactory();
        C$UriFactory c$UriFactory = new C$UriFactory();
        AppFunctionData.Builder appFunctionDataBuilder = super.getAppFunctionDataBuilder("com.google.android.appfunctions.schema.persons.v1.Person");
        appFunctionDataBuilder.j("id", appFunctionSerializable.a);
        appFunctionDataBuilder.j("displayName", appFunctionSerializable.b);
        String str = appFunctionSerializable.c;
        if (str != null) {
            appFunctionDataBuilder.j("givenName", str);
        }
        String str2 = appFunctionSerializable.d;
        if (str2 != null) {
            appFunctionDataBuilder.j("middleName", str2);
        }
        String str3 = appFunctionSerializable.e;
        if (str3 != null) {
            appFunctionDataBuilder.j("familyName", str3);
        }
        Uri uri = appFunctionSerializable.f;
        if (uri != null) {
            appFunctionDataBuilder.b(c$UriFactory.toAppFunctionData(uri), "externalUri");
        }
        ArrayList arrayList = appFunctionSerializable.g;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(c$PersonPhoneNumberFactory.toAppFunctionData((PersonPhoneNumber) obj));
        }
        appFunctionDataBuilder.c("phoneNumbers", arrayList2);
        ArrayList arrayList3 = appFunctionSerializable.h;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.o(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            arrayList4.add(c$PersonEmailAddressFactory.toAppFunctionData((PersonEmailAddress) obj2));
        }
        appFunctionDataBuilder.c("emailAddresses", arrayList4);
        return appFunctionDataBuilder.a();
    }
}
