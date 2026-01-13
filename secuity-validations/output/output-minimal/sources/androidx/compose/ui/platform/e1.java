package androidx.compose.ui.platform;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Rect;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e1 implements b1 {

    /* renamed from: b, reason: collision with root package name */
    public static final e1 f618b = new e1();

    private e1() {
    }

    @Override // androidx.compose.ui.platform.b1
    public Rect a(Activity activity) throws Exception {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            v3.n.c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
            return new Rect((Rect) objInvoke);
        } catch (Exception e5) {
            if ((e5 instanceof NoSuchFieldException) || (e5 instanceof NoSuchMethodException) || (e5 instanceof IllegalAccessException) || (e5 instanceof InvocationTargetException)) {
                return d1.f591b.a(activity);
            }
            throw e5;
        }
    }
}
