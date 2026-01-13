package p0;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f4055a = new s0();

    /* renamed from: b, reason: collision with root package name */
    private static Method f4056b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f4057c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f4058d;

    private s0() {
    }

    public final void a(Canvas canvas, boolean z4) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            v0.f4067a.a(canvas, z4);
            return;
        }
        if (!f4058d) {
            try {
                if (i5 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f4056b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f4057c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f4056b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f4057c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f4056b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f4057c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f4058d = true;
        }
        if (z4) {
            try {
                Method method4 = f4056b;
                if (method4 != null) {
                    v3.n.b(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z4 || (method = f4057c) == null) {
            return;
        }
        v3.n.b(method);
        method.invoke(canvas, null);
    }
}
