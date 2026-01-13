package v;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k2 implements j2 {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f5352a;

    /* renamed from: b, reason: collision with root package name */
    private final x f5353b;

    /* renamed from: c, reason: collision with root package name */
    private final r f5354c;

    /* renamed from: d, reason: collision with root package name */
    private final u3.p f5355d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5356e;

    /* renamed from: f, reason: collision with root package name */
    private final d f5357f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f5358g;

    /* renamed from: h, reason: collision with root package name */
    private AtomicReference f5359h = new AtomicReference(l2.f5372o);

    /* renamed from: i, reason: collision with root package name */
    private i.y0 f5360i = i.z0.a();

    /* renamed from: j, reason: collision with root package name */
    private final d0.n f5361j;

    /* renamed from: k, reason: collision with root package name */
    private final i3 f5362k;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5363a;

        static {
            int[] iArr = new int[l2.values().length];
            try {
                iArr[l2.f5372o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l2.f5373p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l2.f5374q.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l2.f5375r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l2.f5376s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l2.f5371n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[l2.f5370m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5363a = iArr;
        }
    }

    public k2(b0 b0Var, x xVar, r rVar, Set set, u3.p pVar, boolean z4, d dVar, Object obj) {
        this.f5352a = b0Var;
        this.f5353b = xVar;
        this.f5354c = rVar;
        this.f5355d = pVar;
        this.f5356e = z4;
        this.f5357f = dVar;
        this.f5358g = obj;
        d0.n nVar = new d0.n();
        nVar.r(set, rVar.I0());
        this.f5361j = nVar;
        this.f5362k = new i3(dVar.a());
    }

    private final void d() {
        synchronized (this.f5358g) {
            try {
                i3 i3Var = this.f5362k;
                d dVar = this.f5357f;
                v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                i3Var.l(dVar, this.f5361j);
                this.f5361j.m();
                this.f5361j.n();
                this.f5361j.j();
                this.f5352a.U(null);
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                this.f5361j.j();
                this.f5352a.U(null);
                throw th;
            }
        }
    }

    private final void h() {
        l2 l2Var = l2.f5373p;
        l2 l2Var2 = l2.f5375r;
        if (a0.a(this.f5359h, l2Var, l2Var2)) {
            return;
        }
        o2.b("Unexpected state change from: " + l2Var + " to: " + l2Var2 + '.');
    }

    @Override // v.j2
    public boolean a(s3 s3Var) throws Exception {
        try {
            switch (a.f5363a[((l2) this.f5359h.get()).ordinal()]) {
                case 1:
                    if (this.f5356e) {
                        this.f5354c.y1();
                    }
                    try {
                        this.f5360i = this.f5353b.b(this.f5352a, s3Var, this.f5355d);
                        l2 l2Var = l2.f5372o;
                        l2 l2Var2 = l2.f5373p;
                        if (!a0.a(this.f5359h, l2Var, l2Var2)) {
                            o2.b("Unexpected state change from: " + l2Var + " to: " + l2Var2 + '.');
                        }
                        if (this.f5360i.d()) {
                            h();
                        }
                        return c();
                    } finally {
                        if (this.f5356e) {
                            this.f5354c.v0();
                        }
                    }
                case 2:
                    l2 l2Var3 = l2.f5373p;
                    l2 l2Var4 = l2.f5374q;
                    if (!a0.a(this.f5359h, l2Var3, l2Var4)) {
                        o2.b("Unexpected state change from: " + l2Var3 + " to: " + l2Var4 + '.');
                    }
                    try {
                        this.f5360i = this.f5353b.o(this.f5352a, s3Var, this.f5360i);
                        if (!a0.a(this.f5359h, l2Var4, l2Var3)) {
                            o2.b("Unexpected state change from: " + l2Var4 + " to: " + l2Var3 + '.');
                        }
                        if (this.f5360i.d()) {
                            h();
                        }
                        return c();
                    } catch (Throwable th) {
                        l2 l2Var5 = l2.f5374q;
                        l2 l2Var6 = l2.f5373p;
                        if (!a0.a(this.f5359h, l2Var5, l2Var6)) {
                            o2.b("Unexpected state change from: " + l2Var5 + " to: " + l2Var6 + '.');
                        }
                        throw th;
                    }
                case 3:
                    v.u("Recursive call to resume()");
                    throw new i3.f();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new i3.l();
            }
        } catch (Exception e5) {
            this.f5359h.set(l2.f5370m);
            throw e5;
        }
    }

    @Override // v.j2
    public void b() throws Exception {
        try {
            switch (a.f5363a[((l2) this.f5359h.get()).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    d();
                    l2 l2Var = l2.f5375r;
                    l2 l2Var2 = l2.f5376s;
                    if (a0.a(this.f5359h, l2Var, l2Var2)) {
                        return;
                    }
                    o2.b("Unexpected state change from: " + l2Var + " to: " + l2Var2 + '.');
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new i3.l();
            }
        } catch (Exception e5) {
            this.f5359h.set(l2.f5370m);
            throw e5;
        }
    }

    @Override // v.j2
    public boolean c() {
        return ((l2) this.f5359h.get()).compareTo(l2.f5375r) >= 0;
    }

    @Override // v.j2
    public void cancel() {
        this.f5359h.set(l2.f5371n);
        i.y0 y0VarO = this.f5361j.o();
        this.f5361j.j();
        this.f5352a.U(y0VarO);
    }

    public final i3 e() {
        return this.f5362k;
    }

    public final d0.n f() {
        return this.f5361j;
    }

    public final boolean g() {
        return this.f5359h.get() == l2.f5374q;
    }

    public final void i() {
        Object obj = this.f5359h.get();
        l2 l2Var = l2.f5373p;
        if (obj == l2Var) {
            return;
        }
        l2 l2Var2 = l2.f5375r;
        if (a0.a(this.f5359h, l2Var2, l2Var)) {
            return;
        }
        o2.b("Unexpected state change from: " + l2Var2 + " to: " + l2Var + '.');
    }
}
