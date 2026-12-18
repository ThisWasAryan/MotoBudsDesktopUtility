package com.motorola.motobuds.dolby.dolbytuningprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.Xml;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import defpackage.j;
import defpackage.l;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/dolby/dolbytuningprovider/DolbyContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "DolbyProviderEntryPoint", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DolbyContentProvider extends ContentProvider {
    public final String f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/dolby/dolbytuningprovider/DolbyContentProvider$DolbyProviderEntryPoint;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @InstallIn
    @EntryPoint
    public interface DolbyProviderEntryPoint {
        BudsFeatureManager a();
    }

    public DolbyContentProvider() {
        boolean z = Logger.a;
        this.f = Logger.Companion.a();
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException(l.j("Delete not supported by ", this.f));
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null && StringsKt.t(lastPathSegment, ".xml", false)) {
            return "text/xml";
        }
        if (lastPathSegment == null || !StringsKt.t(lastPathSegment, ".json", false)) {
            return null;
        }
        return "application/json";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException(l.j("Insert not supported by ", this.f));
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        Context applicationContext;
        uri.getClass();
        str.getClass();
        String str2 = this.f;
        Log.d(str2, "openFile called with URI: " + uri + ", mode: " + str);
        if (!str.equals("r") && !StringsKt.m(str, "read", true)) {
            Log.w(str2, "Unsupported mode: " + str + ". Only read-only access is allowed.");
            j.x(l.k("Unsupported mode: ", str, ". Only read-only access is allowed."));
            return null;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            Log.w(str2, "File name is null for URI: " + uri);
            throw new FileNotFoundException("File name is null in URI");
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        int i = 0;
        if (StringsKt.S(lastPathSegment, "dax-moto_", false) && StringsKt.t(lastPathSegment, ".xml", false)) {
            try {
                String strConcat = "dolbytuning/".concat(lastPathSegment);
                File file = new File(contextRequireContext.getCacheDir(), lastPathSegment);
                Log.d(str2, "Attempting to copy asset '" + strConcat + "' to cache file '" + file.getAbsolutePath() + "'");
                InputStream inputStreamOpen = contextRequireContext.getAssets().open(strConcat);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        inputStreamOpen.getClass();
                        ByteStreamsKt.a(inputStreamOpen, fileOutputStream);
                        fileOutputStream.close();
                        inputStreamOpen.close();
                        Log.d(str2, "Successfully copied asset to cache: ".concat(lastPathSegment));
                        return ParcelFileDescriptor.open(file, 268435456);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.a(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            } catch (FileNotFoundException e) {
                Log.e(str2, "Asset file not found: " + lastPathSegment + " in 'dolbytuning/' folder", e);
                throw new FileNotFoundException(l.l("Asset file not found: ", lastPathSegment, ". Original error: ", e.getMessage()));
            } catch (IOException e2) {
                Log.e(str2, "IOException while processing asset file: ".concat(lastPathSegment), e2);
                throw new FileNotFoundException(l.l("Failed to open or process asset file: ", lastPathSegment, ". Cause: ", e2.getMessage()));
            }
        }
        if (!lastPathSegment.equals("uuids.xml")) {
            Log.w(str2, "Invalid or unsupported file name requested: ".concat(lastPathSegment));
            throw new FileNotFoundException("Invalid or unsupported file name: ".concat(lastPathSegment));
        }
        try {
            Log.d(str2, "Generating uuids.xml from BudsFeatureManager");
            Context context = getContext();
            if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                throw new IllegalStateException("Context is null");
            }
            Iterable iterableC = ((DolbyProviderEntryPoint) EntryPointAccessors.a(applicationContext, DolbyProviderEntryPoint.class)).a().c();
            if (iterableC == null) {
                iterableC = EmptyList.f;
            }
            StringWriter stringWriter = new StringWriter();
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag("", "tws_uuids");
            xmlSerializerNewSerializer.attribute("", "version", "2");
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableC) {
                String dolbyTuningName = ((DeviceVariation) obj).getDolbyTuningName();
                if (dolbyTuningName != null && dolbyTuningName.length() != 0) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                Context context2 = contextRequireContext;
                String modelId = ((DeviceVariation) obj2).getModelId();
                Object obj3 = linkedHashMap.get(modelId);
                if (obj3 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    linkedHashMap.put(modelId, arrayList2);
                    obj3 = arrayList2;
                }
                ((List) obj3).add(obj2);
                stringWriter = stringWriter;
                contextRequireContext = context2;
            }
            Context context3 = contextRequireContext;
            StringWriter stringWriter2 = stringWriter;
            for (List list : linkedHashMap.values()) {
                String dolbyTuningName2 = ((DeviceVariation) CollectionsKt.w(list)).getDolbyTuningName();
                dolbyTuningName2.getClass();
                xmlSerializerNewSerializer.startTag("", "tws");
                xmlSerializerNewSerializer.attribute("", "device_name", dolbyTuningName2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    CollectionsKt.i(arrayList3, ((DeviceVariation) it.next()).getUuids());
                }
                for (String str3 : CollectionsKt.k0(CollectionsKt.n0(arrayList3))) {
                    xmlSerializerNewSerializer.startTag("", "uuid");
                    xmlSerializerNewSerializer.attribute("", "value", str3);
                    xmlSerializerNewSerializer.endTag("", "uuid");
                }
                xmlSerializerNewSerializer.endTag("", "tws");
            }
            xmlSerializerNewSerializer.endTag("", "tws_uuids");
            xmlSerializerNewSerializer.endDocument();
            String string = stringWriter2.toString();
            string.getClass();
            File file2 = new File(context3.getCacheDir(), "uuids.xml");
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                byte[] bytes = string.getBytes(Charsets.a);
                bytes.getClass();
                fileOutputStream2.write(bytes);
                fileOutputStream2.close();
                Log.d(str2, "Successfully generated and saved uuids.xml to cache");
                return ParcelFileDescriptor.open(file2, 268435456);
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.a(fileOutputStream2, th5);
                    throw th6;
                }
            }
        } catch (Exception e3) {
            Log.e(str2, "Error generating dynamic uuids.xml for ".concat(lastPathSegment), e3);
            throw new FileNotFoundException(l.l("Failed to generate dynamic uuids.xml: ", lastPathSegment, ". Cause: ", e3.getMessage()));
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        throw new UnsupportedOperationException(l.j("Query not supported by ", this.f));
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException(l.j("Update not supported by ", this.f));
    }
}
