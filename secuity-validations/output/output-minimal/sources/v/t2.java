package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class t2 {

    /* renamed from: i, reason: collision with root package name */
    public static final int f5476i = 8;

    /* renamed from: a, reason: collision with root package name */
    private final d0 f5477a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5478b;

    /* renamed from: c, reason: collision with root package name */
    private final j4 f5479c;

    /* renamed from: d, reason: collision with root package name */
    private final v1 f5480d;

    /* renamed from: e, reason: collision with root package name */
    private final u3.l f5481e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f5482f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f5483g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5484h = true;

    public t2(d0 d0Var, Object obj, boolean z4, j4 j4Var, v1 v1Var, u3.l lVar, boolean z5) {
        this.f5477a = d0Var;
        this.f5478b = z4;
        this.f5479c = j4Var;
        this.f5480d = v1Var;
        this.f5481e = lVar;
        this.f5482f = z5;
        this.f5483g = obj;
    }

    public final boolean a() {
        return this.f5484h;
    }

    public final d0 b() {
        return this.f5477a;
    }

    public final u3.l c() {
        return this.f5481e;
    }

    public final Object d() {
        if (this.f5478b) {
            return null;
        }
        v1 v1Var = this.f5480d;
        if (v1Var != null) {
            return v1Var.getValue();
        }
        Object obj = this.f5483g;
        if (obj != null) {
            return obj;
        }
        v.u("Unexpected form of a provided value");
        throw new i3.f();
    }

    public final j4 e() {
        return this.f5479c;
    }

    public final v1 f() {
        return this.f5480d;
    }

    public final Object g() {
        return this.f5483g;
    }

    public final t2 h() {
        this.f5484h = false;
        return this;
    }

    public final boolean i() {
        return this.f5482f;
    }

    public final boolean j() {
        return (this.f5478b || g() != null) && !this.f5482f;
    }
}
