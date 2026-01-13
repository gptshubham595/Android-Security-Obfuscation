package r1;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import n1.k2;
import p0.g1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final x0.e f4426a;

    /* renamed from: b, reason: collision with root package name */
    private final s f4427b;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4429d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4430e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4431f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4432g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4433h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4434i;

    /* renamed from: j, reason: collision with root package name */
    private g0 f4435j;

    /* renamed from: k, reason: collision with root package name */
    private k2 f4436k;

    /* renamed from: m, reason: collision with root package name */
    private o0.g f4438m;

    /* renamed from: n, reason: collision with root package name */
    private o0.g f4439n;

    /* renamed from: c, reason: collision with root package name */
    private final Object f4428c = new Object();

    /* renamed from: l, reason: collision with root package name */
    private u3.l f4437l = a.f4443n;

    /* renamed from: o, reason: collision with root package name */
    private final CursorAnchorInfo.Builder f4440o = new CursorAnchorInfo.Builder();

    /* renamed from: p, reason: collision with root package name */
    private final float[] f4441p = g1.c(null, 1, null);

    /* renamed from: q, reason: collision with root package name */
    private final Matrix f4442q = new Matrix();

    public k(x0.e eVar, s sVar) {
        this.f4426a = eVar;
        this.f4427b = sVar;
    }

    private final void b() {
        if (this.f4427b.b()) {
            this.f4437l.i(g1.a(this.f4441p));
            this.f4426a.e(this.f4441p);
            p0.j0.a(this.f4442q, this.f4441p);
            s sVar = this.f4427b;
            CursorAnchorInfo.Builder builder = this.f4440o;
            g0 g0Var = this.f4435j;
            v3.n.b(g0Var);
            v3.n.b(null);
            k2 k2Var = this.f4436k;
            v3.n.b(k2Var);
            Matrix matrix = this.f4442q;
            o0.g gVar = this.f4438m;
            v3.n.b(gVar);
            o0.g gVar2 = this.f4439n;
            v3.n.b(gVar2);
            sVar.a(j.b(builder, g0Var, null, k2Var, matrix, gVar, gVar2, this.f4431f, this.f4432g, this.f4433h, this.f4434i));
            this.f4430e = false;
        }
    }

    public final void a(boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        synchronized (this.f4428c) {
            try {
                this.f4431f = z6;
                this.f4432g = z7;
                this.f4433h = z8;
                this.f4434i = z9;
                if (z4) {
                    this.f4430e = true;
                    if (this.f4435j != null) {
                        b();
                    }
                }
                this.f4429d = z5;
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4443n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c(((g1) obj).n());
            return i3.x.f2830a;
        }

        public final void c(float[] fArr) {
        }
    }
}
