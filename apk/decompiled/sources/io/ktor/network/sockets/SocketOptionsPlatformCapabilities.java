package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.SocketOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/network/sockets/SocketOptionsPlatformCapabilities;", "", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SocketOptionsPlatformCapabilities {
    public static final Map a;

    static {
        Map linkedHashMap;
        try {
            Field[] fields = Class.forName("java.net.StandardSocketOptions").getFields();
            if (fields != null) {
                ArrayList arrayList = new ArrayList();
                for (Field field : fields) {
                    int modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                        arrayList.add(field);
                    }
                }
                int iE = MapsKt.e(CollectionsKt.o(arrayList, 10));
                if (iE < 16) {
                    iE = 16;
                }
                linkedHashMap = new LinkedHashMap(iE);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String name = ((Field) obj).getName();
                    name.getClass();
                    linkedHashMap.put(name, obj);
                }
            } else {
                linkedHashMap = EmptyMap.f;
            }
        } catch (Throwable unused) {
            linkedHashMap = EmptyMap.f;
        }
        a = linkedHashMap;
        try {
            Class<?> cls = Class.forName("java.nio.channels.SocketChannel");
            Method[] methods = cls.getMethods();
            methods.getClass();
            for (Method method : methods) {
                int modifiers2 = method.getModifiers();
                if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && Intrinsics.a(method.getName(), "setOption") && method.getParameterTypes().length == 2 && Intrinsics.a(method.getReturnType(), cls) && Intrinsics.a(method.getParameterTypes()[0], SocketOption.class) && Intrinsics.a(method.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused2) {
            break;
        }
        try {
            Class<?> cls2 = Class.forName("java.nio.channels.ServerSocketChannel");
            Method[] methods2 = cls2.getMethods();
            methods2.getClass();
            for (Method method2 : methods2) {
                int modifiers3 = method2.getModifiers();
                if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && Intrinsics.a(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && Intrinsics.a(method2.getReturnType(), cls2) && Intrinsics.a(method2.getParameterTypes()[0], SocketOption.class) && Intrinsics.a(method2.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused3) {
            break;
        }
        try {
            Class<?> cls3 = Class.forName("java.nio.channels.DatagramChannel");
            Method[] methods3 = cls3.getMethods();
            methods3.getClass();
            for (Method method3 : methods3) {
                int modifiers4 = method3.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && Intrinsics.a(method3.getName(), "setOption") && method3.getParameterTypes().length == 2 && Intrinsics.a(method3.getReturnType(), cls3) && Intrinsics.a(method3.getParameterTypes()[0], SocketOption.class) && Intrinsics.a(method3.getParameterTypes()[1], Object.class)) {
                    return;
                }
            }
        } catch (Throwable unused4) {
        }
    }
}
