package n2;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: l, reason: collision with root package name */
    private static final Interpolator f3739l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* renamed from: m, reason: collision with root package name */
    private static final Interpolator f3740m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* renamed from: n, reason: collision with root package name */
    private static final Interpolator f3741n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* renamed from: o, reason: collision with root package name */
    private static final Interpolator f3742o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    private final int f3743a;

    /* renamed from: b, reason: collision with root package name */
    private final a f3744b = new a();

    /* renamed from: c, reason: collision with root package name */
    private e2.e f3745c;

    /* renamed from: d, reason: collision with root package name */
    private e2.e f3746d;

    /* renamed from: e, reason: collision with root package name */
    private float f3747e;

    /* renamed from: f, reason: collision with root package name */
    private float f3748f;

    /* renamed from: g, reason: collision with root package name */
    private float f3749g;

    /* renamed from: h, reason: collision with root package name */
    private float f3750h;

    /* renamed from: i, reason: collision with root package name */
    private Object f3751i;

    /* renamed from: j, reason: collision with root package name */
    private ValueAnimator f3752j;

    /* renamed from: k, reason: collision with root package name */
    private ValueAnimator f3753k;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f3754a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f3755b = -1;

        /* renamed from: c, reason: collision with root package name */
        private e2.e f3756c = e2.e.f1916e;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3757d = false;

        /* renamed from: e, reason: collision with root package name */
        private Drawable f3758e = null;

        /* renamed from: f, reason: collision with root package name */
        private float f3759f = 0.0f;

        /* renamed from: g, reason: collision with root package name */
        private float f3760g = 0.0f;

        /* renamed from: h, reason: collision with root package name */
        private float f3761h = 1.0f;

        /* renamed from: i, reason: collision with root package name */
        private InterfaceC0072a f3762i;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: n2.b$a$a, reason: collision with other inner class name */
        interface InterfaceC0072a {
            void a(int i5);

            void b(float f5);

            void c(Drawable drawable);

            void d(float f5);

            void e(float f5);

            void f(int i5);

            void g(e2.e eVar);

            void h(boolean z4);
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(int i5) {
            if (this.f3754a != i5) {
                this.f3754a = i5;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.a(i5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f5) {
            if (this.f3761h != f5) {
                this.f3761h = f5;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.d(f5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Drawable drawable) {
            this.f3758e = drawable;
            InterfaceC0072a interfaceC0072a = this.f3762i;
            if (interfaceC0072a != null) {
                interfaceC0072a.c(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(int i5) {
            if (this.f3755b != i5) {
                this.f3755b = i5;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.f(i5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(e2.e eVar) {
            if (this.f3756c.equals(eVar)) {
                return;
            }
            this.f3756c = eVar;
            InterfaceC0072a interfaceC0072a = this.f3762i;
            if (interfaceC0072a != null) {
                interfaceC0072a.g(eVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(float f5) {
            if (this.f3759f != f5) {
                this.f3759f = f5;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.b(f5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(float f5) {
            if (this.f3760g != f5) {
                this.f3760g = f5;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.e(f5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(boolean z4) {
            if (this.f3757d != z4) {
                this.f3757d = z4;
                InterfaceC0072a interfaceC0072a = this.f3762i;
                if (interfaceC0072a != null) {
                    interfaceC0072a.h(z4);
                }
            }
        }

        float k() {
            return this.f3761h;
        }

        Drawable l() {
            return this.f3758e;
        }

        int m() {
            return this.f3755b;
        }

        e2.e n() {
            return this.f3756c;
        }

        float o() {
            return this.f3759f;
        }

        float p() {
            return this.f3760g;
        }

        int q() {
            return this.f3754a;
        }

        boolean r() {
            return this.f3757d;
        }

        void t(InterfaceC0072a interfaceC0072a) {
            if (this.f3762i != null && interfaceC0072a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f3762i = interfaceC0072a;
        }
    }

    public b(int i5) {
        e2.e eVar = e2.e.f1916e;
        this.f3745c = eVar;
        this.f3746d = eVar;
        this.f3747e = 1.0f;
        this.f3748f = 1.0f;
        this.f3749g = 1.0f;
        this.f3750h = 1.0f;
        this.f3751i = null;
        this.f3752j = null;
        this.f3753k = null;
        if (i5 == 1 || i5 == 2 || i5 == 4 || i5 == 8) {
            this.f3743a = i5;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i5);
    }

    private void m() {
        this.f3744b.s(this.f3747e * this.f3748f);
    }

    private void n() {
        float f5 = this.f3750h * this.f3749g;
        int i5 = this.f3743a;
        if (i5 == 1) {
            this.f3744b.x((-(1.0f - f5)) * r1.f3754a);
            return;
        }
        if (i5 == 2) {
            this.f3744b.y((-(1.0f - f5)) * r1.f3755b);
        } else if (i5 == 4) {
            this.f3744b.x((1.0f - f5) * r1.f3754a);
        } else {
            if (i5 != 8) {
                return;
            }
            this.f3744b.y((1.0f - f5) * r1.f3755b);
        }
    }

    abstract void a(int i5);

    e2.e b(e2.e eVar, e2.e eVar2, e2.e eVar3) {
        this.f3745c = eVar;
        this.f3746d = eVar2;
        this.f3744b.w(eVar3);
        return o();
    }

    a c() {
        return this.f3744b;
    }

    Object d() {
        return this.f3751i;
    }

    public int e() {
        return this.f3743a;
    }

    abstract boolean g();

    void h(Object obj) {
        this.f3751i = obj;
    }

    void i(Drawable drawable) {
        this.f3744b.u(drawable);
    }

    void j(float f5) {
        this.f3747e = f5;
        m();
    }

    void k(float f5) {
        this.f3749g = f5;
        n();
    }

    void l(boolean z4) {
        this.f3744b.z(z4);
    }

    e2.e o() {
        int i5;
        e2.e eVarC = e2.e.f1916e;
        int i6 = this.f3743a;
        if (i6 == 1) {
            i5 = this.f3745c.f1917a;
            this.f3744b.A(f(this.f3746d.f1917a));
            if (g()) {
                eVarC = e2.e.c(f(i5), 0, 0, 0);
            }
        } else if (i6 == 2) {
            i5 = this.f3745c.f1918b;
            this.f3744b.v(f(this.f3746d.f1918b));
            if (g()) {
                eVarC = e2.e.c(0, f(i5), 0, 0);
            }
        } else if (i6 == 4) {
            i5 = this.f3745c.f1919c;
            this.f3744b.A(f(this.f3746d.f1919c));
            if (g()) {
                eVarC = e2.e.c(0, 0, f(i5), 0);
            }
        } else if (i6 != 8) {
            i5 = 0;
        } else {
            i5 = this.f3745c.f1920d;
            this.f3744b.v(f(this.f3746d.f1920d));
            if (g()) {
                eVarC = e2.e.c(0, 0, 0, f(i5));
            }
        }
        l(i5 > 0);
        j(i5 > 0 ? 1.0f : 0.0f);
        k(i5 > 0 ? 1.0f : 0.0f);
        return eVarC;
    }

    int f(int i5) {
        return i5;
    }
}
