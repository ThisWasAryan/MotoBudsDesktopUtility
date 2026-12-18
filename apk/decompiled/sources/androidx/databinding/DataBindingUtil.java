package androidx.databinding;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DataBindingUtil {
    public static final DataBinderMapperImpl a;

    static {
        DataBinderMapperImpl dataBinderMapperImpl = new DataBinderMapperImpl();
        dataBinderMapperImpl.a = new HashSet();
        dataBinderMapperImpl.b = new CopyOnWriteArrayList();
        dataBinderMapperImpl.c = new CopyOnWriteArrayList();
        dataBinderMapperImpl.d(new com.motorola.motobuds.DataBinderMapperImpl());
        a = dataBinderMapperImpl;
    }

    public static ViewDataBinding a(DataBindingComponent dataBindingComponent, ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        int i3 = childCount - i;
        DataBinderMapperImpl dataBinderMapperImpl = a;
        if (i3 == 1) {
            return dataBinderMapperImpl.b(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i2);
        }
        View[] viewArr = new View[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            viewArr[i4] = viewGroup.getChildAt(i4 + i);
        }
        return dataBinderMapperImpl.c(dataBindingComponent, viewArr, i2);
    }

    public static ViewDataBinding b(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, DataBindingComponent dataBindingComponent) {
        boolean z2 = viewGroup != null && z;
        return z2 ? a(dataBindingComponent, viewGroup, z2 ? viewGroup.getChildCount() : 0, i) : a.b(dataBindingComponent, layoutInflater.inflate(i, viewGroup, z), i);
    }

    public static ViewDataBinding c(AppCompatActivity appCompatActivity, int i) {
        appCompatActivity.setContentView(i);
        return a(null, (ViewGroup) appCompatActivity.getWindow().getDecorView().findViewById(R.id.content), 0, i);
    }
}
