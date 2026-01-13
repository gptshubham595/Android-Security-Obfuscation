package k2;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f3211b;

    /* renamed from: a, reason: collision with root package name */
    private final o f3212a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class d extends c {
        d() {
        }

        @Override // k2.c0.g
        void c(int i5, e2.e eVar) {
            this.f3220c.setInsets(q.a(i5), eVar.f());
        }

        d(c0 c0Var) {
            super(c0Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class e extends d {
        e() {
        }

        e(c0 c0Var) {
            super(c0Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class f extends e {
        f() {
        }

        @Override // k2.c0.d, k2.c0.g
        void c(int i5, e2.e eVar) {
            this.f3220c.setInsets(r.a(i5), eVar.f());
        }

        f(c0 c0Var) {
            super(c0Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class g {

        /* renamed from: a, reason: collision with root package name */
        private final c0 f3221a;

        /* renamed from: b, reason: collision with root package name */
        e2.e[] f3222b;

        g() {
            this(new c0((c0) null));
        }

        protected final void a() {
            e2.e[] eVarArr = this.f3222b;
            if (eVarArr != null) {
                e2.e eVarF = eVarArr[p.d(1)];
                e2.e eVarF2 = this.f3222b[p.d(2)];
                if (eVarF2 == null) {
                    eVarF2 = this.f3221a.f(2);
                }
                if (eVarF == null) {
                    eVarF = this.f3221a.f(1);
                }
                f(e2.e.a(eVarF, eVarF2));
                e2.e eVar = this.f3222b[p.d(16)];
                if (eVar != null) {
                    e(eVar);
                }
                e2.e eVar2 = this.f3222b[p.d(32)];
                if (eVar2 != null) {
                    d(eVar2);
                }
                e2.e eVar3 = this.f3222b[p.d(64)];
                if (eVar3 != null) {
                    g(eVar3);
                }
            }
        }

        abstract c0 b();

        void c(int i5, e2.e eVar) {
            if (this.f3222b == null) {
                this.f3222b = new e2.e[10];
            }
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    this.f3222b[p.d(i6)] = eVar;
                }
            }
        }

        abstract void f(e2.e eVar);

        g(c0 c0Var) {
            this.f3221a = c0Var;
        }

        void d(e2.e eVar) {
        }

        void e(e2.e eVar) {
        }

        void g(e2.e eVar) {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class j extends i {
        j(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // k2.c0.o
        c0 a() {
            return c0.q(this.f3228c.consumeDisplayCutout());
        }

        @Override // k2.c0.h, k2.c0.o
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.f3228c, jVar.f3228c) && Objects.equals(this.f3232g, jVar.f3232g) && h.B(this.f3233h, jVar.f3233h);
        }

        @Override // k2.c0.o
        k2.c f() {
            return k2.c.g(this.f3228c.getDisplayCutout());
        }

        @Override // k2.c0.o
        public int hashCode() {
            return this.f3228c.hashCode();
        }

        j(c0 c0Var, j jVar) {
            super(c0Var, jVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class l extends k {

        /* renamed from: r, reason: collision with root package name */
        static final c0 f3238r = c0.q(WindowInsets.CONSUMED);

        l(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // k2.c0.h, k2.c0.o
        public e2.e g(int i5) {
            return e2.e.e(this.f3228c.getInsets(q.a(i5)));
        }

        @Override // k2.c0.h, k2.c0.o
        public e2.e h(int i5) {
            return e2.e.e(this.f3228c.getInsetsIgnoringVisibility(q.a(i5)));
        }

        @Override // k2.c0.h, k2.c0.o
        public boolean p(int i5) {
            return this.f3228c.isVisible(q.a(i5));
        }

        l(c0 c0Var, l lVar) {
            super(c0Var, lVar);
        }

        @Override // k2.c0.h, k2.c0.o
        final void d(View view) {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class m extends l {
        m(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        m(c0 c0Var, m mVar) {
            super(c0Var, mVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class n extends m {

        /* renamed from: s, reason: collision with root package name */
        static final c0 f3239s = c0.q(WindowInsets.CONSUMED);

        n(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // k2.c0.l, k2.c0.h, k2.c0.o
        public e2.e g(int i5) {
            return e2.e.e(this.f3228c.getInsets(r.a(i5)));
        }

        @Override // k2.c0.l, k2.c0.h, k2.c0.o
        public e2.e h(int i5) {
            return e2.e.e(this.f3228c.getInsetsIgnoringVisibility(r.a(i5)));
        }

        @Override // k2.c0.l, k2.c0.h, k2.c0.o
        public boolean p(int i5) {
            return this.f3228c.isVisible(r.a(i5));
        }

        n(c0 c0Var, n nVar) {
            super(c0Var, nVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class p {
        public static int a() {
            return 4;
        }

        public static int b() {
            return 128;
        }

        public static int c() {
            return 8;
        }

        static int d(int i5) {
            if (i5 == 1) {
                return 0;
            }
            if (i5 == 2) {
                return 1;
            }
            if (i5 == 4) {
                return 2;
            }
            if (i5 == 8) {
                return 3;
            }
            if (i5 == 16) {
                return 4;
            }
            if (i5 == 32) {
                return 5;
            }
            if (i5 == 64) {
                return 6;
            }
            if (i5 == 128) {
                return 7;
            }
            if (i5 == 256) {
                return 8;
            }
            if (i5 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i5);
        }

        public static int e() {
            return 32;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 519;
        }

        public static int i() {
            return 16;
        }

        public static int j() {
            return 64;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class q {
        static int a(int i5) {
            int iStatusBars;
            int i6 = 0;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i5 & i7) != 0) {
                    if (i7 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i7 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i7 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i7 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i7 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i7 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i7 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i7 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i6 |= iStatusBars;
                }
            }
            return i6;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class r {
        static int a(int i5) {
            int iStatusBars;
            int i6 = 0;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i5 & i7) != 0) {
                    if (i7 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i7 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i7 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i7 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i7 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i7 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i7 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i7 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i7 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i6 |= iStatusBars;
                }
            }
            return i6;
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            f3211b = n.f3239s;
        } else if (i5 >= 30) {
            f3211b = l.f3238r;
        } else {
            f3211b = o.f3240b;
        }
    }

    private c0(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            this.f3212a = new n(this, windowInsets);
            return;
        }
        if (i5 >= 31) {
            this.f3212a = new m(this, windowInsets);
            return;
        }
        if (i5 >= 30) {
            this.f3212a = new l(this, windowInsets);
            return;
        }
        if (i5 >= 29) {
            this.f3212a = new k(this, windowInsets);
        } else if (i5 >= 28) {
            this.f3212a = new j(this, windowInsets);
        } else {
            this.f3212a = new i(this, windowInsets);
        }
    }

    static e2.e i(e2.e eVar, int i5, int i6, int i7, int i8) {
        int iMax = Math.max(0, eVar.f1917a - i5);
        int iMax2 = Math.max(0, eVar.f1918b - i6);
        int iMax3 = Math.max(0, eVar.f1919c - i7);
        int iMax4 = Math.max(0, eVar.f1920d - i8);
        return (iMax == i5 && iMax2 == i6 && iMax3 == i7 && iMax4 == i8) ? eVar : e2.e.c(iMax, iMax2, iMax3, iMax4);
    }

    public static c0 q(WindowInsets windowInsets) {
        return r(windowInsets, null);
    }

    public static c0 r(WindowInsets windowInsets, View view) {
        c0 c0Var = new c0((WindowInsets) j2.c.c(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c0Var.m(k2.k.g(view));
            c0Var.d(view.getRootView());
            c0Var.o(view.getWindowSystemUiVisibility());
        }
        return c0Var;
    }

    public c0 a() {
        return this.f3212a.a();
    }

    public c0 b() {
        return this.f3212a.b();
    }

    public c0 c() {
        return this.f3212a.c();
    }

    void d(View view) {
        this.f3212a.d(view);
    }

    public k2.c e() {
        return this.f3212a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            return j2.b.a(this.f3212a, ((c0) obj).f3212a);
        }
        return false;
    }

    public e2.e f(int i5) {
        return this.f3212a.g(i5);
    }

    public e2.e g(int i5) {
        return this.f3212a.h(i5);
    }

    public e2.e h() {
        return this.f3212a.j();
    }

    public int hashCode() {
        o oVar = this.f3212a;
        if (oVar == null) {
            return 0;
        }
        return oVar.hashCode();
    }

    public boolean j(int i5) {
        return this.f3212a.p(i5);
    }

    void k(e2.e[] eVarArr) {
        this.f3212a.q(eVarArr);
    }

    void l(e2.e eVar) {
        this.f3212a.r(eVar);
    }

    void m(c0 c0Var) {
        this.f3212a.s(c0Var);
    }

    void n(e2.e eVar) {
        this.f3212a.t(eVar);
    }

    void o(int i5) {
        this.f3212a.u(i5);
    }

    public WindowInsets p() {
        o oVar = this.f3212a;
        if (oVar instanceof h) {
            return ((h) oVar).f3228c;
        }
        return null;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b extends g {

        /* renamed from: e, reason: collision with root package name */
        private static Field f3214e = null;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f3215f = false;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f3216g = null;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f3217h = false;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f3218c;

        /* renamed from: d, reason: collision with root package name */
        private e2.e f3219d;

        b() {
            this.f3218c = h();
        }

        private static WindowInsets h() {
            if (!f3215f) {
                try {
                    f3214e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
                }
                f3215f = true;
            }
            Field field = f3214e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
                }
            }
            if (!f3217h) {
                try {
                    f3216g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
                }
                f3217h = true;
            }
            Constructor constructor = f3216g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
                }
            }
            return null;
        }

        @Override // k2.c0.g
        c0 b() {
            a();
            c0 c0VarQ = c0.q(this.f3218c);
            c0VarQ.k(this.f3222b);
            c0VarQ.n(this.f3219d);
            return c0VarQ;
        }

        @Override // k2.c0.g
        void f(e2.e eVar) {
            WindowInsets windowInsets = this.f3218c;
            if (windowInsets != null) {
                this.f3218c = windowInsets.replaceSystemWindowInsets(eVar.f1917a, eVar.f1918b, eVar.f1919c, eVar.f1920d);
            }
        }

        b(c0 c0Var) {
            super(c0Var);
            this.f3218c = c0Var.p();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c extends g {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f3220c;

        c() {
            this.f3220c = j0.a();
        }

        @Override // k2.c0.g
        c0 b() {
            a();
            c0 c0VarQ = c0.q(this.f3220c.build());
            c0VarQ.k(this.f3222b);
            return c0VarQ;
        }

        @Override // k2.c0.g
        void d(e2.e eVar) {
            this.f3220c.setMandatorySystemGestureInsets(eVar.f());
        }

        @Override // k2.c0.g
        void e(e2.e eVar) {
            this.f3220c.setSystemGestureInsets(eVar.f());
        }

        @Override // k2.c0.g
        void f(e2.e eVar) {
            this.f3220c.setSystemWindowInsets(eVar.f());
        }

        @Override // k2.c0.g
        void g(e2.e eVar) {
            this.f3220c.setTappableElementInsets(eVar.f());
        }

        c(c0 c0Var) {
            WindowInsets.Builder builderA;
            super(c0Var);
            WindowInsets windowInsetsP = c0Var.p();
            if (windowInsetsP != null) {
                builderA = i0.a(windowInsetsP);
            } else {
                builderA = j0.a();
            }
            this.f3220c = builderA;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class i extends h {

        /* renamed from: n, reason: collision with root package name */
        private e2.e f3234n;

        i(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.f3234n = null;
        }

        @Override // k2.c0.o
        c0 b() {
            return c0.q(this.f3228c.consumeStableInsets());
        }

        @Override // k2.c0.o
        c0 c() {
            return c0.q(this.f3228c.consumeSystemWindowInsets());
        }

        @Override // k2.c0.o
        final e2.e j() {
            if (this.f3234n == null) {
                this.f3234n = e2.e.c(this.f3228c.getStableInsetLeft(), this.f3228c.getStableInsetTop(), this.f3228c.getStableInsetRight(), this.f3228c.getStableInsetBottom());
            }
            return this.f3234n;
        }

        @Override // k2.c0.o
        boolean n() {
            return this.f3228c.isConsumed();
        }

        @Override // k2.c0.o
        public void t(e2.e eVar) {
            this.f3234n = eVar;
        }

        i(c0 c0Var, i iVar) {
            super(c0Var, iVar);
            this.f3234n = null;
            this.f3234n = iVar.f3234n;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class h extends o {

        /* renamed from: i, reason: collision with root package name */
        private static boolean f3223i = false;

        /* renamed from: j, reason: collision with root package name */
        private static Method f3224j;

        /* renamed from: k, reason: collision with root package name */
        private static Class f3225k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f3226l;

        /* renamed from: m, reason: collision with root package name */
        private static Field f3227m;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f3228c;

        /* renamed from: d, reason: collision with root package name */
        private e2.e[] f3229d;

        /* renamed from: e, reason: collision with root package name */
        private e2.e f3230e;

        /* renamed from: f, reason: collision with root package name */
        private c0 f3231f;

        /* renamed from: g, reason: collision with root package name */
        e2.e f3232g;

        /* renamed from: h, reason: collision with root package name */
        int f3233h;

        h(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var);
            this.f3230e = null;
            this.f3228c = windowInsets;
        }

        private static void A() throws ClassNotFoundException, SecurityException {
            try {
                f3224j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3225k = cls;
                f3226l = cls.getDeclaredField("mVisibleInsets");
                f3227m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3226l.setAccessible(true);
                f3227m.setAccessible(true);
            } catch (ReflectiveOperationException e5) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
            }
            f3223i = true;
        }

        static boolean B(int i5, int i6) {
            return (i5 & 6) == (i6 & 6);
        }

        private e2.e v(int i5, boolean z4) {
            e2.e eVarA = e2.e.f1916e;
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    eVarA = e2.e.a(eVarA, w(i6, z4));
                }
            }
            return eVarA;
        }

        private e2.e x() {
            c0 c0Var = this.f3231f;
            return c0Var != null ? c0Var.h() : e2.e.f1916e;
        }

        private e2.e y(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f3223i) {
                A();
            }
            Method method = f3224j;
            if (method != null && f3225k != null && f3226l != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3226l.get(f3227m.get(objInvoke));
                    if (rect != null) {
                        return e2.e.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e5) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
                }
            }
            return null;
        }

        @Override // k2.c0.o
        void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            e2.e eVarY = y(view);
            if (eVarY == null) {
                eVarY = e2.e.f1916e;
            }
            r(eVarY);
        }

        @Override // k2.c0.o
        void e(c0 c0Var) {
            c0Var.m(this.f3231f);
            c0Var.l(this.f3232g);
            c0Var.o(this.f3233h);
        }

        @Override // k2.c0.o
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f3232g, hVar.f3232g) && B(this.f3233h, hVar.f3233h);
        }

        @Override // k2.c0.o
        public e2.e g(int i5) {
            return v(i5, false);
        }

        @Override // k2.c0.o
        public e2.e h(int i5) {
            return v(i5, true);
        }

        @Override // k2.c0.o
        final e2.e l() {
            if (this.f3230e == null) {
                this.f3230e = e2.e.c(this.f3228c.getSystemWindowInsetLeft(), this.f3228c.getSystemWindowInsetTop(), this.f3228c.getSystemWindowInsetRight(), this.f3228c.getSystemWindowInsetBottom());
            }
            return this.f3230e;
        }

        @Override // k2.c0.o
        boolean o() {
            return this.f3228c.isRound();
        }

        @Override // k2.c0.o
        boolean p(int i5) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0 && !z(i6)) {
                    return false;
                }
            }
            return true;
        }

        @Override // k2.c0.o
        public void q(e2.e[] eVarArr) {
            this.f3229d = eVarArr;
        }

        @Override // k2.c0.o
        void r(e2.e eVar) {
            this.f3232g = eVar;
        }

        @Override // k2.c0.o
        void s(c0 c0Var) {
            this.f3231f = c0Var;
        }

        @Override // k2.c0.o
        void u(int i5) {
            this.f3233h = i5;
        }

        protected e2.e w(int i5, boolean z4) {
            e2.e eVarH;
            int i6;
            if (i5 == 1) {
                return z4 ? e2.e.c(0, Math.max(x().f1918b, l().f1918b), 0, 0) : (this.f3233h & 4) != 0 ? e2.e.f1916e : e2.e.c(0, l().f1918b, 0, 0);
            }
            if (i5 == 2) {
                if (z4) {
                    e2.e eVarX = x();
                    e2.e eVarJ = j();
                    return e2.e.c(Math.max(eVarX.f1917a, eVarJ.f1917a), 0, Math.max(eVarX.f1919c, eVarJ.f1919c), Math.max(eVarX.f1920d, eVarJ.f1920d));
                }
                if ((this.f3233h & 2) != 0) {
                    return e2.e.f1916e;
                }
                e2.e eVarL = l();
                c0 c0Var = this.f3231f;
                eVarH = c0Var != null ? c0Var.h() : null;
                int iMin = eVarL.f1920d;
                if (eVarH != null) {
                    iMin = Math.min(iMin, eVarH.f1920d);
                }
                return e2.e.c(eVarL.f1917a, 0, eVarL.f1919c, iMin);
            }
            if (i5 != 8) {
                if (i5 == 16) {
                    return k();
                }
                if (i5 == 32) {
                    return i();
                }
                if (i5 == 64) {
                    return m();
                }
                if (i5 != 128) {
                    return e2.e.f1916e;
                }
                c0 c0Var2 = this.f3231f;
                k2.c cVarE = c0Var2 != null ? c0Var2.e() : f();
                return cVarE != null ? e2.e.c(cVarE.c(), cVarE.e(), cVarE.d(), cVarE.b()) : e2.e.f1916e;
            }
            e2.e[] eVarArr = this.f3229d;
            eVarH = eVarArr != null ? eVarArr[p.d(8)] : null;
            if (eVarH != null) {
                return eVarH;
            }
            e2.e eVarL2 = l();
            e2.e eVarX2 = x();
            int i7 = eVarL2.f1920d;
            if (i7 > eVarX2.f1920d) {
                return e2.e.c(0, 0, 0, i7);
            }
            e2.e eVar = this.f3232g;
            return (eVar == null || eVar.equals(e2.e.f1916e) || (i6 = this.f3232g.f1920d) <= eVarX2.f1920d) ? e2.e.f1916e : e2.e.c(0, 0, 0, i6);
        }

        protected boolean z(int i5) {
            if (i5 != 1 && i5 != 2) {
                if (i5 == 4) {
                    return false;
                }
                if (i5 != 8 && i5 != 128) {
                    return true;
                }
            }
            return !w(i5, false).equals(e2.e.f1916e);
        }

        h(c0 c0Var, h hVar) {
            this(c0Var, new WindowInsets(hVar.f3228c));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class k extends j {

        /* renamed from: o, reason: collision with root package name */
        private e2.e f3235o;

        /* renamed from: p, reason: collision with root package name */
        private e2.e f3236p;

        /* renamed from: q, reason: collision with root package name */
        private e2.e f3237q;

        k(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.f3235o = null;
            this.f3236p = null;
            this.f3237q = null;
        }

        @Override // k2.c0.o
        e2.e i() {
            if (this.f3236p == null) {
                this.f3236p = e2.e.e(this.f3228c.getMandatorySystemGestureInsets());
            }
            return this.f3236p;
        }

        @Override // k2.c0.o
        e2.e k() {
            if (this.f3235o == null) {
                this.f3235o = e2.e.e(this.f3228c.getSystemGestureInsets());
            }
            return this.f3235o;
        }

        @Override // k2.c0.o
        e2.e m() {
            if (this.f3237q == null) {
                this.f3237q = e2.e.e(this.f3228c.getTappableElementInsets());
            }
            return this.f3237q;
        }

        k(c0 c0Var, k kVar) {
            super(c0Var, kVar);
            this.f3235o = null;
            this.f3236p = null;
            this.f3237q = null;
        }

        @Override // k2.c0.i, k2.c0.o
        public void t(e2.e eVar) {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final g f3213a;

        public a() {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                this.f3213a = new f();
                return;
            }
            if (i5 >= 31) {
                this.f3213a = new e();
                return;
            }
            if (i5 >= 30) {
                this.f3213a = new d();
            } else if (i5 >= 29) {
                this.f3213a = new c();
            } else {
                this.f3213a = new b();
            }
        }

        public c0 a() {
            return this.f3213a.b();
        }

        public a b(int i5, e2.e eVar) {
            this.f3213a.c(i5, eVar);
            return this;
        }

        public a(c0 c0Var) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                this.f3213a = new f(c0Var);
                return;
            }
            if (i5 >= 31) {
                this.f3213a = new e(c0Var);
                return;
            }
            if (i5 >= 30) {
                this.f3213a = new d(c0Var);
            } else if (i5 >= 29) {
                this.f3213a = new c(c0Var);
            } else {
                this.f3213a = new b(c0Var);
            }
        }
    }

    public c0(c0 c0Var) {
        if (c0Var != null) {
            o oVar = c0Var.f3212a;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34 && (oVar instanceof n)) {
                this.f3212a = new n(this, (n) oVar);
            } else if (i5 >= 31 && (oVar instanceof m)) {
                this.f3212a = new m(this, (m) oVar);
            } else if (i5 >= 30 && (oVar instanceof l)) {
                this.f3212a = new l(this, (l) oVar);
            } else if (i5 >= 29 && (oVar instanceof k)) {
                this.f3212a = new k(this, (k) oVar);
            } else if (i5 >= 28 && (oVar instanceof j)) {
                this.f3212a = new j(this, (j) oVar);
            } else if (oVar instanceof i) {
                this.f3212a = new i(this, (i) oVar);
            } else if (oVar instanceof h) {
                this.f3212a = new h(this, (h) oVar);
            } else {
                this.f3212a = new o(this);
            }
            oVar.e(this);
            return;
        }
        this.f3212a = new o(this);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class o {

        /* renamed from: b, reason: collision with root package name */
        static final c0 f3240b = new a().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final c0 f3241a;

        o(c0 c0Var) {
            this.f3241a = c0Var;
        }

        c0 a() {
            return this.f3241a;
        }

        c0 b() {
            return this.f3241a;
        }

        c0 c() {
            return this.f3241a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return o() == oVar.o() && n() == oVar.n() && j2.b.a(l(), oVar.l()) && j2.b.a(j(), oVar.j()) && j2.b.a(f(), oVar.f());
        }

        k2.c f() {
            return null;
        }

        e2.e g(int i5) {
            return e2.e.f1916e;
        }

        e2.e h(int i5) {
            if ((i5 & 8) == 0) {
                return e2.e.f1916e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return j2.b.b(Boolean.valueOf(o()), Boolean.valueOf(n()), l(), j(), f());
        }

        e2.e i() {
            return l();
        }

        e2.e j() {
            return e2.e.f1916e;
        }

        e2.e k() {
            return l();
        }

        e2.e l() {
            return e2.e.f1916e;
        }

        e2.e m() {
            return l();
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i5) {
            return true;
        }

        void d(View view) {
        }

        void e(c0 c0Var) {
        }

        public void q(e2.e[] eVarArr) {
        }

        void r(e2.e eVar) {
        }

        void s(c0 c0Var) {
        }

        public void t(e2.e eVar) {
        }

        void u(int i5) {
        }
    }
}
