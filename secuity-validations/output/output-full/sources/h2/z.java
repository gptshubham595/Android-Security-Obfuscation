package h2;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z extends e0 {

    /* renamed from: d, reason: collision with root package name */
    public static Field f1445d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f1446e = false;

    /* renamed from: f, reason: collision with root package name */
    public static Constructor f1447f = null;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f1448g = false;

    /* renamed from: c, reason: collision with root package name */
    public WindowInsets f1449c;

    public z() {
        this.f1449c = h();
    }

    private static WindowInsets h() {
        if (!f1446e) {
            try {
                f1445d = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
            }
            f1446e = true;
        }
        Field field = f1445d;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
            }
        }
        if (!f1448g) {
            try {
                f1447f = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
            }
            f1448g = true;
        }
        Constructor constructor = f1447f;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
            }
        }
        return null;
    }

    @Override // h2.e0
    public q0 b() {
        a();
        q0 q0VarB = q0.b(null, this.f1449c);
        c2.b[] bVarArr = this.f1381b;
        m0 m0Var = q0VarB.f1419a;
        m0Var.p(bVarArr);
        m0Var.r(null);
        return q0VarB;
    }

    @Override // h2.e0
    public void f(c2.b bVar) {
        WindowInsets windowInsets = this.f1449c;
        if (windowInsets != null) {
            this.f1449c = windowInsets.replaceSystemWindowInsets(bVar.f973a, bVar.f974b, bVar.f975c, bVar.f976d);
        }
    }

    public z(q0 q0Var) {
        super(q0Var);
        this.f1449c = q0Var.a();
    }
}
