package k2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import k2.c0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private e f3282a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c extends e {

        /* renamed from: f, reason: collision with root package name */
        private static final Interpolator f3287f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* renamed from: g, reason: collision with root package name */
        private static final Interpolator f3288g = new s2.a();

        /* renamed from: h, reason: collision with root package name */
        private static final Interpolator f3289h = new DecelerateInterpolator(1.5f);

        /* renamed from: i, reason: collision with root package name */
        private static final Interpolator f3290i = new AccelerateInterpolator(1.5f);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            final b f3291a;

            /* renamed from: b, reason: collision with root package name */
            private c0 f3292b;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: k2.o$c$a$a, reason: collision with other inner class name */
            class C0058a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ o f3293a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ c0 f3294b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ c0 f3295c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f3296d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f3297e;

                C0058a(o oVar, c0 c0Var, c0 c0Var2, int i5, View view) {
                    this.f3293a = oVar;
                    this.f3294b = c0Var;
                    this.f3295c = c0Var2;
                    this.f3296d = i5;
                    this.f3297e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f3293a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f3297e, c.p(this.f3294b, this.f3295c, this.f3293a.c(), this.f3296d), Collections.singletonList(this.f3293a));
                }
            }

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            class b extends AnimatorListenerAdapter {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ o f3299a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f3300b;

                b(o oVar, View view) {
                    this.f3299a = oVar;
                    this.f3300b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f3299a.f(1.0f);
                    c.j(this.f3300b, this.f3299a);
                }
            }

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: k2.o$c$a$c, reason: collision with other inner class name */
            class RunnableC0059c implements Runnable {

                /* renamed from: m, reason: collision with root package name */
                final /* synthetic */ View f3302m;

                /* renamed from: n, reason: collision with root package name */
                final /* synthetic */ o f3303n;

                /* renamed from: o, reason: collision with root package name */
                final /* synthetic */ a f3304o;

                /* renamed from: p, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f3305p;

                RunnableC0059c(View view, o oVar, a aVar, ValueAnimator valueAnimator) {
                    this.f3302m = view;
                    this.f3303n = oVar;
                    this.f3304o = aVar;
                    this.f3305p = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f3302m, this.f3303n, this.f3304o);
                    this.f3305p.start();
                }
            }

            a(View view, b bVar) {
                this.f3291a = bVar;
                c0 c0VarG = k.g(view);
                this.f3292b = c0VarG != null ? new c0.a(c0VarG).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f3292b = c0.r(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                c0 c0VarR = c0.r(windowInsets, view);
                if (this.f3292b == null) {
                    this.f3292b = k.g(view);
                }
                if (this.f3292b == null) {
                    this.f3292b = c0VarR;
                    return c.n(view, windowInsets);
                }
                b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.f3285m, c0VarR)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(c0VarR, this.f3292b, iArr, iArr2);
                int i5 = iArr[0];
                int i6 = iArr2[0];
                int i7 = i5 | i6;
                if (i7 == 0) {
                    this.f3292b = c0VarR;
                    return c.n(view, windowInsets);
                }
                c0 c0Var = this.f3292b;
                o oVar = new o(i7, c.h(i5, i6), (c0.p.c() & i7) != 0 ? 160L : 250L);
                oVar.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(oVar.b());
                a aVarG = c.g(c0VarR, c0Var, i7);
                c.k(view, oVar, c0VarR, false);
                duration.addUpdateListener(new C0058a(oVar, c0VarR, c0Var, i7, view));
                duration.addListener(new b(oVar, view));
                h.a(view, new RunnableC0059c(view, oVar, aVarG, duration));
                this.f3292b = c0VarR;
                return c.n(view, windowInsets);
            }
        }

        c(int i5, Interpolator interpolator, long j5) {
            super(i5, interpolator, j5);
        }

        static void f(c0 c0Var, c0 c0Var2, int[] iArr, int[] iArr2) {
            for (int i5 = 1; i5 <= 512; i5 <<= 1) {
                e2.e eVarF = c0Var.f(i5);
                e2.e eVarF2 = c0Var2.f(i5);
                int i6 = eVarF.f1917a;
                int i7 = eVarF2.f1917a;
                boolean z4 = i6 > i7 || eVarF.f1918b > eVarF2.f1918b || eVarF.f1919c > eVarF2.f1919c || eVarF.f1920d > eVarF2.f1920d;
                if (z4 != (i6 < i7 || eVarF.f1918b < eVarF2.f1918b || eVarF.f1919c < eVarF2.f1919c || eVarF.f1920d < eVarF2.f1920d)) {
                    if (z4) {
                        iArr[0] = iArr[0] | i5;
                    } else {
                        iArr2[0] = iArr2[0] | i5;
                    }
                }
            }
        }

        static a g(c0 c0Var, c0 c0Var2, int i5) {
            e2.e eVarF = c0Var.f(i5);
            e2.e eVarF2 = c0Var2.f(i5);
            return new a(e2.e.c(Math.min(eVarF.f1917a, eVarF2.f1917a), Math.min(eVarF.f1918b, eVarF2.f1918b), Math.min(eVarF.f1919c, eVarF2.f1919c), Math.min(eVarF.f1920d, eVarF2.f1920d)), e2.e.c(Math.max(eVarF.f1917a, eVarF2.f1917a), Math.max(eVarF.f1918b, eVarF2.f1918b), Math.max(eVarF.f1919c, eVarF2.f1919c), Math.max(eVarF.f1920d, eVarF2.f1920d)));
        }

        static Interpolator h(int i5, int i6) {
            if ((c0.p.c() & i5) != 0) {
                return f3287f;
            }
            if ((c0.p.c() & i6) != 0) {
                return f3288g;
            }
            if ((i5 & c0.p.h()) != 0) {
                return f3289h;
            }
            if ((c0.p.h() & i6) != 0) {
                return f3290i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, o oVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.c(oVar);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    j(viewGroup.getChildAt(i5), oVar);
                }
            }
        }

        static void k(View view, o oVar, c0 c0Var, boolean z4) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f3285m = c0Var;
                if (!z4) {
                    bVarO.d(oVar);
                    z4 = bVarO.b() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    k(viewGroup.getChildAt(i5), oVar, c0Var, z4);
                }
            }
        }

        static void l(View view, c0 c0Var, List list) {
            b bVarO = o(view);
            if (bVarO != null) {
                c0Var = bVarO.e(c0Var, list);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    l(viewGroup.getChildAt(i5), c0Var, list);
                }
            }
        }

        static void m(View view, o oVar, a aVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f(oVar, aVar);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    m(viewGroup.getChildAt(i5), oVar, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(b2.a.M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(b2.a.S);
            if (tag instanceof a) {
                return ((a) tag).f3291a;
            }
            return null;
        }

        static c0 p(c0 c0Var, c0 c0Var2, float f5, int i5) {
            c0.a aVar = new c0.a(c0Var);
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) == 0) {
                    aVar.b(i6, c0Var.f(i6));
                } else {
                    e2.e eVarF = c0Var.f(i6);
                    e2.e eVarF2 = c0Var2.f(i6);
                    float f6 = 1.0f - f5;
                    aVar.b(i6, c0.i(eVarF, (int) (((eVarF.f1917a - eVarF2.f1917a) * f6) + 0.5d), (int) (((eVarF.f1918b - eVarF2.f1918b) * f6) + 0.5d), (int) (((eVarF.f1919c - eVarF2.f1919c) * f6) + 0.5d), (int) (((eVarF.f1920d - eVarF2.f1920d) * f6) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = bVar != null ? i(view, bVar) : null;
            view.setTag(b2.a.S, onApplyWindowInsetsListenerI);
            if (view.getTag(b2.a.L) == null && view.getTag(b2.a.M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private final int f3312a;

        /* renamed from: b, reason: collision with root package name */
        private float f3313b;

        /* renamed from: c, reason: collision with root package name */
        private final Interpolator f3314c;

        /* renamed from: d, reason: collision with root package name */
        private final long f3315d;

        /* renamed from: e, reason: collision with root package name */
        private float f3316e = 1.0f;

        e(int i5, Interpolator interpolator, long j5) {
            this.f3312a = i5;
            this.f3314c = interpolator;
            this.f3315d = j5;
        }

        public float a() {
            return this.f3316e;
        }

        public long b() {
            return this.f3315d;
        }

        public float c() {
            Interpolator interpolator = this.f3314c;
            return interpolator != null ? interpolator.getInterpolation(this.f3313b) : this.f3313b;
        }

        public int d() {
            return this.f3312a;
        }

        public void e(float f5) {
            this.f3313b = f5;
        }
    }

    public o(int i5, Interpolator interpolator, long j5) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3282a = new d(i5, interpolator, j5);
        } else {
            this.f3282a = new c(i5, interpolator, j5);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static o g(WindowInsetsAnimation windowInsetsAnimation) {
        return new o(windowInsetsAnimation);
    }

    public float a() {
        return this.f3282a.a();
    }

    public long b() {
        return this.f3282a.b();
    }

    public float c() {
        return this.f3282a.c();
    }

    public int d() {
        return this.f3282a.d();
    }

    public void f(float f5) {
        this.f3282a.e(f5);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class d extends e {

        /* renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f3307f;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        private static class a extends WindowInsetsAnimation$Callback {

            /* renamed from: a, reason: collision with root package name */
            private final b f3308a;

            /* renamed from: b, reason: collision with root package name */
            private List f3309b;

            /* renamed from: c, reason: collision with root package name */
            private ArrayList f3310c;

            /* renamed from: d, reason: collision with root package name */
            private final HashMap f3311d;

            a(b bVar) {
                super(bVar.b());
                this.f3311d = new HashMap();
                this.f3308a = bVar;
            }

            private o a(WindowInsetsAnimation windowInsetsAnimation) {
                o oVar = (o) this.f3311d.get(windowInsetsAnimation);
                if (oVar != null) {
                    return oVar;
                }
                o oVarG = o.g(windowInsetsAnimation);
                this.f3311d.put(windowInsetsAnimation, oVarG);
                return oVarG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3308a.c(a(windowInsetsAnimation));
                this.f3311d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3308a.d(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f3310c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f3310c = arrayList2;
                    this.f3309b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = a0.a(list.get(size));
                    o oVarA = a(windowInsetsAnimationA);
                    oVarA.f(windowInsetsAnimationA.getFraction());
                    this.f3310c.add(oVarA);
                }
                return this.f3308a.e(c0.q(windowInsets), this.f3309b).p();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f3308a.f(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f3307f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            w.a();
            return v.a(aVar.a().f(), aVar.b().f());
        }

        public static e2.e g(WindowInsetsAnimation.Bounds bounds) {
            return e2.e.e(bounds.getUpperBound());
        }

        public static e2.e h(WindowInsetsAnimation.Bounds bounds) {
            return e2.e.e(bounds.getLowerBound());
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // k2.o.e
        public float a() {
            return this.f3307f.getAlpha();
        }

        @Override // k2.o.e
        public long b() {
            return this.f3307f.getDurationMillis();
        }

        @Override // k2.o.e
        public float c() {
            return this.f3307f.getInterpolatedFraction();
        }

        @Override // k2.o.e
        public int d() {
            return this.f3307f.getTypeMask();
        }

        @Override // k2.o.e
        public void e(float f5) {
            this.f3307f.setFraction(f5);
        }

        d(int i5, Interpolator interpolator, long j5) {
            this(u.a(i5, interpolator, j5));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final e2.e f3283a;

        /* renamed from: b, reason: collision with root package name */
        private final e2.e f3284b;

        public a(e2.e eVar, e2.e eVar2) {
            this.f3283a = eVar;
            this.f3284b = eVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public e2.e a() {
            return this.f3283a;
        }

        public e2.e b() {
            return this.f3284b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f3283a + " upper=" + this.f3284b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f3283a = d.h(bounds);
            this.f3284b = d.g(bounds);
        }
    }

    private o(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3282a = new d(windowInsetsAnimation);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class b {

        /* renamed from: m, reason: collision with root package name */
        c0 f3285m;

        /* renamed from: n, reason: collision with root package name */
        private final int f3286n;

        public b(int i5) {
            this.f3286n = i5;
        }

        public final int b() {
            return this.f3286n;
        }

        public abstract c0 e(c0 c0Var, List list);

        public void c(o oVar) {
        }

        public void d(o oVar) {
        }

        public a f(o oVar, a aVar) {
            return aVar;
        }
    }
}
