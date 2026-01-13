package k2;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    private final g f3246a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a extends g {

        /* renamed from: a, reason: collision with root package name */
        protected final Window f3247a;

        /* renamed from: b, reason: collision with root package name */
        private final i f3248b;

        a(Window window, i iVar) {
            this.f3247a = window;
            this.f3248b = iVar;
        }

        protected void c(int i5) {
            View decorView = this.f3247a.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        }

        protected void d(int i5) {
            this.f3247a.addFlags(i5);
        }

        protected void e(int i5) {
            View decorView = this.f3247a.getDecorView();
            decorView.setSystemUiVisibility((~i5) & decorView.getSystemUiVisibility());
        }

        protected void f(int i5) {
            this.f3247a.clearFlags(i5);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b extends a {
        b(Window window, i iVar) {
            super(window, iVar);
        }

        @Override // k2.d1.g
        public void b(boolean z4) {
            if (!z4) {
                e(8192);
                return;
            }
            f(67108864);
            d(Integer.MIN_VALUE);
            c(8192);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c extends b {
        c(Window window, i iVar) {
            super(window, iVar);
        }

        @Override // k2.d1.g
        public void a(boolean z4) {
            if (!z4) {
                e(16);
                return;
            }
            f(134217728);
            d(Integer.MIN_VALUE);
            c(16);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class e extends d {
        e(Window window, d1 d1Var, i iVar) {
            super(window, d1Var, iVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class f extends e {
        f(Window window, d1 d1Var, i iVar) {
            super(window, d1Var, iVar);
        }
    }

    public d1(Window window, View view) {
        i iVar = new i(view);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            this.f3246a = new f(window, this, iVar);
            return;
        }
        if (i5 >= 30) {
            this.f3246a = new d(window, this, iVar);
        } else if (i5 >= 26) {
            this.f3246a = new c(window, iVar);
        } else {
            this.f3246a = new b(window, iVar);
        }
    }

    public void a(boolean z4) {
        this.f3246a.a(z4);
    }

    public void b(boolean z4) {
        this.f3246a.b(z4);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        final d1 f3249a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f3250b;

        /* renamed from: c, reason: collision with root package name */
        final i f3251c;

        /* renamed from: d, reason: collision with root package name */
        private final i.c1 f3252d;

        /* renamed from: e, reason: collision with root package name */
        protected Window f3253e;

        d(Window window, d1 d1Var, i iVar) {
            this(window.getInsetsController(), d1Var, iVar);
            this.f3253e = window;
        }

        @Override // k2.d1.g
        public void a(boolean z4) {
            if (z4) {
                if (this.f3253e != null) {
                    c(16);
                }
                this.f3250b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f3253e != null) {
                    d(16);
                }
                this.f3250b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // k2.d1.g
        public void b(boolean z4) {
            if (z4) {
                if (this.f3253e != null) {
                    c(8192);
                }
                this.f3250b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f3253e != null) {
                    d(8192);
                }
                this.f3250b.setSystemBarsAppearance(0, 8);
            }
        }

        protected void c(int i5) {
            View decorView = this.f3253e.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        }

        protected void d(int i5) {
            View decorView = this.f3253e.getDecorView();
            decorView.setSystemUiVisibility((~i5) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, d1 d1Var, i iVar) {
            this.f3252d = new i.c1();
            this.f3250b = windowInsetsController;
            this.f3249a = d1Var;
            this.f3251c = iVar;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class g {
        g() {
        }

        public abstract void b(boolean z4);

        public void a(boolean z4) {
        }
    }
}
