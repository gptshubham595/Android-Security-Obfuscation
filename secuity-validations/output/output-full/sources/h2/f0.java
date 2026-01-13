package h2;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class f0 extends m0 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f1382i = false;

    /* renamed from: j, reason: collision with root package name */
    public static Method f1383j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f1384k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f1385l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f1386m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f1387c;

    /* renamed from: d, reason: collision with root package name */
    public c2.b[] f1388d;

    /* renamed from: e, reason: collision with root package name */
    public c2.b f1389e;

    /* renamed from: f, reason: collision with root package name */
    public q0 f1390f;

    /* renamed from: g, reason: collision with root package name */
    public c2.b f1391g;

    /* renamed from: h, reason: collision with root package name */
    public int f1392h;

    public f0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var);
        this.f1389e = null;
        this.f1387c = windowInsets;
    }

    public static boolean A(int i4, int i5) {
        return (i4 & 6) == (i5 & 6);
    }

    private c2.b t(int i4, boolean z4) {
        c2.b bVarA = c2.b.f972e;
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                bVarA = c2.b.a(bVarA, u(i5, z4));
            }
        }
        return bVarA;
    }

    private c2.b v() {
        q0 q0Var = this.f1390f;
        return q0Var != null ? q0Var.f1419a.i() : c2.b.f972e;
    }

    private c2.b w(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f1382i) {
            y();
        }
        Method method = f1383j;
        if (method != null && f1384k != null && f1385l != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f1385l.get(f1386m.get(objInvoke));
                if (rect != null) {
                    return c2.b.c(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
        }
        return null;
    }

    private static void y() throws ClassNotFoundException, SecurityException {
        try {
            f1383j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f1384k = cls;
            f1385l = cls.getDeclaredField("mVisibleInsets");
            f1386m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f1385l.setAccessible(true);
            f1386m.setAccessible(true);
        } catch (ReflectiveOperationException e4) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
        }
        f1382i = true;
    }

    @Override // h2.m0
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        c2.b bVarW = w(view);
        if (bVarW == null) {
            bVarW = c2.b.f972e;
        }
        z(bVarW);
    }

    @Override // h2.m0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Objects.equals(this.f1391g, f0Var.f1391g) && A(this.f1392h, f0Var.f1392h);
    }

    @Override // h2.m0
    public c2.b f(int i4) {
        return t(i4, false);
    }

    @Override // h2.m0
    public c2.b g(int i4) {
        return t(i4, true);
    }

    @Override // h2.m0
    public final c2.b k() {
        if (this.f1389e == null) {
            WindowInsets windowInsets = this.f1387c;
            this.f1389e = c2.b.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f1389e;
    }

    @Override // h2.m0
    public boolean n() {
        return this.f1387c.isRound();
    }

    @Override // h2.m0
    public boolean o(int i4) {
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0 && !x(i5)) {
                return false;
            }
        }
        return true;
    }

    @Override // h2.m0
    public void p(c2.b[] bVarArr) {
        this.f1388d = bVarArr;
    }

    @Override // h2.m0
    public void q(q0 q0Var) {
        this.f1390f = q0Var;
    }

    @Override // h2.m0
    public void s(int i4) {
        this.f1392h = i4;
    }

    public c2.b u(int i4, boolean z4) {
        c2.b bVarI;
        int i5;
        c2.b bVar = c2.b.f972e;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 8) {
                    c2.b[] bVarArr = this.f1388d;
                    bVarI = bVarArr != null ? bVarArr[r3.a.C(8)] : null;
                    if (bVarI != null) {
                        return bVarI;
                    }
                    c2.b bVarK = k();
                    c2.b bVarV = v();
                    int i6 = bVarK.f976d;
                    if (i6 > bVarV.f976d) {
                        return c2.b.c(0, 0, 0, i6);
                    }
                    c2.b bVar2 = this.f1391g;
                    if (bVar2 != null && !bVar2.equals(bVar) && (i5 = this.f1391g.f976d) > bVarV.f976d) {
                        return c2.b.c(0, 0, 0, i5);
                    }
                } else {
                    if (i4 == 16) {
                        return j();
                    }
                    if (i4 == 32) {
                        return h();
                    }
                    if (i4 == 64) {
                        return l();
                    }
                    if (i4 == 128) {
                        q0 q0Var = this.f1390f;
                        c cVarE = q0Var != null ? q0Var.f1419a.e() : e();
                        if (cVarE != null) {
                            int i7 = Build.VERSION.SDK_INT;
                            return c2.b.c(i7 >= 28 ? d2.a.e(cVarE.f1376a) : 0, i7 >= 28 ? d2.a.g(cVarE.f1376a) : 0, i7 >= 28 ? d2.a.f(cVarE.f1376a) : 0, i7 >= 28 ? d2.a.d(cVarE.f1376a) : 0);
                        }
                    }
                }
            } else {
                if (z4) {
                    c2.b bVarV2 = v();
                    c2.b bVarI2 = i();
                    return c2.b.c(Math.max(bVarV2.f973a, bVarI2.f973a), 0, Math.max(bVarV2.f975c, bVarI2.f975c), Math.max(bVarV2.f976d, bVarI2.f976d));
                }
                if ((this.f1392h & 2) == 0) {
                    c2.b bVarK2 = k();
                    q0 q0Var2 = this.f1390f;
                    bVarI = q0Var2 != null ? q0Var2.f1419a.i() : null;
                    int iMin = bVarK2.f976d;
                    if (bVarI != null) {
                        iMin = Math.min(iMin, bVarI.f976d);
                    }
                    return c2.b.c(bVarK2.f973a, 0, bVarK2.f975c, iMin);
                }
            }
        } else {
            if (z4) {
                return c2.b.c(0, Math.max(v().f974b, k().f974b), 0, 0);
            }
            if ((this.f1392h & 4) == 0) {
                return c2.b.c(0, k().f974b, 0, 0);
            }
        }
        return bVar;
    }

    public boolean x(int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 8 && i4 != 128) {
                return true;
            }
        }
        return !u(i4, false).equals(c2.b.f972e);
    }

    public void z(c2.b bVar) {
        this.f1391g = bVar;
    }
}
